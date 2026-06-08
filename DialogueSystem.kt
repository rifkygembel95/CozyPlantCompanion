package com.cozyplant.app.system

object DialogueSystem {

    fun getAtmosphereDialogue(
        weatherTone: String,
        continuityState: String
    ): String {

        return when {

            weatherTone.contains(
                "Morning"
            ) ->
                "Pagi terasa berjalan perlahan."

            weatherTone.contains(
                "Afternoon"
            ) ->
                "Suasana siang terasa tetap lembut."

            weatherTone.contains(
                "Evening"
            ) ->
                "Malam terasa tenang dan familiar."

            weatherTone.contains(
                "Midnight"
            ) ->
                "Keheningan malam terasa nyaman."

            weatherTone.contains(
                "Late Night"
            ) ->
                "Malam larut terasa tetap tenang."

            weatherTone.contains(
                "Transition"
            ) ->
                "Suasana berubah perlahan namun tetap hangat."

            weatherTone.contains(
                "Familiar Return"
            ) ->
                "Kehadiran terasa kembali dengan lembut."

            continuityState.contains(
                "Familiar"
            ) ->
                "Kehangatan terasa tetap tinggal perlahan."

            else ->
                "Suasana terasa tetap hangat."
        }
    }

    fun getQuietRefreshDialogue(
        weatherTone: String
    ): String {

        return when {

            weatherTone.contains(
                "Morning"
            ) ->
                listOf(
                    "Pagi terasa lembut.",
                    "Udara terasa perlahan hangat."
                ).random()

            weatherTone.contains(
                "Evening"
            ) ->
                listOf(
                    "Malam terasa nyaman.",
                    "Keheningan terasa familiar."
                ).random()

            weatherTone.contains(
                "Late Night"
            ) ->
                listOf(
                    "Suasana malam terasa tenang.",
                    "Keheningan terasa perlahan nyaman."
                ).random()

            else ->
                listOf(
                    "Companion tetap hadir.",
                    "Suasana berjalan perlahan.",
                    "Keheningan terasa nyaman."
                ).random()
        }
    }
}