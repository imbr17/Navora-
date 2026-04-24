package com.example.navora

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import java.text.SimpleDateFormat
import java.util.*

class TripPlanActivity : AppCompatActivity() {

    private lateinit var destination: TextView
    private lateinit var startDate: EditText
    private lateinit var endDate: EditText
    private lateinit var personCount: EditText
    private lateinit var finalSummary: LinearLayout
    private lateinit var confirmTrip: Button
    private lateinit var scrollView: ScrollView

    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        WindowCompat.setDecorFitsSystemWindows(window, true)
        setContentView(R.layout.trip_plane)
        supportActionBar?.hide()

        destination = findViewById(R.id.planDestination)
        startDate = findViewById(R.id.startDate)
        endDate = findViewById(R.id.endDate)
        personCount = findViewById(R.id.personCount)
        finalSummary = findViewById(R.id.finalSummary)
        confirmTrip = findViewById(R.id.confirmTrip)
        scrollView = findViewById(R.id.mainScroll)

        val placeName = intent.getStringExtra("place_name")
        destination.text = placeName ?: "Unknown Destination"

        startDate.setOnClickListener { showDatePicker(startDate) }
        endDate.setOnClickListener { showDatePicker(endDate) }

        confirmTrip.setOnClickListener {
            val success = calculateAndShow()

            if (success) {
                confirmTrip.text = "Confirmed"
                confirmTrip.isEnabled = false
                confirmTrip.alpha = 0.5f
            }
        }
    }

    private fun showDatePicker(target: EditText) {
        val cal = Calendar.getInstance()

        DatePickerDialog(
            this,
            { _, y, m, d ->
                cal.set(y, m, d)
                target.setText(dateFormat.format(cal.time))
            },
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH),
            cal.get(Calendar.DAY_OF_MONTH)
        ).apply {
            datePicker.minDate = System.currentTimeMillis()
            show()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun calculateAndShow(): Boolean {

        val persons = personCount.text.toString().toIntOrNull()
        val start = startDate.text.toString()
        val end = endDate.text.toString()

        if (persons == null || persons <= 0 || start.isEmpty() || end.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return false
        }

        return try {

            val startDateObj = dateFormat.parse(start)
            val endDateObj = dateFormat.parse(end)

            if (startDateObj == null || endDateObj == null) return false

            val diff = endDateObj.time - startDateObj.time
            val days = (diff / (1000 * 60 * 60 * 24)).toInt() + 1

            if (days <= 0) {
                Toast.makeText(this, "Invalid date range", Toast.LENGTH_SHORT).show()
                return false
            }

            // 💰 COUNTRY BASED PRICING + CURRENCY
            val (pricePerPerson, currencyName, currencySymbol) = when (destination.text.toString()) {

                "Bangladesh" -> Triple(3000, "BDT", "৳")
                "Egypt" -> Triple(1500, "EGP", "£")
                "Spain" -> Triple(60, "EUR", "€")
                "Japan" -> Triple(15000, "JPY", "¥")
                "Switzerland" -> Triple(200, "CHF", "CHF")

                else -> Triple(100, "USD", "$")
            }

            val baseCost = days * persons * pricePerPerson

            // 🎁 DISCOUNT
            val discountRate = when {
                days >= 10 -> 0.20
                days >= 5 -> 0.10
                else -> 0.0
            } + if (persons >= 4) 0.05 else 0.0

            val discount = baseCost * discountRate

// cap discount properly (not after using it weirdly)
            val cappedDiscount = minOf(discount, 200.0)

            val afterDiscount = baseCost - cappedDiscount

// 🧾 TAX (apply on final payable amount, not discount)
            val tax = afterDiscount * 0.08

            val total = afterDiscount + tax

            // 📦 SHOW UI
            finalSummary.visibility = View.VISIBLE

            findViewById<TextView>(R.id.summaryDestination).text =
                "📍 ${destination.text} Trip"

            findViewById<TextView>(R.id.summaryDays).text =
                "📅 Days: $days"

            findViewById<TextView>(R.id.summaryPersons).text =
                "👥 Persons: $persons"

            findViewById<TextView>(R.id.summaryCost).text =
                "💰 Total: ${currencySymbol} ${total.toInt()} ($currencyName)\n" +
                        "🔥 Discount: ${currencySymbol} ${discount.toInt()}\n" +
                        "🧾 Tax: ${currencySymbol} ${tax.toInt()}"

            // 📜 AUTO SCROLL
            scrollView.post {
                scrollView.smoothScrollTo(0, finalSummary.bottom)
            }

            true

        } catch (e: Exception) {
            Toast.makeText(this, "Date error", Toast.LENGTH_SHORT).show()
            false
        }
    }
}