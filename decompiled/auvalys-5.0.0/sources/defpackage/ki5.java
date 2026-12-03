package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ki5 {
    public static final HashMap c = new HashMap();
    public final String a;
    public final Class b;

    public ki5(Class cls, String str) {
        this.a = str;
        this.b = cls;
    }

    public final String toString() {
        return u06.n(this.a, ": ", this.b.getSimpleName());
    }
}
