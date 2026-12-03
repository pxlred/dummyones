package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ha7 extends vt8 implements v13 {
    public zc7 i0;
    public boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ a86 m0;
    public final /* synthetic */ List n0;
    public final /* synthetic */ zq5 o0;
    public final /* synthetic */ zq5 p0;
    public final /* synthetic */ b86 q0;
    public final /* synthetic */ zq5 r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha7(boolean z, boolean z2, a86 a86Var, List list, zq5 zq5Var, zq5 zq5Var2, b86 b86Var, zq5 zq5Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = z;
        this.l0 = z2;
        this.m0 = a86Var;
        this.n0 = list;
        this.o0 = zq5Var;
        this.p0 = zq5Var2;
        this.q0 = b86Var;
        this.r0 = zq5Var3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ha7) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new ha7(this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        zc7 zc7Var;
        Object objO0;
        jm1 jm1Var;
        boolean z = this.j0;
        dj9 dj9Var = dj9.a;
        if (!z) {
            x32.R(obj);
            if (!((Boolean) this.o0.getValue()).booleanValue() && this.k0 && !((Boolean) this.p0.getValue()).booleanValue() && !this.l0) {
                zc7 zc7Var2 = new zc7();
                zc7Var2.X = -1L;
                zc7Var = zc7Var2;
            }
            return dj9Var;
        }
        if (!z) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        zc7Var = this.i0;
        x32.R(obj);
        do {
            a86 a86Var = this.m0;
            if (a86Var.h() >= 1.0f) {
                b86 b86Var = this.q0;
                int iH = b86Var.h();
                List list = this.n0;
                if (iH < r55.R(list)) {
                    l6a.m(a86Var, list, b86Var, this.r0, b86Var.h() + 1);
                }
                return dj9Var;
            }
            y97 y97Var = new y97(zc7Var, a86Var, (byte) 1);
            this.i0 = zc7Var;
            this.j0 = true;
            zl1 zl1Var = this.Y;
            zl1Var.getClass();
            objO0 = a52.H(zl1Var).o0(this, y97Var);
            jm1Var = jm1.X;
        } while (objO0 != jm1Var);
        return jm1Var;
    }
}
