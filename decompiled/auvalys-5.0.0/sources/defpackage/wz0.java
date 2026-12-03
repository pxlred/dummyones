package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.auvalys.music.AuvalysApp;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wz0 implements qn2 {
    public static final wz0 b = new wz0(0);
    public static final wz0 c = new wz0(1);
    public static final wz0 d = new wz0(2);
    public static final wz0 e = new wz0(3);
    public static final wz0 f = new wz0(4);
    public static volatile boolean g = true;
    public final /* synthetic */ byte a;

    public /* synthetic */ wz0(byte b2) {
        this.a = b2;
    }

    public static void g(Activity activity, Intent intent) {
        Object value;
        Object objA;
        if (intent == null || !tt3.o0(intent.getAction(), "com.auvalys.music.action.UPDATE")) {
            return;
        }
        boolean booleanExtra = false;
        try {
            try {
                booleanExtra = intent.getBooleanExtra("com.auvalys.music.extra.UPDATE_HANDLED", false);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            s22.y(intent);
        }
        if (booleanExtra) {
            return;
        }
        try {
            try {
                intent.putExtra("com.auvalys.music.extra.UPDATE_HANDLED", true).getClass();
            } catch (Exception unused3) {
            }
        } catch (Exception unused4) {
            intent.replaceExtras((Bundle) null).getClass();
        }
        try {
            new xw5(activity).b.cancel(null, 4210);
        } catch (Throwable unused5) {
        }
        ek9 ek9Var = ek9.a;
        zk9 zk9Var = (zk9) ek9.c.X.getValue();
        if (tt3.o0(zk9Var, tk9.a)) {
            ek9.d(activity);
            return;
        }
        if (zk9Var instanceof sk9) {
            sj8 sj8Var = ek9.b;
            do {
                value = sj8Var.getValue();
                objA = (zk9) value;
                if (objA instanceof sk9) {
                    objA = sk9.a((sk9) objA, 0L, 0L, false, 15);
                }
            } while (!sj8Var.l(value, objA));
        }
    }

    @Override // defpackage.qn2
    public final void b(AuvalysApp auvalysApp, bq bqVar) {
        byte b2 = 3;
        byte b3 = 2;
        ek1 ek1Var = null;
        switch (this.a) {
            case 0:
                u02.C0 = t.J0;
                i52.g = fe1.a;
                break;
            case 1:
                ae7 ae7Var = ae7.a;
                rr5.Y(bqVar.b, null, null, new n6(bqVar, ek1Var, (byte) 5), 3);
                break;
            case 2:
                Context applicationContext = auvalysApp.getApplicationContext();
                applicationContext.getClass();
                rr5.Y(y76.D(applicationContext).b, null, null, new nb(applicationContext, ek1Var, (byte) 6), 3);
                break;
            case 3:
                Context applicationContext2 = auvalysApp.getApplicationContext();
                Application application = applicationContext2 instanceof Application ? (Application) applicationContext2 : null;
                if (application != null) {
                    ck1 ck1Var = bqVar.b;
                    px1 px1Var = w32.a;
                    rr5.Y(ck1Var, mw1.Z, null, new vl(b3, ek1Var, (byte) 10), 2);
                    application.registerActivityLifecycleCallbacks(new jw3(b3));
                    break;
                }
                break;
            default:
                Context applicationContext3 = auvalysApp.getApplicationContext();
                Application application2 = applicationContext3 instanceof Application ? (Application) applicationContext3 : null;
                if (application2 != null) {
                    ck1 ck1Var2 = bqVar.b;
                    px1 px1Var2 = w32.a;
                    rr5.Y(ck1Var2, mw1.Z, null, new ht6((Object) application2, (Object) bqVar, ek1Var, (byte) 23), 2);
                    application2.registerActivityLifecycleCallbacks(new jw3(b2));
                    break;
                }
                break;
        }
    }

    public void f(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-268448725);
        int i2 = i & 1;
        if (b33Var.S(i2, i2 != 0)) {
            kl8.e(0, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gk5(this, i, (byte) 27);
        }
    }

    @Override // defpackage.qn2
    public final String getId() {
        switch (this.a) {
            case 0:
                return "chord";
            case 1:
                return "home";
            case 2:
                return "lockscreen";
            case 3:
                return "seal";
            default:
                return "update";
        }
    }
}
