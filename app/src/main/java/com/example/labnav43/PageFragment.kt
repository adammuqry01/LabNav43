package com.example.labnav43

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.labnav43.databinding.FragmentPageBinding

class PageFragment : Fragment() {
    private var _binding: FragmentPageBinding? = null
    private val binding get() = _binding!!

    private val viewModel: NavViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPageBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val title = requireArguments().getString(ARG_TITLE) ?: "Untitled"
        val navId = requireArguments().getInt(ARG_NAV_ID)

        binding.tvPage.text = "This is the $title page"

        binding.btnGo.setOnClickListener {
            viewModel.navigateTo(R.id.nav_settings)
        }

        // Modifikasi: tampilkan tombol ke Home saat berada di halaman Profile
        if (navId == R.id.nav_profile) {
            binding.btnGoHome.visibility = View.VISIBLE
            binding.btnGoHome.setOnClickListener {
                viewModel.navigateTo(R.id.nav_home)
            }
        } else {
            binding.btnGoHome.visibility = View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_TITLE = "TITLE"
        private const val ARG_NAV_ID = "NAV_ID"

        fun newInstance(title: String, navId: Int): PageFragment {
            return PageFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TITLE, title)
                    putInt(ARG_NAV_ID, navId)
                }
            }
        }
    }
}