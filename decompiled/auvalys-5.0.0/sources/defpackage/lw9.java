package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lw9 {
    public final im1 a;
    public final long b;
    public final r4 c;
    public final Object d;
    public int e;
    public yi8 f;
    public boolean g;

    public lw9(im1 im1Var, long j, r4 r4Var) {
        im1Var.getClass();
        this.a = im1Var;
        this.b = j;
        this.c = r4Var;
        Object obj = new Object();
        this.d = obj;
        synchronized (obj) {
            this.f = rr5.Y(im1Var, null, null, new c07((Object) this, (ek1) null, (byte) 16), 3);
        }
    }

    public final void a() {
        synchronized (this.d) {
            try {
                if (this.g) {
                    return;
                }
                this.g = true;
                yi8 yi8Var = this.f;
                ek1 ek1Var = null;
                if (yi8Var != null) {
                    yi8Var.j(null);
                }
                this.f = null;
                rr5.Y(this.a, null, null, new hr((Object) this, ek1Var, (byte) 22), 3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
