package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zm1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ Context l0;
    public final /* synthetic */ zq5 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zm1(String str, Context context, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = str;
        this.l0 = context;
        this.m0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((zm1) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new zm1(this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            case 1:
                return new zm1(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
            default:
                return new zm1(this.k0, this.l0, this.m0, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        zq5 zq5Var = this.m0;
        Context context = this.l0;
        String str = this.k0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    if (str != null) {
                        ym1 ym1Var = ym1.a;
                        this.j0 = true;
                        obj = ym1Var.a(context, str, this);
                        if (obj == jm1Var) {
                            break;
                        }
                    }
                    break;
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                lj3 lj3Var = (lj3) obj;
                if (lj3Var != null) {
                    zq5Var.setValue(lj3Var);
                }
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    if (str != null) {
                        ym1 ym1Var2 = ym1.a;
                        this.j0 = true;
                        obj = ym1Var2.d(context, str, this);
                        if (obj == jm1Var) {
                            break;
                        }
                    }
                    break;
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                rm1 rm1Var = (rm1) obj;
                if (rm1Var != null) {
                    zq5Var.setValue(rm1Var);
                }
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    if (str != null) {
                        fn1 fn1Var = fn1.a;
                        this.j0 = true;
                        obj = fn1Var.c(context, str, this);
                        if (obj == jm1Var) {
                            break;
                        }
                    }
                    break;
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                p81 p81Var = (p81) obj;
                if (p81Var != null) {
                    zq5Var.setValue(new p81(k75.Z(u02.q0.i(0.35f, 0.55f, 0.55f, p81Var.a), -72057594037927936L, 0.38f)));
                }
        }
        return dj9Var;
    }
}
