package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v21 {
    public final String a;
    public final byte b;
    public final String c;
    public final f13 d;
    public final String e;
    public final Map f;
    public final boolean g;

    public /* synthetic */ v21(String str, int i, String str2, f13 f13Var, String str3, int i2) {
        this(str, i, str2, f13Var, str3, he2.X, (i2 & 64) == 0);
    }

    public final String a() {
        return u06.m("https://", this.e);
    }

    public final String b() {
        return (String) this.d.a();
    }

    public final String toString() {
        return u06.o("ClientProfile(", this.a, " ", this.c, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v21(String str, int i, String str2, f13 f13Var, String str3, Map map, boolean z) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = f13Var;
        this.e = str3;
        this.f = map;
        this.g = z;
    }

    public v21(String str, int i, String str2, String str3, Map map) {
        this(str, i, str2, new ry(str3, (byte) 1), "www.youtube.com", map, false);
    }
}
