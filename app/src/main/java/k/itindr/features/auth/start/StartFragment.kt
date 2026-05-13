package k.itindr.features.auth.start

import android.os.Build
import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.View
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import androidx.annotation.RequiresApi
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import k.itindr.R
import k.itindr.databinding.FragmentStartBinding
import k.itindr.features.auth.login.LoginFragment
import k.itindr.features.auth.register.RegisterFragment
import k.itindr.utils.ui.FragmentViewBindingDelegate
import k.itindr.utils.ui.doOnApplyWindowInset

class StartFragment : Fragment(R.layout.fragment_start) {

    private val binding by FragmentViewBindingDelegate(FragmentStartBinding::bind)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupPadding()
        view.post {
            startFadeAnimation()
            startSlideAnimations()
        }
        setupButtons()
    }

    private fun setupPadding() {
        val mask = WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
        binding.contentConstraint.doOnApplyWindowInset { view, insets, initialPadding ->
            val bars = insets.getInsets(mask)
            view.updatePadding(
                top = initialPadding.top + bars.top,
                bottom = initialPadding.bottom + bars.bottom,
            )
            insets
        }
    }

    private fun startFadeAnimation() {
        val fadeAnimation = AnimationUtils.loadAnimation(context, R.anim.backgorund_fade)
        binding.backgroundImage.startAnimation(fadeAnimation)
    }

    private fun startSlideAnimations() {
        val slideDownAnimation = AnimationUtils.loadAnimation(context, R.anim.slide_down)
        val slideUpAnimation = AnimationUtils.loadAnimation(context, R.anim.slide_up)

        slideUpAnimation.setAnimationListener(
            object : Animation.AnimationListener {
                override fun onAnimationStart(animation: Animation?) = Unit

                @RequiresApi(Build.VERSION_CODES.R)
                override fun onAnimationEnd(animation: Animation?) {
                    binding.root.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
                }

                override fun onAnimationRepeat(animation: Animation?) = Unit
            },
        )

        binding.textLogoImage.startAnimation(slideDownAnimation)
        binding.startText.startAnimation(slideDownAnimation)

        binding.registerButton.startAnimation(slideUpAnimation)
        binding.loginButton.startAnimation(slideUpAnimation)
    }

    private fun setupButtons() {
        val buttonScaleAnimation = AnimationUtils.loadAnimation(context, R.anim.button_scale)
        binding.registerButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            navigateTo(RegisterFragment.newInstance(), RegisterFragment.TAG)
        }
        binding.loginButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            navigateTo(LoginFragment.newInstance(), LoginFragment.TAG)
        }
    }

    private fun navigateTo(fragment: Fragment, tag: String) {
        parentFragmentManager
            .beginTransaction()
            .setCustomAnimations(
                R.anim.slide_in_right,
                R.anim.slide_out_left,
                R.anim.slide_in_left,
                R.anim.slide_out_right,
            )
            .add(R.id.fragment_container, fragment)
//            .replace(R.id.fragment_container, fragment)
            .addToBackStack(tag)
            .commit()
    }

    companion object {
        const val TAG = "START"
        fun newInstance() = StartFragment()
    }
}
