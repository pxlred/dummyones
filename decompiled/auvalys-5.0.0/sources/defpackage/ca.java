package defpackage;

import ai.onnxruntime.R;
import android.view.ActionMode;
import android.view.View;
import android.view.Window;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ca implements j42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ca(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.j42
    public final void a() {
        rb8 rb8Var;
        boolean z = false;
        switch (this.a) {
            case 0:
                z9 z9Var = ((v9) this.b).a;
                if (z9Var != null) {
                    z9Var.w.d(z9Var.x);
                    return;
                } else {
                    qi0.p("Launcher has not been initialized");
                    return;
                }
            case 1:
                j22 j22Var = (j22) this.b;
                j22Var.dismiss();
                j22Var.l0.f();
                return;
            case 2:
                so6 so6Var = (so6) this.b;
                so6Var.f();
                so6Var.setTag(R.id.view_tree_lifecycle_owner, null);
                so6Var.w0.removeViewImmediate(so6Var);
                return;
            case 3:
                ml mlVar = (ml) this.b;
                v98 v98Var = mlVar.e;
                dp5 dp5Var = v98Var.h;
                if (dp5Var != null) {
                    dp5Var.b();
                }
                v98Var.a();
                ActionMode actionMode = mlVar.h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                mlVar.h = null;
                return;
            case 4:
                pa0 pa0Var = (pa0) ((qa0) this.b).c.getValue();
                if (pa0Var != null) {
                    pa0Var.close();
                    return;
                }
                return;
            case 5:
                ((ot8) this.b).b.d(null);
                return;
            case 6:
                vz0 vz0Var = vz0.a;
                String str = ((fc5) this.b).a;
                str.getClass();
                synchronized (vz0Var) {
                    try {
                        vn vnVar = vz0.c;
                        synchronized (vnVar) {
                            rb8Var = (rb8) vnVar.get(str);
                        }
                        if (rb8Var != null && tt3.o0(vz0.f, str) && vz0.g && (rb8Var.d.getValue() instanceof e11)) {
                            yi8 yi8Var = vz0.e;
                            if (yi8Var != null) {
                                yi8Var.j(null);
                            }
                            vz0.e = null;
                            vz0.f = null;
                            rb8Var.d.n(null, b11.a);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                x32.d = false;
                return;
            case 7:
                ((b69) this.b).m();
                return;
            case 8:
                ((View) this.b).setKeepScreenOn(false);
                return;
            case 9:
                ((ha4) this.b).d = null;
                return;
            case DictionaryEntry.BASE_FORM /* 10 */:
                xa4 xa4Var = (xa4) this.b;
                eq2 eq2Var = xa4Var.c;
                if (eq2Var != null) {
                    eq2Var.X = false;
                }
                xa4Var.c = null;
                return;
            case DictionaryEntry.READING /* 11 */:
                ta4 ta4Var = (ta4) this.b;
                ta4Var.f = true;
                ta4Var.d = 0;
                ta4Var.b.X.remove(ta4Var);
                ta4 ta4Var2 = ta4Var.e;
                if (ta4Var2 != null) {
                    ta4Var2.b();
                }
                ta4Var.e = null;
                return;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                sl4 sl4Var = sl4.a;
                String str2 = (String) this.b;
                ConcurrentHashMap concurrentHashMap = sl4.c;
                Integer num = (Integer) concurrentHashMap.get(str2);
                int iIntValue = (num != null ? num.intValue() : 1) - 1;
                if (iIntValue > 0) {
                    concurrentHashMap.put(str2, Integer.valueOf(iIntValue));
                    return;
                }
                concurrentHashMap.remove(str2);
                ln4 ln4Var = ln4.a;
                gd7 gd7Var = fq4.a;
                ln4.g(fq4.b(2, new k52(str2, (byte) 19), "chat.unsub", null));
                if (!str2.equals("global")) {
                    sl4.b.remove(str2);
                }
                ln4.c("chat:".concat(str2));
                return;
            case 13:
                i38 i38Var = i38.a;
                f13 f13Var = (f13) this.b;
                f13Var.getClass();
                ArrayList arrayList = i38.c;
                arrayList.remove(f13Var);
                i38.d.setValue((f13) i81.L0(arrayList));
                return;
            case 14:
                rf6 rf6Var = rf6.a;
                e86 e86Var = rf6.c;
                if (e86Var.getValue() == this.b) {
                    e86Var.setValue(null);
                    return;
                }
                return;
            case 15:
                ((xa7) this.b).a();
                return;
            case 16:
                WeakHashMap weakHashMap = ys7.a;
                Window window = (Window) this.b;
                WeakHashMap weakHashMap2 = ys7.a;
                synchronized (weakHashMap2) {
                    ws7 ws7Var = (ws7) weakHashMap2.get(window);
                    if (ws7Var != null) {
                        int i = ws7Var.a;
                        if (i > 0) {
                            i--;
                            ws7Var.a = i;
                        }
                        z = i == 0;
                    }
                }
                if (z) {
                    window.clearFlags(8192);
                    return;
                }
                return;
            case 17:
                pv7 pv7Var = (pv7) this.b;
                pv7Var.l();
                pv7Var.m0.setValue(Boolean.FALSE);
                return;
            case 18:
                iv8 iv8Var = (iv8) this.b;
                yi8 yi8Var2 = iv8Var.f;
                if (yi8Var2 != null) {
                    yi8Var2.j(null);
                }
                qv8 qv8Var = (qv8) iv8Var.c.getValue();
                if (!(qv8Var instanceof pv8) || ((pv8) qv8Var).a.ordinal() < 5) {
                    iv8Var.a();
                    return;
                }
                return;
            case 19:
                ((oe9) this.b).j();
                return;
            default:
                u6 u6Var = u6.a;
                bq bqVar = (bq) this.b;
                bqVar.getClass();
                u6.c.setValue(Boolean.FALSE);
                g76 g76Var = u6.d;
                if (g76Var != null) {
                    boolean zBooleanValue = ((Boolean) g76Var.X).booleanValue();
                    f13 f13Var2 = (f13) g76Var.Y;
                    u6.d = null;
                    u6.c(bqVar, f13Var2, zBooleanValue);
                    return;
                }
                return;
        }
    }
}
