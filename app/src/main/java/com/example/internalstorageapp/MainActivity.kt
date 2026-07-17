package com.example.internalstorageapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import java.io.File

class MainActivity : AppCompatActivity() {

    lateinit var editNote: EditText
    lateinit var btnSave: Button
    lateinit var btnRead: Button
    lateinit var btnCache: Button
    lateinit var txtOutput: TextView

    val noteFile = "note.txt"
    val cacheFile = "cache.txt"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editNote = findViewById(R.id.editNote)
        btnSave = findViewById(R.id.btnSave)
        btnRead = findViewById(R.id.btnRead)
        btnCache = findViewById(R.id.btnCache)
        txtOutput = findViewById(R.id.txtOutput)

        // Check cache when app starts
        val cache = File(cacheDir, cacheFile)

        if (cache.exists()) {
            txtOutput.text = "Cache: ${cache.readText()}"
        }

        btnSave.setOnClickListener {

            val text = editNote.text.toString()

            File(filesDir, noteFile).writeText(text)

            Toast.makeText(this, "Note Saved", Toast.LENGTH_SHORT).show()

        }

        btnRead.setOnClickListener {

            val file = File(filesDir, noteFile)

            if (file.exists()) {

                txtOutput.text = file.readText()

            } else {

                txtOutput.text = "No note found"

            }

        }

        btnCache.setOnClickListener {

            val text = editNote.text.toString()

            File(cacheDir, cacheFile).writeText(text)

            Toast.makeText(this, "Saved to Cache", Toast.LENGTH_SHORT).show()

        }

    }

}