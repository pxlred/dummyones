package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hb6 {
    public static final e86 a;
    public static volatile r12 b;
    public static final e86 c;
    public static bq d;
    public static qq5 e;

    static {
        bb6 bb6Var = bb6.X;
        bb6 bb6Var2 = bb6.Z;
        r12 r12Var = r12.h;
        a = n62.N(new ib6(bb6Var, bb6Var2, js5.r(bb6Var2, r12Var, false)));
        b = r12Var;
        c = n62.N(Boolean.FALSE);
    }

    public static za6 a() {
        return ((ib6) a.getValue()).c;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static qq5 b(qq5 qq5Var) {
        za6 za6VarA;
        List<String> list = lb6.g;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        for (String str : list) {
            str.getClass();
            arrayList.add(new gu6(str));
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                gu6 gu6Var = (gu6) obj;
                qq5Var.getClass();
                gu6Var.getClass();
                if (qq5Var.a.containsKey(gu6Var)) {
                    Boolean bool = (Boolean) qq5Var.c((gu6) arrayList.get(0));
                    Boolean bool2 = (Boolean) qq5Var.c((gu6) arrayList.get(1));
                    byte b2 = 2;
                    Boolean bool3 = (Boolean) qq5Var.c((gu6) arrayList.get(2));
                    Boolean bool4 = (Boolean) qq5Var.c((gu6) arrayList.get(3));
                    jz5 jz5Var = new jz5(bool, bool2, bool3, bool4);
                    r12 r12Var = b;
                    r12Var.getClass();
                    ek1 ek1Var = null;
                    if (bool != null || bool2 != null || bool3 != null || bool4 != null) {
                        za6 za6VarR = js5.r(js5.p(r12Var, false), r12Var, false);
                        boolean z = r12Var.a >= 33 && !r12Var.b && r12Var.c >= 192;
                        Boolean bool5 = Boolean.FALSE;
                        boolean z2 = (tt3.o0(bool, bool5) && z) ? false : (!tt3.o0(bool, Boolean.TRUE) || z) ? za6VarR.a : true;
                        za6VarA = za6.a(za6VarR, z2, tt3.o0(bool2, bool5) ? false : (!z2 || za6VarR.a) ? za6VarR.b : true, false, za6VarR.d && !tt3.o0(bool3, bool5), za6VarR.f && !tt3.o0(bool4, bool5), 468);
                        if (js5.B(za6VarA, r12Var).equals(js5.B(za6VarR, r12Var))) {
                            za6VarA = null;
                        }
                    }
                    z66 z66Var = new z66(za6VarA, arrayList, b2);
                    bq bqVar = d;
                    if (bqVar != null) {
                        rr5.Y(bqVar.b, null, null, new ys5(bqVar, z66Var, ek1Var, b2), 3);
                    }
                    if (za6VarA != null) {
                        Log.i("AuvalysPerf", "old switches kept as Kustom: " + jz5Var);
                    }
                    qq5 qq5Var2 = new qq5(new LinkedHashMap(qq5Var.a()), false);
                    z66Var.b(qq5Var2);
                    return qq5Var2;
                }
            }
        }
        return qq5Var;
    }

    public static void c(qq5 qq5Var) {
        e = qq5Var;
        bb6 bb6Var = (bb6) lb6.a.c.b(qq5Var);
        r12 r12Var = b;
        boolean zBooleanValue = ((Boolean) c.getValue()).booleanValue();
        bb6Var.getClass();
        r12Var.getClass();
        bb6 bb6VarP = bb6Var == bb6.X ? js5.p(r12Var, zBooleanValue) : bb6Var;
        List list = lb6.c;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Boolean bool = (Boolean) ((du6) it.next()).c.b(qq5Var);
            bool.getClass();
            arrayList.add(bool);
        }
        za6 za6VarB = bb6Var == bb6.i0 ? js5.B(new za6(((Boolean) arrayList.get(0)).booleanValue(), ((Boolean) arrayList.get(1)).booleanValue(), ((Boolean) arrayList.get(2)).booleanValue(), ((Boolean) arrayList.get(3)).booleanValue(), ((Boolean) arrayList.get(4)).booleanValue(), ((Boolean) arrayList.get(5)).booleanValue(), ((Boolean) arrayList.get(6)).booleanValue(), ((Boolean) arrayList.get(7)).booleanValue(), ((Boolean) arrayList.get(8)).booleanValue()), r12Var) : js5.r(bb6Var, r12Var, zBooleanValue);
        ib6 ib6Var = new ib6(bb6Var, bb6VarP, za6VarB);
        e86 e86Var = a;
        if (ib6Var.equals(e86Var.getValue())) {
            return;
        }
        e86Var.setValue(ib6Var);
        Log.i("AuvalysPerf", "performance mode: " + bb6Var + " -> " + bb6VarP + ", " + za6VarB);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static r12 d(Context context) {
        float refreshRate;
        Display.Mode[] supportedModes;
        Object systemService = context.getSystemService("activity");
        Float fValueOf = null;
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        Object systemService2 = context.getSystemService("display");
        DisplayManager displayManager = systemService2 instanceof DisplayManager ? (DisplayManager) systemService2 : null;
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null || (supportedModes = display.getSupportedModes()) == null) {
            refreshRate = display != null ? display.getRefreshRate() : 60.0f;
        } else {
            if (supportedModes.length != 0) {
                float refreshRate2 = supportedModes[0].getRefreshRate();
                int length = supportedModes.length - 1;
                if (1 <= length) {
                    int i = 1;
                    while (true) {
                        refreshRate2 = Math.max(refreshRate2, supportedModes[i].getRefreshRate());
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
                fValueOf = Float.valueOf(refreshRate2);
            }
            if (fValueOf != null) {
                refreshRate = fValueOf.floatValue();
            }
        }
        float f = refreshRate;
        int i2 = Build.VERSION.SDK_INT;
        return new r12(i2, activityManager != null ? activityManager.isLowRamDevice() : true, activityManager != null ? activityManager.getMemoryClass() : 0, memoryInfo.totalMem / 1048576, Runtime.getRuntime().availableProcessors(), f, i2 >= 31 ? Build.VERSION.MEDIA_PERFORMANCE_CLASS : 0);
    }
}
