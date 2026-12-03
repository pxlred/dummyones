package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ax2 implements Comparable {
    public static final ax2 Y;
    public static final ax2 Z;
    public static final ax2 h0;
    public static final ax2 i0;
    public static final ax2 j0;
    public static final ax2 k0;
    public static final ax2 l0;
    public static final ax2 m0;
    public final int X;

    static {
        ax2 ax2Var = new ax2(100);
        ax2 ax2Var2 = new ax2(200);
        ax2 ax2Var3 = new ax2(300);
        ax2 ax2Var4 = new ax2(400);
        Y = ax2Var4;
        ax2 ax2Var5 = new ax2(500);
        Z = ax2Var5;
        ax2 ax2Var6 = new ax2(600);
        h0 = ax2Var6;
        ax2 ax2Var7 = new ax2(700);
        ax2 ax2Var8 = new ax2(800);
        ax2 ax2Var9 = new ax2(900);
        i0 = ax2Var4;
        j0 = ax2Var5;
        k0 = ax2Var6;
        l0 = ax2Var7;
        m0 = ax2Var8;
        r55.Z(ax2Var, ax2Var2, ax2Var3, ax2Var4, ax2Var5, ax2Var6, ax2Var7, ax2Var8, ax2Var9);
    }

    public ax2(int i) {
        this.X = i;
        boolean z = false;
        if (1 <= i && i < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        hq3.a("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ax2 ax2Var) {
        return tt3.s0(this.X, ax2Var.X);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ax2) {
            return this.X == ((ax2) obj).X;
        }
        return false;
    }

    public final int hashCode() {
        return this.X;
    }

    public final String toString() {
        return u06.l("FontWeight(weight=", this.X, ")");
    }
}
