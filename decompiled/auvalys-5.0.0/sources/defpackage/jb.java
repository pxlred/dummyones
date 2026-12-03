package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jb {
    public static final jb a = new jb();
    public static final p34 b = o32.e(new a6((byte) 15));
    public static final sj8 c;
    public static volatile boolean d;
    public static final y67 e;

    static {
        sj8 sj8VarK = k75.k(ge2.X);
        c = sj8VarK;
        e = s22.k(sj8VarK);
    }

    public final synchronized List a(Context context) {
        List list;
        context.getClass();
        if (d) {
            return (List) c.getValue();
        }
        File file = new File(context.getApplicationContext().createDeviceProtectedStorageContext().getFilesDir(), "alarms/alarms.json");
        try {
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                parentFile = file;
            }
            t.w(parentFile);
            String strR = t.r(file);
            if (strR == null || (list = ((db) b.b(db.Companion.serializer(), strR)).b) == null) {
                list = ge2.X;
            }
        } catch (Exception e2) {
            Log.w("AuvalysAlarm", "alarm file unreadable, starting empty", e2);
            list = ge2.X;
        }
        sj8 sj8Var = c;
        sj8Var.getClass();
        sj8Var.n(null, list);
        d = true;
        return list;
    }

    public final synchronized List b(Context context, h13 h13Var) {
        List list;
        context.getClass();
        list = (List) h13Var.b(a(context));
        c.m(list);
        try {
            t.A(new File(context.getApplicationContext().createDeviceProtectedStorageContext().getFilesDir(), "alarms/alarms.json"), b.c(db.Companion.serializer(), new db(list)));
        } catch (Exception e2) {
            Log.w("AuvalysAlarm", "could not save alarms", e2);
        }
        return list;
    }
}
