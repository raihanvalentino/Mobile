package com.example.githubfundamental.main

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.githubfundamental.detail.DetailUserActivity
import com.example.githubfundamental.detail.RecyclerDetail
import com.example.githubfundamental.dataClass.GithubUser
import com.example.githubfundamental.database.FavoriteUser
import com.example.githubfundamental.databinding.ActivityFavorBinding
import com.example.githubfundamental.ui.ViewFavoriteUser

class FavoriteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavorBinding
    private lateinit var recycler: RecyclerDetail
    private lateinit var favUser: ViewFavoriteUser

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFavorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        recycler = RecyclerDetail()
        favUser = ViewModelProvider(this).get(ViewFavoriteUser::class.java)

        recycler.setOnItemClickCallback(object : RecyclerDetail.OnItemClickCallback {
            override fun onItemClicked(data: GithubUser) {

                val bundleMain = Bundle()
                bundleMain.putInt(DetailUserActivity.EXTRA_ID, data.id)
                bundleMain.putString(MainActivity.EXTRA_USERNAME, data.login)
                bundleMain.putString(DetailUserActivity.EXTRA_AVATAR, data.avatar_url)

                val FavIntentUser =
                    Intent(this@FavoriteActivity, DetailUserActivity::class.java)
                FavIntentUser.putExtras(bundleMain)
                startActivity(FavIntentUser)
            }
        })

        binding.apply {
            rvFavorite.setHasFixedSize(true)
            rvFavorite.layoutManager = LinearLayoutManager(this@FavoriteActivity)
            rvFavorite.adapter = recycler
        }
        favUser.getFavoriteUsers()?.observe(this, {
            if (it != null) {
                val lisstFav = mapList (it)
                recycler.setListUser(lisstFav)
            }
        })

    }

    private fun mapList(users: List<FavoriteUser>): ArrayList<GithubUser> {
        val listGithubUser = ArrayList<GithubUser>()
        for (user in users){
            val userFavMapped = GithubUser(
                user.login,
                user.avatar_url,
                user.id
            )
            listGithubUser.add(userFavMapped)

        }
        return listGithubUser
    }
}