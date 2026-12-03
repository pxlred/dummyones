package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qm2 {
    public static volatile qm2 a;
    public static final qm2 b;

    static {
        qm2 qm2Var = new qm2();
        Map map = Collections.EMPTY_MAP;
        b = qm2Var;
    }

    public static qm2 a() {
        qm2 qm2Var;
        uz6 uz6Var = uz6.c;
        qm2 qm2Var2 = a;
        if (qm2Var2 != null) {
            return qm2Var2;
        }
        synchronized (qm2.class) {
            try {
                qm2Var = a;
                if (qm2Var == null) {
                    Class cls = pm2.a;
                    qm2 qm2Var3 = null;
                    if (cls != null) {
                        try {
                            qm2Var3 = (qm2) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    qm2Var = qm2Var3 != null ? qm2Var3 : b;
                    a = qm2Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qm2Var;
    }
}
