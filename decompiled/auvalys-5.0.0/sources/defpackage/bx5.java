package defpackage;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bx5 extends ProxySelector {
    public static final bx5 a = new bx5();

    @Override // java.net.ProxySelector
    public final List select(URI uri) {
        if (uri != null) {
            return r55.Y(Proxy.NO_PROXY);
        }
        qi0.n("uri must not be null");
        return null;
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }
}
