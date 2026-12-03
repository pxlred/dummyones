package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hl3 {
    public static int k;
    public static final ww1 l = new ww1();
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final qo9 f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;

    public hl3(String str, float f, float f2, float f3, float f4, qo9 qo9Var, long j, int i, boolean z) {
        int i2;
        synchronized (l) {
            i2 = k;
            k = i2 + 1;
        }
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = qo9Var;
        this.g = j;
        this.h = i;
        this.i = z;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hl3)) {
            return false;
        }
        hl3 hl3Var = (hl3) obj;
        return tt3.o0(this.a, hl3Var.a) && d72.b(this.b, hl3Var.b) && d72.b(this.c, hl3Var.c) && this.d == hl3Var.d && this.e == hl3Var.e && this.f.equals(hl3Var.f) && di9.a(this.g, hl3Var.g) && this.h == hl3Var.h && this.i == hl3Var.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + fo0.d(this.h, wl1.c(this.g, (this.f.hashCode() + yf9.b(this.e, yf9.b(this.d, yf9.b(this.c, yf9.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31, 31), 31);
    }
}
