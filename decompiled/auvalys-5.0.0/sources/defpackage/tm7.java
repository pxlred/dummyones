package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tm7 extends fk1 implements ks2 {
    public final ks2 h0;
    public final zl1 i0;
    public final int j0;
    public zl1 k0;
    public ek1 l0;

    public tm7(ks2 ks2Var, zl1 zl1Var) {
        super(gd1.Z, de2.X);
        this.h0 = ks2Var;
        this.i0 = zl1Var;
        this.j0 = ((Number) zl1Var.E(new i07((byte) 13), 0)).intValue();
    }

    @Override // defpackage.t90, defpackage.km1
    public final km1 e() {
        ek1 ek1Var = this.l0;
        if (ek1Var instanceof km1) {
            return (km1) ek1Var;
        }
        return null;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        try {
            Object objS = s(ek1Var, obj);
            return objS == jm1.X ? objS : dj9.a;
        } catch (Throwable th) {
            this.k0 = new c72(ek1Var.z(), th);
            throw th;
        }
    }

    @Override // defpackage.t90
    public final StackTraceElement p() {
        return null;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Throwable thA = ug7.a(obj);
        if (thA != null) {
            this.k0 = new c72(z(), thA);
        }
        ek1 ek1Var = this.l0;
        if (ek1Var != null) {
            ek1Var.u(obj);
        }
        return jm1.X;
    }

    public final Object s(ek1 ek1Var, Object obj) {
        zl1 zl1VarZ = ek1Var.z();
        y12.T(zl1VarZ);
        zl1 zl1Var = this.k0;
        if (zl1Var != zl1VarZ) {
            if (zl1Var instanceof c72) {
                throw new IllegalStateException(tp8.A("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((c72) zl1Var).Y + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) zl1VarZ.E(new gk5(this, (byte) 11), 0)).intValue() != this.j0) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.i0 + ",\n\t\tbut emission happened in " + zl1VarZ + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.k0 = zl1VarZ;
        }
        this.l0 = ek1Var;
        x13 x13Var = vm7.a;
        ks2 ks2Var = this.h0;
        ks2Var.getClass();
        Object objD = x13Var.d(ks2Var, obj, this);
        if (!tt3.o0(objD, jm1.X)) {
            this.l0 = null;
        }
        return objD;
    }

    @Override // defpackage.fk1, defpackage.ek1
    public final zl1 z() {
        zl1 zl1Var = this.k0;
        return zl1Var == null ? de2.X : zl1Var;
    }
}
