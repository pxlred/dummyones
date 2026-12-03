package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u93 extends vt8 implements v13 {
    public zq5 i0;
    public boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ Context m0;
    public final /* synthetic */ long n0;
    public final /* synthetic */ k76 o0;
    public final /* synthetic */ zq5 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u93(boolean z, String str, Context context, long j, k76 k76Var, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = z;
        this.l0 = str;
        this.m0 = context;
        this.n0 = j;
        this.o0 = k76Var;
        this.p0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((u93) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new u93(this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        zq5 zq5Var;
        String str;
        boolean z = this.j0;
        long jZ = this.n0;
        if (!z) {
            x32.R(obj);
            boolean z2 = this.k0;
            zq5Var = this.p0;
            if (z2 && (str = this.l0) != null) {
                fn1 fn1Var = fn1.a;
                this.i0 = zq5Var;
                this.j0 = true;
                obj = fn1Var.c(this.m0, str, this);
                jm1 jm1Var = jm1.X;
                if (obj == jm1Var) {
                    return jm1Var;
                }
            }
            zq5Var.setValue(new p81(jZ));
            return dj9.a;
        }
        if (!z) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        zq5Var = this.i0;
        x32.R(obj);
        p81 p81Var = (p81) obj;
        if (p81Var != null) {
            jZ = k75.Z(jZ, u02.q0.i(0.35f, 0.55f, 0.55f, p81Var.a), this.o0.n ? 0.28f : 0.16f);
        }
        zq5Var.setValue(new p81(jZ));
        return dj9.a;
    }
}
