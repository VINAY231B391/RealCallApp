package com.example.realcallapp

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class DialFragment : Fragment(R.layout.fragment_dial) {

    private var input = ""
    private lateinit var tvNumber: TextView
    private lateinit var tvTimer: TextView

    private val handler = Handler()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        tvNumber = view.findViewById(R.id.tvNumber)
        tvTimer = view.findViewById(R.id.tvTimer)

        val buttons = listOf(
            R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6,
            R.id.btn7, R.id.btn8, R.id.btn9,
            R.id.btnStar, R.id.btn0, R.id.btnHash
        )

        buttons.forEach { id ->
            view.findViewById<Button>(id).setOnClickListener {
                input += (it as Button).text
                tvNumber.text = input
            }
        }

        view.findViewById<Button>(R.id.btnCall).setOnClickListener {

            if (input.isEmpty()) {
                tvNumber.text = "Enter Number"
                return@setOnClickListener
            }

            val intent = Intent(Intent.ACTION_CALL)
            intent.data = Uri.parse("tel:$input")

            if (requireContext().checkSelfPermission(Manifest.permission.CALL_PHONE)
                == PackageManager.PERMISSION_GRANTED
            ) {
                startActivity(intent)
            }
        }

        startTimer()
    }

    private fun startTimer() {

        val runnable = object : Runnable {
            override fun run() {

                if (CallTimer.isCallActive) {

                    val seconds = ((System.currentTimeMillis() - CallTimer.startTime) / 1000).toInt()
                    val min = seconds / 60
                    val sec = seconds % 60

                    tvTimer.text = String.format("%02d:%02d", min, sec)
                } else {
                    tvTimer.text = "00:00"
                }

                handler.postDelayed(this, 1000)
            }
        }

        handler.post(runnable)
    }
}