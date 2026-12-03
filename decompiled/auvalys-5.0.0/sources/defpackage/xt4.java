package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xt4 {
    public static final xt4 a = new xt4();
    public static final or5 b = new or5();
    public static volatile boolean c;
    public static final sj8 d;
    public static final sj8 e;
    public static final sj8 f;
    public static final sj8 g;

    static {
        sj8 sj8VarK = k75.k(ge2.X);
        d = sj8VarK;
        e = sj8VarK;
        sj8 sj8VarK2 = k75.k(new st4());
        f = sj8VarK2;
        g = sj8VarK2;
    }

    public static File b(Context context) {
        return new File(context.getFilesDir(), "live");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, String str, String str2, fk1 fk1Var) {
        tt4 tt4Var;
        if (fk1Var instanceof tt4) {
            tt4Var = (tt4) fk1Var;
            int i = tt4Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                tt4Var.m0 = i - Integer.MIN_VALUE;
            } else {
                tt4Var = new tt4(this, fk1Var);
            }
        }
        Object obj = tt4Var.k0;
        int i2 = tt4Var.m0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        Object obj2 = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            tt4Var.h0 = context;
            tt4Var.i0 = str;
            tt4Var.j0 = str2;
            tt4Var.m0 = 1;
            if (c(context, tt4Var) != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str2 = tt4Var.j0;
        str = tt4Var.i0;
        context = tt4Var.h0;
        x32.R(obj);
        sj8 sj8Var = d;
        Iterable iterable = (Iterable) sj8Var.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (tt3.o0(((pt4) it.next()).a, str)) {
                    break;
                }
            }
        }
        List listN1 = i81.n1(500, i81.a1(new pt4(str, str2), (Collection) sj8Var.getValue()));
        sj8Var.n(null, listN1);
        px1 px1Var = w32.a;
        mw1 mw1Var = mw1.Z;
        as asVar = new as(context, listN1, ek1Var, (byte) 17);
        tt4Var.h0 = null;
        tt4Var.i0 = null;
        tt4Var.j0 = null;
        tt4Var.m0 = 2;
        return rr5.x0(mw1Var, asVar, tt4Var) == obj2 ? obj2 : dj9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
    
        if (defpackage.rr5.x0(r8, r6, r1) == r10) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v1, types: [mr5] */
    /* JADX WARN: Type inference failed for: r9v4, types: [mr5] */
    /* JADX WARN: Type inference failed for: r9v5, types: [mr5] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, fk1 fk1Var) {
        ut4 ut4Var;
        Context context2;
        or5 or5Var;
        dj9 dj9Var = dj9.a;
        if (fk1Var instanceof ut4) {
            ut4Var = (ut4) fk1Var;
            int i = ut4Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ut4Var.l0 = i - Integer.MIN_VALUE;
            } else {
                ut4Var = new ut4(this, fk1Var);
            }
        }
        Object obj = ut4Var.j0;
        jm1 jm1Var = jm1.X;
        int i2 = ut4Var.l0;
        ek1 ek1Var = null;
        try {
            if (i2 == 0) {
                x32.R(obj);
                if (c) {
                    return dj9Var;
                }
                or5 or5Var2 = b;
                ut4Var.h0 = context;
                ut4Var.i0 = or5Var2;
                ut4Var.l0 = 1;
                if (or5Var2.d(ut4Var) != jm1Var) {
                    context2 = context;
                    or5Var = or5Var2;
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5 mr5Var = ut4Var.i0;
                x32.R(obj);
                context = mr5Var;
                c = true;
                return dj9Var;
            }
            ?? r9 = ut4Var.i0;
            context2 = ut4Var.h0;
            x32.R(obj);
            or5Var = r9;
            if (c) {
                return dj9Var;
            }
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            w7 w7Var = new w7(context2, ek1Var, (byte) 3);
            ut4Var.h0 = null;
            ut4Var.i0 = or5Var;
            ut4Var.l0 = 2;
            context = or5Var;
        } finally {
            context.j(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (defpackage.rr5.x0(r6, r9, r0) == r5) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Context context, wr4 wr4Var, fk1 fk1Var) {
        vt4 vt4Var;
        if (fk1Var instanceof vt4) {
            vt4Var = (vt4) fk1Var;
            int i = vt4Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                vt4Var.l0 = i - Integer.MIN_VALUE;
            } else {
                vt4Var = new vt4(this, fk1Var);
            }
        }
        Object obj = vt4Var.j0;
        int i2 = vt4Var.l0;
        ek1 ek1Var = null;
        Object obj2 = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            vt4Var.h0 = context;
            vt4Var.i0 = wr4Var;
            vt4Var.l0 = 1;
            if (c(context, vt4Var) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wr4Var = vt4Var.i0;
        context = vt4Var.h0;
        x32.R(obj);
        sj8 sj8Var = f;
        st4 st4Var = (st4) wr4Var.b(sj8Var.getValue());
        sj8Var.m(st4Var);
        px1 px1Var = w32.a;
        mw1 mw1Var = mw1.Z;
        as asVar = new as(context, st4Var, ek1Var, (byte) 18);
        vt4Var.h0 = null;
        vt4Var.i0 = null;
        vt4Var.l0 = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Context context, fk1 fk1Var) {
        wt4 wt4Var;
        if (fk1Var instanceof wt4) {
            wt4Var = (wt4) fk1Var;
            int i = wt4Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wt4Var.j0 = i - Integer.MIN_VALUE;
            } else {
                wt4Var = new wt4(this, fk1Var);
            }
        }
        Object obj = wt4Var.h0;
        jm1 jm1Var = jm1.X;
        int i2 = wt4Var.j0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            w7 w7Var = new w7(context, ek1Var, (byte) 4);
            wt4Var.j0 = 1;
            if (rr5.x0(mw1Var, w7Var, wt4Var) == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        sj8 sj8Var = d;
        ge2 ge2Var = ge2.X;
        sj8Var.getClass();
        sj8Var.n(null, ge2Var);
        sj8 sj8Var2 = f;
        st4 st4Var = new st4();
        sj8Var2.getClass();
        sj8Var2.n(null, st4Var);
        c = true;
        return dj9.a;
    }
}
