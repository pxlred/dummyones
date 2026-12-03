package defpackage;

import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mu7 {
    public final e86 a = n62.N(le2.X);
    public int b = -1;

    public final boolean a() {
        return !b().isEmpty();
    }

    public final Set b() {
        return (Set) this.a.getValue();
    }

    public final void c(int i, List list) {
        list.getClass();
        boolean zA = a();
        e86 e86Var = this.a;
        if (!zA) {
            e86Var.setValue(kz7.z0(Integer.valueOf(i)));
            this.b = i;
            return;
        }
        int iIndexOf = list.indexOf(Integer.valueOf(this.b));
        int iIndexOf2 = list.indexOf(Integer.valueOf(i));
        if (iIndexOf < 0 || iIndexOf2 < 0) {
            e(i);
        } else {
            e86Var.setValue(kz7.s0(b(), list.subList(Math.min(iIndexOf, iIndexOf2), Math.max(iIndexOf, iIndexOf2) + 1)));
        }
    }

    public final void d(List list, boolean z) {
        list.getClass();
        this.a.setValue(z ? kz7.s0(b(), list) : kz7.o0(b(), i81.x1(list)));
        if (b().isEmpty()) {
            this.b = -1;
        }
    }

    public final void e(int i) {
        this.a.setValue(b().contains(Integer.valueOf(i)) ? kz7.n0(b(), Integer.valueOf(i)) : kz7.t0(b(), Integer.valueOf(i)));
        if (b().isEmpty()) {
            this.b = -1;
        }
    }
}
