package com.example.githubfundamental.retrofit

import com.example.githubfundamental.dataClass.DetailUser
import com.example.githubfundamental.dataClass.GithubUser
import com.example.githubfundamental.dataClass.UserResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiConfig {
    @GET("search/users")
    fun getCariUser(
        @Query("q") query : String
    ): Call<UserResponse>

    @GET("users/{username}")
    fun getDetailUser(
        @Path("username") username : String
    ): Call<DetailUser>

    @GET("users/{username}/followers")
    fun getCariDetailUserFollowers(
        @Path("username") username: String
    ): Call<ArrayList<GithubUser>>

    @GET("users/{username}/following")
    fun getCariDetailUserFollowing(
        @Path("username") username: String
    ): Call<ArrayList<GithubUser>>
}