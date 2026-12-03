package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tm4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public Context j0;
    public boolean k0;
    public final /* synthetic */ Context l0;
    public final /* synthetic */ String m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tm4(Context context, String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = context;
        this.m0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((tm4) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        String str = this.m0;
        Context context = this.l0;
        switch (b) {
            case 0:
                return new tm4(context, str, ek1Var, (byte) 0);
            default:
                return new tm4(context, str, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Context context = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.k0;
                if (!z) {
                    x32.R(obj);
                    sl4 sl4Var = sl4.a;
                    this.j0 = context;
                    this.k0 = true;
                    obj = sl4Var.a(new k52(this.m0, (byte) 12), this);
                    if (obj == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    context = this.j0;
                    x32.R(obj);
                }
                k02.H(context, (vr4) obj);
                break;
            default:
                boolean z2 = this.k0;
                if (!z2) {
                    x32.R(obj);
                    gs4 gs4Var = gs4.a;
                    this.j0 = context;
                    this.k0 = true;
                    obj = gs4.n(this.m0, null, null, null, this, 14);
                    if (obj == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    context = this.j0;
                    x32.R(obj);
                }
                k02.H(context, (vr4) obj);
                break;
        }
        return dj9Var;
    }
}
