package com.example.labnav43

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.labnav43.databinding.FragmentBottomNavBinding

class BottomNavFragment : Fragment() {
    private var _binding: FragmentBottomNavBinding? = null
    private val binding get() = _binding!!

    private val viewModel: NavViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBottomNavBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // User tap item di bottom nav -> beri tahu ViewModel
        binding.bottomNav.setOnItemSelectedListener { item ->
            viewModel.navigateTo(item.itemId)
            true
        }

        // ViewModel berubah (misalnya dari tombol di halaman) -> update highlight
        viewModel.destination.observe(viewLifecycleOwner) { id ->
            if (binding.bottomNav.selectedItemId != id) {
                binding.bottomNav.selectedItemId = id
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}