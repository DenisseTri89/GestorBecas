package com.example.becas.utils

import android.content.Context
import com.google.android.gms.wearable.Wearable

class MessageSender(private val context: Context) {

    fun sendMessageToWear(message: String) {
        Wearable.getNodeClient(context).connectedNodes
            .addOnSuccessListener { nodes ->
                for (node in nodes) {
                    Wearable.getMessageClient(context)
                        .sendMessage(node.id, Constants.MESSAGE_PATH, message.toByteArray())
                        .addOnSuccessListener {

                        }
                        .addOnFailureListener {

                        }
                }
            }
    }
}