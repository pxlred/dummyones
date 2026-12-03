package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oi9 extends u90 {
    public final byte[] i0;
    public final DatagramPacket j0;
    public Uri k0;
    public DatagramSocket l0;
    public MulticastSocket m0;
    public InetAddress n0;
    public boolean o0;
    public int p0;

    public oi9() {
        super(true);
        byte[] bArr = new byte[2000];
        this.i0 = bArr;
        this.j0 = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // defpackage.as1
    public final void close() throws IOException {
        this.k0 = null;
        MulticastSocket multicastSocket = this.m0;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.n0;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.m0 = null;
        }
        DatagramSocket datagramSocket = this.l0;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.l0 = null;
        }
        this.n0 = null;
        this.p0 = 0;
        if (this.o0) {
            this.o0 = false;
            b();
        }
    }

    @Override // defpackage.as1
    public final long j(hs1 hs1Var) throws IOException {
        DatagramSocket datagramSocket;
        Uri uri = hs1Var.a;
        this.k0 = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.k0.getPort();
        c();
        try {
            this.n0 = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.n0, port);
            if (this.n0.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.m0 = multicastSocket;
                multicastSocket.joinGroup(this.n0);
                datagramSocket = this.m0;
                this.l0 = datagramSocket;
            } else {
                DatagramSocket datagramSocket2 = new DatagramSocket(inetSocketAddress);
                this.l0 = datagramSocket2;
                datagramSocket = datagramSocket2;
            }
            datagramSocket.setSoTimeout(8000);
            this.o0 = true;
            d(hs1Var);
            return -1L;
        } catch (IOException e) {
            throw new ni9(e, 2001);
        } catch (SecurityException e2) {
            throw new ni9(e2, 2006);
        }
    }

    @Override // defpackage.wr1
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.p0;
        DatagramPacket datagramPacket = this.j0;
        if (i3 == 0) {
            try {
                DatagramSocket datagramSocket = this.l0;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.p0 = length;
                a(length);
            } catch (SocketTimeoutException e) {
                throw new ni9(e, 2002);
            } catch (IOException e2) {
                throw new ni9(e2, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i4 = this.p0;
        int iMin = Math.min(i4, i2);
        System.arraycopy(this.i0, length2 - i4, bArr, i, iMin);
        this.p0 -= iMin;
        return iMin;
    }

    @Override // defpackage.as1
    public final Uri x() {
        return this.k0;
    }
}
