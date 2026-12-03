package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hf1 implements Runnable, ComponentCallbacks2, ViewTreeObserver.OnWindowFocusChangeListener, ViewTreeObserver.OnGlobalLayoutListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public final /* synthetic */ if1 X;

    public hf1(if1 if1Var) {
        this.X = if1Var;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        if1 if1Var = this.X;
        if1Var.l = z;
        if (z) {
            if1Var.n = null;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.X.f(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if1 if1Var = this.X;
        if (if1Var.z) {
            if1Var.z = false;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        if1 if1Var = this.X;
        if1Var.g.a.clear();
        fg7 fg7Var = if1Var.h;
        synchronized (fg7Var) {
            fg7Var.a.c();
        }
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        if1 if1Var = this.X;
        if1Var.m = z;
        if (z && if1Var.l) {
            if1Var.n = null;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if1 if1Var = this.X;
        if1Var.g.a.clear();
        fg7 fg7Var = if1Var.h;
        synchronized (fg7Var) {
            fg7Var.a.c();
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        this.X.w.a.setValue(Boolean.valueOf(z));
    }

    @Override // java.lang.Runnable
    public final void run() {
        if1 if1Var = this.X;
        AccessibilityManager accessibilityManager = if1Var.k.a;
        boolean z = false;
        if (if1Var.y <= 0) {
            if1Var.C = false;
            accessibilityManager.removeAccessibilityStateChangeListener(this);
            accessibilityManager.removeTouchExplorationStateChangeListener(this);
            return;
        }
        if1Var.C = true;
        boolean zIsEnabled = accessibilityManager.isEnabled();
        if1Var.l = zIsEnabled;
        if (zIsEnabled && accessibilityManager.isTouchExplorationEnabled()) {
            z = true;
        }
        if1Var.m = z;
        if (if1Var.l) {
            if1Var.n = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }
}
