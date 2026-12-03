package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class l67 {
    public static final String a;

    static {
        String str = ao9.a;
        a = Integer.toString(0, 36);
    }

    public static l67 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = j93.d;
            w02.A(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(j93.d, false) ? new j93(bundle.getBoolean(j93.e, false)) : new j93();
        }
        if (i == 1) {
            String str3 = ya6.c;
            w02.A(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(ya6.c, -1.0f);
            return f == -1.0f ? new ya6() : new ya6(f);
        }
        if (i == 2) {
            String str4 = cj8.d;
            w02.A(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(cj8.d, 5);
            float f2 = bundle.getFloat(cj8.e, -1.0f);
            return f2 == -1.0f ? new cj8(i2) : new cj8(f2, i2);
        }
        if (i != 3) {
            qi0.n(u06.k(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = b99.d;
        w02.A(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(b99.d, false) ? new b99(bundle.getBoolean(b99.e, false)) : new b99();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
