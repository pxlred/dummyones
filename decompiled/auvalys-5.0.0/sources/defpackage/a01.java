package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class a01 {
    public static final nb8 a = new nb8(-72057594037927936L);
    public static final sw8 b = new sw8(new gs0((byte) 12));
    public static final sw8 c = new sw8(new gs0((byte) 13));
    public static final sw8 d = new sw8(new gs0((byte) 14));

    public static void a(w86 w86Var) {
        w86Var.j(12.0f, 10.4f);
        w86Var.d(14.2f, 10.4f, 15.6f, 11.4f, 15.6f, 12.9f);
        w86Var.d(15.6f, 13.9f, 14.7f, 14.4f, 14.7f, 15.2f);
        w86Var.d(14.7f, 16.0f, 16.7f, 16.8f, 16.7f, 18.8f);
        w86Var.d(16.7f, 21.2f, 14.6f, 22.8f, 12.0f, 22.8f);
        w86Var.d(9.4f, 22.8f, 7.3f, 21.2f, 7.3f, 18.8f);
        w86Var.d(7.3f, 16.8f, 9.3f, 16.0f, 9.3f, 15.2f);
        w86Var.d(9.3f, 14.4f, 8.4f, 13.9f, 8.4f, 12.9f);
        w86Var.d(8.4f, 11.4f, 9.8f, 10.4f, 12.0f, 10.4f);
        w86Var.c();
    }

    public static hl3 b(h13 h13Var, String str) {
        gl3 gl3Var = new gl3(str, 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        gl3Var.a("", 45.0f, 12.0f, 12.0f, 1.0f, 1.0f, 0.0f, 0.0f, ge2.X);
        h13Var.b(gl3Var);
        gl3Var.e();
        return gl3Var.d();
    }

    public static void c(w86 w86Var, float f, float f2) {
        float f3 = 12.0f - f2;
        w86Var.j(f3, f);
        w86Var.a(f2, f2, true, true, 12.0f + f2, f);
        w86Var.a(f2, f2, true, true, f3, f);
        w86Var.c();
    }

    public static hl3 d() {
        e86 e86Var = di3.a;
        int iOrdinal = di3.b().ordinal();
        if (iOrdinal == 0) {
            return (hl3) c.getValue();
        }
        if (iOrdinal == 1) {
            return (hl3) d.getValue();
        }
        if (iOrdinal == 2) {
            return (hl3) b.getValue();
        }
        k91.d();
        return null;
    }
}
