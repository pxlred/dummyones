package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uv9 {
    public final String a;
    public final g63 b;
    public final im1 c;
    public final int d;
    public final Object e;
    public boolean f;
    public ov9 g;
    public final f28 h;
    public final js2 i;
    public qq0 j;
    public yi8 k;
    public pr5 l;

    public uv9(String str, g63 g63Var, im1 im1Var) {
        str.getClass();
        im1Var.getClass();
        this.a = str;
        this.b = g63Var;
        this.c = im1Var;
        my myVar = tv9.a;
        myVar.getClass();
        this.d = my.b.incrementAndGet(myVar);
        this.e = new Object();
        f28 f28VarT = eh9.t(3, 4, null);
        this.h = f28VarT;
        this.i = l80.F(f28VarT);
        br0 br0Var = br0.a;
        this.j = br0Var;
        if (f28VarT.i(br0Var)) {
            return;
        }
        qi0.p("Check failed.");
        throw null;
    }

    public final void a(ao0 ao0Var) {
        qq0 qq0Var;
        synchronized (this.e) {
            try {
                if (this.f) {
                    return;
                }
                this.f = true;
                Log.d("CXCP", "Disconnecting " + this);
                ov9 ov9Var = this.g;
                if (ov9Var != null) {
                    synchronized (ov9Var.Y) {
                        ov9Var.Z = true;
                    }
                }
                yi8 yi8Var = this.k;
                if (yi8Var != null) {
                    yi8Var.j(null);
                }
                pr5 pr5Var = this.l;
                if (pr5Var != null) {
                    pr5Var.b();
                }
                synchronized (this.e) {
                    qq0Var = this.j;
                }
                if (!(qq0Var instanceof tq0)) {
                    if (!(qq0Var instanceof uq0)) {
                        b(new uq0(null));
                    }
                    b(new tq0(this.a, y31.Y, null, null, null, null, null, null, ao0Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(qq0 qq0Var) {
        this.j = qq0Var;
        if (this.h.i(qq0Var)) {
            return;
        }
        qi0.o("Failed to emit ", qq0Var, " in ", this);
    }

    public final String toString() {
        return u06.k(this.d, "VirtualCamera-");
    }
}
