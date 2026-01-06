package com.example.hybridandroidexpo.channel

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.hybridandroidexpo.R

class ChannelFragment: Fragment() {
    private lateinit var viewModel: ChannelViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_channel, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[ChannelViewModel::class.java]

        viewModel.channels.observe(viewLifecycleOwner) { channels ->
            val channelContainer = view.findViewById<LinearLayout>(R.id.channelContainer)
            channelContainer.removeAllViews()

            channels.forEach { channel ->
                val textView = LayoutInflater.from(requireContext())
                    .inflate(R.layout.item_channel,
                        channelContainer,
                        false) as TextView
                textView.text = channel
                channelContainer.addView(textView)
            }
        }
    }
}