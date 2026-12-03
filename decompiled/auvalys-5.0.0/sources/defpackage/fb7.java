package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fb7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ Context l0;
    public final /* synthetic */ wp7 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fb7(Context context, wp7 wp7Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = context;
        this.m0 = wp7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        za7 za7Var = (za7) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((fb7) o(ek1Var, za7Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        wp7 wp7Var = this.m0;
        Context context = this.l0;
        switch (b) {
            case 0:
                fb7 fb7Var = new fb7(context, wp7Var, ek1Var, (byte) 0);
                fb7Var.k0 = obj;
                return fb7Var;
            default:
                fb7 fb7Var2 = new fb7(context, wp7Var, ek1Var, (byte) 1);
                fb7Var2.k0 = obj;
                return fb7Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        wp7 wp7Var = this.m0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                za7 za7Var = (za7) this.k0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    js5 js5Var = js5.C0;
                    bq bqVar = wp7Var.a;
                    th6 th6Var = wp7Var.b;
                    this.k0 = null;
                    this.j0 = true;
                    if (js5Var.H(this.l0, bqVar, th6Var, za7Var, this) == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                za7 za7Var2 = (za7) this.k0;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    js5 js5Var2 = js5.C0;
                    bq bqVar2 = wp7Var.a;
                    th6 th6Var2 = wp7Var.b;
                    this.k0 = null;
                    this.j0 = true;
                    if (js5Var2.H(this.l0, bqVar2, th6Var2, za7Var2, this) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
        }
        return jm1Var;
    }
}
