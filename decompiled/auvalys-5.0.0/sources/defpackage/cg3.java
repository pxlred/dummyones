package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cg3 extends uy8 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cg3(String str, Object obj, byte b) {
        super(str, true);
        this.e = b;
        this.f = obj;
    }

    @Override // defpackage.uy8
    public final long a() throws IOException {
        int i = 0;
        switch (this.e) {
            case 0:
                fg3 fg3Var = (fg3) this.f;
                fg3Var.getClass();
                try {
                    fg3Var.B0.w(2, 0, false);
                } catch (IOException e) {
                    fg3Var.d(2, 2, e);
                }
                return -1L;
            case 1:
                id2 id2Var = (id2) this.f;
                long jNanoTime = System.nanoTime();
                Iterator it = ((ConcurrentLinkedQueue) id2Var.d).iterator();
                long j = Long.MIN_VALUE;
                i77 i77Var = null;
                int i2 = 0;
                while (it.hasNext()) {
                    i77 i77Var2 = (i77) it.next();
                    i77Var2.getClass();
                    synchronized (i77Var2) {
                        if (id2Var.b(i77Var2, jNanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = jNanoTime - i77Var2.q;
                            if (j2 > j) {
                                i77Var = i77Var2;
                                j = j2;
                            }
                        }
                    }
                }
                long j3 = id2Var.a;
                if (j < j3 && i <= 5) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                i77Var.getClass();
                synchronized (i77Var) {
                    if (!i77Var.p.isEmpty()) {
                        return 0L;
                    }
                    if (i77Var.q + j != jNanoTime) {
                        return 0L;
                    }
                    i77Var.j = true;
                    ((ConcurrentLinkedQueue) id2Var.d).remove(i77Var);
                    Socket socket = i77Var.d;
                    socket.getClass();
                    zn9.e(socket);
                    if (!((ConcurrentLinkedQueue) id2Var.d).isEmpty()) {
                        return 0L;
                    }
                    ((xy8) id2Var.b).a();
                    return 0L;
                }
            default:
                ((f13) this.f).a();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg3(id2 id2Var, String str) {
        super(str, true);
        this.e = (byte) 1;
        this.f = id2Var;
    }
}
