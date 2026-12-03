package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c12 {
    public final um a;
    public final um b;
    public final um c;
    public z02 d;

    public c12(z02 z02Var) {
        z02Var.getClass();
        this.a = rr5.a(z02Var.a);
        this.b = rr5.a(z02Var.b);
        this.c = rr5.a(z02Var.c);
        this.d = z02Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(z02 z02Var, v05 v05Var, fk1 fk1Var) {
        a12 a12Var;
        if (fk1Var instanceof a12) {
            a12Var = (a12) fk1Var;
            int i = a12Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                a12Var.k0 = i - Integer.MIN_VALUE;
            } else {
                a12Var = new a12(this, fk1Var);
            }
        }
        Object obj = a12Var.i0;
        int i2 = a12Var.k0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            if (!tt3.o0(z02Var, this.d)) {
                this.d = z02Var;
                if (!v05Var.b.j || System.nanoTime() < v05Var.Y) {
                    Float f = new Float(z02Var.a);
                    a12Var.h0 = z02Var;
                    a12Var.k0 = 1;
                    if (this.a.g(a12Var, f) != jm1Var) {
                    }
                } else {
                    as asVar = new as(this, z02Var, ek1Var, (byte) 11);
                    a12Var.h0 = null;
                    a12Var.k0 = 4;
                    if (r55.G(asVar, a12Var) == jm1Var) {
                    }
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                z02Var = a12Var.h0;
                x32.R(obj);
                Float f2 = new Float(z02Var.c);
                a12Var.h0 = null;
                a12Var.k0 = 3;
                return this.c.g(a12Var, f2) != jm1Var ? jm1Var : dj9Var;
            }
            if (i2 == 3) {
                x32.R(obj);
                return dj9Var;
            }
            if (i2 == 4) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z02Var = a12Var.h0;
        x32.R(obj);
        Float f3 = new Float(z02Var.b);
        a12Var.h0 = z02Var;
        a12Var.k0 = 2;
        if (this.b.g(a12Var, f3) != jm1Var) {
            Float f22 = new Float(z02Var.c);
            a12Var.h0 = null;
            a12Var.k0 = 3;
            if (this.c.g(a12Var, f22) != jm1Var) {
            }
        }
    }
}
