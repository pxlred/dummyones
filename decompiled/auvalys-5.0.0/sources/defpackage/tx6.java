package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tx6 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ tx6(q7 q7Var, long j, String str, boolean z) {
        this.h0 = q7Var;
        this.Z = j;
        this.i0 = str;
        this.Y = z;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        Object obj2 = this.i0;
        Object obj3 = this.h0;
        boolean z = this.Y;
        switch (b) {
            case 0:
                String str = (String) obj2;
                q7 q7Var = (q7) obj;
                q7Var.getClass();
                if (!tt3.o0(q7Var.a, ((q7) obj3).a)) {
                    return q7Var;
                }
                return q7.a(q7Var, null, null, null, 0L, false, 0L, 0L, null, null, null, 0L, 0L, 0L, this.Z, str, Boolean.valueOf(z), 16383);
            default:
                a86 a86Var = (a86) obj3;
                ej4 ej4Var = (ej4) obj2;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                if (z) {
                    float fA = v62.A((a86Var.h() - n92Var.D0(8.0f)) / n92Var.D0(44.0f), 0.0f, 1.0f);
                    if (fA > 0.0f) {
                        n92.T0(n92Var, ej4Var, 0L, 0L, fA, null, 0, 118);
                    }
                } else {
                    n92.I0(n92Var, this.Z, 0L, 0L, 0.0f, null, 0, 126);
                }
                return dj9.a;
        }
    }

    public /* synthetic */ tx6(boolean z, long j, a86 a86Var, ej4 ej4Var) {
        this.Y = z;
        this.Z = j;
        this.h0 = a86Var;
        this.i0 = ej4Var;
    }
}
