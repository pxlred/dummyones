package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k11 {
    public static final j11 Companion = new j11();
    public final long a;
    public final long b;
    public final String c;

    public /* synthetic */ k11(long j, int i, String str, long j2) {
        if (3 != (i & 3)) {
            kz7.F0(i, 3, i11.a.d());
            throw null;
        }
        this.a = j;
        this.b = j2;
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str;
        }
    }

    public k11(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }
}
