package com.shiv.randomstringgenerator.data.datasource

import android.content.ContentResolver
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.annotation.RequiresApi
import com.shiv.randomstringgenerator.domain.model.RandomString
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject

class RandomStringContentProviderDataSource(private val contentResolver: ContentResolver) {

    companion object {
        private const val TAG = "ContentProvider"
        private const val CONTENT_URI = "content://com.iav.contestdataprovider/text"
        private const val COLUMN_DATA = "data"
        private const val JSON_RANDOM_TEXT = "randomText"
        private const val JSON_VALUE = "value"
        private const val JSON_LENGTH = "length"
        private const val JSON_CREATED = "created"
    }

    private val uri: Uri = Uri.parse(CONTENT_URI)
    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun getRandomString(length: Int): Result<RandomString> = withContext(Dispatchers.IO) {
        return@withContext try {
            val args = Bundle().apply {
                putInt(ContentResolver.QUERY_ARG_LIMIT, length)
            }

            contentResolver.query(uri, null, args, null)?.use { cursor ->
                if (cursor.moveToFirst()) {
                    val jsonStr = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATA))
                    val jsonObj = JSONObject(jsonStr).getJSONObject(JSON_RANDOM_TEXT)
                    Result.success(
                        RandomString(
                            value = jsonObj.getString(JSON_VALUE),
                            length = jsonObj.getInt(JSON_LENGTH),
                            created = jsonObj.getString(JSON_CREATED)
                        )
                    )
                } else {
                    Result.failure(Exception("Empty result"))
                }
            } ?: Result.failure(Exception("Cursor is null"))
        } catch (e: Exception) {
            Log.e(TAG, "Failed to get string", e)
            Result.failure(e)
        }
    }
}
