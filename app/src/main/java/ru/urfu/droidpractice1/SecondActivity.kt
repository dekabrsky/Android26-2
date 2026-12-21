package ru.urfu.droidpractice1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import coil.load
import ru.urfu.droidpractice1.databinding.ActivitySecondBinding

class SecondActivity : ComponentActivity() {
    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("SecondActivity", "onCreate")
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.articleImage.load(getString(R.string.frontier_url)) {
            placeholder(R.drawable.frontier)
            error(R.drawable.frontier)
        }
        binding.readSwitch.isChecked = savedInstanceState?.getBoolean(EXTRA_READ)
            ?: intent.getBooleanExtra(EXTRA_READ, false)
        setReadResult(binding.readSwitch.isChecked)
        binding.readSwitch.setOnCheckedChangeListener { _, checked -> setReadResult(checked) }
        binding.toolbar.setNavigationContentDescription(R.string.back)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    private fun setReadResult(checked: Boolean) {
        setResult(RESULT_OK, Intent().putExtra(EXTRA_READ, checked))
    }

    override fun onStart() {
        super.onStart()
        Log.d("SecondActivity", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("SecondActivity", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("SecondActivity", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("SecondActivity", "onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("SecondActivity", "onRestart")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean(EXTRA_READ, binding.readSwitch.isChecked)
        Log.d("SecondActivity", "onSaveInstanceState")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("SecondActivity", "onDestroy")
    }

    companion object {
        const val EXTRA_READ = "ru.urfu.droidpractice1.EXTRA_READ"
    }
}
