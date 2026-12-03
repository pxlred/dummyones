package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ji1 implements tz1 {
    @Override // defpackage.tz1
    public final boolean b(SSLSocket sSLSocket) {
        return ii1.d && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.tz1
    public final ib8 h(SSLSocket sSLSocket) {
        return new ki1();
    }
}
