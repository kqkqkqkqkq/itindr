package k.itindr.features.auth.login

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.util.Log.v
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.snackbar.Snackbar
import k.itindr.MainActivity
import k.itindr.R
import k.itindr.appComponent
import k.itindr.databinding.FragmentLoginBinding
import k.itindr.features.auth.model.LoginFormUio
import k.itindr.features.auth.start.StartFragment
import k.itindr.utils.ui.FragmentViewBindingDelegate
import k.itindr.utils.ui.doOnApplyWindowInset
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

    private fun onError(message: String?) {
        Snackbar.make(
            requireView(),
            message ?: getString(R.string.error_unknown),
            Snackbar.LENGTH_SHORT,
        )
            .setBackgroundTint(ContextCompat.getColor(requireContext(), R.color.background_light))
            .setTextColor(ContextCompat.getColor(requireContext(), R.color.on_background_light))
            .setAction(getString(R.string.snackbar_action_text)) { }
            .setActionTextColor(ContextCompat.getColor(requireContext(), R.color.on_background_light))
            .setAnchorView(binding.backButton)
            .show()
    }

    private fun setupPadding() {
        val mask = WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
        binding.loginText.doOnApplyWindowInset { v, insets, initialPadding ->
            val bars = insets.getInsets(mask)
            v.updatePadding(top = bars.top + initialPadding.top)
            insets
        }
        binding.loginConstraint.doOnApplyWindowInset { v, insets, initialPadding ->
            val bars = insets.getInsets(mask)
            v.updatePadding(bottom = bars.bottom + initialPadding.bottom)
            insets
        }
    }

    private fun setupButtons() {
        val buttonScaleAnimation = AnimationUtils.loadAnimation(context, R.anim.button_scale)
        binding.loginButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            vm.login(LoginFormUio(vm.email, vm.password), ::navigateToMainActivity)
        }
        binding.backButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            parentFragmentManager.popBackStack()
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

    private fun navigateToMainActivity() {
        val intent = Intent(requireContext(), MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        requireActivity().finish()
    }

    companion object {
        const val TAG = "LOGIN"
        fun newInstance() = LoginFragment()
    }
}
