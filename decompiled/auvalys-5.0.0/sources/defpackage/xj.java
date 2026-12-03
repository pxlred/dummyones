package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xj extends ce6 {
    public static final boolean e;
    public final ArrayList c;
    public final s31 d;

    static {
        boolean z = false;
        if (r24.A() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        e = z;
    }

    public xj() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        bj8 bj8Var;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            Class.forName("com.android.org.conscrypt.OpenSSLSocketFactoryImpl");
            Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            bj8Var = new bj8(cls);
        } catch (Exception e2) {
            ce6.a.getClass();
            ce6.i(5, "unable to load android socket classes", e2);
            bj8Var = null;
        }
        int i = 0;
        ArrayList arrayListJ0 = rt.J0(new ib8[]{bj8Var, new uz1(bl.f), new uz1(ki1.a), new uz1(vd0.a)});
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
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new s31(method3, method2, method);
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
    public final jg9 c(X509TrustManager x509TrustManager) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new wj(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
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
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        inetSocketAddress.getClass();
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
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
    public final Object g() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        s31 s31Var = this.d;
        s31Var.getClass();
        Method method = s31Var.a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                Method method2 = s31Var.b;
                method2.getClass();
                method2.invoke(objInvoke, "response.body().close()");
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // defpackage.ce6
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // defpackage.ce6
    public final void j(String str, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        s31 s31Var = this.d;
        s31Var.getClass();
        if (obj != null) {
            try {
                Method method = s31Var.c;
                method.getClass();
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        ce6.i(5, str, null);
    }
}
