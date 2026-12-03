package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vm2 {
    public final ArrayList a;
    public final nu3 b;
    public final nu0 c;
    public final int d;
    public final Map e;
    public final Integer f;
    public final wm2 g;
    public final jj h;

    public vm2(ArrayList arrayList, nu3 nu3Var, nu0 nu0Var, int i, Map map, Integer num, wm2 wm2Var, jj jjVar) {
        this.a = arrayList;
        this.b = nu3Var;
        this.c = nu0Var;
        this.d = i;
        this.e = map;
        this.f = num;
        this.g = wm2Var;
        this.h = jjVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vm2) {
            vm2 vm2Var = (vm2) obj;
            if (this.a.equals(vm2Var.a) && this.b == vm2Var.b && this.c == vm2Var.c && this.d == vm2Var.d && this.e.equals(vm2Var.e) && this.f.equals(vm2Var.f) && this.g == vm2Var.g && tt3.o0(this.h, vm2Var.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + fo0.d(this.d, (this.c.hashCode() + ((this.b.hashCode() + um2.b(this.a, Integer.hashCode(2) * 31, 31)) * 31)) * 31, 31)) * 31)) * 31)) * 31;
        jj jjVar = this.h;
        return iHashCode + (jjVar == null ? 0 : jjVar.hashCode());
    }

    public final String toString() {
        return "ExtensionSessionConfigData(sessionType=2, outputConfigurations=" + this.a + ", executor=" + this.b + ", stateCallback=" + this.c + ", sessionTemplateId=" + this.d + ", sessionParameters=" + this.e + ", extensionMode=" + this.f + ", extensionStateCallback=" + this.g + ", postviewOutputConfiguration=" + this.h + ")";
    }
}
