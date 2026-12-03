package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gb7 {
    public static final hl3 a;
    public static final hl3 b;
    public static final hl3 c;
    public static final hl3 d;

    static {
        gl3 gl3Var = new gl3("recognition_mic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        a(gl3Var, new n07((byte) 24));
        b(gl3Var, new n07((byte) 25));
        gl3Var.d();
        gl3 gl3Var2 = new gl3("recognition_history", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var2, new n07((byte) 21));
        a = gl3Var2.d();
        gl3 gl3Var3 = new gl3("recognition_trash", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var3, new n07((byte) 22));
        b = gl3Var3.d();
        gl3 gl3Var4 = new gl3("recognition_clear_all", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var4, new n07((byte) 23));
        c = gl3Var4.d();
        gl3 gl3Var5 = new gl3("recognition_note", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var5, new n07((byte) 19));
        a(gl3Var5, new n07((byte) 20));
        d = gl3Var5.d();
    }

    public static void a(gl3 gl3Var, h13 h13Var) {
        gl3.c(gl3Var, um2.f(h13Var).a, 0, new nb8(-72057594037927936L), null, 0.0f, 0, 0, 4.0f, 14336);
    }

    public static void b(gl3 gl3Var, h13 h13Var) {
        gl3.c(gl3Var, um2.f(h13Var).a, 0, null, new nb8(-72057594037927936L), 1.9f, 1, 1, 4.0f, 14336);
    }
}
