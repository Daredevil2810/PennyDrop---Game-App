package com.example.pennydrop.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.pennydrop.R
import com.example.pennydrop.databinding.FragmentPickPlayersBinding
import com.example.pennydrop.viewmodels.PickPlayersViewModel
import com.example.pennydrop.viewmodels.GameViewModel

class PickPlayersFragment : Fragment() {

    private var _binding: FragmentPickPlayersBinding? = null
    private val binding get() = _binding!!

    private val pickPlayersViewModel by activityViewModels<PickPlayersViewModel>()
    private val gameViewModel by activityViewModels<GameViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPickPlayersBinding.inflate(inflater, container, false).apply {
            vm = pickPlayersViewModel
        }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonPlayGame.setOnClickListener {
            gameViewModel.startGame(
                pickPlayersViewModel.player.value?.filter { newPlayer ->
                    newPlayer.isIncluded.get()
                }?.map { newPlayer -> newPlayer.toPlayer() } ?: emptyList()
            )

            findNavController().navigate(R.id.gameFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}