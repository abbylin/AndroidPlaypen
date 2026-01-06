package com.example.hybridandroidexpo.channel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ChannelViewModel : ViewModel() {
    private val _channels = MutableLiveData<List<String>>()
    val channels: MutableLiveData<List<String>> = _channels

    init {
        loadChannels()
    }

    fun loadChannels() {
        _channels.value = listOf("频道1", "频道2", "频道3", "频道4", "频道5",
            "频道6", "频道7", "频道8", "频道9", "频道10")
    }
}