package com.cozyplant.app.system

data class FamiliarityMemory(
    val favoriteAmbience: String,
    val familiarityHistoryLevel: Int
)

object MemorySystem {

    fun buildOfflineMemory(
        ambienceTone: String,
        previousHistory: Int,
        absenceHours: Int
    ): FamiliarityMemory {

        val adjustedFamiliarity =
            when {

                absenceHours > 48 ->
                    previousHistory + 1

                absenceHours > 12 ->
                    previousHistory + 2

                else ->
                    previousHistory + 3
            }

        return FamiliarityMemory(
            favoriteAmbience =
                ambienceTone,
            familiarityHistoryLevel =
                adjustedFamiliarity
                    .coerceIn(18, 100)
        )
    }
}