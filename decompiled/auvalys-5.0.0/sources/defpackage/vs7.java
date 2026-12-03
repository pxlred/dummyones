package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vs7 implements qg9 {
    public final us7 a;
    public final i86 b = new i86(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public vs7(us7 us7Var) {
        this.a = us7Var;
    }

    @Override // defpackage.qg9
    public final void a(int i, i86 i86Var) {
        boolean z = (i & 1) != 0;
        int iA = z ? i86Var.b + i86Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            i86Var.N(iA);
            this.d = 0;
        }
        while (i86Var.a() > 0) {
            int i2 = this.d;
            i86 i86Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iA2 = i86Var.A();
                    i86Var.N(i86Var.b - 1);
                    if (iA2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(i86Var.a(), 3 - this.d);
                i86Var.k(i86Var2.a, this.d, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    i86Var2.N(0);
                    i86Var2.M(3);
                    i86Var2.O(1);
                    int iA3 = i86Var2.A();
                    int iA4 = i86Var2.A();
                    this.e = (iA3 & 128) != 0;
                    int i4 = (((iA3 & 15) << 8) | iA4) + 3;
                    this.c = i4;
                    byte[] bArr = i86Var2.a;
                    if (bArr.length < i4) {
                        i86Var2.c(Math.min(4098, Math.max(i4, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(i86Var.a(), this.c - this.d);
                i86Var.k(i86Var2.a, this.d, iMin2);
                int i5 = this.d + iMin2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        i86Var2.M(i6);
                    } else {
                        if (ao9.l(0, i6, -1, i86Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        i86Var2.M(this.c - 4);
                    }
                    i86Var2.N(0);
                    this.a.b(i86Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // defpackage.qg9
    public final void c(ta9 ta9Var, fn2 fn2Var, pg9 pg9Var) {
        this.a.c(ta9Var, fn2Var, pg9Var);
        this.f = true;
    }

    @Override // defpackage.qg9
    public final void d() {
        this.f = true;
    }
}
