package defpackage;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fb8 {
    public static final fb8 a = new fb8();
    public static final p34 b = o32.e(new fs7((byte) 29));
    public static final sj8 c;
    public static final sj8 d;
    public static final or5 e;
    public static volatile boolean f;
    public static final CopyOnWriteArrayList g;

    static {
        sj8 sj8VarK = k75.k(null);
        c = sj8VarK;
        d = sj8VarK;
        e = new or5();
        g = new CopyOnWriteArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, String str, String str2, String str3, long j, String str4, String str5, String str6, fk1 fk1Var) {
        za8 za8Var;
        String str7;
        String str8;
        String str9;
        String str10;
        Object obj;
        String str11;
        Context context2;
        String str12;
        long j2;
        hb8 hb8Var;
        String str13;
        long j3;
        hb8 hb8Var2;
        Context context3;
        mw1 mw1Var;
        ab8 ab8Var;
        if (fk1Var instanceof za8) {
            za8Var = (za8) fk1Var;
            int i = za8Var.t0;
            if ((i & Integer.MIN_VALUE) != 0) {
                za8Var.t0 = i - Integer.MIN_VALUE;
            } else {
                za8Var = new za8(this, fk1Var);
            }
        }
        Object obj2 = za8Var.r0;
        int i2 = za8Var.t0;
        ek1 ek1Var = null;
        Object obj3 = jm1.X;
        if (i2 == 0) {
            x32.R(obj2);
            za8Var.h0 = context;
            za8Var.i0 = str;
            za8Var.j0 = str2;
            str7 = str3;
            za8Var.k0 = str7;
            za8Var.l0 = str4;
            str8 = str5;
            za8Var.m0 = str8;
            za8Var.n0 = str6;
            za8Var.q0 = j;
            za8Var.t0 = 1;
            Object objB = b(context, za8Var);
            if (objB != obj3) {
                str9 = str2;
                str10 = str6;
                obj = objB;
                str11 = str4;
                context2 = context;
                str12 = str;
                j2 = j;
            }
            return obj3;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hb8 hb8Var3 = za8Var.p0;
                x32.R(obj2);
                return hb8Var3;
            }
            j3 = za8Var.q0;
            hb8Var = za8Var.p0;
            hb8Var2 = za8Var.o0;
            str13 = za8Var.i0;
            context3 = za8Var.h0;
            x32.R(obj2);
            if (hb8Var2 != null && !tt3.o0(hb8Var2.a, str13)) {
                px1 px1Var = w32.a;
                mw1Var = mw1.Z;
                ab8Var = new ab8(context3, ek1Var, (byte) 0);
                za8Var.h0 = null;
                za8Var.i0 = null;
                za8Var.j0 = null;
                za8Var.k0 = null;
                za8Var.l0 = null;
                za8Var.m0 = null;
                za8Var.n0 = null;
                za8Var.o0 = null;
                za8Var.p0 = hb8Var;
                za8Var.q0 = j3;
                za8Var.t0 = 3;
                if (rr5.x0(mw1Var, ab8Var, za8Var) != obj3) {
                    return obj3;
                }
            }
            return hb8Var;
        }
        long j4 = za8Var.q0;
        String str14 = za8Var.n0;
        String str15 = za8Var.m0;
        str11 = za8Var.l0;
        String str16 = za8Var.k0;
        str9 = za8Var.j0;
        str12 = za8Var.i0;
        context2 = za8Var.h0;
        x32.R(obj2);
        str10 = str14;
        obj = obj2;
        j2 = j4;
        str7 = str16;
        str8 = str15;
        hb8 hb8Var4 = (hb8) obj;
        if (str11 == null || rp8.e0(str11)) {
            str11 = null;
        }
        if (str8 == null) {
            str8 = "user";
            String str17 = str9;
            String str18 = str12;
            hb8Var = new hb8(str18, str17, str7, j2, str11, str8, rw.C(str10));
            str13 = str18;
            za8Var.h0 = context2;
            za8Var.i0 = str13;
            za8Var.j0 = null;
            za8Var.k0 = null;
            za8Var.l0 = null;
            za8Var.m0 = null;
            za8Var.n0 = null;
            za8Var.o0 = hb8Var4;
            za8Var.p0 = hb8Var;
            za8Var.q0 = j2;
            za8Var.t0 = 2;
            if (c(context2, hb8Var, za8Var) != obj3) {
                j3 = j2;
                hb8Var2 = hb8Var4;
                context3 = context2;
                if (hb8Var2 != null) {
                    px1 px1Var2 = w32.a;
                    mw1Var = mw1.Z;
                    ab8Var = new ab8(context3, ek1Var, (byte) 0);
                    za8Var.h0 = null;
                    za8Var.i0 = null;
                    za8Var.j0 = null;
                    za8Var.k0 = null;
                    za8Var.l0 = null;
                    za8Var.m0 = null;
                    za8Var.n0 = null;
                    za8Var.o0 = null;
                    za8Var.p0 = hb8Var;
                    za8Var.q0 = j3;
                    za8Var.t0 = 3;
                    if (rr5.x0(mw1Var, ab8Var, za8Var) != obj3) {
                    }
                }
                return hb8Var;
            }
        } else {
            if (rp8.e0(str8)) {
                str8 = null;
            }
            if (str8 == null) {
            }
            String str172 = str9;
            String str182 = str12;
            hb8Var = new hb8(str182, str172, str7, j2, str11, str8, rw.C(str10));
            str13 = str182;
            za8Var.h0 = context2;
            za8Var.i0 = str13;
            za8Var.j0 = null;
            za8Var.k0 = null;
            za8Var.l0 = null;
            za8Var.m0 = null;
            za8Var.n0 = null;
            za8Var.o0 = hb8Var4;
            za8Var.p0 = hb8Var;
            za8Var.q0 = j2;
            za8Var.t0 = 2;
            if (c(context2, hb8Var, za8Var) != obj3) {
            }
        }
        return obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [mr5] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [mr5] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r9v6, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, fk1 fk1Var) {
        bb8 bb8Var;
        or5 or5Var;
        ?? r10;
        Throwable th;
        sj8 sj8Var;
        if (fk1Var instanceof bb8) {
            bb8Var = (bb8) fk1Var;
            int i = bb8Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                bb8Var.m0 = i - Integer.MIN_VALUE;
            } else {
                bb8Var = new bb8(this, fk1Var);
            }
        }
        Object obj = bb8Var.k0;
        jm1 jm1Var = jm1.X;
        int i2 = bb8Var.m0;
        ek1 ek1Var = null;
        try {
            if (i2 == 0) {
                x32.R(obj);
                if (!f) {
                    or5Var = e;
                    bb8Var.h0 = context;
                    bb8Var.i0 = or5Var;
                    bb8Var.m0 = 1;
                    if (or5Var.d(bb8Var) != jm1Var) {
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
                sj8Var = bb8Var.j0;
                r10 = bb8Var.i0;
                try {
                    x32.R(obj);
                    r10 = r10;
                    sj8Var.m(obj);
                    f = true;
                    or5Var = r10;
                    or5Var.j(null);
                    return c.getValue();
                } catch (Throwable th2) {
                    th = th2;
                    r10.j(null);
                    throw th;
                }
            }
            ?? r9 = bb8Var.i0;
            Context context2 = bb8Var.h0;
            x32.R(obj);
            or5Var = r9;
            context = context2;
            if (!f) {
                sj8 sj8Var2 = c;
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                v7 v7Var = new v7(context, ek1Var, (byte) 11);
                bb8Var.h0 = null;
                bb8Var.i0 = or5Var;
                bb8Var.j0 = sj8Var2;
                bb8Var.m0 = 2;
                Object objX0 = rr5.x0(mw1Var, v7Var, bb8Var);
                if (objX0 != jm1Var) {
                    r10 = or5Var;
                    obj = objX0;
                    sj8Var = sj8Var2;
                    sj8Var.m(obj);
                    f = true;
                    or5Var = r10;
                }
                return jm1Var;
            }
            or5Var.j(null);
            return c.getValue();
        } catch (Throwable th3) {
            r10 = or5Var;
            th = th3;
            r10.j(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v9, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, hb8 hb8Var, fk1 fk1Var) throws Throwable {
        cb8 cb8Var;
        or5 or5Var;
        mr5 mr5Var;
        Throwable th;
        if (fk1Var instanceof cb8) {
            cb8Var = (cb8) fk1Var;
            int i = cb8Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                cb8Var.m0 = i - Integer.MIN_VALUE;
            } else {
                cb8Var = new cb8(this, fk1Var);
            }
        }
        Object obj = cb8Var.k0;
        jm1 jm1Var = jm1.X;
        int i2 = cb8Var.m0;
        try {
            if (i2 == 0) {
                x32.R(obj);
                or5Var = e;
                cb8Var.h0 = context;
                cb8Var.i0 = hb8Var;
                cb8Var.j0 = or5Var;
                cb8Var.m0 = 1;
                if (or5Var.d(cb8Var) != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5Var = cb8Var.j0;
                hb8Var = cb8Var.i0;
                try {
                    x32.R(obj);
                    c.m(hb8Var);
                    f = true;
                    mr5Var.j(null);
                    return dj9.a;
                } catch (Throwable th2) {
                    th = th2;
                    mr5Var.j(null);
                    throw th;
                }
            }
            ?? r8 = cb8Var.j0;
            hb8Var = cb8Var.i0;
            Context context2 = cb8Var.h0;
            x32.R(obj);
            or5Var = r8;
            context = context2;
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            db8 db8Var = new db8(context, hb8Var, (ek1) null);
            cb8Var.h0 = null;
            cb8Var.i0 = hb8Var;
            cb8Var.j0 = or5Var;
            cb8Var.m0 = 2;
            if (rr5.x0(mw1Var, db8Var, cb8Var) != jm1Var) {
                mr5Var = or5Var;
                c.m(hb8Var);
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

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
    
        if (defpackage.rr5.x0(r9, r10, r0) != r11) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v9, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Context context, fk1 fk1Var) throws Throwable {
        eb8 eb8Var;
        or5 or5Var;
        mr5 mr5Var;
        Throwable th;
        Context context2;
        if (fk1Var instanceof eb8) {
            eb8Var = (eb8) fk1Var;
            int i = eb8Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                eb8Var.l0 = i - Integer.MIN_VALUE;
            } else {
                eb8Var = new eb8(this, fk1Var);
            }
        }
        Object obj = eb8Var.j0;
        jm1 jm1Var = jm1.X;
        int i2 = eb8Var.l0;
        byte b2 = 1;
        ek1 ek1Var = null;
        try {
            if (i2 == 0) {
                x32.R(obj);
                or5Var = e;
                eb8Var.h0 = context;
                eb8Var.i0 = or5Var;
                eb8Var.l0 = 1;
                if (or5Var.d(eb8Var) != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 == 1) {
                ?? r10 = eb8Var.i0;
                Context context3 = eb8Var.h0;
                x32.R(obj);
                or5Var = r10;
                context = context3;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5Var = eb8Var.i0;
                context2 = eb8Var.h0;
                try {
                    x32.R(obj);
                    c.m(null);
                    f = true;
                    mr5Var.j(null);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    ab8 ab8Var = new ab8(context2, ek1Var, b2);
                    eb8Var.h0 = null;
                    eb8Var.i0 = null;
                    eb8Var.l0 = 3;
                } catch (Throwable th2) {
                    th = th2;
                    mr5Var.j(null);
                    throw th;
                }
            }
            px1 px1Var2 = w32.a;
            mw1 mw1Var2 = mw1.Z;
            w7 w7Var = new w7(context, ek1Var, (byte) 5);
            eb8Var.h0 = context;
            eb8Var.i0 = or5Var;
            eb8Var.l0 = 2;
            if (rr5.x0(mw1Var2, w7Var, eb8Var) != jm1Var) {
                context2 = context;
                mr5Var = or5Var;
                c.m(null);
                f = true;
                mr5Var.j(null);
                px1 px1Var3 = w32.a;
                mw1 mw1Var3 = mw1.Z;
                ab8 ab8Var2 = new ab8(context2, ek1Var, b2);
                eb8Var.h0 = null;
                eb8Var.i0 = null;
                eb8Var.l0 = 3;
            }
            return jm1Var;
        } catch (Throwable th3) {
            mr5Var = or5Var;
            th = th3;
            mr5Var.j(null);
            throw th;
        }
    }
}
