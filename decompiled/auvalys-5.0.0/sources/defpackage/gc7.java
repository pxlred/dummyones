package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gc7 {
    public final StringBuilder a;

    public gc7(StringBuilder sb) {
        this.a = sb;
    }

    public final void a(String str, boolean z) {
        if (z) {
            c(str);
            this.a.append("true");
        }
    }

    public final void b(Integer num, String str) {
        if (num == null) {
            return;
        }
        c(str);
        this.a.append(num.intValue());
    }

    public final void c(String str) {
        StringBuilder sb = this.a;
        sb.append(',');
        a52.V(sb, str);
        sb.append(':');
    }

    public final void d(String str, long[] jArr, int i) {
        jArr.getClass();
        c(str);
        StringBuilder sb = this.a;
        sb.append('[');
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(',');
            }
            sb.append(jArr[i2]);
        }
        sb.append(']');
    }

    public final void e(String str, Long l) {
        if (l == null) {
            return;
        }
        c(str);
        this.a.append(l.longValue());
    }

    public final void f(String str, String str2) {
        if (str2 == null) {
            return;
        }
        c(str);
        a52.V(this.a, str2);
    }
}
