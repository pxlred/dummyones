package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b15 {
    public static final b15 c = new b15(ge2.X);
    public final List a;
    public final su8 b;

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b15(List list) {
        List list2;
        su8 su8Var;
        this.a = list;
        if (list.isEmpty()) {
            list2 = this.a;
            if (list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (((k05) it.next()).b >= 0) {
                        su8Var = su8.Y;
                        break;
                    }
                }
                su8Var = su8.Z;
            } else {
                su8Var = su8.Z;
            }
        } else {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((k05) it2.next()).b()) {
                    su8Var = su8.X;
                    break;
                }
            }
            list2 = this.a;
            if (list2.isEmpty()) {
            }
        }
        this.b = su8Var;
    }

    public final long a() {
        Long l;
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            k05 k05Var = (k05) it.next();
            long j = k05Var.b;
            long j2 = k05Var.c;
            kd6 kd6Var = (kd6) i81.S0(k05Var.d);
            Long lValueOf = Long.valueOf(Math.max(j, Math.max(j2, kd6Var != null ? kd6Var.d : -1L)));
            while (it.hasNext()) {
                k05 k05Var2 = (k05) it.next();
                long j3 = k05Var2.b;
                long j4 = k05Var2.c;
                kd6 kd6Var2 = (kd6) i81.S0(k05Var2.d);
                Long lValueOf2 = Long.valueOf(Math.max(j3, Math.max(j4, kd6Var2 != null ? kd6Var2.d : -1L)));
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    public final boolean b() {
        return this.b != su8.Z;
    }

    public final boolean c() {
        List list = this.a;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!rp8.e0(((k05) it.next()).a)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b15) && this.a.equals(((b15) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "LyricsDoc(lines=" + this.a + ")";
    }
}
