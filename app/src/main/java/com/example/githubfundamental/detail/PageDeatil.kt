package com.example.githubfundamental.detail

import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.githubfundamental.main.fragment.FragmentFollowers
import com.example.githubfundamental.main.fragment.FragmentFollowing


class PageDeatil (activity: FragmentActivity, data:Bundle) : FragmentStateAdapter(activity){

    private var fragmentBundle :  Bundle

    init {
        fragmentBundle = data
    }

    override fun getItemCount(): Int = 2

    override fun createFragment(position : Int): Fragment{

        var fragment : Fragment? = null

        val _FollowingFragment = FragmentFollowing()
        val _FollowersFragment = FragmentFollowers()

        _FollowingFragment.arguments = this.fragmentBundle
        _FollowersFragment.arguments= this.fragmentBundle

        when (position){
            0 -> fragment =_FollowersFragment
            1 -> fragment = _FollowingFragment
        }
        return fragment as Fragment
    }
}
