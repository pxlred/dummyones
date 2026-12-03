package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class va4 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ xa4 c;

    public va4(xa4 xa4Var, int i) {
        this.c = xa4Var;
        this.a = i;
    }

    public final void a(int i) {
        xa4 xa4Var = this.c;
        eq2 eq2Var = xa4Var.c;
        if (eq2Var == null) {
            return;
        }
        this.b.add(new su6(eq2Var, i, xa4Var.b, null));
    }
}
