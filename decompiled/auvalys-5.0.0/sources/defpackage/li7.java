package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class li7 {
    public static final rb2 a = new rb2(new e87((byte) 18), (byte) 0);
    public static final ng1 b = new ng1(new mc7((byte) 5));
    public static final xi7 c;
    public static final xi7 d;

    static {
        di7 di7Var = l91.u;
        c = new xi7(true, Float.NaN, k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), null, true);
        d = new xi7(false, Float.NaN, k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), null, true);
    }

    public static xi7 a(boolean z, float f, long j, p08 p08Var, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        boolean z2 = z;
        float f2 = (i & 2) != 0 ? Float.NaN : f;
        if ((i & 4) != 0) {
            j = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
        }
        long j2 = j;
        if ((i & 8) != 0) {
            p08Var = null;
        }
        p08 p08Var2 = p08Var;
        return (d72.b(f2, Float.NaN) && di9.a(j2, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u)) && p08Var2 == null) ? z2 ? c : d : new xi7(z2, f2, j2, p08Var2, true);
    }
}
