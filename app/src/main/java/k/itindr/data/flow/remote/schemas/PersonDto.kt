package k.itindr.data.flow.remote.schemas

data class PersonDto(
    val id: String,
    val name: String,
    val aboutMyself: String?,
    val avatar: String?,
    val topics: List<TopicDto>,
) {

    data class TopicDto(
        val id: String,
        val title: String,
    )
}
