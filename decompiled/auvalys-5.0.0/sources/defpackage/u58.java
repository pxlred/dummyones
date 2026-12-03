package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u58 implements kv7 {
    public final boolean a;
    public final int b;
    public final int c;
    public final nu7 d;
    public final zt7 e;

    public u58(boolean z, int i, int i2, nu7 nu7Var, zt7 zt7Var) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = nu7Var;
        this.e = zt7Var;
    }

    @Override // defpackage.kv7
    public final boolean a() {
        return this.a;
    }

    @Override // defpackage.kv7
    public final zt7 b() {
        return this.e;
    }

    @Override // defpackage.kv7
    public final int c() {
        return 1;
    }

    @Override // defpackage.kv7
    public final zt7 d(long j) {
        zt7 zt7Var = this.e;
        if (j == zt7Var.a) {
            return zt7Var;
        }
        return null;
    }

    @Override // defpackage.kv7
    public final nu7 e() {
        return this.d;
    }

    @Override // defpackage.kv7
    public final zt7 f() {
        return this.e;
    }

    @Override // defpackage.kv7
    public final int h() {
        return this.c;
    }

    @Override // defpackage.kv7
    public final zt7 i() {
        return this.e;
    }

    @Override // defpackage.kv7
    public final vp1 j() {
        int i = this.b;
        int i2 = this.c;
        return i < i2 ? vp1.Y : i > i2 ? vp1.X : this.e.b();
    }

    @Override // defpackage.kv7
    public final zt7 k() {
        return this.e;
    }

    @Override // defpackage.kv7
    public final int l() {
        return this.b;
    }

    @Override // defpackage.kv7
    public final boolean m(kv7 kv7Var) {
        if (this.d == null || kv7Var == null || !(kv7Var instanceof u58)) {
            return true;
        }
        u58 u58Var = (u58) kv7Var;
        if (this.b != u58Var.b || this.c != u58Var.c || this.a != u58Var.a) {
            return true;
        }
        zt7 zt7Var = u58Var.e;
        zt7 zt7Var2 = this.e;
        return (zt7Var2.a == zt7Var.a && zt7Var2.c == zt7Var.c && zt7Var2.d == zt7Var.d) ? false : true;
    }

    @Override // defpackage.kv7
    public final eq5 n(nu7 nu7Var) {
        boolean z = nu7Var.c;
        fu7 fu7Var = nu7Var.b;
        fu7 fu7Var2 = nu7Var.a;
        if ((!z && fu7Var2.b > fu7Var.b) || (z && fu7Var2.b <= fu7Var.b)) {
            nu7Var = nu7.a(nu7Var, null, null, !z, 3);
        }
        long j = this.e.a;
        eq5 eq5Var = xx4.a;
        eq5 eq5Var2 = new eq5();
        eq5Var2.i(j, nu7Var);
        return eq5Var2;
    }

    public final String toString() {
        return "SingleSelectionLayout(isStartHandle=" + this.a + ", crossed=" + j() + ", info=\n\t" + this.e + ")";
    }

    @Override // defpackage.kv7
    public final void g(k72 k72Var) {
    }
}
