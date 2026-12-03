package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eo5 implements jd2 {
    public final i86 a;
    public final fo5 b;
    public final String c;
    public final int d;
    public final String e;
    public vc9 f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public eo5(String str, int i, String str2) {
        i86 i86Var = new i86(4);
        this.a = i86Var;
        i86Var.a[0] = -1;
        this.b = new fo5();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // defpackage.jd2
    public final void b(i86 i86Var) {
        this.f.getClass();
        while (i86Var.a() > 0) {
            byte b = this.h;
            i86 i86Var2 = this.a;
            if (b == 0) {
                byte[] bArr = i86Var.a;
                int i = i86Var.b;
                int i2 = i86Var.c;
                while (true) {
                    if (i >= i2) {
                        i86Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        i86Var.N(i + 1);
                        this.k = false;
                        i86Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int iMin = Math.min(i86Var.a(), 4 - this.i);
                i86Var.k(i86Var2.a, this.i, iMin);
                int i3 = this.i + iMin;
                this.i = i3;
                if (i3 >= 4) {
                    i86Var2.N(0);
                    int iM = i86Var2.m();
                    fo5 fo5Var = this.b;
                    if (fo5Var.a(iM)) {
                        this.m = fo5Var.c;
                        if (!this.j) {
                            this.l = (fo5Var.g * 1000000) / fo5Var.d;
                            ix2 ix2Var = new ix2();
                            ix2Var.a = this.g;
                            ix2Var.m = tj5.k(this.e);
                            ix2Var.n = tj5.k(fo5Var.b);
                            ix2Var.o = 4096;
                            ix2Var.F = fo5Var.e;
                            ix2Var.G = fo5Var.d;
                            ix2Var.d = this.c;
                            ix2Var.f = this.d;
                            this.f.g(new jx2(ix2Var));
                            this.j = true;
                        }
                        i86Var2.N(0);
                        this.f.e(4, i86Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    w57.m();
                    return;
                }
                int iMin2 = Math.min(i86Var.a(), this.m - this.i);
                this.f.e(iMin2, i86Var);
                int i4 = this.i + iMin2;
                this.i = i4;
                if (i4 >= this.m) {
                    w02.L(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // defpackage.jd2
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // defpackage.jd2
    public final void f(int i, long j) {
        this.n = j;
    }

    @Override // defpackage.jd2
    public final void g(fn2 fn2Var, pg9 pg9Var) {
        pg9Var.a();
        pg9Var.b();
        this.g = pg9Var.e;
        pg9Var.b();
        this.f = fn2Var.E(pg9Var.d, 1);
    }

    @Override // defpackage.jd2
    public final void e(boolean z) {
    }
}
