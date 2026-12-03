package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ud6 {
    public int X;
    public int Y;
    public long Z = 0;
    public long h0 = ri1.b(0, 0, 0, 0, 15);
    public long i0 = 0;

    public int A0() {
        return (int) (this.Z >> 32);
    }

    public final void F0() {
        this.X = v62.B((int) (this.Z >> 32), qi1.j(this.h0), qi1.h(this.h0));
        this.Y = v62.B((int) (this.Z & 4294967295L), qi1.i(this.h0), qi1.g(this.h0));
        int i = this.X;
        long j = this.Z;
        this.i0 = (((i - ((int) (j >> 32))) / 2) << 32) | (4294967295L & ((r0 - ((int) (j & 4294967295L))) / 2));
    }

    public abstract void G0(long j, float f, h13 h13Var);

    public void J0(long j, float f, v63 v63Var) {
        G0(j, f, null);
    }

    public final void K0(long j) {
        if (us3.a(this.Z, j)) {
            return;
        }
        this.Z = j;
        F0();
    }

    public final void O0(long j) {
        if (qi1.b(this.h0, j)) {
            return;
        }
        this.h0 = j;
        F0();
    }

    public Object Z() {
        return null;
    }

    public abstract int u0(rd rdVar);

    public int x0() {
        return (int) (this.Z & 4294967295L);
    }
}
