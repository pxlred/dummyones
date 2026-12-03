package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class es9 implements fs9 {
    public final Uri a;
    public final long b;
    public final long c;

    public es9(Uri uri, long j, long j2) {
        this.a = uri;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof es9)) {
            return false;
        }
        es9 es9Var = (es9) obj;
        return this.a.equals(es9Var.a) && this.b == es9Var.b && this.c == es9Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + wl1.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Video(uri=");
        sb.append(this.a);
        sb.append(", startMs=");
        sb.append(this.b);
        return u06.r(sb, ", endMs=", this.c, ")");
    }
}
