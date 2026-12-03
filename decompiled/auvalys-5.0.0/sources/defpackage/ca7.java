package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ca7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ Context k0;
    public final /* synthetic */ ta7 l0;
    public final /* synthetic */ zq5 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca7(Context context, ta7 ta7Var, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = context;
        this.l0 = ta7Var;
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
        return ((ca7) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new ca7(this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            default:
                return new ca7(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.m0;
        ta7 ta7Var = this.l0;
        Context context = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    js5 js5Var = js5.H0;
                    this.j0 = true;
                    if (js5Var.o(context, new kd(context, ta7Var, null, (byte) 6), this) == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                zq5Var.setValue(Boolean.FALSE);
                break;
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    js5 js5Var2 = js5.H0;
                    this.j0 = true;
                    if (js5Var2.o(context, new kd(context, ta7Var, null, (byte) 6), this) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                zq5Var.setValue(Boolean.FALSE);
                break;
        }
        return dj9Var;
    }
}
