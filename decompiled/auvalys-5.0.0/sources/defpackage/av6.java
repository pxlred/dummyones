package defpackage;

import android.graphics.Matrix;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class av6 implements m75 {
    public final int a;
    public final int b;
    public final byte d;
    public float c = -1.0f;
    public float e = -1.0f;
    public float f = -1.0f;
    public Matrix g = new Matrix();

    /* JADX WARN: Multi-variable type inference failed */
    public av6(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.d = i3;
    }

    public static av6 f(int i, int i2, int i3) {
        w02.y(i, "width %s must be positive", i > 0);
        w02.y(i2, "height %s must be positive", i2 > 0);
        w02.y(i3, "invalid layout %s", i3 == 0 || i3 == 1 || i3 == 2);
        return new av6(i, i2, i3);
    }

    @Override // defpackage.m75
    public final d68 a(int i, int i2) {
        w02.z("inputWidth must be positive", i > 0);
        w02.z("inputHeight must be positive", i2 > 0);
        Matrix matrix = new Matrix();
        this.g = matrix;
        float f = i;
        this.e = f;
        float f2 = i2;
        this.f = f2;
        int i3 = this.a;
        int i4 = this.b;
        if (i3 != -1 && i4 != -1) {
            this.c = i3 / i4;
        }
        float f3 = this.c;
        if (f3 != -1.0f) {
            float f4 = f / f2;
            byte b = this.d;
            if (b == 0) {
                if (f3 > f4) {
                    matrix.setScale(f4 / f3, 1.0f);
                    f2 = this.f;
                    f = this.c * f2;
                    this.e = f;
                } else {
                    matrix.setScale(1.0f, f3 / f4);
                    f = this.e;
                    f2 = f / this.c;
                    this.f = f2;
                }
            } else if (b == 1) {
                if (f3 > f4) {
                    matrix.setScale(1.0f, f3 / f4);
                    f = this.e;
                    f2 = f / this.c;
                    this.f = f2;
                } else {
                    matrix.setScale(f4 / f3, 1.0f);
                    f2 = this.f;
                    f = this.c * f2;
                    this.e = f;
                }
            } else if (b == 2) {
                if (f3 > f4) {
                    f = f2 * f3;
                    this.e = f;
                } else {
                    f2 = f / f3;
                    this.f = f2;
                }
            }
        }
        if (i4 != -1) {
            if (i3 != -1) {
                this.e = i3;
                this.f = i4;
            } else {
                float f5 = i4;
                this.e = (f * f5) / f2;
                this.e = Math.round(r10 / 1.0d);
                this.f = f5;
            }
        }
        return new d68(Math.round(this.e), Math.round(this.f));
    }

    @Override // defpackage.m75
    public final Matrix c() {
        return this.g;
    }

    @Override // defpackage.m75
    public final int d() {
        return 9729;
    }

    @Override // defpackage.y33
    public final boolean e(int i, int i2) {
        a(i, i2);
        return this.g.isIdentity() && i == Math.round(this.e) && i2 == Math.round(this.f);
    }
}
