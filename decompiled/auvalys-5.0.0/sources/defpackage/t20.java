package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t20 {
    public final List a;

    public t20(ArrayList arrayList) {
        tp2 tp2Var = new tp2(new ee9(new tp2(new tt(arrayList, (byte) 1), true, new w10((byte) 8)), new w10((byte) 9)), true, new w10((byte) 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        sp2 sp2Var = new sp2(tp2Var);
        while (sp2Var.hasNext()) {
            Object next = sp2Var.next();
            String lowerCase = ((s20) next).c.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object arrayList2 = linkedHashMap.get(lowerCase);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList2);
            }
            ((List) arrayList2).add(next);
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            List list = (List) ((Map.Entry) it.next()).getValue();
            arrayList3.add(new u20(((s20) i81.J0(list)).c, i81.k1(list, eh9.c0(new w10((byte) 11), new w10((byte) 12)))));
        }
        this.a = i81.k1(arrayList3, new vv2((byte) 17));
    }
}
