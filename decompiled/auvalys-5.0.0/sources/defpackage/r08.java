package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r08 implements p08 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r08(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    @Override // defpackage.p08
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m52 a(long j, y64 y64Var, r02 r02Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y64Var.getClass();
                r02Var.getClass();
                s08 s08Var = (s08) obj;
                p08 p08Var = (p08) ((f13) s08Var.c).a();
                if (!tt3.o0((p08) s08Var.d, p08Var)) {
                    s08Var.d = p08Var;
                    s08Var.e = null;
                }
                if (((m52) s08Var.e) != null && f68.a(s08Var.b, j) && s08Var.a == y64Var) {
                    Float f = (Float) s08Var.f;
                    float fA = r02Var.a();
                    if (f == null || f.floatValue() != fA) {
                    }
                } else {
                    s08Var.b = j;
                    s08Var.a = y64Var;
                    s08Var.f = Float.valueOf(r02Var.a());
                    s08Var.e = p08Var.a(j, y64Var, r02Var);
                }
                m52 m52Var = (m52) s08Var.e;
                m52Var.getClass();
                return m52Var;
            default:
                return new t26((sj) obj);
        }
    }
}
