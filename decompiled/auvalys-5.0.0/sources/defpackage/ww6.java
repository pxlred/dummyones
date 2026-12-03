package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.recognition.RecognitionActivity;
import java.io.File;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ww6 implements xw6, e43, f43, x28 {
    public final /* synthetic */ byte X;

    public ww6(rk rkVar) {
        this.X = (byte) 14;
    }

    public static hf7 b(String str, ig5 ig5Var) {
        Charset charset = cx0.a;
        if (ig5Var != null) {
            Pattern pattern = ig5.c;
            Charset charsetA = ig5Var.a(null);
            if (charsetA == null) {
                try {
                    ig5Var = k02.v(ig5Var + "; charset=utf-8");
                } catch (IllegalArgumentException unused) {
                    ig5Var = null;
                }
            } else {
                charset = charsetA;
            }
        }
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        int length = bytes.length;
        zn9.c(bytes.length, 0L, length);
        return new hf7(ig5Var, length, bytes);
    }

    public static z88 c() {
        return (z88) g98.b.s();
    }

    public static Intent d(ContextWrapper contextWrapper, boolean z, Long l, int i) {
        int i2 = RecognitionActivity.D0;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        Intent intentPutExtra = new Intent(contextWrapper, (Class<?>) RecognitionActivity.class).setAction("com.auvalys.music.action.RECOGNITION").putExtra("autostart", z);
        if (l != null && l.longValue() > 0) {
            intentPutExtra.putExtra("result_id", l.longValue());
        }
        Intent intentAddFlags = intentPutExtra.addFlags(268435456);
        intentAddFlags.getClass();
        return intentAddFlags;
    }

    public static z88 g(z88 z88Var) {
        if (z88Var instanceof lf9) {
            lf9 lf9Var = (lf9) z88Var;
            if (lf9Var.t == jl8.d()) {
                lf9Var.r = null;
                return z88Var;
            }
        }
        if (z88Var instanceof mf9) {
            mf9 mf9Var = (mf9) z88Var;
            if (mf9Var.i == jl8.d()) {
                mf9Var.h = null;
                return z88Var;
            }
        }
        z88 z88VarE = g98.e(z88Var, null, false);
        z88VarE.j();
        return z88VarE;
    }

    public static List m(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fe8 fe8VarQ = q((String) obj);
            if (fe8VarQ != null && !arrayList2.contains(fe8VarQ)) {
                arrayList2.add(fe8VarQ);
            }
        }
        if (arrayList2.isEmpty()) {
            return fe8.j0;
        }
        for (fe8 fe8Var : fe8.j0) {
            if (!arrayList2.contains(fe8Var)) {
                List list = fe8.j0;
                List listF0 = i81.F0(list, list.indexOf(fe8Var) + 1);
                int size2 = arrayList2.size();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i3 >= size2) {
                        i2 = -1;
                        break;
                    }
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    if (listF0.contains((fe8) obj2)) {
                        break;
                    }
                    i2++;
                }
                if (i2 < 0) {
                    arrayList2.add(fe8Var);
                } else if (i2 == 0) {
                    int size3 = arrayList2.size();
                    arrayList2.add(1 > size3 ? size3 : 1, fe8Var);
                } else {
                    arrayList2.add(i2, fe8Var);
                }
            }
        }
        fe8 fe8Var2 = fe8.u0;
        arrayList2.remove(fe8Var2);
        fe8 fe8Var3 = fe8.v0;
        arrayList2.remove(fe8Var3);
        arrayList2.add(fe8Var2);
        arrayList2.add(fe8Var3);
        return arrayList2;
    }

    public static Object n(h12 h12Var, f13 f13Var) {
        z88 lf9Var;
        z88 z88Var = (z88) g98.b.s();
        if (z88Var instanceof lf9) {
            lf9 lf9Var2 = (lf9) z88Var;
            if (lf9Var2.t == jl8.d()) {
                h13 h13Var = lf9Var2.r;
                h13 h13Var2 = lf9Var2.s;
                try {
                    ((lf9) z88Var).r = g98.i(h12Var, h13Var, true);
                    ((lf9) z88Var).s = h13Var2;
                    return f13Var.a();
                } finally {
                    lf9Var2.r = h13Var;
                    lf9Var2.s = h13Var2;
                }
            }
        }
        if (z88Var == null || (z88Var instanceof yq5)) {
            lf9Var = new lf9(z88Var instanceof yq5 ? (yq5) z88Var : null, h12Var, null, true, false);
        } else {
            lf9Var = z88Var.u(h12Var);
        }
        try {
            z88 z88VarJ = lf9Var.j();
            try {
                Object objA = f13Var.a();
                z88.q(z88VarJ);
                lf9Var.c();
                return objA;
            } catch (Throwable th) {
                z88.q(z88VarJ);
                throw th;
            }
        } catch (Throwable th2) {
            lf9Var.c();
            throw th2;
        }
    }

    public static sh8 p(Exception exc) {
        boolean z = exc instanceof bi8;
        sh8 sh8Var = sh8.j0;
        sh8 sh8Var2 = sh8.h0;
        sh8 sh8Var3 = sh8.l0;
        if (!z) {
            return exc instanceof wg8 ? sh8Var2 : exc instanceof sg8 ? sh8Var : exc instanceof tg8 ? sh8.k0 : ((exc instanceof vg8) || (exc instanceof UnknownHostException) || (exc instanceof ConnectException)) ? sh8Var3 : sh8.m0;
        }
        yg8 yg8Var = ((bi8) exc).X;
        return yg8Var instanceof wg8 ? sh8Var2 : yg8Var instanceof vg8 ? sh8Var3 : yg8Var instanceof sg8 ? sh8Var : sh8.i0;
    }

    public static fe8 q(String str) {
        Object next;
        dg2 dg2Var = fe8.x0;
        dg2Var.getClass();
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (true) {
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (((fe8) next).X.equals(str)) {
                break;
            }
        }
        return (fe8) next;
    }

    public static d18 t(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ur9((String) it.next()));
        }
        ge2 ge2Var = ge2.X;
        return new d18(arrayList, ge2Var, ge2Var);
    }

    public static ag7 u(cp0 cp0Var, qc4 qc4Var) {
        ao2 ao2VarH;
        or1 or1Var = new or1((Object) cp0Var, (byte) 4);
        List list = qc4Var.d;
        o32.z("ResolvedFeatureGroup", "resolveFeatureGroup: sessionConfig = " + qc4Var + ", lensFacing = " + cp0Var.t());
        Set set = qc4Var.c;
        if (set.isEmpty() && list.isEmpty()) {
            return null;
        }
        List list2 = qc4Var.g;
        if (set.isEmpty() && list.isEmpty()) {
            qi0.n("Must have at least one required or preferred feature");
            return null;
        }
        Iterator it = list2.iterator();
        while (true) {
            if (it.hasNext()) {
                jl9 jl9Var = (jl9) it.next();
                sm9.Y.getClass();
                if (jm8.h(jl9Var) == sm9.UNDEFINED) {
                    ao2VarH = new yn2(jl9Var);
                    break;
                }
            } else {
                Iterator it2 = set.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        zn2 zn2VarK = or1.k((o73) it2.next(), list2);
                        if (zn2VarK != null) {
                            ao2VarH = zn2VarK;
                            break;
                        }
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            zn2 zn2VarK2 = or1.k((o73) obj, list2);
                            if (zn2VarK2 != null) {
                                o32.z("DefaultFeatureGroupResolver", "resolveFeatureGroup: filtered out preferred feature due to " + zn2VarK2);
                            } else {
                                zn2VarK2 = null;
                            }
                            if (zn2VarK2 == null) {
                                arrayList.add(obj);
                            }
                        }
                        o32.z("DefaultFeatureGroupResolver", "resolveFeatureGroup: filteredPreferredFeatures = " + arrayList);
                        ao2VarH = or1Var.h(qc4Var, arrayList, 0, ge2.X);
                    }
                }
            }
        }
        if (ao2VarH instanceof wn2) {
            ag7 ag7Var = ((wn2) ao2VarH).a;
            o32.z("ResolvedFeatureGroup", "resolvedFeatureGroup = " + ag7Var);
            return ag7Var;
        }
        if (ao2VarH instanceof xn2) {
            qi0.n("Feature group is not supported");
            return null;
        }
        if (ao2VarH instanceof yn2) {
            throw new IllegalArgumentException(((yn2) ao2VarH).a + " is not supported");
        }
        if (!(ao2VarH instanceof zn2)) {
            k91.d();
            return null;
        }
        zn2 zn2Var = (zn2) ao2VarH;
        throw new IllegalArgumentException(zn2Var.a + " must be added for " + zn2Var.b);
    }

    public static void v(z88 z88Var, z88 z88Var2, h13 h13Var) {
        if (z88Var != z88Var2) {
            z88Var2.getClass();
            z88.q(z88Var);
            z88Var2.c();
        } else if (z88Var instanceof lf9) {
            ((lf9) z88Var).r = h13Var;
        } else if (z88Var instanceof mf9) {
            ((mf9) z88Var).h = h13Var;
        } else {
            ju1.n("Non-transparent snapshot was reused: ", z88Var);
        }
    }

    public static boolean w(int i, boolean z) {
        int i2;
        if (!z || 29 > (i2 = Build.VERSION.SDK_INT) || i2 >= 33) {
            return false;
        }
        return i == 1 || i == 2 || i == 6;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d A[PHI: r9
      0x001d: PHI (r9v5 long) = (r9v2 long), (r9v6 long) binds: [B:17:0x002a, B:10:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0073 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean x(int i, int i2, long j, boolean z, boolean z2, ta2 ta2Var) {
        long j2;
        long j3;
        boolean zW = w(i, z2);
        if (zW) {
            Log.d("CXCP", "shouldRetry: Active resume mode is activated");
        }
        if (zW) {
            j2 = sh7.b;
            if (ta2Var != null) {
                j3 = ta2Var.X;
                if (ta2.c(j2, j3) >= 0) {
                }
            }
        } else {
            j2 = sh7.a;
            if (ta2Var != null) {
                j3 = ta2Var.X;
                if (ta2.c(j2, j3) >= 0) {
                    j2 = j3;
                }
            }
        }
        if (ta2.c(j, j2) <= 0) {
            if (i == 0) {
                if (i2 <= 1) {
                    return true;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            if (!z || i2 <= 1) {
                            }
                        } else if (i != 4 && i != 5 && i != 6 && i != 7) {
                            if (i == 8) {
                                if (i2 <= 1) {
                                }
                            } else if (i != 10) {
                                if (i == 11) {
                                    if (i2 <= 1) {
                                    }
                                } else if (i != 12 && i != 13) {
                                    Log.e("CXCP", "Unexpected CameraError: " + rh7.i);
                                    return false;
                                }
                            }
                        }
                    }
                    return true;
                }
                if (Build.VERSION.SDK_INT >= 29 || i2 <= 1) {
                }
            }
        }
        return false;
    }

    @Override // defpackage.x28
    public js2 a(zq8 zq8Var) {
        switch (this.X) {
            case 28:
                return new m6(v28.X, (byte) 4);
            default:
                return new m6(zq8Var, (byte) 9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013c A[PHI: r17 r19 r20
      0x013c: PHI (r17v3 int) = (r17v4 int), (r17v5 int), (r17v5 int) binds: [B:36:0x00b1, B:51:0x0114, B:59:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x013c: PHI (r19v3 java.util.ArrayList) = (r19v7 java.util.ArrayList), (r19v8 java.util.ArrayList), (r19v9 java.util.ArrayList) binds: [B:36:0x00b1, B:51:0x0114, B:59:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x013c: PHI (r20v2 long) = (r20v3 long), (r20v4 long), (r20v4 long) binds: [B:36:0x00b1, B:51:0x0114, B:59:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r3v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(bq bqVar, String str, List list, long j, fk1 fk1Var) {
        c18 c18Var;
        long j2;
        List list2;
        ArrayList arrayList;
        int i;
        long j3;
        ArrayList arrayList2;
        ArrayList arrayList3;
        g76 g76Var;
        if (fk1Var instanceof c18) {
            c18Var = (c18) fk1Var;
            int i2 = c18Var.l0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c18Var.l0 = i2 - Integer.MIN_VALUE;
            } else {
                c18Var = new c18(this, fk1Var);
            }
        }
        Object objX = c18Var.j0;
        int i3 = c18Var.l0;
        ?? r3 = 0;
        ArrayList arrayList4 = null;
        int i4 = 1;
        if (i3 == 0) {
            x32.R(objX);
            if (list.isEmpty()) {
                return t(list);
            }
            w52 w52Var = new w52(bqVar, str, r3, (byte) 5);
            c18Var.h0 = list;
            j2 = j;
            c18Var.i0 = j2;
            c18Var.l0 = 1;
            objX = c0a.x(3000L, w52Var, c18Var);
            jm1 jm1Var = jm1.X;
            if (objX == jm1Var) {
                return jm1Var;
            }
            list2 = list;
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = c18Var.i0;
            list2 = c18Var.h0;
            x32.R(objX);
        }
        rc8 rc8Var = (rc8) objX;
        if (rc8Var == null) {
            return t(list2);
        }
        long j4 = rc8Var.e;
        b15 b15Var = rc8Var.b;
        long j5 = j2 + j4;
        b15Var.getClass();
        su8 su8Var = b15Var.b;
        List list3 = b15Var.a;
        list2.getClass();
        int i5 = 0;
        if (!list2.isEmpty()) {
            int size = list3.size();
            long j6 = Long.MAX_VALUE;
            int i6 = 0;
            while (i6 < size) {
                if (((k05) list3.get(i6)).f) {
                    arrayList = arrayList4;
                    i = i4;
                } else {
                    i = i4;
                    if (tt3.o0(((k05) list3.get(i6)).a, list2.get(i5))) {
                        ArrayList arrayList5 = new ArrayList(list2.size());
                        arrayList5.add(Integer.valueOf(i6));
                        int i7 = i6 + 1;
                        int size2 = list2.size();
                        ArrayList arrayList6 = arrayList4;
                        int i8 = i;
                        while (true) {
                            j3 = j5;
                            if (i8 >= size2) {
                                break;
                            }
                            while (i7 < list3.size() && (((k05) list3.get(i7)).f || !tt3.o0(((k05) list3.get(i7)).a, list2.get(i8)))) {
                                i7++;
                            }
                            if (i7 >= list3.size()) {
                                break;
                            }
                            arrayList5.add(Integer.valueOf(i7));
                            i7++;
                            i8++;
                            j5 = j3;
                        }
                        arrayList3 = arrayList6;
                        if (arrayList5.size() == list2.size()) {
                            long j7 = ((k05) list3.get(i6)).b;
                            long jAbs = 0;
                            if (j7 >= 0 && j3 >= 0) {
                                jAbs = Math.abs(j7 - j3);
                            }
                            arrayList3 = arrayList6;
                            if (jAbs < j6) {
                                arrayList2 = arrayList5;
                                j6 = jAbs;
                            } else {
                                arrayList2 = arrayList3;
                            }
                        }
                        i6++;
                        i5 = 0;
                        i4 = i;
                        j5 = j3;
                        arrayList4 = arrayList2;
                    } else {
                        arrayList = arrayList4;
                    }
                }
                j3 = j5;
                arrayList3 = arrayList;
                arrayList2 = arrayList3;
                i6++;
                i5 = 0;
                i4 = i;
                j5 = j3;
                arrayList4 = arrayList2;
            }
            r3 = arrayList4;
        }
        if (r3 == 0) {
            Log.i("AuvalysVideo", "lines not found (" + su8Var + ")");
            return t(list2);
        }
        ArrayList arrayListR = hl8.r(b15Var, r3, j4);
        if (r3.isEmpty()) {
            ge2 ge2Var = ge2.X;
            g76Var = new g76(ge2Var, ge2Var);
        } else {
            int iIntValue = ((Number) i81.J0(r3)).intValue();
            int iIntValue2 = ((Number) i81.R0(r3)).intValue();
            int i9 = iIntValue - 1;
            int iZ = m52.z(i9, 0, -1);
            ArrayList arrayList7 = new ArrayList();
            os3 os3Var = new os3(i9, iZ, -1);
            while (os3Var.Z) {
                Object next = os3Var.next();
                if (hl8.h(b15Var, ((Number) next).intValue())) {
                    arrayList7.add(next);
                }
            }
            List listF1 = i81.f1(i81.m1(arrayList7, 2));
            ps3 ps3VarN0 = v62.n0(iIntValue2 + 1, list3.size());
            ArrayList arrayList8 = new ArrayList();
            Iterator it = ps3VarN0.iterator();
            while (true) {
                os3 os3Var2 = (os3) it;
                if (!os3Var2.Z) {
                    break;
                }
                Object next2 = os3Var2.next();
                if (hl8.h(b15Var, ((Number) next2).intValue())) {
                    arrayList8.add(next2);
                }
            }
            g76Var = new g76(hl8.r(b15Var, listF1, j4), hl8.r(b15Var, i81.m1(arrayList8, 3), j4));
        }
        List list4 = (List) g76Var.X;
        List list5 = (List) g76Var.Y;
        Log.i("AuvalysVideo", "lines " + r3 + " (" + su8Var + ", offset " + j4 + " ms): " + i81.Q0(arrayListR, null, null, null, new fs7((byte) 17), 31));
        return new d18(arrayListR, list4, list5);
    }

    @Override // defpackage.xw6
    public void h() {
        switch (this.X) {
            case 0:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    @Override // defpackage.xw6
    public void i(int i, Object obj) {
        String str;
        switch (this.X) {
            case 0:
                break;
            default:
                switch (i) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case DictionaryEntry.READING /* 11 */:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i != 6 && i != 7 && i != 8) {
                    Log.d("ProfileInstaller", str);
                    break;
                } else {
                    Log.e("ProfileInstaller", str, (Throwable) obj);
                    break;
                }
                break;
        }
    }

    public w98 o(Context context) {
        w98 w98Var;
        context.getClass();
        w98 w98Var2 = w98.c;
        if (w98Var2 != null) {
            return w98Var2;
        }
        synchronized (this) {
            w98Var = w98.c;
            if (w98Var == null) {
                w98Var = new w98(new File(context.getApplicationContext().getNoBackupFilesDir(), "account_sync"));
                w98.c = w98Var;
            }
        }
        return w98Var;
    }

    public String toString() {
        switch (this.X) {
            case 15:
                int iHashCode = hashCode();
                y76.q(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return u06.o("CreationExtras.Key@", string, "<", dd7.a(qo7.class).c(), ">");
            case 16:
                int iHashCode2 = hashCode();
                y76.q(16);
                String string2 = Integer.toString(iHashCode2, 16);
                string2.getClass();
                return u06.o("CreationExtras.Key@", string2, "<", dd7.a(pu9.class).c(), ">");
            case 17:
                int iHashCode3 = hashCode();
                y76.q(16);
                String string3 = Integer.toString(iHashCode3, 16);
                string3.getClass();
                return u06.o("CreationExtras.Key@", string3, "<", dd7.a(Bundle.class).c(), ">");
            case 28:
                return "SharingStarted.Eagerly";
            case 29:
                return "SharingStarted.Lazily";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ww6(byte b) {
        this.X = b;
    }

    private final void r() {
    }

    private final void s(int i, Object obj) {
    }
}
