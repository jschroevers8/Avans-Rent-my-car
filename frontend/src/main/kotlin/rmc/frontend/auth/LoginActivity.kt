package rmc.frontend.auth

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import rmc.frontend.R

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.loginContainer, LoginFragment())
                .commit()
        }
    }
}
