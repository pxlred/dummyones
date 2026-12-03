package defpackage;

import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nv8 implements qv8 {
    public final String a;
    public final wh5 b;
    public final File c;

    public nv8(String str, wh5 wh5Var, File file) {
        str.getClass();
        wh5Var.getClass();
        file.getClass();
        this.a = str;
        this.b = wh5Var;
        this.c = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nv8)) {
            return false;
        }
        nv8 nv8Var = (nv8) obj;
        return tt3.o0(this.a, nv8Var.a) && tt3.o0(this.b, nv8Var.b) && tt3.o0(this.c, nv8Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Finished(pcName=" + this.a + ", summary=" + this.b + ", backup=" + this.c + ")";
    }
}
