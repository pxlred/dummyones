package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kf6 extends vt8 implements v13 {
    public mf6 i0;
    public fc5 j0;
    public long k0;
    public long l0;
    public byte m0;
    public /* synthetic */ Object n0;
    public final /* synthetic */ mf6 o0;
    public final /* synthetic */ fc5 p0;
    public final /* synthetic */ long q0;
    public final /* synthetic */ long r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf6(mf6 mf6Var, fc5 fc5Var, long j, long j2, ek1 ek1Var) {
        super(2, ek1Var);
        this.o0 = mf6Var;
        this.p0 = fc5Var;
        this.q0 = j;
        this.r0 = j2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((kf6) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        kf6 kf6Var = new kf6(this.o0, this.p0, this.q0, this.r0, ek1Var);
        kf6Var.n0 = obj;
        return kf6Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        fc5 fc5Var;
        long j;
        mf6 mf6Var;
        long j2;
        Object objV;
        byte b = this.m0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                mf6 mf6Var2 = this.o0;
                fc5Var = this.p0;
                long j3 = this.q0;
                long j4 = this.r0;
                ua3 ua3VarR = mf6Var2.b.a().r();
                String str = fc5Var.a;
                str.getClass();
                ef6 ef6Var = new ef6(0L, j3, j4, str);
                j = j4;
                this.n0 = null;
                this.i0 = mf6Var2;
                this.j0 = fc5Var;
                this.k0 = j3;
                this.l0 = j;
                this.m0 = (byte) 1;
                if (sd0.V(this, new jr2(ua3VarR, ef6Var, (byte) 13), ua3VarR.a, false, true) != jm1Var) {
                    mf6Var = mf6Var2;
                    j2 = j3;
                }
            } else {
                if (b != 1) {
                    if (b != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    return dj9Var;
                }
                long j5 = this.l0;
                long j6 = this.k0;
                fc5Var = this.j0;
                mf6 mf6Var3 = this.i0;
                x32.R(obj);
                mf6Var = mf6Var3;
                j2 = j6;
                j = j5;
            }
            vb8 vb8VarA = mf6Var.b.a().A();
            String str2 = fc5Var.a;
            str2.getClass();
            this.n0 = null;
            this.i0 = null;
            this.j0 = null;
            this.m0 = (byte) 2;
            objV = sd0.V(this, new e51(j, j2, str2, (byte) 2), vb8VarA.a, false, true);
            if (objV != jm1Var) {
                objV = dj9Var;
            }
        } catch (Throwable unused) {
        }
        return objV == jm1Var ? jm1Var : dj9Var;
    }
}
