package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jm6 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final long e;

    public jm6(int i, long j, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = j;
    }

    public static jm6 a(jm6 jm6Var, int i) {
        String str = jm6Var.a;
        String str2 = jm6Var.c;
        String str3 = jm6Var.d;
        long j = jm6Var.e;
        jm6Var.getClass();
        str.getClass();
        str2.getClass();
        return new jm6(i, j, str, str2, str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jm6)) {
            return false;
        }
        jm6 jm6Var = (jm6) obj;
        return tt3.o0(this.a, jm6Var.a) && this.b == jm6Var.b && tt3.o0(this.c, jm6Var.c) && tt3.o0(this.d, jm6Var.d) && this.e == jm6Var.e;
    }

    public final int hashCode() {
        int iC = u06.c(fo0.d(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        String str = this.d;
        return Long.hashCode(this.e) + ((iC + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaylistSongEntity(playlistId=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append(this.b);
        sb.append(", songId=");
        um2.v(sb, this.c, ", setVideoId=", this.d, ", addedAt=");
        return u06.q(sb, this.e, ")");
    }

    public /* synthetic */ jm6(int i, long j, String str, String str2) {
        this(i, j, str, str2, null);
    }
}
