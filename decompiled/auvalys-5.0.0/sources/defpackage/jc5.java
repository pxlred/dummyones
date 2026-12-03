package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jc5 {
    public static final Object b = new Object();
    public static final HashMap c = new HashMap();
    public final tc5 a;

    public jc5(Context context, String str, nh6 nh6Var, PendingIntent pendingIntent, fm3 fm3Var, fm3 fm3Var2, fm3 fm3Var3, gg6 gg6Var, Bundle bundle, Bundle bundle2, kc0 kc0Var, boolean z, boolean z2, int i) {
        synchronized (b) {
            HashMap map = c;
            if (map.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=" + str);
            }
            map.put(str, this);
        }
        this.a = new tc5(this, context, str, nh6Var, pendingIntent, fm3Var, fm3Var2, fm3Var3, gg6Var, bundle, bundle2, kc0Var, z, z2, i);
    }

    public final nh6 a() {
        return this.a.t.a;
    }
}
