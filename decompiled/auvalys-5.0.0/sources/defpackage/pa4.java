package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pa4 implements pj8 {
    public final byte X;
    public final short Y;
    public final e86 Z;
    public int h0;

    /* JADX WARN: Multi-variable type inference failed */
    public pa4(int i, int i2, int i3) {
        this.X = i2;
        this.Y = i3;
        int i4 = (i / i2) * i2;
        this.Z = new e86(v62.n0(Math.max(i4 - i3, 0), i4 + i2 + i3), s57.J0);
        this.h0 = i;
    }

    public final void a(int i) {
        if (i != this.h0) {
            this.h0 = i;
            byte b = this.X;
            int i2 = (i / b) * b;
            short s = this.Y;
            this.Z.setValue(v62.n0(Math.max(i2 - s, 0), i2 + b + s));
        }
    }

    @Override // defpackage.pj8
    public final Object getValue() {
        return (ps3) this.Z.getValue();
    }
}
