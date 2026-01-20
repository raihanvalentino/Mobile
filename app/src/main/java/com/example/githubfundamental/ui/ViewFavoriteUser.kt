package com.example.githubfundamental.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.githubfundamental.database.DatabaseUser
import com.example.githubfundamental.database.FavoriteUser
import com.example.githubfundamental.database.FavoriteUserDao

class ViewFavoriteUser(application: Application) : AndroidViewModel(application) {

    private var database : DatabaseUser?
    private  var favDao : FavoriteUserDao?


    fun getFavoriteUsers() : LiveData<List<FavoriteUser>>? {
        return favDao?.getFavoriteUsers()
    }

    init {
        database = DatabaseUser.getDb(application)
        favDao = database?.userFavDao()
    }
}