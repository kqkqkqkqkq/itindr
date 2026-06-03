package k.itindr.data.flow.mock

import k.itindr.R
import k.itindr.data.flow.remote.schemas.PersonDto
import k.itindr.features.flow.models.PersonUio

object FlowMock {
    val persons = listOf(
        PersonDto(
            "0", "R.drawable.mock_portrait_1", "Денис",
            false, listOf("Python", "REST", "Django", "HTML", "CSS"),
            "Люблю программировать на питоне. Люблю изучать питон. " +
                    "Люблю всё, что угодно, связанное с питоном. А еще я люблю перл.",
        ),
        PersonDto(
            "1", "R.drawable.mock_portrait_2", "Вика",
            false, listOf("Python", "Delphi"),
            "Пишу на питоне с 2022 года, училась в ТУСУРе. " +
                    "Получила дипмлом с отличием по бурению нефтяных скважин",
        ),
        PersonDto(
            "2", "R.drawable.mock_portrait_3", "Влад",
            false, listOf("Python", "Fortran", "Minecraft"),
            "Твой бэкенд не устоит перед моими запросами и плюнет в меня пятисотой" +
                    " Твой бэкенд не устоит перед моими запросами и плюнет в меня пятисотой" +
                    " Твой бэкенд не устоит перед моими запросами и плюнет в меня пятисотой",
        ),
        PersonDto(
            "3", "R.drawable.mock_portrait_4", "Трунов Андрей",
            false, listOf("Python", "Delphi", "Go", "gRPC"),
            "Твой бэкенд не устоит перед моими запросами и плюнет в меня пятисотой",
        ),
    )
}