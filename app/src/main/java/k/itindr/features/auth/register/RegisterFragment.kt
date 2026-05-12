package k.itindr.features.auth.register

import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import k.itindr.R
import k.itindr.databinding.FragmentRegisterBinding
import k.itindr.features.about.AboutFragment
import k.itindr.utils.ui.FragmentViewBindingDelegate

class RegisterFragment : Fragment(R.layout.fragment_register) {
    private val binding by FragmentViewBindingDelegate(FragmentRegisterBinding::bind)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupPadding()
        setupButtons()
    }

    private fun setupPadding() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val mask =
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            val bars = insets.getInsets(mask)
            binding.registerText.updatePadding(top = bars.top)
            binding.backButton.updatePadding(bottom = bars.bottom)
            WindowInsetsCompat.CONSUMED
        }
    }

    private fun setupButtons() {
        val buttonScaleAnimation = AnimationUtils.loadAnimation(context, R.anim.button_scale)
        binding.registerButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            navigateToAbout()
        }
        binding.backButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            parentFragmentManager.popBackStack()
        }
    }

    private fun navigateToAbout() {
        parentFragmentManager
            .beginTransaction()
            .setCustomAnimations(
                R.anim.slide_in_right,
                R.anim.slide_out_left,
                R.anim.slide_in_left,
                R.anim.slide_out_right,
            )
            .add(R.id.fragment_container, AboutFragment.newInstance())
            .addToBackStack(AboutFragment.TAG)
            .commit()
    }

    companion object {
        const val TAG = "REGISTER"
        fun newInstance() = RegisterFragment()
    }
}
