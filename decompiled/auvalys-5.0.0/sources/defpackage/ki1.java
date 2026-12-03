package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ki1 implements ib8 {
    public static final ji1 a = new ji1();

    @Override // defpackage.ib8
    public final boolean a() {
        boolean z = ii1.d;
        return ii1.d;
    }

    @Override // defpackage.ib8
    public final boolean b(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.ib8
    public final String c(SSLSocket sSLSocket) {
        if (b(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.ib8
    public final void d(SSLSocket sSLSocket, String str, List list) {
        if (b(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            ce6 ce6Var = ce6.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) r24.o(list).toArray(new String[0]));
        }
    }
}
