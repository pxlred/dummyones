package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sg4 extends vt8 implements a23 {
    public /* synthetic */ ym6 i0;
    public /* synthetic */ List j0;
    public /* synthetic */ List k0;
    public /* synthetic */ hg9 l0;
    public /* synthetic */ hg9 m0;

    public sg4(ek1 ek1Var) {
        super(6, ek1Var);
    }

    @Override // defpackage.a23
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        sg4 sg4Var = new sg4((ek1) serializable);
        sg4Var.i0 = (ym6) obj;
        sg4Var.j0 = (List) obj2;
        sg4Var.k0 = (List) obj3;
        sg4Var.l0 = (hg9) obj4;
        sg4Var.m0 = (hg9) obj5;
        return sg4Var.q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        ym6 ym6Var = this.i0;
        List list = this.j0;
        List list2 = this.k0;
        hg9 hg9Var = this.l0;
        hg9 hg9Var2 = this.m0;
        x32.R(obj);
        List list3 = (List) hg9Var.X;
        List list4 = (List) hg9Var.Y;
        boolean zBooleanValue = ((Boolean) hg9Var.Z).booleanValue();
        jd8 jd8Var = (jd8) hg9Var2.X;
        boolean zBooleanValue2 = ((Boolean) hg9Var2.Y).booleanValue();
        List<m62> list5 = (List) hg9Var2.Z;
        int iG0 = r65.g0(j81.r0(list5, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
        for (m62 m62Var : list5) {
            String str = m62Var.a;
            Long l = m62Var.h;
            linkedHashMap.put(str, new Long(l != null ? l.longValue() : m62Var.f));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list3) {
            xb8 xb8Var = (xb8) obj2;
            if (xb8Var.s && (!zBooleanValue || !xb8Var.i)) {
                arrayList.add(obj2);
            }
        }
        return new gg4(ym6Var, list, list2, dt1.l0(arrayList, jd8Var, zBooleanValue2, false, new b81(linkedHashMap, (byte) 1)), list4.size());
    }
}
