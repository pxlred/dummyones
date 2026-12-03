package defpackage;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lg extends kl5 implements we0, ow7, e54, h74, of9 {
    public final t0 s0;
    public final /* synthetic */ rg t0;

    public lg(rg rgVar) {
        this.t0 = rgVar;
        new n((Object) this, (byte) 5);
        new a6(this);
        this.s0 = new t0(this, (byte) 6);
    }

    @Override // defpackage.of9
    public final Object E() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // defpackage.e54
    public final boolean S(KeyEvent keyEvent) {
        du2 du2Var;
        int[] iArr = su2.a;
        long jY = i52.y(keyEvent);
        byte b = 5;
        if (q42.u(jY, 1116691496960L)) {
            du2Var = new du2(2);
        } else if (q42.u(jY, 1120986464256L)) {
            du2Var = new du2(1);
        } else if (q42.u(jY, 261993005056L)) {
            du2Var = new du2(keyEvent.isShiftPressed() ? 2 : 1);
        } else {
            du2Var = q42.u(jY, 94489280512L) ? new du2(4) : q42.u(jY, 90194313216L) ? new du2(3) : (q42.u(jY, 81604378624L) || q42.u(jY, 395136991232L)) ? new du2(5) : (q42.u(jY, 85899345920L) || q42.u(jY, 399431958528L)) ? new du2(6) : (q42.u(jY, 98784247808L) || q42.u(jY, 283467841536L) || q42.u(jY, 687194767360L)) ? new du2(7) : (q42.u(jY, 17179869184L) || q42.u(jY, 476741369856L)) ? new du2(8) : null;
        }
        if (du2Var != null) {
            int i = du2Var.a;
            if (i52.D(keyEvent) == 2) {
                rg rgVar = this.t0;
                sv2 sv2VarG = ((zu2) rgVar.getFocusOwner()).g();
                if (sv2VarG != null && sv2VarG.s0 && rgVar.t(i)) {
                    rgVar.getPlayNavigationSoundEffect$ui().l(du2Var, Boolean.valueOf(keyEvent.getRepeatCount() > 0));
                    return true;
                }
                Boolean boolF = ((zu2) rgVar.getFocusOwner()).f(i, rgVar.getEmbeddedViewFocusRect(), new t0(du2Var, b));
                if (boolF == null) {
                    return true;
                }
                if (boolF.booleanValue()) {
                    rgVar.getPlayNavigationSoundEffect$ui().l(du2Var, Boolean.valueOf(keyEvent.getRepeatCount() > 0));
                    return true;
                }
                if (i != 1 && i != 2) {
                    return false;
                }
                Integer numC = su2.c(i);
                int iIntValue = numC != null ? numC.intValue() : 2;
                FocusFinder focusFinder = FocusFinder.getInstance();
                View rootView = rgVar.getRootView();
                rootView.getClass();
                View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, rgVar.getView(), iIntValue);
                if (viewFindNextFocus == null || viewFindNextFocus.equals(rgVar)) {
                    return ((zu2) rgVar.getFocusOwner()).i(i);
                }
            }
        }
        return false;
    }

    @Override // defpackage.we0
    public final Object h0(yv5 yv5Var, r4 r4Var, fk1 fk1Var) {
        long jM0 = yv5Var.m0(0L);
        qc7 qc7Var = (qc7) r4Var.a();
        qc7 qc7VarJ = qc7Var != null ? qc7Var.j(jM0) : null;
        if (qc7VarJ != null) {
            this.t0.requestRectangleOnScreen(new Rect((int) qc7VarJ.a, (int) qc7VarJ.b, (int) qc7VarJ.c, (int) qc7VarJ.d), false);
        }
        return dj9.a;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        ud6 ud6VarS = x75Var.S(j);
        return e85Var.L0(ud6VarS.X, ud6VarS.Y, he2.X, this.s0, new z0(ud6VarS, (byte) 1));
    }

    @Override // defpackage.e54
    public final boolean z(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
    }
}
