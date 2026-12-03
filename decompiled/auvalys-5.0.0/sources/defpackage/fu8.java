package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fu8 {
    public final List a;
    public final int b;
    public final byte[] c;
    public final String d;

    public fu8(List list, int i, byte[] bArr, String str) {
        str.getClass();
        this.a = list;
        this.b = i;
        this.c = bArr;
        this.d = str;
    }

    public final String toString() {
        return u06.s(u06.u("SyncCode(hosts=", this.a.size(), ", port=", this.b, ", name="), this.d, ")");
    }
}
