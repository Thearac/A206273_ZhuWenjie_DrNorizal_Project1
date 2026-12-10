package com.example.a206273_zhuwenjie_drnorizal_project1.data

data class CarbonAction(
    val id: Int,
    val emoji: String,
    val title: String,
    val points: Int,
    val detail: String
)

val sampleActions = listOf(
    CarbonAction(
        id = 0,
        emoji = "🚲",
        title = "Riding a bike to school",
        points = 15,
        detail = "Cycling instead of driving reduces CO2 emissions by about 0.5 kg per trip. It also improves cardiovascular health and saves money on fuel."
    ),
    CarbonAction(
        id = 1,
        emoji = "♻️",
        title = "Garbage sorting",
        points = 10,
        detail = "Recycling properly can reduce landfill waste and methane emissions. Separating paper, plastic, and organic waste makes recycling far more effective."
    ),
    CarbonAction(
        id = 2,
        emoji = "💡",
        title = "Turn off the lights when you leave",
        points = 5,
        detail = "Turning off unused lights saves energy and reduces carbon footprint. Switching to LED bulbs can cut lighting energy use by up to 80%."
    )
)