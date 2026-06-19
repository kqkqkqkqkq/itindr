package com.example.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import com.example.datastore.entity.ItindrDataDso
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ItindrStore @Inject constructor(
    private val context: Context,
) {

    private val Context.itindrStore by dataStore(
        fileName = ITINDR_PREFERENCES_STORE,
        serializer = ItindrPreferencesSerializer,
    )

    val itindrStore: DataStore<ItindrDataDso> by lazy {
        context.itindrStore
    }

    companion object {
        const val ITINDR_PREFERENCES_STORE = "ITINDR_STORE"
    }
}
