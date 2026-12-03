package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ca4 {
    public final im1 a;
    public final t63 b;
    public final il1 c;
    public hq2 d;
    public hq2 e;
    public hq2 f;
    public boolean g;
    public final e86 h;
    public final e86 i;
    public final e86 j;
    public final e86 k;
    public long l;
    public long m;
    public long n;
    public v63 o;
    public final um p;
    public final um q;
    public final e86 r;

    public ca4(im1 im1Var, t63 t63Var, il1 il1Var) {
        this.a = im1Var;
        this.b = t63Var;
        this.c = il1Var;
        Boolean bool = Boolean.FALSE;
        this.h = n62.N(bool);
        this.i = n62.N(bool);
        this.j = n62.N(bool);
        this.k = n62.N(bool);
        this.l = 9223372034707292159L;
        this.m = 0L;
        this.n = 9223372034707292159L;
        Object obj = null;
        this.o = t63Var != null ? t63Var.b() : null;
        int i = 12;
        this.p = new um(new ms3(0L), mj7.t, obj, i);
        this.q = new um(Float.valueOf(1.0f), mj7.n, obj, i);
        this.r = n62.N(new ms3(0L));
    }

    public final void a() {
        v63 v63Var = this.o;
        hq2 hq2Var = this.d;
        e86 e86Var = this.i;
        boolean zBooleanValue = ((Boolean) e86Var.getValue()).booleanValue();
        im1 im1Var = this.a;
        ek1 ek1Var = null;
        if (zBooleanValue || hq2Var == null || v63Var == null) {
            if (b()) {
                if (v63Var != null) {
                    v63Var.f(1.0f);
                }
                rr5.Y(im1Var, null, null, new z94(this, ek1Var, (byte) 0), 3);
                return;
            }
            return;
        }
        e86Var.setValue(Boolean.TRUE);
        boolean zB = b();
        boolean z = !zB;
        if (!zB) {
            v63Var.f(0.0f);
        }
        rr5.Y(im1Var, null, null, new ba4(z, this, hq2Var, v63Var, null), 3);
    }

    public final boolean b() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    public final void c() {
        t63 t63Var;
        e86 e86Var = this.h;
        boolean zBooleanValue = ((Boolean) e86Var.getValue()).booleanValue();
        byte b = 3;
        im1 im1Var = this.a;
        ek1 ek1Var = null;
        if (zBooleanValue) {
            e86Var.setValue(Boolean.FALSE);
            rr5.Y(im1Var, null, null, new z94(this, ek1Var, (byte) 2), 3);
        }
        e86 e86Var2 = this.i;
        if (((Boolean) e86Var2.getValue()).booleanValue()) {
            e86Var2.setValue(Boolean.FALSE);
            rr5.Y(im1Var, null, null, new z94(this, ek1Var, b), 3);
        }
        if (b()) {
            this.j.setValue(Boolean.FALSE);
            rr5.Y(im1Var, null, null, new z94(this, ek1Var, (byte) 4), 3);
        }
        this.g = false;
        d(0L);
        this.l = 9223372034707292159L;
        v63 v63Var = this.o;
        if (v63Var != null && (t63Var = this.b) != null) {
            t63Var.a(v63Var);
        }
        this.o = null;
        this.d = null;
        this.f = null;
        this.e = null;
    }

    public final void d(long j) {
        this.r.setValue(new ms3(j));
    }
}
