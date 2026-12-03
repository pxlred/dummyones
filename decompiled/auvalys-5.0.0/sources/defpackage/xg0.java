package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xg0 implements r13 {
    public final /* synthetic */ byte a;

    @Override // defpackage.r13
    public final Object apply(Object obj) {
        jd7 jd7VarF;
        boolean z = true;
        switch (this.a) {
            case 0:
                dn2 dn2Var = (dn2) obj;
                dn2Var.getClass();
                return dn2Var.getClass().getSimpleName();
            case 1:
                return Integer.valueOf(((kq1) obj).r);
            case 2:
                long j = ((nq1) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 3:
                tc9 tc9Var = (tc9) obj;
                tc9Var.getClass();
                Bundle bundle = new Bundle();
                String str = tc9.e;
                jd7 jd7Var = tc9Var.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(jd7Var.h0);
                xt2 xt2VarListIterator = jd7Var.listIterator(0);
                while (xt2VarListIterator.hasNext()) {
                    arrayList.add(((sc9) xt2VarListIterator.next()).c());
                }
                bundle.putParcelableArrayList(str, arrayList);
                return bundle;
            case 4:
                return new ku1((zw8) obj);
            case 5:
                b64 b64Var = (b64) obj;
                return b64Var.a + ": " + b64Var.b;
            case 6:
                return (pc9) obj;
            case 7:
                return Boolean.valueOf(((List) obj).contains(String.class));
            case 8:
                return Boolean.valueOf(((List) obj).contains(Throwable.class));
            case 9:
                return Arrays.asList(((Constructor) obj).getParameterTypes());
            case DictionaryEntry.BASE_FORM /* 10 */:
                vn8 vn8Var = (vn8) obj;
                vn8Var.getClass();
                Bundle bundle2 = new Bundle();
                int i = vn8Var.X;
                if (i != 0) {
                    bundle2.putInt(vn8.h0, i);
                }
                int i2 = vn8Var.Y;
                if (i2 != 0) {
                    bundle2.putInt(vn8.i0, i2);
                }
                int i3 = vn8Var.Z;
                if (i3 != 0) {
                    bundle2.putInt(vn8.j0, i3);
                }
                return bundle2;
            case DictionaryEntry.READING /* 11 */:
                ec5 ec5Var = (ec5) obj;
                ec5Var.getClass();
                Bundle bundle3 = new Bundle();
                bundle3.putParcelable(ec5.h, ec5Var.a);
                String str2 = ec5Var.b;
                if (str2 != null) {
                    bundle3.putString(ec5.i, str2);
                }
                String str3 = ec5Var.c;
                if (str3 != null) {
                    bundle3.putString(ec5.j, str3);
                }
                int i4 = ec5Var.d;
                if (i4 != 0) {
                    bundle3.putInt(ec5.k, i4);
                }
                int i5 = ec5Var.e;
                if (i5 != 0) {
                    bundle3.putInt(ec5.l, i5);
                }
                String str4 = ec5Var.f;
                if (str4 != null) {
                    bundle3.putString(ec5.m, str4);
                }
                String str5 = ec5Var.g;
                if (str5 != null) {
                    bundle3.putString(ec5.n, str5);
                }
                return bundle3;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Bundle bundle4 = (Bundle) obj;
                Uri uri = (Uri) bundle4.getParcelable(ec5.h);
                uri.getClass();
                String string = bundle4.getString(ec5.i);
                String string2 = bundle4.getString(ec5.j);
                int i6 = bundle4.getInt(ec5.k, 0);
                int i7 = bundle4.getInt(ec5.l, 0);
                String string3 = bundle4.getString(ec5.m);
                String string4 = bundle4.getString(ec5.n);
                ph0 ph0Var = new ph0();
                ph0Var.c = uri;
                ph0Var.d = tj5.k(string);
                ph0Var.e = string2;
                ph0Var.a = i6;
                ph0Var.b = i7;
                ph0Var.f = string3;
                ph0Var.g = string4;
                return new ec5(ph0Var);
            case 13:
                String str6 = (String) obj;
                qw0 qw0Var = jg5.g;
                qw0Var.getClass();
                int length = str6.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (qw0Var.b(str6.charAt(length))) {
                            length--;
                        } else {
                            z = false;
                        }
                    }
                }
                if (z && !str6.isEmpty()) {
                    return str6;
                }
                StringBuilder sb = new StringBuilder(str6.length() + 16);
                sb.append('\"');
                while (i < str6.length()) {
                    char cCharAt = str6.charAt(i);
                    if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                        sb.append('\\');
                    }
                    sb.append(cCharAt);
                    i++;
                }
                sb.append('\"');
                return sb.toString();
            case 14:
                Collection collection = (Collection) obj;
                int i8 = om3.h0;
                if (collection instanceof om3) {
                    return (om3) collection;
                }
                boolean z2 = collection instanceof om3;
                int size = z2 ? ((nm3) ((pd7) ((om3) collection)).i()).size() : 11;
                mm3 mm3Var = new mm3();
                mm3Var.b = false;
                ix5 ix5Var = new ix5();
                ix5Var.d(size);
                mm3Var.a = ix5Var;
                if (z2) {
                    om3 om3Var = (om3) collection;
                    ix5 ix5Var2 = om3Var instanceof pd7 ? ((pd7) om3Var).i0 : null;
                    if (ix5Var2 != null) {
                        ix5Var.a(Math.max(ix5Var.c, ix5Var2.c));
                        i = ix5Var2.c == 0 ? -1 : 0;
                        while (i >= 0) {
                            w02.D(i, ix5Var2.c);
                            Object obj2 = ix5Var2.a[i];
                            w02.D(i, ix5Var2.c);
                            mm3Var.c(ix5Var2.b[i], obj2);
                            i++;
                            if (i >= ix5Var2.c) {
                                i = -1;
                            }
                        }
                    } else {
                        qm3 qm3VarJ = om3Var.j();
                        ix5 ix5Var3 = mm3Var.a;
                        ix5Var3.a(Math.max(ix5Var3.c, qm3VarJ.size()));
                        for (hx5 hx5Var : om3Var.j()) {
                            mm3Var.c(hx5Var.a(), hx5Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        mm3Var.a(it.next());
                    }
                }
                Objects.requireNonNull(mm3Var.a);
                if (mm3Var.a.c == 0) {
                    return pd7.l0;
                }
                mm3Var.b = true;
                return new pd7(mm3Var.a);
            case 15:
                return Long.valueOf(((nq1) obj).b);
            case 16:
                return Long.valueOf(((nq1) obj).c);
            case 17:
                return fm3.k(x32.T(new xg0((byte) 20), ((gd5) obj).l().b));
            case 18:
                return (pc9) obj;
            case 19:
                Bundle bundle5 = (Bundle) obj;
                jx2 jx2Var = jx2.R;
                ix2 ix2Var = new ix2();
                if (bundle5 != null) {
                    ClassLoader classLoader = sg0.class.getClassLoader();
                    String str7 = ao9.a;
                    bundle5.setClassLoader(classLoader);
                }
                String string5 = bundle5.getString(jx2.S);
                String str8 = jx2Var.a;
                if (string5 == null) {
                    string5 = str8;
                }
                ix2Var.a = string5;
                String string6 = bundle5.getString(jx2.T);
                String str9 = jx2Var.b;
                if (string6 == null) {
                    string6 = str9;
                }
                ix2Var.b = string6;
                ArrayList parcelableArrayList = bundle5.getParcelableArrayList(jx2.x0);
                if (parcelableArrayList == null) {
                    xt2 xt2Var = fm3.Y;
                    jd7VarF = jd7.i0;
                } else {
                    cm3 cm3VarJ = fm3.j();
                    for (int i9 = 0; i9 < parcelableArrayList.size(); i9++) {
                        Bundle bundle6 = (Bundle) parcelableArrayList.get(i9);
                        bundle6.getClass();
                        String string7 = bundle6.getString(b64.c);
                        String string8 = bundle6.getString(b64.d);
                        string8.getClass();
                        cm3VarJ.c(new b64(string7, string8));
                    }
                    jd7VarF = cm3VarJ.f();
                }
                ix2Var.c = fm3.k(jd7VarF);
                String string9 = bundle5.getString(jx2.U);
                String str10 = jx2Var.d;
                if (string9 == null) {
                    string9 = str10;
                }
                ix2Var.d = string9;
                ix2Var.e = bundle5.getInt(jx2.V, jx2Var.e);
                ix2Var.f = bundle5.getInt(jx2.W, jx2Var.f);
                ix2Var.g = bundle5.getInt(jx2.y0, jx2Var.g);
                ix2Var.h = bundle5.getInt(jx2.X, jx2Var.h);
                ix2Var.i = bundle5.getInt(jx2.Y, jx2Var.i);
                String string10 = bundle5.getString(jx2.Z);
                String str11 = jx2Var.k;
                if (string10 == null) {
                    string10 = str11;
                }
                ix2Var.j = string10;
                String string11 = bundle5.getString(jx2.C0);
                String str12 = jx2Var.m;
                if (string11 == null) {
                    string11 = str12;
                }
                ix2Var.l = string11;
                String string12 = bundle5.getString(jx2.a0);
                String str13 = jx2Var.n;
                if (string12 == null) {
                    string12 = str13;
                }
                ix2Var.m = tj5.k(string12);
                String string13 = bundle5.getString(jx2.b0);
                String str14 = jx2Var.o;
                if (string13 == null) {
                    string13 = str14;
                }
                ix2Var.n = tj5.k(string13);
                ix2Var.o = bundle5.getInt(jx2.c0, jx2Var.p);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray = bundle5.getByteArray(jx2.d0 + "_" + Integer.toString(i, 36));
                    if (byteArray == null) {
                        ix2Var.q = arrayList2;
                        ix2Var.r = (z92) bundle5.getParcelable(jx2.e0);
                        ix2Var.s = bundle5.getLong(jx2.f0, jx2Var.t);
                        ix2Var.u = bundle5.getInt(jx2.g0, jx2Var.v);
                        ix2Var.v = bundle5.getInt(jx2.h0, jx2Var.w);
                        ix2Var.w = bundle5.getInt(jx2.A0, jx2Var.x);
                        ix2Var.x = bundle5.getInt(jx2.B0, jx2Var.y);
                        ix2Var.y = bundle5.getFloat(jx2.i0, jx2Var.z);
                        ix2Var.z = bundle5.getInt(jx2.j0, jx2Var.A);
                        ix2Var.A = bundle5.getFloat(jx2.k0, jx2Var.B);
                        ix2Var.B = bundle5.getByteArray(jx2.l0);
                        ix2Var.C = bundle5.getInt(jx2.m0, jx2Var.D);
                        ix2Var.E = bundle5.getInt(jx2.z0, jx2Var.F);
                        Bundle bundle7 = bundle5.getBundle(jx2.n0);
                        if (bundle7 != null) {
                            ix2Var.D = new v81(bundle7.getInt(v81.j, -1), bundle7.getInt(v81.k, -1), bundle7.getInt(v81.l, -1), bundle7.getByteArray(v81.m), bundle7.getInt(v81.n, -1), bundle7.getInt(v81.o, -1));
                        }
                        ix2Var.F = bundle5.getInt(jx2.o0, jx2Var.G);
                        ix2Var.G = bundle5.getInt(jx2.p0, jx2Var.H);
                        ix2Var.H = bundle5.getInt(jx2.q0, jx2Var.I);
                        ix2Var.I = bundle5.getInt(jx2.r0, jx2Var.J);
                        ix2Var.J = bundle5.getInt(jx2.s0, jx2Var.K);
                        ix2Var.K = bundle5.getInt(jx2.t0, jx2Var.L);
                        ix2Var.M = bundle5.getInt(jx2.v0, jx2Var.N);
                        ix2Var.N = bundle5.getInt(jx2.w0, jx2Var.O);
                        ix2Var.O = bundle5.getInt(jx2.u0, jx2Var.P);
                        return new jx2(ix2Var);
                    }
                    arrayList2.add(byteArray);
                    i++;
                }
            case 20:
                return Integer.valueOf(((sc9) obj).c);
            case 21:
                hd9 hd9Var = (hd9) obj;
                hd9Var.getClass();
                Bundle bundle8 = new Bundle();
                bundle8.putBundle(hd9.f, hd9Var.b.c());
                bundle8.putIntArray(hd9.g, hd9Var.d);
                bundle8.putBooleanArray(hd9.h, hd9Var.e);
                bundle8.putBoolean(hd9.i, hd9Var.c);
                return bundle8;
            default:
                Bundle bundle9 = (Bundle) obj;
                Bundle bundle10 = bundle9.getBundle(hd9.f);
                bundle10.getClass();
                sc9 sc9VarA = sc9.a(bundle10);
                int[] intArray = bundle9.getIntArray(hd9.g);
                int i10 = sc9VarA.a;
                int[] iArr = new int[i10];
                if (intArray == null) {
                    intArray = iArr;
                }
                boolean[] booleanArray = bundle9.getBooleanArray(hd9.h);
                boolean[] zArr = new boolean[i10];
                if (booleanArray == null) {
                    booleanArray = zArr;
                }
                return new hd9(sc9VarA, bundle9.getBoolean(hd9.i, false), intArray, booleanArray);
        }
    }

    public /* synthetic */ xg0(byte b) {
        this.a = b;
    }
}
