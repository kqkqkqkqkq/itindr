package k.itindr.shared.ui.components.layout.flow

enum class FlowGravity(val value: Int) {
    LEFT(0),
    CENTER(1),
    RIGHT(2),
    ;

    companion object {
        fun fromValue(value: Int) = when (value) {
            0 -> LEFT
            1 -> CENTER
            2 -> RIGHT
            else -> throw IllegalArgumentException("Unsupported flow gravity")
        }
    }
}
