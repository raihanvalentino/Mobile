package com.example.githubfundamental.main.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.githubfundamental.R
import com.example.githubfundamental.detail.DetailUserActivity
import com.example.githubfundamental.detail.RecyclerDetail
import com.example.githubfundamental.databinding.FragFollowersFollowingBinding
import com.example.githubfundamental.ui.ViewFollowing

class FragmentFollowing : Fragment(R.layout.frag_followers_following) {

    private val binding get() = _binding!!
    private var _binding: FragFollowersFollowingBinding? = null
    private lateinit var following : ViewFollowing
    private lateinit var username : String
    private lateinit var recycler : RecyclerDetail


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val argumen = arguments

        username = argumen?.getString(DetailUserActivity.EXTRA_USERNAME).toString()
        _binding = FragFollowersFollowingBinding.bind(view)
        recycler = RecyclerDetail()

        binding.apply {
            rvHome.setHasFixedSize(true)
            rvHome.layoutManager = LinearLayoutManager(activity)
            rvHome.adapter = recycler
        }

        following = ViewModelProvider(this, ViewModelProvider.NewInstanceFactory()).get(
            ViewFollowing::class.java)

        following.setUserFollowing(username)
        following.getLoadingState().observe(viewLifecycleOwner){
            binding.pBar.visibility = if (it) View.VISIBLE else View.GONE
        }

        following.getCariFollowingUser().observe(viewLifecycleOwner,{
            if (it != null)
                recycler.setListUser(it)

        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}