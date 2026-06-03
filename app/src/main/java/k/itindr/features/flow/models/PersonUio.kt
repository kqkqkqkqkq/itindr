package k.itindr.features.flow.models

data class PersonUio(
    val id: String, // it needs to recognize an item
    val picture: String, // resId, but in production it will be a string url
    val name: String,
    val isLiked: Boolean = false,
    val interests: List<String>,
    val description: String,
)
