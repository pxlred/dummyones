package defpackage;

import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rx4 {
    public static final rx4 a = new rx4();
    public static final sj8 b = k75.k(null);
    public static px4 c;
    public static Context d;
    public static int e;

    public static void a(Context context) {
        Object tg7Var;
        Object tg7Var2;
        Intent intent;
        if (c != null) {
            return;
        }
        d = context;
        try {
            tg7Var = l80.T(context);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        String str = (String) tg7Var;
        if (str == null) {
            return;
        }
        px4 px4Var = new px4();
        try {
            px4Var.X = context.getApplicationContext();
            intent = new Intent("android.support.customtabs.action.CustomTabsService");
        } catch (Throwable th2) {
            tg7Var2 = new tg7(th2);
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Service Intents must be explicit");
        }
        intent.setPackage(str);
        tg7Var2 = Boolean.valueOf(context.bindService(intent, px4Var, 33));
        if (ug7.a(tg7Var2) != null) {
            tg7Var2 = Boolean.FALSE;
        }
        if (((Boolean) tg7Var2).booleanValue()) {
            c = px4Var;
        } else {
            Log.i("AuvalysAccount", "browser service not bound");
        }
    }

    public static void b() {
        px4 px4Var;
        if (e <= 0) {
            k50 k50Var = (k50) p50.d.getValue();
            if ((k50Var instanceof i50) || (k50Var instanceof j50) || (px4Var = c) == null) {
                return;
            }
            c = null;
            b.m(null);
            try {
                Context context = d;
                if (context != null) {
                    context.unbindService(px4Var);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, fk1 fk1Var) {
        qx4 qx4Var;
        if (fk1Var instanceof qx4) {
            qx4Var = (qx4) fk1Var;
            int i = qx4Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qx4Var.j0 = i - Integer.MIN_VALUE;
            } else {
                qx4Var = new qx4(this, fk1Var);
            }
        }
        Object obj = qx4Var.h0;
        int i2 = qx4Var.j0;
        int i3 = 2;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            wq1 wq1Var = (wq1) b.getValue();
            if (wq1Var != null) {
                return wq1Var;
            }
            px1 px1Var = w32.a;
            q83 q83Var = q55.a;
            v7 v7Var = new v7(context, ek1Var, (byte) 9);
            qx4Var.j0 = 1;
            if (rr5.x0(q83Var, v7Var, qx4Var) != jm1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        b7 b7Var = new b7(i3, ek1Var, (byte) 16);
        qx4Var.j0 = 2;
        Object objX = c0a.x(900L, b7Var, qx4Var);
        return objX == jm1Var ? jm1Var : objX;
    }
}
