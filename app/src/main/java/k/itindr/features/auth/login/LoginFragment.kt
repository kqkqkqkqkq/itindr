package k.itindr.features.auth.login

import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import k.itindr.R
import k.itindr.databinding.FragmentLoginBinding
import k.itindr.features.auth.model.LoginFormUio
import k.itindr.features.auth.start.StartFragment
import k.itindr.utils.ui.FragmentViewBindingDelegate
import kotlinx.coroutines.launch
import javax.inject.Inject

class LoginFragment : Fragment(R.layout.fragment_login) {

    private val binding by FragmentViewBindingDelegate(FragmentLoginBinding::bind)

    @Inject
    lateinit var loginViewModel: LoginViewModel
    // TODO("create viewModel factory")
    // TODO("multibindings")

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupPadding()
        setupButtons()
        observeUi()
        // TODO("add edittext listeners")
    }

    private fun setupPadding() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val mask =
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            val bars = insets.getInsets(mask)
            binding.loginText.updatePadding(top = bars.top)
            binding.backButton.updatePadding(bottom = bars.bottom)
            WindowInsetsCompat.CONSUMED
        }
    }

    private fun setupButtons() {
        val buttonScaleAnimation = AnimationUtils.loadAnimation(context, R.anim.button_scale)
        binding.loginButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            loginViewModel.onEvent(LoginEvent.OnLogin(LoginFormUio("kizaru@mail.ru", "123123")))
        }
        binding.backButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            navigateTo(StartFragment.newInstance(), StartFragment.TAG)
        }
    }

    private fun observeUi() {
        val observer = Observer<LoginState> { state ->
            when (state) {
                is LoginState.Content -> TODO()
                is LoginState.Error -> TODO()
                LoginState.Initial -> TODO()
                LoginState.Loading -> TODO()
            }
        }
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                loginViewModel.loginState.observe(viewLifecycleOwner, observer)
            }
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
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(tag)
            .commit()
    }

    companion object {
        const val TAG = "LOGIN"
        fun newInstance() = LoginFragment()
    }
}
