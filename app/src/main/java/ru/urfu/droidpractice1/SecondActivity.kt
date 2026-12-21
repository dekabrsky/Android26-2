package ru.urfu.droidpractice1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import ru.urfu.droidpractice1.databinding.ActivitySecondBinding

class SecondActivity : ComponentActivity() {

    companion object {
        const val EXTRA_READ = "ru.urfu.droidpractice1.JUPITER_READ"
    }

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        binding.readSwitch.isChecked = intent.getBooleanExtra(EXTRA_READ, false)
        binding.readSwitch.setOnCheckedChangeListener { _, checked ->
            setResult(RESULT_OK, Intent().putExtra(EXTRA_READ, checked))
        }

        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }
}
