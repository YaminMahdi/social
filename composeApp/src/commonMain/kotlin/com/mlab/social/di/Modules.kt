package com.mlab.social.di

import com.mlab.social.data.local.LocalSettings
import com.mlab.social.data.repo.AuthRepoImpl
import com.mlab.social.data.repo.MainRepoImpl
import com.mlab.social.domain.network.ConnectionListener
import com.mlab.social.domain.repo.AuthRepo
import com.mlab.social.domain.repo.MainRepo
import com.mlab.social.presentation.AuthViewModel
import com.mlab.social.presentation.MainViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect fun platformModule(): Module

val viewModelModule = module {
    viewModelOf(::AuthViewModel)
    viewModelOf(::MainViewModel)
}

val dataModule = module {
    singleOf(::AuthRepoImpl) bind AuthRepo::class
    singleOf(::MainRepoImpl) bind MainRepo::class
}

val instantModule = module(createdAtStart = true) {
    singleOf(::LocalSettings)
    singleOf(::ConnectionListener)
}

val appModules = listOf(
    platformModule(),
    viewModelModule,
    dataModule,
    instantModule,
    networkModule,
)

