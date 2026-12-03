package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qy2 {
    public final short a;
    public final short b;
    public final h13 c;
    public final float[] d;
    public final float[] e;
    public int f;
    public int g;
    public int h;
    public int i;

    /* JADX WARN: Multi-variable type inference failed */
    public qy2(int i, int i2, h13 h13Var) {
        this.a = i;
        this.b = i2;
        this.c = h13Var;
        this.d = new float[i];
        this.e = new float[i];
    }

    public final void a(int i, float[] fArr) {
        int i2;
        float[] fArr2;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = this.h;
            float f = fArr[i3];
            float[] fArr3 = this.d;
            fArr3[i4] = f;
            int i5 = i4 + 1;
            this.h = i5;
            short s = this.a;
            if (i5 == s) {
                this.h = 0;
                i5 = 0;
            }
            int i6 = this.f;
            if (i6 < s) {
                i6++;
                this.f = i6;
            }
            int i7 = this.g + 1;
            this.g = i7;
            if (i6 == s && (((i2 = this.i) == 0 && i7 >= s) || (i2 > 0 && i7 >= this.b))) {
                this.g = 0;
                int i8 = 0;
                while (true) {
                    fArr2 = this.e;
                    if (i8 >= s) {
                        break;
                    }
                    fArr2[i8] = fArr3[i5];
                    i5++;
                    if (i5 == s) {
                        i5 = 0;
                    }
                    i8++;
                }
                this.i++;
                this.c.b(fArr2);
            }
        }
    }
}
