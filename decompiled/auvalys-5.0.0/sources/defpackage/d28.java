package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d28 implements m42 {
    public final f28 X;
    public final long Y;
    public final Object Z;
    public final dt0 h0;

    public d28(f28 f28Var, long j, Object obj, dt0 dt0Var) {
        this.X = f28Var;
        this.Y = j;
        this.Z = obj;
        this.h0 = dt0Var;
    }

    @Override // defpackage.m42
    public final void a() {
        f28 f28Var = this.X;
        synchronized (f28Var) {
            if (this.Y >= f28Var.r()) {
                Object[] objArr = f28Var.l0;
                objArr.getClass();
                long j = this.Y;
                if (objArr[((int) j) & (objArr.length - 1)] == this) {
                    eh9.C0(objArr, j, eh9.s);
                    f28Var.m();
                }
            }
        }
    }
}
