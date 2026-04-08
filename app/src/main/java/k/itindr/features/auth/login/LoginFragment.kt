package k.itindr.features.auth.login

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.compose.ui.unit.dp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import k.itindr.R
import k.itindr.appComponent
import k.itindr.databinding.FragmentLoginBinding
import k.itindr.features.about.AboutFragment
import k.itindr.features.auth.model.LoginFormUio
import k.itindr.features.auth.start.StartFragment
import k.itindr.utils.ui.FragmentViewBindingDelegate
import kotlinx.coroutines.launch
import javax.inject.Inject

class LoginFragment : Fragment(R.layout.fragment_login) {

    private val binding by FragmentViewBindingDelegate(FragmentLoginBinding::bind)

    lateinit var vm: LoginViewModel

    @Inject
    lateinit var viewModelFactory: ViewModelProvider.Factory

    override fun onAttach(context: Context) {
        super.onAttach(context)
        requireContext().appComponent.inject(this)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        vm = ViewModelProvider(this, viewModelFactory)[LoginViewModel::class]

        observeUi()
    }

    private fun observeUi() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.CREATED) {
                vm.loginState.observe(viewLifecycleOwner) { state ->
                    when (state) {
                        is LoginState.Content -> onContent(state.content)
                        is LoginState.Error -> onError(state.error)
                        LoginState.Initial -> Log.i(TAG, "Initial State")
                        LoginState.Loading -> Log.i(TAG, "Loading State")
                    }
                }
            }
        }
    }

    private fun onContent(loginForm: LoginFormUio) {
        setupPadding()
        setupButtons()
        setupEmailEditText(loginForm.email) { email ->
            vm.updateEmail(email)
        }
        setupPasswordEditText(loginForm.password) { password ->
            vm.updatePassword(password)
        }
    }

    private fun onError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_LONG).show()
    }

    private fun setupPadding() {
        val mask = WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
        ViewCompat.setOnApplyWindowInsetsListener(binding.loginText) { v, insets ->
            val bars = insets.getInsets(mask)
            v.updatePadding(top = bars.top)
            WindowInsetsCompat.CONSUMED
        }
        ViewCompat.setOnApplyWindowInsetsListener(binding.backButton) { v, insets ->
            val bars = insets.getInsets(mask)
            v.updatePadding(bottom = bars.bottom)
            WindowInsetsCompat.CONSUMED
        }
    }

    private fun setupButtons() {
        val buttonScaleAnimation = AnimationUtils.loadAnimation(context, R.anim.button_scale)
        binding.loginButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            vm.login(LoginFormUio(vm.email, vm.password))
        }
        binding.backButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            navigateTo(StartFragment.newInstance(), StartFragment.TAG)
        }
    }

    private fun setupEmailEditText(email: String?, onEditEmail: (String) -> Unit) {
        binding.emailEditText.setText(email.orEmpty())
        binding.emailEditText.addTextChangedListener { email ->
            onEditEmail(email.toString())
        }
    }

    private fun setupPasswordEditText(password: String?, onEditPassword: (String) -> Unit) {
        binding.passwordEditText.setText(password.orEmpty())
        binding.passwordEditText.addTextChangedListener { password ->
            onEditPassword(password.toString())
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
