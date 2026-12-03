package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pp2 {
    public final /* synthetic */ byte a;
    public float b;
    public float c;
    public float d;
    public float e;

    public pp2() {
        this.a = (byte) 1;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
    }

    public void a(float f, float f2, float f3, float f4) {
        this.b = Math.max(f, this.b);
        this.c = Math.max(f2, this.c);
        this.d = Math.min(f3, this.d);
        this.e = Math.min(f4, this.e);
    }

    public boolean b() {
        return (this.b >= this.d) | (this.c >= this.e);
    }

    public void c(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        this.b += fIntBitsToFloat;
        this.c += fIntBitsToFloat2;
        this.d += fIntBitsToFloat;
        this.e += fIntBitsToFloat2;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                String strR = t32.R(this.b);
                String strR2 = t32.R(this.c);
                return um2.l(um2.o("MutableRect(", strR, ", ", strR2, ", "), t32.R(this.d), ", ", t32.R(this.e), ")");
            default:
                return super.toString();
        }
    }

    public pp2(float f, float f2, float f3, float f4) {
        this.a = (byte) 0;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }
}
