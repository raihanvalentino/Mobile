package com.example.githubfundamental.main

import android.content.Intent
import android.os.Bundle
import android.view.KeyEvent
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.githubfundamental.detail.DetailUserActivity
import com.example.githubfundamental.detail.DetailUserActivity.Companion.EXTRA_AVATAR
import com.example.githubfundamental.detail.DetailUserActivity.Companion.EXTRA_ID
import com.example.githubfundamental.R
import com.example.githubfundamental.detail.RecyclerDetail
import com.example.githubfundamental.dataClass.GithubUser
import com.example.githubfundamental.databinding.ActivityMainBinding
import com.example.githubfundamental.main.themeSwitch.SettingPreferenceTheme
import com.example.githubfundamental.main.themeSwitch.ThemeActivity
import com.example.githubfundamental.main.themeSwitch.ThemeView
import com.example.githubfundamental.main.themeSwitch.ViewFactory
import com.example.githubfundamental.main.themeSwitch.dataStore
import com.example.githubfundamental.ui.ViewMain


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var view: ViewMain
    private lateinit var recycler: RecyclerDetail

    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityMainBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        recycler = RecyclerDetail()
        recycler.setOnItemClickCallback(object : RecyclerDetail.OnItemClickCallback {
            override fun onItemClicked(data: GithubUser) {

                val bundleMain = Bundle()
                bundleMain.putInt(EXTRA_ID, data.id)
                bundleMain.putString(EXTRA_USERNAME, data.login)
                bundleMain.putString(EXTRA_AVATAR , data.avatar_url)

                val detailIntent = Intent(this@MainActivity, DetailUserActivity::class.java)
                detailIntent.putExtras(bundleMain)
                startActivity(detailIntent)
            }
        })

        view = ViewModelProvider(this).get(ViewMain::class.java)

        binding.apply {
            rvHome.layoutManager = LinearLayoutManager(this@MainActivity)
            rvHome.setHasFixedSize(true)
            rvHome.adapter = recycler


            btnCari.setOnClickListener {
                cariUser()
            }
            etEdit.setOnKeyListener { v, keyCode, event ->
                if (event.action == KeyEvent.ACTION_DOWN && keyCode == KeyEvent.KEYCODE_ENTER) {
                    cariUser()
                    return@setOnKeyListener true
                }
                return@setOnKeyListener false
            }
            view.loading.value = true
            cariUserDefault()


        }
        view.getLoadingState().observe(this){
            binding.pBar.visibility = if (it)View.VISIBLE else View.GONE
        }
        view.getCariGithubUser().observe(this, {
            if (it != null){
                recycler.setListUser(it)
            }
        })
        theme()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu , menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId){
            R.id.menu_fav -> {
                Intent(this, FavoriteActivity::class.java).also {
                    startActivity(it)
                }
                true
            }
            R.id.menu_theme->{
                Intent(this, ThemeActivity::class.java).also{
                    startActivity(it)
                }
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    fun cariUserDefault(){
        view.setGithubUser("GET")
    }

    private fun theme() {
        val pref = SettingPreferenceTheme.getInstance(dataStore)
        val vmTheme =
            ViewModelProvider(this, ViewFactory(pref)).get(ThemeView::class.java)

        vmTheme.getThemeSettings().observe(
            this
        ) { isDarkModeActive: Boolean ->
            if (isDarkModeActive) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
    }

    fun cariUser(){
        binding.apply{
            val kataBenda = etEdit.text.toString()
            if (kataBenda != null)
                view.loading.value = true
            else
                view.loading.value = false
            view.setGithubUser(kataBenda)
        }
    }


    companion object {
        const val EXTRA_USERNAME = "extra_username"
    }

}