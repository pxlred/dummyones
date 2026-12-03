package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p89 implements xl1 {
    public final Object X;
    public final ThreadLocal Y;
    public final r89 Z;

    public p89(Object obj, ThreadLocal threadLocal) {
        this.X = obj;
        this.Y = threadLocal;
        this.Z = new r89(threadLocal);
    }

    @Override // defpackage.zl1
    public final Object E(v13 v13Var, Object obj) {
        return v13Var.l(obj, this);
    }

    @Override // defpackage.zl1
    public final zl1 K(yl1 yl1Var) {
        return this.Z.equals(yl1Var) ? de2.X : this;
    }

    public final void a(Object obj) {
        this.Y.set(obj);
    }

    public final Object b() {
        ThreadLocal threadLocal = this.Y;
        Object obj = threadLocal.get();
        threadLocal.set(this.X);
        return obj;
    }

    @Override // defpackage.zl1
    public final zl1 f0(zl1 zl1Var) {
        return bi1.I(this, zl1Var);
    }

    @Override // defpackage.xl1
    public final yl1 getKey() {
        return this.Z;
    }

    @Override // defpackage.zl1
    public final xl1 k0(yl1 yl1Var) {
        if (this.Z.equals(yl1Var)) {
            return this;
        }
        return null;
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.X + ", threadLocal = " + this.Y + ')';
    }
}
