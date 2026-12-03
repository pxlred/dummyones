package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u6 {
    public static final u6 a = new u6();
    public static final e86 b = n62.N(null);
    public static final e86 c = n62.N(Boolean.FALSE);
    public static g76 d;
    public static volatile int e;

    public static void a(bq bqVar, f13 f13Var, boolean z) {
        ck1 ck1Var = bqVar.b;
        px1 px1Var = w32.a;
        rr5.Y(ck1Var, q55.a, null, new r6(bqVar, z, f13Var, (ek1) null), 2);
    }

    public static q6 b() {
        return (q6) b.getValue();
    }

    public static void c(bq bqVar, f13 f13Var, boolean z) {
        bqVar.getClass();
        f13Var.getClass();
        ck1 ck1Var = bqVar.b;
        px1 px1Var = w32.a;
        rr5.Y(ck1Var, q55.a, null, new s6((Object) bqVar, (Object) f13Var, z, (ek1) null, (byte) 0), 2);
    }

    public static void d(q6 q6Var) {
        b.setValue(q6Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Context context, fk1 fk1Var) {
        t6 t6Var;
        q7 q7Var;
        if (fk1Var instanceof t6) {
            t6Var = (t6) fk1Var;
            int i = t6Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                t6Var.l0 = i - Integer.MIN_VALUE;
            } else {
                t6Var = new t6(this, fk1Var);
            }
        }
        Object objC = t6Var.j0;
        int i2 = t6Var.l0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objC);
            b8 b8Var = b8.a;
            t6Var.h0 = context;
            t6Var.l0 = 1;
            objC = b8Var.c(context, t6Var);
            if (objC != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q7Var = t6Var.i0;
            x32.R(objC);
            hb8 hb8Var = (hb8) objC;
            String str = q7Var == null ? q7Var.a : null;
            return Boolean.valueOf(str == null && !rp8.e0(str) && str.equals(hb8Var != null ? hb8Var.a : null));
        }
        context = t6Var.h0;
        x32.R(objC);
        q7 q7Var2 = (q7) objC;
        fb8 fb8Var = fb8.a;
        t6Var.h0 = null;
        t6Var.i0 = q7Var2;
        t6Var.l0 = 2;
        Object objB = fb8Var.b(context, t6Var);
        if (objB != jm1Var) {
            q7Var = q7Var2;
            objC = objB;
            hb8 hb8Var2 = (hb8) objC;
            if (q7Var == null) {
            }
            return Boolean.valueOf(str == null && !rp8.e0(str) && str.equals(hb8Var2 != null ? hb8Var2.a : null));
        }
        return jm1Var;
    }
}
