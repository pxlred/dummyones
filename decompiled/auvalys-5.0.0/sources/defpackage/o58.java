package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o58 implements dn2 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public fn2 f;
    public vc9 g;

    public o58(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) {
        int i = this.b;
        int i2 = this.a;
        w02.L((i2 == -1 || i == -1) ? false : true);
        i86 i86Var = new i86(i);
        ((aw1) en2Var).l(i86Var.a, 0, i, false);
        return i86Var.H() == i2;
    }

    @Override // defpackage.dn2
    public final int c(en2 en2Var, nk nkVar) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            w57.m();
            return 0;
        }
        vc9 vc9Var = this.g;
        vc9Var.getClass();
        int iC = vc9Var.c(en2Var, 1024, true);
        if (iC != -1) {
            this.d += iC;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.f = fn2Var;
        vc9 vc9VarE = fn2Var.E(1024, 4);
        this.g = vc9VarE;
        ix2 ix2Var = new ix2();
        String str = this.c;
        ix2Var.m = tj5.k(str);
        ix2Var.n = tj5.k(str);
        fo0.v(ix2Var, vc9VarE);
        this.f.r();
        this.f.H(new t58());
        this.e = (byte) 1;
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
