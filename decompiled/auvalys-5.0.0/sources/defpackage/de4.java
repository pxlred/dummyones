package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class de4 {
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public final int a;
    public final long b;
    public final Object c;
    public final int d;
    public final hc5 e;
    public final py7 f;

    static {
        String str = ao9.a;
        g = Integer.toString(0, 36);
        h = Integer.toString(1, 36);
        i = Integer.toString(2, 36);
        j = Integer.toString(3, 36);
        k = Integer.toString(4, 36);
        l = Integer.toString(5, 36);
    }

    public de4(int i2, long j2, hc5 hc5Var, py7 py7Var, Object obj, int i3) {
        this.a = i2;
        this.b = j2;
        this.e = hc5Var;
        this.f = py7Var;
        this.c = obj;
        this.d = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static de4 a(int i2, Bundle bundle) {
        py7 py7Var;
        py7 py7Var2;
        int i3;
        int i4 = bundle.getInt(g, 0);
        long j2 = bundle.getLong(h, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(i);
        Object objB = null;
        hc5 hc5VarA = bundle2 == null ? null : hc5.a(bundle2);
        Bundle bundle3 = bundle.getBundle(l);
        if (bundle3 != null) {
            py7Var2 = py7.a(bundle3);
        } else {
            if (i4 == 0) {
                py7Var = null;
                i3 = bundle.getInt(k);
                if (i3 != 1) {
                    String str = j;
                    if (i3 == 2) {
                        Bundle bundle4 = bundle.getBundle(str);
                        if (bundle4 != null) {
                            objB = fc5.b(i2, bundle4);
                        }
                    } else if (i3 == 3) {
                        IBinder binder = bundle.getBinder(str);
                        if (binder != null) {
                            fm3 fm3VarA = tg0.a(binder);
                            cm3 cm3VarJ = fm3.j();
                            for (int i5 = 0; i5 < fm3VarA.size(); i5++) {
                                Bundle bundle5 = (Bundle) fm3VarA.get(i5);
                                bundle5.getClass();
                                cm3VarJ.c(fc5.b(i2, bundle5));
                            }
                            objB = cm3VarJ.f();
                        }
                    } else if (i3 != 4) {
                        w57.m();
                        return null;
                    }
                }
                return new de4(i4, j2, hc5VarA, py7Var, objB, i3);
            }
            py7Var2 = new py7(i4);
        }
        py7Var = py7Var2;
        i3 = bundle.getInt(k);
        if (i3 != 1) {
        }
        return new de4(i4, j2, hc5VarA, py7Var, objB, i3);
    }

    public static de4 b(int i2) {
        py7 py7Var = new py7("no error message provided", i2, Bundle.EMPTY);
        return new de4(py7Var.a, SystemClock.elapsedRealtime(), null, py7Var, null, 4);
    }

    public static de4 c(jd7 jd7Var, hc5 hc5Var) {
        xt2 xt2VarListIterator = jd7Var.listIterator(0);
        while (xt2VarListIterator.hasNext()) {
            d((fc5) xt2VarListIterator.next());
        }
        return new de4(0, SystemClock.elapsedRealtime(), hc5Var, null, fm3.k(jd7Var), 3);
    }

    public static void d(fc5 fc5Var) {
        w02.z("mediaId must not be empty", !TextUtils.isEmpty(fc5Var.a));
        wc5 wc5Var = fc5Var.d;
        w02.z("mediaMetadata must specify isBrowsable", wc5Var.r != null);
        w02.z("mediaMetadata must specify isPlayable", wc5Var.s != null);
    }
}
