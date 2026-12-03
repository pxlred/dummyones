package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bd {
    public final String a;
    public final int b;
    public final String c;

    public bd(String str, int i, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd)) {
            return false;
        }
        bd bdVar = (bd) obj;
        return tt3.o0(this.a, bdVar.a) && this.b == bdVar.b && tt3.o0(this.c, bdVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fo0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AlbumSongEntity(albumId=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append(this.b);
        sb.append(", songId=");
        return u06.s(sb, this.c, ")");
    }
}
