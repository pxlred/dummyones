package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mg extends x3 {
    public final /* synthetic */ rg h0;
    public final /* synthetic */ p74 i0;
    public final /* synthetic */ rg j0;
    public final /* synthetic */ pm k0;

    public mg(rg rgVar, p74 p74Var, rg rgVar2, pm pmVar) {
        this.h0 = rgVar;
        this.i0 = p74Var;
        this.j0 = rgVar2;
        this.k0 = pmVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    @Override // defpackage.x3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, p4 p4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = p4Var.a;
        this.X.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        rg rgVar = this.h0;
        zg zgVar = rgVar.E0;
        if (zgVar.q()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        p74 p74Var = this.i0;
        p74 p74VarU = p74Var.u();
        while (true) {
            if (p74VarU == null) {
                p74VarU = null;
                break;
            } else if (p74VarU.J0.g(8)) {
                break;
            } else {
                p74VarU = p74VarU.u();
            }
        }
        Integer numValueOf = p74VarU != null ? Integer.valueOf(p74VarU.Y) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == rgVar.getSemanticsOwner().a().f) {
                numValueOf = -1;
            }
        }
        int iIntValue = numValueOf.intValue();
        p4Var.b = iIntValue;
        rg rgVar2 = this.j0;
        accessibilityNodeInfo.setParent(rgVar2, iIntValue);
        int i = p74Var.Y;
        int iD = zgVar.D0.d(i, -1);
        pm pmVar = this.k0;
        if (iD != -1) {
            km kmVarA0 = a52.a0(pmVar, iD);
            if (kmVarA0 != null) {
                accessibilityNodeInfo.setTraversalBefore(kmVarA0);
            } else {
                accessibilityNodeInfo.setTraversalBefore(rgVar2, iD);
            }
            rgVar.b(i, accessibilityNodeInfo, zgVar.F0);
        }
        int iD2 = zgVar.E0.d(i, -1);
        if (iD2 != -1) {
            km kmVarA02 = a52.a0(pmVar, iD2);
            if (kmVarA02 != null) {
                accessibilityNodeInfo.setTraversalAfter(kmVarA02);
            } else {
                accessibilityNodeInfo.setTraversalAfter(rgVar2, iD2);
            }
            rgVar.b(i, accessibilityNodeInfo, zgVar.G0);
        }
    }
}
