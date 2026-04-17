package k.itindr.shared.ui.components.layout.flow

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.withStyledAttributes
import androidx.core.view.isGone
import com.google.android.material.chip.Chip
import k.itindr.R
import k.itindr.features.about.InterestUio

class FlowLayout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : ViewGroup(context, attrs) {

    /**
     * **Почему private?**
     * > В целом можно давать возможность конфигурировать View из кода, НО
     * > если так делать, то во фрагменте будет слишком много мусора.
     * > Фрагменты обычно итак большие классы, незачем увеличивать их конфигурацией View.
     * > По моему мнению фрагмент это про логику отображения, а не визуал.
     * > Все что можно объявить через XML тэги и относится к отображению,
     * > а не к логике, нужно делать внутри верстки
     */
    private var attributes = FlowLayoutAttributes()

    private val selectedItems = mutableSetOf<Int>()

    var actions: FlowLayoutActions? = null

    init {
        attrs?.let {
            context.withStyledAttributes(it, R.styleable.FlowLayout) {
                attributes = FlowLayoutAttributes.init(attributes, this)
            }
        }
    }

    fun setItems(items: List<InterestUio>) {
        removeAllViews()
        selectedItems.clear()
        for (item in items) {
            val itemView = LayoutInflater.from(context)
                .inflate(R.layout.item_interest, this, false) as Chip

            itemView.text = item.name
            itemView.isChecked = item.isSelected
            itemView.tag = item.id

            if (item.isSelected) {
                selectedItems.add(item.id)
            }

            itemView.setOnClickListener {
                handleItemClick(item)
            }

            updateChipClickability(itemView, item.id)

            addView(itemView)
        }

        updateAllChipsClickability()
    }

    private fun handleItemClick(item: InterestUio) {
        attributes.maxSelectedItems?.let { limit ->
            if (selectedItems.size >= limit && !selectedItems.contains(item.id)) {
                actions?.onSelectionLimitReached(limit)
                return
            }
        }

        val isSelected = item.id in selectedItems

        when (attributes.selectedType) {
            FlowSelectType.SINGLE_SELECT -> {
                selectedItems.clear()
                selectedItems.add(item.id)
            }

            FlowSelectType.MULTI_SELECT -> {
                if (isSelected) {
                    selectedItems.remove(item.id)
                } else {
                    selectedItems.add(item.id)
                }
            }
        }

        updateAllChipsClickability()

        actions?.onTagClick(item.id, !isSelected)
        actions?.onSelectionChange(selectedItems.toList())
    }

    private fun updateChipClickability(chip: Chip, itemId: Int) {
        val limit = attributes.maxSelectedItems
        val isSelected = itemId in selectedItems
        val isLimitReached = limit != null && selectedItems.size >= limit

        chip.isChecked = isSelected
        chip.isCheckable = when (attributes.selectedType) {
            FlowSelectType.SINGLE_SELECT -> true
            FlowSelectType.MULTI_SELECT -> isSelected || !isLimitReached
        }
        chip.alpha = if (isLimitReached && !isSelected) DISABLED_ALPHA else ENABLED_ALPHA
    }

    private fun updateAllChipsClickability() {
        for (i in 0 until childCount) {
            val child = getChildAt(i) as? Chip ?: continue
            val itemId = child.tag as? Int
            if (itemId != null) {
                updateChipClickability(child, itemId)
            }
        }
    }

    @Suppress("LoopWithTooManyJumpStatements")
    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val maxChildWidth = MeasureSpec.getSize(widthMeasureSpec) - paddingLeft - paddingRight
        var totalHeight = paddingTop + paddingBottom
        var currentLineWidth = 0
        var currentLineMaxHeight = 0
        var totalRows = 0

        for (i in 0 until childCount) {
            val child = getChildAt(i)

            if (child.isGone) {
                continue
            }
            measureChildWithMargins(child, widthMeasureSpec, 0, heightMeasureSpec, 0)

            val lp = child.layoutParams as MarginLayoutParams

            val childTotalWidth = child.measuredWidth + lp.leftMargin + lp.rightMargin
            val childTotalHeight = child.measuredHeight + lp.topMargin + lp.bottomMargin

            if (currentLineWidth + childTotalWidth > maxChildWidth && currentLineWidth > 0) {
                totalHeight += currentLineMaxHeight + attributes.verticalSpacing
                currentLineWidth = 0
                currentLineMaxHeight = 0
                totalRows++
                if (attributes.maxLines != null && totalRows >= attributes.maxLines!!) {
                    break
                }
            }

            currentLineWidth += childTotalWidth
            currentLineMaxHeight = maxOf(currentLineMaxHeight, childTotalHeight)
        }

        if (currentLineWidth > 0) {
            totalHeight += currentLineMaxHeight
        }

        val measuredWidth = resolveSize(MeasureSpec.getSize(widthMeasureSpec), widthMeasureSpec)
        val measuredHeight = resolveSize(totalHeight, heightMeasureSpec)

        setMeasuredDimension(measuredWidth, measuredHeight)
    }

    @Suppress("LoopWithTooManyJumpStatements")
    override fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
        val rightBoundary = right - paddingRight
        var childLeft = paddingLeft
        var childTop = paddingTop
        var currentLineMaxHeight = 0
        var totalRows = 0

        for (i in 0 until childCount) {
            val child = getChildAt(i)

            if (child.isGone) {
                continue
            }
            val lp = child.layoutParams as MarginLayoutParams

            val childWidth = child.measuredWidth
            val childHeight = child.measuredHeight

            val totalChildWidth = childWidth + lp.leftMargin + lp.rightMargin
            val totalChildHeight = childHeight + lp.topMargin + lp.bottomMargin

            if (childLeft + totalChildWidth > rightBoundary && childLeft > paddingLeft) {
                childTop += currentLineMaxHeight + attributes.verticalSpacing
                childLeft = paddingLeft
                currentLineMaxHeight = 0
                totalRows++
                if (attributes.maxLines != null && totalRows >= attributes.maxLines!!) {
                    break
                }
            }

            val left = childLeft + lp.leftMargin
            val top = childTop + lp.topMargin
            val right = left + childWidth
            val bottom = top + childHeight

            child.layout(left, top, right, bottom)

            childLeft = right + lp.rightMargin + attributes.horizontalSpacing
            currentLineMaxHeight = maxOf(currentLineMaxHeight, totalChildHeight)
        }
    }

    override fun generateLayoutParams(attrs: AttributeSet?) = MarginLayoutParams(context, attrs)

    override fun generateDefaultLayoutParams() =
        MarginLayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT)

    override fun checkLayoutParams(lp: LayoutParams?) = lp is MarginLayoutParams

    companion object {
        const val DISABLED_ALPHA = 0.4f
        const val ENABLED_ALPHA = 1f
    }
}
