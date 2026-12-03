package defpackage;

import java.util.Arrays;
import java.util.Collection;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class om3 extends zl3 implements Collection {
    public static final /* synthetic */ int h0 = 0;
    public transient jd7 Y;
    public transient qm3 Z;

    @Override // defpackage.zl3
    public final fm3 a() {
        jd7 jd7Var = this.Y;
        if (jd7Var != null) {
            return jd7Var;
        }
        fm3 fm3VarA = super.a();
        this.Y = (jd7) fm3VarA;
        return fm3VarA;
    }

    @Override // defpackage.zl3
    public final int b(int i, Object[] objArr) {
        jj9 it = j().iterator();
        while (it.hasNext()) {
            hx5 hx5Var = (hx5) it.next();
            Arrays.fill(objArr, i, hx5Var.a() + i, hx5Var.a);
            i += hx5Var.a();
        }
        return i;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof om3)) {
            return false;
        }
        om3 om3Var = (om3) obj;
        pd7 pd7Var = (pd7) this;
        if (pd7Var.size() != om3Var.size() || j().size() != om3Var.j().size()) {
            return false;
        }
        for (hx5 hx5Var : om3Var.j()) {
            if (pd7Var.i0.b(hx5Var.a) != hx5Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: h */
    public final jj9 iterator() {
        return new lm3(j().iterator());
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return w02.h0(j());
    }

    public abstract qm3 i();

    public final qm3 j() {
        qm3 nm3Var = this.Z;
        if (nm3Var == null) {
            nm3Var = isEmpty() ? qd7.n0 : new nm3(this, (byte) 0);
            this.Z = nm3Var;
        }
        return nm3Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return j().toString();
    }
}
