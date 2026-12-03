package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class px1 extends mj2 {
    public static final px1 h0;
    public hm1 Z;

    static {
        int i = zy8.c;
        int i2 = zy8.d;
        long j = zy8.e;
        String str = zy8.a;
        px1 px1Var = new px1();
        px1Var.Z = new hm1(i, i2, j, str);
        h0 = px1Var;
    }

    @Override // defpackage.bm1
    public final void C0(zl1 zl1Var, Runnable runnable) {
        hm1.l(this.Z, runnable, 6);
    }

    @Override // defpackage.bm1
    public final void D0(zl1 zl1Var, Runnable runnable) {
        hm1.l(this.Z, runnable, 2);
    }

    @Override // defpackage.bm1
    public final bm1 F0(int i) {
        w02.G(i);
        return i >= zy8.c ? this : super.F0(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.bm1
    public final String toString() {
        return "Dispatchers.Default";
    }
}
