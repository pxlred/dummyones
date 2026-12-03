package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vf2 {
    public static final vf2 b = new vf2(new lf2((kn2) null, (i78) null, (pv0) null, (bp7) null, (dp9) null, (LinkedHashMap) null, 127));
    public final lf2 a;

    public vf2(lf2 lf2Var) {
        this.a = lf2Var;
    }

    public final vf2 a(vf2 vf2Var) {
        vf2 vf2Var2 = b;
        if (equals(vf2Var2)) {
            return vf2Var;
        }
        if (tt3.o0(vf2Var, vf2Var2)) {
            return this;
        }
        lf2 lf2Var = vf2Var.a;
        kn2 kn2Var = lf2Var.a;
        lf2 lf2Var2 = this.a;
        if (kn2Var == null) {
            kn2Var = lf2Var2.a;
        }
        i78 i78Var = lf2Var.b;
        if (i78Var == null) {
            i78Var = lf2Var2.b;
        }
        pv0 pv0Var = lf2Var.c;
        if (pv0Var == null) {
            pv0Var = lf2Var2.c;
        }
        bp7 bp7Var = lf2Var.d;
        if (bp7Var == null) {
            bp7Var = lf2Var2.d;
        }
        dp9 dp9Var = lf2Var.e;
        if (dp9Var == null) {
            dp9Var = lf2Var2.e;
        }
        return new vf2(new lf2(kn2Var, i78Var, pv0Var, bp7Var, dp9Var, q65.j0(lf2Var2.g, lf2Var.g), 32));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof vf2) && ((vf2) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "EnterTransition.None";
        }
        lf2 lf2Var = this.a;
        kn2 kn2Var = lf2Var.a;
        String string = kn2Var != null ? kn2Var.toString() : null;
        i78 i78Var = lf2Var.b;
        String string2 = i78Var != null ? i78Var.toString() : null;
        pv0 pv0Var = lf2Var.c;
        String string3 = pv0Var != null ? pv0Var.toString() : null;
        bp7 bp7Var = lf2Var.d;
        String string4 = bp7Var != null ? bp7Var.toString() : null;
        dp9 dp9Var = lf2Var.e;
        String string5 = dp9Var != null ? dp9Var.toString() : null;
        StringBuilder sbO = um2.o("EnterTransition: Fade - ", string, ", Slide - ", string2, ", Shrink - ");
        um2.v(sbO, string3, ", Scale - ", string4, ", Veil - ");
        sbO.append(string5);
        return sbO.toString();
    }
}
