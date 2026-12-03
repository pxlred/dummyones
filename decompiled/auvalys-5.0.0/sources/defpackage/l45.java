package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l45 implements f13 {
    public final /* synthetic */ yc8 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ im1 h0;
    public final /* synthetic */ ml7 i0;
    public final /* synthetic */ fe8 j0;
    public final /* synthetic */ k35 k0;
    public final /* synthetic */ fc5 l0;
    public final /* synthetic */ k67 m0;
    public final /* synthetic */ f13 n0;
    public final /* synthetic */ t98 o0;
    public final /* synthetic */ Context p0;

    public l45(yc8 yc8Var, boolean z, boolean z2, im1 im1Var, ml7 ml7Var, fe8 fe8Var, k35 k35Var, fc5 fc5Var, k67 k67Var, f13 f13Var, t98 t98Var, Context context) {
        this.X = yc8Var;
        this.Y = z;
        this.Z = z2;
        this.h0 = im1Var;
        this.i0 = ml7Var;
        this.j0 = fe8Var;
        this.k0 = k35Var;
        this.l0 = fc5Var;
        this.m0 = k67Var;
        this.n0 = f13Var;
        this.o0 = t98Var;
        this.p0 = context;
    }

    @Override // defpackage.f13
    public final Object a() {
        if (this.X != null && !this.Y) {
            boolean z = this.Z;
            fc5 fc5Var = this.l0;
            im1 im1Var = this.h0;
            if (z) {
                rr5.Y(im1Var, null, null, new j45(this.k0, fc5Var, this.m0, this.n0, null, (byte) 1), 3);
            } else {
                jl7 jl7Var = jl7.a;
                ml7 ml7Var = this.i0;
                if (ml7Var.equals(jl7Var) || ml7Var.equals(kl7.a)) {
                    il7 il7Var = il7.a;
                    t98 t98Var = this.o0;
                    fe8 fe8Var = this.j0;
                    t98Var.put(fe8Var, il7Var);
                    rr5.Y(im1Var, null, null, new m45(this.k0, this.X, fe8Var, true, t98Var, this.p0, fc5Var, this.n0, null), 3);
                }
            }
        }
        return dj9.a;
    }
}
