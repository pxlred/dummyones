package defpackage;

import android.content.Context;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class m15 {
    public static final HashMap a = new HashMap();

    public static aw2 a(Context context, String str) {
        aw2 aw2Var;
        Object tg7Var;
        context.getClass();
        HashMap map = a;
        synchronized (map) {
            try {
                Object obj = map.get(str);
                if (obj == null) {
                    int identifier = context.getResources().getIdentifier(str, "font", context.getPackageName());
                    obj = null;
                    if (identifier != 0) {
                        try {
                            List listAsList = Arrays.asList(m52.a(identifier, null, 14));
                            listAsList.getClass();
                            tg7Var = new ew2(listAsList);
                        } catch (Throwable th) {
                            tg7Var = new tg7(th);
                        }
                        if (!(tg7Var instanceof tg7)) {
                            obj = tg7Var;
                        }
                        obj = (aw2) obj;
                    }
                    map.put(str, obj);
                }
                aw2Var = (aw2) obj;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aw2Var;
    }
}
