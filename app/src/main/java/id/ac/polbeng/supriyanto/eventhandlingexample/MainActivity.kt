package id.ac.polbeng.supriyanto.eventhandlingexample

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar
import id.ac.polbeng.supriyanto.eventhandlingexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Aktifkan ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Klik biasa
        binding.btnDisplayMessage.setOnClickListener {
            Toast.makeText(this, "Hello World", Toast.LENGTH_LONG).show()
        }

        // Klik lama
        binding.btnDisplayMessage.setOnLongClickListener {
            Snackbar.make(binding.root, "Long Click", Snackbar.LENGTH_LONG).show()
            true // menandakan event sudah dikonsumsi
        }
    }
}
