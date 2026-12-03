package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dr7 extends vt8 implements v13 {
    public long i0;
    public byte j0;
    public /* synthetic */ long k0;
    public final /* synthetic */ er7 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr7(er7 er7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = er7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        long j = ((gp9) obj).a;
        dr7 dr7Var = new dr7(this.l0, (ek1) obj2);
        dr7Var.k0 = j;
        return dr7Var.q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        dr7 dr7Var = new dr7(this.l0, ek1Var);
        dr7Var.k0 = ((gp9) obj).a;
        return dr7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        long j;
        long j2;
        long j3;
        long j4;
        byte b = this.j0;
        er7 er7Var = this.l0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            j = this.k0;
            ju5 ju5Var = er7Var.f;
            this.k0 = j;
            this.j0 = (byte) 1;
            obj = ju5Var.b(j, this);
            if (obj != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4 = this.i0;
                j3 = this.k0;
                x32.R(obj);
                return new gp9(gp9.d(j3, gp9.d(j4, ((gp9) obj).a)));
            }
            j2 = this.i0;
            j = this.k0;
            x32.R(obj);
            long j5 = ((gp9) obj).a;
            ju5 ju5Var2 = er7Var.f;
            long jD = gp9.d(j2, j5);
            this.k0 = j;
            this.i0 = j5;
            this.j0 = (byte) 3;
            obj = ju5Var2.a(jD, j5, this);
            if (obj != jm1Var) {
                j3 = j;
                j4 = j5;
                return new gp9(gp9.d(j3, gp9.d(j4, ((gp9) obj).a)));
            }
            return jm1Var;
        }
        j = this.k0;
        x32.R(obj);
        long jD2 = gp9.d(j, ((gp9) obj).a);
        this.k0 = j;
        this.i0 = jD2;
        this.j0 = (byte) 2;
        obj = er7Var.a(jD2, this);
        if (obj != jm1Var) {
            j2 = jD2;
            long j52 = ((gp9) obj).a;
            ju5 ju5Var22 = er7Var.f;
            long jD3 = gp9.d(j2, j52);
            this.k0 = j;
            this.i0 = j52;
            this.j0 = (byte) 3;
            obj = ju5Var22.a(jD3, j52, this);
            if (obj != jm1Var) {
            }
        }
        return jm1Var;
    }
}
