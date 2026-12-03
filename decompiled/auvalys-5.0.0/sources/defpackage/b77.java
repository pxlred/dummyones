package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b77 implements Runnable {
    public final nj0 X;
    public volatile AtomicInteger Y = new AtomicInteger(0);
    public final /* synthetic */ e77 Z;

    public b77(e77 e77Var, nj0 nj0Var) {
        this.Z = e77Var;
        this.X = nj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sy5 sy5Var;
        String strConcat = "OkHttp ".concat(this.Z.Y.a.g());
        e77 e77Var = this.Z;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            e77Var.i0.i();
            boolean z = false;
            try {
                try {
                } catch (Throwable th) {
                    e77Var.X.X.p0(this);
                    throw th;
                }
            } catch (IOException e) {
                e = e;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.X.s(e77Var, e77Var.g());
                sy5Var = e77Var.X;
            } catch (IOException e2) {
                e = e2;
                z = true;
                if (z) {
                    ce6 ce6Var = ce6.a;
                    ce6 ce6Var2 = ce6.a;
                    StringBuilder sb = new StringBuilder("Callback failure for ");
                    StringBuilder sb2 = new StringBuilder(e77Var.s0 ? "canceled " : "");
                    sb2.append(e77Var.Z ? "web socket" : "call");
                    sb2.append(" to ");
                    sb2.append(e77Var.Y.a.g());
                    sb.append(sb2.toString());
                    String string = sb.toString();
                    ce6Var2.getClass();
                    ce6.i(4, string, e);
                } else {
                    this.X.y(e77Var, e);
                }
                sy5Var = e77Var.X;
                sy5Var.X.p0(this);
            } catch (Throwable th3) {
                th = th3;
                z = true;
                e77Var.c();
                if (!z) {
                    IOException iOException = new IOException("canceled due to " + th);
                    x32.e(iOException, th);
                    this.X.y(e77Var, iOException);
                }
                throw th;
            }
            sy5Var.X.p0(this);
        } finally {
            threadCurrentThread.setName(name);
        }
    }
}
