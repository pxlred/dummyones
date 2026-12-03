package defpackage;

import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class v implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Window Y;

    public /* synthetic */ v(Window window, byte b) {
        this.X = b;
        this.Y = window;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        WindowManager.LayoutParams attributes;
        boolean z;
        byte b = this.X;
        Window window = this.Y;
        k42 k42Var = (k42) obj;
        switch (b) {
            case 0:
                k42Var.getClass();
                Float fValueOf = (window == null || (attributes = window.getAttributes()) == null) ? null : Float.valueOf(attributes.screenBrightness);
                if (window != null) {
                    WindowManager.LayoutParams attributes2 = window.getAttributes();
                    attributes2.screenBrightness = 1.0f;
                    window.setAttributes(attributes2);
                }
                return new e0(window, fValueOf, (byte) 0);
            default:
                k42Var.getClass();
                WeakHashMap weakHashMap = ys7.a;
                synchronized (weakHashMap) {
                    try {
                        Object ws7Var = weakHashMap.get(window);
                        if (ws7Var == null) {
                            ws7Var = new ws7();
                            weakHashMap.put(window, ws7Var);
                        }
                        ws7 ws7Var2 = (ws7) ws7Var;
                        int i = ws7Var2.a + 1;
                        ws7Var2.a = i;
                        z = i == 1;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    window.addFlags(8192);
                }
                return new ca(window, (byte) 16);
        }
    }
}
