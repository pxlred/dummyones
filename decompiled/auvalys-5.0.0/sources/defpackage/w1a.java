package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w1a implements x1a {
    public final String a;
    public final Map b;
    public final List c;

    public w1a(String str, Map map) {
        ArrayList arrayList = new ArrayList();
        this.a = str;
        this.b = map;
        this.c = arrayList;
    }

    public static final void b(String str, ArrayList arrayList, w1a w1aVar) {
        for (x1a x1aVar : w1aVar.c) {
            if (x1aVar instanceof w1a) {
                w1a w1aVar2 = (w1a) x1aVar;
                String str2 = w1aVar2.a;
                if (rp8.t0(':', str2, str2).equals(str)) {
                    arrayList.add(x1aVar);
                }
                b(str, arrayList, w1aVar2);
            }
        }
    }

    public static final void d(StringBuilder sb, x1a x1aVar) {
        if (x1aVar instanceof y1a) {
            sb.append(((y1a) x1aVar).a);
        } else {
            if (!(x1aVar instanceof w1a)) {
                k91.d();
                return;
            }
            Iterator it = ((w1a) x1aVar).c.iterator();
            while (it.hasNext()) {
                d(sb, (x1a) it.next());
            }
        }
    }

    public final String a(String str) {
        Object next;
        Map map = this.b;
        String str2 = (String) map.get(str);
        if (str2 != null) {
            return str2;
        }
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str3 = (String) ((Map.Entry) next).getKey();
            if (rp8.t0(':', str3, str3).equals(str)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (String) entry.getValue();
        }
        return null;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.c) {
            if (obj instanceof w1a) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
