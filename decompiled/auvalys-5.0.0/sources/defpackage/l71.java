package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class l71 extends v0 {
    public final w44 a;

    public l71(w44 w44Var) {
        this.a = w44Var;
    }

    @Override // defpackage.w44
    public void b(ep8 ep8Var, Object obj) {
        int iH = h(obj);
        tx7 tx7VarD = d();
        tx7VarD.getClass();
        ep8 ep8VarA = ep8Var.a(tx7VarD);
        Iterator itG = g(obj);
        for (int i = 0; i < iH; i++) {
            ep8VarA.s(d(), i, this.a, itG.next());
        }
        ep8VarA.x(tx7VarD);
    }

    @Override // defpackage.v0
    public void j(rf1 rf1Var, int i, Object obj) {
        m(obj, rf1Var.p(d(), i, this.a, null), i);
    }

    public void m(Object obj, Object obj2, int i) {
        ((ov6) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }
}
