package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vd0 implements ib8 {
    public static final ud0 a = new ud0();

    @Override // defpackage.ib8
    public final boolean a() {
        boolean z = td0.d;
        return td0.d;
    }

    @Override // defpackage.ib8
    public final boolean b(SSLSocket sSLSocket) {
        return false;
    }

    @Override // defpackage.ib8
    public final String c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.ib8
    public final void d(SSLSocket sSLSocket, String str, List list) {
        if (b(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            ce6 ce6Var = ce6.a;
            parameters.setApplicationProtocols((String[]) r24.o(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
