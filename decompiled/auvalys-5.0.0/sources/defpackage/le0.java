package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class le0 implements je0 {
    public final i86 X;
    public final int Y;
    public final int Z;
    public int h0;
    public short i0;

    public le0(vn5 vn5Var) {
        i86 i86Var = vn5Var.Z;
        this.X = i86Var;
        i86Var.N(12);
        this.Z = i86Var.E() & 255;
        this.Y = i86Var.E();
    }

    @Override // defpackage.je0
    public final int h() {
        return -1;
    }

    @Override // defpackage.je0
    public final int o() {
        return this.Y;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // defpackage.je0
    public final int p() {
        i86 i86Var = this.X;
        int i = this.Z;
        if (i == 8) {
            return i86Var.A();
        }
        if (i == 16) {
            return i86Var.H();
        }
        int i2 = this.h0;
        this.h0 = i2 + 1;
        if (i2 % 2 != 0) {
            return this.i0 & 15;
        }
        ?? A = i86Var.A();
        this.i0 = A;
        return (A & 240) >> 4;
    }
}
