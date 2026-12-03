package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x17 {
    public final ArrayList a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final LinkedHashMap g;

    public x17(ArrayList arrayList, int i, String str, String str2, String str3, String str4, LinkedHashMap linkedHashMap) {
        this.a = arrayList;
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x17)) {
            return false;
        }
        x17 x17Var = (x17) obj;
        return this.a.equals(x17Var.a) && this.b == x17Var.b && tt3.o0(this.c, x17Var.c) && tt3.o0(this.d, x17Var.d) && tt3.o0(this.e, x17Var.e) && tt3.o0(this.f, x17Var.f) && this.g.equals(x17Var.g);
    }

    public final int hashCode() {
        int iD = fo0.d(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return this.g.hashCode() + ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Queue(tracks=");
        sb.append(this.a);
        sb.append(", current=");
        sb.append(this.b);
        sb.append(", playlistId=");
        um2.v(sb, this.c, ", continuation=", this.d, ", lyricsBrowseId=");
        um2.v(sb, this.e, ", relatedBrowseId=", this.f, ", counterparts=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
