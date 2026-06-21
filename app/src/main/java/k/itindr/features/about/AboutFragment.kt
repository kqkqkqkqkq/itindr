package k.itindr.features.about

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import k.itindr.MainActivity
import k.itindr.R
import k.itindr.databinding.FragmentAboutBinding
import k.itindr.shared.ui.components.layout.flow.FlowLayoutActions
import k.itindr.utils.ui.FragmentViewBindingDelegate
import ru.k.core_ui.R as CoreUiR

class AboutFragment : Fragment(R.layout.fragment_about) {

    private val binding by FragmentViewBindingDelegate(FragmentAboutBinding::bind)
    private val interests = emptyList<TopicUio>().toMutableList()

    private val interestsSingle = emptyList<TopicUio>().toMutableList()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupPadding()
        setupButtons()
        setupInterestsFlow()
    }

    private fun setupPadding() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.updatePadding(bottom = bars.bottom)
            WindowInsetsCompat.CONSUMED
        }
    }

    private fun setupButtons() {
        binding.saveButton.setOnClickListener {
            navigateToMainActivity()
        }
    }

    private fun setupInterestsFlow() {
        val interestsFlow = binding.interestsFlow

        val interestsFlowSingle = binding.interestsFlowSingle

        interestsFlow.setItems(interests)

        interestsFlowSingle.setItems(interestsSingle)

        interestsFlow.actions = object : FlowLayoutActions {
            override fun onSelectionLimitReached(limit: Int) {
                Snackbar.make(
                    requireView(),
                    getString(R.string.snackbar_max_interests, limit),
                    Snackbar.LENGTH_SHORT,
                )
                    .setBackgroundTint(
                        ContextCompat.getColor(
                            requireContext(),
                            R.color.background_light
                        )
                    )
                    .setTextColor(
                        ContextCompat.getColor(
                            requireContext(),
                            R.color.on_background_light
                        )
                    )
                    .setAction(getString(CoreUiR.string.snackbar_action_text)) { }
                    .setActionTextColor(
                        ContextCompat.getColor(
                            requireContext(),
                            R.color.on_background_light
                        )
                    )
                    .setAnchorView(binding.saveButton)
                    .show()
            }

            override fun onSelectionChange(selectedIds: List<Int>) {
                binding.flowMulti.text =
                    interests.filter { it.id in selectedIds }.joinToString(", ") { it.name }
            }

            override fun onTagClick(tagId: Int, isSelectedAfterClick: Boolean) {
                val cur = interests.indexOfFirst { it.id == tagId }
                interests[cur] = interests[cur].copy(isSelected = isSelectedAfterClick)
            }
        }

        interestsFlowSingle.actions = object : FlowLayoutActions {
            override fun onSelectionLimitReached(limit: Int) {
                Snackbar.make(
                    requireView(),
                    getString(R.string.snackbar_max_interests, limit),
                    Snackbar.LENGTH_SHORT,
                )
                    .setBackgroundTint(
                        ContextCompat.getColor(
                            requireContext(),
                            R.color.background_light
                        )
                    )
                    .setTextColor(
                        ContextCompat.getColor(
                            requireContext(),
                            R.color.on_background_light
                        )
                    )
                    .setAction(getString(CoreUiR.string.snackbar_action_text)) { }
                    .setActionTextColor(
                        ContextCompat.getColor(
                            requireContext(),
                            R.color.on_background_light
                        )
                    )
                    .setAnchorView(binding.saveButton)
                    .show()
            }

            override fun onSelectionChange(selectedIds: List<Int>) {
                binding.flowSingle.text =
                    interestsSingle.filter { it.id in selectedIds }.joinToString(", ") { it.name }
            }

            override fun onTagClick(tagId: Int, isSelectedAfterClick: Boolean) {
                val cur = interestsSingle.indexOfFirst { it.id == tagId }
                interestsSingle[cur] = interestsSingle[cur].copy(isSelected = isSelectedAfterClick)
            }
        }
    }

    private fun navigateToMainActivity() {
        val intent = Intent(requireContext(), MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        requireActivity().finish()
    }

    companion object {
        const val TAG = "ABOUT"
        fun newInstance() = AboutFragment()
    }
}
