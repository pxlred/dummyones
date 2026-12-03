package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kk7 implements tk7 {
    public final String a;
    public final Map b;

    public kk7(String str) {
        this.a = str;
        this.b = he2.X;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kk7)) {
            return false;
        }
        kk7 kk7Var = (kk7) obj;
        return tt3.o0(this.a, kk7Var.a) && tt3.o0(this.b, kk7Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Feature(screenId=" + this.a + ", args=" + this.b + ")";
    }

    public kk7(String str, Map map) {
        this.a = str;
        this.b = map;
    }
}
