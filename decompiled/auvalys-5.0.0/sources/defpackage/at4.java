package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class at4 extends vt8 implements v13 {
    public boolean i0;
    public final /* synthetic */ bq j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ boolean m0;
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ wp7 o0;
    public final /* synthetic */ Context p0;
    public final /* synthetic */ zq5 q0;
    public final /* synthetic */ zq5 r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at4(bq bqVar, String str, boolean z, boolean z2, boolean z3, wp7 wp7Var, Context context, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = bqVar;
        this.k0 = str;
        this.l0 = z;
        this.m0 = z2;
        this.n0 = z3;
        this.o0 = wp7Var;
        this.p0 = context;
        this.q0 = zq5Var;
        this.r0 = zq5Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((at4) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new at4(this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        boolean z = this.i0;
        if (!z) {
            x32.R(obj);
            gs4 gs4Var = gs4.a;
            this.i0 = true;
            js4 js4Var = (js4) gs4.b.getValue();
            obj = gs4Var.g(this.j0, new k52(js4Var != null ? js4Var.a : null, (byte) 21), new dq4(this.k0, this.l0, this.m0, this.n0, (byte) 1), this);
            jm1 jm1Var = jm1.X;
            if (obj == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        vr4 vr4Var = (vr4) obj;
        Boolean bool = Boolean.FALSE;
        this.q0.setValue(bool);
        if (vr4Var instanceof tr4) {
            this.r0.setValue(bool);
            um2.t("live.room", this.o0.e);
        } else {
            k02.H(this.p0, vr4Var);
        }
        return dj9.a;
    }
}
