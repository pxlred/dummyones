package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ol implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ ol(long j, c86 c86Var) {
        this.X = (byte) 1;
        this.Y = j;
        this.Z = c86Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        long j = this.Y;
        Object obj = this.Z;
        switch (b) {
            case 0:
                return ((b08) ((nf0) obj)).b(j);
            case 1:
                return Float.valueOf(j > 0 ? ((Number) ((pj8) obj).getValue()).longValue() / j : 0.0f);
            default:
                aj0 aj0Var = (aj0) obj;
                du6 du6Var = cz4.h;
                List list = fa1.a;
                aj0Var.c1(du6Var, Integer.valueOf(k75.v0(j)));
                aj0Var.c1(cz4.g, x81.Z);
                return dj9.a;
        }
    }

    public /* synthetic */ ol(byte b, long j, Object obj) {
        this.X = b;
        this.Z = obj;
        this.Y = j;
    }
}
