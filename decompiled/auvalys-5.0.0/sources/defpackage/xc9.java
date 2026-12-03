package defpackage;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xc9 {
    public static final String c;
    public static final String d;
    public final sc9 a;
    public final fm3 b;

    static {
        String str = ao9.a;
        c = Integer.toString(0, 36);
        d = Integer.toString(1, 36);
    }

    public xc9(sc9 sc9Var, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= sc9Var.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = sc9Var;
        this.b = fm3.k(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xc9.class != obj.getClass()) {
            return false;
        }
        xc9 xc9Var = (xc9) obj;
        return this.a.equals(xc9Var.a) && this.b.equals(xc9Var.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }
}
