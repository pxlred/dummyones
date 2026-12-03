package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oq0 {
    public static final oq0 d;
    public static final oq0 e;
    public final LinkedHashSet a;
    public final String b;
    public final Integer c;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new uc4(0));
        d = new oq0(linkedHashSet, null, null);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new uc4(1));
        e = new oq0(linkedHashSet2, null, null);
    }

    public oq0(LinkedHashSet linkedHashSet, String str, Integer num) {
        this.a = linkedHashSet;
        this.b = str;
        this.c = num;
    }

    public final List a(ArrayList arrayList) {
        List arrayList2 = new ArrayList(arrayList);
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            arrayList2 = ((io0) it.next()).a(Collections.unmodifiableList(arrayList2));
        }
        arrayList2.retainAll(arrayList);
        return arrayList2;
    }

    public final Integer b() {
        Iterator it = this.a.iterator();
        Integer num = null;
        while (it.hasNext()) {
            io0 io0Var = (io0) it.next();
            if (io0Var instanceof uc4) {
                Integer numValueOf = Integer.valueOf(((uc4) io0Var).b);
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    qi0.p("Multiple conflicting lens facing requirements exist.");
                    return null;
                }
            }
        }
        return num;
    }

    public final ep0 c(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((ep0) it.next()).b());
        }
        List listA = a(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            ep0 ep0Var = (ep0) it2.next();
            if (listA.contains(ep0Var.b())) {
                linkedHashSet2.add(ep0Var);
            }
        }
        Iterator it3 = linkedHashSet2.iterator();
        if (it3.hasNext()) {
            return (ep0) it3.next();
        }
        StringBuilder sb = new StringBuilder("Cams:");
        sb.append(linkedHashSet.size());
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            cp0 cp0VarR = ((ep0) it4.next()).r();
            sb.append(" Id:" + cp0VarR.i() + "  Lens:" + cp0VarR.t());
        }
        String string = sb.toString();
        LinkedHashSet linkedHashSet3 = this.a;
        StringBuilder sb2 = new StringBuilder("PhyId:" + this.b + "  LensCategory:" + this.c + "  Filters:" + linkedHashSet3.size());
        Iterator it5 = linkedHashSet3.iterator();
        while (it5.hasNext()) {
            io0 io0Var = (io0) it5.next();
            sb2.append(" Id:");
            io0Var.getClass();
            sb2.append(io0.a);
            if (io0Var instanceof uc4) {
                sb2.append(" LensFilter:");
                sb2.append(((uc4) io0Var).b);
            }
        }
        qi0.n(um2.k("No available camera can be found. ", string, " ", sb2.toString()));
        return null;
    }
}
