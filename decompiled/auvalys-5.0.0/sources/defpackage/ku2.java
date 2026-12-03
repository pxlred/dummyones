package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ku2 extends kl5 implements iv2, ViewTreeObserver.OnGlobalFocusChangeListener {
    public ViewTreeObserver s0;
    public final ju2 t0;
    public final ju2 u0;

    /* JADX WARN: Type inference failed for: r0v0, types: [ju2] */
    /* JADX WARN: Type inference failed for: r0v1, types: [ju2] */
    public ku2() {
        final byte b = 0;
        this.t0 = new h13(this) { // from class: ju2
            public final /* synthetic */ ku2 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.h13
            public final Object b(Object obj) {
                byte b2 = b;
                dj9 dj9Var = dj9.a;
                ku2 ku2Var = this.Y;
                at0 at0Var = (at0) obj;
                switch (b2) {
                    case 0:
                        View viewG = y32.G(ku2Var);
                        if (!viewG.isFocused() && !viewG.hasFocus()) {
                            xu2 focusOwner = ((rg) eh9.B0(ku2Var)).getFocusOwner();
                            View viewZ = l6a.z(ku2Var);
                            Integer numC = su2.c(at0Var.a);
                            int[] iArr = new int[2];
                            viewZ.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            viewG.getLocationOnScreen(iArr2);
                            sv2 sv2VarA = a52.A(((zu2) focusOwner).c);
                            Rect rect = null;
                            qc7 qc7VarC = sv2VarA != null ? a52.C(sv2VarA) : null;
                            if (qc7VarC != null) {
                                int i = (int) qc7VarC.a;
                                int i2 = iArr[0];
                                int i3 = iArr2[0];
                                int i4 = (int) qc7VarC.b;
                                int i5 = iArr[1];
                                int i6 = iArr2[1];
                                rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) qc7VarC.c) + i2) - i3, (((int) qc7VarC.d) + i5) - i6);
                            }
                            if (!su2.b(viewG, numC, rect)) {
                                at0Var.b = true;
                                break;
                            }
                        }
                        break;
                    default:
                        y32.G(ku2Var);
                        break;
                }
                return dj9Var;
            }
        };
        final byte b2 = 1;
        this.u0 = new h13(this) { // from class: ju2
            public final /* synthetic */ ku2 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.h13
            public final Object b(Object obj) {
                byte b22 = b2;
                dj9 dj9Var = dj9.a;
                ku2 ku2Var = this.Y;
                at0 at0Var = (at0) obj;
                switch (b22) {
                    case 0:
                        View viewG = y32.G(ku2Var);
                        if (!viewG.isFocused() && !viewG.hasFocus()) {
                            xu2 focusOwner = ((rg) eh9.B0(ku2Var)).getFocusOwner();
                            View viewZ = l6a.z(ku2Var);
                            Integer numC = su2.c(at0Var.a);
                            int[] iArr = new int[2];
                            viewZ.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            viewG.getLocationOnScreen(iArr2);
                            sv2 sv2VarA = a52.A(((zu2) focusOwner).c);
                            Rect rect = null;
                            qc7 qc7VarC = sv2VarA != null ? a52.C(sv2VarA) : null;
                            if (qc7VarC != null) {
                                int i = (int) qc7VarC.a;
                                int i2 = iArr[0];
                                int i3 = iArr2[0];
                                int i4 = (int) qc7VarC.b;
                                int i5 = iArr[1];
                                int i6 = iArr2[1];
                                rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) qc7VarC.c) + i2) - i3, (((int) qc7VarC.d) + i5) - i6);
                            }
                            if (!su2.b(viewG, numC, rect)) {
                                at0Var.b = true;
                                break;
                            }
                        }
                        break;
                    default:
                        y32.G(ku2Var);
                        break;
                }
                return dj9Var;
            }
        };
    }

    @Override // defpackage.iv2
    public final void R(ev2 ev2Var) {
        ev2Var.e(false);
        ev2Var.d(this.t0);
        ev2Var.g(this.u0);
    }

    @Override // defpackage.kl5
    public final void j1() {
        ViewTreeObserver viewTreeObserver = l6a.z(this).getViewTreeObserver();
        this.s0 = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // defpackage.kl5
    public final void k1() {
        ViewTreeObserver viewTreeObserver = this.s0;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.s0 = null;
        l6a.z(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        boolean z;
        if (eh9.A0(this).r0 == null) {
            return;
        }
        View viewG = y32.G(this);
        xu2 focusOwner = ((rg) eh9.B0(this)).getFocusOwner();
        p46 p46VarB0 = eh9.B0(this);
        boolean z2 = true;
        if (view == null || view.equals(p46VarB0)) {
            z = false;
        } else {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                if (parent == viewG.getParent()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (view2 == null || view2.equals(p46VarB0)) {
            z2 = false;
        } else {
            for (ViewParent parent2 = view2.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                if (parent2 == viewG.getParent()) {
                    break;
                }
            }
            z2 = false;
        }
        if (z && z2) {
            return;
        }
        if (z2) {
            sv2 sv2VarR1 = r1();
            if (sv2VarR1.w1().a()) {
                return;
            }
            q42.O(sv2VarR1);
            return;
        }
        if (z && r1().w1().b()) {
            ((zu2) focusOwner).c(8, false, false);
        }
    }

    public final sv2 r1() {
        boolean z;
        if (!this.X.r0) {
            gq3.b("visitLocalDescendants called on an unattached node");
        }
        kl5 kl5Var = this.X;
        if ((kl5Var.h0 & 1024) != 0) {
            boolean z2 = false;
            for (kl5 kl5Var2 = kl5Var.j0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                if ((kl5Var2.Z & 1024) != 0) {
                    kl5 kl5VarT0 = kl5Var2;
                    dr5 dr5Var = null;
                    while (kl5VarT0 != null) {
                        if (kl5VarT0 instanceof sv2) {
                            sv2 sv2Var = (sv2) kl5VarT0;
                            if (z2) {
                                return sv2Var;
                            }
                            z = false;
                            z2 = true;
                        } else {
                            z = true;
                        }
                        if (z && (kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                            int i = 0;
                            for (kl5 kl5Var3 = ((c02) kl5VarT0).t0; kl5Var3 != null; kl5Var3 = kl5Var3.j0) {
                                if ((kl5Var3.Z & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        kl5VarT0 = kl5Var3;
                                    } else {
                                        if (dr5Var == null) {
                                            dr5Var = new dr5(new kl5[16]);
                                        }
                                        if (kl5VarT0 != null) {
                                            dr5Var.b(kl5VarT0);
                                            kl5VarT0 = null;
                                        }
                                        dr5Var.b(kl5Var3);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        kl5VarT0 = eh9.t0(dr5Var);
                    }
                }
            }
        }
        qi0.p("Could not find focus target of embedded view wrapper");
        return null;
    }
}
