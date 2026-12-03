package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pt7 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public pt7 f;
    public pt7 g;

    public pt7(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final pt7 a() {
        pt7 pt7Var = this.f;
        if (pt7Var == this) {
            pt7Var = null;
        }
        pt7 pt7Var2 = this.g;
        pt7Var2.getClass();
        pt7Var2.f = this.f;
        pt7 pt7Var3 = this.f;
        pt7Var3.getClass();
        pt7Var3.g = this.g;
        this.f = null;
        this.g = null;
        return pt7Var;
    }

    public final void b(pt7 pt7Var) {
        pt7Var.getClass();
        pt7Var.g = this;
        pt7Var.f = this.f;
        pt7 pt7Var2 = this.f;
        pt7Var2.getClass();
        pt7Var2.g = pt7Var;
        this.f = pt7Var;
    }

    public final pt7 c() {
        this.d = true;
        return new pt7(this.a, this.b, this.c, true, false);
    }

    public final void d(pt7 pt7Var, int i) {
        pt7Var.getClass();
        byte[] bArr = pt7Var.a;
        if (!pt7Var.e) {
            qi0.p("only owner can write");
            return;
        }
        int i2 = pt7Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (pt7Var.d) {
                w57.a();
                return;
            }
            int i4 = pt7Var.b;
            if (i3 - i4 > 8192) {
                w57.a();
                return;
            }
            rt.w0(0, i4, i2, bArr, bArr);
            i2 = pt7Var.c - pt7Var.b;
            pt7Var.c = i2;
            pt7Var.b = 0;
        }
        int i5 = this.b;
        rt.w0(i2, i5, i5 + i, this.a, bArr);
        pt7Var.c += i;
        this.b += i;
    }

    public pt7() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
