package defpackage;

import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gp6 implements jp6 {
    public final tm5 a;
    public final File b;
    public final String c;
    public final bs9 d;

    public gp6(tm5 tm5Var, File file, String str, bs9 bs9Var) {
        tm5Var.getClass();
        file.getClass();
        this.a = tm5Var;
        this.b = file;
        this.c = str;
        this.d = bs9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gp6)) {
            return false;
        }
        gp6 gp6Var = (gp6) obj;
        return this.a == gp6Var.a && tt3.o0(this.b, gp6Var.b) && this.c.equals(gp6Var.c) && this.d == gp6Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + u06.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "Done(output=" + this.a + ", file=" + this.b + ", mime=" + this.c + ", kind=" + this.d + ")";
    }
}
