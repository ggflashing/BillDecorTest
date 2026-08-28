package com.billdecoder.app.data.data_repository

import com.billdecoder.app.data.datasource.BillRetrofit
import com.billdecoder.app.domain.repository.BillRepositoryDomain
import javax.inject.Inject


class BillRepository @Inject constructor(
    private val billRetrofit: BillRetrofit
) : BillRepositoryDomain
