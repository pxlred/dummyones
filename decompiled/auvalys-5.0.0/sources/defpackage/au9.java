package defpackage;

import ai.onnxruntime.R;
import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class au9 {
    public static final /* synthetic */ int a = 0;

    static {
        new WeakHashMap();
    }

    public static boolean a(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = zt9.d;
            zt9 zt9Var = (zt9) view.getTag(R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            if (zt9Var == null) {
                zt9Var = new zt9();
                zt9Var.a = null;
                zt9Var.b = null;
                zt9Var.c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, zt9Var);
            }
            WeakReference weakReference2 = zt9Var.c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                zt9Var.c = new WeakReference(keyEvent);
                SparseArray sparseArray = zt9Var.b;
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    zt9Var.b = sparseArray;
                }
                if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
                    sparseArray.removeAt(iIndexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    df5.b();
                    return false;
                }
            }
        }
        return false;
    }

    public static void b(ViewGroup viewGroup, x3 x3Var) {
        if (viewGroup.getImportantForAccessibility() == 0) {
            viewGroup.setImportantForAccessibility(1);
        }
        viewGroup.setAccessibilityDelegate(x3Var.Y);
    }
}
