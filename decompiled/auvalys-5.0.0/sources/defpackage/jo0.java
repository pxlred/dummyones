package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jo0 {
    public final String a;
    public final List b;
    public final List c;
    public final ArrayList d;
    public final hr0 e;
    public final int f;
    public final Map g;
    public final int h;
    public final Map i;
    public final List j;
    public final List k;
    public final Map l;
    public final ti5 m;
    public final lo0 n;
    public final String o;

    public jo0(String str, List list, List list2, ArrayList arrayList, hr0 hr0Var, int i, LinkedHashMap linkedHashMap, int i2, a65 a65Var, List list3, List list4, lo0 lo0Var, String str2) {
        ti5 ti5Var = new ti5();
        str.getClass();
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = arrayList;
        this.e = hr0Var;
        this.f = i;
        this.g = linkedHashMap;
        this.h = i2;
        this.i = a65Var;
        this.j = list3;
        this.k = list4;
        this.l = he2.X;
        this.m = ti5Var;
        this.n = lo0Var;
        this.o = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof jo0) {
                jo0 jo0Var = (jo0) obj;
                if (tt3.o0(this.a, jo0Var.a) && this.b.equals(jo0Var.b) && this.c.equals(jo0Var.c) && tt3.o0(this.d, jo0Var.d) && tt3.o0(this.e, jo0Var.e) && this.f == jo0Var.f && this.g.equals(jo0Var.g) && this.h == jo0Var.h && this.i.equals(jo0Var.i) && this.j.equals(jo0Var.j) && this.k.equals(jo0Var.k) && this.l.equals(jo0Var.l) && this.m.equals(jo0Var.m) && this.n.equals(jo0Var.n)) {
                    String str = jo0Var.o;
                    String str2 = this.o;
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
        int iF = fo0.f(fo0.f(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        ArrayList arrayList = this.d;
        int iHashCode = (iF + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        hr0 hr0Var = this.e;
        int iHashCode2 = (this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + fo0.f(fo0.f((this.i.hashCode() + fo0.d(1, fo0.d(this.h, (this.g.hashCode() + fo0.d(this.f, (iHashCode + (hr0Var == null ? 0 : hr0Var.hashCode())) * 31, 31)) * 31, 31), 31)) * 31, 31, this.j), 31, this.k)) * 29791)) * 31)) * 31;
        String str = this.o;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String strB = vo0.b(this.a);
        String strB2 = tf7.b(this.f);
        String strS0 = rr5.s0(this.h);
        String strB3 = tf7.b(1);
        String str = this.o;
        return "Config(camera=" + strB + ", streams=" + this.b + ", exclusiveStreamGroups=" + this.c + ", input=" + this.d + ", postviewStream=" + this.e + ", sessionTemplate=" + strB2 + ", sessionParameters=" + this.g + ", sessionMode=" + strS0 + ", defaultTemplate=" + strB3 + ", defaultParameters=" + this.i + ", defaultListeners=" + this.j + ", graphStateListeners=" + this.k + ", requiredParameters=" + this.l + ", cameraBackendId=null, customCameraBackend=null, metadataTransform=" + this.m + ", flags=" + this.n + ", sessionColorSpace=" + (str == null ? "null" : u06.n("CameraColorSpace(colorSpaceName=", str, ")")) + ")";
    }
}
