package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class x3 {
    public static final View.AccessibilityDelegate Z = new View.AccessibilityDelegate();
    public final View.AccessibilityDelegate X = Z;
    public final w3 Y = new w3(this);

    public n85 a(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.X.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new n85(accessibilityNodeProvider, (byte) 5);
        }
        return null;
    }

    public void b(View view, p4 p4Var) {
        this.X.onInitializeAccessibilityNodeInfo(view, p4Var.a);
    }
}
