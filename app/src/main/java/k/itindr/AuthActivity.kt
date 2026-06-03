package k.itindr

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import k.itindr.databinding.ActivityAuthBinding
import k.itindr.datastore.token.TokenStore
import k.itindr.features.auth.start.StartFragment
import kotlinx.coroutines.launch
import javax.inject.Inject

class AuthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthBinding

    @Inject
    lateinit var tokenStore: TokenStore

    override fun onCreate(savedInstanceState: Bundle?) {
        (applicationContext as App).appComponent.inject(this)
        super.onCreate(savedInstanceState)
        installSplashScreen()
        enableEdgeToEdge()

        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        lifecycleScope.launch {
            tokenStore.tokenStore.data.collect{ tokenDso ->
                if (tokenDso.refreshToken.isNullOrEmpty()) {
                    if (savedInstanceState == null) {
                        supportFragmentManager
                            .beginTransaction()
                            .add(R.id.fragment_container, StartFragment.newInstance())
                            .commit()
                    }
                } else {
//                    val intent = Intent(this@AuthActivity, MainActivity::class.java).apply {
//                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
//                    }
//                    startActivity(intent)
//                    finish()
                    if (savedInstanceState == null) {
                        supportFragmentManager
                            .beginTransaction()
                            .add(R.id.fragment_container, StartFragment.newInstance())
                            .commit()
                    }
                }
            }
        }
    }
}
