package com.auvalys.music.feature.downloads;

import ai.onnxruntime.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import com.auvalys.music.MainActivity;
import defpackage.bi1;
import defpackage.bq;
import defpackage.ck1;
import defpackage.ek1;
import defpackage.f72;
import defpackage.l62;
import defpackage.lv;
import defpackage.mw1;
import defpackage.n52;
import defpackage.px1;
import defpackage.q55;
import defpackage.r55;
import defpackage.rr5;
import defpackage.s52;
import defpackage.sw5;
import defpackage.tr8;
import defpackage.tt3;
import defpackage.u52;
import defpackage.ur8;
import defpackage.w32;
import defpackage.y76;
import defpackage.yi8;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class DownloadService extends Service {
    public static final /* synthetic */ int h0 = 0;
    public final ck1 X;
    public yi8 Y;
    public boolean Z;

    public DownloadService() {
        tr8 tr8VarA = ur8.a();
        px1 px1Var = w32.a;
        this.X = r55.h(bi1.I(tr8VarA, q55.a.j0));
    }

    public final Notification a(s52 s52Var) throws Resources.NotFoundException {
        String quantityString;
        List list = s52Var.a;
        int size = list.size() + s52Var.b;
        if (size > 1 || list.size() != 1) {
            Resources resources = getResources();
            int i = size < 1 ? 1 : size;
            if (size < 1) {
                size = 1;
            }
            quantityString = resources.getQuantityString(R.plurals.downloads_notification_n_songs, i, Integer.valueOf(size));
            quantityString.getClass();
        } else {
            quantityString = ((n52) list.get(0)).b;
        }
        Iterator it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((n52) it.next()).c;
        }
        Iterator it2 = list.iterator();
        long j2 = 0;
        while (it2.hasNext()) {
            j2 += ((n52) it2.next()).d;
        }
        PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class).addFlags(536870912), 201326592);
        PendingIntent service = PendingIntent.getService(this, 1, new Intent(this, (Class<?>) DownloadService.class).setAction("com.auvalys.music.downloads.CANCEL_ALL"), 201326592);
        sw5 sw5Var = new sw5(this, "auvalys_downloads");
        sw5Var.u.icon = android.R.drawable.stat_sys_download;
        sw5Var.e = sw5.c(quantityString);
        sw5Var.f = sw5.c(getString(R.string.downloads_notification_text));
        sw5Var.d(8, true);
        sw5Var.d(2, true);
        sw5Var.v = true;
        sw5Var.p = "progress";
        sw5Var.g = activity;
        int i2 = j2 > 0 ? (int) ((j * 100) / j2) : 0;
        boolean z = j2 <= 0;
        sw5Var.l = (byte) 100;
        sw5Var.m = i2;
        sw5Var.n = z;
        sw5Var.a(getString(R.string.downloads_cancel), service);
        Notification notificationB = sw5Var.b();
        notificationB.getClass();
        return notificationB;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        l62 l62Var = l62.a;
        l62.o = true;
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null && notificationManager.getNotificationChannel("auvalys_downloads") == null) {
            NotificationChannel notificationChannel = new NotificationChannel("auvalys_downloads", getString(R.string.downloads_channel), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        l62 l62Var = l62.a;
        l62.o = false;
        r55.B(this.X, null);
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ek1 ek1Var = null;
        byte b = 2;
        boolean z = false;
        Object[] objArr = 0;
        if (tt3.o0(intent != null ? intent.getAction() : null, "com.auvalys.music.downloads.CANCEL_ALL")) {
            l62 l62Var = l62.a;
            bq bqVarD = y76.D(this);
            Context applicationContext = getApplicationContext();
            ck1 ck1Var = bqVarD.b;
            px1 px1Var = w32.a;
            rr5.Y(ck1Var, mw1.Z, null, new u52(applicationContext, bqVarD, ek1Var, (byte) (objArr == true ? 1 : 0)), 2);
        }
        if (!this.Z) {
            try {
                f72.X(this, 4107, a((s52) l62.m.getValue()), Build.VERSION.SDK_INT >= 29 ? 1 : 0);
                z = true;
            } catch (Exception e) {
                Log.i("AuvalysDownloads", "download notification could not go foreground", e);
            }
            this.Z = z;
            if (!z) {
                stopSelf();
                return 2;
            }
        }
        if (this.Y == null) {
            this.Y = rr5.Y(this.X, null, null, new lv(this, ek1Var, b), 3);
        }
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
