package k.itindr

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import k.itindr.databinding.ActivityAuthBinding
import k.itindr.features.about.AboutFragment
import k.itindr.features.auth.start.StartFragment

class AuthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        enableEdgeToEdge()

        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, StartFragment.newInstance())
                // Replace fragment to about for create flow layout
//                .replace(R.id.fragment_container, AboutFragment.newInstance())
                .commit()
        }
    }
}
