package defpackage;

import android.view.MotionEvent;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fm implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ du9 Y;

    public /* synthetic */ fm(du9 du9Var, byte b) {
        this.X = b;
        this.Y = du9Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        pm pmVar;
        boolean zDispatchTouchEvent;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        du9 du9Var = this.Y;
        switch (b) {
            case 0:
                du9Var.x0 = (h13) obj;
                return dj9Var;
            case 1:
                p46 p46Var = (p46) obj;
                rg rgVar = p46Var instanceof rg ? (rg) p46Var : null;
                if (rgVar != null && (pmVar = rgVar.V0) != null) {
                    pmVar.removeViewInLayout(du9Var);
                    eh9.T(pmVar.getLayoutNodeToHolder()).remove(pmVar.getHolderToLayoutNode().remove(du9Var));
                    du9Var.setImportantForAccessibility(0);
                }
                du9Var.removeAllViewsInLayout();
                return dj9Var;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                switch (motionEvent.getActionMasked()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = du9Var.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = du9Var.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
        }
    }
}
