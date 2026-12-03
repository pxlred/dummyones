package defpackage;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qh1 {
    public final List a;
    public int b;
    public boolean c;
    public boolean d;

    public qh1(List list) {
        this.a = list;
    }

    public final ph1 a(SSLSocket sSLSocket) throws UnknownServiceException {
        ph1 ph1Var;
        boolean z;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        int i = this.b;
        List list = this.a;
        int size = list.size();
        while (true) {
            if (i >= size) {
                ph1Var = null;
                break;
            }
            ph1Var = (ph1) list.get(i);
            if (ph1Var.b(sSLSocket)) {
                this.b = i + 1;
                break;
            }
            i++;
        }
        if (ph1Var == null) {
            StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb.append(this.d);
            sb.append(", modes=");
            sb.append(list);
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            enabledProtocols2.getClass();
            String string = Arrays.toString(enabledProtocols2);
            string.getClass();
            sb.append(", supported protocols=");
            sb.append(string);
            throw new UnknownServiceException(sb.toString());
        }
        int i2 = this.b;
        int size2 = list.size();
        while (true) {
            if (i2 >= size2) {
                z = false;
                break;
            }
            if (((ph1) list.get(i2)).b(sSLSocket)) {
                z = true;
                break;
            }
            i2++;
        }
        this.c = z;
        boolean z2 = this.d;
        String[] strArr = ph1Var.d;
        String[] strArr2 = ph1Var.c;
        if (strArr2 != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            enabledCipherSuites2.getClass();
            enabledCipherSuites = zn9.p(enabledCipherSuites2, strArr2, g21.c);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (strArr != null) {
            String[] enabledProtocols3 = sSLSocket.getEnabledProtocols();
            enabledProtocols3.getClass();
            enabledProtocols = zn9.p(enabledProtocols3, strArr, ks5.Y);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        supportedCipherSuites.getClass();
        vv2 vv2Var = g21.c;
        byte[] bArr = zn9.a;
        int length = supportedCipherSuites.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                i3 = -1;
                break;
            }
            if (vv2Var.compare(supportedCipherSuites[i3], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i3++;
        }
        if (z2 && i3 != -1) {
            enabledCipherSuites.getClass();
            String str = supportedCipherSuites[i3];
            str.getClass();
            enabledCipherSuites = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        oh1 oh1Var = new oh1(false);
        oh1Var.Y = ph1Var.a;
        oh1Var.h0 = strArr2;
        oh1Var.i0 = strArr;
        oh1Var.Z = ph1Var.b;
        enabledCipherSuites.getClass();
        oh1Var.c((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        enabledProtocols.getClass();
        oh1Var.f((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
        ph1 ph1VarA = oh1Var.a();
        if (ph1VarA.c() != null) {
            sSLSocket.setEnabledProtocols(ph1VarA.d);
        }
        if (ph1VarA.a() != null) {
            sSLSocket.setEnabledCipherSuites(ph1VarA.c);
        }
        return ph1Var;
    }
}
