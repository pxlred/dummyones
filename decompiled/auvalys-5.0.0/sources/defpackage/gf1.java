package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gf1 extends y0 {
    public final e86 q0;
    public boolean r0;

    public gf1(Context context) {
        super(context);
        this.q0 = n62.N(null);
    }

    @Override // defpackage.y0
    public final void a(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(420213850);
        int i2 = (b33Var.i(this) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            v13 v13Var = (v13) this.q0.getValue();
            if (v13Var == null) {
                b33Var.b0(-1238823553);
            } else {
                b33Var.b0(98585282);
                v13Var.l(b33Var, 0);
            }
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w0(this, i, (byte) 6);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.compose.ui.platform.ComposeView";
    }

    @Override // defpackage.y0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.r0;
    }

    public final void setContent(v13 v13Var) {
        this.r0 = true;
        this.q0.setValue(v13Var);
        if (isAttachedToWindow() || getComposeViewContext$ui() != null) {
            e();
        }
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
