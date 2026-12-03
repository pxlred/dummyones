package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sc9 {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final jx2[] d;
    public int e;

    static {
        String str = ao9.a;
        f = Integer.toString(0, 36);
        g = Integer.toString(1, 36);
    }

    public sc9(String str, jx2... jx2VarArr) {
        w02.A(jx2VarArr.length > 0);
        this.b = str;
        this.d = jx2VarArr;
        this.a = jx2VarArr.length;
        String str2 = jx2VarArr[0].o;
        this.c = TextUtils.isEmpty(str2) ? tj5.f(jx2VarArr[0].n) : tj5.f(str2);
        String str3 = jx2VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i = jx2VarArr[0].f | 16384;
        for (int i2 = 1; i2 < jx2VarArr.length; i2++) {
            String str4 = jx2VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                b(i2, "languages", jx2VarArr[0].d, jx2VarArr[i2].d);
                return;
            } else {
                if (i != (jx2VarArr[i2].f | 16384)) {
                    b(i2, "role flags", Integer.toBinaryString(jx2VarArr[0].f), Integer.toBinaryString(jx2VarArr[i2].f));
                    return;
                }
            }
        }
    }

    public static sc9 a(Bundle bundle) {
        jd7 jd7VarM;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f);
        if (parcelableArrayList == null) {
            xt2 xt2Var = fm3.Y;
            jd7VarM = jd7.i0;
        } else {
            jd7VarM = sg0.M(new xg0((byte) 19), parcelableArrayList);
        }
        return new sc9(bundle.getString(g, ""), (jx2[]) jd7VarM.toArray(new jx2[0]));
    }

    public static void b(int i, String str, String str2, String str3) {
        StringBuilder sbO = um2.o("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbO.append(str3);
        sbO.append("' (track ");
        sbO.append(i);
        sbO.append(")");
        r55.N("TrackGroup", "", new IllegalStateException(sbO.toString()));
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        jx2[] jx2VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(jx2VarArr.length);
        int length = jx2VarArr.length;
        int i = 0;
        while (i < length) {
            jx2 jx2Var = jx2VarArr[i];
            List list = jx2Var.r;
            Bundle bundle2 = new Bundle();
            bundle2.putString(jx2.S, jx2Var.a);
            bundle2.putString(jx2.T, jx2Var.b);
            String str = jx2.x0;
            fm3 fm3Var = jx2Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(fm3Var.size());
            int size = fm3Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = fm3Var.get(i2);
                i2++;
                b64 b64Var = (b64) obj;
                b64Var.getClass();
                Bundle bundle3 = new Bundle();
                jx2[] jx2VarArr2 = jx2VarArr;
                String str2 = b64Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(b64.c, str2);
                }
                bundle3.putString(b64.d, b64Var.b);
                arrayList2.add(bundle3);
                jx2VarArr = jx2VarArr2;
                length = i3;
            }
            jx2[] jx2VarArr3 = jx2VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(jx2.U, jx2Var.d);
            bundle2.putInt(jx2.V, jx2Var.e);
            bundle2.putInt(jx2.W, jx2Var.f);
            int i5 = jx2Var.g;
            if (i5 != jx2.R.g) {
                bundle2.putInt(jx2.y0, i5);
            }
            bundle2.putInt(jx2.X, jx2Var.h);
            bundle2.putInt(jx2.Y, jx2Var.i);
            bundle2.putString(jx2.Z, jx2Var.k);
            String str3 = jx2Var.m;
            if (str3 != null) {
                bundle2.putString(jx2.C0, str3);
            }
            bundle2.putString(jx2.a0, jx2Var.n);
            bundle2.putString(jx2.b0, jx2Var.o);
            bundle2.putInt(jx2.c0, jx2Var.p);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(jx2.d0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(jx2.e0, jx2Var.s);
            bundle2.putLong(jx2.f0, jx2Var.t);
            bundle2.putInt(jx2.g0, jx2Var.v);
            bundle2.putInt(jx2.h0, jx2Var.w);
            bundle2.putInt(jx2.A0, jx2Var.x);
            bundle2.putInt(jx2.B0, jx2Var.y);
            bundle2.putFloat(jx2.i0, jx2Var.z);
            bundle2.putInt(jx2.j0, jx2Var.A);
            bundle2.putFloat(jx2.k0, jx2Var.B);
            bundle2.putByteArray(jx2.l0, jx2Var.C);
            bundle2.putInt(jx2.m0, jx2Var.D);
            v81 v81Var = jx2Var.E;
            if (v81Var != null) {
                String str4 = jx2.n0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(v81.j, v81Var.a);
                bundle4.putInt(v81.k, v81Var.b);
                bundle4.putInt(v81.l, v81Var.c);
                bundle4.putByteArray(v81.m, v81Var.d);
                bundle4.putInt(v81.n, v81Var.e);
                bundle4.putInt(v81.o, v81Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(jx2.z0, jx2Var.F);
            bundle2.putInt(jx2.o0, jx2Var.G);
            bundle2.putInt(jx2.p0, jx2Var.H);
            bundle2.putInt(jx2.q0, jx2Var.I);
            bundle2.putInt(jx2.r0, jx2Var.J);
            bundle2.putInt(jx2.s0, jx2Var.K);
            bundle2.putInt(jx2.t0, jx2Var.L);
            bundle2.putInt(jx2.v0, jx2Var.N);
            bundle2.putInt(jx2.w0, jx2Var.O);
            bundle2.putInt(jx2.u0, jx2Var.P);
            arrayList.add(bundle2);
            i++;
            jx2VarArr = jx2VarArr3;
            length = i4;
        }
        bundle.putParcelableArrayList(f, arrayList);
        bundle.putString(g, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sc9.class == obj.getClass()) {
            sc9 sc9Var = (sc9) obj;
            if (this.b.equals(sc9Var.b) && Arrays.equals(this.d, sc9Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.d) + u06.c(527, 31, this.b);
        this.e = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
