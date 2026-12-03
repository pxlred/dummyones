package com.auvalys.music.feature.update;

import ai.onnxruntime.R;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.auvalys.music.MainActivity;
import defpackage.ek9;
import defpackage.jl8;
import defpackage.n69;
import defpackage.sw5;
import defpackage.tt3;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class UpdateReplacedReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        if (tt3.o0(intent.getAction(), "android.intent.action.MY_PACKAGE_REPLACED")) {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("update_state", 0);
            sharedPreferences.getClass();
            long j = sharedPreferences.getLong("pending_code", 0L);
            if (j > 0) {
                SharedPreferences sharedPreferences2 = context.getApplicationContext().getSharedPreferences("update_state", 0);
                sharedPreferences2.getClass();
                sharedPreferences2.edit().remove("pending_code").remove("session_id").commit();
                ek9 ek9Var = ek9.a;
                if (ek9.e(context) >= j) {
                    sw5 sw5VarC = jl8.c(context);
                    sw5VarC.e = sw5.c(context.getString(R.string.update_done));
                    sw5VarC.f = sw5.c(context.getString(R.string.update_installed, "5.0.0"));
                    sw5VarC.g = PendingIntent.getActivity(context, 4, new Intent(context, (Class<?>) MainActivity.class).addFlags(536870912), 201326592);
                    sw5VarC.d(16, true);
                    Notification notificationB = sw5VarC.b();
                    notificationB.getClass();
                    jl8.n(context, 4213, notificationB);
                }
            }
            try {
                n69.s(context);
            } catch (Throwable unused) {
            }
        }
    }
}
