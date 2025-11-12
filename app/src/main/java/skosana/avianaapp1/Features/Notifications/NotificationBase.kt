package skosana.avianaapp1.Features.Notifications

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import io.realm.kotlin.Realm
import io.realm.kotlin.RealmConfiguration
import skosana.avianaapp1.Domain.Models.NotableBirdSightings.NotableBirdSightingsLocal


class NotificationBase : Application() {

    override fun onCreate() {
        super.onCreate()
        val notificationManager = applicationContext
            .getSystemService(NOTIFICATION_SERVICE) as NotificationManager

        val notificationChannel = NotificationChannel(
            NOTIFICATION_CHANNEL_ID ,
            NOTIFICATION_CHANNEL_NAME ,
            NotificationManager.IMPORTANCE_HIGH
        )


        val config = RealmConfiguration.Builder(
            schema = setOf(NotableBirdSightingsLocal::class)
        ).build()

        realm = Realm.open(config)
        notificationManager.createNotificationChannel(notificationChannel)
    }
    companion object {
        lateinit var realm: Realm
    }
}