package com.cozyplant.app.system

object MoodSystem {

    fun getAtmosphereMood(
        weatherTone: String
    ): String {

        return when {

            weatherTone.contains(
                "Morning"
            ) ->
                "Gentle Morning Calm"

            weatherTone.contains(
                "Afternoon"
            ) ->
                "Warm Quiet Presence"

            weatherTone.contains(
                "Evening"
            ) ->
                "Quiet Familiar Warmth"

            weatherTone.contains(
                "Midnight"
            ) ->
                "Silent Familiar Calm"

            weatherTone.contains(
                "Rain"
            ) ->
                "Quiet Rain Comfort"

            weatherTone.contains(
                "Transition"
            ) ->
                "Gentle Continuity Drift"

            weatherTone.contains(
                "Familiar Return"
            ) ->
                "Soft Return Warmth"

            else ->
                "Soft Ambient Presence"
        }
    }
}