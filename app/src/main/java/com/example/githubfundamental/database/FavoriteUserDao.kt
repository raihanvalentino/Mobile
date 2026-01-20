package com.example.githubfundamental.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface FavoriteUserDao {
    @Insert
    suspend fun  addToFavorite(favUsers: FavoriteUser)

    @Query ("SELECT count (*) FROM favorite_users WHERE favorite_users.id = :id")
    suspend fun checkFavoriteUser(id:Int) : Int


    @Query("DELETE FROM favorite_users WHERE favorite_users.id = :id")
    suspend fun removeFromFav(id: Int): Int

    @Query("SELECT * FROM favorite_users ")
    fun getFavoriteUsers ():LiveData<List<FavoriteUser>>


}