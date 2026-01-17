package com.mlab.social.data.local.dao

import androidx.room.*
import com.mlab.social.data.local.entities.SocialEntity
import com.mlab.social.data.local.entities.relational.SocialWithBeneficiary
import com.mlab.social.domain.model.enums.SocialType
import com.mlab.social.domain.model.enums.SyncStatus
import com.mlab.social.presentation.base.Info

@Dao
interface SocialDao {

    @Transaction
    suspend fun upsert(attendance: SocialEntity): Info {
        val existingSocial = getSocial(
            beneficiaryId = attendance.beneficiaryId,
            date = attendance.date,
            type = attendance.type
        )
        if (existingSocial?.status?.isSynced() == true)
            error("Already synced for this date")
        val info = if (existingSocial != null) {
            updateSocial(attendance.copy(id = existingSocial.id)).toLong() to Info("Social updated")
        }
        else {
            insertSocial(attendance) to Info("Social saved")
        }
        if (info.first == -1L) error("Couldn't save attendance")
        return info.second
    }

    @Query("SELECT * FROM attendance WHERE beneficiaryId = :beneficiaryId AND date = :date AND type = :type LIMIT 1")
    suspend fun getSocial(
        beneficiaryId: Int,
        date: String,
        type: SocialType
    ): SocialEntity?

    @Transaction
    @Query("""
        SELECT attendance.* FROM attendance 
        INNER JOIN beneficiary 
        ON attendance.beneficiaryId = beneficiary.id 
        WHERE attendance.date = :date 
        AND attendance.type = :type
        AND beneficiary.bomaId = :bomaId
    """)
    @RewriteQueriesToDropUnusedColumns
    suspend fun getAllSocial(bomaId: Int, date: String, type: SocialType): List<SocialWithBeneficiary>

    @Query("SELECT * FROM attendance WHERE status != 'Synced' AND type = :type")
    suspend fun getAllUnSyncedSocial(type: SocialType): List<SocialEntity>

    @Query("SELECT * FROM attendance WHERE status != 'Synced' AND date = :date AND type = :type")
    suspend fun getAllUnSyncedSocial(date: String, type: SocialType): List<SocialEntity>

    @Query("""
        SELECT attendance.* FROM attendance 
        INNER JOIN beneficiary 
        ON attendance.beneficiaryId = beneficiary.id 
        WHERE attendance.status != 'Synced' 
        AND attendance.date = :date 
        AND attendance.type = :type
        AND beneficiary.bomaId = :bomaId
        """)
    @RewriteQueriesToDropUnusedColumns
    suspend fun getAllUnSyncedSocial(bomaId: Int, date: String, type: SocialType): List<SocialEntity>

    @Query("UPDATE attendance SET status = :status, message = :message WHERE id IN (:attendanceIds)")
    suspend fun updateStatusForSocialIds(attendanceIds: List<Long>, status: SyncStatus, message: String? = null)

    @Update
    suspend fun updateSocial(attendance: SocialEntity): Int

    @Insert
    suspend fun insertSocial(attendance: SocialEntity): Long

    @Query("SELECT COUNT(*) FROM attendance WHERE type = :type")
    suspend fun getSocialCount(type: SocialType): Int

    @Query("SELECT COUNT(*) FROM attendance WHERE date = :date AND type = :type")
    suspend fun getSocialCount(date: String, type: SocialType): Int

    @Query("SELECT COUNT(*) FROM attendance WHERE status == 'Synced' AND type = :type")
    suspend fun getSyncedSocialCount(type: SocialType): Int

    @Query("SELECT COUNT(*) FROM attendance WHERE status == 'Synced' AND date = :date AND type = :type")
    suspend fun getSyncedSocialCount(date: String, type: SocialType): Int

    @Query("SELECT COUNT(*) FROM attendance WHERE status != 'Synced' AND type = :type")
    suspend fun getUnSyncedSocialCount(type: SocialType): Int

    @Query("SELECT COUNT(*) FROM attendance WHERE date = :date AND status != 'Synced' AND type = :type")
    suspend fun getUnSyncedSocialCount(date: String, type: SocialType): Int
}