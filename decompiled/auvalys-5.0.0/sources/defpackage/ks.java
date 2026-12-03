package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ks {
    public final String a;
    public final String b;
    public final Integer c;
    public final ArrayList d;
    public final int e;

    public ks(String str, String str2, Integer num, ArrayList arrayList, int i) {
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = arrayList;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ks)) {
            return false;
        }
        ks ksVar = (ks) obj;
        return tt3.o0(this.a, ksVar.a) && tt3.o0(this.b, ksVar.b) && tt3.o0(this.c, ksVar.c) && this.d.equals(ksVar.d) && this.e == ksVar.e;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.c;
        return Integer.hashCode(this.e) + um2.b(this.d, (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("ApplePage(title=", this.a, ", coverUrl=", this.b, ", declaredCount=");
        sbO.append(this.c);
        sbO.append(", tracks=");
        sbO.append(this.d);
        sbO.append(", skipped=");
        return u06.p(sbO, this.e, ")");
    }
}
