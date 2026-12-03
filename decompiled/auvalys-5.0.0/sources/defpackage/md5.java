package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class md5 {
    public final te5 a;
    public final int b;
    public final int c;
    public final ld5 d;
    public final Bundle e;

    public md5(te5 te5Var, int i, int i2, boolean z, ld5 ld5Var, Bundle bundle) {
        this.a = te5Var;
        this.b = i;
        this.c = i2;
        this.d = ld5Var;
        this.e = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof md5)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        md5 md5Var = (md5) obj;
        ld5 ld5Var = md5Var.d;
        ld5 ld5Var2 = this.d;
        return (ld5Var2 == null && ld5Var == null) ? this.a.equals(md5Var.a) : Objects.equals(ld5Var2, ld5Var);
    }

    public final int hashCode() {
        return Objects.hash(this.d, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        te5 te5Var = this.a;
        sb.append(te5Var.a.a);
        sb.append(", uid=");
        return u06.p(sb, te5Var.a.c, "}");
    }
}
