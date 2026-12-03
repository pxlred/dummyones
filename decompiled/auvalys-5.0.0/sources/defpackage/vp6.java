package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class vp6 {
    public static final hl3 a;
    public static final hl3 b;
    public static final hl3 c;
    public static final hl3 d;
    public static final hl3 e;
    public static final hl3 f;
    public static final hl3 g;

    static {
        gl3 gl3Var = new gl3("redo", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var, new vg6((byte) 23));
        a = gl3Var.d();
        gl3 gl3Var2 = new gl3("share_up", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var2, new vg6((byte) 27));
        b = gl3Var2.d();
        gl3 gl3Var3 = new gl3("text", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var3, new vg6((byte) 26));
        gl3Var3.d();
        gl3 gl3Var4 = new gl3("sticker", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var4, new up6((byte) 0));
        gl3Var4.d();
        gl3 gl3Var5 = new gl3("mirror", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var5, new vg6((byte) 28));
        c = gl3Var5.d();
        gl3 gl3Var6 = new gl3("edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var6, new vg6((byte) 29));
        d = gl3Var6.d();
        gl3 gl3Var7 = new gl3("brush", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var7, new up6((byte) 1));
        gl3Var7.d();
        gl3 gl3Var8 = new gl3("portrait", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var8, new vg6((byte) 24));
        e = gl3Var8.d();
        gl3 gl3Var9 = new gl3("landscape", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var9, new up6((byte) 2));
        f = gl3Var9.d();
        gl3 gl3Var10 = new gl3("square_shape", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        b(gl3Var10, new vg6((byte) 25));
        g = gl3Var10.d();
    }

    public static hl3 a() {
        e86 e86Var = di3.a;
        if (di3.b() != gi3.Z) {
            return tq1.s;
        }
        hl3 hl3VarX = n62.x("replay");
        return hl3VarX == null ? tq1.s : hl3VarX;
    }

    public static void b(gl3 gl3Var, h13 h13Var) {
        gl3.c(gl3Var, um2.f(h13Var).a, 0, null, new nb8(-72057594037927936L), 2.2f, 1, 1, 4.0f, 14336);
    }
}
