package defpackage;

import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class dl9 {
    public static final List a = r55.Z("youtube.com", "googleapis.com", "google.com");

    public static String a(String str) {
        zg3 zg3VarC;
        String string = rp8.D0(str).toString();
        if (string != null) {
            if (string.length() <= 0 || string.length() > 4096) {
                string = null;
            }
            if (string != null) {
                try {
                    yg3 yg3Var = new yg3();
                    yg3Var.f(null, string);
                    zg3VarC = yg3Var.c();
                } catch (IllegalArgumentException unused) {
                    zg3VarC = null;
                }
                if (zg3VarC != null && tt3.o0(zg3VarC.a, "https") && zg3VarC.e == 443 && zg3VarC.b.length() <= 0 && zg3VarC.c.length() <= 0) {
                    String lowerCase = zg3VarC.d.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    List<String> list = a;
                    if (list == null || !list.isEmpty()) {
                        for (String str2 : list) {
                            if (!lowerCase.equals(str2)) {
                                if (zp8.F(lowerCase, "." + str2, false)) {
                                }
                            }
                            return zg3VarC.h;
                        }
                    }
                }
            }
        }
        return null;
    }
}
