package defpackage;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tg4 extends vt8 implements z13 {
    public /* synthetic */ List i0;
    public /* synthetic */ g76 j0;
    public /* synthetic */ g76 k0;
    public /* synthetic */ String l0;
    public final /* synthetic */ zb8 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg4(zb8 zb8Var, ek1 ek1Var) {
        super(5, ek1Var);
        this.m0 = zb8Var;
    }

    @Override // defpackage.z13
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        tg4 tg4Var = new tg4(this.m0, (ek1) obj5);
        tg4Var.i0 = (List) obj;
        tg4Var.j0 = (g76) obj2;
        tg4Var.k0 = (g76) obj3;
        tg4Var.l0 = (String) obj4;
        return tg4Var.q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        List<g76> list = this.i0;
        g76 g76Var = this.j0;
        g76 g76Var2 = this.k0;
        String str = this.l0;
        x32.R(obj);
        jd8 jd8Var = (jd8) g76Var.X;
        boolean zBooleanValue = ((Boolean) g76Var.Y).booleanValue();
        boolean zBooleanValue2 = ((Boolean) g76Var2.X).booleanValue();
        boolean zBooleanValue3 = ((Boolean) g76Var2.Y).booleanValue();
        int iG0 = r65.g0(j81.r0(list, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
        for (g76 g76Var3 : list) {
            linkedHashMap.put(((xb8) g76Var3.X).a, (Long) g76Var3.Y);
        }
        String strA = j39.a(str);
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((xb8) ((g76) it.next()).X);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            xb8 xb8Var = (xb8) obj2;
            if (!zBooleanValue2 || !xb8Var.i) {
                if (!zBooleanValue3 || !xb8Var.j) {
                    if (str.length() != 0) {
                        Collator collator = j39.a;
                        if (j39.b(xb8Var.b, strA) || j39.b(xb8Var.c, strA) || j39.b(xb8Var.f, strA)) {
                        }
                    }
                    arrayList2.add(obj2);
                }
            }
        }
        zb8 zb8Var = zb8.X;
        zb8 zb8Var2 = this.m0;
        return new hg4(dt1.l0(arrayList2, jd8Var, zBooleanValue, zb8Var2 == zb8Var || zb8Var2 == zb8.Y, new kk(linkedHashMap, (byte) 3)), str, zb8Var2);
    }
}
