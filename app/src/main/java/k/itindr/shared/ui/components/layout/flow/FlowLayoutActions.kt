package k.itindr.shared.ui.components.layout.flow

interface FlowLayoutActions {
    fun onSelectionLimitReached(limit: Int)
    fun onSelectionChange(selectedIds: List<Int>)
    fun onTagClick(tagId: Int, isSelectedAfterClick: Boolean)
}
