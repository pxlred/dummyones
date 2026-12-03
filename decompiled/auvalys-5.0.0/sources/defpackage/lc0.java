package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lc0 extends d76 {
    public final lj3 j0;
    public final long k0;
    public int l0 = 1;
    public final long m0;
    public float n0;
    public s81 o0;

    public lc0(lj3 lj3Var, long j) {
        int i;
        this.j0 = lj3Var;
        this.k0 = j;
        int i2 = (int) (j >> 32);
        if (i2 >= 0 && (i = (int) (4294967295L & j)) >= 0) {
            ti tiVar = (ti) lj3Var;
            if (i2 <= tiVar.a.getWidth() && i <= tiVar.a.getHeight()) {
                this.m0 = j;
                this.n0 = 1.0f;
                return;
            }
        }
        qi0.n("Failed requirement.");
        throw null;
    }

    @Override // defpackage.d76
    public final boolean a(float f) {
        this.n0 = f;
        return true;
    }

    @Override // defpackage.d76
    public final boolean c(s81 s81Var) {
        this.o0 = s81Var;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lc0)) {
            return false;
        }
        lc0 lc0Var = (lc0) obj;
        return tt3.o0(this.j0, lc0Var.j0) && ms3.b(0L, 0L) && us3.a(this.k0, lc0Var.k0) && this.l0 == lc0Var.l0;
    }

    @Override // defpackage.d76
    public final long g() {
        return y32.e0(this.m0);
    }

    @Override // defpackage.d76
    public final void h(n92 n92Var) {
        n92.v0(n92Var, this.j0, 0L, this.k0, 0L, (Math.round(Float.intBitsToFloat((int) (n92Var.b() >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L))) & 4294967295L), this.n0, this.o0, this.l0, 328);
    }

    public final int hashCode() {
        return Integer.hashCode(this.l0) + wl1.c(this.k0, wl1.c(0L, this.j0.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        String strE = ms3.e(0L);
        String strB = us3.b(this.k0);
        int i = this.l0;
        String str = i == 0 ? "None" : i == 1 ? "Low" : i == 2 ? "Medium" : i == 3 ? "High" : "Unknown";
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.j0);
        sb.append(", srcOffset=");
        sb.append(strE);
        sb.append(", srcSize=");
        return um2.l(sb, strB, ", filterQuality=", str, ")");
    }
}
