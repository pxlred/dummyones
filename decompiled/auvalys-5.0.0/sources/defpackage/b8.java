package defpackage;

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b8 {
    public static final b8 a = new b8();
    public static final p34 b = o32.e(new a6((byte) 12));
    public static final sj8 c;
    public static final sj8 d;
    public static final or5 e;
    public static volatile boolean f;
    public static volatile String g;

    static {
        sj8 sj8VarK = k75.k(null);
        c = sj8VarK;
        d = sj8VarK;
        e = new or5();
    }

    public static File b(Context context) {
        return new File(context.getApplicationContext().getFilesDir(), "account");
    }

    public static Object d(Context context, bn bnVar) {
        px1 px1Var = w32.a;
        return rr5.x0(mw1.Z, new w7(context, null, (byte) 1), bnVar);
    }

    public static boolean f() {
        q7 q7Var = (q7) c.getValue();
        if (q7Var == null) {
            return false;
        }
        hb8 hb8Var = (hb8) fb8.d.getValue();
        return tt3.o0(hb8Var != null ? hb8Var.a : null, q7Var.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v9, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, fk1 fk1Var) throws Throwable {
        u7 u7Var;
        or5 or5Var;
        mr5 mr5Var;
        Throwable th;
        if (fk1Var instanceof u7) {
            u7Var = (u7) fk1Var;
            int i = u7Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                u7Var.l0 = i - Integer.MIN_VALUE;
            } else {
                u7Var = new u7(this, fk1Var);
            }
        }
        Object obj = u7Var.j0;
        jm1 jm1Var = jm1.X;
        int i2 = u7Var.l0;
        ek1 ek1Var = null;
        try {
            if (i2 == 0) {
                x32.R(obj);
                or5Var = e;
                u7Var.h0 = context;
                u7Var.i0 = or5Var;
                u7Var.l0 = 1;
                if (or5Var.d(u7Var) != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5Var = u7Var.i0;
                try {
                    x32.R(obj);
                    c.m(null);
                    f = true;
                    mr5Var.j(null);
                    return dj9.a;
                } catch (Throwable th2) {
                    th = th2;
                    mr5Var.j(null);
                    throw th;
                }
            }
            ?? r9 = u7Var.i0;
            Context context2 = u7Var.h0;
            x32.R(obj);
            or5Var = r9;
            context = context2;
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            v7 v7Var = new v7(context, ek1Var, (byte) 0);
            u7Var.h0 = null;
            u7Var.i0 = or5Var;
            u7Var.l0 = 2;
            if (rr5.x0(mw1Var, v7Var, u7Var) != jm1Var) {
                mr5Var = or5Var;
                c.m(null);
                f = true;
                mr5Var.j(null);
                return dj9.a;
            }
            return jm1Var;
        } catch (Throwable th3) {
            mr5Var = or5Var;
            th = th3;
            mr5Var.j(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v6, types: [mr5] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [mr5] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [mr5] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, fk1 fk1Var) {
        x7 x7Var;
        or5 or5Var;
        ?? r9;
        Throwable th;
        sj8 sj8Var;
        if (fk1Var instanceof x7) {
            x7Var = (x7) fk1Var;
            int i = x7Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                x7Var.m0 = i - Integer.MIN_VALUE;
            } else {
                x7Var = new x7(this, fk1Var);
            }
        }
        Object obj = x7Var.k0;
        jm1 jm1Var = jm1.X;
        int i2 = x7Var.m0;
        byte b2 = 2;
        ek1 ek1Var = null;
        try {
            if (i2 == 0) {
                x32.R(obj);
                if (!f) {
                    or5Var = e;
                    x7Var.h0 = context;
                    x7Var.i0 = or5Var;
                    x7Var.m0 = 1;
                    if (or5Var.d(x7Var) != jm1Var) {
                    }
                    return jm1Var;
                }
                return c.getValue();
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                sj8Var = x7Var.j0;
                r9 = x7Var.i0;
                try {
                    x32.R(obj);
                    r9 = r9;
                    sj8Var.m(obj);
                    f = true;
                    or5Var = r9;
                    or5Var.j(null);
                    return c.getValue();
                } catch (Throwable th2) {
                    th = th2;
                    r9.j(null);
                    throw th;
                }
            }
            ?? r8 = x7Var.i0;
            Context context2 = x7Var.h0;
            x32.R(obj);
            or5Var = r8;
            context = context2;
            if (!f) {
                sj8 sj8Var2 = c;
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                v7 v7Var = new v7(context, ek1Var, b2);
                x7Var.h0 = null;
                x7Var.i0 = or5Var;
                x7Var.j0 = sj8Var2;
                x7Var.m0 = 2;
                Object objX0 = rr5.x0(mw1Var, v7Var, x7Var);
                if (objX0 != jm1Var) {
                    r9 = or5Var;
                    obj = objX0;
                    sj8Var = sj8Var2;
                    sj8Var.m(obj);
                    f = true;
                    or5Var = r9;
                }
                return jm1Var;
            }
            or5Var.j(null);
            return c.getValue();
        } catch (Throwable th3) {
            r9 = or5Var;
            th = th3;
            r9.j(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v9, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Context context, q7 q7Var, fk1 fk1Var) throws Throwable {
        y7 y7Var;
        or5 or5Var;
        mr5 mr5Var;
        Throwable th;
        if (fk1Var instanceof y7) {
            y7Var = (y7) fk1Var;
            int i = y7Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                y7Var.m0 = i - Integer.MIN_VALUE;
            } else {
                y7Var = new y7(this, fk1Var);
            }
        }
        Object obj = y7Var.k0;
        jm1 jm1Var = jm1.X;
        int i2 = y7Var.m0;
        ek1 ek1Var = null;
        try {
            if (i2 == 0) {
                x32.R(obj);
                or5Var = e;
                y7Var.h0 = context;
                y7Var.i0 = q7Var;
                y7Var.j0 = or5Var;
                y7Var.m0 = 1;
                if (or5Var.d(y7Var) != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5Var = y7Var.j0;
                q7Var = y7Var.i0;
                try {
                    x32.R(obj);
                    c.m(q7Var);
                    f = true;
                    mr5Var.j(null);
                    return dj9.a;
                } catch (Throwable th2) {
                    th = th2;
                    mr5Var.j(null);
                    throw th;
                }
            }
            ?? r9 = y7Var.j0;
            q7Var = y7Var.i0;
            Context context2 = y7Var.h0;
            x32.R(obj);
            or5Var = r9;
            context = context2;
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            z7 z7Var = new z7(context, q7Var, ek1Var, (byte) 0);
            y7Var.h0 = null;
            y7Var.i0 = q7Var;
            y7Var.j0 = or5Var;
            y7Var.m0 = 2;
            if (rr5.x0(mw1Var, z7Var, y7Var) != jm1Var) {
                mr5Var = or5Var;
                c.m(q7Var);
                f = true;
                mr5Var.j(null);
                return dj9.a;
            }
            return jm1Var;
        } catch (Throwable th3) {
            mr5Var = or5Var;
            th = th3;
            mr5Var.j(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e A[Catch: all -> 0x00ab, TryCatch #1 {all -> 0x00ab, blocks: (B:41:0x00b0, B:29:0x0074, B:32:0x007e, B:34:0x008a), top: B:48:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Context context, h13 h13Var, fk1 fk1Var) throws Throwable {
        a8 a8Var;
        mr5 mr5Var;
        Context context2;
        h13 h13Var2;
        q7 q7Var;
        q7 q7Var2;
        mr5 mr5Var2;
        q7 q7Var3;
        Throwable th;
        if (fk1Var instanceof a8) {
            a8Var = (a8) fk1Var;
            int i = a8Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                a8Var.n0 = i - Integer.MIN_VALUE;
            } else {
                a8Var = new a8(this, fk1Var);
            }
        }
        Object obj = a8Var.l0;
        int i2 = a8Var.n0;
        sj8 sj8Var = c;
        byte b2 = 1;
        ek1 ek1Var = null;
        Object obj2 = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            a8Var.h0 = context;
            a8Var.i0 = h13Var;
            a8Var.n0 = 1;
            if (c(context, a8Var) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q7Var3 = a8Var.k0;
                mr5Var2 = a8Var.j0;
                try {
                    x32.R(obj);
                    mr5 mr5Var3 = mr5Var2;
                    q7Var2 = q7Var3;
                    mr5Var = mr5Var3;
                    sj8Var.m(q7Var2);
                    mr5Var.j(null);
                    return q7Var2;
                } catch (Throwable th2) {
                    th = th2;
                    mr5Var2.j(null);
                    throw th;
                }
            }
            mr5Var = a8Var.j0;
            h13Var2 = a8Var.i0;
            context2 = a8Var.h0;
            x32.R(obj);
            try {
                q7Var = (q7) sj8Var.getValue();
                if (q7Var != null) {
                    q7Var2 = null;
                    mr5Var.j(null);
                    return q7Var2;
                }
                q7Var2 = (q7) h13Var2.b(q7Var);
                if (!tt3.o0(q7Var2, q7Var)) {
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    z7 z7Var = new z7(context2, q7Var2, ek1Var, b2);
                    a8Var.h0 = null;
                    a8Var.i0 = null;
                    a8Var.j0 = mr5Var;
                    a8Var.k0 = q7Var2;
                    a8Var.n0 = 3;
                    if (rr5.x0(mw1Var, z7Var, a8Var) != obj2) {
                        mr5Var2 = mr5Var;
                        q7Var3 = q7Var2;
                        mr5 mr5Var32 = mr5Var2;
                        q7Var2 = q7Var3;
                        mr5Var = mr5Var32;
                    }
                    return obj2;
                }
                sj8Var.m(q7Var2);
                mr5Var.j(null);
                return q7Var2;
            } catch (Throwable th3) {
                mr5Var2 = mr5Var;
                th = th3;
                mr5Var2.j(null);
                throw th;
            }
        }
        h13Var = a8Var.i0;
        context = a8Var.h0;
        x32.R(obj);
        a8Var.h0 = context;
        a8Var.i0 = h13Var;
        mr5Var = e;
        a8Var.j0 = mr5Var;
        a8Var.n0 = 2;
        if (mr5Var.d(a8Var) != obj2) {
            h13 h13Var3 = h13Var;
            context2 = context;
            h13Var2 = h13Var3;
            q7Var = (q7) sj8Var.getValue();
            if (q7Var != null) {
            }
        }
        return obj2;
    }
}
