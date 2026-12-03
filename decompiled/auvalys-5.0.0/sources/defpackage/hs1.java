package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hs1 {
    public final Uri a;
    public final long b;
    public final byte c;
    public final byte[] d;
    public final Map e;
    public final long f;
    public final long g;
    public final String h;
    public final byte i;

    static {
        gc5.a("media3.datasource");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hs1(Uri uri, long j, int i, byte[] bArr, Map map, long j2, long j3, String str, int i2) {
        w02.A(j + j2 >= 0);
        w02.A(j2 >= 0);
        w02.A(j3 > 0 || j3 == -1);
        uri.getClass();
        this.a = uri;
        this.b = j;
        this.c = i;
        this.d = (bArr == null || bArr.length == 0) ? null : bArr;
        this.e = Collections.unmodifiableMap(new HashMap(map));
        this.f = j2;
        this.g = j3;
        this.h = str;
        this.i = i2;
    }

    public static String b(int i) {
        if (i == 1) {
            return "GET";
        }
        if (i == 2) {
            return "POST";
        }
        if (i == 3) {
            return "HEAD";
        }
        w57.m();
        return null;
    }

    public final gs1 a() {
        gs1 gs1Var = new gs1();
        gs1Var.a = this.a;
        gs1Var.b = this.b;
        gs1Var.c = this.c;
        gs1Var.d = this.d;
        gs1Var.e = this.e;
        gs1Var.f = this.f;
        gs1Var.g = this.g;
        gs1Var.h = this.h;
        gs1Var.i = this.i;
        return gs1Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataSpec[");
        sb.append(b(this.c));
        sb.append(" ");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.g);
        sb.append(", ");
        sb.append(this.h);
        sb.append(", ");
        return u06.p(sb, this.i, "]");
    }
}
