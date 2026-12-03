package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qv6 extends l71 {
    public final pv6 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv6(w44 w44Var) {
        super(w44Var);
        w44Var.getClass();
        this.b = new pv6(w44Var.d());
    }

    @Override // defpackage.v0, defpackage.w44
    public final Object a(pt1 pt1Var) {
        return i(pt1Var);
    }

    @Override // defpackage.l71, defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        int iH = h(obj);
        pv6 pv6Var = this.b;
        ep8 ep8VarA = ep8Var.a(pv6Var);
        o(ep8VarA, obj, iH);
        ep8VarA.x(pv6Var);
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return this.b;
    }

    @Override // defpackage.v0
    public final Object e() {
        return (ov6) k(n());
    }

    @Override // defpackage.v0
    public final Iterator g(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    public Object n() {
        return new boolean[0];
    }

    public void o(ep8 ep8Var, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        ep8Var.getClass();
        zArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ep8Var.c(this.b, i2, zArr[i2]);
        }
    }
}
