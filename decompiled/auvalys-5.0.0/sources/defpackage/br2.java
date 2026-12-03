package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class br2 {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final float f;
    public final float g;
    public final float[] h;
    public final float[] i;
    public final int j;

    public br2(int i, float f, float f2, float f3, int i2, float f4, float f5, float[] fArr, float[] fArr2, int i3) {
        int length;
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i2;
        this.f = f4;
        this.g = f5;
        this.h = fArr;
        this.i = fArr2;
        this.j = i3;
        if (fArr != null) {
            if (fArr.length % 3 != 0 || 1 > (length = fArr.length / 3) || length >= 8) {
                qi0.n("layer tips");
                throw null;
            }
            if (fArr2 == null || fArr2.length != ((fArr.length / 3) - 1) * 2) {
                qi0.n("layer notches");
                throw null;
            }
        }
    }
}
