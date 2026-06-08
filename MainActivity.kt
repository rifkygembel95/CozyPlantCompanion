package com.cozyplant.app

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.os.Bundle
import android.os.SystemClock
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.cozyplant.app.network.WeatherService
import com.cozyplant.app.system.AmbientPersistenceSystem
import com.cozyplant.app.system.DialogueSystem
import com.cozyplant.app.system.MemorySystem
import com.cozyplant.app.system.MoodSystem
import com.cozyplant.app.system.PersonalitySystem
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private var lastInteractionTime = 0L
    private var lastPauseTimestamp = 0L
    private var currentAmbience = "Quiet Evening"
    private var familiarityLevel = 32

    private var floatingAnimator: ObjectAnimator? = null
    private var breathingAnimator: ObjectAnimator? = null

    private var transitionLocked = false

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        initializeAtmosphereEntry()
        initializeOrganicInteraction()
    }

    override fun onPause() {

        super.onPause()

        lastPauseTimestamp =
            System.currentTimeMillis()

        cleanupLivingMotion()
    }

    override fun onResume() {

        super.onResume()

        if (lastPauseTimestamp <= 0L) {

            startLivingPresenceMotion()

            return
        }

        val absenceHours =
            (
                System.currentTimeMillis() -
                    lastPauseTimestamp
                ) / 3600000L

        restoreContinuity(
            absenceHours.toInt()
        )

        startLivingPresenceMotion()
    }

    override fun onDestroy() {

        cleanupLivingMotion()

        super.onDestroy()
    }

    private fun initializeAtmosphereEntry() {

        val rootView =
            findViewById<View>(
                R.id.rootContainer
            )

        rootView.alpha = 0f

        rootView.animate()
            .alpha(1f)
            .setDuration(1800)
            .start()

        initializeCozyAtmosphere()
    }

    private fun initializeCozyAtmosphere() {

        val runtimeWeather =
            WeatherService()
                .buildContextualAmbience()

        currentAmbience =
            runtimeWeather

        renderAmbientVisual(
            runtimeWeather
        )

        bindRuntimeUi(
            runtimeWeather,
            runtimeWeather
        )

        startLivingPresenceMotion()
    }

    private fun restoreContinuity(
        absenceHours: Int
    ) {

        if (transitionLocked) {
            return
        }

        transitionLocked = true

        val runtimeWeather =
            WeatherService()
                .buildContextualAmbience()

        val ambientMemory =
            AmbientPersistenceSystem
                .reconcileReopenAmbience(
                    previousAmbience =
                        currentAmbience,
                    runtimeWeather =
                        runtimeWeather,
                    absenceHours =
                        absenceHours,
                    familiarityLevel =
                        familiarityLevel
                )

        val personality =
            PersonalitySystem
                .buildAdaptivePresenceProfile(
                    ambientMemory
                )

        val offlineMemory =
            MemorySystem
                .buildOfflineMemory(
                    ambienceTone =
                        ambientMemory
                            .recentAmbienceTone,
                    previousHistory =
                        familiarityLevel,
                    absenceHours =
                        absenceHours
                )

        familiarityLevel =
            offlineMemory
                .familiarityHistoryLevel

        currentAmbience =
            ambientMemory
                .recentAmbienceTone

        softlyRestoreAtmosphere()

        renderAmbientVisual(
            currentAmbience
        )

        bindRuntimeUi(
            currentAmbience,
            personality
                .continuityEvolution
        )

        findViewById<View>(
            R.id.rootContainer
        ).postDelayed({

            transitionLocked = false

        }, 1800L)
    }

    private fun softlyRestoreAtmosphere() {

        val ambience =
            findViewById<ImageView>(
                R.id.ambienceVisual
            )

        ambience.animate().cancel()

        ambience.alpha = 0.74f

        ambience.animate()
            .alpha(0.96f)
            .setDuration(2200)
            .start()

        val dialogue =
            findViewById<TextView>(
                R.id.dialogueState
            )

        dialogue.animate().cancel()

        dialogue.alpha = 0f

        dialogue.animate()
            .alpha(1f)
            .setDuration(1700)
            .start()
    }

    private fun startLivingPresenceMotion() {

        cleanupLivingMotion()

        val companion =
            findViewById<ImageView>(
                R.id.companionPlant
            )

        val floatDepth =
            Random.nextFloat() * 2.2f + 6.2f

        val floatDuration =
            Random.nextLong(
                5600L,
                7600L
            )

        floatingAnimator =
            ObjectAnimator.ofFloat(
                companion,
                "translationY",
                0f,
                -floatDepth,
                0f
            ).apply {

                duration =
                    floatDuration

                repeatCount =
                    ValueAnimator.INFINITE

                interpolator =
                    AccelerateDecelerateInterpolator()

                start()
            }

        val breathingLow =
            0.92f +
                Random.nextFloat() * 0.02f

        val breathingDuration =
            Random.nextLong(
                4800L,
                6400L
            )

        breathingAnimator =
            ObjectAnimator.ofFloat(
                companion,
                "alpha",
                breathingLow,
                1f,
                breathingLow
            ).apply {

                duration =
                    breathingDuration

                repeatCount =
                    ValueAnimator.INFINITE

                interpolator =
                    AccelerateDecelerateInterpolator()

                start()
            }
    }

    private fun cleanupLivingMotion() {

        floatingAnimator?.cancel()
        floatingAnimator = null

        breathingAnimator?.cancel()
        breathingAnimator = null
    }

    private fun bindRuntimeUi(
        weatherTone: String,
        continuityState: String
    ) {

        val mood =
            MoodSystem
                .getAtmosphereMood(
                    weatherTone
                )

        val dialogue =
            DialogueSystem
                .getAtmosphereDialogue(
                    weatherTone,
                    continuityState
                )

        bindUi(
            dialogue,
            mood,
            weatherTone
        )
    }

    private fun renderAmbientVisual(
        weatherTone: String
    ) {

        val ambienceVisual =
            findViewById<ImageView>(
                R.id.ambienceVisual
            )

        val background =
            when {

                weatherTone.contains(
                    "Midnight"
                ) ||
                weatherTone.contains(
                    "Evening"
                ) ||
                weatherTone.contains(
                    "Late Night"
                ) ->
                    R.drawable.bg_cozy_night

                else ->
                    R.drawable.bg_cozy_day
            }

        ambienceVisual
            .setImageResource(
                background
            )

        ambienceVisual.alpha =
            if (
                weatherTone.contains(
                    "Midnight"
                )
            ) {
                0.88f
            } else {
                0.95f
            }

        findViewById<ImageView>(
            R.id.companionPlant
        ).setImageResource(
            R.drawable.companion_plant
        )
    }

    private fun initializeOrganicInteraction() {

        findViewById<TextView>(
            R.id.dialogueState
        ).setOnClickListener {

            val now =
                SystemClock.elapsedRealtime()

            if (
                now - lastInteractionTime <
                1200L
            ) {

                return@setOnClickListener
            }

            lastInteractionTime =
                now

            if (
                (0..100).random() < 20
            ) {

                return@setOnClickListener
            }

            softlyRefreshDialogue()
        }
    }

    private fun softlyRefreshDialogue() {

        val dialogueView =
            findViewById<TextView>(
                R.id.dialogueState
            )

        dialogueView.animate().cancel()

        dialogueView.animate()
            .alpha(0.34f)
            .setDuration(260)
            .withEndAction {

                dialogueView.text =
                    DialogueSystem
                        .getQuietRefreshDialogue(
                            currentAmbience
                        )

                dialogueView.animate()
                    .alpha(1f)
                    .setDuration(760)
                    .start()
            }
    }

    private fun bindUi(
        dialogue: String,
        mood: String,
        ambience: String
    ) {

        findViewById<TextView>(
            R.id.companionState
        ).text = mood

        findViewById<TextView>(
            R.id.ambienceState
        ).text = ambience

        findViewById<TextView>(
            R.id.dialogueState
        ).text = dialogue
    }
}