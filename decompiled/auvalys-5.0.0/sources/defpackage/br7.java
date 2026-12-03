package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class br7 extends vt8 implements v13 {
    public er7 i0;
    public zc7 j0;
    public long k0;
    public boolean l0;
    public /* synthetic */ Object m0;
    public final /* synthetic */ er7 n0;
    public final /* synthetic */ zc7 o0;
    public final /* synthetic */ long p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br7(er7 er7Var, zc7 zc7Var, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = er7Var;
        this.o0 = zc7Var;
        this.p0 = j;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((br7) o((ek1) obj2, (cr7) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        br7 br7Var = new br7(this.n0, this.o0, this.p0, ek1Var);
        br7Var.m0 = obj;
        return br7Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        er7 er7Var;
        zc7 zc7Var;
        er7 er7Var2;
        long j;
        boolean z = this.l0;
        q26 q26Var = q26.Y;
        if (!z) {
            x32.R(obj);
            cr7 cr7Var = (cr7) this.m0;
            er7Var = this.n0;
            ar7 ar7Var = new ar7(er7Var, cr7Var);
            tr2 tr2Var = er7Var.c;
            zc7 zc7Var2 = this.o0;
            long j2 = zc7Var2.X;
            q26 q26Var2 = er7Var.d;
            long j3 = this.p0;
            float fE = er7Var.e(q26Var2 == q26Var ? gp9.b(j3) : gp9.c(j3));
            this.m0 = er7Var;
            this.i0 = er7Var;
            this.j0 = zc7Var2;
            this.k0 = j2;
            this.l0 = true;
            obj = tr2Var.a(ar7Var, fE, this);
            jm1 jm1Var = jm1.X;
            if (obj == jm1Var) {
                return jm1Var;
            }
            zc7Var = zc7Var2;
            er7Var2 = er7Var;
            j = j2;
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.k0;
            zc7Var = this.j0;
            er7Var = this.i0;
            er7Var2 = (er7) this.m0;
            x32.R(obj);
        }
        float fE2 = er7Var2.e(((Number) obj).floatValue());
        zc7Var.X = er7Var.d == q26Var ? gp9.a(j, fE2, 0.0f, 2) : gp9.a(j, 0.0f, fE2, 1);
        return dj9.a;
    }
}
