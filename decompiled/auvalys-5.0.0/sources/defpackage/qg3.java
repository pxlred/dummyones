package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qg3 implements rg3 {
    public final int a;
    public final String b;
    public final HashMap c;

    public qg3(int i, String str, HashMap map) {
        this.a = i;
        this.b = str;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qg3)) {
            return false;
        }
        qg3 qg3Var = (qg3) obj;
        return this.a == qg3Var.a && this.b.equals(qg3Var.b) && this.c.equals(qg3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + u06.c(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "Ok(code=" + this.a + ", body=" + this.b + ", headers=" + this.c + ")";
    }
}
