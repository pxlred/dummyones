package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zh2 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ gh2 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ zh2(gh2 gh2Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = gh2Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        Object value;
        yg2 yg2Var;
        ArrayList arrayList;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        gh2 gh2Var = this.Y;
        switch (b) {
            case 0:
                p34 p34Var = kh2.a;
                String str = gh2Var.a;
                str.getClass();
                sj8 sj8Var = kh2.c;
                og2 og2Var = ((yg2) sj8Var.getValue()).b;
                mg2 mg2Var = og2Var instanceof mg2 ? (mg2) og2Var : null;
                boolean zO0 = tt3.o0(mg2Var != null ? mg2Var.a : null, str);
                do {
                    value = sj8Var.getValue();
                    yg2Var = (yg2) value;
                    List list = yg2Var.d;
                    arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (!tt3.o0(((gh2) obj).a, str)) {
                            arrayList.add(obj);
                        }
                    }
                } while (!sj8Var.l(value, yg2.a(yg2Var, null, zO0 ? ng2.INSTANCE : yg2Var.b, null, arrayList, 5)));
                if (zO0) {
                    sj8 sj8Var2 = kh2.i;
                    Boolean bool = Boolean.FALSE;
                    sj8Var2.getClass();
                    sj8Var2.n(null, bool);
                    aj0 aj0Var = kh2.e;
                    if (aj0Var != null) {
                        aj0Var.c1(xd8.h, bool);
                    }
                }
                kh2.f(0L);
                zq5Var.setValue(null);
                break;
            default:
                zq5Var.setValue(gh2Var);
                break;
        }
        return dj9Var;
    }
}
