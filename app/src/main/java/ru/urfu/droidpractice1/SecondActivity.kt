package ru.urfu.droidpractice1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.lifecycle.LifecycleEventObserver
import coil.load
import ru.urfu.droidpractice1.databinding.ActivitySecondBinding

class SecondActivity : ComponentActivity() {
    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycle.addObserver(LifecycleEventObserver { _, event ->
            Log.d("SecondActivity", event.name)
        })

        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.articleImage.load(getString(R.string.forest_url)) {
            placeholder(R.drawable.forest)
            error(R.drawable.forest)
        }

        binding.readSwitch.isChecked = savedInstanceState?.getBoolean(READ)
            ?: intent.getBooleanExtra(READ, false)
        sendResult(binding.readSwitch.isChecked)
        binding.readSwitch.setOnCheckedChangeListener { _, checked ->
            sendResult(checked)
        }

        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun sendResult(checked: Boolean) {
        setResult(RESULT_OK, Intent().putExtra(READ, checked))
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putBoolean(READ, binding.readSwitch.isChecked)
        super.onSaveInstanceState(outState)
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("SecondActivity", "ON_RESTART")
    }

    companion object {
        const val READ = "read"
    }
}
