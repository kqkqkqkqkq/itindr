package k.itindr.domain.flow.models

data class Person(
    val id: String,
    val name: String,
    val aboutMyself: String?,
    val avatar: String?,
    val topics: List<Topic>,
) {

    data class Topic(
        val id: String,
        val title: String,
    )
}
