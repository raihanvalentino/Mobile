package com.example.githubfundamental.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.githubfundamental.retrofit.ApiService
import com.example.githubfundamental.dataClass.DetailUser
import com.example.githubfundamental.database.DatabaseUser
import com.example.githubfundamental.database.FavoriteUser
import com.example.githubfundamental.database.FavoriteUserDao
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ViewDetailUser(application: Application) : AndroidViewModel(application) {

    val loading = MutableLiveData<Boolean>()
    val listDetailUserGithub = MutableLiveData<DetailUser>()

    private  var favDao : FavoriteUserDao?
    private var database : DatabaseUser?

    init {
        database = DatabaseUser.getDb(application)
        favDao = database?.userFavDao()
    }

    fun setDetailGithubUser(username: String) {
        loading.value = true

        ApiService.api
            .getDetailUser(username)
            .enqueue(object : Callback<DetailUser> {
                override fun onResponse(
                    call: Call<DetailUser>,
                    response: Response<DetailUser>
                ) {
                    if (response.isSuccessful) {
                        listDetailUserGithub.postValue(response.body())
                    }
                    loading.value = false
                }

                override fun onFailure(call: Call<DetailUser>, t: Throwable) {
                    Log.d("Failure", t.message.toString())
                }
            })
    }

    fun add (login:String , id:Int , avatar_url : String){
        CoroutineScope(Dispatchers.IO).launch {
            val userGithubFav = FavoriteUser(
                login,
                id,
                avatar_url
            )

            favDao?.addToFavorite(userGithubFav)
        }
    }

    suspend fun check(id: Int?) = favDao?.checkFavoriteUser(id!!)

    fun remove (id: Int){
        CoroutineScope(Dispatchers.IO).launch {
            favDao?.removeFromFav(id)
        }
    }

    fun getCariDetailUser(): LiveData<DetailUser> {
        return listDetailUserGithub
    }

    fun getLoadingState(): LiveData<Boolean> {
        return loading
    }
}