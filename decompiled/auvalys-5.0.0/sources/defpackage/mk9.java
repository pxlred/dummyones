package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mk9 {
    public final long a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final long f;
    public final String g;

    public mk9(long j, String str, long j2, String str2, String str3, long j3, String str4) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = str2;
        this.e = str3;
        this.f = j3;
        this.g = str4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UpdateManifest(code=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        return u06.r(sb, ", size=", this.c, ")");
    }
}
