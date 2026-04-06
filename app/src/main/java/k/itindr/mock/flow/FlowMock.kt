package k.itindr.mock.flow

import k.itindr.R

data class PeopleUi(
    val id: Int, // it needs to recognize an item
    val picture: Int, // resId, but in production it will be a string url
    val name: String,
    val isLiked: Boolean = false,
    val interests: List<String>,
    val description: String,
)

object FlowMock {
    val peopleUiList = listOf(
        PeopleUi(
            0, R.drawable.mock_portrait_1, "Денис",
            false, listOf("Python", "REST", "Django", "HTML", "CSS"),
            "Люблю программировать на питоне. Люблю изучать питон. " +
                "Люблю всё, что угодно, связанное с питоном. А еще я люблю перл.",
        ),
        PeopleUi(
            1, R.drawable.mock_portrait_2, "Вика",
            false, listOf("Python", "Delphi"),
            "Пишу на питоне с 2022 года, училась в ТУСУРе. " +
                "Получила дипмлом с отличием по бурению нефтяных скважин",
        ),
        PeopleUi(
            2, R.drawable.mock_portrait_3, "Влад",
            false, listOf("Python", "Fortran", "Minecraft"),
            "Твой бэкенд не устоит перед моими запросами и плюнет в меня пятисотой" +
                " Твой бэкенд не устоит перед моими запросами и плюнет в меня пятисотой" +
                " Твой бэкенд не устоит перед моими запросами и плюнет в меня пятисотой",
        ),
        PeopleUi(
            3, R.drawable.mock_portrait_4, "Трунов Андрей",
            false, listOf("Python", "Delphi", "Go", "gRPC"),
            "Твой бэкенд не устоит перед моими запросами и плюнет в меня пятисотой",
        ),
    )
}
