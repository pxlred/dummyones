package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kk6 {
    public static final kk6 a = new kk6();
    public static final gd7 b = new gd7("[\\\\/:*?\"<>|\\p{Cc}]");

    public static ArrayList a(xb8 xb8Var) {
        List listS0 = rp8.s0(xb8Var.c, new String[]{", "}, 6);
        ArrayList arrayList = new ArrayList(j81.r0(listS0, 10));
        Iterator it = listS0.iterator();
        while (it.hasNext()) {
            um2.u((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static HashSet c(Context context, Uri uri, String str) {
        HashSet hashSet = new HashSet();
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, "relative_path = ? OR relative_path = ?", new String[]{str.concat("/"), str}, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        String string = cursorQuery.getString(0);
                        if (string != null) {
                            hashSet.add(string);
                        }
                    } finally {
                    }
                }
                cursorQuery.close();
                return hashSet;
            }
        } catch (Throwable unused) {
        }
        return hashSet;
    }

    public static String d(String str) {
        return (rp8.S(str, ',') || rp8.S(str, '\"') || rp8.S(str, '\n')) ? u06.n("\"", zp8.L(str, "\"", "\"\""), "\"") : str;
    }

    public static boolean e(Context context, Uri uri, String str, String str2, String str3, String str4) throws IOException {
        Uri uriInsert;
        if (Build.VERSION.SDK_INT >= 29) {
            ContentResolver contentResolver = context.getContentResolver();
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", str2);
                contentValues.put("mime_type", str3);
                contentValues.put("relative_path", str);
                contentValues.put("is_pending", (Integer) 1);
                uriInsert = contentResolver.insert(uri, contentValues);
                if (uriInsert != null) {
                    try {
                        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert, "w");
                        if (outputStreamOpenOutputStream == null) {
                            throw new IOException("no output stream");
                        }
                        try {
                            byte[] bytes = str4.getBytes(cx0.a);
                            bytes.getClass();
                            outputStreamOpenOutputStream.write(bytes);
                            outputStreamOpenOutputStream.close();
                            ContentValues contentValues2 = new ContentValues();
                            contentValues2.put("is_pending", (Integer) 0);
                            contentResolver.update(uriInsert, contentValues2, null, null);
                            return true;
                        } finally {
                        }
                    } catch (Exception e) {
                        e = e;
                        StringBuilder sbO = um2.o("saving ", str2, " as ", str3, " into ");
                        sbO.append(str);
                        sbO.append(" failed");
                        Log.w("AuvalysExport", sbO.toString(), e);
                        if (uriInsert != null) {
                            try {
                                contentResolver.delete(uriInsert, null, null);
                            } catch (Throwable unused) {
                            }
                        }
                        return false;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                uriInsert = null;
            }
        }
        return false;
    }

    public static String f(String str, String str2, h13 h13Var) {
        String strN = u06.n(str, ".", str2);
        for (int i = 1; ((Boolean) h13Var.b(strN)).booleanValue() && i < 1000; i++) {
            strN = str + "_" + i + "." + str2;
        }
        return strN;
    }

    public static File g(Context context, String str, String str2) throws IOException {
        context.getClass();
        str2.getClass();
        File file = new File(context.getFilesDir(), "exports");
        file.mkdirs();
        long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.lastModified() < jCurrentTimeMillis && Build.VERSION.SDK_INT >= 29) {
                    file2.delete();
                }
            }
        }
        File file3 = new File(file, str);
        kp2.B0(file3, str2, cx0.a);
        return file3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c4 A[LOOP:0: B:51:0x00be->B:53:0x00c4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bq bqVar, List list, hk6 hk6Var, boolean z, fk1 fk1Var) {
        jk6 jk6Var;
        boolean z2;
        Map linkedHashMap;
        Object tg7Var;
        String str;
        String strN;
        List<xb8> list2 = list;
        if (fk1Var instanceof jk6) {
            jk6Var = (jk6) fk1Var;
            int i = jk6Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                jk6Var.l0 = i - Integer.MIN_VALUE;
            } else {
                jk6Var = new jk6(this, fk1Var);
            }
        }
        Object objV = jk6Var.j0;
        int i2 = jk6Var.l0;
        if (i2 == 0) {
            x32.R(objV);
            int iOrdinal = hk6Var.ordinal();
            if (iOrdinal == 0) {
                list2.getClass();
                StringBuilder sb = new StringBuilder("Title,Artist,Album,YouTube Video ID\n");
                for (xb8 xb8Var : list2) {
                    String strK = zp8.K(xb8Var.b, '\n', ' ');
                    if (rw.Z(strK)) {
                        strK = "'".concat(strK);
                    }
                    sb.append("\"" + zp8.L(strK, "\"", "\"\"") + "\"");
                    sb.append(',');
                    String strQ0 = i81.Q0(a(xb8Var), "; ", null, null, null, 62);
                    if (rw.Z(strQ0)) {
                        strQ0 = "'".concat(strQ0);
                    }
                    sb.append(d(strQ0));
                    sb.append(',');
                    String strConcat = xb8Var.f;
                    String str2 = "";
                    if (strConcat == null) {
                        strConcat = "";
                    }
                    if (rw.Z(strConcat)) {
                        strConcat = "'".concat(strConcat);
                    }
                    sb.append(d(strConcat));
                    sb.append(',');
                    if (!n72.I(xb8Var)) {
                        str2 = xb8Var.a;
                    }
                    sb.append(str2);
                    sb.append('\n');
                }
                return sb.toString();
            }
            if (iOrdinal != 1) {
                k91.d();
                return null;
            }
            if (list2 == null || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (n72.I((xb8) it.next())) {
                        try {
                            jv4 jv4VarS = bqVar.a().s();
                            jk6Var.h0 = list2;
                            z2 = z;
                            try {
                                jk6Var.i0 = z2;
                                jk6Var.l0 = 1;
                                objV = sd0.V(jk6Var, new wr4(b), jv4VarS.a, true, false);
                                jm1 jm1Var = jm1.X;
                                if (objV == jm1Var) {
                                    return jm1Var;
                                }
                                tg7Var = (List) objV;
                            } catch (Throwable th) {
                                th = th;
                                tg7Var = new tg7(th);
                                if (tg7Var instanceof tg7) {
                                }
                                Iterable iterable = (Iterable) tg7Var;
                                int iG0 = r65.g0(j81.r0(iterable, 10));
                                linkedHashMap = new LinkedHashMap(iG0 >= 16 ? iG0 : (byte) 16);
                                while (r0.hasNext()) {
                                }
                                list2.getClass();
                                StringBuilder sb2 = new StringBuilder("#EXTM3U\n");
                                while (r1.hasNext()) {
                                }
                                return sb2.toString();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z2 = z;
                            tg7Var = new tg7(th);
                            if (tg7Var instanceof tg7) {
                            }
                            Iterable iterable2 = (Iterable) tg7Var;
                            int iG02 = r65.g0(j81.r0(iterable2, 10));
                            linkedHashMap = new LinkedHashMap(iG02 >= 16 ? iG02 : (byte) 16);
                            while (r0.hasNext()) {
                            }
                            list2.getClass();
                            StringBuilder sb22 = new StringBuilder("#EXTM3U\n");
                            while (r1.hasNext()) {
                            }
                            return sb22.toString();
                        }
                    }
                }
            }
            z2 = z;
            linkedHashMap = he2.X;
            list2.getClass();
            StringBuilder sb222 = new StringBuilder("#EXTM3U\n");
            for (xb8 xb8Var2 : list2) {
                ArrayList arrayListA = a(xb8Var2);
                String str3 = xb8Var2.a;
                String strQ02 = i81.Q0(arrayListA, z2 ? " - " : ";", null, null, null, 62);
                int length = strQ02.length();
                String strN2 = xb8Var2.b;
                if (length != 0) {
                    strN2 = u06.n(strQ02, " - ", strN2);
                }
                sb222.append("#EXTINF:");
                Integer num = xb8Var2.g;
                sb222.append(num != null ? num.intValue() : -1);
                sb222.append(',');
                sb222.append(zp8.K(strN2, '\n', ' '));
                sb222.append('\n');
                if (n72.I(xb8Var2)) {
                    kv4 kv4Var = (kv4) linkedHashMap.get(str3);
                    if (kv4Var == null) {
                        strN = null;
                    } else {
                        String str4 = kv4Var.f;
                        if (tt3.o0(str4, "external_primary") || tt3.o0(str4, "external")) {
                            str = "/storage/emulated/0/";
                        } else {
                            String upperCase = str4.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            str = "/storage/" + upperCase + "/";
                        }
                        strN = u06.n(str, rp8.I0(kv4Var.d, '/'), kv4Var.e);
                    }
                    if (strN == null) {
                        String str5 = xb8Var2.p;
                        if (str5 != null) {
                            str3 = str5;
                        }
                    } else {
                        str3 = strN;
                    }
                    sb222.append(str3);
                    sb222.append('\n');
                } else if (z2) {
                    sb222.append("#YTM:");
                    sb222.append(str3);
                    sb222.append('\n');
                } else {
                    sb222.append("https://youtube.com/watch?v=");
                    sb222.append(str3);
                    sb222.append('\n');
                }
            }
            return sb222.toString();
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z3 = jk6Var.i0;
        List list3 = jk6Var.h0;
        try {
            x32.R(objV);
            z2 = z3;
            list2 = list3;
            tg7Var = (List) objV;
        } catch (Throwable th3) {
            th = th3;
            z2 = z3;
            list2 = list3;
            tg7Var = new tg7(th);
            if (tg7Var instanceof tg7) {
            }
            Iterable iterable22 = (Iterable) tg7Var;
            int iG022 = r65.g0(j81.r0(iterable22, 10));
            linkedHashMap = new LinkedHashMap(iG022 >= 16 ? iG022 : (byte) 16);
            while (r0.hasNext()) {
            }
            list2.getClass();
            StringBuilder sb2222 = new StringBuilder("#EXTM3U\n");
            while (r1.hasNext()) {
            }
            return sb2222.toString();
        }
        if (tg7Var instanceof tg7) {
            tg7Var = ge2.X;
        }
        Iterable iterable222 = (Iterable) tg7Var;
        int iG0222 = r65.g0(j81.r0(iterable222, 10));
        linkedHashMap = new LinkedHashMap(iG0222 >= 16 ? iG0222 : (byte) 16);
        for (Object obj : iterable222) {
            linkedHashMap.put(((kv4) obj).a, obj);
        }
        list2.getClass();
        StringBuilder sb22222 = new StringBuilder("#EXTM3U\n");
        while (r1.hasNext()) {
        }
        return sb22222.toString();
    }
}
