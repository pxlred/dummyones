package defpackage;

import android.os.Build;
import android.os.LocaleList;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dg implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ rg Y;

    public /* synthetic */ dg(rg rgVar, byte b) {
        this.X = b;
        this.Y = rgVar;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        int i = 0;
        rg rgVar = this.Y;
        switch (b) {
            case 0:
                pm pmVar = rgVar.V0;
                if (pmVar != null) {
                    int childCount = pmVar.getChildCount();
                    while (i < childCount) {
                        View childAt = pmVar.getChildAt(i);
                        km kmVar = childAt instanceof km ? (km) childAt : null;
                        if (kmVar != null && kmVar.isLayoutRequested()) {
                            kmVar.layout(kmVar.getLeft(), kmVar.getTop(), kmVar.getRight(), kmVar.getBottom());
                        }
                        i++;
                    }
                }
                return dj9.a;
            case 1:
                if (Build.VERSION.SDK_INT > 28 && rgVar.isAttachedToWindow()) {
                    if (rg.R1 == null) {
                        kg kgVar = new kg((byte) 0);
                        rg.R1 = kgVar;
                        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                        try {
                            if (rg.N1 == null) {
                                rg.N1 = Class.forName("android.os.SystemProperties");
                            }
                            Method declaredMethod = rg.P1;
                            if (declaredMethod == null) {
                                StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                                Class cls = rg.N1;
                                declaredMethod = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                                rg.P1 = declaredMethod;
                            }
                            if (declaredMethod != null) {
                                declaredMethod.invoke(null, kgVar);
                            }
                        } catch (Throwable unused) {
                        }
                        StrictMode.setVmPolicy(vmPolicy);
                    }
                    lq5 lq5Var = rg.Q1;
                    synchronized (lq5Var) {
                        lq5Var.a(rgVar);
                    }
                }
                return dj9.a;
            case 2:
                Boolean bool = (Boolean) rgVar.x0.getValue();
                bool.getClass();
                return bool;
            case 3:
                LocaleList locales = rgVar.getConfiguration().getLocales();
                ww4 ww4Var = new ww4(new xw4(locales));
                if (locales.isEmpty()) {
                    ww4Var = new ww4(new xw4(LocaleList.getDefault()));
                }
                LocaleList localeList = ww4Var.a.a;
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                while (i < size) {
                    Locale locale = localeList.get(i);
                    locale.getClass();
                    arrayList.add(new uw4(locale));
                    i++;
                }
                return new vw4(arrayList);
            default:
                MotionEvent motionEvent = rgVar.s1;
                if (motionEvent != null) {
                    boolean z = r55.Z(9, 7, 8).contains(Integer.valueOf(motionEvent.getActionMasked())) || (motionEvent.getActionMasked() == 2 && Build.VERSION.SDK_INT >= 34 && motionEvent.getClassification() == 3);
                    MotionEvent motionEvent2 = rgVar.s1;
                    boolean z2 = motionEvent2 != null && motionEvent2.getButtonState() == 0;
                    if (z && z2) {
                        rgVar.t1 = SystemClock.uptimeMillis();
                        rgVar.post(rgVar.A1);
                    }
                }
                rgVar.G1.a();
                return dj9.a;
        }
    }
}
