package defpackage;

import android.content.Context;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ye7 extends dy2 {
    public final ga9[] i;
    public int j;

    public ye7(Context context, boolean z) {
        super(context, 2, z);
        this.i = new ga9[2];
    }

    @Override // defpackage.aa0, defpackage.g43
    public final void d(z33 z33Var, h43 h43Var, long j) {
        w02.L(this.j < 2);
        super.d(z33Var, h43Var, j);
        int i = this.j;
        this.j = i + 1;
        ArrayDeque arrayDeque = this.a.b;
        h43 h43Var2 = arrayDeque.isEmpty() ? null : (h43) arrayDeque.getLast();
        h43Var2.getClass();
        this.i[i] = new ga9(h43Var2, j);
    }

    @Override // defpackage.aa0, defpackage.g43
    public final void flush() {
        this.j = 0;
        super.flush();
    }

    public final void k(long j) {
        int i = this.j;
        if (i >= 2) {
            ga9[] ga9VarArr = this.i;
            ga9 ga9Var = ga9VarArr[1];
            if (j < ga9Var.b) {
                return;
            }
            ga9 ga9Var2 = ga9VarArr[0];
            ga9VarArr[0] = ga9Var;
            this.j = i - 1;
            super.e(ga9Var2.a);
        }
    }

    public final void l() {
        for (int i = 0; i < this.j; i++) {
            super.e(this.i[i].a);
        }
        this.j = 0;
    }

    @Override // defpackage.aa0, defpackage.g43
    public final void e(h43 h43Var) {
    }
}
