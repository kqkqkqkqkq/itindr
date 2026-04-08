package k.itindr.features.auth.register

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.compose.runtime.snapshots.Snapshot.Companion.observe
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
import k.itindr.databinding.FragmentRegisterBinding
import k.itindr.domain.auth.models.RegisterForm
import k.itindr.features.about.AboutFragment
import k.itindr.features.auth.login.LoginFragment
import k.itindr.features.auth.login.LoginState
import k.itindr.features.auth.login.LoginViewModel
import k.itindr.features.auth.model.LoginFormUio
import k.itindr.features.auth.model.RegisterFormUio
import k.itindr.features.auth.start.StartFragment
import k.itindr.utils.ui.FragmentViewBindingDelegate
import kotlinx.coroutines.launch
import javax.inject.Inject

class RegisterFragment : Fragment(R.layout.fragment_register) {
    private val binding by FragmentViewBindingDelegate(FragmentRegisterBinding::bind)

    lateinit var vm: RegisterViewModel

    @Inject
    lateinit var viewModelFactory: ViewModelProvider.Factory

    override fun onAttach(context: Context) {
        super.onAttach(context)
        requireContext().appComponent.inject(this)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        vm = ViewModelProvider(this, viewModelFactory)[RegisterViewModel::class]

        observeUi()
    }

    private fun observeUi() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.CREATED) {
                vm.registerState.observe(viewLifecycleOwner) { state ->
                    when (state) {
                        is RegisterState.Content -> onContent(state.content)
                        is RegisterState.Error -> onError(state.error)
                        RegisterState.Initial -> Log.i(TAG, "Initial State")
                        RegisterState.Loading -> Log.i(TAG, "Loading State")
                    }
                }
            }
        }
    }

    private fun onContent(registerForm: RegisterFormUio) {
        setupPadding()
        setupButtons()
        setupEmailEditText(registerForm.email) { email ->
            vm.updateEmail(email)
        }
        setupPasswordEditText(registerForm.password) { password ->
            vm.updatePassword(password)
        }
        setupRepeatPasswordEditText(registerForm.repeatPassword) { repeatPassword ->
            vm.updateRepeatPassword(repeatPassword)
        }
    }

    private fun onError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_LONG).show()
    }

    private fun setupPadding() {
        val mask = WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
        ViewCompat.setOnApplyWindowInsetsListener(binding.registerText) { v, insets ->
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
        binding.registerButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            vm.register(RegisterFormUio(vm.email, vm.password, vm.repeatPassword)) {
                navigateTo(AboutFragment.newInstance(), AboutFragment.TAG)
            }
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

    private fun setupRepeatPasswordEditText(repeatPassword: String?, onEditRepeatPassword: (String) -> Unit) {
        binding.repeatPasswordEditText.setText(repeatPassword.orEmpty())
        binding.repeatPasswordEditText.addTextChangedListener { repeatPassword ->
            onEditRepeatPassword(repeatPassword.toString())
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
        const val TAG = "REGISTER"
        fun newInstance() = RegisterFragment()
    }
}
