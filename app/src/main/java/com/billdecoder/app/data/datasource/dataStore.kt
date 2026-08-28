package com.billdecoder.app.data.datasource

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore by preferencesDataStore(name = "billdecoder_store")
