package com.example.realcallapp

import android.os.Bundle
import android.provider.CallLog
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class CallLogFragment : Fragment(R.layout.fragment_call_log) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = CallLogAdapter(loadLogs())
    }

    private fun loadLogs(): List<CallLogModel> {

        val list = mutableListOf<CallLogModel>()

        val cursor = requireContext().contentResolver.query(
            CallLog.Calls.CONTENT_URI,
            null,
            null,
            null,
            CallLog.Calls.DATE + " DESC"
        )

        cursor?.use {

            val numberIndex = it.getColumnIndexOrThrow(CallLog.Calls.NUMBER)
            val nameIndex = it.getColumnIndexOrThrow(CallLog.Calls.CACHED_NAME)
            val typeIndex = it.getColumnIndexOrThrow(CallLog.Calls.TYPE)
            val dateIndex = it.getColumnIndexOrThrow(CallLog.Calls.DATE)
            val durationIndex = it.getColumnIndexOrThrow(CallLog.Calls.DURATION)

            while (it.moveToNext()) {

                val number = it.getString(numberIndex)
                val name = it.getString(nameIndex) ?: "Unknown"

                val type = when (it.getInt(typeIndex)) {
                    CallLog.Calls.INCOMING_TYPE -> "Incoming"
                    CallLog.Calls.OUTGOING_TYPE -> "Outgoing"
                    CallLog.Calls.MISSED_TYPE -> "Missed"
                    else -> "Other"
                }

                val date = SimpleDateFormat("dd MMM hh:mm a", Locale.getDefault())
                    .format(Date(it.getLong(dateIndex)))

                val duration = it.getString(durationIndex)

                list.add(CallLogModel(name, number, type, date, duration))
            }
        }

        return list
    }
}