package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rt2 {
    public final void a(x75 x75Var, x75 x75Var2, long j) {
        long jP = i52.p(j, d84.X);
        if (x75Var != null) {
            int iE = x75Var.E(qi1.g(jP));
            new gs3(gs3.a(iE, x75Var.s0(iE)));
        }
        if (x75Var2 != null) {
            int iE2 = x75Var2.E(qi1.g(jP));
            new gs3(gs3.a(iE2, x75Var2.s0(iE2)));
        }
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof rt2);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + fo0.d(0, qt2.X.hashCode() * 31, 31);
    }

    public final String toString() {
        return "FlowLayoutOverflowState(type=" + qt2.X + ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)";
    }
}
