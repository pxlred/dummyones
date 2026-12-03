package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mm4 implements h13 {
    public final /* synthetic */ p08 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long h0;
    public final /* synthetic */ mx0 i0;
    public final /* synthetic */ String j0;
    public final /* synthetic */ long k0;

    public /* synthetic */ mm4(p08 p08Var, boolean z, long j, long j2, mx0 mx0Var, String str, long j3) {
        this.X = p08Var;
        this.Y = z;
        this.Z = j;
        this.h0 = j2;
        this.i0 = mx0Var;
        this.j0 = str;
        this.k0 = j3;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        ni0 ni0Var = (ni0) obj;
        ni0Var.getClass();
        final m52 m52VarA = this.X.a(ni0Var.X.b(), ni0Var.X.getLayoutDirection(), ni0Var);
        final bq8 bq8Var = new bq8(ni0Var.a() * 1.0f, 0.0f, 0, 0, null, 30);
        final ej4 ej4VarG = this.Y ? n69.G(new g76[]{new g76(Float.valueOf(0.0f), new p81(p81.c(-4294967296L, 0.13f))), new g76(Float.valueOf(0.45f), new p81(p81.c(-4294967296L, 0.02f))), new g76(Float.valueOf(1.0f), new p81(0L))}, 0.0f, Float.intBitsToFloat((int) (ni0Var.X.b() & 4294967295L)), 10) : null;
        final long j = this.Z;
        final long j2 = this.h0;
        final mx0 mx0Var = this.i0;
        final String str = this.j0;
        final long j3 = this.k0;
        return ni0Var.d(new h13() { // from class: nm4
            @Override // defpackage.h13
            public final Object b(Object obj2) {
                n92 n92Var = (n92) obj2;
                n92Var.getClass();
                m52 m52Var = m52VarA;
                v62.M(n92Var, m52Var, j, null, 60);
                long j4 = j2;
                float fD = p81.d(j4);
                bq8 bq8Var2 = bq8Var;
                if (fD > 0.0f) {
                    v62.M(n92Var, m52Var, j4, bq8Var2, 52);
                }
                nf0 nf0Var = ej4VarG;
                if (nf0Var != null) {
                    v62.L(n92Var, m52Var, nf0Var, 0.0f, bq8Var2, 52);
                }
                mx0 mx0Var2 = mx0Var;
                if (mx0Var2 != null && tt3.o0((String) mx0Var2.d.getValue(), str)) {
                    float fFloatValue = ((Number) mx0Var2.e.e()).floatValue();
                    if (fFloatValue > 0.0f) {
                        long j5 = j3;
                        v62.M(n92Var, m52Var, p81.c(j5, p81.d(j5) * fFloatValue), null, 60);
                    }
                }
                return dj9.a;
            }
        });
    }
}
