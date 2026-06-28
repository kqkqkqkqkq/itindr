package k.itindr.api.user.schema.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdateProfileRequest(
    val name: String?,
    val aboutMyself: String?,
    val topics: List<String>?,
)
