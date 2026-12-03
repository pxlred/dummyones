package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class em implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ du9 Y;
    public final /* synthetic */ p74 Z;

    public /* synthetic */ em(du9 du9Var, p74 p74Var, byte b) {
        this.X = b;
        this.Y = du9Var;
        this.Z = p74Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        WindowInsets windowInsetsB;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        p74 p74Var = this.Z;
        du9 du9Var = this.Y;
        switch (b) {
            case 0:
                k75.Y(du9Var, p74Var);
                ((rg) du9Var.j0).L0 = true;
                int[] iArr = du9Var.u0;
                int i = iArr[0];
                int i2 = iArr[1];
                View view = du9Var.i0;
                view.getLocationOnScreen(iArr);
                long j = du9Var.v0;
                long jD = ((x64) obj).D();
                du9Var.v0 = jD;
                b0a b0aVar = du9Var.w0;
                if (b0aVar != null && ((i != iArr[0] || i2 != iArr[1] || !us3.a(j, jD)) && (windowInsetsB = du9Var.e(b0aVar).b()) != null)) {
                    view.dispatchApplyWindowInsets(windowInsetsB);
                    break;
                }
                break;
            case 1:
                View view2 = du9Var.i0;
                p46 p46Var = (p46) obj;
                rg rgVar = p46Var instanceof rg ? (rg) p46Var : null;
                if (rgVar != null) {
                    pm androidViewsHandler$ui = rgVar.getAndroidViewsHandler$ui();
                    androidViewsHandler$ui.getClass();
                    androidViewsHandler$ui.getHolderToLayoutNode().put(du9Var, p74Var);
                    androidViewsHandler$ui.addView(du9Var);
                    androidViewsHandler$ui.getLayoutNodeToHolder().put(p74Var, du9Var);
                    du9Var.setImportantForAccessibility(1);
                    au9.b(du9Var, new mg(rgVar, p74Var, rgVar, androidViewsHandler$ui));
                }
                if (view2.getParent() != du9Var) {
                    du9Var.addView(view2);
                    break;
                }
                break;
            default:
                k75.Y(du9Var, p74Var);
                break;
        }
        return dj9Var;
    }
}
