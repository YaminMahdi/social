package com.mlab.social.domain.mapper

import com.mlab.social.data.romote.dto.response.UserDto
import com.mlab.social.domain.model.UserInfo
import com.mlab.social.domain.model.enums.UserStatus
import com.mlab.social.utils.orMinusOne

fun UserDto.Info.toDomain() = UserInfo(
    userName = userName.orEmpty(),
    email = email.orEmpty(),
    fullName = fullName.orEmpty(),
    id = id.orMinusOne(),
    role = role.orEmpty(),
    status = status ?: UserStatus.INACTIVE
)