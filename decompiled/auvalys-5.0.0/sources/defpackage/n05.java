package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n05 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ u45 Y;
    public final /* synthetic */ v05 Z;

    public /* synthetic */ n05(v05 v05Var, u45 u45Var) {
        this.X = (byte) 2;
        this.Z = v05Var;
        this.Y = u45Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        u45 u45Var = this.Y;
        v05 v05Var = this.Z;
        switch (b) {
            case 0:
                ((k42) obj).getClass();
                p05 p05Var = new p05((byte) 0, v05Var, u45Var);
                u45Var.h = p05Var;
                v05Var.Y = System.nanoTime() + 400000000;
                break;
            case 1:
                float fFloatValue = ((Float) obj).floatValue();
                long j = u45Var.d;
                float fE = v05Var.o.e(j);
                v05Var.k(true);
                gq7 gq7Var = v05Var.o;
                float f = fE - fFloatValue;
                float fH = v05Var.h();
                float fG = v05Var.g();
                float fH2 = v05Var.h();
                if (fG < fH2) {
                    fG = fH2;
                }
                gq7Var.g = Float.valueOf(v62.A(f, fH, fG));
                gq7Var.h = j;
                u45Var.a(System.nanoTime());
                break;
            default:
                po poVar = (po) obj;
                float fFloatValue2 = ((Number) poVar.e.getValue()).floatValue();
                float fH3 = v05Var.h();
                float fG2 = v05Var.g();
                float fH4 = v05Var.h();
                if (fG2 < fH4) {
                    fG2 = fH4;
                }
                float fA = v62.A(fFloatValue2, fH3, fG2);
                gq7 gq7Var2 = v05Var.o;
                long jNanoTime = System.nanoTime();
                gq7Var2.g = Float.valueOf(fA);
                gq7Var2.h = jNanoTime;
                u45Var.a(System.nanoTime());
                if (fA != ((Number) poVar.e.getValue()).floatValue()) {
                    poVar.a();
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ n05(byte b, v05 v05Var, u45 u45Var) {
        this.X = b;
        this.Y = u45Var;
        this.Z = v05Var;
    }
}
