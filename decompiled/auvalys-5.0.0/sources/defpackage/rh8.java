package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rh8 {
    public final ArrayList a;
    public final Integer b;
    public final int c;

    public rh8(ArrayList arrayList, Integer num, int i) {
        this.a = arrayList;
        this.b = num;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rh8)) {
            return false;
        }
        rh8 rh8Var = (rh8) obj;
        return this.a.equals(rh8Var.a) && tt3.o0(this.b, rh8Var.b) && this.c == rh8Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return Integer.hashCode(this.c) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpotifyPlaylistsPage(items=");
        sb.append(this.a);
        sb.append(", total=");
        sb.append(this.b);
        sb.append(", received=");
        return u06.p(sb, this.c, ")");
    }
}
