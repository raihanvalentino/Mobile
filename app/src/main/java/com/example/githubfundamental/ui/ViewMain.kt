package com.example.githubfundamental.ui

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.githubfundamental.dataClass.GithubUser
import com.example.githubfundamental.dataClass.UserResponse
import com.example.githubfundamental.retrofit.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class ViewMain : ViewModel() {

    val loading = MutableLiveData<Boolean>()
    val listUser = MutableLiveData<ArrayList<GithubUser>>()


    fun setGithubUser(name : String){
        loading.value =true
        ApiService.api
            .getCariUser(name)
            .enqueue(object : Callback<UserResponse>{
                override fun onResponse(
                    call: Call<UserResponse>,
                    response: Response<UserResponse>

                ) {

                    if (response.isSuccessful) {
                        listUser.postValue(response.body()?.items)
                    }

                    loading.value =false
                }
                override fun onFailure(call: Call<UserResponse>, t: Throwable) {

                    Log.d("Failure", t.message.toString())
                }
            })
    }


    fun getCariGithubUser() : LiveData<ArrayList<GithubUser>>{

        return listUser
    }


    fun getLoadingState() : LiveData<Boolean> {

        return loading

    }
}
