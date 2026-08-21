package com.example.broadcastbestpractice

import android.app.AlertDialog
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.os.ResultReceiver
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.broadcastbestpractice.ui.login.LoginActivity

open class BaseActivity : AppCompatActivity() {

    lateinit var receiver: ForeceOfflineReceiver
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ActivityCollector.addActivity(this)
    }

    override fun onResume() {
        super.onResume()
        val intentFilter = IntentFilter()
        intentFilter.addAction("com.example.broadcastbestpractice.FORCE_OFFLINE")
        receiver =ForeceOfflineReceiver()
        ContextCompat.registerReceiver(this,receiver,intentFilter,ContextCompat.RECEIVER_EXPORTED)
    }

    override fun onPause() {
        super.onPause()
        unregisterReceiver(receiver)
    }

    override fun onDestroy() {
        super.onDestroy()
        ActivityCollector.removeActivity(this)
    }

    inner class ForeceOfflineReceiver: BroadcastReceiver(){
        override fun onReceive(context: Context?, intent: Intent?) {
            AlertDialog.Builder(context).apply {
                setTitle("Warning")
                setMessage("you are forced to be offline. please try to login again.")
                setCancelable(false)
                setPositiveButton("OK") { _,_ ->
                    ActivityCollector.finishAll()
                    val intentBack = Intent(context, LoginActivity::class.java)
                    context?.startActivity(intentBack)
                }
                show()
            }
        }
    }
}