package k.itindr.features.auth.register

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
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
import k.itindr.databinding.FragmentRegisterBinding
import k.itindr.features.about.AboutFragment
import k.itindr.features.auth.model.RegisterFormUio
import k.itindr.utils.ui.FragmentViewBindingDelegate
import k.itindr.utils.ui.doOnApplyWindowInset
import kotlinx.coroutines.launch
import javax.inject.Inject
import ru.k.core_ui.R as CoreUiR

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
                        RegisterState.Initial -> {}
                        RegisterState.Loading -> {}
                    }
                }
            }
        }
    }

    private fun onContent(registerForm: RegisterFormUio) {
        setupPadding()
        setupButtons()
        setupPasswordEditText(registerForm.password) {
            vm.updatePassword(it)
        }
        setupEmailEditText(registerForm.email) {
            vm.updateEmail(it)
        }
        setupRepeatPasswordEditText(registerForm.repeatPassword) {
            vm.updateRepeatPassword(it)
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
            .setAction(getString(CoreUiR.string.snackbar_action_text)) { }
            .setActionTextColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.on_background_light
                )
            )
            .setAnchorView(binding.backButton)
            .show()
    }

    private fun setupPadding() {
        val mask = WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
        binding.registerText.doOnApplyWindowInset { v, insets, initialPadding ->
            val bars = insets.getInsets(mask)
            v.updatePadding(top = bars.top + initialPadding.top)
            insets
        }
        binding.registerConstraint.doOnApplyWindowInset { v, insets, initialPadding ->
            val bars = insets.getInsets(mask)
            v.updatePadding(bottom = bars.bottom + initialPadding.bottom)
            insets
        }
    }

    private fun setupButtons() {
        val buttonScaleAnimation = AnimationUtils.loadAnimation(context, R.anim.button_scale)
        binding.registerButton.setOnClickListener { view ->
            view.startAnimation(buttonScaleAnimation)
            vm.register(RegisterFormUio(vm.email, vm.password, vm.repeatPassword)) {
//                navigateTo(AboutFragment.newInstance(), AboutFragment.TAG)
                navigateToMainActivity()
            }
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

    private fun setupRepeatPasswordEditText(
        repeatPassword: String?,
        onEditRepeatPassword: (String) -> Unit
    ) {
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
            .add(R.id.fragment_container, AboutFragment.newInstance())
            .addToBackStack(AboutFragment.TAG)
            .commit()
    }

    private fun navigateToMainActivity() {
        val intent = Intent(requireContext(), MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        requireActivity().finish()
    }

    companion object {
        const val TAG = "REGISTER"
        fun newInstance() = RegisterFragment()
    }
}
