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
import com.example.githubfundamental.ui.ViewFollowers

class FragmentFollowers : Fragment(R.layout.frag_followers_following) {
    private var _binding: FragFollowersFollowingBinding? = null
    private val binding get() = _binding!!
    private lateinit var vmFoll: ViewFollowers
    private lateinit var adapterFoll: RecyclerDetail
    private lateinit var username: String

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val argumen = arguments
        username = argumen?.getString(DetailUserActivity.EXTRA_USERNAME).toString()

        _binding = FragFollowersFollowingBinding.bind(view)
        adapterFoll = RecyclerDetail()
        adapterFoll.notifyDataSetChanged()

        binding.apply {
            rvHome.setHasFixedSize(true)
            rvHome.layoutManager = LinearLayoutManager(activity)
            rvHome.adapter = adapterFoll
        }
        vmFoll = ViewModelProvider(this, ViewModelProvider.NewInstanceFactory()).get(
            ViewFollowers::class.java
        )

        vmFoll.setUserFollowers(username)
        vmFoll.getLoadingState().observe(viewLifecycleOwner, {
            binding.pBar.visibility = if (it) View.VISIBLE else View.GONE
        })
        vmFoll.getCariFollowersUser().observe(viewLifecycleOwner, {
            if (it != null)
                adapterFoll.setListUser(it)
        })
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}