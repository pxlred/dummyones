package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jg7 {
    public df7 a;
    public wz6 b;
    public String d;
    public w83 e;
    public t77 g;
    public kg7 h;
    public kg7 i;
    public kg7 j;
    public long k;
    public long l;
    public fl m;
    public int c = -1;
    public tl2 f = new tl2((byte) 1);

    public static void b(kg7 kg7Var, String str) {
        if (kg7Var != null) {
            if (kg7Var.k0 != null) {
                qi0.m(str.concat(".body != null"));
                return;
            }
            if (kg7Var.l0 != null) {
                qi0.m(str.concat(".networkResponse != null"));
            } else if (kg7Var.m0 != null) {
                qi0.m(str.concat(".cacheResponse != null"));
            } else {
                if (kg7Var.n0 == null) {
                    return;
                }
                qi0.m(str.concat(".priorResponse != null"));
            }
        }
    }

    public final kg7 a() {
        int i = this.c;
        if (i < 0) {
            w57.b(this.c, "code < 0: ");
            return null;
        }
        df7 df7Var = this.a;
        if (df7Var == null) {
            qi0.p("request == null");
            return null;
        }
        wz6 wz6Var = this.b;
        if (wz6Var == null) {
            qi0.p("protocol == null");
            return null;
        }
        String str = this.d;
        if (str != null) {
            return new kg7(df7Var, wz6Var, str, i, this.e, this.f.k(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
        qi0.p("message == null");
        return null;
    }
}
