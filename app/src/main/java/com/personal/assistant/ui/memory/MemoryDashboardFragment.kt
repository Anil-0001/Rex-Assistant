package com.personal.assistant.ui.memory

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.personal.assistant.R
import com.personal.assistant.data.database.RexDatabase
import com.personal.assistant.data.repository.MemoryRepository
import com.personal.assistant.viewmodel.MemoryViewModel
import kotlinx.coroutines.launch

class MemoryDashboardFragment : Fragment() {

    private var rvCommandHistory: RecyclerView? = null
    private lateinit var viewModel: MemoryViewModel
    private lateinit var adapter: CommandHistoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_memory_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvCommandHistory = view.findViewById(R.id.rvCommandHistory)

        setupViewModel()
        setupRecyclerView()
        setupClickListeners(view)
        loadData()
    }

    private fun setupViewModel() {
        val database = RexDatabase.getDatabase(requireContext())
        val repository = MemoryRepository(database.commandMemoryDao())
        val factory = MemoryViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory).get(MemoryViewModel::class.java)
    }

    private fun setupRecyclerView() {
        adapter = CommandHistoryAdapter(
            onDeleteClick = { commandId ->
                showDeleteConfirmation(commandId)
            },
            onEditClick = { command ->
                Toast.makeText(requireContext(), "Edit: ${command.command}", Toast.LENGTH_SHORT).show()
            }
        )
        rvCommandHistory?.layoutManager = LinearLayoutManager(requireContext())
        rvCommandHistory?.adapter = adapter
    }

    private fun setupClickListeners(view: View) {
        view.findViewById<View>(R.id.btnCloseMemory).setOnClickListener {
            parentFragmentManager.popBackStack()
            view.rootView.findViewById<android.view.View>(R.id.fragmentMemoryContainer)?.visibility = android.view.View.GONE
            view.rootView.findViewById<android.view.View>(R.id.cardResponse)?.visibility = android.view.View.VISIBLE
        }

        view.findViewById<View>(R.id.btnClearAllMemory).setOnClickListener {
            showClearAllConfirmation()
        }

        view.findViewById<View>(R.id.btnExportMemory).setOnClickListener {
            exportMemory()
        }

        val etSearchCommands = view.findViewById<android.widget.EditText>(R.id.etSearchCommands)
        etSearchCommands.setOnEditorActionListener { _, _, _ ->
            val query = etSearchCommands.text.toString()
            if (query.isNotEmpty()) {
                viewModel.searchCommands(query)
            } else {
                viewModel.loadLatestCommands()
            }
            true
        }
    }

    private fun loadData() {
        viewModel.loadLatestCommands(100)

        lifecycleScope.launch {
            viewModel.commands.collect { commands ->
                adapter.setCommands(commands)
            }
        }

        val tvTotalCount = view?.findViewById<android.widget.TextView>(R.id.tvTotalCount)
        lifecycleScope.launch {
            viewModel.totalCount.collect { count ->
                tvTotalCount?.text = count.toString()
            }
        }

        val tvSuccessRate = view?.findViewById<android.widget.TextView>(R.id.tvSuccessRate)
        lifecycleScope.launch {
            viewModel.successRate.collect { rate ->
                tvSuccessRate?.text = String.format("%.1f%%", rate)
            }
        }
    }

    private fun showDeleteConfirmation(commandId: Long) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Command")
            .setMessage("Are you sure you want to delete this command?")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteCommand(commandId)
                Toast.makeText(requireContext(), "Command deleted", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showClearAllConfirmation() {
        AlertDialog.Builder(requireContext())
            .setTitle("Clear All Memory")
            .setMessage("This will permanently delete all command history. This cannot be undone.")
            .setPositiveButton("Clear All") { _, _ ->
                viewModel.deleteAllCommands()
                Toast.makeText(requireContext(), "All memory cleared", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun exportMemory() {
        viewModel.loadLatestCommands(Int.MAX_VALUE)
        Toast.makeText(requireContext(), "Export functionality coming in Phase 5.1", Toast.LENGTH_SHORT).show()
    }
}

class MemoryViewModelFactory(private val repository: MemoryRepository) : androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MemoryViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MemoryViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
