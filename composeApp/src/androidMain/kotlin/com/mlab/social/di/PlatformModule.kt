package com.mlab.social.di

import com.mlab.social.data.getAppDatabaseBuilder
import com.mlab.social.data.getGeoDatabaseBuilder
import com.mlab.social.data.local.AppDatabase
import com.mlab.social.data.local.GeoDatabase
import com.mlab.social.data.local.buildOnCommon
import org.koin.dsl.module

actual fun platformModule() = module {
    single<AppDatabase> {
        getAppDatabaseBuilder(get())
            .buildOnCommon()
    }
    single<GeoDatabase> {
        getGeoDatabaseBuilder(get())
            .buildOnCommon()
    }
}