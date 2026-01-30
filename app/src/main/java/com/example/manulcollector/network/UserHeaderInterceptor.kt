package com.example.manulcollector.network

import com.example.manulcollector.data.dao.UserProfileDao
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class UserHeaderInterceptor(
    private val userProfileDao: UserProfileDao
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val profile = runBlocking {
            userProfileDao.getOnce()
        }

        val request = chain.request().newBuilder()
            .apply {
                if (profile != null) {
                    addHeader("X-User-Name", profile.nickname)
                    addHeader("X-User-Link", profile.avatarUrl)
                }
            }
            .build()

        return chain.proceed(request)
    }
}
