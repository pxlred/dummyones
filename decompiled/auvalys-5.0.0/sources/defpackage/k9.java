package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k9 {
    public final vf a;
    public final Set b;
    public uv9 c;
    public final lw9 d;

    public k9(vf vfVar, Set set, im1 im1Var, t0 t0Var) {
        vfVar.getClass();
        im1Var.getClass();
        this.a = vfVar;
        this.b = set;
        ww1 ww1Var = ta2.Y;
        this.d = new lw9(im1Var, o32.b0(1, xa2.SECONDS), new r4(t0Var, this, (byte) 2));
        rr5.Y(im1Var, null, null, new j9(this, null, (byte) 0), 3);
    }

    public final pr5 a() {
        lw9 lw9Var = this.d;
        synchronized (lw9Var.d) {
            try {
                if (lw9Var.g) {
                    return null;
                }
                int i = lw9Var.e + 1;
                lw9Var.e = i;
                if (i == 1) {
                    yi8 yi8Var = lw9Var.f;
                    if (yi8Var != null) {
                        yi8Var.j(null);
                    }
                    lw9Var.f = null;
                }
                return new pr5(lw9Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object b(fk1 fk1Var) {
        Object objA = this.a.a(fk1Var);
        return objA == jm1.X ? objA : dj9.a;
    }

    public final void c() {
        this.d.a();
        this.a.b();
    }

    public final dj9 d(uv9 uv9Var, pr5 pr5Var) {
        dj9 dj9Var = dj9.a;
        uv9 uv9Var2 = this.c;
        this.c = uv9Var;
        ek1 ek1Var = null;
        if (uv9Var2 != null) {
            uv9Var2.a(null);
        }
        sj8 sj8Var = this.a.v;
        synchronized (uv9Var.e) {
            if (uv9Var.f) {
                pr5Var.b();
            } else {
                uv9Var.k = rr5.Y(uv9Var.c, null, null, new xl9(sj8Var, uv9Var, ek1Var, (byte) 4), 3);
                uv9Var.l = pr5Var;
            }
        }
        return dj9Var;
    }

    public final String toString() {
        String strB = vo0.b(this.a.a);
        int iHashCode = hashCode();
        y76.q(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        return um2.k("ActiveCamera(cameraId=", strB, ")@", string);
    }
}
