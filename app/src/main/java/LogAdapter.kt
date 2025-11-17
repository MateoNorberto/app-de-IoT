package com.example.simpledashboard.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.simpledashboard.R
import com.example.simpledashboard.model.LogItem

class LogAdapter(private val logs: List<LogItem>) :
    RecyclerView.Adapter<LogAdapter.LogViewHolder>() {

    class LogViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtLogTime: TextView = view.findViewById(R.id.txtLogTime)
        val txtLogMsg: TextView = view.findViewById(R.id.txtLogMsg)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LogViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_log, parent, false)
        return LogViewHolder(view)
    }

    override fun onBindViewHolder(holder: LogViewHolder, position: Int) {
        val log = logs[position]
        holder.txtLogTime.text = log.time
        holder.txtLogMsg.text = log.message
    }

    override fun getItemCount(): Int = logs.size
}
