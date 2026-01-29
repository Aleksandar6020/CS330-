package com.example.manulcollector.network

import com.example.manulcollector.network.dto.ManulPostDto
import com.example.manulcollector.network.dto.UserProfileDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<ManulPostDto>

    @POST("posts")
    suspend fun createPost(@Body post: ManulPostDto): ManulPostDto

    @PUT("posts/{id}")
    suspend fun updatePost(@Path("id") id: Int, @Body post: ManulPostDto): ManulPostDto

    @DELETE("posts/{id}")
    suspend fun deletePost(@Path("id") id: Int)

    @GET("profile")
    suspend fun getProfile(): UserProfileDto

    @PUT("profile")
    suspend fun updateProfile(@Body profile: UserProfileDto): UserProfileDto
}
