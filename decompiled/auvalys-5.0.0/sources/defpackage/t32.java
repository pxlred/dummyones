package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.zip.ZipInputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class t32 {
    public static hl3 a;
    public static hl3 b;
    public static hl3 c;

    public static final float A(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        return ((j73) y76.D((Context) b33Var.k(ch.b)).e.v1(ce4.t, b33Var, 0).getValue()) == j73.Y ? 104.0f : 128.0f;
    }

    public static final ll5 B(ll5 ll5Var, aq5 aq5Var, lf1 lf1Var, int i, int i2) {
        ll5Var.getClass();
        aq5Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(170436431);
        float f = (i2 & 2) != 0 ? 0.78f : 0.95f;
        if (!((ez4) b33Var.k(i89.c)).b) {
            b33Var.q(false);
            return ll5Var;
        }
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = rr5.a(1.0f);
            b33Var.k0(objP);
        }
        um umVar = (um) objP;
        boolean zI = ((((i & 896) ^ 384) > 256 && b33Var.d(f)) || (i & 384) == 256) | b33Var.i(umVar);
        Object objP2 = b33Var.P();
        if (zI || objP2 == zh0Var) {
            objP2 = new dq7(aq5Var, umVar, f, (ek1) null);
            b33Var.k0(objP2);
        }
        mj7.W(b33Var, (v13) objP2, aq5Var);
        boolean zI2 = b33Var.i(umVar);
        Object objP3 = b33Var.P();
        if (zI2 || objP3 == zh0Var) {
            objP3 = new cc1(umVar, (byte) 17);
            b33Var.k0(objP3);
        }
        ll5 ll5VarC = yd5.C(ll5Var, (h13) objP3);
        b33Var.q(false);
        return ll5VarC;
    }

    public static final int C(int i, int i2, float f, int i3) {
        int i4 = (i2 >> i3) & 255;
        return v62.B(Math.round(((i4 - r1) * f) + ((i >> i3) & 255)), 0, 255);
    }

    public static w1a D(String str) {
        int i;
        int iNextIndex;
        w1a w1aVar = new w1a("#root", he2.X);
        ArrayList arrayList = new ArrayList();
        arrayList.add(w1aVar);
        int length = str.length();
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '<') {
                sb.append(cCharAt);
                i2++;
            } else if (zp8.M(i2, str, "<!--", z)) {
                int iC0 = rp8.c0(str, "-->", i2 + 4, z, 4);
                i2 = iC0 < 0 ? length : iC0 + 3;
            } else if (zp8.M(i2, str, "<![CDATA[", z)) {
                int i3 = i2 + 9;
                int iC02 = rp8.c0(str, "]]>", i3, z, 4);
                sb.append((CharSequence) str, i3, iC02 < 0 ? length : iC02);
                if (iC02 >= 0) {
                    i = iC02 + 3;
                    i2 = i;
                }
            } else if (zp8.M(i2, str, "<?", z) || zp8.M(i2, str, "<!", z)) {
                int iB0 = rp8.b0(str, '>', i2, 4);
                i2 = iB0 < 0 ? length : iB0 + 1;
                z = false;
            } else if (zp8.M(i2, str, "</", z)) {
                E(sb, arrayList);
                int iB02 = rp8.b0(str, '>', i2, 4);
                String string = rp8.D0(str.substring(i2 + 2, iB02 < 0 ? length : iB02)).toString();
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    }
                    if (((w1a) listIterator.previous()).a.equals(string)) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                if (iNextIndex > 0) {
                    while (arrayList.size() > iNextIndex) {
                        arrayList.remove(arrayList.size() - 1);
                    }
                }
                if (iB02 >= 0) {
                    i = iB02 + 1;
                    i2 = i;
                }
            } else {
                E(sb, arrayList);
                int i4 = i2 + 1;
                int length2 = i4;
                Character chValueOf = null;
                while (true) {
                    if (length2 >= str.length()) {
                        length2 = str.length() - 1;
                        break;
                    }
                    char cCharAt2 = str.charAt(length2);
                    if (chValueOf != null) {
                        if (cCharAt2 == chValueOf.charValue()) {
                            chValueOf = null;
                        }
                    } else if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                        chValueOf = Character.valueOf(cCharAt2);
                    } else if (cCharAt2 == '>') {
                        break;
                    }
                    length2++;
                }
                String strSubstring = str.substring(i4, length2);
                boolean zF = zp8.F(strSubstring, "/", z);
                if (zF) {
                    strSubstring = rp8.U(1, strSubstring);
                }
                int i5 = z ? 1 : 0;
                while (i5 < strSubstring.length() && !y76.L(strSubstring.charAt(i5))) {
                    i5++;
                }
                String strSubstring2 = strSubstring.substring(z ? 1 : 0, i5);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (i5 < strSubstring.length()) {
                    while (i5 < strSubstring.length() && y76.L(strSubstring.charAt(i5))) {
                        i5++;
                    }
                    int i6 = i5;
                    while (i6 < strSubstring.length() && strSubstring.charAt(i6) != '=' && !y76.L(strSubstring.charAt(i6))) {
                        i6++;
                    }
                    String strSubstring3 = strSubstring.substring(i5, i6);
                    i5 = i6;
                    while (i5 < strSubstring.length() && y76.L(strSubstring.charAt(i5))) {
                        i5++;
                    }
                    if (i5 < strSubstring.length() && strSubstring.charAt(i5) == '=') {
                        do {
                            i5++;
                            if (i5 >= strSubstring.length()) {
                                break;
                            }
                        } while (y76.L(strSubstring.charAt(i5)));
                        if (i5 >= strSubstring.length() || !(strSubstring.charAt(i5) == '\"' || strSubstring.charAt(i5) == '\'')) {
                            int i7 = i5;
                            while (i7 < strSubstring.length() && !y76.L(strSubstring.charAt(i7))) {
                                i7++;
                            }
                            if (strSubstring3.length() > 0) {
                                linkedHashMap.put(strSubstring3, strSubstring.substring(i5, i7));
                            }
                            i5 = i7;
                        } else {
                            char cCharAt3 = strSubstring.charAt(i5);
                            int i8 = i5 + 1;
                            int iB03 = rp8.b0(strSubstring, cCharAt3, i8, 4);
                            if (iB03 < 0) {
                                iB03 = strSubstring.length();
                            }
                            if (strSubstring3.length() > 0) {
                                List list = zz4.a;
                                linkedHashMap.put(strSubstring3, zz4.b(strSubstring.substring(i8, iB03)));
                            }
                            i5 = iB03 + 1;
                        }
                    } else if (strSubstring3.length() > 0) {
                        linkedHashMap.put(strSubstring3, "");
                    }
                }
                w1a w1aVar2 = new w1a(strSubstring2, linkedHashMap);
                ((w1a) i81.R0(arrayList)).c.add(w1aVar2);
                if (!zF) {
                    arrayList.add(w1aVar2);
                }
                i2 = length2 + 1;
                z = false;
            }
        }
        E(sb, arrayList);
        return (w1a) i81.L0(w1aVar.c());
    }

    public static final void E(StringBuilder sb, ArrayList arrayList) {
        if (sb.length() > 0) {
            List list = ((w1a) i81.R0(arrayList)).c;
            List list2 = zz4.a;
            list.add(new y1a(zz4.b(sb.toString())));
            sb.setLength(0);
        }
    }

    public static final long F(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) + ((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L));
        return (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
    }

    public static byte[] G(ZipInputStream zipInputStream, ng7 ng7Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        q(zipInputStream, byteArrayOutputStream, 8388608L, ng7Var, false);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    public static final void H(dt0 dt0Var, ek1 ek1Var, boolean z) {
        Object objP = dt0Var.p();
        Throwable thD = dt0Var.d(objP);
        Object tg7Var = thD != null ? new tg7(thD) : dt0Var.f(objP);
        if (!z) {
            ek1Var.u(tg7Var);
            return;
        }
        ek1Var.getClass();
        q32 q32Var = (q32) ek1Var;
        fk1 fk1Var = q32Var.i0;
        Object obj = q32Var.k0;
        zl1 zl1VarZ = fk1Var.z();
        Object objO0 = r55.o0(zl1VarZ, obj);
        yi9 yi9VarR0 = objO0 != r55.r ? dt1.r0(fk1Var, zl1VarZ, objO0) : null;
        try {
            fk1Var.u(tg7Var);
            if (yi9VarR0 == null || yi9VarR0.u0()) {
                r55.g0(zl1VarZ, objO0);
            }
        } catch (Throwable th) {
            if (yi9VarR0 == null || yi9VarR0.u0()) {
                r55.g0(zl1VarZ, objO0);
            }
            throw th;
        }
    }

    public static final long I(long j) {
        return (Math.round(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (Math.round(Float.intBitsToFloat((int) (j >> 32))) << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object J(File file, h13 h13Var, fk1 fk1Var) throws IOException {
        zo2 zo2Var;
        if (fk1Var instanceof zo2) {
            zo2Var = (zo2) fk1Var;
            int i = zo2Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                zo2Var.j0 = i - Integer.MIN_VALUE;
            } else {
                zo2Var = new zo2(fk1Var);
            }
        }
        Object obj = zo2Var.i0;
        int i2 = zo2Var.j0;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                File file2 = zo2Var.h0;
                x32.R(obj);
                return obj;
            }
            x32.R(obj);
            zo2Var.h0 = file;
            zo2Var.j0 = 1;
            Object objB = h13Var.b(zo2Var);
            Object obj2 = jm1.X;
            return objB == obj2 ? obj2 : objB;
        } catch (IOException e) {
            if (e instanceof nm1) {
                throw e;
            }
            file.getClass();
            if (!file.exists()) {
                throw o32.r(file, e);
            }
            if (file.isFile()) {
                if (file.canRead()) {
                    if (file.canWrite()) {
                        throw o32.r(file, e);
                    }
                    throw o32.r(file, e);
                }
                if (file.canWrite()) {
                    throw o32.r(file, e);
                }
                throw o32.r(file, e);
            }
            if (file.canRead()) {
                if (file.canWrite()) {
                    throw o32.r(file, e);
                }
                throw o32.r(file, e);
            }
            if (file.canWrite()) {
                throw o32.r(file, e);
            }
            throw o32.r(file, e);
        }
    }

    public static final void K(h26 h26Var, int i, Object obj) {
        h26Var.j[(h26Var.k - h26Var.f[h26Var.g - 1].c) + i] = obj;
    }

    public static final void L(h26 h26Var, int i, Object obj, int i2, Object obj2) {
        int i3 = h26Var.k - h26Var.f[h26Var.g - 1].c;
        Object[] objArr = h26Var.j;
        objArr[i + i3] = obj;
        objArr[i3 + i2] = obj2;
    }

    public static final ll5 M(ll5 ll5Var, float f, p08 p08Var, boolean z, long j, long j2) {
        return (d72.a(f, 0.0f) > 0 || z) ? ll5Var.c(new i08(f, p08Var, z, j, j2)) : ll5Var;
    }

    public static ll5 N(ll5 ll5Var, float f, p08 p08Var, long j, long j2, int i) {
        boolean z = false;
        if ((i & 4) != 0 && d72.a(f, 0.0f) > 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            j = -72057594037927936L;
        }
        return M(ll5Var, f, p08Var, z, j, (i & 16) != 0 ? -72057594037927936L : j2);
    }

    public static final String O(Object obj) {
        return u06.n(obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName(), "@", String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1)));
    }

    public static final ll5 P(ll5 ll5Var, aq5 aq5Var, Float f, boolean z, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i, int i2) {
        ll5 ll5Var2;
        aq5 aq5Var2;
        ll5Var.getClass();
        aq5Var.getClass();
        f13Var2.getClass();
        f13 f13Var3 = null;
        Float f2 = (i2 & 2) != 0 ? null : f;
        boolean z2 = (i2 & 4) != 0 ? true : z;
        f13 f13Var4 = (i2 & 16) != 0 ? null : f13Var;
        b33 b33Var = (b33) lf1Var;
        z83 z83Var = (z83) b33Var.k(jg1.m);
        if (f2 != null) {
            b33Var.b0(388270050);
            aq5Var2 = aq5Var;
            ll5 ll5VarQ = Q(ll5Var, aq5Var2, f2.floatValue(), b33Var, i & 1022);
            b33Var.q(false);
            ll5Var2 = ll5VarQ;
        } else {
            ll5Var2 = ll5Var;
            aq5Var2 = aq5Var;
            b33Var.b0(388271238);
            b33Var.q(false);
        }
        xi7 xi7VarA = li7.a(true, 0.0f, ((k76) b33Var.k(i89.a)).e, null, 250);
        if (f13Var4 == null) {
            b33Var.b0(-848250097);
        } else {
            b33Var.b0(-848250096);
            boolean zI = b33Var.i(z83Var) | b33Var.g(f13Var4);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new sc0(z83Var, f13Var4, (byte) 4);
                b33Var.k0(objP);
            }
            f13Var3 = (f13) objP;
        }
        b33Var.q(false);
        return eh9.a0(ll5Var2, aq5Var2, xi7VarA, z2, null, null, f13Var3, f13Var2, 440);
    }

    public static final ll5 Q(ll5 ll5Var, aq5 aq5Var, float f, lf1 lf1Var, int i) {
        aq5 aq5Var2;
        ll5Var.getClass();
        aq5Var.getClass();
        b33 b33Var = (b33) lf1Var;
        boolean z = ((ez4) b33Var.k(i89.c)).b;
        if (z) {
            f -= 0.05f;
        }
        float f2 = f;
        Object objP = b33Var.P();
        Object obj = kf1.a;
        if (objP == obj) {
            objP = rr5.a(1.0f);
            b33Var.k0(objP);
        }
        um umVar = (um) objP;
        Float fValueOf = Float.valueOf(f2);
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean zI = ((((i & 112) ^ 48) > 32 && b33Var.g(aq5Var)) || (i & 48) == 32) | b33Var.i(umVar) | b33Var.d(f2) | b33Var.h(z);
        Object objP2 = b33Var.P();
        if (zI || objP2 == obj) {
            aq5Var2 = aq5Var;
            objP2 = new rm5(aq5Var2, umVar, f2, z, (ek1) null, (byte) 1);
            b33Var.k0(objP2);
        } else {
            aq5Var2 = aq5Var;
        }
        mj7.Y(aq5Var2, fValueOf, boolValueOf, (v13) objP2, b33Var);
        boolean zI2 = b33Var.i(umVar);
        Object objP3 = b33Var.P();
        if (zI2 || objP3 == obj) {
            objP3 = new cc1(umVar, (byte) 18);
            b33Var.k0(objP3);
        }
        return yd5.C(ll5Var, (h13) objP3);
    }

    public static final String R(float f) {
        if (Float.isNaN(f)) {
            return "NaN";
        }
        if (Float.isInfinite(f)) {
            return f < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0d, iMax);
        float f2 = f * fPow;
        int i = (int) f2;
        if (f2 - i >= 0.5f) {
            i++;
        }
        float f3 = i / fPow;
        return iMax > 0 ? String.valueOf(f3) : String.valueOf((int) f3);
    }

    public static final void a(f88 f88Var, ll5 ll5Var, lf1 lf1Var, int i) {
        ce1 ce1Var = ah.i;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-977568115);
        int i2 = (i & 6) == 0 ? (b33Var.g(f88Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(ce1Var) ? 256 : 128;
        }
        byte b2 = 0;
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            String strF = aq8.f(R.string.m3c_snackbar_pane_title, b33Var);
            Object objP = b33Var.P();
            Object obj = objP;
            if (objP == kf1.a) {
                mn2 mn2Var = new mn2();
                mn2Var.a = new Object();
                mn2Var.b = new ArrayList();
                b33Var.k0(mn2Var);
                obj = mn2Var;
            }
            mn2 mn2Var2 = (mn2) obj;
            Object obj2 = mn2Var2.a;
            ArrayList arrayList = mn2Var2.b;
            if (tt3.o0(f88Var, obj2)) {
                b33Var.b0(1443889109);
                b33Var.q(false);
            } else {
                b33Var.b0(1441886385);
                mn2Var2.a = f88Var;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList2.add((f88) ((ln2) arrayList.get(i3)).a);
                }
                ArrayList arrayList3 = new ArrayList(arrayList2);
                if (!arrayList3.contains(f88Var)) {
                    arrayList3.add(f88Var);
                }
                arrayList.clear();
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Object obj3 = arrayList3.get(i4);
                    if (obj3 != null) {
                        arrayList4.add(obj3);
                    }
                }
                int size3 = arrayList4.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    f88 f88Var2 = (f88) arrayList4.get(i5);
                    arrayList.add(new ln2(f88Var2, rw.Y(-1952400805, new la4((Object) f88Var2, (Object) f88Var, (Object) mn2Var2, (Object) strF, (byte) 28), b33Var)));
                }
                b33Var.q(false);
            }
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5Var);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            zb7 zb7VarA = b33Var.A();
            if (zb7VarA == null) {
                qi0.p("no recompose scope found");
                return;
            }
            zb7VarA.f();
            mn2Var2.c = zb7VarA;
            b33Var.b0(-1888182177);
            int size4 = arrayList.size();
            for (int i6 = 0; i6 < size4; i6++) {
                ln2 ln2Var = (ln2) arrayList.get(i6);
                f88 f88Var3 = (f88) ln2Var.a;
                ce1 ce1Var2 = ln2Var.b;
                b33Var.Z(1325010085, f88Var3);
                ce1Var2.d(rw.Y(-1893791890, new e88(f88Var3, b2), b33Var), b33Var, 6);
                b33Var.q(false);
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(f88Var, ll5Var, i, (byte) 26);
        }
    }

    public static final void b(ll5 ll5Var, final k94 k94Var, final k73 k73Var, final x46 x46Var, final tr2 tr2Var, final boolean z, final i46 i46Var, final at atVar, final xs xsVar, final x94 x94Var, final h13 h13Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        int i4;
        ll5 ll5Var2;
        b33 b33Var;
        boolean z2;
        Object v84Var;
        b33 b33Var2;
        int i5;
        k94 k94Var2;
        t44 t44Var;
        boolean z3;
        ll5 ll5VarH0;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-225647110);
        if ((i & 6) == 0) {
            i3 = (b33Var3.g(ll5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var3.g(k94Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? b33Var3.g(k73Var) : b33Var3.i(k73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var3.g(x46Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= b33Var3.h(false) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= b33Var3.h(true) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= b33Var3.g(tr2Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= b33Var3.h(z) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= b33Var3.g(i46Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= b33Var3.g(atVar) ? 536870912 : 268435456;
        }
        int i6 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (b33Var3.g(xsVar) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var3.g(x94Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= b33Var3.i(h13Var) ? 256 : 128;
        }
        if (b33Var3.S(i6 & 1, ((i6 & 306783379) == 306783378 && (i4 & 147) == 146) ? false : true)) {
            b33Var3.X();
            if ((i & 1) != 0 && !b33Var3.B()) {
                b33Var3.V();
            }
            b33Var3.r();
            int i7 = i6 >> 3;
            int i8 = i7 & 14;
            int i9 = i8 | ((i4 >> 3) & 112);
            zq5 zq5VarT = n62.T(h13Var, b33Var3);
            byte b2 = 6;
            boolean z4 = (((i9 & 14) ^ 6) > 4 && b33Var3.g(k94Var)) || (i9 & 6) == 4;
            Object objP = b33Var3.P();
            zh0 zh0Var = kf1.a;
            if (z4 || objP == zh0Var) {
                s57 s57Var = s57.i0;
                ay3 ay3Var = new ay3(zq5VarT, b2);
                z44 z44Var = o98.a;
                objP = new r84(new j12(new by1(new j12(ay3Var, s57Var), k94Var, (byte) 29), s57Var), pj8.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 0);
                b33Var3.k0(objP);
            }
            t44 t44Var2 = (t44) objP;
            int i10 = i8 | ((i6 >> 9) & 112);
            boolean z5 = ((((i10 & 112) ^ 48) > 32 && b33Var3.h(false)) || (i10 & 48) == 32) | ((((i10 & 14) ^ 6) > 4 && b33Var3.g(k94Var)) || (i10 & 6) == 4);
            Object objP2 = b33Var3.P();
            if (z5 || objP2 == zh0Var) {
                objP2 = new cc4(k94Var);
                b33Var3.k0(objP2);
            }
            cc4 cc4Var = (cc4) objP2;
            Object objP3 = b33Var3.P();
            if (objP3 == zh0Var) {
                objP3 = mj7.s0(b33Var3);
                b33Var3.k0(objP3);
            }
            im1 im1Var = (im1) objP3;
            t63 t63Var = (t63) b33Var3.k(jg1.h);
            boolean zBooleanValue = ((Boolean) b33Var3.k(jg1.z)).booleanValue();
            int i11 = i6 & 112;
            int i12 = i4;
            boolean z6 = (i11 == 32) | ((i12 & 112) == 32);
            Object objP4 = b33Var3.P();
            if (z6 || objP4 == zh0Var) {
                k94Var.getClass();
                if (!(x94Var instanceof nw1) && x94Var == null) {
                    k91.d();
                    return;
                } else {
                    k84 k84Var = new k84(x94Var);
                    objP4 = k84Var;
                    b33Var3.k0(objP4);
                }
            }
            k84 k84Var2 = (k84) objP4;
            boolean zG = (i11 == 32) | b33Var3.g(k84Var2);
            Object objP5 = b33Var3.P();
            if (zG || objP5 == zh0Var) {
                k94Var.getClass();
                k84Var2.getClass();
                z2 = zBooleanValue;
                objP5 = new xa4(new jr2(k84Var2, k94Var, (byte) 27));
                b33Var3.k0(objP5);
            } else {
                z2 = zBooleanValue;
            }
            xa4 xa4Var = (xa4) objP5;
            jm8 jm8Var = !z2 ? km8.a : null;
            int i13 = (i6 & 524272) | ((i12 << 18) & 3670016) | ((i6 >> 6) & 29360128);
            boolean zG2 = ((((i13 & 29360128) ^ 12582912) > 8388608 && b33Var3.g(atVar)) || (i13 & 12582912) == 8388608) | ((((i13 & 896) ^ 384) > 256 && b33Var3.g(k73Var)) || (i13 & 384) == 256) | ((((i13 & 112) ^ 48) > 32 && b33Var3.g(k94Var)) || (i13 & 48) == 32) | ((((i13 & 7168) ^ 3072) > 2048 && b33Var3.g(x46Var)) || (i13 & 3072) == 2048) | ((((57344 & i13) ^ 24576) > 16384 && b33Var3.h(false)) || (i13 & 24576) == 16384) | ((((458752 & i13) ^ 196608) > 131072 && b33Var3.h(true)) || (i13 & 196608) == 131072) | ((((i13 & 3670016) ^ 1572864) > 1048576 && b33Var3.g(xsVar)) || (i13 & 1572864) == 1048576) | b33Var3.g(t63Var) | b33Var3.g(xa4Var) | b33Var3.g(k84Var2);
            Object objP6 = b33Var3.P();
            if (zG2 || objP6 == zh0Var) {
                b33Var2 = b33Var3;
                i5 = 32;
                v84Var = new v84(k94Var, x46Var, t44Var2, k73Var, atVar, xsVar, im1Var, t63Var, jm8Var, xa4Var, k84Var2);
                k94Var2 = k94Var;
                t44Var = t44Var2;
                b33Var2.k0(v84Var);
            } else {
                k94Var2 = k94Var;
                v84Var = objP6;
                b33Var2 = b33Var3;
                t44Var = t44Var2;
                i5 = 32;
            }
            ma4 ma4Var = (ma4) v84Var;
            boolean z7 = i11 == i5;
            Object objP7 = b33Var2.P();
            if (z7 || objP7 == zh0Var) {
                objP7 = new zv(k94Var2, (byte) 4);
                b33Var2.k0(objP7);
            }
            boolean z8 = true;
            im8 im8VarT = i52.T(false, true, (f13) objP7, b33Var2, (i6 >> 12) & 126);
            q26 q26Var = q26.X;
            if (z) {
                b33Var2.b0(-624995557);
                if (((i8 ^ 6) <= 4 || !b33Var2.g(k94Var2)) && (i7 & 6) != 4) {
                    z8 = false;
                }
                Object objP8 = b33Var2.P();
                if (z8 || objP8 == zh0Var) {
                    objP8 = new j84(k94Var2);
                    b33Var2.k0(objP8);
                }
                z3 = false;
                ll5VarH0 = mj7.H0((j84) objP8, k94Var2.m, false, q26Var);
                b33Var2.q(false);
            } else {
                z3 = false;
                b33Var2.b0(-624699352);
                b33Var2.q(false);
                ll5VarH0 = il5.b;
            }
            ll5Var2 = ll5Var;
            b33Var = b33Var2;
            f72.c(t44Var, tt3.K0(eh9.o0(ah.F(ll5Var2.c(k94Var2.j).c(k94Var2.k), t44Var, cc4Var, q26Var, z, z3).c(ll5VarH0), k94Var2.l), k94Var2, q26Var, i46Var, z, z3, tr2Var, k94Var2.e, im8VarT), xa4Var, ma4Var, b33Var, 0);
        } else {
            ll5Var2 = ll5Var;
            b33Var = b33Var3;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final ll5 ll5Var3 = ll5Var2;
            zb7VarU.d = new v13() { // from class: t84
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    int iT02 = o42.t0(i2);
                    t32.b(ll5Var3, k94Var, k73Var, x46Var, tr2Var, z, i46Var, atVar, xsVar, x94Var, h13Var, (lf1) obj, iT0, iT02);
                    return dj9.a;
                }
            };
        }
    }

    public static final void c(wp7 wp7Var, ArrayList arrayList, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i) {
        int i2;
        wp7Var.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(230027645);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(wp7Var) : b33Var.i(wp7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var.g(arrayList) : b33Var.i(arrayList) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(f13Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.i(f13Var2) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            s57.y0.k(wp7Var, arrayList, f13Var, f13Var2, b33Var, (i2 & 7168) | (i2 & 14) | 24584 | (i2 & 112) | (i2 & 896));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ae1((byte) 7, i, wp7Var, arrayList, f13Var, f13Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final wp7 wp7Var, final ArrayList arrayList, final jv7 jv7Var, String str, List list, List list2, final f13 f13Var, final f13 f13Var2, lf1 lf1Var, final int i, final int i2) {
        int i3;
        String str2;
        int i4;
        int i5;
        f13 f13Var3;
        f13 f13Var4;
        final List list3;
        final String str3;
        final List list4;
        zb7 zb7VarU;
        jv7Var.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-403068271);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? b33Var.g(wp7Var) : b33Var.i(wp7Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? b33Var.g(arrayList) : b33Var.i(arrayList) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.e(jv7Var.ordinal()) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                str2 = str;
                i3 |= b33Var.g(str2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                i3 |= (32768 & i) == 0 ? b33Var.g(list) : b33Var.i(list) ? 16384 : 8192;
            }
            i5 = i3 | 196608;
            if ((1572864 & i) != 0) {
                f13Var3 = f13Var;
                i5 |= b33Var.i(f13Var3) ? 1048576 : 524288;
            } else {
                f13Var3 = f13Var;
            }
            if ((12582912 & i) != 0) {
                f13Var4 = f13Var2;
                i5 |= b33Var.i(f13Var4) ? 8388608 : 4194304;
            } else {
                f13Var4 = f13Var2;
            }
            if (b33Var.S(i5 & 1, (4793491 & i5) == 4793490)) {
                b33Var.V();
                list3 = list2;
                str3 = str2;
                list4 = list;
            } else {
                str3 = i6 != 0 ? null : str2;
                list3 = ge2.X;
                list4 = i4 != 0 ? list3 : list;
                s57.y0.m(wp7Var, arrayList, jv7Var, str3, list4, list3, f13Var3, f13Var4, b33Var, (i5 & 14) | 100663304 | (i5 & 112) | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (458752 & i5) | (3670016 & i5) | (i5 & 29360128));
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: tv7
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        t32.d(wp7Var, arrayList, jv7Var, str3, list4, list3, f13Var, f13Var2, (lf1) obj, o42.t0(i | 1), i2);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 3072;
        str2 = str;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        i5 = i3 | 196608;
        if ((1572864 & i) != 0) {
        }
        if ((12582912 & i) != 0) {
        }
        if (b33Var.S(i5 & 1, (4793491 & i5) == 4793490)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void e(String str, boolean z, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1249755490);
        int i2 = i | (b33Var2.g(str) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= b33Var2.h(z) ? 32 : 16;
        }
        int i3 = i2 | (b33Var2.i(f13Var) ? 256 : 128);
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            fk7 fk7VarA = hk7.a(50);
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(eh9.Z(rr5.B(il5Var, fk7VarA).c(z ? bi1.h(il5Var, k76Var.h, oz.z) : bi1.j(il5Var, 1.0f, k76Var.d, hk7.a(50))), false, null, null, f13Var, 15), 22.0f, z ? 14.0f : 10.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarG0);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, b85VarC);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            z69.b(str, null, z ? k76Var.j : k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).k, b33Var2, i3 & 14, 0, 131066);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zk(str, z, f13Var, i);
        }
    }

    public static final void f(th6 th6Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        th6 th6Var2;
        b33 b33Var;
        f13 f13Var2 = f13Var;
        th6Var.getClass();
        f13Var2.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1353364971);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var2.g(th6Var) : b33Var2.i(th6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.i(f13Var2) ? 32 : 16;
        }
        int i3 = i2;
        byte b3 = 1;
        byte b4 = 0;
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) b33Var2.k(ch.b);
            aj0 aj0Var = y76.D(context).e;
            du6 du6Var = dg6.n;
            pj8 pj8VarV1 = aj0Var.v1(du6Var, b33Var2, 0);
            Object objP = b33Var2.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = fo0.i(v62.B(((Number) aj0Var.T0(du6Var)).intValue(), 5, 120), b33Var2);
            }
            b86 b86Var = (b86) objP;
            k76 k76Var = (k76) b33Var2.k(i89.a);
            String strI = un9.i(R.string.playback_reset, b33Var2);
            boolean zG = b33Var2.g(pj8VarV1);
            Object objP2 = b33Var2.P();
            if (zG || objP2 == obj) {
                objP2 = new sf6(pj8VarV1, b86Var, b4);
                b33Var2.k0(objP2);
            }
            d22 d22Var = new d22(strI, false, false, (f13) objP2, 86);
            String strI2 = un9.i(R.string.playback_cancel, b33Var2);
            Object objP3 = b33Var2.P();
            if (objP3 == obj) {
                objP3 = new ou5((byte) 20);
                b33Var2.k0(objP3);
            }
            d22 d22Var2 = new d22(strI2, false, false, (f13) objP3, 126);
            String strI3 = un9.i(R.string.playback_ok, b33Var2);
            boolean z = (i3 & 14) == 4 || ((i3 & 8) != 0 && b33Var2.i(th6Var));
            Object objP4 = b33Var2.P();
            if (z || objP4 == obj) {
                objP4 = new sf6(th6Var, b86Var, b2);
                b33Var2.k0(objP4);
            }
            List listZ = r55.Z(d22Var, d22Var2, new d22(strI3, false, false, (f13) objP4, 124));
            x40 x40Var = new x40(k76Var, b86Var, pj8VarV1, aj0Var, context, th6Var, f13Var);
            th6Var2 = th6Var;
            b33Var = b33Var2;
            f13Var2 = f13Var;
            s22.a(null, null, listZ, f13Var2, null, false, rw.Y(2012554994, x40Var, b33Var2), b33Var, ((i3 << 6) & 7168) | 1572918, 48);
        } else {
            th6Var2 = th6Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new tf6(th6Var2, f13Var2, i, b3);
        }
    }

    public static final void g(i88 i88Var, ll5 ll5Var, x13 x13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1077081618);
        int i2 = (b33Var.g(ll5Var) ? 32 : 16) | i | 384;
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            x13Var = ah.i;
            f88 f88Var = (f88) i88Var.b.getValue();
            d4 d4Var = (d4) b33Var.k(jg1.b);
            boolean zG = b33Var.g(f88Var) | b33Var.i(d4Var);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                objP = new ub7((Object) f88Var, (Object) d4Var, (ek1) null, (byte) 12);
                b33Var.k0(objP);
            }
            mj7.W(b33Var, (v13) objP, f88Var);
            a((f88) i88Var.b.getValue(), ll5Var, b33Var, i2 & 1008);
        } else {
            b33Var.V();
        }
        x13 x13Var2 = x13Var;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((byte) 28, i, (Object) i88Var, (Object) ll5Var, (Object) x13Var2);
        }
    }

    public static final void h(th6 th6Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        th6Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1692690231);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(th6Var) : b33Var.i(th6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            pj8 pj8VarV1 = y76.D((Context) b33Var.k(ch.b)).e.v1(xd8.a, b33Var, 0);
            String strI = un9.i(R.string.sound_style_title, b33Var);
            String strI2 = un9.i(R.string.sound_ok, b33Var);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new ou5((byte) 21);
                b33Var.k0(objP);
            }
            n62.j(strI, null, r55.Y(new oo6(strI2, true, false, false, (f13) objP, 60)), f13Var, null, false, false, rw.Y(-785026070, new w(th6Var, pj8VarV1, (byte) 24), b33Var), b33Var, ((i2 << 6) & 7168) | 14155824, 48);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new tf6(th6Var, f13Var, i, b2);
        }
    }

    public static final void i(final th6 th6Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        th6Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(688495418);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(th6Var) : b33Var.i(th6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(f13Var) ? 32 : 16;
        }
        final byte b2 = 1;
        final byte b3 = 0;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            aj0 aj0Var = y76.D((Context) b33Var.k(ch.b)).e;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = wl1.i(v62.A(((Number) aj0Var.T0(xd8.b)).floatValue(), 0.25f, 2.0f), b33Var);
            }
            final a86 a86Var = (a86) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = fo0.i(v62.B(((Number) aj0Var.T0(xd8.c)).intValue(), -12, 12), b33Var);
            }
            final b86 b86Var = (b86) objP2;
            String strI = un9.i(R.string.playback_tempo_title, b33Var);
            String strI2 = un9.i(R.string.playback_ok, b33Var);
            int i3 = i2 & 14;
            boolean z = i3 == 4 || ((i2 & 8) != 0 && b33Var.i(th6Var));
            Object objP3 = b33Var.P();
            if (z || objP3 == zh0Var) {
                objP3 = new f13() { // from class: uf6
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b4 = b3;
                        dj9 dj9Var = dj9.a;
                        b86 b86Var2 = b86Var;
                        a86 a86Var2 = a86Var;
                        th6 th6Var2 = th6Var;
                        switch (b4) {
                            case 0:
                                th6Var2.s(a86Var2.h(), b86Var2.h());
                                break;
                            default:
                                a86Var2.i(1.0f);
                                b86Var2.i(0);
                                th6Var2.s(1.0f, 0);
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP3);
            }
            d22 d22Var = new d22(strI2, false, false, (f13) objP3, 124);
            String strI3 = un9.i(R.string.playback_reset, b33Var);
            boolean z2 = i3 == 4 || ((i2 & 8) != 0 && b33Var.i(th6Var));
            Object objP4 = b33Var.P();
            if (z2 || objP4 == zh0Var) {
                objP4 = new f13() { // from class: uf6
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b4 = b2;
                        dj9 dj9Var = dj9.a;
                        b86 b86Var2 = b86Var;
                        a86 a86Var2 = a86Var;
                        th6 th6Var2 = th6Var;
                        switch (b4) {
                            case 0:
                                th6Var2.s(a86Var2.h(), b86Var2.h());
                                break;
                            default:
                                a86Var2.i(1.0f);
                                b86Var2.i(0);
                                th6Var2.s(1.0f, 0);
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP4);
            }
            s22.a(strI, null, r55.Z(d22Var, new d22(strI3, false, false, (f13) objP4, 94)), f13Var, null, false, rw.Y(1679843795, new w(a86Var, b86Var, (byte) 23), b33Var), b33Var, 1572912 | ((i2 << 6) & 7168), 48);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new tf6(th6Var, f13Var, i, b3);
        }
    }

    public static final void j(t39 t39Var, Context context, boolean z, CharSequence charSequence, long j) {
        if (q79.c(j) || charSequence.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        List list = (List) r55.o.b(context);
        if (list.isEmpty()) {
            return;
        }
        t39Var.a();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ResolveInfo resolveInfo = (ResolveInfo) list.get(i);
            t39Var.a.a(new c49(new cw6(i), resolveInfo.loadLabel(packageManager).toString(), 0, new c25(context, resolveInfo, z, charSequence, j)));
        }
        t39Var.a();
    }

    public static int k(my5 my5Var, boolean z) {
        int i = my5Var.Y;
        int i2 = my5Var.Z;
        int i3 = z ? i2 : i;
        if (!z) {
            i = i2;
        }
        byte[][] bArr = (byte[][]) my5Var.h0;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            byte b2 = -1;
            int i6 = 0;
            for (int i7 = 0; i7 < i; i7++) {
                byte b3 = z ? bArr[i5][i7] : bArr[i7][i5];
                if (b3 == b2) {
                    i6++;
                } else {
                    if (i6 >= 5) {
                        i4 += i6 - 2;
                    }
                    i6 = 1;
                    b2 = b3;
                }
            }
            if (i6 >= 5) {
                i4 = (i6 - 2) + i4;
            }
        }
        return i4;
    }

    public static final d76 l(ti3 ti3Var, Context context) {
        if (ti3Var instanceof jc0) {
            return eh9.d(new ti(((jc0) ti3Var).a), 1);
        }
        if (!(ti3Var instanceof t92)) {
            return new hk3(ti3Var);
        }
        Drawable drawableMutate = q42.k(ti3Var, context.getResources()).mutate();
        drawableMutate.setFilterBitmap(true);
        return new v92(drawableMutate);
    }

    public static final void m(iu9 iu9Var, ya4 ya4Var, ei4 ei4Var) {
        ya4Var.getClass();
        ei4Var.getClass();
        ko7 ko7Var = (ko7) iu9Var.c("androidx.lifecycle.savedstate.vm.tag");
        if (ko7Var == null || ko7Var.Z) {
            return;
        }
        ko7Var.d(ya4Var, ei4Var);
        oh4 oh4Var = ei4Var.i;
        if (oh4Var == oh4.Y || oh4Var.compareTo(oh4.h0) >= 0) {
            ya4Var.P();
        } else {
            ei4Var.a(new sw1((Object) ei4Var, (Object) ya4Var, (byte) 1));
        }
    }

    public static final Object n(tk4 tk4Var, vt8 vt8Var) throws Throwable {
        try {
            if (tk4Var.isDone()) {
                return f3.f(tk4Var);
            }
            dt0 dt0Var = new dt0(1, a52.N(vt8Var));
            dt0Var.q();
            tk4Var.a(new n23(tk4Var, dt0Var, (byte) 4), y22.X);
            dt0Var.s(new uk4(tk4Var));
            return dt0Var.o();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            cause.getClass();
            throw cause;
        }
    }

    public static final ll5 o(ll5 ll5Var, p08 p08Var, lf1 lf1Var, int i) {
        ll5Var.getClass();
        p08Var.getClass();
        b33 b33Var = (b33) lf1Var;
        return w43.a(ll5Var, p08Var, (k76) b33Var.k(i89.a), ((ez4) b33Var.k(i89.c)).a, (i & 2) == 0);
    }

    public static final long p(long j, xa2 xa2Var) {
        long j2;
        int iOrdinal = xa2Var.ordinal();
        if (iOrdinal == 2) {
            j2 = 1;
        } else if (iOrdinal == 3) {
            j2 = 1000;
        } else if (iOrdinal == 4) {
            j2 = 60000;
        } else if (iOrdinal == 5) {
            j2 = 3600000;
        } else {
            if (iOrdinal != 6) {
                ju1.n("Wrong unit for millisMultiplier: ", xa2Var);
                return 0L;
            }
            j2 = 86400000;
        }
        if (j == 0) {
            return 0L;
        }
        if (j == 1) {
            if (j2 <= 4611686018427387903L) {
                return j2;
            }
        } else if (j2 != 1) {
            int iNumberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(j)) - Long.numberOfLeadingZeros(j2);
            if (iNumberOfLeadingZeros < 63) {
                return j * j2;
            }
            if (iNumberOfLeadingZeros <= 63) {
                long j3 = j * j2;
                if (j3 <= 4611686018427387903L) {
                    return j3;
                }
            }
        } else if (j <= 4611686018427387903L) {
            return j;
        }
        return 4611686018427387903L;
    }

    public static long q(ZipInputStream zipInputStream, OutputStream outputStream, long j, ng7 ng7Var, boolean z) throws IOException {
        byte[] bArr = new byte[65536];
        long j2 = 0;
        while (true) {
            int i = zipInputStream.read(bArr);
            if (i < 0) {
                return j2;
            }
            long j3 = i;
            j2 += j3;
            if (j2 > j) {
                throw new e71("entry too large");
            }
            long j4 = ng7Var.b + j3;
            ng7Var.b = j4;
            if (j4 > 2147483648L) {
                throw new e71("backup too large");
            }
            if (z) {
                long j5 = ng7Var.d + j3;
                ng7Var.d = j5;
                if (j5 > 268435456) {
                    throw new e71("covers too large");
                }
            }
            outputStream.write(bArr, 0, i);
        }
    }

    public static final lt2 r(lj7 lj7Var, String[] strArr, h13 h13Var) {
        g76 g76Var;
        lj7Var.getClass();
        gu3 gu3VarE = lj7Var.e();
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        i52.Y(gu3VarE.a);
        ao aoVar = gu3VarE.b;
        aoVar.getClass();
        cz7 cz7Var = new cz7();
        byte b2 = 0;
        for (String str : strArr2) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) aoVar.d;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Set set = (Set) linkedHashMap.get(lowerCase);
            if (set != null) {
                cz7Var.addAll(set);
            } else {
                cz7Var.add(str);
            }
        }
        String[] strArr3 = (String[]) kz7.M(cz7Var).toArray(new String[0]);
        int length = strArr3.length;
        int[] iArr = new int[length];
        int i = 0;
        while (true) {
            if (i >= length) {
                g76Var = new g76(strArr3, iArr);
                break;
            }
            String str2 = strArr3[i];
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) aoVar.f;
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            Integer num = (Integer) linkedHashMap2.get(lowerCase2);
            if (num == null) {
                qi0.n("There is no table with name ".concat(str2));
                g76Var = null;
                break;
            }
            iArr[i] = num.intValue();
            i++;
        }
        String[] strArr4 = (String[]) g76Var.X;
        int[] iArr2 = (int[]) g76Var.Y;
        strArr4.getClass();
        iArr2.getClass();
        ek1 ek1Var = null;
        byte b3 = 1;
        return new lt2(w02.w(new ss2(new us2(new hr((Object) gu3VarE, ek1Var, (byte) 7), new m6(new re((Object) aoVar, (Object) iArr2, (Object) strArr4, ek1Var, (byte) 20), (byte) 8)), new ve1(gu3VarE, ek1Var, b3), b2), -1), lj7Var, h13Var, b3);
    }

    public static final long s(v66 v66Var) {
        return k75.n0(v66Var.l() * v66Var.p()) + (v66Var.k() * v66Var.p());
    }

    public static final w44 t(kr7 kr7Var, rf1 rf1Var, String str) {
        w44 w44Var;
        k21 k21Var = kr7Var.a;
        w44 w44Var2 = (w44) kr7Var.e.get(str);
        if (w44Var2 != null) {
            w44Var = w44Var2;
        } else {
            rf1Var.n().getClass();
            w44Var = null;
        }
        if (w44Var != null) {
            return w44Var;
        }
        ah.O(k21Var, str);
        throw null;
    }

    public static final w44 u(kr7 kr7Var, ep8 ep8Var, Object obj) {
        w44 w44Var;
        k21 k21Var = kr7Var.a;
        obj.getClass();
        w44 w44Var2 = (w44) kr7Var.d.get(dd7.a(obj.getClass()));
        if (w44Var2 != null) {
            w44Var = w44Var2;
        } else {
            ep8Var.e.getClass();
            k21Var.d(obj);
            w44Var = null;
        }
        if (w44Var == null) {
            w44Var = null;
        }
        if (w44Var != null) {
            return w44Var;
        }
        k21 k21VarA = dd7.a(obj.getClass());
        String strC = k21VarA.c();
        if (strC == null) {
            strC = String.valueOf(k21VarA);
        }
        ah.O(k21Var, strC);
        throw null;
    }

    public static final int v(float f, float f2) {
        return Math.round(v62.A(f2 + f, 0.0f, 1.0f) * 255.0f);
    }

    public static String w(Context context, s33 s33Var) {
        int i;
        context.getClass();
        switch (s33Var.ordinal()) {
            case 0:
                i = R.string.recap6_genre_POP_ID;
                break;
            case 1:
                i = R.string.recap6_genre_POP_JAWA;
                break;
            case 2:
                i = R.string.recap6_genre_DANGDUT;
                break;
            case 3:
                i = R.string.recap6_genre_CAMPURSARI;
                break;
            case 4:
                i = R.string.recap6_genre_KERONCONG;
                break;
            case 5:
                i = R.string.recap6_genre_KPOP;
                break;
            case 6:
                i = R.string.recap6_genre_JPOP;
                break;
            case 7:
                i = R.string.recap6_genre_POP;
                break;
            case 8:
                i = R.string.recap6_genre_INDIE;
                break;
            case 9:
                i = R.string.recap6_genre_ROCK;
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                i = R.string.recap6_genre_METAL;
                break;
            case DictionaryEntry.READING /* 11 */:
                i = R.string.recap6_genre_PUNK;
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                i = R.string.recap6_genre_HIPHOP;
                break;
            case 13:
                i = R.string.recap6_genre_RNB;
                break;
            case 14:
                i = R.string.recap6_genre_ELECTRONIC;
                break;
            case 15:
                i = R.string.recap6_genre_DJ;
                break;
            case 16:
                i = R.string.recap6_genre_JAZZ;
                break;
            case 17:
                i = R.string.recap6_genre_FOLK;
                break;
            case 18:
                i = R.string.recap6_genre_RELIGI;
                break;
            case 19:
                i = R.string.recap6_genre_CLASSICAL;
                break;
            case 20:
                i = R.string.recap6_genre_REGGAE;
                break;
            case 21:
                i = R.string.recap6_genre_LATIN;
                break;
            case 22:
                i = R.string.recap6_genre_COUNTRY;
                break;
            case 23:
                i = R.string.recap6_genre_BLUES;
                break;
            case 24:
                i = R.string.recap6_genre_LOFI;
                break;
            default:
                k91.d();
                return null;
        }
        String string = context.getString(i);
        string.getClass();
        return string;
    }

    public static final hl3 x() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.EventRepeat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(21.0f, 12.0f);
        w86Var.m(6.0f);
        w86Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86Var.g(-1.0f);
        w86Var.m(3.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(1.0f);
        w86Var.f(8.0f);
        w86Var.m(3.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.k(6.0f, 2.45f, 6.0f, 3.0f);
        w86Var.n(1.0f);
        w86Var.f(5.0f);
        w86Var.d(3.9f, 4.0f, 3.0f, 4.9f, 3.0f, 6.0f);
        w86Var.n(14.0f);
        w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86Var.g(7.0f);
        w86Var.n(-2.0f);
        w86Var.f(5.0f);
        w86Var.m(10.0f);
        w86Var.g(14.0f);
        w86Var.n(2.0f);
        w86Var.f(21.0f);
        w86Var.c();
        w86Var.j(15.13f, 20.0f);
        w86Var.e(-0.55f, 0.0f, -0.91f, 0.56f, -0.68f, 1.06f);
        w86Var.d(15.23f, 22.79f, 16.97f, 24.0f, 19.0f, 24.0f);
        w86Var.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        w86Var.l(-2.24f, -5.0f, -5.0f, -5.0f);
        w86Var.e(-1.36f, 0.0f, -2.6f, 0.55f, -3.5f, 1.43f);
        w86Var.i(0.0f, -0.68f);
        w86Var.e(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        w86Var.g(0.0f);
        w86Var.d(14.34f, 14.0f, 14.0f, 14.34f, 14.0f, 14.75f);
        w86Var.m(17.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(2.25f);
        w86Var.e(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        w86Var.n(0.0f);
        w86Var.e(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        w86Var.i(-0.7f, 0.0f);
        w86Var.e(0.63f, -0.62f, 1.5f, -1.0f, 2.45f, -1.0f);
        w86Var.e(1.93f, 0.0f, 3.5f, 1.57f, 3.5f, 3.5f);
        w86Var.l(-1.57f, 3.5f, -3.5f, 3.5f);
        w86Var.e(-1.42f, 0.0f, -2.64f, -0.85f, -3.19f, -2.06f);
        w86Var.d(15.69f, 20.17f, 15.42f, 20.0f, 15.13f, 20.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 y() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.HistoryToggleOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(15.1f, 19.37f, 1.0f, 1.74f);
        w86VarE.e(-0.96f, 0.44f, -2.01f, 0.73f, -3.1f, 0.84f);
        w86VarE.n(-2.02f);
        w86VarE.d(13.74f, 19.84f, 14.44f, 19.65f, 15.1f, 19.37f);
        w86VarE.c();
        w86VarE.j(4.07f, 13.0f);
        w86VarE.f(2.05f);
        w86VarE.e(0.11f, 1.1f, 0.4f, 2.14f, 0.84f, 3.1f);
        w86VarE.i(1.74f, -1.0f);
        w86VarE.d(4.35f, 14.44f, 4.16f, 13.74f, 4.07f, 13.0f);
        w86VarE.c();
        w86VarE.j(15.1f, 4.63f);
        w86VarE.i(1.0f, -1.74f);
        w86VarE.d(15.14f, 2.45f, 14.1f, 2.16f, 13.0f, 2.05f);
        w86VarE.n(2.02f);
        w86VarE.d(13.74f, 4.16f, 14.44f, 4.35f, 15.1f, 4.63f);
        um2.x(w86VarE, 19.93f, 11.0f, 2.02f);
        w86VarE.e(-0.11f, -1.1f, -0.4f, -2.14f, -0.84f, -3.1f);
        w86VarE.i(-1.74f, 1.0f);
        w86VarE.d(19.65f, 9.56f, 19.84f, 10.26f, 19.93f, 11.0f);
        w86VarE.c();
        w86VarE.j(8.9f, 19.37f);
        w86VarE.i(-1.0f, 1.74f);
        w86VarE.e(0.96f, 0.44f, 2.01f, 0.73f, 3.1f, 0.84f);
        w86VarE.n(-2.02f);
        w86VarE.d(10.26f, 19.84f, 9.56f, 19.65f, 8.9f, 19.37f);
        w86VarE.c();
        w86VarE.j(11.0f, 4.07f);
        w86VarE.m(2.05f);
        w86VarE.e(-1.1f, 0.11f, -2.14f, 0.4f, -3.1f, 0.84f);
        w86VarE.i(1.0f, 1.74f);
        w86VarE.d(9.56f, 4.35f, 10.26f, 4.16f, 11.0f, 4.07f);
        w86VarE.c();
        w86VarE.j(18.36f, 7.17f);
        w86VarE.i(1.74f, -1.01f);
        w86VarE.e(-0.63f, -0.87f, -1.4f, -1.64f, -2.27f, -2.27f);
        w86VarE.i(-1.01f, 1.74f);
        w86VarE.d(17.41f, 6.08f, 17.92f, 6.59f, 18.36f, 7.17f);
        w86VarE.c();
        w86VarE.j(4.63f, 8.9f);
        w86VarE.i(-1.74f, -1.0f);
        w86VarE.d(2.45f, 8.86f, 2.16f, 9.9f, 2.05f, 11.0f);
        w86VarE.g(2.02f);
        w86VarE.d(4.16f, 10.26f, 4.35f, 9.56f, 4.63f, 8.9f);
        w86VarE.c();
        w86VarE.j(19.93f, 13.0f);
        w86VarE.e(-0.09f, 0.74f, -0.28f, 1.44f, -0.56f, 2.1f);
        w86VarE.i(1.74f, 1.0f);
        w86VarE.e(0.44f, -0.96f, 0.73f, -2.01f, 0.84f, -3.1f);
        w86VarE.f(19.93f);
        w86VarE.c();
        w86VarE.j(16.83f, 18.36f);
        w86VarE.i(1.01f, 1.74f);
        w86VarE.e(0.87f, -0.63f, 1.64f, -1.4f, 2.27f, -2.27f);
        w86VarE.i(-1.74f, -1.01f);
        w86VarE.d(17.92f, 17.41f, 17.41f, 17.92f, 16.83f, 18.36f);
        u06.y(w86VarE, 7.17f, 5.64f, 6.17f, 3.89f);
        w86VarE.d(5.29f, 4.53f, 4.53f, 5.29f, 3.9f, 6.17f);
        w86VarE.i(1.74f, 1.01f);
        w86VarE.d(6.08f, 6.59f, 6.59f, 6.08f, 7.17f, 5.64f);
        u06.y(w86VarE, 5.64f, 16.83f, 3.9f, 17.83f);
        w86VarE.e(0.63f, 0.87f, 1.4f, 1.64f, 2.27f, 2.27f);
        w86VarE.i(1.01f, -1.74f);
        w86VarE.d(6.59f, 17.92f, 6.08f, 17.41f, 5.64f, 16.83f);
        u06.y(w86VarE, 12.0f, 7.0f, 12.0f, 7.0f);
        w86VarE.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarE.n(3.59f);
        w86VarE.e(0.0f, 0.53f, 0.21f, 1.04f, 0.59f, 1.41f);
        w86VarE.i(3.0f, 3.0f);
        w86VarE.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarE.i(0.0f, 0.0f);
        w86VarE.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86VarE.i(-3.0f, -3.0f);
        w86VarE.m(8.0f);
        w86VarE.d(13.0f, 7.45f, 12.55f, 7.0f, 12.0f, 7.0f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static final Bundle z(String str, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        qi0.n(u06.n("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
        return null;
    }
}
