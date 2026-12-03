package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rc4 {
    public final e86 A;
    public final e86 B;
    public t12 a;
    public final zb7 b;
    public final kb8 c;
    public final xd5 d;
    public t69 e;
    public final e86 f;
    public final e86 g;
    public x64 h;
    public final e86 i;
    public cp j;
    public final e86 k;
    public final e86 l;
    public final e86 m;
    public final e86 n;
    public final e86 o;
    public boolean p;
    public final e86 q;
    public final h54 r;
    public final e86 s;
    public final e86 t;
    public h13 u;
    public final fl1 v;
    public final fl1 w;
    public final fl1 x;
    public final cd9 y;
    public long z;

    public rc4(t12 t12Var, zb7 zb7Var, kb8 kb8Var) {
        this.a = t12Var;
        this.b = zb7Var;
        this.c = kb8Var;
        xd5 xd5Var = new xd5((byte) 19);
        cp cpVar = dp.a;
        long j = q79.b;
        h69 h69Var = new h69(cpVar, j, (q79) null);
        xd5Var.Y = h69Var;
        xd5Var.Z = new xc2(cpVar, h69Var.b);
        this.d = xd5Var;
        Boolean bool = Boolean.FALSE;
        this.f = n62.N(bool);
        this.g = n62.N(new d72(0.0f));
        this.i = n62.N(null);
        this.k = n62.N(o83.X);
        this.l = n62.N(bool);
        this.m = n62.N(bool);
        this.n = n62.N(bool);
        this.o = n62.N(bool);
        this.p = true;
        this.q = n62.N(Boolean.TRUE);
        this.r = new h54(kb8Var);
        this.s = n62.N(bool);
        this.t = n62.N(bool);
        this.u = new ov3((byte) 29);
        this.v = new fl1(this, (byte) 1);
        this.w = new fl1(this, (byte) 2);
        this.x = new fl1(this, (byte) 3);
        this.y = yd5.j();
        this.z = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
        this.A = n62.N(new q79(j));
        this.B = n62.N(new q79(j));
    }

    public final o83 a() {
        return (o83) this.k.getValue();
    }

    public final boolean b() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final x64 c() {
        x64 x64Var = this.h;
        if (x64Var == null || !x64Var.N()) {
            return null;
        }
        return x64Var;
    }

    public final d79 d() {
        return (d79) this.i.getValue();
    }

    public final void e(long j) {
        this.B.setValue(new q79(j));
    }

    public final void f(long j) {
        this.A.setValue(new q79(j));
    }
}
