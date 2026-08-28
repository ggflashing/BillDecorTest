package com.billdecoder.app.data.datasource

import com.billdecoder.app.connect_api_Retrofit.ServisApi
import javax.inject.Inject


class BillRetrofit @Inject constructor(
    private val api: ServisApi
)
