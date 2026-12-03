package defpackage;

import android.util.Log;
import android.view.Surface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mr0 {
    public static final my d = rw.u(0);
    public final Object a = new Object();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashSet c = new LinkedHashSet();

    public final lr0 a(Surface surface) {
        lr0 lr0Var;
        List listS1;
        surface.getClass();
        if (!surface.isValid()) {
            Log.w("CXCP", "registerSurface: Surface " + surface + " is invalid!");
        }
        synchronized (this.a) {
            try {
                lr0Var = new lr0(this, surface);
                Integer num = (Integer) this.b.get(surface);
                int iIntValue = (num != null ? num.intValue() : 0) + 1;
                this.b.put(surface, Integer.valueOf(iIntValue));
                listS1 = iIntValue == 1 ? i81.s1(this.c) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (listS1 != null) {
            Iterator it = listS1.iterator();
            while (it.hasNext()) {
                ((qm9) it.next()).c(surface);
            }
        }
        return lr0Var;
    }
}
