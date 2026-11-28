package com.example.ogym_kmp.core.di

import androidx.datastore.core.DataStore
import com.example.ogym_kmp.core.database.OGymDatabase
import com.example.ogym_kmp.feature.exercise.di.exerciseModule
import com.example.ogym_kmp.feature.settings.di.settingsModule
import com.example.ogym_kmp.feature.workout.di.workoutModule
import com.example.ogym_kmp.feature.workout.domain.model.ActiveWorkoutDraft
import com.example.ogym_kmp.feature.workout.domain.model.WorkoutTemplate
import io.ktor.client.HttpClient
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.module
import org.koin.test.verify.verify
import kotlin.test.Test

@OptIn(KoinExperimentalAPI::class)
class KoinModulesTest {

    @Test
    fun featureModulesCanBeResolved() {
        val featureModules = module {
            // settingsModule provides WeightUnitPreferences,
            // which the workout use cases need.
            includes(exerciseModule, workoutModule, settingsModule)
        }

        featureModules.verify(
            extraTypes = listOf(
                HttpClient::class,
                OGymDatabase::class,
                ActiveWorkoutDraft::class,
                // DataStoreSettingsRepository needs a DataStore.
                // coreModule provides it in the app; here we only declare
                // that it will exist.
                DataStore::class,
            ),
        )
    }
}