package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gq5 extends d65 implements q44 {
    public final yb6 h0;
    public Object i0;

    public gq5(yb6 yb6Var, Object obj, Object obj2) {
        super(obj, obj2, (byte) 0);
        this.h0 = yb6Var;
        this.i0 = obj2;
    }

    @Override // defpackage.d65, java.util.Map.Entry
    public final Object getValue() {
        return this.i0;
    }

    @Override // defpackage.d65, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.i0;
        this.i0 = obj;
        wb6 wb6Var = (wb6) this.h0.Y;
        vb6 vb6Var = wb6Var.h0;
        Object obj3 = this.Y;
        if (!vb6Var.containsKey(obj3)) {
            return obj2;
        }
        boolean z = wb6Var.Z;
        if (!z) {
            vb6Var.put(obj3, obj);
        } else {
            if (!z) {
                ju1.p();
                return null;
            }
            vf9 vf9Var = wb6Var.X[wb6Var.Y];
            Object obj4 = vf9Var.X[vf9Var.Z];
            vb6Var.put(obj3, obj);
            wb6Var.c(obj4 != null ? obj4.hashCode() : 0, vb6Var.Z, obj4, 0);
        }
        wb6Var.k0 = vb6Var.i0;
        return obj2;
    }
}
