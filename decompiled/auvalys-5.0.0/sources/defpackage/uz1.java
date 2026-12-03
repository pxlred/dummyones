package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uz1 implements ib8 {
    public final tz1 a;
    public ib8 b;

    public uz1(tz1 tz1Var) {
        this.a = tz1Var;
    }

    @Override // defpackage.ib8
    public final boolean a() {
        return true;
    }

    @Override // defpackage.ib8
    public final boolean b(SSLSocket sSLSocket) {
        return this.a.b(sSLSocket);
    }

    @Override // defpackage.ib8
    public final String c(SSLSocket sSLSocket) {
        ib8 ib8VarE = e(sSLSocket);
        if (ib8VarE != null) {
            return ib8VarE.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.ib8
    public final void d(SSLSocket sSLSocket, String str, List list) {
        ib8 ib8VarE = e(sSLSocket);
        if (ib8VarE != null) {
            ib8VarE.d(sSLSocket, str, list);
        }
    }

    public final synchronized ib8 e(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.b(sSLSocket)) {
                this.b = this.a.h(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }
}
