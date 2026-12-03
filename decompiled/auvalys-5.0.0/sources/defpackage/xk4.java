package defpackage;

import android.view.accessibility.AccessibilityManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xk4 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public final e86 X = n62.N(Boolean.FALSE);

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.X.setValue(Boolean.valueOf(z));
    }
}
