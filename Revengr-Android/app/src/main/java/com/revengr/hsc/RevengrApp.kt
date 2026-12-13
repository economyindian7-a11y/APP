package com.revengr.hsc
import android.app.Application
import com.revengr.hsc.notifications.StudyReminderWorker
class RevengrApp: Application(){ override fun onCreate(){ super.onCreate(); StudyReminderWorker.schedule(this) } }
