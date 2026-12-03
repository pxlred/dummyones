package com.auvalys.music.feature.lockscreen;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import defpackage.bo4;
import defpackage.ce1;
import defpackage.e32;
import defpackage.e86;
import defpackage.hb6;
import defpackage.lo8;
import defpackage.td1;
import defpackage.th6;
import defpackage.ud1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class LockScreenActivity extends td1 {
    public static final /* synthetic */ int A0 = 0;
    public th6 z0;

    public final void i() {
        Display display;
        Object obj;
        if (Build.VERSION.SDK_INT >= 30 && (display = getDisplay()) != null) {
            Display.Mode mode = display.getMode();
            Display.Mode[] supportedModes = display.getSupportedModes();
            supportedModes.getClass();
            ArrayList arrayList = new ArrayList();
            for (Display.Mode mode2 : supportedModes) {
                if (mode2.getPhysicalWidth() == mode.getPhysicalWidth() && mode2.getPhysicalHeight() == mode.getPhysicalHeight()) {
                    arrayList.add(mode2);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    float refreshRate = ((Display.Mode) next).getRefreshRate();
                    do {
                        Object next2 = it.next();
                        float refreshRate2 = ((Display.Mode) next2).getRefreshRate();
                        if (Float.compare(refreshRate, refreshRate2) < 0) {
                            next = next2;
                            refreshRate = refreshRate2;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            Display.Mode mode3 = (Display.Mode) obj;
            if (mode3 == null) {
                return;
            }
            Window window = getWindow();
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.preferredDisplayModeId = mode3.getModeId();
            window.setAttributes(attributes);
        }
    }

    @Override // defpackage.td1, defpackage.sd1, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (Build.VERSION.SDK_INT >= 27) {
                setShowWhenLocked(true);
                setTurnScreenOn(false);
            } else {
                getWindow().addFlags(524288);
            }
            lo8.g(getWindow(), false);
            e86 e86Var = hb6.a;
            if (hb6.a().f) {
                i();
            }
        } catch (RuntimeException e) {
            Log.w("AuvalysLock", "window setup failed", e);
        }
        e32.e = new WeakReference(this);
        th6 th6Var = new th6(this);
        this.z0 = th6Var;
        ud1.a(this, new ce1(1738770646, true, new bo4(th6Var, this, (byte) 8)));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        e32.e = null;
        th6 th6Var = this.z0;
        if (th6Var != null) {
            th6Var.o();
        }
        this.z0 = null;
        super.onDestroy();
    }
}
