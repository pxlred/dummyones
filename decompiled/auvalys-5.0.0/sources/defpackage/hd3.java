package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hd3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ byte Y;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hd3(int i, byte b) {
        this.X = b;
        this.Y = i;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        aj0 aj0Var;
        byte b = this.X;
        byte b2 = this.Y;
        switch (b) {
            case 0:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0("SELECT songId FROM play_event GROUP BY songId ORDER BY MAX(startedAt) DESC LIMIT ?");
                try {
                    rm7VarZ0.g(1, b2);
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(rm7VarZ0.X(0));
                    }
                    return arrayList;
                } finally {
                    rm7VarZ0.close();
                }
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                e86 e86Var = hb6.a;
                du6 du6Var = (du6) lb6.c.get(b2);
                du6Var.getClass();
                bq bqVar = hb6.d;
                if (bqVar != null && (aj0Var = bqVar.e) != null) {
                    aj0Var.c1(du6Var, bool);
                }
                return dj9.a;
        }
    }
}
