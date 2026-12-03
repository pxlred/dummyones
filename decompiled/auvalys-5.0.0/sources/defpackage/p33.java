package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p33 {
    public static final p33 h;
    public final int[] a;
    public final int[] b;
    public final q33 c;
    public final q33 d;
    public final short e;
    public final short f;
    public final boolean g;

    static {
        new p33(4201, 4096, 1);
        new p33(1033, 1024, 1);
        new p33(67, 64, 1);
        new p33(19, 16, 1);
        h = new p33(285, 256, 0);
        new p33(301, 256, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p33(int i, int i2, int i3) {
        this.f = i;
        this.e = i2;
        this.g = i3;
        this.a = new int[i2];
        this.b = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.a[i5] = i4;
            i4 *= 2;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.b[this.a[i6]] = i6;
        }
        this.c = new q33(this, new int[]{0});
        this.d = new q33(this, new int[]{1});
    }

    public final q33 a(int i, int i2) {
        if (i < 0) {
            w57.a();
            return null;
        }
        if (i2 == 0) {
            return this.c;
        }
        int[] iArr = new int[i + 1];
        iArr[0] = i2;
        return new q33(this, iArr);
    }

    public final int b(int i) {
        if (i == 0) {
            throw new ArithmeticException();
        }
        return this.a[(this.e - this.b[i]) - 1];
    }

    public final int c(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.b;
        return this.a[(iArr[i] + iArr[i2]) % (this.e - 1)];
    }

    public final String toString() {
        return "GF(0x" + Integer.toHexString(this.f) + ',' + ((int) this.e) + ')';
    }
}
