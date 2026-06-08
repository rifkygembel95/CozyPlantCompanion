package com.cozyplant.app.system

data class PersonalityState(
    val prefersQuietAtmosphere: Boolean,
    val presenceMood: String,
    val ambienceAffinity: String,
    val familiarityComfort: String,
    val continuityEvolution: String
)

object PersonalitySystem {

    fun buildAdaptivePresenceProfile(
        ambientMemory: AmbientMemory
    ): PersonalityState {

        val continuityEvolution = when {

            ambientMemory
                .offlineRecoveryWarmth > 88 ->
                "Warm Offline Familiarity"

            ambientMemory
                .offlineRecoveryWarmth > 80 ->
                "Gentle Familiar Continuity"

            else ->
                "Soft Ambient Continuity"
        }

        return PersonalityState(
            prefersQuietAtmosphere = true,
            presenceMood =
                "Quiet Mature Calm",
            ambienceAffinity =
                resolveAffinity(
                    ambientMemory
                ),
            familiarityComfort =
                "Stable Familiar Warmth",
            continuityEvolution =
                continuityEvolution
        )
    }

    private fun resolveAffinity(
        ambientMemory: AmbientMemory
    ): String {

        return when {

            ambientMemory
                .recentAmbienceTone
                .contains(
                    "Evening"
                ) ->
                "Quiet Familiar Warmth"

            ambientMemory
                .recentAmbienceTone
                .contains(
                    "Morning"
                ) ->
                "Gentle Morning Comfort"

            ambientMemory
                .recentAmbienceTone
                .contains(
                    "Transition"
                ) ->
                "Soft Transitional Calm"

            ambientMemory
                .recentAmbienceTone
                .contains(
                    "Familiar Return"
                ) ->
                "Warm Returning Presence"

            else ->
                "Soft Familiar Calm"
        }
    }
}