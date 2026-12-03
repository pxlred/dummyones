package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ev0 extends vt1 implements ar8 {
    public ar8 i0;
    public long j0;
    public final /* synthetic */ byte k0 = 0;
    public Object l0;

    public ev0(f02 f02Var) {
        this.l0 = f02Var;
    }

    @Override // defpackage.vt1
    public final void d() {
        this.Y = 0;
        this.Z = 0L;
        this.h0 = false;
        this.i0 = null;
    }

    @Override // defpackage.vt1
    public final void e() {
        switch (this.k0) {
            case 0:
                fv0 fv0Var = (fv0) ((vl1) this.l0).Y;
                d();
                fv0Var.b.add(this);
                break;
            default:
                ((f02) this.l0).n(this);
                break;
        }
    }

    @Override // defpackage.ar8
    public final int f(long j) {
        ar8 ar8Var = this.i0;
        ar8Var.getClass();
        return ar8Var.f(j - this.j0);
    }

    @Override // defpackage.ar8
    public final long k(int i) {
        ar8 ar8Var = this.i0;
        ar8Var.getClass();
        return ar8Var.k(i) + this.j0;
    }

    @Override // defpackage.ar8
    public final List l(long j) {
        ar8 ar8Var = this.i0;
        ar8Var.getClass();
        return ar8Var.l(j - this.j0);
    }

    @Override // defpackage.ar8
    public final int q() {
        ar8 ar8Var = this.i0;
        ar8Var.getClass();
        return ar8Var.q();
    }

    public /* synthetic */ ev0() {
    }
}
