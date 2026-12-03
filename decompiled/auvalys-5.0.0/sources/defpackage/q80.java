package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class q80 {
    public static final List a = r55.Z("-wal", "-shm");
    public static final List b = r55.Z("zaneva-backup", "auralys-backup");
    public static final List c = r55.Z("zaneva.db", "auralys.db");

    public static String a(String str) {
        ArrayList arrayListB1 = i81.b1(r55.Y("auvalys.db"), c);
        int size = arrayListB1.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB1.get(i);
            i++;
            String str2 = (String) obj;
            if (str.equals(str2)) {
                return "auvalys.db";
            }
            for (String str3 : a) {
                if (str.equals(str2 + str3)) {
                    return u06.m("auvalys.db", str3);
                }
            }
        }
        return null;
    }
}
