package rmc.frontend.home

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import rmc.frontend.R

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.homeContainer, HomeFragment())
                .commit()
        }
    }
}
