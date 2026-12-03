package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yy4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ aj0 Y;
    public final /* synthetic */ pj8 Z;

    public /* synthetic */ yy4(aj0 aj0Var, pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = aj0Var;
        this.Z = pj8Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        pj8 pj8Var = this.Z;
        aj0 aj0Var = this.Y;
        switch (b) {
            case 0:
                e42 e42Var = (e42) obj;
                e42Var.getClass();
                e42 e42Var2 = e42.Y;
                if (e42Var == e42Var2 && ((e42) pj8Var.getValue()) != e42Var2) {
                    aj0Var.c1(cz4.b, gi3.Y);
                }
                aj0Var.c1(cz4.a, e42Var);
                break;
            default:
                ye9 ye9Var = (ye9) obj;
                ye9Var.getClass();
                du6 du6Var = ff9.a;
                String str = ye9Var.X;
                aj0Var.c1(du6Var, str);
                List listR0 = rp8.r0((String) pj8Var.getValue(), new char[]{'\n'});
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listR0) {
                    String str2 = (String) obj2;
                    if (!rp8.e0(str2) && !zp8.N(str2, str.concat("="), false)) {
                        arrayList.add(obj2);
                    }
                }
                du6 du6Var2 = ff9.c;
                String str3 = (String) i81.L0(ye9Var.h0);
                if (str3 == null) {
                    str3 = "";
                }
                aj0Var.c1(du6Var2, i81.Q0(i81.a1(str + "=" + str3, arrayList), "\n", null, null, null, 62));
                break;
        }
        return dj9Var;
    }
}
