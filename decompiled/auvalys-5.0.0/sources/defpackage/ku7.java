package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ku7 {
    public final e86 a = n62.N(Boolean.FALSE);
    public final e86 b = n62.N(le2.X);
    public int c = -1;

    public final void a() {
        this.a.setValue(Boolean.FALSE);
        d(le2.X);
        this.c = -1;
    }

    public final boolean b() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    public final Set c() {
        return (Set) this.b.getValue();
    }

    public final void d(Set set) {
        this.b.setValue(set);
    }

    public final void e(String str) {
        str.getClass();
        d(c().contains(str) ? kz7.n0(c(), str) : kz7.t0(c(), str));
    }
}
