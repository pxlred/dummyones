package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hg2 extends vt8 implements v13 {
    public String i0;
    public um6 j0;
    public long k0;
    public byte l0;
    public /* synthetic */ Object m0;
    public final /* synthetic */ bq n0;
    public final /* synthetic */ String o0;
    public final /* synthetic */ long p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg2(bq bqVar, String str, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = bqVar;
        this.o0 = str;
        this.p0 = j;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((hg2) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        hg2 hg2Var = new hg2(this.n0, this.o0, this.p0, ek1Var);
        hg2Var.m0 = obj;
        return hg2Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        String str;
        long j;
        um6 um6VarF;
        Object objV;
        byte b = this.l0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                bq bqVar = this.n0;
                str = this.o0;
                j = this.p0;
                um6VarF = bqVar.a().F();
                zc8 zc8Var = new zc8(str, 478);
                this.m0 = null;
                this.i0 = str;
                this.j0 = um6VarF;
                this.k0 = j;
                this.l0 = (byte) 1;
                Object objV2 = sd0.V(this, new z66(um6VarF, zc8Var, (byte) 13), um6VarF.a, false, true);
                if (objV2 != jm1Var) {
                    objV2 = dj9Var;
                }
                if (objV2 == jm1Var) {
                }
            }
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                return dj9Var;
            }
            j = this.k0;
            um6VarF = this.j0;
            str = this.i0;
            x32.R(obj);
            this.m0 = null;
            this.i0 = null;
            this.j0 = null;
            this.l0 = (byte) 2;
            objV = sd0.V(this, new pj6(j, str, (byte) 1), um6VarF.a, false, true);
            if (objV != jm1Var) {
                objV = dj9Var;
            }
        } catch (Throwable unused) {
        }
        return objV == jm1Var ? jm1Var : dj9Var;
    }
}
