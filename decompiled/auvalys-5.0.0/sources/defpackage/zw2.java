package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zw2 {
    public final List a;

    public zw2(List list) {
        this.a = list;
        int size = list.size();
        int i = 0;
        while (i < size) {
            String strA = ((yw2) list.get(i)).a();
            i++;
            int size2 = list.size();
            for (int i2 = i; i2 < size2; i2++) {
                if (tt3.o0(strA, ((yw2) list.get(i2)).a())) {
                    ArrayList arrayList = new ArrayList();
                    int size3 = list.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        if (tt3.o0(((yw2) list.get(i3)).a(), strA)) {
                            arrayList.add(list.get(i3));
                        }
                    }
                    hq3.a("'" + strA + "' must be unique. Actual [" + arrayList + "]");
                }
            }
        }
        int size4 = this.a.size();
        for (int i4 = 0; i4 < size4; i4++) {
            ((yw2) this.a.get(i4)).getClass();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zw2) {
            return tt3.o0(this.a, ((zw2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Settings(settings=" + this.a + ")";
    }
}
