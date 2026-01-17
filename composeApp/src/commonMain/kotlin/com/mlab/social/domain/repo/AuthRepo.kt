package com.mlab.social.domain.repo

import com.mlab.social.domain.model.UserInfo

interface AuthRepo {
    suspend fun login(userName: String, password: String, rememberMe: Boolean): UserInfo

    suspend fun getUserInfo(): UserInfo
}