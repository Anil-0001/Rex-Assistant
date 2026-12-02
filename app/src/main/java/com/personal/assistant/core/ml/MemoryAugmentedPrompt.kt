package com.personal.assistant.core.ml

data class MemoryContext(
    val recentCommands: List<String>,
    val successPatterns: List<String>,
    val userPreferences: Map<String, String>
)

class MemoryAugmentedPrompt {
    fun enrichPrompt(userPrompt: String, context: MemoryContext?): String {
        if (context == null) return userPrompt
        
        val systemContext = buildString {
            append("User history: ")
            append(context.recentCommands.takeLast(3).joinToString(", "))
            append(". ")
            append("Preferences: ")
            append(context.userPreferences.entries.take(2).joinToString(", ") { "${it.key}=${it.value}" })
        }
        
        return "[$systemContext]\n$userPrompt"
    }
}
