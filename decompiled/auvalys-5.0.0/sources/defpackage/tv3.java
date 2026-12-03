package defpackage;

import android.graphics.PathMeasure;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tv3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ um Z;

    public /* synthetic */ tv3(long j, um umVar, byte b) {
        this.X = b;
        this.Y = j;
        this.Z = umVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        um umVar = this.Z;
        switch (b) {
            case 0:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fFloatValue = ((Number) umVar.e()).floatValue();
                if (fFloatValue > 0.0f) {
                    n92.I0(n92Var, this.Y, 0L, 0L, fFloatValue, null, 0, 118);
                    break;
                }
                break;
            case 1:
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                break;
            case 2:
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                n92.X0(n92Var2, this.Y, ((Number) umVar.e()).floatValue() * (f68.b(n92Var2.b()) / 2.0f), 0L, 0.0f, null, 0, 124);
                break;
            default:
                n92 n92Var3 = (n92) obj;
                n92Var3.getClass();
                sj sjVarA = vj.a();
                sjVarA.h(Float.intBitsToFloat((int) (n92Var3.b() >> 32)) * 0.16f, Float.intBitsToFloat((int) (n92Var3.b() & 4294967295L)) * 0.54f);
                sjVarA.g(Float.intBitsToFloat((int) (n92Var3.b() >> 32)) * 0.4f, Float.intBitsToFloat((int) (n92Var3.b() & 4294967295L)) * 0.76f);
                sjVarA.g(Float.intBitsToFloat((int) (n92Var3.b() >> 32)) * 0.84f, Float.intBitsToFloat((int) (n92Var3.b() & 4294967295L)) * 0.26f);
                PathMeasure pathMeasure = new PathMeasure();
                pathMeasure.setPath(sjVarA.a, false);
                sj sjVarA2 = vj.a();
                pathMeasure.getSegment(0.0f, ((Number) umVar.e()).floatValue() * pathMeasure.getLength(), sjVarA2.a, true);
                n92.d1(n92Var3, sjVarA2, this.Y, 0.0f, new bq8(n92Var3.D0(4.0f), 0.0f, 1, 1, null, 18), 52);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ tv3(um umVar, long j, byte b) {
        this.X = b;
        this.Z = umVar;
        this.Y = j;
    }
}
