package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pg4 extends vt8 implements y13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ List j0;
    public /* synthetic */ List k0;
    public /* synthetic */ boolean l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pg4(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = 4;
        List list = (List) obj;
        List list2 = (List) obj2;
        Boolean bool = (Boolean) obj3;
        switch (b) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                pg4 pg4Var = new pg4(i, (ek1) obj4, (byte) 0);
                pg4Var.j0 = list;
                pg4Var.k0 = list2;
                pg4Var.l0 = zBooleanValue;
                return pg4Var.q(dj9Var);
            default:
                boolean zBooleanValue2 = bool.booleanValue();
                pg4 pg4Var2 = new pg4(i, (ek1) obj4, (byte) 1);
                pg4Var2.j0 = list;
                pg4Var2.k0 = list2;
                pg4Var2.l0 = zBooleanValue2;
                return pg4Var2.q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                List list = this.j0;
                List<lm6> list2 = this.k0;
                boolean z = this.l0;
                x32.R(obj);
                int iG0 = r65.g0(j81.r0(list2, 10));
                if (iG0 < 16) {
                    iG0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
                for (lm6 lm6Var : list2) {
                    linkedHashMap.put(lm6Var.a, new Integer(lm6Var.b));
                }
                List<fk6> listN = i52.N(list, z);
                ArrayList arrayList = new ArrayList(j81.r0(listN, 10));
                for (fk6 fk6Var : listN) {
                    Integer num = (Integer) linkedHashMap.get(fk6Var.a);
                    arrayList.add(new gk6(fk6Var, (num == null && (num = fk6Var.k) == null) ? 0 : num.intValue()));
                }
                return arrayList;
            default:
                List list3 = this.j0;
                List list4 = this.k0;
                boolean z2 = this.l0;
                x32.R(obj);
                return new hg9(list3, list4, Boolean.valueOf(z2));
        }
    }
}
