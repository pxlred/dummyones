package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rw7 {
    public final lw7 a;
    public final zp5 b;

    public rw7(qw7 qw7Var, ks3 ks3Var) {
        this.a = qw7Var.d;
        List listI = qw7Var.i((4 & 1) != 0 ? !qw7Var.b : false, (4 & 2) == 0);
        this.b = new zp5(listI.size());
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            qw7 qw7Var2 = (qw7) listI.get(i);
            if (ks3Var.a(qw7Var2.f)) {
                this.b.a(qw7Var2.f);
            }
        }
    }
}
