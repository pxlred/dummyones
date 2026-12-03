package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jx {
    public static final jx a = new jx();

    public final boolean a(Object obj, Object obj2) {
        if (this == obj2) {
            return true;
        }
        if (!(obj instanceof yk3) || !(obj2 instanceof yk3)) {
            return tt3.o0(obj, obj2);
        }
        yk3 yk3Var = (yk3) obj;
        yk3 yk3Var2 = (yk3) obj2;
        return tt3.o0(yk3Var.a, yk3Var2.a) && yk3Var.b.equals(yk3Var2.b) && yk3Var.d.equals(yk3Var2.d) && tt3.o0(yk3Var.o, yk3Var2.o) && yk3Var.p == yk3Var2.p && yk3Var.q == yk3Var2.q;
    }

    public final int b(Object obj) {
        if (!(obj instanceof yk3)) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
        yk3 yk3Var = (yk3) obj;
        return yk3Var.q.hashCode() + ((yk3Var.p.hashCode() + ((yk3Var.o.hashCode() + ((yk3Var.d.hashCode() + ((yk3Var.b.hashCode() + (yk3Var.a.hashCode() * 31)) * 961)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        return "AsyncImageModelEqualityDelegate.Default";
    }
}
