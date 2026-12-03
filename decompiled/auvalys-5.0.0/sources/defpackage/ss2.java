package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ss2 implements js2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ js2 Y;
    public final /* synthetic */ x13 Z;

    public /* synthetic */ ss2(js2 js2Var, x13 x13Var, byte b) {
        this.X = b;
        this.Y = js2Var;
        this.Z = x13Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    @Override // defpackage.js2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ks2 ks2Var, ek1 ek1Var) {
        rs2 rs2Var;
        tm7 tm7Var;
        tm7 tm7Var2;
        vs2 vs2Var;
        ks2 ks2Var2 = ks2Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        x13 x13Var = this.Z;
        js2 js2Var = this.Y;
        int i = 0;
        Object obj = jm1.X;
        switch (b) {
            case 0:
                if (ek1Var instanceof rs2) {
                    rs2Var = (rs2) ek1Var;
                    int i2 = rs2Var.i0;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        rs2Var.i0 = i2 - Integer.MIN_VALUE;
                    } else {
                        rs2Var = new rs2(this, ek1Var);
                    }
                }
                Object obj2 = rs2Var.h0;
                int i3 = rs2Var.i0;
                try {
                } catch (Throwable th) {
                    a99 a99Var = new a99(th);
                    rs2Var.k0 = null;
                    rs2Var.l0 = th;
                    rs2Var.m0 = i;
                    rs2Var.i0 = 2;
                    if (kz7.j0(a99Var, x13Var, th, rs2Var) != obj) {
                        throw th;
                    }
                }
                try {
                    if (i3 == 0) {
                        x32.R(obj2);
                        rs2Var.k0 = ks2Var2;
                        rs2Var.m0 = 0;
                        rs2Var.i0 = 1;
                        if (js2Var.a(ks2Var2, rs2Var) != obj) {
                        }
                        return obj;
                    }
                    if (i3 != 1) {
                        if (i3 == 2) {
                            Throwable th2 = (Throwable) rs2Var.l0;
                            x32.R(obj2);
                            throw th2;
                        }
                        if (i3 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        tm7Var2 = (tm7) rs2Var.l0;
                        try {
                            x32.R(obj2);
                            tm7Var2.r();
                            return dj9Var;
                        } catch (Throwable th3) {
                            th = th3;
                            tm7Var2.r();
                            throw th;
                        }
                    }
                    i = rs2Var.m0;
                    ks2Var2 = rs2Var.k0;
                    x32.R(obj2);
                    rs2Var.k0 = null;
                    rs2Var.l0 = tm7Var;
                    rs2Var.m0 = i;
                    rs2Var.i0 = 3;
                    if (x13Var.d(tm7Var, null, rs2Var) != obj) {
                        tm7Var2 = tm7Var;
                        tm7Var2.r();
                        return dj9Var;
                    }
                    return obj;
                } catch (Throwable th4) {
                    th = th4;
                    tm7Var2 = tm7Var;
                    tm7Var2.r();
                    throw th;
                }
                zl1 zl1Var = rs2Var.Y;
                zl1Var.getClass();
                tm7Var = new tm7(ks2Var2, zl1Var);
            default:
                if (ek1Var instanceof vs2) {
                    vs2Var = (vs2) ek1Var;
                    int i4 = vs2Var.i0;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        vs2Var.i0 = i4 - Integer.MIN_VALUE;
                    } else {
                        vs2Var = new vs2(this, ek1Var);
                    }
                }
                Object objP = vs2Var.h0;
                int i5 = vs2Var.i0;
                if (i5 == 0) {
                    x32.R(objP);
                    vs2Var.k0 = ks2Var2;
                    vs2Var.l0 = 0;
                    vs2Var.i0 = 1;
                    objP = d6.p(js2Var, ks2Var2, vs2Var);
                    if (objP != obj) {
                    }
                    return obj;
                }
                if (i5 != 1) {
                    if (i5 == 2) {
                        x32.R(objP);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = vs2Var.l0;
                ks2Var2 = vs2Var.k0;
                x32.R(objP);
                Throwable th5 = (Throwable) objP;
                if (th5 == null) {
                    return dj9Var;
                }
                vs2Var.k0 = null;
                vs2Var.l0 = i;
                vs2Var.i0 = 2;
                if (x13Var.d(ks2Var2, th5, vs2Var) != obj) {
                    return dj9Var;
                }
                return obj;
        }
    }
}
