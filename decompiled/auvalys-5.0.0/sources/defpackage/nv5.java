package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nv5 implements qk3, t38, k79, rj0, bl4 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ nv5(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    @Override // defpackage.k79
    public float a(String str, kp6 kp6Var, float f, float f2) {
        l79 l79Var = (l79) this.Y;
        b89 b89Var = (b89) this.Z;
        str.getClass();
        kp6Var.getClass();
        if (str.length() == 0) {
            return 0.0f;
        }
        return (int) (l79.a(l79Var, str, b89.a(b89Var, 0L, hk8.m(4294967296L, f), null, null, null, null, 0L, null, 0, 0L, null, vi4.b, 14680061), 0L, 996).c >> 32);
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        tc7 tc7Var = (tc7) this.Y;
        lm2 lm2Var = (lm2) this.Z;
        yf1 yf1Var = ((zd9) tc7Var.Y).v;
        yf1Var.getClass();
        ((yd9) obj).b(yf1Var, lm2Var);
    }

    @Override // defpackage.t38
    public boolean d() {
        su6 su6Var = (su6) this.Y;
        f70 f70Var = (f70) this.Z;
        boolean z = su6Var.q;
        if (z) {
            return z;
        }
        su6Var.h();
        long jA = f70.a(su6Var.o, f70Var.a);
        f70Var.a = jA;
        boolean z2 = !su6Var.g(su6Var.n, jA + f70Var.b);
        su6Var.q = z2;
        return z2;
    }

    @Override // defpackage.qk3
    public void g(rk3 rk3Var) {
        byte b = this.X;
        Object obj = this.Z;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                ((qk3) obj).g((cj4) obj2);
                break;
            default:
                ((qk3) obj).g((r77) obj2);
                break;
        }
    }

    @Override // defpackage.rj0
    public Object o(qj0 qj0Var) {
        nt8 nt8Var = (nt8) this.Y;
        ((AtomicReference) this.Z).set(qj0Var);
        return "SurfaceRequest-surface-recreation(" + nt8Var.hashCode() + ")";
    }
}
