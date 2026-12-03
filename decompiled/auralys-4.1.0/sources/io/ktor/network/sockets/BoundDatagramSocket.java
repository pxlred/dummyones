package io.ktor.network.sockets;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lio/ktor/network/sockets/BoundDatagramSocket;", "Lio/ktor/network/sockets/ASocket;", "Lio/ktor/network/sockets/ABoundSocket;", "Lio/ktor/network/sockets/DatagramReadWriteChannel;", "ktor-network"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes.dex */
public interface BoundDatagramSocket extends ASocket, ABoundSocket, DatagramReadWriteChannel {

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void dispose(BoundDatagramSocket boundDatagramSocket) {
            BoundDatagramSocket.super.dispose();
        }

        @Deprecated
        public static Object receive(BoundDatagramSocket boundDatagramSocket, Continuation continuation) {
            return BoundDatagramSocket.super.receive(continuation);
        }

        @Deprecated
        public static Object send(BoundDatagramSocket boundDatagramSocket, Datagram datagram, Continuation continuation) {
            return BoundDatagramSocket.super.send(datagram, continuation);
        }
    }
}
