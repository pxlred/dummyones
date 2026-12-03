package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gc {
    public final bc a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final String e;
    public final ArrayList f;
    public final List g;

    public gc(bc bcVar, String str, ArrayList arrayList, String str2, String str3, ArrayList arrayList2, List list) {
        this.a = bcVar;
        this.b = str;
        this.c = arrayList;
        this.d = str2;
        this.e = str3;
        this.f = arrayList2;
        this.g = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gc)) {
            return false;
        }
        gc gcVar = (gc) obj;
        return this.a.equals(gcVar.a) && tt3.o0(this.b, gcVar.b) && this.c.equals(gcVar.c) && tt3.o0(this.d, gcVar.d) && tt3.o0(this.e, gcVar.e) && this.f.equals(gcVar.f) && this.g.equals(gcVar.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iB = um2.b(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.d;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return this.g.hashCode() + um2.b(this.f, (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        return "AlbumPage(album=" + this.a + ", playlistId=" + this.b + ", tracks=" + this.c + ", description=" + this.d + ", summary=" + this.e + ", shelves=" + this.f + ", otherVersions=" + this.g + ")";
    }
}
