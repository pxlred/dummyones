package defpackage;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dg3 extends uy8 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ long f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dg3(String str, Object obj, long j, byte b) {
        super(str, true);
        this.e = b;
        this.g = obj;
        this.f = j;
    }

    @Override // defpackage.uy8
    public final long a() throws IOException {
        fg3 fg3Var;
        boolean z;
        cx9 cx9Var;
        switch (this.e) {
            case 0:
                synchronized (((fg3) this.g)) {
                    fg3Var = (fg3) this.g;
                    long j = fg3Var.q0;
                    long j2 = fg3Var.p0;
                    if (j < j2) {
                        z = true;
                    } else {
                        fg3Var.p0 = j2 + 1;
                        z = false;
                    }
                }
                if (z) {
                    fg3Var.d(2, 2, null);
                    return -1L;
                }
                try {
                    fg3Var.B0.w(1, 0, false);
                } catch (IOException e) {
                    fg3Var.d(2, 2, e);
                }
                return this.f;
            default:
                b87 b87Var = (b87) this.g;
                synchronized (b87Var) {
                    try {
                        if (!b87Var.t && (cx9Var = b87Var.j) != null) {
                            int i = b87Var.v ? b87Var.u : -1;
                            b87Var.u++;
                            b87Var.v = true;
                            if (i != -1) {
                                StringBuilder sb = new StringBuilder("sent ping but didn't receive pong within ");
                                sb.append(b87Var.c);
                                sb.append("ms (after ");
                                b87Var.c(new SocketTimeoutException(u06.p(sb, i - 1, " successful ping/pongs)")), null);
                            } else {
                                try {
                                    ci0 ci0Var = ci0.h0;
                                    ci0Var.getClass();
                                    cx9Var.d(9, ci0Var);
                                } catch (IOException e2) {
                                    b87Var.c(e2, null);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return this.f;
        }
    }
}
