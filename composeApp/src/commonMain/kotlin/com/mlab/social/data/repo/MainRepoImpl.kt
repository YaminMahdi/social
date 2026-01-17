package com.mlab.social.data.repo

import com.mlab.social.data.local.AppDatabase
import com.mlab.social.domain.repo.MainRepo
import io.ktor.client.HttpClient

class MainRepoImpl(
    private val ktorClient: HttpClient,
    database: AppDatabase
) : MainRepo {

}