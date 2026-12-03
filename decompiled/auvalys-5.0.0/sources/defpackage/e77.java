package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e77 implements Cloneable {
    public final sy5 X;
    public final df7 Y;
    public final boolean Z;
    public final id2 h0;
    public final d77 i0;
    public final AtomicBoolean j0;
    public Object k0;
    public ij2 l0;
    public i77 m0;
    public boolean n0;
    public fl o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public volatile boolean s0;
    public volatile fl t0;
    public volatile i77 u0;

    public e77(sy5 sy5Var, df7 df7Var, boolean z) {
        sy5Var.getClass();
        df7Var.getClass();
        this.X = sy5Var;
        this.Y = df7Var;
        this.Z = z;
        this.h0 = (id2) sy5Var.Y.Y;
        sy5Var.i0.getClass();
        d77 d77Var = new d77(this);
        d77Var.g(sy5Var.z0, TimeUnit.MILLISECONDS);
        this.i0 = d77Var;
        this.j0 = new AtomicBoolean();
        this.r0 = true;
    }

    public final void a(i77 i77Var) {
        byte[] bArr = zn9.a;
        if (this.m0 != null) {
            qi0.p("Check failed.");
        } else {
            this.m0 = i77Var;
            i77Var.p.add(new c77(this, this.k0));
        }
    }

    public final IOException b(IOException iOException) throws IOException {
        IOException interruptedIOException;
        Socket socketJ;
        byte[] bArr = zn9.a;
        i77 i77Var = this.m0;
        if (i77Var != null) {
            synchronized (i77Var) {
                socketJ = j();
            }
            if (this.m0 == null) {
                if (socketJ != null) {
                    zn9.e(socketJ);
                }
            } else if (socketJ != null) {
                qi0.p("Check failed.");
                return null;
            }
        }
        if (!this.n0 && this.i0.j()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            interruptedIOException.getClass();
        }
        return interruptedIOException;
    }

    public final void c() {
        Socket socket;
        if (this.s0) {
            return;
        }
        this.s0 = true;
        fl flVar = this.t0;
        if (flVar != null) {
            ((hj2) flVar.h0).cancel();
        }
        i77 i77Var = this.u0;
        if (i77Var == null || (socket = i77Var.c) == null) {
            return;
        }
        zn9.e(socket);
    }

    public final Object clone() {
        return new e77(this.X, this.Y, this.Z);
    }

    public final void d(nj0 nj0Var) {
        b77 b77Var;
        if (!this.j0.compareAndSet(false, true)) {
            qi0.p("Already Executed");
            return;
        }
        ce6 ce6Var = ce6.a;
        this.k0 = ce6.a.g();
        aj0 aj0Var = this.X.X;
        b77 b77Var2 = new b77(this, nj0Var);
        aj0Var.getClass();
        synchronized (aj0Var) {
            ((ArrayDeque) aj0Var.Y).add(b77Var2);
            if (!this.Z) {
                String str = this.Y.a.d;
                Iterator it = ((ArrayDeque) aj0Var.Z).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        Iterator it2 = ((ArrayDeque) aj0Var.Y).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                b77Var = null;
                                break;
                            } else {
                                b77Var = (b77) it2.next();
                                if (tt3.o0(b77Var.Z.Y.a.d, str)) {
                                    break;
                                }
                            }
                        }
                    } else {
                        b77Var = (b77) it.next();
                        if (tt3.o0(b77Var.Z.Y.a.d, str)) {
                            break;
                        }
                    }
                }
                if (b77Var != null) {
                    b77Var2.Y = b77Var.Y;
                }
            }
        }
        aj0Var.b1();
    }

    public final kg7 e() {
        if (!this.j0.compareAndSet(false, true)) {
            qi0.p("Already Executed");
            return null;
        }
        this.i0.i();
        ce6 ce6Var = ce6.a;
        this.k0 = ce6.a.g();
        try {
            aj0 aj0Var = this.X.X;
            synchronized (aj0Var) {
                ((ArrayDeque) aj0Var.h0).add(this);
            }
            return g();
        } finally {
            aj0 aj0Var2 = this.X.X;
            aj0Var2.getClass();
            aj0Var2.o0((ArrayDeque) aj0Var2.h0, this);
        }
    }

    public final void f(boolean z) {
        fl flVar;
        synchronized (this) {
            if (!this.r0) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (flVar = this.t0) != null) {
            ((hj2) flVar.h0).cancel();
            ((e77) flVar.Y).h(flVar, true, true, null);
        }
        this.o0 = null;
    }

    public final kg7 g() {
        ArrayList arrayList = new ArrayList();
        n81.v0(arrayList, this.X.Z);
        arrayList.add(new ue0(this.X));
        arrayList.add(new ue0(this.X.n0));
        this.X.getClass();
        arrayList.add(new wp((byte) 2));
        arrayList.add(wp.c);
        if (!this.Z) {
            n81.v0(arrayList, this.X.h0);
        }
        arrayList.add(new kj0(this.Z));
        df7 df7Var = this.Y;
        sy5 sy5Var = this.X;
        f94 f94Var = new f94(this, arrayList, 0, null, df7Var, sy5Var.A0, sy5Var.B0, sy5Var.C0);
        boolean z = false;
        try {
            try {
                kg7 kg7VarF = f94Var.f(this.Y);
                if (this.s0) {
                    zn9.d(kg7VarF);
                    throw new IOException("Canceled");
                }
                i(null);
                return kg7VarF;
            } catch (IOException e) {
                z = true;
                IOException iOExceptionI = i(e);
                iOExceptionI.getClass();
                throw iOExceptionI;
            }
        } catch (Throwable th) {
            if (!z) {
                i(null);
            }
            throw th;
        }
    }

    public final IOException h(fl flVar, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        flVar.getClass();
        if (flVar.equals(this.t0)) {
            synchronized (this) {
                z3 = false;
                if (z) {
                    try {
                        if (!this.p0) {
                            if (z2 || !this.q0) {
                                z4 = false;
                            }
                        }
                        if (z) {
                            this.p0 = false;
                        }
                        if (z2) {
                            this.q0 = false;
                        }
                        boolean z5 = this.p0;
                        boolean z6 = (z5 || this.q0) ? false : true;
                        if (!z5 && !this.q0) {
                            if (!this.r0) {
                                z3 = true;
                            }
                        }
                        z4 = z3;
                        z3 = z6;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z2) {
                    }
                    z4 = false;
                }
            }
            if (z3) {
                this.t0 = null;
                i77 i77Var = this.m0;
                if (i77Var != null) {
                    synchronized (i77Var) {
                        i77Var.m++;
                    }
                }
            }
            if (z4) {
                return b(iOException);
            }
        }
        return iOException;
    }

    public final IOException i(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.r0) {
                this.r0 = false;
                if (!this.p0) {
                    if (!this.q0) {
                        z = true;
                    }
                }
            }
        }
        return z ? b(iOException) : iOException;
    }

    public final Socket j() {
        i77 i77Var = this.m0;
        i77Var.getClass();
        byte[] bArr = zn9.a;
        ArrayList arrayList = i77Var.p;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            if (tt3.o0(((Reference) obj).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            qi0.p("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.m0 = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        i77Var.q = System.nanoTime();
        id2 id2Var = this.h0;
        xy8 xy8Var = (xy8) id2Var.b;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) id2Var.d;
        byte[] bArr2 = zn9.a;
        if (!i77Var.j) {
            xy8Var.c((cg3) id2Var.c, 0L);
            return null;
        }
        i77Var.j = true;
        concurrentLinkedQueue.remove(i77Var);
        if (concurrentLinkedQueue.isEmpty()) {
            xy8Var.a();
        }
        Socket socket = i77Var.d;
        socket.getClass();
        return socket;
    }
}
