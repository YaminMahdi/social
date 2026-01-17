package com.mlab.social.data.local

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import com.mlab.social.data.local.dao.SocialDao
import com.mlab.social.data.local.dao.BeneficiaryDao
import com.mlab.social.data.local.entities.SocialEntity
import com.mlab.social.data.local.entities.BeneficiaryEntity
import com.mlab.social.data.local.entities.BomaEntity

@Database(entities = [
    BeneficiaryEntity::class,
    SocialEntity::class,
    BomaEntity::class],
    version = 1)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun beneficiaryDao(): BeneficiaryDao
    abstract fun attendanceDao(): SocialDao
}

// The Room compiler generates the `actual` implementations.
@Suppress("KotlinNoActualForExpect")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}