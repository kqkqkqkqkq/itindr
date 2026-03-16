package k.itindr.shared.ui.components.layout.flow

enum class FlowSelectType(val value: Int) {
    SINGLE_SELECT(0),
    MULTI_SELECT(1),
    ;

    companion object {
        fun fromValue(value: Int) = when (value) {
            0 -> SINGLE_SELECT
            1 -> MULTI_SELECT
            else -> throw IllegalArgumentException("Unsupported flow select type")
        }
    }
}
