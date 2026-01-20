package com.example.githubfundamental.ui

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.githubfundamental.dataClass.GithubUser
import com.example.githubfundamental.retrofit.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ViewFollowers : ViewModel() {
    val loading = MutableLiveData<Boolean>()
    val listUserFollowers = MutableLiveData<ArrayList<GithubUser>>()


    fun setUserFollowers(dataFollowers: String) {
        loading.value =true

        ApiService.api
            .getCariDetailUserFollowers(dataFollowers)
            .enqueue(object : Callback<ArrayList<GithubUser>> {

                override fun onResponse(
                    call: Call<ArrayList<GithubUser>>,
                    response: Response<ArrayList<GithubUser>>

                ) {
                    if (response.isSuccessful) {
                        listUserFollowers.postValue(response.body())

                    }
                    loading.value = false
                }

                override fun onFailure(call: Call<ArrayList<GithubUser>>, t: Throwable) {
                    Log.d("Failure", t.message.toString())
                }

            })
    }

    fun getCariFollowersUser(): LiveData<ArrayList<GithubUser>> {

        return listUserFollowers
    }

    fun getLoadingState(): LiveData<Boolean> {
        return loading

    }
}