package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k93 implements dn2 {
    public fn2 b;
    public en2 c;
    public uy0 d;
    public yn5 e;
    public int g;
    public long h;
    public int i;
    public final i86 a = new i86(16);
    public long j = -1;
    public byte f = 0;

    @Override // defpackage.dn2
    public final void a() {
        yn5 yn5Var = this.e;
        if (yn5Var != null) {
            yn5Var.getClass();
            this.e = null;
        }
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) {
        return y12.v0((aw1) en2Var, true);
    }

    @Override // defpackage.dn2
    public final int c(en2 en2Var, nk nkVar) throws m86 {
        while (true) {
            byte b = this.f;
            if (b == 0) {
                int i = this.i;
                i86 i86Var = this.a;
                if (i == 0) {
                    if (!en2Var.i(i86Var.a, 0, 8, true)) {
                        fn2 fn2Var = this.b;
                        fn2Var.getClass();
                        fn2Var.r();
                        this.b.H(new h70(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    i86Var.N(0);
                    this.h = i86Var.C();
                    this.g = i86Var.m();
                }
                if (this.h == 1) {
                    en2Var.readFully(i86Var.a, 8, 8);
                    this.i += 8;
                    this.h = i86Var.G();
                }
                if (this.g == 1836086884) {
                    long position = en2Var.getPosition();
                    this.j = position;
                    long j = this.i;
                    vm5 vm5Var = new vm5(0L, position - j, -9223372036854775807L, position, this.h - j);
                    fn2 fn2Var2 = this.b;
                    fn2Var2.getClass();
                    vc9 vc9VarE = fn2Var2.E(1024, 4);
                    ix2 ix2Var = new ix2();
                    ix2Var.m = tj5.k("image/heic");
                    ix2Var.k = new li5(vm5Var);
                    fo0.v(ix2Var, vc9VarE);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            } else if (b == 1) {
                en2Var.w((int) (this.h - this.i));
                this.i = 0;
                this.f = (byte) 0;
            } else {
                if (b != 2) {
                    if (b != 3) {
                        if (b == 4) {
                            return -1;
                        }
                        w57.m();
                        return 0;
                    }
                    if (this.d == null || en2Var != this.c) {
                        this.c = en2Var;
                        this.d = new uy0(en2Var, this.j);
                    }
                    yn5 yn5Var = this.e;
                    yn5Var.getClass();
                    int iC = yn5Var.c(this.d, nkVar);
                    if (iC == 1) {
                        nkVar.a += this.j;
                    }
                    return iC;
                }
                if (this.e == null) {
                    this.e = new yn5(hr8.J, 8);
                }
                uy0 uy0Var = new uy0(en2Var, this.j);
                this.d = uy0Var;
                if (this.e.b(uy0Var)) {
                    yn5 yn5Var2 = this.e;
                    long j2 = this.j;
                    fn2 fn2Var3 = this.b;
                    fn2Var3.getClass();
                    yn5Var2.f(new uy0(j2, fn2Var3));
                    this.f = (byte) 3;
                } else {
                    fn2 fn2Var4 = this.b;
                    fn2Var4.getClass();
                    fn2Var4.r();
                    this.b.H(new h70(-9223372036854775807L));
                    this.f = (byte) 4;
                }
            }
        }
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        if (j != 0) {
            if (this.f == 3) {
                yn5 yn5Var = this.e;
                yn5Var.getClass();
                yn5Var.d(j, j2);
                return;
            }
            return;
        }
        this.f = (byte) 0;
        this.i = 0;
        this.j = -1L;
        if (this.e != null) {
            this.e = null;
        }
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.b = fn2Var;
    }
}
