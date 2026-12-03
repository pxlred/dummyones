package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class kd2 {
    public static final zg9 a;
    public static final zg9 b;
    public static final zg9 c;

    static {
        iq1 iq1Var = new iq1(0.4f, 0.0f, 0.6f, 1.0f);
        a = new zg9(120, 0, ec2.a);
        b = new zg9(150, 0, iq1Var);
        c = new zg9(120, 0, iq1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0009 A[PHI: r1
      0x0009: PHI (r1v3 zg9) = (r1v0 zg9), (r1v0 zg9), (r1v0 zg9), (r1v4 zg9), (r1v4 zg9), (r1v4 zg9), (r1v4 zg9) binds: [B:19:0x0022, B:22:0x0027, B:28:0x0033, B:5:0x0007, B:8:0x000d, B:11:0x0012, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(um umVar, float f, ws3 ws3Var, ws3 ws3Var2, vt8 vt8Var) {
        zg9 zg9Var;
        zg9 zg9Var2 = null;
        if (ws3Var2 != null) {
            boolean z = ws3Var2 instanceof gv6;
            zg9Var = a;
            if (z || (ws3Var2 instanceof w82) || (ws3Var2 instanceof ff3) || (ws3Var2 instanceof nu2)) {
                zg9Var2 = zg9Var;
            }
        } else if (ws3Var != null) {
            boolean z2 = ws3Var instanceof gv6;
            zg9Var = b;
            if (!z2 && !(ws3Var instanceof w82)) {
                if (ws3Var instanceof ff3) {
                    zg9Var2 = c;
                } else if (ws3Var instanceof nu2) {
                }
            }
        }
        zg9 zg9Var3 = zg9Var2;
        jm1 jm1Var = jm1.X;
        if (zg9Var3 != null) {
            Object objB = um.b(umVar, new d72(f), zg9Var3, null, null, vt8Var, 12);
            if (objB == jm1Var) {
                return objB;
            }
        } else {
            Object objG = umVar.g(vt8Var, new d72(f));
            if (objG == jm1Var) {
                return objG;
            }
        }
        return dj9.a;
    }
}
