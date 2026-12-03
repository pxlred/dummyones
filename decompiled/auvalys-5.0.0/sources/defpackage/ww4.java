package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ww4 {
    public final xw4 a;

    static {
        new LocaleList(new Locale[0]);
    }

    public ww4(xw4 xw4Var) {
        this.a = xw4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ww4) {
            return this.a.equals(((ww4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.a.toString();
    }
}
