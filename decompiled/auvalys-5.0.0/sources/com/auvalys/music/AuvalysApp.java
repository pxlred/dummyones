package com.auvalys.music;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import defpackage.ab6;
import defpackage.al3;
import defpackage.bl3;
import defpackage.bq;
import defpackage.cx0;
import defpackage.dd7;
import defpackage.dj9;
import defpackage.dk3;
import defpackage.el9;
import defpackage.eo2;
import defpackage.gv4;
import defpackage.h13;
import defpackage.hr7;
import defpackage.kp2;
import defpackage.l0;
import defpackage.mf0;
import defpackage.o4;
import defpackage.p77;
import defpackage.qn2;
import defpackage.r4;
import defpackage.rp8;
import defpackage.s55;
import defpackage.tg7;
import defpackage.tt3;
import defpackage.ug7;
import defpackage.uu5;
import defpackage.v62;
import defpackage.vy5;
import defpackage.wl1;
import defpackage.x58;
import defpackage.x6;
import defpackage.zd1;
import defpackage.zp1;
import defpackage.zx5;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class AuvalysApp extends Application implements x58 {
    public static final /* synthetic */ int Y = 0;
    public bq X;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [tg7] */
    @Override // defpackage.x58
    public final p77 a(Context context) {
        dk3 tg7Var;
        context.getClass();
        dk3 dk3Var = new dk3(context);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        byte b = 25;
        arrayList4.add(new r4(new uu5(new vy5(new x6(this, (byte) 11), (byte) 0)), dd7.a(el9.class), b));
        try {
            arrayList4.add(new r4(new gv4(context), dd7.a(el9.class), b));
        } catch (Throwable unused) {
        }
        try {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            arrayList.add(new zx5(applicationContext));
        } catch (Throwable unused2) {
        }
        arrayList.add(ab6.a);
        dk3Var.e = new zd1(s55.Q(arrayList), s55.Q(arrayList2), s55.Q(arrayList3), s55.Q(arrayList4), s55.Q(arrayList5));
        o4 o4Var = al3.a;
        o4 o4Var2 = bl3.a;
        zp1 zp1Var = new zp1(200);
        dk3Var.f.a.put(bl3.a, zp1Var);
        try {
            v62.G(context, dk3Var);
            tg7Var = dk3Var;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (!(tg7Var instanceof tg7)) {
            dk3Var = tg7Var;
        }
        return dk3Var.a();
    }

    @Override // android.app.Application
    public final void onCreate() {
        Object tg7Var;
        String processName;
        Object tg7Var2;
        bq bqVar;
        super.onCreate();
        hr7 hr7Var = hr7.a;
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            applicationContext = this;
        }
        hr7.c = applicationContext;
        h13 h13Var = mf0.a;
        mf0.a = new l0(1, hr7Var, hr7.class, "get", "get(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 9);
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.X = new bq(this);
        if (Build.VERSION.SDK_INT >= 28) {
            processName = Application.getProcessName();
        } else {
            try {
                tg7Var = rp8.E0(kp2.A0(new File("/proc/self/cmdline"), cx0.a), 0, ' ', '\n');
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            processName = (String) tg7Var;
        }
        if (processName == null || processName.equals(getPackageName())) {
            for (qn2 qn2Var : eo2.a()) {
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                try {
                    bqVar = this.X;
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (bqVar == null) {
                    tt3.N0("graph");
                    throw null;
                }
                qn2Var.b(this, bqVar);
                tg7Var2 = dj9.a;
                Throwable thA = ug7.a(tg7Var2);
                if (thA != null) {
                    Log.e("Auvalys", "feature " + qn2Var.getId() + " failed to start", thA);
                }
                long jUptimeMillis3 = SystemClock.uptimeMillis() - jUptimeMillis2;
                if (jUptimeMillis3 >= 15) {
                    StringBuilder sbQ = wl1.q("start of ", qn2Var.getId(), ": ", jUptimeMillis3);
                    sbQ.append(" ms");
                    Log.i("AuvalysPerf", sbQ.toString());
                }
            }
            Log.i("AuvalysPerf", "app start: " + (SystemClock.uptimeMillis() - jUptimeMillis) + " ms");
        }
    }
}
