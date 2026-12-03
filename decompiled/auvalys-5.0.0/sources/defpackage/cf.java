package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cf extends ce6 {
    public static final boolean d;
    public final ArrayList c;

    static {
        d = r24.A() && Build.VERSION.SDK_INT >= 29;
    }

    public cf() {
        int i = 0;
        ArrayList arrayListJ0 = rt.J0(new ib8[]{(!r24.A() || Build.VERSION.SDK_INT < 29) ? null : new df(), new uz1(bl.f), new uz1(ki1.a), new uz1(vd0.a)});
        ArrayList arrayList = new ArrayList();
        int size = arrayListJ0.size();
        while (i < size) {
            Object obj = arrayListJ0.get(i);
            i++;
            if (((ib8) obj).a()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }

    @Override // defpackage.ce6
    public final k75 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        ag agVar = x509TrustManagerExtensions != null ? new ag(x509TrustManager, x509TrustManagerExtensions) : null;
        return agVar != null ? agVar : new na0(c(x509TrustManager));
    }

    @Override // defpackage.ce6
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (((ib8) obj).b(sSLSocket)) {
                break;
            }
        }
        ib8 ib8Var = (ib8) obj;
        if (ib8Var != null) {
            ib8Var.d(sSLSocket, str, list);
        }
    }

    @Override // defpackage.ce6
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (((ib8) obj).b(sSLSocket)) {
                break;
            }
        }
        ib8 ib8Var = (ib8) obj;
        if (ib8Var != null) {
            return ib8Var.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.ce6
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
