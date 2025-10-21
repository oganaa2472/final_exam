package com.example.survey.core.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import android.util.Log
import com.example.survey.core.network.AppProvider

class JokeWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    companion object {
        var latestJoke: String = "Loading..."
    }

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        return@withContext try {
            val joke = AppProvider.api.getRandomJoke()
            latestJoke = "${joke.setup}\n${joke.punchline}"
            Result.success()
        } catch (e: Exception) {
            latestJoke = "Error fetching joke: ${e.message}"
            Result.retry()
        }
    }
}