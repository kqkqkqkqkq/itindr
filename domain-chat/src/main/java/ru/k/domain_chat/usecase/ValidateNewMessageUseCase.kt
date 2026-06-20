package ru.k.domain_chat.usecase

class ValidateNewMessageUseCase {

    operator fun invoke(message: String): String {
        val newMessage = message.trim()

        require(newMessage.isNotEmpty()) { "Message cannot be empty" }
        require(newMessage.length <= MAX_LENGTH) { "Message length cannot exceed $MAX_LENGTH characters" }
        require(hasValidLineCount(newMessage)) { "Message cannot contain more than two lines" }
        require(!hasConsecutiveSameCharacters(newMessage)) { "Message contains too many repeating characters" }
        require(!hasHtml(newMessage)) { "Message cannot contain HTML tags" }

        return newMessage
    }

    private fun hasValidLineCount(message: String): Boolean {
        return !Regex("(\\r?\\n[\\t ]*){2,}\\r?\\n").containsMatchIn(message)
    }

    private fun hasConsecutiveSameCharacters(message: String): Boolean {
        val regex = Regex("(.)\\1{${MAX_REPEATED_COUNT - 1},}")
        return regex.containsMatchIn(message)
    }

    private fun hasHtml(message: String): Boolean {
        val regex = Regex(HTML_REGEX)
        return regex.containsMatchIn(message)
    }

    companion object {
        const val HTML_REGEX = "<[^>]*>"
        const val MAX_LENGTH = 250
        const val MAX_REPEATED_COUNT = 10
    }
}
