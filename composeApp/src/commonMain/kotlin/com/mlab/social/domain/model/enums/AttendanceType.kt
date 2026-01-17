package com.mlab.social.domain.model.enums

enum class SocialType {
    General,
    Training;

    val isGeneral
        get() = this == General
    val isTraining
        get() = this == Training
}