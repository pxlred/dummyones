package defpackage;

import android.content.Context;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class im6 {
    public static final im6 a = new im6();
    public static final sj8 b;
    public static final sj8 c;
    public static final or5 d;
    public static volatile String e;

    static {
        sj8 sj8VarK = k75.k(he2.X);
        b = sj8VarK;
        c = sj8VarK;
        d = new or5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bf A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:15:0x003b, B:44:0x00df, B:38:0x00aa, B:40:0x00bf), top: B:49:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r0v15, types: [mr5] */
    /* JADX WARN: Type inference failed for: r17v0, types: [im6] */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v1, types: [mr5] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, h13 h13Var, fk1 fk1Var) {
        em6 em6Var;
        h13 h13Var2;
        Context context2;
        h13 h13Var3;
        Context context3;
        String str;
        String str2;
        Context context4;
        or5 or5Var;
        Map map;
        Map map2;
        or5 or5Var2;
        ?? r1 = context;
        if (fk1Var instanceof em6) {
            em6Var = (em6) fk1Var;
            int i = em6Var.o0;
            if ((i & Integer.MIN_VALUE) != 0) {
                em6Var.o0 = i - Integer.MIN_VALUE;
            } else {
                em6Var = new em6(this, fk1Var);
            }
        }
        Object obj = em6Var.m0;
        int i2 = em6Var.o0;
        sj8 sj8Var = b;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(obj);
                em6Var.h0 = r1;
                h13Var2 = h13Var;
                em6Var.i0 = h13Var2;
                em6Var.o0 = 1;
                Object objB = b(r1, em6Var);
                context2 = r1;
                if (objB != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    h13 h13Var4 = em6Var.i0;
                    Context context5 = em6Var.h0;
                    x32.R(obj);
                    h13Var3 = h13Var4;
                    context3 = context5;
                    str = (String) obj;
                    if (str != null) {
                        return dj9Var;
                    }
                    em6Var.h0 = context3;
                    em6Var.i0 = h13Var3;
                    em6Var.j0 = str;
                    or5 or5Var3 = d;
                    em6Var.k0 = or5Var3;
                    em6Var.o0 = 3;
                    if (or5Var3.d(em6Var) != jm1Var) {
                        str2 = str;
                        context4 = context3;
                        or5Var = or5Var3;
                        map = (Map) h13Var3.b(sj8Var.getValue());
                        or5Var2 = or5Var;
                        if (!tt3.o0(map, sj8Var.getValue())) {
                        }
                        return dj9Var;
                    }
                    return jm1Var;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    map2 = em6Var.l0;
                    mr5 mr5Var = em6Var.k0;
                    x32.R(obj);
                    r1 = mr5Var;
                    sj8Var.m(map2);
                    or5Var2 = r1;
                    return dj9Var;
                }
                ?? r0 = em6Var.k0;
                String str3 = em6Var.j0;
                h13Var3 = em6Var.i0;
                Context context6 = em6Var.h0;
                x32.R(obj);
                str2 = str3;
                context4 = context6;
                or5Var = r0;
                map = (Map) h13Var3.b(sj8Var.getValue());
                or5Var2 = or5Var;
                if (!tt3.o0(map, sj8Var.getValue())) {
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    as asVar = new as(context4, str2, map, ek1Var, (byte) 25);
                    em6Var.h0 = null;
                    em6Var.i0 = null;
                    em6Var.j0 = null;
                    em6Var.k0 = or5Var;
                    em6Var.l0 = map;
                    em6Var.o0 = 4;
                    if (rr5.x0(mw1Var, asVar, em6Var) == jm1Var) {
                        return jm1Var;
                    }
                    map2 = map;
                    r1 = or5Var;
                    sj8Var.m(map2);
                    or5Var2 = r1;
                }
                return dj9Var;
            }
            h13 h13Var5 = em6Var.i0;
            Context context7 = em6Var.h0;
            x32.R(obj);
            h13Var2 = h13Var5;
            context2 = context7;
            em6Var.h0 = context2;
            em6Var.i0 = h13Var2;
            em6Var.o0 = 2;
            Object objD = d(context2, em6Var);
            if (objD != jm1Var) {
                h13Var3 = h13Var2;
                obj = objD;
                context3 = context2;
                str = (String) obj;
                if (str != null) {
                }
            }
            return jm1Var;
        } finally {
            r1.j(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if (r9 != r1) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [im6] */
    /* JADX WARN: Type inference failed for: r7v1, types: [mr5] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v8, types: [mr5] */
    /* JADX WARN: Type inference failed for: r7v9, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, fk1 fk1Var) {
        fm6 fm6Var;
        Context context2;
        String str;
        or5 or5Var;
        if (fk1Var instanceof fm6) {
            fm6Var = (fm6) fk1Var;
            int i = fm6Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                fm6Var.m0 = i - Integer.MIN_VALUE;
            } else {
                fm6Var = new fm6(this, fk1Var);
            }
        }
        Object objD = fm6Var.k0;
        jm1 jm1Var = jm1.X;
        int i2 = fm6Var.m0;
        ek1 ek1Var = null;
        try {
            if (i2 == 0) {
                x32.R(objD);
                fm6Var.h0 = context;
                fm6Var.m0 = 1;
                objD = d(context, fm6Var);
                if (objD != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 == 1) {
                context = fm6Var.h0;
                x32.R(objD);
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mr5 mr5Var = fm6Var.j0;
                    str = fm6Var.i0;
                    x32.R(objD);
                    this = mr5Var;
                    Map map = (Map) objD;
                    e = str;
                    b.m(map);
                    return map;
                }
                ?? r7 = fm6Var.j0;
                str = fm6Var.i0;
                context2 = fm6Var.h0;
                x32.R(objD);
                or5Var = r7;
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                gm6 gm6Var = new gm6(context2, str, ek1Var, (byte) 0);
                fm6Var.h0 = null;
                fm6Var.i0 = str;
                fm6Var.j0 = or5Var;
                fm6Var.m0 = 3;
                objD = rr5.x0(mw1Var, gm6Var, fm6Var);
                this = or5Var;
            }
            String str2 = (String) objD;
            if (str2 != null && str2.equals(e)) {
                return b.getValue();
            }
            or5 or5Var2 = d;
            fm6Var.h0 = context;
            fm6Var.i0 = str2;
            fm6Var.j0 = or5Var2;
            fm6Var.m0 = 2;
            if (or5Var2.d(fm6Var) != jm1Var) {
                context2 = context;
                str = str2;
                or5Var = or5Var2;
                px1 px1Var2 = w32.a;
                mw1 mw1Var2 = mw1.Z;
                gm6 gm6Var2 = new gm6(context2, str, ek1Var, (byte) 0);
                fm6Var.h0 = null;
                fm6Var.i0 = str;
                fm6Var.j0 = or5Var;
                fm6Var.m0 = 3;
                objD = rr5.x0(mw1Var2, gm6Var2, fm6Var);
                this = or5Var;
            }
            return jm1Var;
        } finally {
            this.j(null);
        }
    }

    public final Object c(Context context, String str, gb gbVar) {
        Object objA = a(context, new sj6(str, (byte) 5), gbVar);
        return objA == jm1.X ? objA : dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Context context, fk1 fk1Var) {
        hm6 hm6Var;
        if (fk1Var instanceof hm6) {
            hm6Var = (hm6) fk1Var;
            int i = hm6Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hm6Var.j0 = i - Integer.MIN_VALUE;
            } else {
                hm6Var = new hm6(this, fk1Var);
            }
        }
        Object objB = hm6Var.h0;
        int i2 = hm6Var.j0;
        if (i2 == 0) {
            x32.R(objB);
            fb8 fb8Var = fb8.a;
            hm6Var.j0 = 1;
            objB = fb8Var.b(context, hm6Var);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        hb8 hb8Var = (hb8) objB;
        if (hb8Var != null) {
            return hb8Var.a;
        }
        return null;
    }
}
