package defpackage;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ra {
    public final u02 a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final kv0 e;
    public final p20 f;
    public final ProxySelector g;
    public final zg3 h;
    public final List i;
    public final List j;

    public ra(String str, int i, u02 u02Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, kv0 kv0Var, p20 p20Var, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        u02Var.getClass();
        socketFactory.getClass();
        p20Var.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.a = u02Var;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = kv0Var;
        this.f = p20Var;
        this.g = proxySelector;
        yg3 yg3Var = new yg3();
        yg3Var.h(sSLSocketFactory != null ? "https" : "http");
        yg3Var.e(str);
        if (1 > i || i >= 65536) {
            qi0.m(u06.k(i, "unexpected port: "));
            throw null;
        }
        yg3Var.e = i;
        this.h = yg3Var.c();
        this.i = zn9.x(list);
        this.j = zn9.x(list2);
    }

    public final boolean a(ra raVar) {
        return this.a.equals(raVar.a) && tt3.o0(this.f, raVar.f) && this.i.equals(raVar.i) && this.j.equals(raVar.j) && tt3.o0(this.g, raVar.g) && tt3.o0(this.c, raVar.c) && tt3.o0(this.d, raVar.d) && tt3.o0(this.e, raVar.e) && this.h.e == raVar.h.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ra)) {
            return false;
        }
        ra raVar = (ra) obj;
        return this.h.equals(raVar.h) && a(raVar);
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((this.g.hashCode() + fo0.f(fo0.f((this.f.hashCode() + ((this.a.hashCode() + u06.c(527, 31, this.h.h)) * 31)) * 31, 31, this.i), 31, this.j)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        zg3 zg3Var = this.h;
        sb.append(zg3Var.d);
        sb.append(':');
        sb.append(zg3Var.e);
        sb.append(", ");
        sb.append("proxySelector=" + this.g);
        sb.append('}');
        return sb.toString();
    }
}
