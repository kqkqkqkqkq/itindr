package k.itindr.data.flow.remote.schemas

data class PersonDto(
    val id: String? = null, // it needs to recognize an item
    val picture: String? = null, // resId, but in production it will be a string url
    val name: String? = null,
    val isLiked: Boolean = false,
    val interests: List<String> = emptyList(),
    val description: String? = null,
)
