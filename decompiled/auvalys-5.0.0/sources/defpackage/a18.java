package defpackage;

import android.content.Context;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class a18 {
    public static final HashMap a = new HashMap();

    public static String a(Context context) {
        Object tg7Var;
        context.getClass();
        n69 n69Var = aq.j0;
        try {
            tg7Var = (String) y76.D(context).e.T0(cz4.m);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = "default";
        }
        n69Var.getClass();
        return c(context, n69.v((String) tg7Var));
    }

    public static aq b(Context context, String str) {
        Object next;
        context.getClass();
        if (str == null) {
            return aq.l0;
        }
        dg2 dg2Var = aq.n0;
        dg2Var.getClass();
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (true) {
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            aq aqVar = (aq) next;
            if (aqVar.Z != null && tt3.o0(c(context, aqVar), str)) {
                break;
            }
        }
        return (aq) next;
    }

    public static String c(Context context, aq aqVar) {
        String str;
        Object tg7Var;
        context.getClass();
        HashMap map = a;
        synchronized (map) {
            try {
                Object obj = map.get(aqVar);
                if (obj == null) {
                    Integer num = aqVar.Z;
                    Object obj2 = null;
                    if (num != null) {
                        try {
                            tg7Var = context.getResources().getResourceEntryName(num.intValue());
                        } catch (Throwable th) {
                            tg7Var = new tg7(th);
                        }
                        if (!(tg7Var instanceof tg7)) {
                            obj2 = tg7Var;
                        }
                        obj2 = (String) obj2;
                    }
                    obj = obj2;
                    map.put(aqVar, obj);
                }
                str = (String) obj;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
