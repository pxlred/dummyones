package com.auvalys.music.feature.recognition;

import ai.onnxruntime.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.IBinder;
import defpackage.bi1;
import defpackage.c0a;
import defpackage.ck1;
import defpackage.dj9;
import defpackage.ek1;
import defpackage.f72;
import defpackage.o50;
import defpackage.px1;
import defpackage.q55;
import defpackage.r55;
import defpackage.rr5;
import defpackage.sw5;
import defpackage.tg7;
import defpackage.tr8;
import defpackage.tt3;
import defpackage.ub7;
import defpackage.ur8;
import defpackage.w32;
import defpackage.ww6;
import defpackage.xw5;
import defpackage.yi8;
import defpackage.za7;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class RecognitionService extends Service {
    public static final /* synthetic */ int Z = 0;
    public final ck1 X;
    public yi8 Y;

    public RecognitionService() {
        tr8 tr8VarA = ur8.a();
        px1 px1Var = w32.a;
        this.X = r55.h(bi1.I(tr8VarA, q55.a.j0));
    }

    public final Object a(za7 za7Var, o50 o50Var) {
        String str = za7Var.g;
        ek1 ek1Var = null;
        if (str == null && (str = za7Var.h) == null) {
            return null;
        }
        return c0a.x(1500L, new ub7((Object) this, (Object) str, ek1Var, (byte) 1), o50Var);
    }

    public final Notification b(String str) {
        PendingIntent service = PendingIntent.getService(this, 1, new Intent(this, (Class<?>) RecognitionService.class).setAction("com.auvalys.music.recognition.CANCEL"), 201326592);
        sw5 sw5Var = new sw5(this, "recognition");
        sw5Var.u.icon = R.drawable.recognition_ic_mic;
        sw5Var.e = sw5.c(getString(R.string.recognition_title));
        sw5Var.f = sw5.c(str);
        sw5Var.d(2, true);
        sw5Var.d(8, true);
        sw5Var.v = true;
        sw5Var.l = (byte) 0;
        sw5Var.m = 0;
        sw5Var.n = true;
        sw5Var.p = "service";
        sw5Var.t = (byte) 1;
        sw5Var.a(getString(R.string.recognition_cancel), service);
        Notification notificationB = sw5Var.b();
        notificationB.getClass();
        return notificationB;
    }

    public final Notification c(String str, String str2, Bitmap bitmap, za7 za7Var) {
        int i = (int) (za7Var != null ? za7Var.a : 0L);
        int i2 = RecognitionActivity.D0;
        PendingIntent activity = PendingIntent.getActivity(this, i, ww6.d(this, false, za7Var != null ? Long.valueOf(za7Var.a) : null, 2), 201326592);
        sw5 sw5Var = new sw5(this, "recognition");
        sw5Var.u.icon = R.drawable.recognition_ic_mic;
        sw5Var.e = sw5.c(str);
        sw5Var.f = sw5.c(str2);
        sw5Var.e(bitmap);
        sw5Var.g = activity;
        sw5Var.d(16, true);
        sw5Var.d(8, true);
        sw5Var.p = "status";
        if (za7Var != null) {
            sw5Var.a(getString(R.string.recognition_notif_listen), activity);
        }
        Notification notificationB = sw5Var.b();
        notificationB.getClass();
        return notificationB;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        r55.B(this.X, null);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Object tg7Var;
        ek1 ek1Var = null;
        boolean zO0 = tt3.o0(intent != null ? intent.getAction() : null, "com.auvalys.music.recognition.CANCEL");
        yi8 yi8Var = this.Y;
        if (zO0) {
            if (yi8Var != null) {
                yi8Var.j(null);
            }
            try {
                stopForeground(1);
            } catch (Throwable unused) {
            }
            stopSelf();
            return 2;
        }
        if (yi8Var != null && yi8Var.d()) {
            return 2;
        }
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null && notificationManager.getNotificationChannel("recognition") == null) {
            NotificationChannel notificationChannel = new NotificationChannel("recognition", getString(R.string.recognition_channel), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        try {
            String string = getString(R.string.recognition_notif_listening);
            string.getClass();
            f72.X(this, 7101, b(string), Build.VERSION.SDK_INT >= 30 ? 128 : 0);
            tg7Var = dj9.a;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (!(tg7Var instanceof tg7)) {
            this.Y = rr5.Y(this.X, null, null, new o50((Object) this, ek1Var, (byte) 14), 3);
            return 2;
        }
        String string2 = getString(R.string.recognition_notif_failed);
        string2.getClass();
        try {
            new xw5(this).a(7102, c(string2, null, null, null));
        } catch (SecurityException unused2) {
        }
        stopSelf();
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        yi8 yi8Var = this.Y;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        try {
            stopForeground(1);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}
