package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r27 {
    public final List a;
    public final int b;
    public final long c;
    public final String d;
    public final Boolean e;
    public final String f;
    public final boolean g;

    public r27(List list, int i, long j, String str, Boolean bool, String str2, boolean z, int i2) {
        j = (i2 & 4) != 0 ? 0L : j;
        str = (i2 & 8) != 0 ? null : str;
        str2 = (i2 & 64) != 0 ? null : str2;
        z = (i2 & 128) != 0 ? true : z;
        this.a = list;
        this.b = i;
        this.c = j;
        this.d = str;
        this.e = bool;
        this.f = str2;
        this.g = z;
    }
}
