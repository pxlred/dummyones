package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vr {
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;

    public vr(String str, String str2, String str3, ArrayList arrayList) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vr)) {
            return false;
        }
        vr vrVar = (vr) obj;
        return this.a.equals(vrVar.a) && this.b.equals(vrVar.b) && this.c.equals(vrVar.c) && this.d.equals(vrVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("AppleAlbum(id=", this.a, ", name=", this.b, ", artistName=");
        sbO.append(this.c);
        sbO.append(", motionVideos=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
