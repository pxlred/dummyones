package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zk4 implements AccessibilityManager.AccessibilityStateChangeListener, pj8 {
    public final boolean X;
    public final boolean Y;
    public final e86 Z = n62.N(Boolean.FALSE);
    public final xk4 h0;
    public final wk4 i0;

    public zk4(boolean z, boolean z2, boolean z3) {
        this.X = z2;
        this.Y = z3;
        wk4 wk4Var = null;
        this.h0 = z ? new xk4() : null;
        if ((z2 || z3) && Build.VERSION.SDK_INT >= 33) {
            wk4Var = new wk4(this);
        }
        this.i0 = wk4Var;
    }

    public static boolean a(AccessibilityManager accessibilityManager) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16);
        int size = enabledAccessibilityServiceList.size();
        for (int i = 0; i < size; i++) {
            String settingsActivityName = enabledAccessibilityServiceList.get(i).getSettingsActivityName();
            if (settingsActivityName != null && rp8.R(settingsActivityName, "SwitchAccess", true)) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(AccessibilityManager accessibilityManager) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16);
        int size = enabledAccessibilityServiceList.size();
        for (int i = 0; i < size; i++) {
            String settingsActivityName = enabledAccessibilityServiceList.get(i).getSettingsActivityName();
            if (settingsActivityName != null && rp8.R(settingsActivityName, "VoiceAccess", true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    @Override // defpackage.pj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getValue() {
        boolean z;
        if (((Boolean) this.Z.getValue()).booleanValue()) {
            z = true;
            xk4 xk4Var = this.h0;
            if (xk4Var == null || !((Boolean) xk4Var.X.getValue()).booleanValue()) {
                boolean z2 = this.X;
                wk4 wk4Var = this.i0;
                if ((!z2 || wk4Var == null || !((Boolean) wk4Var.a.getValue()).booleanValue()) && (!this.Y || wk4Var == null || !((Boolean) wk4Var.b.getValue()).booleanValue())) {
                    z = false;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.Z.setValue(Boolean.valueOf(z));
    }
}
