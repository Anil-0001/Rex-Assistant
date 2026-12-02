package com.personal.assistant.core.ml

data class Token(
    val id: Int,
    val text: String,
    val logprob: Float
)

interface TokenGenerator {
    fun generateTokens(input: String, maxTokens: Int): List<Token>
    fun decodeTokens(tokens: List<Token>): String
    fun encodeText(text: String): List<Int>
}

class TinyLlamaTokenGenerator : TokenGenerator {
    private val vocabSize = 32000

    override fun generateTokens(input: String, maxTokens: Int): List<Token> {
        val tokens = mutableListOf<Token>()
        val encoded = encodeText(input)
        
        for (i in 0 until minOf(maxTokens, 100)) {
            val id = (Math.random() * vocabSize).toInt()
            tokens.add(Token(id, decodeToken(id), 0.5f))
        }
        
        return tokens
    }

    override fun decodeTokens(tokens: List<Token>): String {
        return tokens.joinToString("") { it.text }
    }

    override fun encodeText(text: String): List<Int> {
        return text.map { it.code % vocabSize }
    }

    private fun decodeToken(id: Int): String {
        return when (id) {
            0 -> "[PAD]"
            else -> "token_$id"
        }
    }
}
