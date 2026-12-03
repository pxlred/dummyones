package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class d71 {
    public int X;
    public Object Y;

    public d71(int i) {
        this.X = i;
    }

    public abstract int A();

    public abstract long B();

    public abstract boolean C(int i);

    public void D() throws cu3 {
        int iZ;
        do {
            iZ = z();
            if (iZ == 0) {
                return;
            }
            int i = this.X;
            if (i >= 100) {
                throw new cu3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.X = i + 1;
            this.X--;
        } while (C(iZ));
    }

    public abstract void a(int i);

    public abstract int b();

    public abstract boolean d();

    public abstract b0a g(b0a b0aVar, List list);

    public abstract ka4 h(hz9 hz9Var, ka4 ka4Var);

    public abstract void i(int i);

    public abstract int j(int i);

    public abstract boolean k();

    public abstract bi0 l();

    public abstract double m();

    public abstract int n();

    public abstract int o();

    public abstract long p();

    public abstract float q();

    public abstract int r();

    public abstract long s();

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract String x();

    public abstract String y();

    public abstract int z();

    public d71() {
    }

    public void e(hz9 hz9Var) {
    }

    public void f(hz9 hz9Var) {
    }
}
