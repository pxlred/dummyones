package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oy7 {
    public final int a;
    public final List b;
    public final ArrayList c;
    public final Executor d;
    public final nu0 e;
    public final int f;
    public final Map g;
    public final String h;

    public oy7(int i, ArrayList arrayList, ArrayList arrayList2, Executor executor, nu0 nu0Var, int i2, Map map, String str) {
        executor.getClass();
        this.a = i;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = executor;
        this.e = nu0Var;
        this.f = i2;
        this.g = map;
        this.h = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof oy7) {
                oy7 oy7Var = (oy7) obj;
                if (this.a == oy7Var.a && tt3.o0(this.b, oy7Var.b) && this.c.equals(oy7Var.c) && tt3.o0(this.d, oy7Var.d) && this.e == oy7Var.e && this.f == oy7Var.f && this.g.equals(oy7Var.g)) {
                    String str = oy7Var.h;
                    String str2 = this.h;
                    if (str2 == null) {
                        zEquals = str == null;
                        if (zEquals) {
                        }
                    } else {
                        if (str != null) {
                            zEquals = str2.equals(str);
                        }
                        if (zEquals) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        List list = this.b;
        int iHashCode2 = (this.g.hashCode() + fo0.d(this.f, (this.e.hashCode() + ((this.d.hashCode() + um2.b(this.c, (iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31)) * 31)) * 31, 31)) * 31;
        String str = this.h;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String str = this.h;
        return "SessionConfigData(sessionType=" + this.a + ", inputConfiguration=" + this.b + ", outputConfigurations=" + this.c + ", executor=" + this.d + ", stateCallback=" + this.e + ", sessionTemplateId=" + this.f + ", sessionParameters=" + this.g + ", sessionColorSpace=" + (str == null ? "null" : u06.n("CameraColorSpace(colorSpaceName=", str, ")")) + ")";
    }
}
