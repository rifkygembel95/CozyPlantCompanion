package com.cozyplant.app.network

import java.util.Calendar

class WeatherService {

    fun buildContextualAmbience():
        String {

        val currentHour =
            Calendar
                .getInstance()
                .get(
                    Calendar.HOUR_OF_DAY
                )

        return when {

            currentHour >= 23 ->
                "Silent Midnight"

            currentHour >= 18 ->
                "Quiet Evening"

            currentHour in 12..17 ->
                "Warm Afternoon"

            currentHour in 6..11 ->
                "Gentle Morning"

            else ->
                "Quiet Late Night"
        }
    }
}