package defpackage;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pm0 {
    public final Map a;
    public final Object b = new Object();
    public final LinkedHashMap c = new LinkedHashMap();
    public final bk0 d;

    public pm0(String str, Map map, Context context, x89 x89Var, yp0 yp0Var) {
        this.a = map;
        yp0Var.a(wp0.X, new x0((Object) this, (byte) 10));
        bk0 bk0VarA = a(str);
        if (bk0VarA != null) {
            this.d = bk0VarA;
        } else {
            qi0.o("Failed to load the default backend for ", om0.a(str), "! Available backends are ", map.keySet());
            throw null;
        }
    }

    public final bk0 a(String str) {
        str.getClass();
        synchronized (this.b) {
            try {
                bk0 bk0Var = (bk0) this.c.get(new om0(str));
                if (bk0Var != null) {
                    return bk0Var;
                }
                zp0 zp0Var = (zp0) this.a.get(new om0(str));
                bk0 bk0Var2 = zp0Var != null ? zp0Var.a : null;
                if (bk0Var2 != null) {
                    if (!str.equals("CXCP-Camera2")) {
                        throw new IllegalStateException(("Unexpected backend id! Expected " + om0.a(str) + " but it was actually " + om0.a("CXCP-Camera2")).toString());
                    }
                    this.c.put(new om0(str), bk0Var2);
                }
                return bk0Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
