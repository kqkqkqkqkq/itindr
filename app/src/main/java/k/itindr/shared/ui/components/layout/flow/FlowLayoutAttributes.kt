package k.itindr.shared.ui.components.layout.flow

import android.content.res.TypedArray
import k.itindr.R

data class FlowLayoutAttributes(
    val maxLines: Int? = null,
    val maxSelectedItems: Int? = null,
    val selectedType: FlowSelectType = FlowSelectType.SINGLE_SELECT,
    val gravity: FlowGravity = FlowGravity.LEFT,
    val horizontalSpacing: Int = 0,
    val verticalSpacing: Int = 0,
) {
    companion object {
        fun init(attrs: FlowLayoutAttributes, arr: TypedArray) = FlowLayoutAttributes(
            maxLines = if (arr.hasValue(R.styleable.FlowLayout_flowMaxLines)) {
                arr.getInt(
                    R.styleable.FlowLayout_flowMaxLines,
                    -1,
                )
            } else {
                null
            },
            maxSelectedItems = if (arr.hasValue(R.styleable.FlowLayout_flowMaxSelectedItems)) {
                arr.getInt(
                    R.styleable.FlowLayout_flowMaxSelectedItems,
                    -1,
                )
            } else {
                null
            },
            selectedType = FlowSelectType.fromValue(arr.getInt(R.styleable.FlowLayout_flowSelectType, 0)),
            gravity = FlowGravity.fromValue(arr.getInt(R.styleable.FlowLayout_flowGravity, 0)),
            horizontalSpacing = arr.getDimensionPixelSize(
                R.styleable.FlowLayout_flowHorizontalSpacing,
                attrs.horizontalSpacing,
            ),
            verticalSpacing = arr.getDimensionPixelSize(
                R.styleable.FlowLayout_flowVerticalSpacing,
                attrs.verticalSpacing,
            ),
        )
    }
}
