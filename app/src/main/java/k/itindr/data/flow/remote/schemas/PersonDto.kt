package k.itindr.data.flow.remote.schemas

data class PersonDto(
    val id: Int? = null, // it needs to recognize an item
    val picture: Int? = null, // resId, but in production it will be a string url
    val name: String? = null,
    val isLiked: Boolean = false,
    val interests: List<String> = emptyList(),
    val description: String? = null,
)
