package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o11 {
    public static final n11 Companion = new n11();
    public static final g84[] g = {null, null, null, q42.I(fc4.X, new gs0((byte) 16)), null, null};
    public final int a;
    public final int b;
    public final boolean c;
    public final List d;
    public final String e;
    public final boolean f;

    public /* synthetic */ o11(int i, int i2, int i3, boolean z, List list, String str, boolean z2) {
        if ((i & 1) == 0) {
            this.a = 0;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z;
        }
        if ((i & 8) == 0) {
            this.d = ge2.X;
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            this.e = "";
        } else {
            this.e = str;
        }
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z2;
        }
    }

    public final z11 a() {
        a21 a21Var;
        int iB = v62.B(this.a, -11, 11);
        int i = 0;
        int iB2 = v62.B(this.b, 0, 7);
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.d) {
            k11 k11Var = (k11) obj;
            if (k11Var.b > k11Var.a) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        while (true) {
            a21Var = null;
            a21Var = null;
            a21Var = null;
            a21Var = null;
            if (i >= size) {
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            k11 k11Var2 = (k11) obj2;
            long j = k11Var2.a;
            String str = k11Var2.c;
            arrayList2.add(new pz0(j, k11Var2.b, str.length() != 0 ? sd0.T(str) : null));
        }
        String str2 = this.e;
        int iHashCode = str2.hashCode();
        if (iHashCode != 3105794) {
            if (iHashCode != 3288548) {
                if (iHashCode == 1379043793 && str2.equals("original")) {
                    a21Var = a21.Z;
                }
            } else if (str2.equals("keyc")) {
                a21Var = a21.Y;
            }
        } else if (str2.equals("easy")) {
            a21Var = a21.X;
        }
        return new z11(iB, iB2, this.c, arrayList2, a21Var, this.f);
    }

    public o11(int i, int i2, boolean z, ArrayList arrayList, String str, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = arrayList;
        this.e = str;
        this.f = z2;
    }
}
