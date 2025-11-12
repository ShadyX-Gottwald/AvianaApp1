package skosana.avianaapp1.Features.Notifications

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import skosana.avianaapp1.MainActivity
import skosana.avianaapp1.Presentation.Common.ToastMsg
import skosana.avianaapp1.R


const val NOTIFICATION_CHANNEL_ID = "ch-1"
const val NOTIFICATION_CHANNEL_NAME = "Test Notification"
const  val  NOTIFICATION_ID = 100
const val REQUEST_CODE = 200
const  val REPLY_ACTION = "REPLY_ACTION"
const  val DELETE_ACTION = "DELETE_ACTION"
const val LIKE_ACTION = "LIKE_ACTION"

class NotificationService(
    private val context: Context
) {
    private val notificationManager =
        context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    // Create pending intents for actions
    val replyIntent = Intent(context, MainActivity::class.java).apply {
        action = REPLY_ACTION
    }
    private val myIntent = Intent(context , MainActivity::class.java)

    private val pendingIntent =
        PendingIntent.getActivity(context ,
            REQUEST_CODE,
            myIntent
            , PendingIntent.FLAG_IMMUTABLE)

    val replyPendingIntent = PendingIntent.getBroadcast(
        context,
        0,
        replyIntent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    ).apply {  }

    val deleteIntent = Intent(context, MainActivity::class.java).apply {
        action = DELETE_ACTION

    }
    val deletePendingIntent = PendingIntent.getBroadcast(
        context,
        1,
        deleteIntent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    ).apply{
        //ToastMsg(context,"Deleting Dismiss").show()
    }

    val likeIntent = Intent(context, MainActivity::class.java).apply {
        action = LIKE_ACTION
    }
    val likePendingIntent = PendingIntent.getBroadcast(
        context,
        2,
        likeIntent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    fun showNotification() {
        val notification = NotificationCompat.Builder(context , NOTIFICATION_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("Hello World")
            .setContentText("Initial Test")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .addAction(
                NotificationCompat.Action.Builder(
                    android.R.drawable.ic_menu_preferences,
                    "Like",
                    likePendingIntent
                ).build()
                    .apply {
                        ToastMsg(context,"Like").show()
                    }
            )
            .addAction(
                NotificationCompat.Action.Builder(
                    android.R.drawable.ic_menu_send,
                    "Reply",
                    replyPendingIntent
                ).build()
            )
            .addAction(
                NotificationCompat.Action.Builder(
                    android.R.drawable.ic_menu_delete,
                    "Delete",
                    deletePendingIntent
                ).build()


            )


            .setAutoCancel(true)

            .build()
        notificationManager.notify(NOTIFICATION_ID,notification)

    }
}