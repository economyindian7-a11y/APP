package com.revengr.hsc.notifications
import android.content.Context
import androidx.work.*
import java.util.Calendar
import java.util.concurrent.TimeUnit
class StudyReminderWorker(c:Context,p:WorkerParameters):Worker(c,p){
 override fun doWork()=Result.success()
 companion object { fun schedule(c:Context){ listOf(15,18,22).forEachIndexed{i,h->
 val n=Calendar.getInstance();val t=(n.clone() as Calendar).apply{set(Calendar.HOUR_OF_DAY,h);set(Calendar.MINUTE,0);set(Calendar.SECOND,0);if(before(n))add(Calendar.DAY_OF_YEAR,1)}
 val r=PeriodicWorkRequestBuilder<StudyReminderWorker>(1,TimeUnit.DAYS).setInitialDelay(t.timeInMillis-n.timeInMillis,TimeUnit.MILLISECONDS).build()
 WorkManager.getInstance(c).enqueueUniquePeriodicWork("study-reminder-$i",ExistingPeriodicWorkPolicy.UPDATE,r)
 } } }
}
