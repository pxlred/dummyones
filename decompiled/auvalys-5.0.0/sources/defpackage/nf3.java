package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class nf3 {
    public static final h93[] a;
    public static final Map b;

    static {
        h93 h93Var = new h93(h93.i, "");
        ci0 ci0Var = h93.f;
        h93 h93Var2 = new h93(ci0Var, "GET");
        h93 h93Var3 = new h93(ci0Var, "POST");
        ci0 ci0Var2 = h93.g;
        h93 h93Var4 = new h93(ci0Var2, "/");
        h93 h93Var5 = new h93(ci0Var2, "/index.html");
        ci0 ci0Var3 = h93.h;
        h93 h93Var6 = new h93(ci0Var3, "http");
        h93 h93Var7 = new h93(ci0Var3, "https");
        ci0 ci0Var4 = h93.e;
        h93[] h93VarArr = {h93Var, h93Var2, h93Var3, h93Var4, h93Var5, h93Var6, h93Var7, new h93(ci0Var4, "200"), new h93(ci0Var4, "204"), new h93(ci0Var4, "206"), new h93(ci0Var4, "304"), new h93(ci0Var4, "400"), new h93(ci0Var4, "404"), new h93(ci0Var4, "500"), new h93("accept-charset", ""), new h93("accept-encoding", "gzip, deflate"), new h93("accept-language", ""), new h93("accept-ranges", ""), new h93("accept", ""), new h93("access-control-allow-origin", ""), new h93("age", ""), new h93("allow", ""), new h93("authorization", ""), new h93("cache-control", ""), new h93("content-disposition", ""), new h93("content-encoding", ""), new h93("content-language", ""), new h93("content-length", ""), new h93("content-location", ""), new h93("content-range", ""), new h93("content-type", ""), new h93("cookie", ""), new h93("date", ""), new h93("etag", ""), new h93("expect", ""), new h93("expires", ""), new h93("from", ""), new h93("host", ""), new h93("if-match", ""), new h93("if-modified-since", ""), new h93("if-none-match", ""), new h93("if-range", ""), new h93("if-unmodified-since", ""), new h93("last-modified", ""), new h93("link", ""), new h93("location", ""), new h93("max-forwards", ""), new h93("proxy-authenticate", ""), new h93("proxy-authorization", ""), new h93("range", ""), new h93("referer", ""), new h93("refresh", ""), new h93("retry-after", ""), new h93("server", ""), new h93("set-cookie", ""), new h93("strict-transport-security", ""), new h93("transfer-encoding", ""), new h93("user-agent", ""), new h93("vary", ""), new h93("via", ""), new h93("www-authenticate", "")};
        a = h93VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(h93VarArr[i].a)) {
                linkedHashMap.put(h93VarArr[i].a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        b = mapUnmodifiableMap;
    }

    public static void a(ci0 ci0Var) throws IOException {
        ci0Var.getClass();
        int iD = ci0Var.d();
        for (int i = 0; i < iD; i++) {
            byte bI = ci0Var.i(i);
            if (65 <= bI && bI < 91) {
                ju1.q("PROTOCOL_ERROR response malformed: mixed case name: ".concat(ci0Var.q()));
                return;
            }
        }
    }
}
