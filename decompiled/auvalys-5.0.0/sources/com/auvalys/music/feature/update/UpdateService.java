package com.auvalys.music.feature.update;

import ai.onnxruntime.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import defpackage.bi1;
import defpackage.ck1;
import defpackage.ek1;
import defpackage.ek9;
import defpackage.f72;
import defpackage.jl8;
import defpackage.px1;
import defpackage.q55;
import defpackage.r55;
import defpackage.rr5;
import defpackage.sk9;
import defpackage.tr8;
import defpackage.tt3;
import defpackage.ub7;
import defpackage.ur8;
import defpackage.w32;
import defpackage.yi8;
import defpackage.yk9;
import defpackage.zk9;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class UpdateService extends Service {
    public static final /* synthetic */ int h0 = 0;
    public final ck1 X;
    public yi8 Y;
    public boolean Z;

    public UpdateService() {
        tr8 tr8VarA = ur8.a();
        px1 px1Var = w32.a;
        this.X = r55.h(bi1.I(tr8VarA, q55.a.j0));
    }

    public final Notification a(zk9 zk9Var) {
        PendingIntent service = PendingIntent.getService(this, 0, new Intent(this, (Class<?>) UpdateService.class).setAction("com.auvalys.music.action.UPDATE_CANCEL"), 201326592);
        if (!(zk9Var instanceof sk9)) {
            String string = getString(R.string.update_preparing);
            string.getClass();
            return jl8.o(this, string, 0L, 0L, service);
        }
        String string2 = getString(R.string.update_downloading);
        string2.getClass();
        sk9 sk9Var = (sk9) zk9Var;
        return jl8.o(this, string2, sk9Var.c, sk9Var.d, service);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null && notificationManager.getNotificationChannel("auvalys_updates") == null) {
            NotificationChannel notificationChannel = new NotificationChannel("auvalys_updates", getString(R.string.update_channel), 2);
            notificationChannel.setShowBadge(false);
            notificationChannel.setSound(null, null);
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        r55.B(this.X, null);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        ek1 ek1Var = null;
        if (tt3.o0(intent != null ? intent.getAction() : null, "com.auvalys.music.action.UPDATE_CANCEL")) {
            ek9 ek9Var = ek9.a;
            ek9.c(this);
            if (!this.Z) {
                stopSelf();
                return 2;
            }
        }
        zk9 zk9Var = (zk9) ek9.c.X.getValue();
        byte b = 29;
        if (!this.Z) {
            try {
                f72.X(this, 4211, a(zk9Var), Build.VERSION.SDK_INT >= 29 ? 1 : 0);
                z = true;
            } catch (Exception e) {
                Log.i("AuvalysUpdate", "update notification could not go foreground: ".concat(e.getClass().getSimpleName()));
                z = false;
            }
            this.Z = z;
            if (!z) {
                stopSelf();
                return 2;
            }
        }
        if ((zk9Var instanceof sk9) || ((zk9Var instanceof yk9) && !((yk9) zk9Var).c)) {
            if (this.Y == null) {
                this.Y = rr5.Y(this.X, null, null, new ub7(this, ek1Var, b), 3);
            }
            return 2;
        }
        try {
            stopForeground(1);
        } catch (Throwable unused) {
        }
        this.Z = false;
        stopSelf();
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        try {
            stopForeground(1);
        } catch (Throwable unused) {
        }
        this.Z = false;
        stopSelf();
    }
}
