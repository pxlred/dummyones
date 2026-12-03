package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t80 {
    public static final s80 Companion = new s80();
    public final String a;
    public final long b;
    public final long c;
    public final String d;

    public /* synthetic */ t80(int i, long j, long j2, String str, String str2) {
        this.a = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.b = 0L;
        } else {
            this.b = j;
        }
        if ((i & 4) == 0) {
            this.c = 0L;
        } else {
            this.c = j2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
    }

    public t80(long j, long j2, String str) {
        this.a = "";
        this.b = j;
        this.c = j2;
        this.d = str;
    }
}
