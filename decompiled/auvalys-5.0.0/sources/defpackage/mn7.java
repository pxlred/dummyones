package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mn7 implements ge7 {
    public to7 X;
    public qn7 Y;
    public String Z;
    public Object h0;
    public Object[] i0;
    public pn7 j0;
    public final vy5 k0 = new vy5(this, 19);

    public mn7(to7 to7Var, qn7 qn7Var, String str, Object obj, Object[] objArr) {
        this.X = to7Var;
        this.Y = qn7Var;
        this.Z = str;
        this.h0 = obj;
        this.i0 = objArr;
    }

    public final void a() throws IOException {
        String strC;
        qn7 qn7Var = this.Y;
        pn7 pn7Var = this.j0;
        if (pn7Var != null) {
            ju1.o("entry(", pn7Var, ") is not null");
            return;
        }
        if (qn7Var != null) {
            vy5 vy5Var = this.k0;
            Object objA = vy5Var.a();
            if (objA == null || qn7Var.c(objA)) {
                this.j0 = qn7Var.a(this.Z, vy5Var);
                return;
            }
            if (objA instanceof l98) {
                l98 l98Var = (l98) objA;
                if (l98Var.d() == js5.Z || l98Var.d() == s57.J0 || l98Var.d() == s57.i0) {
                    strC = "MutableState containing " + l98Var.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strC = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strC = f72.C(objA);
            }
            throw new IllegalArgumentException(strC);
        }
    }

    @Override // defpackage.ge7
    public final void b() {
        pn7 pn7Var = this.j0;
        if (pn7Var != null) {
            ((z44) pn7Var).Q();
        }
    }

    @Override // defpackage.ge7
    public final void f() {
        pn7 pn7Var = this.j0;
        if (pn7Var != null) {
            ((z44) pn7Var).Q();
        }
    }

    @Override // defpackage.ge7
    public final void i() throws IOException {
        a();
    }
}
