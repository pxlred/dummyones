package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ib1 {
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public final ey7 a;
    public final int b;
    public final int c;
    public final int d;
    public final Uri e;
    public final CharSequence f;
    public final Bundle g;
    public final bm3 h;
    public final boolean i;
    public final Object j;

    static {
        String str = ao9.a;
        k = Integer.toString(0, 36);
        l = Integer.toString(1, 36);
        m = Integer.toString(2, 36);
        n = Integer.toString(3, 36);
        o = Integer.toString(4, 36);
        p = Integer.toString(5, 36);
        q = Integer.toString(6, 36);
        r = Integer.toString(7, 36);
        s = Integer.toString(8, 36);
        t = Integer.toString(9, 36);
    }

    public ib1(ey7 ey7Var, int i, int i2, int i3, Uri uri, CharSequence charSequence, Bundle bundle, boolean z, bm3 bm3Var, Object obj) {
        this.a = ey7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = uri;
        this.f = charSequence;
        this.g = new Bundle(bundle);
        this.i = z;
        this.h = bm3Var;
        this.j = obj;
    }

    public static boolean b(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((ib1) list.get(i2)).h.b(0) == i) {
                return true;
            }
        }
        return false;
    }

    public static ib1 c(ey7 ey7Var) throws NumberFormatException {
        String str = ey7Var.b;
        Bundle bundle = ey7Var.c;
        if (!str.startsWith("androidx.media3.session.PLAYER_COMMAND_")) {
            int i = Integer.parseInt(str.substring(40));
            Object objK = k(i == 40010 ? 5 : 0, 9, bundle, "androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
            hb1 hb1Var = new hb1(0);
            hb1Var.d(new ey7(i), objK);
            return hb1Var.a();
        }
        int i2 = Integer.parseInt(str.substring(39));
        Object objK2 = k(l(i2), 9, bundle, "androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
        hb1 hb1Var2 = new hb1(0);
        w02.z("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", hb1Var2.b == null);
        hb1Var2.c = i2;
        hb1Var2.j = o(l(i2), objK2);
        return hb1Var2.a();
    }

    public static jd7 f(List list, fy7 fy7Var, jh6 jh6Var) {
        int i;
        cm3 cm3Var = new cm3(4);
        for (int i2 = 0; i2 < list.size(); i2++) {
            ib1 ib1Var = (ib1) list.get(i2);
            ey7 ey7Var = ib1Var.a;
            if ((ey7Var == null || !fy7Var.a.contains(ey7Var)) && ((i = ib1Var.b) == -1 || !jh6Var.a(i))) {
                if (ib1Var.i) {
                    ib1Var = new ib1(ib1Var.a, ib1Var.b, ib1Var.c, ib1Var.d, ib1Var.e, ib1Var.f, new Bundle(ib1Var.g), false, ib1Var.h, ib1Var.j);
                }
                cm3Var.c(ib1Var);
            } else {
                cm3Var.c(ib1Var);
            }
        }
        return cm3Var.f();
    }

    public static ib1 h(int i, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(k);
        ey7 ey7VarA = bundle2 == null ? null : ey7.a(bundle2);
        int i2 = bundle.getInt(l, -1);
        int i3 = bundle.getInt(m, 0);
        CharSequence charSequence = bundle.getCharSequence(n, "");
        Bundle bundleK = ao9.k(bundle.getBundle(o));
        boolean z = i < 3 || bundle.getBoolean(p, true);
        Uri uri = (Uri) bundle.getParcelable(q);
        int i4 = bundle.getInt(r, 0);
        int[] intArray = bundle.getIntArray(s);
        hb1 hb1Var = new hb1(i4, i3);
        String str = t;
        if (ey7VarA != null) {
            hb1Var.d(ey7VarA, k(ey7VarA.a == 40010 ? 5 : 0, i, bundle, str));
        }
        if (i2 != -1) {
            Object objK = k(l(i2), i, bundle, str);
            w02.z("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", hb1Var.b == null);
            hb1Var.c = i2;
            hb1Var.j = o(l(i2), objK);
        }
        if (uri != null && (Objects.equals(uri.getScheme(), "content") || Objects.equals(uri.getScheme(), "android.resource"))) {
            hb1Var.b(uri);
        }
        hb1Var.f = charSequence;
        if (bundleK == null) {
            bundleK = Bundle.EMPTY;
        }
        hb1Var.g = new Bundle(bundleK);
        hb1Var.h = z;
        if (intArray == null) {
            intArray = new int[]{6};
        }
        w02.A(intArray.length != 0);
        bm3 bm3Var = bm3.Z;
        hb1Var.i = intArray.length == 0 ? bm3.Z : new bm3(Arrays.copyOf(intArray, intArray.length));
        return hb1Var.a();
    }

    public static jd7 i(List list, boolean z, boolean z2, int i) {
        int iB;
        if (list.isEmpty()) {
            xt2 xt2Var = fm3.Y;
            return jd7.i0;
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ib1 ib1Var = (ib1) list.get(i4);
            boolean z3 = ib1Var.i;
            bm3 bm3Var = ib1Var.h;
            if (z3 && ib1Var.a()) {
                int i5 = 0;
                while (true) {
                    if (i5 >= bm3Var.Y || (iB = bm3Var.b(i5)) == 6) {
                        break;
                    }
                    if (z && i2 == -1 && iB == 2) {
                        i2 = i4;
                        break;
                    }
                    if (z2 && i3 == -1 && iB == 3) {
                        i3 = i4;
                        break;
                    }
                    i5++;
                }
            }
        }
        cm3 cm3VarJ = fm3.j();
        if (i2 != -1) {
            cm3VarJ.c(((ib1) list.get(i2)).d(2, i));
        }
        if (i3 != -1) {
            cm3VarJ.c(((ib1) list.get(i3)).d(3, i));
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            ib1 ib1Var2 = (ib1) list.get(i6);
            if (ib1Var2.i && ib1Var2.a() && i6 != i2 && i6 != i3 && ib1Var2.h.a(6)) {
                cm3VarJ.c(ib1Var2.d(6, i));
            }
        }
        return cm3VarJ.f();
    }

    public static jd7 j(List list, jh6 jh6Var, Bundle bundle) {
        if (list.isEmpty()) {
            xt2 xt2Var = fm3.Y;
            return jd7.i0;
        }
        boolean zA = jh6Var.a.a(7, 6);
        boolean zA2 = jh6Var.a.a(9, 8);
        boolean z = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z2 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        int i = (zA || z) ? -1 : 0;
        int i2 = (zA2 || z2) ? -1 : i == 0 ? 1 : 0;
        cm3 cm3VarJ = fm3.j();
        for (int i3 = 0; i3 < list.size(); i3++) {
            ib1 ib1Var = (ib1) list.get(i3);
            if (i3 == i) {
                if (i2 == -1) {
                    cm3VarJ.c(ib1Var.e(new bm3(new int[]{2, 6})));
                } else {
                    cm3VarJ.c(ib1Var.e(new bm3(new int[]{2, 3, 6})));
                }
            } else if (i3 == i2) {
                cm3VarJ.c(ib1Var.e(new bm3(new int[]{3, 6})));
            } else {
                cm3VarJ.c(ib1Var.e(new bm3(new int[]{6})));
            }
        }
        return cm3VarJ.f();
    }

    public static Object k(int i, int i2, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return null;
        }
        switch (i) {
            case 5:
                Bundle bundle2 = bundle.getBundle(str);
                bundle2.getClass();
                break;
            case 6:
                Bundle bundle3 = bundle.getBundle(str);
                bundle3.getClass();
                break;
            case 7:
                Bundle bundle4 = bundle.getBundle(str);
                bundle4.getClass();
                break;
            case 8:
                Bundle bundle5 = bundle.getBundle(str);
                bundle5.getClass();
                break;
        }
        return null;
    }

    public static int l(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 5) {
            return 1;
        }
        if (i == 10) {
            return 2;
        }
        if (i == 19) {
            return 7;
        }
        if (i == 24) {
            return 4;
        }
        if (i == 29) {
            return 8;
        }
        if (i == 31) {
            return 6;
        }
        switch (i) {
            case 13:
                return 4;
            case 14:
                return 3;
            case 15:
                return 2;
            default:
                return 0;
        }
    }

    public static boolean m(String str) {
        return str.startsWith("androidx.media3.session.PLAYER_COMMAND_") || str.startsWith("androidx.media3.session.SESSION_COMMAND_");
    }

    public static Object o(int i, Object obj) {
        if (obj == null) {
            return null;
        }
        switch (i) {
            case 1:
                if (obj instanceof Integer) {
                    obj = Long.valueOf(((Integer) obj).longValue());
                }
                w02.z("Parameter has incorrect type.", obj instanceof Long);
                break;
            case 2:
                w02.z("Parameter has incorrect type.", obj instanceof Integer);
                break;
            case 3:
                w02.z("Parameter has incorrect type.", obj instanceof Boolean);
                break;
            case 4:
                if (obj instanceof Double) {
                    obj = Float.valueOf(((Double) obj).floatValue());
                }
                w02.z("Parameter has incorrect type.", obj instanceof Float);
                break;
            case 5:
                w02.z("Parameter has incorrect type.", obj instanceof l67);
                break;
            case 6:
                w02.z("Parameter has incorrect type.", obj instanceof fc5);
                break;
            case 7:
                w02.z("Parameter has incorrect type.", obj instanceof wc5);
                break;
            case 8:
                w02.z("Parameter has incorrect type.", obj instanceof bd9);
                break;
        }
        return null;
    }

    public final boolean a() {
        Object obj = this.j;
        ey7 ey7Var = this.a;
        if (ey7Var != null) {
            int i = ey7Var.a;
            if (i != 0) {
                return i == 40010 && obj != null;
            }
            return true;
        }
        int i2 = this.b;
        if (i2 != 19) {
            if (i2 != 24) {
                if (i2 != 29 && i2 != 31) {
                    switch (i2) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case DictionaryEntry.READING /* 11 */:
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                        case 14:
                            break;
                        case 5:
                        case DictionaryEntry.BASE_FORM /* 10 */:
                        case 13:
                        case 15:
                            break;
                        default:
                            return false;
                    }
                }
            }
            return true;
        }
        return obj != null;
    }

    public final ib1 d(int i, int i2) {
        String str;
        ey7 ey7Var = this.a;
        if (ey7Var != null && ey7Var.a == 0) {
            return e(new bm3(new int[]{i}));
        }
        Bundle bundle = Bundle.EMPTY;
        if (this.j != null) {
            bundle = new Bundle();
            p("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", i2, bundle);
        }
        if (ey7Var != null) {
            str = "androidx.media3.session.SESSION_COMMAND_" + ey7Var.a;
        } else {
            str = "androidx.media3.session.PLAYER_COMMAND_" + this.b;
        }
        return new ib1(new ey7(str, bundle), -1, this.c, this.d, this.e, this.f, this.g, this.i, new bm3(new int[]{i}), null);
    }

    public final ib1 e(bm3 bm3Var) {
        if (this.h.equals(bm3Var)) {
            return this;
        }
        return new ib1(this.a, this.b, this.c, this.d, this.e, this.f, new Bundle(this.g), this.i, bm3Var, this.j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ib1)) {
            return false;
        }
        ib1 ib1Var = (ib1) obj;
        return Objects.equals(this.a, ib1Var.a) && this.b == ib1Var.b && this.c == ib1Var.c && this.d == ib1Var.d && Objects.equals(this.e, ib1Var.e) && TextUtils.equals(this.f, ib1Var.f) && this.i == ib1Var.i && this.h.equals(ib1Var.h) && Objects.equals(this.j, ib1Var.j);
    }

    public final void g(nh6 nh6Var) {
        if (this.i) {
            Object obj = this.j;
            int i = this.b;
            if (i == 19) {
                if (obj != null) {
                    nh6Var.k0((wc5) obj);
                    return;
                }
                return;
            }
            if (i == 24) {
                if (obj != null) {
                    nh6Var.f(((Float) obj).floatValue());
                    return;
                } else if (nh6Var.C() == 0.0f) {
                    nh6Var.a0();
                    return;
                } else {
                    nh6Var.y0();
                    return;
                }
            }
            if (i == 29) {
                if (obj != null) {
                    nh6Var.N((bd9) obj);
                    return;
                }
                return;
            }
            if (i == 31) {
                if (obj != null) {
                    nh6Var.q0((fc5) obj);
                    return;
                }
                return;
            }
            switch (i) {
                case 1:
                    if (obj == null) {
                        nh6Var.V(!nh6Var.s());
                        break;
                    } else {
                        nh6Var.V(((Boolean) obj).booleanValue());
                        break;
                    }
                case 2:
                    nh6Var.c();
                    break;
                case 3:
                    nh6Var.stop();
                    break;
                case 4:
                    nh6Var.D();
                    break;
                case 5:
                    if (obj != null) {
                        nh6Var.P(((Long) obj).longValue());
                        break;
                    }
                    break;
                case 6:
                    nh6Var.B();
                    break;
                case 7:
                    nh6Var.S();
                    break;
                case 8:
                    nh6Var.c0();
                    break;
                case 9:
                    nh6Var.F0();
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    if (obj != null) {
                        nh6Var.W(((Integer) obj).intValue());
                        break;
                    }
                    break;
                case DictionaryEntry.READING /* 11 */:
                    nh6Var.H0();
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    nh6Var.G0();
                    break;
                case 13:
                    if (obj != null) {
                        nh6Var.g(((Float) obj).floatValue());
                        break;
                    }
                    break;
                case 14:
                    if (obj == null) {
                        nh6Var.u(!nh6Var.B0());
                        break;
                    } else {
                        nh6Var.u(((Boolean) obj).booleanValue());
                        break;
                    }
                case 15:
                    if (obj != null) {
                        nh6Var.n0(((Integer) obj).intValue());
                        break;
                    }
                    break;
            }
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), this.f, Boolean.valueOf(this.i), this.e, this.h, this.j);
    }

    public final Bundle n(int i) {
        Bundle bundle = new Bundle();
        ey7 ey7Var = this.a;
        if (ey7Var != null) {
            bundle.putBundle(k, ey7Var.b());
        }
        int i2 = this.b;
        if (i2 != -1) {
            bundle.putInt(l, i2);
        }
        int i3 = this.c;
        if (i3 != 0) {
            bundle.putInt(r, i3);
        }
        int i4 = this.d;
        if (i4 != 0) {
            bundle.putInt(m, i4);
        }
        CharSequence charSequence = this.f;
        if (charSequence != "") {
            bundle.putCharSequence(n, charSequence);
        }
        Bundle bundle2 = this.g;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(o, bundle2);
        }
        Uri uri = this.e;
        if (uri != null) {
            bundle.putParcelable(q, uri);
        }
        boolean z = this.i;
        if (!z) {
            bundle.putBoolean(p, z);
        }
        bm3 bm3Var = this.h;
        if (bm3Var.Y != 1 || bm3Var.b(0) != 6) {
            bundle.putIntArray(s, Arrays.copyOfRange(bm3Var.X, 0, bm3Var.Y));
        }
        if (this.j != null) {
            p(t, i, bundle);
        }
        return bundle;
    }

    public final void p(String str, int i, Bundle bundle) {
        ey7 ey7Var = this.a;
        int iL = ey7Var != null ? ey7Var.a == 40010 ? 5 : 0 : l(this.b);
        Object obj = this.j;
        switch (iL) {
            case 1:
                bundle.putLong(str, ((Long) obj).longValue());
                break;
            case 2:
                bundle.putInt(str, ((Integer) obj).intValue());
                break;
            case 3:
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
                break;
            case 4:
                bundle.putFloat(str, ((Float) obj).floatValue());
                break;
            case 5:
                bundle.putBundle(str, ((l67) obj).c());
                break;
            case 6:
                bundle.putBundle(str, ((fc5) obj).c(i, false));
                break;
            case 7:
                bundle.putBundle(str, ((wc5) obj).c(i));
                break;
            case 8:
                bundle.putBundle(str, ((bd9) obj).c());
                break;
        }
    }
}
