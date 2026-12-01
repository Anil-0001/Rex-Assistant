package com.personal.assistant.ui.memory

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.personal.assistant.data.database.entities.CommandMemory
import com.personal.assistant.databinding.ItemCommandMemoryBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CommandHistoryAdapter(
    private val onDeleteClick: (Long) -> Unit,
    private val onEditClick: (CommandMemory) -> Unit
) : RecyclerView.Adapter<CommandHistoryAdapter.CommandViewHolder>() {

    private var commands: List<CommandMemory> = emptyList()

    fun setCommands(newCommands: List<CommandMemory>) {
        commands = newCommands
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommandViewHolder {
        val binding = ItemCommandMemoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CommandViewHolder(binding, onDeleteClick, onEditClick)
    }

    override fun onBindViewHolder(holder: CommandViewHolder, position: Int) {
        holder.bind(commands[position])
    }

    override fun getItemCount(): Int = commands.size

    class CommandViewHolder(
        private val binding: ItemCommandMemoryBinding,
        private val onDeleteClick: (Long) -> Unit,
        private val onEditClick: (CommandMemory) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(command: CommandMemory) {
            val dateFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
            val dateStr = dateFormat.format(Date(command.timestamp))

            binding.tvCommandText.text = command.command
            binding.tvCommandType.text = "Type: ${command.commandType}"
            binding.tvCommandTime.text = dateStr
            binding.tvCommandResult.text = command.result

            val statusIcon = if (command.success) "✅" else "❌"
            val statusColor = if (command.success) android.graphics.Color.parseColor("#00E676") else android.graphics.Color.parseColor("#FF1A3C")
            binding.tvCommandStatus.text = statusIcon
            binding.tvCommandStatus.setTextColor(statusColor)

            binding.btnDeleteCommand.setOnClickListener {
                onDeleteClick(command.id)
            }

            binding.root.setOnClickListener {
                onEditClick(command)
            }
        }
    }
}
