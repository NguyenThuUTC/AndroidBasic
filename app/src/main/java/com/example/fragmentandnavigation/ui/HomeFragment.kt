package com.example.fragmentandnavigation.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.fragmentandnavigation.R
import com.example.fragmentandnavigation.databinding.FragmentHomeBinding

//ctrl+alt+o -> remove import khong su dung
class HomeFragment : Fragment() {

    private var binding: FragmentHomeBinding? = null
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentHomeBinding.inflate(layoutInflater)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        //alt+enter
        binding?.btnGotoDetail?.setOnClickListener {
            findNavController().navigate(
                R.id.detailFragment
            )
        }

    }
}