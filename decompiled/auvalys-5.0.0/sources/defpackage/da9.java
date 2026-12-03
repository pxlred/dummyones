package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class da9 implements ca9 {
    public final boolean X;
    public final e86 Y;
    public final b86 Z;
    public final b86 h0;
    public final b86 i0;
    public final b86 j0;

    public da9(int i, int i2, int i3, boolean z) {
        if (i < 0 || i >= 24) {
            qi0.n("initialHour should in [0..23] range");
            throw null;
        }
        if (i2 < 0 || i2 >= 60) {
            qi0.n("initialMinute should be in [0..59] range");
            throw null;
        }
        this.X = z;
        this.Y = n62.N(new ba9(i3));
        this.Z = new b86(i);
        this.h0 = new b86(i2);
        this.i0 = new b86(i);
        this.j0 = new b86(i2);
    }

    @Override // defpackage.ca9
    public final void a(int i) {
        if (i >= 0 && i < 60) {
            d(i);
        }
        this.j0.i(i);
    }

    @Override // defpackage.ca9
    public final void c(int i) {
        this.Z.i(i);
        this.i0.i(i);
    }

    @Override // defpackage.ca9
    public final void d(int i) {
        this.h0.i(i);
        this.j0.i(i);
    }

    @Override // defpackage.ca9
    public final int e() {
        return this.h0.h();
    }

    @Override // defpackage.ca9
    public final void g(int i) {
        this.Y.setValue(new ba9(i));
    }

    @Override // defpackage.ca9
    public final void h(int i) {
        if (aa9.t(this, i)) {
            c(i);
        }
        this.i0.i(i);
    }

    @Override // defpackage.ca9
    public final int j() {
        return ((ba9) this.Y.getValue()).a;
    }

    @Override // defpackage.ca9
    public final boolean k() {
        return this.X;
    }

    @Override // defpackage.ca9
    public final int l() {
        return this.Z.h();
    }

    @Override // defpackage.ca9
    public final int m() {
        return this.i0.h();
    }
}
