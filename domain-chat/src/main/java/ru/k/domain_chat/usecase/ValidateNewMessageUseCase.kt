package ru.k.domain_chat.usecase

class ValidateNewMessageUseCase {
    operator fun invoke(message: String): String {
        val newMessage = message.trim()
        require(newMessage.length > MAX_LENGTH) { "Message cannot had more then $MAX_LENGTH characters" }
        require(hasTwoLines(message)) {""}
        require(hasSameCharacters(message)) { "" }
        require(hasHtml(message)) {""}
        return newMessage
    }

    private fun hasTwoLines(message: String): Boolean {
        return false
    }

    private fun hasSameCharacters(message: String): Boolean {
        return false
    }

    private fun hasHtml(message: String): Boolean {
        return false
    }

    companion object {
//        const val HTML_REGEX = "<\/?[^>]+>"
        const val MAX_LENGTH = 250
    }
}
