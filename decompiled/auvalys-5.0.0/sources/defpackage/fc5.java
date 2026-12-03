package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fc5 {
    public static final fc5 g = new tb5().a();
    public static final String h = Integer.toString(0, 36);
    public static final String i = Integer.toString(1, 36);
    public static final String j = Integer.toString(2, 36);
    public static final String k = Integer.toString(3, 36);
    public static final String l = Integer.toString(4, 36);
    public static final String m = Integer.toString(5, 36);
    public final String a;
    public final bc5 b;
    public final ac5 c;
    public final wc5 d;
    public final wb5 e;
    public final cc5 f;

    public fc5(String str, wb5 wb5Var, bc5 bc5Var, ac5 ac5Var, wc5 wc5Var, cc5 cc5Var) {
        this.a = str;
        this.b = bc5Var;
        this.c = ac5Var;
        this.d = wc5Var;
        this.e = wb5Var;
        this.f = cc5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static fc5 b(int i2, Bundle bundle) {
        wb5 wb5Var;
        cc5 cc5Var;
        Map mapA;
        yb5 yb5Var;
        sb5 sb5Var;
        jd7 jd7VarF;
        jd7 jd7VarM;
        bc5 bc5Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        ac5 ac5VarB = bundle2 == null ? ac5.f : ac5.b(bundle2);
        Bundle bundle3 = bundle.getBundle(j);
        wc5 wc5VarB = bundle3 == null ? wc5.L : wc5.b(i2, bundle3);
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            wb5Var = wb5.r;
        } else {
            ub5 ub5Var = new ub5();
            String str = vb5.j;
            vb5 vb5Var = vb5.i;
            long j2 = vb5Var.a;
            long j3 = vb5Var.d;
            long j4 = vb5Var.b;
            ub5Var.c(bundle4.getLong(str, j2));
            ub5Var.a(bundle4.getLong(vb5.k, vb5Var.c));
            ub5Var.c = bundle4.getBoolean(vb5.l, vb5Var.e);
            ub5Var.d = bundle4.getBoolean(vb5.m, vb5Var.f);
            ub5Var.e = bundle4.getBoolean(vb5.n, vb5Var.g);
            ub5Var.f = bundle4.getBoolean(vb5.q, vb5Var.h);
            long j5 = bundle4.getLong(vb5.o, j4);
            if (j5 != j4) {
                w02.A(j5 >= 0);
                ub5Var.a = j5;
            }
            long j6 = bundle4.getLong(vb5.p, j3);
            if (j6 != j3) {
                ub5Var.b(j6);
            }
            wb5Var = new wb5(ub5Var);
        }
        wb5 wb5Var2 = wb5Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            cc5Var = cc5.d;
        } else {
            z44 z44Var = new z44((byte) 3);
            z44Var.Y = (Uri) bundle5.getParcelable(cc5.e);
            z44Var.Z = bundle5.getString(cc5.f);
            z44Var.h0 = ao9.k(bundle5.getBundle(cc5.g));
            cc5Var = new cc5(z44Var);
        }
        cc5 cc5Var2 = cc5Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            bc5Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(bc5.k);
            if (bundle7 == null) {
                yb5Var = null;
            } else {
                String string2 = bundle7.getString(yb5.i);
                string2.getClass();
                UUID uuidFromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(yb5.j);
                String str2 = yb5.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str2);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    mapA = od7.k0;
                } else {
                    HashMap map = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str3 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str3);
                            if (string3 != null) {
                                map.put(str3, string3);
                            }
                        }
                    }
                    mapA = im3.a(map);
                }
                boolean z = bundle7.getBoolean(yb5.l, false);
                boolean z2 = bundle7.getBoolean(yb5.m, false);
                boolean z3 = bundle7.getBoolean(yb5.n, false);
                String str4 = yb5.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str4);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                fm3 fm3VarK = fm3.k(arrayList);
                byte[] byteArray = bundle7.getByteArray(yb5.p);
                xb5 xb5Var = new xb5();
                xb5Var.d = uuidFromString;
                xb5Var.e = uri;
                xb5Var.f = im3.a(mapA);
                xb5Var.a = z;
                xb5Var.c = z3;
                xb5Var.b = z2;
                xb5Var.g = fm3.k(fm3VarK);
                xb5Var.h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
                yb5Var = new yb5(xb5Var);
            }
            Bundle bundle10 = bundle6.getBundle(bc5.l);
            if (bundle10 == null) {
                sb5Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(sb5.b);
                uri2.getClass();
                cj4 cj4Var = new cj4();
                cj4Var.X = uri2;
                sb5Var = new sb5(cj4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(bc5.m);
            if (parcelableArrayList == null) {
                xt2 xt2Var = fm3.Y;
                jd7VarF = jd7.i0;
            } else {
                cm3 cm3VarJ = fm3.j();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    cm3VarJ.c(new vn8(bundle11.getInt(vn8.h0, 0), bundle11.getInt(vn8.i0, 0), bundle11.getInt(vn8.j0, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                jd7VarF = cm3VarJ.f();
            }
            jd7 jd7Var = jd7VarF;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(bc5.o);
            if (parcelableArrayList2 == null) {
                xt2 xt2Var2 = fm3.Y;
                jd7VarM = jd7.i0;
            } else {
                jd7VarM = sg0.M(new xg0((byte) 12), parcelableArrayList2);
            }
            jd7 jd7Var2 = jd7VarM;
            long j7 = bundle6.getLong(bc5.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(bc5.i);
            uri3.getClass();
            bc5Var = new bc5(uri3, bundle6.getString(bc5.j), yb5Var, sb5Var, jd7Var, bundle6.getString(bc5.n), jd7Var2, j7);
        }
        return new fc5(string, wb5Var2, bc5Var, ac5VarB, wc5VarB, cc5Var2);
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [byte[], java.lang.Cloneable] */
    public final tb5 a() {
        xb5 xb5Var;
        tb5 tb5Var = new tb5();
        tb5Var.d = this.e.a();
        tb5Var.a = this.a;
        tb5Var.k = this.d;
        tb5Var.l = this.c.a();
        tb5Var.m = this.f;
        bc5 bc5Var = this.b;
        if (bc5Var != null) {
            tb5Var.g = bc5Var.f;
            tb5Var.c = bc5Var.b;
            tb5Var.b = bc5Var.a;
            tb5Var.f = bc5Var.e;
            tb5Var.h = bc5Var.g;
            yb5 yb5Var = bc5Var.c;
            if (yb5Var != null) {
                xb5Var = new xb5();
                xb5Var.d = yb5Var.a;
                xb5Var.e = yb5Var.b;
                xb5Var.f = yb5Var.c;
                xb5Var.a = yb5Var.d;
                xb5Var.b = yb5Var.e;
                xb5Var.c = yb5Var.f;
                xb5Var.g = yb5Var.g;
                xb5Var.h = yb5Var.h;
            } else {
                xb5Var = new xb5();
            }
            tb5Var.e = xb5Var;
            tb5Var.i = bc5Var.d;
            tb5Var.j = bc5Var.h;
        }
        return tb5Var;
    }

    public final Bundle c(int i2, boolean z) {
        bc5 bc5Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        ac5 ac5Var = ac5.f;
        ac5 ac5Var2 = this.c;
        if (!ac5Var2.equals(ac5Var)) {
            bundle.putBundle(i, ac5Var2.c());
        }
        wc5 wc5Var = wc5.L;
        wc5 wc5Var2 = this.d;
        if (!wc5Var2.equals(wc5Var)) {
            bundle.putBundle(j, wc5Var2.c(i2));
        }
        vb5 vb5Var = vb5.i;
        wb5 wb5Var = this.e;
        if (!wb5Var.equals(vb5Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = wb5Var.a;
            if (j2 != vb5Var.a) {
                bundle2.putLong(vb5.j, j2);
            }
            long j3 = wb5Var.c;
            if (j3 != vb5Var.c) {
                bundle2.putLong(vb5.k, j3);
            }
            long j4 = wb5Var.b;
            if (j4 != vb5Var.b) {
                bundle2.putLong(vb5.o, j4);
            }
            long j5 = wb5Var.d;
            if (j5 != vb5Var.d) {
                bundle2.putLong(vb5.p, j5);
            }
            boolean z2 = wb5Var.e;
            if (z2 != vb5Var.e) {
                bundle2.putBoolean(vb5.l, z2);
            }
            boolean z3 = wb5Var.f;
            if (z3 != vb5Var.f) {
                bundle2.putBoolean(vb5.m, z3);
            }
            boolean z4 = wb5Var.g;
            if (z4 != vb5Var.g) {
                bundle2.putBoolean(vb5.n, z4);
            }
            boolean z5 = wb5Var.h;
            if (z5 != vb5Var.h) {
                bundle2.putBoolean(vb5.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        cc5 cc5Var = cc5.d;
        cc5 cc5Var2 = this.f;
        if (!cc5Var2.equals(cc5Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = cc5Var2.a;
            if (uri != null) {
                bundle3.putParcelable(cc5.e, uri);
            }
            String str2 = cc5Var2.b;
            if (str2 != null) {
                bundle3.putString(cc5.f, str2);
            }
            Bundle bundle4 = cc5Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(cc5.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (bc5Var = this.b) != null) {
            fm3 fm3Var = bc5Var.g;
            List list = bc5Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(bc5.i, bc5Var.a);
            String str3 = bc5Var.b;
            if (str3 != null) {
                bundle5.putString(bc5.j, str3);
            }
            yb5 yb5Var = bc5Var.c;
            if (yb5Var != null) {
                String str4 = bc5.k;
                fm3 fm3Var2 = yb5Var.g;
                im3 im3Var = yb5Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(yb5.i, yb5Var.a.toString());
                Uri uri2 = yb5Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(yb5.j, uri2);
                }
                if (!im3Var.isEmpty()) {
                    String str5 = yb5.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : im3Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = yb5Var.d;
                if (z6) {
                    bundle6.putBoolean(yb5.l, z6);
                }
                boolean z7 = yb5Var.e;
                if (z7) {
                    bundle6.putBoolean(yb5.m, z7);
                }
                boolean z8 = yb5Var.f;
                if (z8) {
                    bundle6.putBoolean(yb5.n, z8);
                }
                if (!fm3Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(yb5.o, new ArrayList<>(fm3Var2));
                }
                byte[] bArr = yb5Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(yb5.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            sb5 sb5Var = bc5Var.d;
            if (sb5Var != null) {
                String str6 = bc5.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(sb5.b, sb5Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(bc5.m, sg0.p0(list, new xg0((byte) 10)));
            }
            String str7 = bc5Var.f;
            if (str7 != null) {
                bundle5.putString(bc5.n, str7);
            }
            if (!fm3Var.isEmpty()) {
                bundle5.putParcelableArrayList(bc5.o, sg0.p0(fm3Var, new xg0((byte) 11)));
            }
            long j6 = bc5Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(bc5.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc5)) {
            return false;
        }
        fc5 fc5Var = (fc5) obj;
        return Objects.equals(this.a, fc5Var.a) && this.e.equals(fc5Var.e) && Objects.equals(this.b, fc5Var.b) && this.c.equals(fc5Var.c) && Objects.equals(this.d, fc5Var.d) && Objects.equals(this.f, fc5Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        bc5 bc5Var = this.b;
        return this.f.hashCode() + ((this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((iHashCode + (bc5Var != null ? bc5Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
