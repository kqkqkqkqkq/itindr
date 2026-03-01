package k.itindr.features.auth.start

import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import k.itindr.R
import k.itindr.databinding.FragmentStartBinding
import k.itindr.features.auth.login.LoginFragment
import k.itindr.features.auth.register.RegisterFragment

class StartFragment : Fragment(R.layout.fragment_start) {

    private var _binding: FragmentStartBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentStartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupPadding()
        view.post {
            startSlideAnimations()
        }
        setupButtons()
    }

    private fun setupPadding() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val mask = WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            val bars = insets.getInsets(mask)
            binding.textLogoImage.updatePadding(top = bars.top)
            binding.loginButton.updatePadding(bottom = bars.bottom)
            WindowInsetsCompat.CONSUMED
        }
    }

    private fun startSlideAnimations() {
        val slideDownAnimation = AnimationUtils.loadAnimation(context, R.anim.slide_down)
        val slideUpAnimation = AnimationUtils.loadAnimation(context, R.anim.slide_up)

        slideUpAnimation.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) = Unit

            override fun onAnimationEnd(animation: Animation?) {
                binding.root.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
            }

            override fun onAnimationRepeat(animation: Animation?) = Unit
        })

        binding.textLogoImage.startAnimation(slideDownAnimation)
        binding.startText.startAnimation(slideDownAnimation)

        binding.registerButton.startAnimation(slideUpAnimation)
        binding.loginButton.startAnimation(slideUpAnimation)
    }

    private fun setupButtons() {
        val buttonScaleAnimation = AnimationUtils.loadAnimation(context, R.anim.button_scale)
        binding.registerButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            navigateTo(RegisterFragment.newInstance())
        }
        binding.loginButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            navigateTo(LoginFragment.newInstance())
        }
    }

    private fun navigateTo(fragment: Fragment) {
        parentFragmentManager
            .beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance() = StartFragment()
    }
}
