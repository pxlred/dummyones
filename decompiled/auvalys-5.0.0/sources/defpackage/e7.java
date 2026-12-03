package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public zq5 j0;
    public boolean k0;
    public final /* synthetic */ Context l0;
    public final /* synthetic */ zq5 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e7(Context context, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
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
        return ((e7) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        zq5 zq5Var = this.m0;
        Context context = this.l0;
        switch (b) {
            case 0:
                return new e7(context, zq5Var, ek1Var, (byte) 0);
            case 1:
                return new e7(context, zq5Var, ek1Var, (byte) 1);
            case 2:
                return new e7(context, zq5Var, ek1Var, (byte) 2);
            default:
                return new e7(context, zq5Var, ek1Var, (byte) 3);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Context context = this.l0;
        zq5 zq5Var = this.m0;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z = this.k0;
                if (!z) {
                    x32.R(obj);
                    u6 u6Var = u6.a;
                    this.j0 = zq5Var;
                    this.k0 = true;
                    obj = u6Var.e(context, this);
                    if (obj == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    zq5Var = this.j0;
                    x32.R(obj);
                }
                zq5Var.setValue((Boolean) obj);
                break;
            case 1:
                boolean z2 = this.k0;
                if (!z2) {
                    x32.R(obj);
                    u6 u6Var2 = u6.a;
                    this.j0 = zq5Var;
                    this.k0 = true;
                    obj = u6Var2.e(context, this);
                    if (obj == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    zq5Var = this.j0;
                    x32.R(obj);
                }
                zq5Var.setValue((Boolean) obj);
                break;
            case 2:
                boolean z3 = this.k0;
                if (!z3) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    v7 v7Var = new v7(context, ek1Var, (byte) 5);
                    this.j0 = zq5Var;
                    this.k0 = true;
                    obj = rr5.x0(mw1Var, v7Var, this);
                    if (obj == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    zq5Var = this.j0;
                    x32.R(obj);
                }
                zq5Var.setValue((mo1) obj);
                break;
            default:
                boolean z4 = this.k0;
                if (!z4) {
                    x32.R(obj);
                    px1 px1Var2 = w32.a;
                    mw1 mw1Var2 = mw1.Z;
                    qo8 qo8Var = new qo8(context, ek1Var, (byte) 11);
                    this.j0 = zq5Var;
                    this.k0 = true;
                    obj = rr5.x0(mw1Var2, qo8Var, this);
                    if (obj == jm1Var) {
                        break;
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    zq5Var = this.j0;
                    x32.R(obj);
                }
                zq5Var.setValue((ay9) obj);
                break;
        }
        return dj9Var;
    }
}
