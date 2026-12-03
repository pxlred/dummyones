package defpackage;

import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityManager$AccessibilityServicesStateChangeListener;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wk4 implements AccessibilityManager$AccessibilityServicesStateChangeListener {
    public final e86 a;
    public final e86 b;

    public wk4(zk4 zk4Var) {
        Boolean bool = Boolean.FALSE;
        this.a = n62.N(bool);
        this.b = n62.N(bool);
    }

    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        this.a.setValue(Boolean.valueOf(zk4.a(accessibilityManager)));
        this.b.setValue(Boolean.valueOf(zk4.b(accessibilityManager)));
    }
}
