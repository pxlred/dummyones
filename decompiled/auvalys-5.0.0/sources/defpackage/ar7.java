package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ar7 implements kq7 {
    public final /* synthetic */ er7 a;
    public final /* synthetic */ cr7 b;

    public ar7(er7 er7Var, cr7 cr7Var) {
        this.a = er7Var;
        this.b = cr7Var;
    }

    @Override // defpackage.kq7
    public final float a(float f) {
        float fAbs = Math.abs(f);
        er7 er7Var = this.a;
        if (fAbs != 0.0f && !((Boolean) er7Var.h.a()).booleanValue()) {
            throw new wr2("The fling animation was cancelled", (byte) 0);
        }
        return er7Var.e(er7Var.h(this.b.a(2, er7Var.f(er7Var.i(f)))));
    }
}
