package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xe3 {
    public int a;
    public float b;
    public final Object c;

    public xe3(a79 a79Var) {
        this.c = a79Var;
        this.a = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float a(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        a79 a79Var = (a79) this.c;
        int i2 = 1;
        if (z) {
            int iA = k02.A(a79Var.f, i, z);
            z4 = i == a79Var.f.getLineStart(iA) || i == a79Var.e(iA);
        }
        int i3 = i * 4;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.a == i4) {
            return this.b;
        }
        float fI = z3 ? a79Var.i(i, z) : a79Var.j(i, z);
        if (z2) {
            this.a = i4;
            this.b = fI;
        }
        return fI;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(float f, fk1 fk1Var) {
        de7 de7Var;
        if (fk1Var instanceof de7) {
            de7Var = (de7) fk1Var;
            int i = de7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                de7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                de7Var = new de7(this, fk1Var);
            }
        }
        Object objL = de7Var.h0;
        int i2 = de7Var.j0;
        if (i2 == 0) {
            x32.R(objL);
            ze1 ze1Var = (ze1) this.c;
            Float f2 = new Float(f);
            de7Var.j0 = 1;
            objL = ze1Var.l(f2, de7Var);
            jm1 jm1Var = jm1.X;
            if (objL == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objL);
        }
        this.b += ((Number) objL).floatValue();
        return dj9.a;
    }

    public xe3(int i, ze1 ze1Var) {
        this.a = i;
        this.c = ze1Var;
    }
}
