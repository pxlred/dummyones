package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jb1 extends oi3 {
    public final String b;
    public final String c;
    public final String d;

    public jb1(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jb1.class != obj.getClass()) {
            return false;
        }
        jb1 jb1Var = (jb1) obj;
        return this.c.equals(jb1Var.c) && this.b.equals(jb1Var.b) && Objects.equals(this.d, jb1Var.d);
    }

    public final int hashCode() {
        int iC = u06.c(u06.c(527, 31, this.b), 31, this.c);
        String str = this.d;
        return iC + (str != null ? str.hashCode() : 0);
    }

    @Override // defpackage.oi3
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
