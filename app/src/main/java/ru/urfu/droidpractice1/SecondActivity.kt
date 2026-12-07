package ru.urfu.droidpractice1

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import com.bumptech.glide.Glide
import ru.urfu.droidpractice1.databinding.ActivitySecondBinding

class SecondActivity : ComponentActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        Glide.with(this)
            .load(getString(R.string.milky_oolong_image_url))
            .centerCrop()
            .into(binding.ivArticleImage)

        val initialIsRead = savedInstanceState?.getBoolean(MainActivity.EXTRA_IS_READ)
            ?: intent.getBooleanExtra(MainActivity.EXTRA_IS_READ, false)

        binding.switchRead.isChecked = initialIsRead
        updateResult(initialIsRead)

        binding.switchRead.setOnCheckedChangeListener { _, isChecked ->
            updateResult(isChecked)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean(MainActivity.EXTRA_IS_READ, binding.switchRead.isChecked)
    }

    private fun updateResult(isRead: Boolean) {
        val resultIntent = Intent().apply {
            putExtra(MainActivity.EXTRA_IS_READ, isRead)
        }
        setResult(Activity.RESULT_OK, resultIntent)
    }
}