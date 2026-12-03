package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class p11 {
    public static final p34 a = o32.e(new h11((byte) 0));

    public static File a(Context context) {
        return new File(context.getApplicationContext().getFilesDir(), "chord");
    }

    public static ty0 b(Context context, String str) {
        Object tg7Var;
        Object tg7Var2;
        context.getClass();
        str.getClass();
        File file = new File(a(context), c(str).concat(".a.json"));
        try {
            tg7Var = file.isFile() ? kp2.A0(file, cx0.a) : null;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        String str2 = (String) tg7Var;
        if (str2 == null) {
            return null;
        }
        try {
            tg7Var2 = ((sy0) ty0.h.b(sy0.Companion.serializer(), str2)).a();
        } catch (Throwable th2) {
            tg7Var2 = new tg7(th2);
        }
        return (ty0) (tg7Var2 instanceof tg7 ? null : tg7Var2);
    }

    public static String c(String str) {
        ArrayList arrayList = new ArrayList(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '-' && cCharAt != '_') {
                cCharAt = '_';
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        return u06.n(rp8.A0(48, i81.Q0(arrayList, "", null, null, null, 62)), "-", Integer.toHexString(str.hashCode()));
    }

    public static void d(File file) {
        File[] fileArrListFiles = file.listFiles(new qn((byte) 2));
        if (fileArrListFiles != null && fileArrListFiles.length > 600) {
            Iterator it = i81.m1(rt.Z0(fileArrListFiles, new vv2((byte) 22)), fileArrListFiles.length - 600).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            File[] fileArrListFiles2 = file.listFiles();
            if (fileArrListFiles2 != null) {
                for (File file2 : fileArrListFiles2) {
                    String name = file2.getName();
                    name.getClass();
                    if (zp8.F(name, ".tmp", false) && jCurrentTimeMillis - file2.lastModified() > 60000) {
                        file2.delete();
                    }
                }
            }
        }
    }
}
