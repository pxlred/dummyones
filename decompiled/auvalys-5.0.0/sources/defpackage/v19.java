package defpackage;

import android.util.Log;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v19 {
    public final bq a;
    public final String b;
    public final e86 c;
    public final e86 d;
    public final e86 e;
    public final e86 f;
    public final e86 g;
    public final e86 h;
    public boolean i;

    public v19(bq bqVar, im1 im1Var, String str) {
        bqVar.getClass();
        this.a = bqVar;
        this.b = str;
        this.c = n62.N(null);
        this.d = n62.N(null);
        this.e = n62.N(Boolean.TRUE);
        this.f = n62.N(null);
        this.g = n62.N(Boolean.FALSE);
        this.h = n62.N(null);
        rr5.Y(im1Var, null, null, new dl8((Object) this, (ek1) null, (byte) 3), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (b(r3, r2) == r14) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bd A[Catch: all -> 0x0041, Exception -> 0x0044, va8 -> 0x0047, TryCatch #2 {va8 -> 0x0047, blocks: (B:15:0x003c, B:25:0x0050, B:76:0x0108, B:78:0x010e, B:68:0x00ec, B:71:0x00f3, B:73:0x00fb, B:67:0x00e6, B:32:0x005f, B:45:0x0095, B:47:0x00a2, B:49:0x00a6, B:51:0x00ac, B:54:0x00b3, B:55:0x00b7, B:57:0x00bd, B:59:0x00cb, B:61:0x00cf, B:42:0x0087), top: B:94:0x0030, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fb A[Catch: all -> 0x0041, Exception -> 0x0044, va8 -> 0x0047, TryCatch #2 {va8 -> 0x0047, blocks: (B:15:0x003c, B:25:0x0050, B:76:0x0108, B:78:0x010e, B:68:0x00ec, B:71:0x00f3, B:73:0x00fb, B:67:0x00e6, B:32:0x005f, B:45:0x0095, B:47:0x00a2, B:49:0x00a6, B:51:0x00ac, B:54:0x00b3, B:55:0x00b7, B:57:0x00bd, B:59:0x00cb, B:61:0x00cf, B:42:0x0087), top: B:94:0x0030, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r16v0, types: [v19] */
    /* JADX WARN: Type inference failed for: r3v13, types: [p09] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v4, types: [p09] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7, types: [p09] */
    /* JADX WARN: Type inference failed for: r3v9, types: [p09] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        t19 t19Var;
        Object tg7Var;
        ?? r3;
        String str;
        List<h19> list;
        if (fk1Var instanceof t19) {
            t19Var = (t19) fk1Var;
            int i = t19Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                t19Var.k0 = i - Integer.MIN_VALUE;
            } else {
                t19Var = new t19(this, fk1Var);
            }
        }
        Object objD = t19Var.i0;
        int i2 = t19Var.k0;
        e86 e86Var = this.f;
        e86 e86Var2 = this.e;
        String str2 = this.b;
        bq bqVar = this.a;
        jm1 jm1Var = jm1.X;
        try {
            try {
                try {
                    try {
                        try {
                        } finally {
                            e86Var2.setValue(Boolean.FALSE);
                        }
                    } catch (Throwable unused) {
                    }
                } catch (va8 e) {
                    e86Var.setValue(e.X);
                    gb8 gb8Var = e.X;
                    if (gb8Var == gb8.j0 || gb8Var == gb8.i0) {
                        this.g.setValue(Boolean.TRUE);
                    }
                }
            } catch (Throwable th) {
                tg7Var = new tg7(th);
                r3 = i2;
            }
        } catch (Exception e2) {
            Log.w("AuvalysTemu", "page refresh failed: " + e2.getClass().getSimpleName());
            e86Var.setValue(gb8.s0);
        }
        if (i2 == 0) {
            x32.R(objD);
            e86Var.setValue(null);
            vz8 vz8Var = vz8.a;
            cl9 cl9Var = cl9.Z;
            t19Var.h0 = null;
            t19Var.k0 = 1;
            objD = vz8Var.b(bqVar, cl9Var, false, t19Var);
            if (objD == jm1Var) {
                return jm1Var;
            }
        } else if (i2 == 1) {
            x32.R(objD);
        } else if (i2 == 2) {
            x32.R(objD);
            r3 = (p09) objD;
            str = (String) this.h.getValue();
            if (str != null && !this.i && ((list = r3.a.e) == null || !list.isEmpty())) {
                for (h19 h19Var : list) {
                    if (tt3.o0(h19Var.a, str) && h19Var.d == null) {
                        this.i = true;
                        vz8 vz8Var2 = vz8.a;
                        cl9 cl9Var2 = cl9.X;
                        t19Var.h0 = r3;
                        t19Var.k0 = 3;
                        objD = vz8Var2.b(bqVar, cl9Var2, true, t19Var);
                        i2 = r3;
                        if (objD == jm1Var) {
                            return jm1Var;
                        }
                        tg7Var = (Boolean) objD;
                        tg7Var.getClass();
                        r3 = i2;
                        Object obj = Boolean.FALSE;
                        if (tg7Var instanceof tg7) {
                        }
                        if (((Boolean) tg7Var).booleanValue()) {
                        }
                        return jm1Var;
                    }
                }
            }
            t19Var.h0 = null;
            t19Var.k0 = 5;
        } else {
            if (i2 == 3) {
                ?? r32 = t19Var.h0;
                x32.R(objD);
                i2 = r32;
                tg7Var = (Boolean) objD;
                tg7Var.getClass();
                r3 = i2;
                Object obj2 = Boolean.FALSE;
                if (tg7Var instanceof tg7) {
                    tg7Var = obj2;
                }
                if (((Boolean) tg7Var).booleanValue()) {
                    t19Var.h0 = null;
                    t19Var.k0 = 5;
                } else {
                    n29 n29Var = n29.a;
                    t19Var.h0 = null;
                    t19Var.k0 = 4;
                    objD = n29Var.d(bqVar, str2, t19Var);
                    if (objD == jm1Var) {
                    }
                    r3 = (p09) objD;
                    t19Var.h0 = null;
                    t19Var.k0 = 5;
                }
                return jm1Var;
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    x32.R(objD);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objD);
            r3 = (p09) objD;
            t19Var.h0 = null;
            t19Var.k0 = 5;
        }
        ((Boolean) objD).getClass();
        n29 n29Var2 = n29.a;
        t19Var.h0 = null;
        t19Var.k0 = 2;
        objD = n29Var2.d(bqVar, str2, t19Var);
        if (objD != jm1Var) {
            r3 = (p09) objD;
            str = (String) this.h.getValue();
            if (str != null) {
                while (r10.hasNext()) {
                }
            }
            t19Var.h0 = null;
            t19Var.k0 = 5;
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(p09 p09Var, fk1 fk1Var) {
        u19 u19Var;
        p09 p09Var2;
        v19 v19Var;
        Object tg7Var;
        if (fk1Var instanceof u19) {
            u19Var = (u19) fk1Var;
            int i = u19Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                u19Var.l0 = i - Integer.MIN_VALUE;
            } else {
                u19Var = new u19(this, fk1Var);
            }
        }
        Object objX0 = u19Var.j0;
        int i2 = u19Var.l0;
        if (i2 == 0) {
            x32.R(objX0);
            try {
                n29 n29Var = n29.a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                u19Var.h0 = p09Var;
                u19Var.i0 = this;
                u19Var.l0 = 1;
                objX0 = rr5.x0(w32.a, new uq7(p09Var, jCurrentTimeMillis, null), u19Var);
                jm1 jm1Var = jm1.X;
                if (objX0 == jm1Var) {
                    return jm1Var;
                }
                p09Var2 = p09Var;
                v19Var = this;
            } catch (Throwable th) {
                th = th;
                p09Var2 = p09Var;
                v19Var = this;
                tg7Var = new tg7(th);
                if (tg7Var instanceof tg7) {
                }
                v19Var.d.setValue((o29) (tg7Var instanceof tg7 ? null : tg7Var));
                this.c.setValue(p09Var2);
                return dj9.a;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v19Var = u19Var.i0;
            p09Var2 = u19Var.h0;
            try {
                x32.R(objX0);
            } catch (Throwable th2) {
                th = th2;
                tg7Var = new tg7(th);
                if (tg7Var instanceof tg7) {
                }
                v19Var.d.setValue((o29) (tg7Var instanceof tg7 ? null : tg7Var));
                this.c.setValue(p09Var2);
                return dj9.a;
            }
        }
        tg7Var = (o29) objX0;
        v19Var.d.setValue((o29) (tg7Var instanceof tg7 ? null : tg7Var));
        this.c.setValue(p09Var2);
        return dj9.a;
    }
}
