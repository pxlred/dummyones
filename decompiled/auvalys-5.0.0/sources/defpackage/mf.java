package defpackage;

import android.graphics.Rect;
import android.view.autofill.AutofillId;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mf extends k40 implements uu2 {
    public final ya4 X;
    public final sw7 Y;
    public final rg Z;
    public final sc7 h0;
    public final String i0;
    public final Rect j0 = new Rect();
    public final AutofillId k0;
    public final zp5 l0;
    public boolean m0;

    public mf(ya4 ya4Var, sw7 sw7Var, rg rgVar, sc7 sc7Var, String str) {
        this.X = ya4Var;
        this.Y = sw7Var;
        this.Z = rgVar;
        this.h0 = sc7Var;
        this.i0 = str;
        rgVar.setImportantForAutofill(1);
        AutofillId autofillId = rgVar.getAutofillId();
        if (autofillId == null) {
            throw wl1.e("Required value was null.");
        }
        this.k0 = autofillId;
        this.l0 = new zp5();
    }

    @Override // defpackage.uu2
    public final void a(sv2 sv2Var, sv2 sv2Var2) {
        p74 p74VarA0;
        lw7 lw7VarW;
        p74 p74VarA02;
        lw7 lw7VarW2;
        rg rgVar = this.Z;
        ya4 ya4Var = this.X;
        if (sv2Var != null && (p74VarA02 = eh9.A0(sv2Var)) != null && (lw7VarW2 = p74VarA02.w()) != null && s38.K0(lw7VarW2)) {
            ya4Var.K().notifyViewExited(rgVar, p74VarA02.Y);
        }
        if (sv2Var2 == null || (p74VarA0 = eh9.A0(sv2Var2)) == null || (lw7VarW = p74VarA0.w()) == null || !s38.K0(lw7VarW)) {
            return;
        }
        int i = p74VarA0.Y;
        sc7 sc7Var = this.h0;
        p74 p74Var = (p74) sc7Var.a.b(i);
        if (p74Var == null || p74Var.k0 == -4) {
            return;
        }
        yy2 yy2Var = sc7Var.c;
        int iD = sc7Var.d(p74Var);
        long[] jArr = (long[]) yy2Var.Z;
        long j = jArr[iD];
        long j2 = jArr[iD + 1];
        ya4Var.K().notifyViewEntered(rgVar, i, new Rect((int) (j >> 32), (int) j, (int) (j2 >> 32), (int) j2));
    }
}
