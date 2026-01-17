package com.mlab.social.data.local.entities.relational

import androidx.room.Embedded
import androidx.room.Relation
import com.mlab.social.data.local.entities.SocialEntity
import com.mlab.social.data.local.entities.BeneficiaryEntity

data class SocialWithBeneficiary(
    @Embedded
    val attendance: SocialEntity,
    @Relation(
        parentColumn = "beneficiaryId",
        entityColumn = "id"
    )
    val beneficiary: BeneficiaryEntity
)
