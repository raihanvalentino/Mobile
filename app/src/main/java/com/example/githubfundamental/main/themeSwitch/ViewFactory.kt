package com.example.githubfundamental.main.themeSwitch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class ViewFactory (private val pref: SettingPreferenceTheme) :
    ViewModelProvider.NewInstanceFactory() {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ThemeView::class.java)) {
            return ThemeView(pref) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: " + modelClass.name)
    }

}