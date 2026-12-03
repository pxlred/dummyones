package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class us2 implements js2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ js2 Y;
    public final /* synthetic */ v13 Z;

    public us2(v13 v13Var, js2 js2Var) {
        this.X = (byte) 0;
        this.Z = v13Var;
        this.Y = js2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v2, types: [fk1] */
    /* JADX WARN: Type inference failed for: r15v4, types: [fk1] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // defpackage.js2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ks2 ks2Var, ek1 ek1Var) {
        ts2 ts2Var;
        int i;
        at2 at2Var;
        dk0 dk0Var;
        g e;
        byte b = this.X;
        byte b2 = 2;
        dj9 dj9Var = dj9.a;
        v13 v13Var = this.Z;
        js2 js2Var = this.Y;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                if (ek1Var instanceof ts2) {
                    ts2Var = (ts2) ek1Var;
                    int i2 = ts2Var.i0;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        ts2Var.i0 = i2 - Integer.MIN_VALUE;
                    } else {
                        ts2Var = new ts2(this, ek1Var);
                    }
                }
                Object obj = ts2Var.h0;
                ?? r15 = ts2Var.i0;
                try {
                    if (r15 == 0) {
                        x32.R(obj);
                        zl1 zl1Var = ts2Var.Y;
                        zl1Var.getClass();
                        tm7 tm7Var = new tm7(ks2Var, zl1Var);
                        ts2Var.k0 = ks2Var;
                        ts2Var.l0 = tm7Var;
                        i = 0;
                        ts2Var.m0 = 0;
                        ts2Var.i0 = 1;
                        Object objL = v13Var.l(tm7Var, ts2Var);
                        r15 = tm7Var;
                        if (objL != jm1Var) {
                        }
                        return jm1Var;
                    }
                    if (r15 != 1) {
                        if (r15 == 2) {
                            x32.R(obj);
                            return dj9Var;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i3 = ts2Var.m0;
                    tm7 tm7Var2 = ts2Var.l0;
                    ks2 ks2Var2 = ts2Var.k0;
                    x32.R(obj);
                    i = i3;
                    ks2Var = ks2Var2;
                    r15 = tm7Var2;
                    r15.r();
                    ts2Var.k0 = null;
                    ts2Var.l0 = null;
                    ts2Var.m0 = i;
                    ts2Var.i0 = 2;
                    if (js2Var.a(ks2Var, ts2Var) != jm1Var) {
                        return dj9Var;
                    }
                    return jm1Var;
                } catch (Throwable th) {
                    r15.r();
                    throw th;
                }
            case 1:
                Object objA = js2Var.a(new io(new vc7(), ks2Var, v13Var, b2), ek1Var);
                return objA == jm1Var ? objA : dj9Var;
            default:
                if (ek1Var instanceof at2) {
                    at2Var = (at2) ek1Var;
                    int i4 = at2Var.i0;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        at2Var.i0 = i4 - Integer.MIN_VALUE;
                    } else {
                        at2Var = new at2(this, ek1Var);
                    }
                }
                Object obj2 = at2Var.h0;
                int i5 = at2Var.i0;
                if (i5 == 0) {
                    x32.R(obj2);
                    dk0 dk0Var2 = new dk0(v13Var, ks2Var, (byte) 4);
                    try {
                        at2Var.k0 = dk0Var2;
                        at2Var.i0 = 1;
                        return js2Var.a(dk0Var2, at2Var) == jm1Var ? jm1Var : dj9Var;
                    } catch (g e2) {
                        dk0Var = dk0Var2;
                        e = e2;
                    }
                } else {
                    if (i5 != 1) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    dk0Var = at2Var.k0;
                    try {
                        x32.R(obj2);
                        return dj9Var;
                    } catch (g e3) {
                        e = e3;
                    }
                }
                if (e.X != dk0Var) {
                    throw e;
                }
                zl1 zl1Var2 = at2Var.Y;
                zl1Var2.getClass();
                y12.T(zl1Var2);
                return dj9Var;
        }
    }

    public /* synthetic */ us2(js2 js2Var, v13 v13Var, byte b) {
        this.X = b;
        this.Y = js2Var;
        this.Z = v13Var;
    }
}
