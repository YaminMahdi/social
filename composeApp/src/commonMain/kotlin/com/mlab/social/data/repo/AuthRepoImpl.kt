package com.mlab.social.data.repo

import com.mlab.social.data.local.LocalSettings
import com.mlab.social.data.romote.dto.request.LoginRequestDto
import com.mlab.social.data.romote.dto.response.LoginDto
import com.mlab.social.data.romote.dto.response.UserDto
import com.mlab.social.domain.mapper.toDomain
import com.mlab.social.domain.model.enums.UserStatus
import com.mlab.social.domain.model.UserInfo
import com.mlab.social.domain.network.processGetRequest
import com.mlab.social.domain.network.processPostRequest
import com.mlab.social.domain.repo.AuthRepo
import com.mlab.social.utils.isFalse
import com.mlab.social.utils.isMinusOne
import com.mlab.social.utils.orMinusOne
import io.ktor.client.HttpClient

class AuthRepoImpl(
    private val ktorClient: HttpClient,
    private val settings: LocalSettings
) : AuthRepo {
    override suspend fun login(
        userName: String,
        password: String,
        rememberMe: Boolean
    ): UserInfo {
        val response = ktorClient.processPostRequest<LoginDto>(
            url = "mis_auth/auth/mobile/login",
            body = LoginRequestDto(
                userName = userName,
                password = password
            )
        )
        if (response.status != UserStatus.ACTIVE)
            error("User is not active")
        if (response.operationResult.isFalse())
            error(response.errorMsg ?: "Login failed")
        settings.token = response.token
        return getUserInfo().also { user ->
            settings.userInfo = user.copy(
                userName = user.userName.ifBlank { userName },
                id = response.id.orMinusOne().takeIf { user.id.isMinusOne() } ?: user.id,
                password = password.takeIf { rememberMe }.orEmpty(),
                status = response.status.takeIf { user.status.isInactive() } ?: user.status
            )
        }
    }

    override suspend fun getUserInfo(): UserInfo {
        val response = ktorClient.processGetRequest<UserDto>("mis_auth/auth/extract")
        response.data ?: error("User not found")
//        if (response.data.status != StatusEnum.ACTIVE)
//            error("User is not active")
        return response.data.toDomain()
    }
}