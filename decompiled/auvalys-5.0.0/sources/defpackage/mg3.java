package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mg3 {
    public final int a;
    public final fg3 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final kg3 i;
    public final jg3 j;
    public final lg3 k;
    public final lg3 l;
    public int m;
    public IOException n;

    public mg3(int i, fg3 fg3Var, boolean z, boolean z2, i93 i93Var) {
        fg3Var.getClass();
        this.a = i;
        this.b = fg3Var;
        this.f = fg3Var.v0.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new kg3(this, fg3Var.u0.a(), z2);
        this.j = new jg3(this, z);
        this.k = new lg3(this);
        this.l = new lg3(this);
        if (i93Var == null) {
            if (g()) {
                return;
            }
            qi0.p("remotely-initiated streams should have headers");
            throw null;
        }
        if (g()) {
            qi0.p("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(i93Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z;
        boolean zH;
        byte[] bArr = zn9.a;
        synchronized (this) {
            try {
                kg3 kg3Var = this.i;
                if (kg3Var.Y || !kg3Var.i0) {
                    z = false;
                } else {
                    jg3 jg3Var = this.j;
                    if (jg3Var.X || jg3Var.Z) {
                        z = true;
                    }
                }
                zH = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(9, null);
        } else {
            if (zH) {
                return;
            }
            this.b.l(this.a);
        }
    }

    public final void b() throws IOException {
        jg3 jg3Var = this.j;
        if (jg3Var.Z) {
            ju1.q("stream closed");
            return;
        }
        if (jg3Var.X) {
            ju1.q("stream finished");
            return;
        }
        int i = this.m;
        if (i != 0) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            if (i == 0) {
                throw null;
            }
            throw new zn8(i);
        }
    }

    public final void c(int i, IOException iOException) {
        if (i == 0) {
            throw null;
        }
        if (d(i, iOException)) {
            fg3 fg3Var = this.b;
            fg3Var.getClass();
            fg3Var.B0.y(this.a, i);
        }
    }

    public final boolean d(int i, IOException iOException) {
        byte[] bArr = zn9.a;
        synchronized (this) {
            if (this.m != 0) {
                return false;
            }
            this.m = i;
            this.n = iOException;
            notifyAll();
            if (this.i.Y) {
                if (this.j.X) {
                    return false;
                }
            }
            this.b.l(this.a);
            return true;
        }
    }

    public final void e(int i) {
        if (i == 0) {
            throw null;
        }
        if (d(i, null)) {
            this.b.y(this.a, i);
        }
    }

    public final jg3 f() {
        synchronized (this) {
            if (!this.h && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.j;
    }

    public final boolean g() {
        boolean z = (this.a & 1) == 1;
        this.b.getClass();
        return true == z;
    }

    public final synchronized boolean h() {
        try {
            if (this.m != 0) {
                return false;
            }
            kg3 kg3Var = this.i;
            if (kg3Var.Y || kg3Var.i0) {
                jg3 jg3Var = this.j;
                if (jg3Var.X || jg3Var.Z) {
                    if (this.h) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i(i93 i93Var, boolean z) {
        boolean zH;
        i93Var.getClass();
        byte[] bArr = zn9.a;
        synchronized (this) {
            try {
                if (this.h && z) {
                    this.i.getClass();
                } else {
                    this.h = true;
                    this.g.add(i93Var);
                }
                if (z) {
                    this.i.Y = true;
                }
                zH = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.b.l(this.a);
    }
}
