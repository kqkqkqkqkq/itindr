package ru.k.domain_chat.usecase

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.shouldBe

class ValidateNewMessageUseCaseTest : BehaviorSpec({
    val validateMessage = ValidateNewMessageUseCase()

    Given("A valid chat message") {

        When("the message is normal text within limits") {
            val result = validateMessage("Hello world!")

            Then("it should return the trimmed message") {
                result shouldBe "Hello world!"
            }
        }

        When("the message has exactly two lines") {
            val result = validateMessage("First line\nSecond line")

            Then("it should successfully validate and return it") {
                result shouldBe "First line\nSecond line"
            }
        }

        When("the message has exactly maximum allowed length") {
            val exactlyMaxText = "abc".repeat(ValidateNewMessageUseCase.MAX_LENGTH / 3)
            val result = validateMessage(exactlyMaxText)

            Then("it should be allowed and returned") {
                result shouldBe exactlyMaxText
            }
        }

        When("the message has spaces") {
            val result = validateMessage("    First line    ")

            Then("it should return the trimmed message") {
                result shouldBe "First line"
            }
        }

        When("the message has 2 new lines") {
            val multiLineText = "Line 1\n\nLine 2\nLine 3"
            val result = validateMessage(multiLineText)

            Then("it should be allowed and returned") {
                result shouldBe multiLineText
            }
        }
    }

    Given("An invalid chat message") {

        When("the message is completely empty") {
            val exception = shouldThrow<IllegalArgumentException> { validateMessage("") }

            Then("it should throw exception with empty error message") {
                exception.message shouldBe "Message cannot be empty"
            }
        }

        When("the message contains only whitespaces") {
            val exception = shouldThrow<IllegalArgumentException> { validateMessage("   ") }

            Then("it should trim it and throw empty error message") {
                exception.message shouldBe "Message cannot be empty"
            }
        }

        When("the message exceeds the maximum allowed length") {
            val tooLongText = "a".repeat(ValidateNewMessageUseCase.MAX_LENGTH + 1)
            val exception = shouldThrow<IllegalArgumentException> { validateMessage(tooLongText) }

            Then("it should throw length restriction error message") {
                exception.message shouldBe "Message length cannot exceed ${ValidateNewMessageUseCase.MAX_LENGTH} characters"
            }
        }

        When("the message contains more than two lines") {
            val multiLineText = "Line 1\n\n\nLine 2\nLine 3"
            val exception = shouldThrow<IllegalArgumentException> { validateMessage(multiLineText) }

            Then("it should throw line count error message") {
                exception.message shouldBe "Message cannot contain more than two lines"
            }
        }

        When("the message has too many consecutive repeating characters") {
            val spamText = "test" + "a".repeat(ValidateNewMessageUseCase.MAX_REPEATED_COUNT) + "test"
            val exception = shouldThrow<IllegalArgumentException> { validateMessage(spamText) }

            Then("it should throw spam protection error message") {
                exception.message shouldBe "Message contains too many repeating characters"
            }
        }

        When("the message contains HTML tags") {
            val htmlText = "Hello <b>world</b>!"
            val exception = shouldThrow<IllegalArgumentException> { validateMessage(htmlText) }

            Then("it should throw HTML block error message") {
                exception.message shouldBe "Message cannot contain HTML tags"
            }
        }
    }
})

