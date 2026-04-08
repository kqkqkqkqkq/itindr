package k.itindr.data.auth.mock

const val KIZARU_MAIL_RU = "kizaru@mail.ru"
const val TRUN_MAIL_RU = "trun@mail.ru"

object MockUsers {
    val loginUsers = mutableMapOf(
        KIZARU_MAIL_RU to "1",
        TRUN_MAIL_RU to "2",
        "carol@hotmail.com" to "3",
        "dave@gmail.com" to "4",
        "eve@outlook.com" to "5",
        "frank@gmail.com" to "6",
        "grace@yahoo.com" to "7",
        "heidi@hotmail.com" to "8",
        "ivan@gmail.com" to "9",
        "judy@outlook.com" to "10"
    )

    val registeredUsers = mutableMapOf(
        KIZARU_MAIL_RU to "123",
        TRUN_MAIL_RU to "456",
        "carol@hotmail.com" to "password3",
        "dave@gmail.com" to "password4",
        "eve@outlook.com" to "password5",
    )
}
