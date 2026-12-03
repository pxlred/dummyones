package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ai0 extends bi0 {
    public final int i0;
    public final int j0;

    public ai0(byte[] bArr, int i, int i2) {
        super(bArr);
        bi0.b(i, i + i2, bArr.length);
        this.i0 = i;
        this.j0 = i2;
    }

    @Override // defpackage.bi0
    public final byte a(int i) {
        int i2 = this.j0;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.Y[this.i0 + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(u06.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(u06.j(i, i2, "Index > length: ", ", "));
    }

    @Override // defpackage.bi0
    public final void e(int i, byte[] bArr) {
        System.arraycopy(this.Y, this.i0, bArr, 0, i);
    }

    @Override // defpackage.bi0
    public final int f() {
        return this.i0;
    }

    @Override // defpackage.bi0
    public final byte g(int i) {
        return this.Y[this.i0 + i];
    }

    @Override // defpackage.bi0
    public final int size() {
        return this.j0;
    }
}
