package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bg6 {
    public final String a;
    public final oi2 b;
    public final String c;
    public final List d;
    public final ArrayList e;
    public final String f;
    public final String g;
    public final boolean h;
    public final long i;

    public bg6(String str, oi2 oi2Var, String str2, List list, ArrayList arrayList, String str3, String str4, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = str;
        this.b = oi2Var;
        this.c = str2;
        this.d = list;
        this.e = arrayList;
        this.f = str3;
        this.g = str4;
        this.h = z;
        this.i = jCurrentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bg6)) {
            return false;
        }
        bg6 bg6Var = (bg6) obj;
        return this.a.equals(bg6Var.a) && this.b == bg6Var.b && this.c.equals(bg6Var.c) && this.d.equals(bg6Var.d) && this.e.equals(bg6Var.e) && this.f.equals(bg6Var.f) && tt3.o0(this.g, bg6Var.g) && this.h == bg6Var.h && this.i == bg6Var.i;
    }

    public final int hashCode() {
        int iC = u06.c(um2.b(this.e, fo0.f(u06.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d), 31), 31, this.f);
        String str = this.g;
        return Long.hashCode(this.i) + u06.d((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackIssue(mediaId=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", code=");
        sb.append(this.c);
        sb.append(", messages=");
        sb.append(this.d);
        sb.append(", causes=");
        sb.append(this.e);
        sb.append(", stackTrace=");
        sb.append(this.f);
        sb.append(", client=");
        sb.append(this.g);
        sb.append(", offline=");
        sb.append(this.h);
        sb.append(", atMs=");
        return u06.q(sb, this.i, ")");
    }
}
