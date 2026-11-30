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
        Log.d(TAG, "onCreate")
        binding = ActivitySecondBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        binding.image.load(getString(R.string.second_article_image))

        val alreadyRead = savedInstanceState?.getBoolean(EXTRA_IS_READ)
            ?: intent.getBooleanExtra(EXTRA_IS_READ, false)
        binding.readSwitch.isChecked = alreadyRead

        setResult(
            RESULT_OK,
            Intent().putExtra(EXTRA_IS_READ, alreadyRead)
        )

        binding.readSwitch.setOnCheckedChangeListener { _, isChecked ->
            setResult(
                RESULT_OK,
                Intent().putExtra(EXTRA_IS_READ, isChecked)
            )
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d(TAG, "onSaveInstanceState")
        outState.putBoolean(EXTRA_IS_READ, binding.readSwitch.isChecked)
    }

    companion object {
        private const val TAG = "SecondActivity"
    }
}
