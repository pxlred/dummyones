package defpackage;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wl9 {
    public final gm0 a;
    public final Map b;
    public final Set c;
    public tf7 d;

    public /* synthetic */ wl9(tf7 tf7Var, int i) {
        this(new gm0((byte) 0), new LinkedHashMap(), new LinkedHashSet(), (i & 8) != 0 ? null : tf7Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wl9)) {
            return false;
        }
        wl9 wl9Var = (wl9) obj;
        return tt3.o0(this.a, wl9Var.a) && tt3.o0(this.b, wl9Var.b) && tt3.o0(this.c, wl9Var.c) && tt3.o0(this.d, wl9Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        tf7 tf7Var = this.d;
        return iHashCode + (tf7Var == null ? 0 : Integer.hashCode(tf7Var.a));
    }

    public final String toString() {
        return "InfoBundle(options=" + this.a + ", tags=" + this.b + ", listeners=" + this.c + ", template=" + this.d + ")";
    }

    public wl9(gm0 gm0Var, Map map, Set set, tf7 tf7Var) {
        this.a = gm0Var;
        this.b = map;
        this.c = set;
        this.d = tf7Var;
    }
}
