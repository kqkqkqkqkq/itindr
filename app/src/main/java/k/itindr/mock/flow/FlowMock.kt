package k.itindr.mock.flow

import k.itindr.R

data class FlowCardUi(
    val id: Int, // it needs to recognize an item
    val picture: Int, // resId, but in production it will be a string url
    val name: String,
    val isLiked: Boolean = false,
    val interests: List<String>,
    val description: String,
)

object FlowMock {
    val peopleUi = listOf(
        FlowCardUi(0, R.drawable.mock_portrait_1, "Денис",
            false, listOf("Python", "REST", "Django", "HTML", "CSS"),
            "Твой бэкенд не устоит перед моими запросами и плюнет в меня пятисотой"
        ),
        FlowCardUi(1, R.drawable.mock_portrait_2, "Вика",
            false, listOf("Python", "Delphi"), "Я люблю Влада Нетаева"),
        FlowCardUi(2, R.drawable.mock_portrait_3, "Влад",
            false, listOf("Python", "Fortran"),
            "Я писал на питоне, но разработчик на дельфи в нашей умер, поэтому мне пришлось перейти на дельфи"
        ),
        FlowCardUi(3, R.drawable.mock_portrait_1, "Андрей",
            false, listOf("Python", "Trun"),
            "Твой бэкенд не устоит перед моими запросами и плюнет в меня пятисотой"
        ),
    )
}
