package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hq1 {
    public final int a;
    public final List b;

    public hq1(List list) {
        Integer num;
        this.b = list;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((List) it.next()).size());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((List) it.next()).size());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        this.a = num != null ? num.intValue() : 0;
    }

    public String a(int i, int i2) {
        List list = (List) i81.M0(i, this.b);
        String str = list != null ? (String) i81.M0(i2, list) : null;
        return str == null ? "" : str;
    }

    public hq1(int i, List list) {
        this.a = i;
        this.b = list;
    }
}
