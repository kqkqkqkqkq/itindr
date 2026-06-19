package ru.k.domain_chat.usecase

import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.shouldBe

class ValidateNewMessageUseCaseTest : BehaviorSpec({
    Given("ValidateNewMessageUseCase") {
        When("call invoke") {
            val result = ValidateNewMessageUseCase()("abc")
            val actual = Unit

            Then("Return correct result") { result shouldBe actual }
        }
    }
})
