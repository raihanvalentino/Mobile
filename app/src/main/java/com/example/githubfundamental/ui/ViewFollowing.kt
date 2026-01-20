package com.example.githubfundamental.ui

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.githubfundamental.retrofit.ApiService
import com.example.githubfundamental.dataClass.GithubUser
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ViewFollowing : ViewModel() {

    val loading = MutableLiveData<Boolean>()
    val listUserFollowing = MutableLiveData<ArrayList<GithubUser>>()

    fun setUserFollowing(dataFollowing: String) {
        loading.value =true
        ApiService.api
            .getCariDetailUserFollowing(dataFollowing)
            .enqueue(object : Callback<ArrayList<GithubUser>> {
                override fun onResponse(
                    call: Call<ArrayList<GithubUser>>,
                    response: Response<ArrayList<GithubUser>>
                ) {
                    if (response.isSuccessful) {
                        listUserFollowing.postValue(response.body())

                    }
                    loading.value =false
                }

                override fun onFailure(call: Call<ArrayList<GithubUser>>, t: Throwable) {
                    Log.d("Failure", t.message.toString())
                }

            })
    }

    fun getCariFollowingUser(): LiveData<ArrayList<GithubUser>> {
        return listUserFollowing
    }

    fun getLoadingState(): LiveData<Boolean> {
        return loading

    }
}