package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t88 implements tr2 {
    public final x88 a;
    public final jt1 b;
    public final li8 c;
    public final f32 d = k3.b;

    public t88(x88 x88Var, jt1 jt1Var, li8 li8Var) {
        this.a = x88Var;
        this.b = jt1Var;
        this.c = li8Var;
    }

    @Override // defpackage.tr2
    public Object a(ar7 ar7Var, float f, ek1 ek1Var) {
        return c(ar7Var, f, ah.m, (fk1) ek1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(kq7 kq7Var, float f, h13 h13Var, fk1 fk1Var) {
        o88 o88Var;
        h13 h13Var2;
        if (fk1Var instanceof o88) {
            o88Var = (o88) fk1Var;
            int i = o88Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                o88Var.k0 = i - Integer.MIN_VALUE;
            } else {
                o88Var = new o88(this, fk1Var);
            }
        }
        Object objX0 = o88Var.i0;
        int i2 = o88Var.k0;
        if (i2 == 0) {
            x32.R(objX0);
            q88 q88Var = new q88(this, f, h13Var, kq7Var, null);
            o88Var.h0 = h13Var;
            o88Var.k0 = 1;
            objX0 = rr5.x0(this.d, q88Var, o88Var);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
            h13Var2 = h13Var;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h13Var2 = o88Var.h0;
            x32.R(objX0);
        }
        no noVar = (no) objX0;
        h13Var2.b(new Float(0.0f));
        return noVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(kq7 kq7Var, float f, h13 h13Var, fk1 fk1Var) {
        r88 r88Var;
        if (fk1Var instanceof r88) {
            r88Var = (r88) fk1Var;
            int i = r88Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                r88Var.j0 = i - Integer.MIN_VALUE;
            } else {
                r88Var = new r88(this, fk1Var);
            }
        }
        Object objB = r88Var.h0;
        int i2 = r88Var.j0;
        if (i2 == 0) {
            x32.R(objB);
            r88Var.j0 = 1;
            objB = b(kq7Var, f, h13Var, r88Var);
            Object obj = jm1.X;
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        no noVar = (no) objB;
        return new Float(noVar.a.floatValue() != 0.0f ? ((Number) noVar.b.a()).floatValue() : 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(kq7 kq7Var, float f, float f2, p88 p88Var, fk1 fk1Var) {
        s88 s88Var;
        if (fk1Var instanceof s88) {
            s88Var = (s88) fk1Var;
            int i = s88Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                s88Var.j0 = i - Integer.MIN_VALUE;
            } else {
                s88Var = new s88(this, fk1Var);
            }
        }
        s88 s88Var2 = s88Var;
        Object objQ = s88Var2.h0;
        int i2 = s88Var2.j0;
        byte b = 1;
        if (i2 == 0) {
            x32.R(objQ);
            if (Math.abs(f) == 0.0f || Math.abs(f2) == 0.0f) {
                return oz.e(f, f2, 28);
            }
            s88Var2.j0 = 1;
            jt1 jt1Var = this.b;
            objQ = (Math.abs(s55.u(jt1Var, f2)) >= Math.abs(f) ? new or1(jt1Var, b) : new tc7((Object) this.c, (byte) 19)).q(kq7Var, new Float(f), new Float(f2), p88Var, s88Var2);
            jm1 jm1Var = jm1.X;
            if (objQ == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objQ);
        }
        return ((no) objQ).b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t88)) {
            return false;
        }
        t88 t88Var = (t88) obj;
        return t88Var.c.equals(this.c) && tt3.o0(t88Var.b, this.b) && tt3.o0(t88Var.a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + ((this.b.hashCode() + (this.c.hashCode() * 31)) * 31);
    }
}
