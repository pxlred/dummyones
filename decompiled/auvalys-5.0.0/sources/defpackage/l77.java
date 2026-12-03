package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l77 {
    public final int a = 1025;
    public final int b = 1024;
    public final int c = Integer.numberOfTrailingZeros(1024);
    public final int[] d;
    public final double[] e;
    public final double[] f;
    public final double[] g;
    public final double[] h;
    public final double[] i;
    public final double[] j;

    public l77() {
        int[] iArr = new int[1024];
        for (int i = 0; i < 1024; i++) {
            iArr[i] = Integer.reverse(i) >>> (32 - this.c);
        }
        this.d = iArr;
        int i2 = this.b / 2;
        double[] dArr = new double[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            dArr[i3] = Math.cos((i3 * 6.283185307179586d) / this.b);
        }
        this.e = dArr;
        int i4 = this.b / 2;
        double[] dArr2 = new double[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            dArr2[i5] = -Math.sin((i5 * 6.283185307179586d) / this.b);
        }
        this.f = dArr2;
        int i6 = this.a;
        double[] dArr3 = new double[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            dArr3[i7] = Math.cos((i7 * 6.283185307179586d) / 2048.0d);
        }
        this.g = dArr3;
        int i8 = this.a;
        double[] dArr4 = new double[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            dArr4[i9] = Math.sin((i9 * 6.283185307179586d) / 2048.0d);
        }
        this.h = dArr4;
        int i10 = this.b;
        this.i = new double[i10];
        this.j = new double[i10];
    }
}
