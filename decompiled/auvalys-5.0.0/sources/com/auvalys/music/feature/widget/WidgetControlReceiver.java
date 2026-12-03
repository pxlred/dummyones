package com.auvalys.music.feature.widget;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.auvalys.music.playback.PlaybackService;
import defpackage.ao9;
import defpackage.bq;
import defpackage.ck1;
import defpackage.dj9;
import defpackage.ds1;
import defpackage.ev5;
import defpackage.fa5;
import defpackage.fy9;
import defpackage.hr1;
import defpackage.mw1;
import defpackage.nh6;
import defpackage.px1;
import defpackage.qa2;
import defpackage.r24;
import defpackage.rr5;
import defpackage.st3;
import defpackage.tg7;
import defpackage.tt3;
import defpackage.ug7;
import defpackage.v95;
import defpackage.vc7;
import defpackage.vy9;
import defpackage.w32;
import defpackage.y76;
import defpackage.y95;
import defpackage.yn9;
import defpackage.yq3;
import defpackage.zw5;
import defpackage.zy7;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class WidgetControlReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    public static final void a(vc7 vc7Var, BroadcastReceiver.PendingResult pendingResult) {
        if (vc7Var.X) {
            return;
        }
        vc7Var.X = true;
        try {
            pendingResult.finish();
        } catch (Throwable unused) {
        }
    }

    public static void b(nh6 nh6Var, String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1896775292) {
            if (str.equals("com.auvalys.music.widget.PREVIOUS")) {
                nh6Var.S();
                return;
            }
            return;
        }
        if (iHashCode == -406870016) {
            if (str.equals("com.auvalys.music.widget.NEXT")) {
                nh6Var.F0();
            }
        } else if (iHashCode == 1136280664 && str.equals("com.auvalys.music.widget.PLAY_PAUSE")) {
            if (nh6Var.h0()) {
                nh6Var.e();
                return;
            }
            if (nh6Var.i() == 1 && nh6Var.O0() > 0) {
                nh6Var.c();
            }
            nh6Var.j();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Object tg7Var;
        BroadcastReceiver.PendingResult pendingResult;
        vc7 vc7Var;
        context.getClass();
        intent.getClass();
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (action.equals("com.auvalys.music.widget.LIKE")) {
            applicationContext.getClass();
            Handler handler = fy9.a;
            zw5 zw5Var = fy9.d;
            if (zw5Var == null) {
                return;
            }
            boolean z = true ^ zw5Var.h;
            String str = zw5Var.a;
            str.getClass();
            zw5 zw5Var2 = fy9.d;
            if (zw5Var2 != null && tt3.o0(zw5Var2.a, str)) {
                fy9.d = zw5.a(zw5Var2, z, 127);
            }
            Handler handler2 = vy9.a;
            vy9.a(applicationContext, false);
            bq bqVarD = y76.D(applicationContext);
            ck1 ck1Var = bqVarD.b;
            px1 px1Var = w32.a;
            rr5.Y(ck1Var, mw1.Z, null, new hr1(bqVarD, zw5Var, z, null), 2);
            return;
        }
        Handler handler3 = fy9.a;
        nh6 nh6Var = fy9.c;
        if (nh6Var != null) {
            try {
                b(nh6Var, action);
                tg7Var = dj9.a;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            Throwable thA = ug7.a(tg7Var);
            if (thA != null) {
                Log.w("AuvalysWidget", "control failed", thA);
                return;
            }
            return;
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        yq3 yq3Var = null;
        Handler handler4 = new Handler(Looper.getMainLooper());
        vc7 vc7Var2 = new vc7();
        try {
            zy7 zy7Var = new zy7(applicationContext, new ComponentName(applicationContext, (Class<?>) PlaybackService.class));
            Bundle bundle = Bundle.EMPTY;
            r24 r24Var = new r24((byte) 7);
            Looper looperT = ao9.t();
            fa5 fa5Var = new fa5(looperT);
            if (zy7Var.a.e()) {
                yq3Var = new yq3((Object) new ds1(new ev5(applicationContext, (byte) 1)), (byte) 8);
            }
            ao9.P(new Handler(looperT), new v95(fa5Var, new y95(applicationContext, zy7Var, bundle, r24Var, looperT, fa5Var, yq3Var), (byte) 0));
            handler4.postDelayed(new yn9(fa5Var, vc7Var2, this, pendingResultGoAsync), 8000L);
            pendingResult = pendingResultGoAsync;
            vc7Var = vc7Var2;
            try {
                fa5Var.a(new qa2(fa5Var, this, handler4, action, vc7Var, pendingResult, (byte) 1), st3.t(applicationContext));
            } catch (Throwable th2) {
                th = th2;
                Log.w("AuvalysWidget", "player not reachable", th);
                a(vc7Var, pendingResult);
            }
        } catch (Throwable th3) {
            th = th3;
            pendingResult = pendingResultGoAsync;
            vc7Var = vc7Var2;
        }
    }
}
