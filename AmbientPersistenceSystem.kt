package com.cozyplant.app.system

data class AmbientMemory(
    val recentAmbienceTone: String,
    val familiarityLevel: Int,
    val offlineRecoveryWarmth: Int
)

object AmbientPersistenceSystem {

    fun reconcileReopenAmbience(
        previousAmbience: String,
        runtimeWeather: String,
        absenceHours: Int,
        familiarityLevel: Int
    ): AmbientMemory {

        val reconciledAmbience = when {

            absenceHours < 1 ->
                previousAmbience

            absenceHours < 8 &&
                previousAmbience != runtimeWeather ->
                "Quiet Transition"

            absenceHours > 24 ->
                "Quiet Familiar Return"

            else ->
                runtimeWeather
        }

        return AmbientMemory(
            recentAmbienceTone =
                reconciledAmbience,
            familiarityLevel =
                familiarityLevel
                    .coerceIn(18, 100),
            offlineRecoveryWarmth =
                recoveryWarmth(
                    absenceHours
                )
        )
    }

    private fun recoveryWarmth(
        absenceHours: Int
    ): Int {

        return when {

            absenceHours > 48 ->
                92

            absenceHours > 8 ->
                84

            else ->
                76
        }
    }
}