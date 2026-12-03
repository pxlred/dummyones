package defpackage;

import java.text.Collator;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qg4 extends vt8 implements z13 {
    public /* synthetic */ List i0;
    public /* synthetic */ km6 j0;
    public /* synthetic */ boolean k0;
    public /* synthetic */ String l0;

    @Override // defpackage.z13
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        qg4 qg4Var = new qg4(5, (ek1) obj5);
        qg4Var.i0 = (List) obj;
        qg4Var.j0 = (km6) obj2;
        qg4Var.k0 = zBooleanValue;
        qg4Var.l0 = (String) obj4;
        return qg4Var.q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        List list = this.i0;
        km6 km6Var = this.j0;
        boolean z = this.k0;
        String str = this.l0;
        x32.R(obj);
        String strA = j39.a(str);
        if (str.length() != 0) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                Collator collator = j39.a;
                if (j39.b(((gk6) obj2).a.b, strA)) {
                    arrayList.add(obj2);
                }
            }
            list = arrayList;
        }
        return new fg4(i52.X(list, km6Var, z), str);
    }
}
