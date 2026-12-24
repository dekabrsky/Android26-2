package ru.urfu.droidpractice1

import android.content.Intent
import android.os.Bundle
import coil.load
import ru.urfu.droidpractice1.databinding.ActivitySecondBinding

class SecondActivity : LoggingActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
        binding.image.load("https://picsum.photos/seed/coffee/800/450")

        binding.readSwitch.isChecked = intent.getBooleanExtra(EXTRA_READ, false)
        sendResult(binding.readSwitch.isChecked)
        binding.readSwitch.setOnCheckedChangeListener { _, checked -> sendResult(checked) }
    }

    private fun sendResult(read: Boolean) =
        setResult(RESULT_OK, Intent().putExtra(EXTRA_READ, read))

    companion object {
        const val EXTRA_READ = "extra_read"
    }
}
