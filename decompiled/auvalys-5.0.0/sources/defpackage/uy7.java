package defpackage;

import android.os.Bundle;
import android.os.SystemClock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uy7 {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final py7 d;

    static {
        String str = ao9.a;
        e = Integer.toString(0, 36);
        f = Integer.toString(1, 36);
        g = Integer.toString(2, 36);
        h = Integer.toString(3, 36);
    }

    public uy7(int i, Bundle bundle, long j, py7 py7Var) {
        w02.A(py7Var == null || i < 0);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (py7Var == null && i < 0) {
            py7Var = new py7(i);
        }
        this.d = py7Var;
    }

    public static uy7 a(Bundle bundle) {
        int i = bundle.getInt(e, -1);
        Bundle bundleK = ao9.k(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        py7 py7VarA = bundle2 != null ? py7.a(bundle2) : i != 0 ? new py7(i) : null;
        if (bundleK == null) {
            bundleK = Bundle.EMPTY;
        }
        return new uy7(i, bundleK, j, py7VarA);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(e, this.a);
        bundle.putBundle(f, this.b);
        bundle.putLong(g, this.c);
        py7 py7Var = this.d;
        if (py7Var != null) {
            bundle.putBundle(h, py7Var.b());
        }
        return bundle;
    }

    public uy7(int i, Bundle bundle) {
        this(i, bundle, SystemClock.elapsedRealtime(), null);
    }

    public uy7(int i) {
        this(i, Bundle.EMPTY);
    }
}
