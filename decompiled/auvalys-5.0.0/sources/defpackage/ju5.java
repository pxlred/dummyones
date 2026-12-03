package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ju5 {
    public nu5 a;
    public nu5 b;
    public f13 c = new il1(this, 27);
    public im1 d;

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        if (r0 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006b, code lost:
    
        if (r0 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, long j2, fk1 fk1Var) {
        hu5 hu5Var;
        long j3;
        if (fk1Var instanceof hu5) {
            hu5Var = (hu5) fk1Var;
            int i = hu5Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hu5Var.j0 = i - Integer.MIN_VALUE;
            } else {
                hu5Var = new hu5(this, fk1Var);
            }
        }
        hu5 hu5Var2 = hu5Var;
        Object objY0 = hu5Var2.h0;
        int i2 = hu5Var2.j0;
        if (i2 == 0) {
            x32.R(objY0);
            nu5 nu5Var = this.a;
            nu5 nu5VarS1 = nu5Var != null ? nu5Var.s1() : null;
            j3 = 0;
            jm1 jm1Var = jm1.X;
            if (nu5VarS1 == null) {
                nu5 nu5Var2 = this.b;
                if (nu5Var2 != null) {
                    hu5Var2.j0 = 1;
                    objY0 = nu5Var2.Y0(j, j2, hu5Var2);
                }
            } else {
                nu5 nu5Var3 = this.a;
                nu5 nu5VarS12 = nu5Var3 != null ? nu5Var3.s1() : null;
                if (nu5VarS12 != null) {
                    hu5Var2.j0 = 2;
                    objY0 = nu5VarS12.Y0(j, j2, hu5Var2);
                }
            }
        } else if (i2 == 1) {
            x32.R(objY0);
            j3 = ((gp9) objY0).a;
        } else {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objY0);
            j3 = ((gp9) objY0).a;
        }
        return new gp9(j3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, fk1 fk1Var) {
        iu5 iu5Var;
        long j2;
        if (fk1Var instanceof iu5) {
            iu5Var = (iu5) fk1Var;
            int i = iu5Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                iu5Var.j0 = i - Integer.MIN_VALUE;
            } else {
                iu5Var = new iu5(this, fk1Var);
            }
        }
        Object objX = iu5Var.h0;
        int i2 = iu5Var.j0;
        if (i2 == 0) {
            x32.R(objX);
            nu5 nu5Var = this.a;
            nu5 nu5VarS1 = nu5Var != null ? nu5Var.s1() : null;
            if (nu5VarS1 == null) {
                j2 = 0;
                return new gp9(j2);
            }
            iu5Var.j0 = 1;
            objX = nu5VarS1.X(j, iu5Var);
            jm1 jm1Var = jm1.X;
            if (objX == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objX);
        }
        j2 = ((gp9) objX).a;
        return new gp9(j2);
    }

    public final im1 c() {
        im1 im1Var = (im1) this.c.a();
        return im1Var == null ? pu5.b : im1Var;
    }
}
