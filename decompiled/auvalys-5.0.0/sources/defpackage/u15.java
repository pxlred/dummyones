package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u15 {
    public static final li8 p = new li8(1.0f, 260.0f, Float.valueOf(0.001f));
    public float c;
    public x64 d;
    public x64 e;
    public x64 f;
    public qc7 g;
    public qc7 h;
    public float i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public int n;
    public final e86 a = n62.N(Boolean.FALSE);
    public final um b = rr5.a(0.0f);
    public final a86 o = new a86(0.0f);

    public final boolean a() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fk1 fk1Var) {
        r15 r15Var;
        if (fk1Var instanceof r15) {
            r15Var = (r15) fk1Var;
            int i = r15Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                r15Var.j0 = i - Integer.MIN_VALUE;
            } else {
                r15Var = new r15(this, fk1Var);
            }
        }
        Object obj = r15Var.h0;
        int i2 = r15Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            this.a.setValue(Boolean.FALSE);
            Float f = new Float(0.0f);
            r15Var.j0 = 1;
            Object objG = this.b.g(r15Var, f);
            jm1 jm1Var = jm1.X;
            if (objG == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        this.k = false;
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ej6 ej6Var, boolean z, fk1 fk1Var) {
        s15 s15Var;
        qc7 qc7Var;
        Object tg7Var;
        if (fk1Var instanceof s15) {
            s15Var = (s15) fk1Var;
            int i = s15Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                s15Var.j0 = i - Integer.MIN_VALUE;
            } else {
                s15Var = new s15(this, fk1Var);
            }
        }
        Object obj = s15Var.h0;
        int i2 = s15Var.j0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            float fFloatValue = ((Number) this.b.e()).floatValue();
            byte b = 0;
            if (fFloatValue <= 1.0E-4f || fFloatValue >= 0.9999f) {
                this.m = true;
                x64 x64Var = ej6Var.k;
                by1 by1Var = ej6Var.l;
                x64 x64Var2 = by1Var != null ? (x64) by1Var.a() : null;
                if (x64Var == null || x64Var2 == null || !x64Var.N() || !x64Var2.N()) {
                    qc7Var = null;
                    this.h = qc7Var;
                    this.i = ej6Var.n;
                    this.j = ej6Var.o;
                    this.k = (this.l || ej6Var.q == null || qc7Var == null || qc7Var.c - qc7Var.a <= 1.0f || qc7Var.d - qc7Var.b <= 1.0f) ? false : true;
                } else {
                    try {
                        tg7Var = x64Var.k0(x64Var2, false);
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    if (tg7Var instanceof tg7) {
                        tg7Var = null;
                    }
                    qc7 qc7Var2 = (qc7) tg7Var;
                    if (qc7Var2 != null) {
                        float f = -ej6Var.m;
                        qc7Var = new qc7(qc7Var2.a - f, qc7Var2.b - f, qc7Var2.c + f, qc7Var2.d + f);
                    }
                    this.h = qc7Var;
                    this.i = ej6Var.n;
                    this.j = ej6Var.o;
                    if (this.l) {
                        this.k = (this.l || ej6Var.q == null || qc7Var == null || qc7Var.c - qc7Var.a <= 1.0f || qc7Var.d - qc7Var.b <= 1.0f) ? false : true;
                    }
                }
            }
            t15 t15Var = new t15(this, z, ek1Var, b);
            s15Var.j0 = 1;
            Object objU = k02.u(s15Var, t15Var);
            jm1 jm1Var = jm1.X;
            if (objU == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    public final void d() {
        this.a.setValue(Boolean.valueOf(!a()));
        if (a()) {
            e86 e86Var = w05.a;
            w05.e.setValue(Boolean.TRUE);
        }
    }
}
