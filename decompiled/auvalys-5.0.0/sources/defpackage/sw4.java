package defpackage;

import ai.onnxruntime.R;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.Log;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.io.Serializable;
import java.security.MessageDigest;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sw4 {
    public static final sw4 a = new sw4();
    public static final List b = r55.Z("alarms", "notifications", "ringtones", "podcasts", "audiobooks", "recordings", "call recordings", "voice recorder", "voicerecorder", "sound_recorder", "soundrecorder", "call_rec", "callrecorder", "whatsapp voice notes");
    public static final Set c = rt.i1(new String[]{"amr", "awb", "3gp", "3ga", "mid", "midi", "xmf", "mxmf", "imy", "ota", "rtttl", "rtx"});
    public static final or5 d = new or5();
    public static final sj8 e;
    public static final y67 f;

    static {
        sj8 sj8VarK = k75.k(gp7.a);
        e = sj8VarK;
        f = s22.k(sj8VarK);
    }

    public static String a(jw4 jw4Var) {
        String str = jw4Var.k;
        Long l = jw4Var.l;
        if (str == null || l == null || l.longValue() <= 0) {
            return null;
        }
        return "local:album:" + l;
    }

    public static String c(String str) {
        str.getClass();
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFKC);
        strNormalize.getClass();
        Locale locale = Locale.ROOT;
        String strR = fo0.r(locale, strNormalize, locale);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strR.length(); i++) {
            char cCharAt = strR.charAt(i);
            if (!y76.L(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        byte[] bytes = string.getBytes(cx0.a);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return "local:artist:".concat(i81.Q0(rt.d1(8, bArrDigest), "", null, null, new wr4((byte) 18), 30));
    }

    public static boolean d(Cursor cursor, int i) {
        return (i < 0 || cursor.isNull(i) || cursor.getInt(i) == 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ee A[PHI: r5
      0x01ee: PHI (r5v25 java.lang.String) = (r5v24 java.lang.String), (r5v31 java.lang.String) binds: [B:89:0x01d2, B:94:0x01e9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(Cursor cursor, String str, Uri uri, String str2, String str3, HashSet hashSet, ArrayList arrayList) throws IllegalArgumentException {
        boolean z;
        Object tg7Var;
        boolean z2;
        int i;
        int i2;
        int i3;
        String str4;
        String strV0;
        Locale locale;
        String str5;
        Integer num;
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_id");
        int columnIndex = cursor.getColumnIndex("title");
        int columnIndex2 = cursor.getColumnIndex("artist");
        int columnIndex3 = cursor.getColumnIndex("album");
        int columnIndex4 = cursor.getColumnIndex("album_id");
        int columnIndex5 = cursor.getColumnIndex("duration");
        int columnIndex6 = cursor.getColumnIndex("year");
        int columnIndex7 = cursor.getColumnIndex("date_added");
        int columnIndex8 = cursor.getColumnIndex("date_modified");
        int columnIndex9 = cursor.getColumnIndex("_size");
        int columnIndex10 = cursor.getColumnIndex("_display_name");
        int columnIndex11 = cursor.getColumnIndex("is_alarm");
        int columnIndex12 = cursor.getColumnIndex("is_notification");
        int columnIndex13 = cursor.getColumnIndex("is_ringtone");
        int i4 = columnIndex7;
        int columnIndex14 = cursor.getColumnIndex("is_podcast");
        int i5 = Build.VERSION.SDK_INT;
        int i6 = columnIndex9;
        int columnIndex15 = cursor.getColumnIndex(i5 >= 29 ? "relative_path" : "_data");
        int i7 = columnIndex8;
        int columnIndex16 = i5 >= 30 ? cursor.getColumnIndex("album_artist") : -1;
        char c2 = '/';
        try {
            String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
            absolutePath.getClass();
            z = false;
            try {
                tg7Var = rp8.G0(absolutePath, '/') + "/";
            } catch (Throwable th) {
                th = th;
                tg7Var = new tg7(th);
                z2 = tg7Var instanceof tg7;
                Object obj = tg7Var;
                String str6 = "";
                if (z2) {
                }
                String str7 = (String) obj;
                while (cursor.moveToNext()) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
        z2 = tg7Var instanceof tg7;
        Object obj2 = tg7Var;
        String str62 = "";
        if (z2) {
            obj2 = "";
        }
        String str72 = (String) obj2;
        while (cursor.moveToNext()) {
            int i8 = columnIndex3;
            int i9 = columnIndex4;
            long j = cursor.getLong(columnIndexOrThrow);
            int i10 = columnIndexOrThrow;
            if (hashSet.add(Long.valueOf(j))) {
                long j2 = columnIndex5 >= 0 ? cursor.getLong(columnIndex5) : 0L;
                if (j2 >= 30000 && !d(cursor, columnIndex11) && !d(cursor, columnIndex12)) {
                    if (!d(cursor, columnIndex13) && ((i3 = Build.VERSION.SDK_INT) < 29 || !d(cursor, columnIndex14))) {
                        String strJ = j(cursor, columnIndex10);
                        if (strJ == null) {
                            strJ = str62;
                        }
                        String strJ2 = j(cursor, columnIndex15);
                        String str8 = strJ2 == null ? str62 : strJ2;
                        String str9 = strJ;
                        if (i3 >= 29) {
                            i2 = columnIndex5;
                            str4 = str9;
                        } else {
                            char c3 = c2;
                            i2 = columnIndex5;
                            boolean z3 = z;
                            int iG0 = rp8.g0(str8, c3, z3 ? 1 : 0, 6);
                            String strSubstring = iG0 >= 0 ? str8.substring(z3 ? 1 : 0, iG0 + 1) : str62;
                            if (str72.length() > 0 && zp8.N(strSubstring, str72, z3)) {
                                strSubstring = rp8.m0(strSubstring, str72);
                            }
                            String strSubstring2 = str9.length() == 0 ? iG0 >= 0 ? str8.substring(iG0 + 1) : str8 : str9;
                            str8 = strSubstring;
                            str4 = strSubstring2;
                        }
                        Locale locale2 = Locale.ROOT;
                        String strR = fo0.r(locale2, str8, locale2);
                        List list = b;
                        if (list == null || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                String str10 = str8;
                                Iterator it2 = it;
                                if (rp8.R(strR, (String) it.next(), false)) {
                                    z = false;
                                    columnIndex5 = i2;
                                    columnIndex3 = i8;
                                    columnIndex4 = i9;
                                    columnIndexOrThrow = i10;
                                    break;
                                }
                                it = it2;
                                str8 = str10;
                            }
                            String str11 = str8;
                            strV0 = rp8.v0('.', str4, str62);
                            locale = Locale.ROOT;
                            if (c.contains(fo0.r(locale, strV0, locale))) {
                                String strK = k(j(cursor, columnIndex));
                                if (strK == null) {
                                    String string = rp8.D0(rp8.y0(str4, '.')).toString();
                                    strK = string.length() == 0 ? null : string;
                                    String str12 = strK == null ? str2 : strK;
                                    String strK2 = k(j(cursor, columnIndex2));
                                    String str13 = strK2 == null ? str3 : strK2;
                                    String strK3 = k(j(cursor, i8));
                                    Long lValueOf = (i9 < 0 || cursor.isNull(i9)) ? null : Long.valueOf(cursor.getLong(i9));
                                    if (columnIndex6 < 0 || cursor.isNull(columnIndex6)) {
                                        str5 = str62;
                                    } else {
                                        int i11 = cursor.getInt(columnIndex6);
                                        Integer numValueOf = Integer.valueOf(i11);
                                        str5 = str62;
                                        if (1000 <= i11 && i11 < 10000) {
                                            num = numValueOf;
                                        }
                                        int i12 = columnIndex16;
                                        String strK4 = columnIndex16 < 0 ? k(j(cursor, i12)) : null;
                                        int i13 = columnIndex;
                                        int i14 = columnIndex2;
                                        String string2 = ContentUris.withAppendedId(uri, j).toString();
                                        string2.getClass();
                                        int i15 = i7;
                                        long j3 = i7 < 0 ? cursor.getLong(i15) : 0L;
                                        i7 = i15;
                                        int i16 = i6;
                                        long j4 = i6 < 0 ? cursor.getLong(i16) : 0L;
                                        i6 = i16;
                                        int i17 = i4;
                                        arrayList.add(new jw4(j, string2, str, str11, str4, j3, j2, j4, str12, str13, strK3, lValueOf, strK4, num, (i4 >= 0 ? cursor.getLong(i17) : 0L) * 1000));
                                        i4 = i17;
                                        columnIndex4 = i9;
                                        columnIndex = i13;
                                        columnIndex2 = i14;
                                        columnIndex3 = i8;
                                        str62 = str5;
                                        columnIndexOrThrow = i10;
                                        z = false;
                                        columnIndex16 = i12;
                                        columnIndex5 = i2;
                                        c2 = '/';
                                    }
                                    num = null;
                                    int i122 = columnIndex16;
                                    if (columnIndex16 < 0) {
                                    }
                                    int i132 = columnIndex;
                                    int i142 = columnIndex2;
                                    String string22 = ContentUris.withAppendedId(uri, j).toString();
                                    string22.getClass();
                                    int i152 = i7;
                                    if (i7 < 0) {
                                    }
                                    i7 = i152;
                                    int i162 = i6;
                                    if (i6 < 0) {
                                    }
                                    i6 = i162;
                                    int i172 = i4;
                                    arrayList.add(new jw4(j, string22, str, str11, str4, j3, j2, j4, str12, str13, strK3, lValueOf, strK4, num, (i4 >= 0 ? cursor.getLong(i172) : 0L) * 1000));
                                    i4 = i172;
                                    columnIndex4 = i9;
                                    columnIndex = i132;
                                    columnIndex2 = i142;
                                    columnIndex3 = i8;
                                    str62 = str5;
                                    columnIndexOrThrow = i10;
                                    z = false;
                                    columnIndex16 = i122;
                                    columnIndex5 = i2;
                                    c2 = '/';
                                }
                            } else {
                                i = columnIndex;
                                columnIndex4 = i9;
                                columnIndex = i;
                                columnIndex5 = i2;
                                columnIndex3 = i8;
                                columnIndexOrThrow = i10;
                                c2 = '/';
                                z = false;
                            }
                        } else {
                            String str112 = str8;
                            strV0 = rp8.v0('.', str4, str62);
                            locale = Locale.ROOT;
                            if (c.contains(fo0.r(locale, strV0, locale))) {
                            }
                        }
                    } else {
                        columnIndex3 = i8;
                        columnIndex4 = i9;
                        columnIndexOrThrow = i10;
                    }
                }
            }
            i = columnIndex;
            i2 = columnIndex5;
            columnIndex4 = i9;
            columnIndex = i;
            columnIndex5 = i2;
            columnIndex3 = i8;
            columnIndexOrThrow = i10;
            c2 = '/';
            z = false;
        }
    }

    public static void i(bq bqVar, Context context) {
        context.getClass();
        bqVar.getClass();
        if (d.e()) {
            return;
        }
        ck1 ck1Var = bqVar.b;
        px1 px1Var = w32.a;
        rr5.Y(ck1Var, mw1.Z, null, new b50(context, bqVar, (ek1) null, (byte) 5), 2);
    }

    public static String j(Cursor cursor, int i) {
        if (i < 0 || cursor.isNull(i)) {
            return null;
        }
        return cursor.getString(i);
    }

    public static String k(String str) {
        String string;
        if (str == null || (string = rp8.D0(str).toString()) == null || string.length() == 0 || string.equalsIgnoreCase("<unknown>")) {
            return null;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, bq bqVar, LinkedHashSet linkedHashSet, int i, ArrayList arrayList, Map map, long j, fk1 fk1Var) {
        kw4 kw4Var;
        int i2;
        int i3;
        ArrayList arrayList2;
        int i4;
        Context context2;
        long j2;
        AuvalysDatabase auvalysDatabase;
        HashSet hashSet;
        Map map2;
        int i5;
        int i6;
        Object objP;
        ArrayList arrayList3;
        int i7;
        int i8;
        AuvalysDatabase auvalysDatabase2;
        String str;
        int i9;
        Context context3;
        Object tg7Var;
        boolean z;
        int size;
        int i10;
        int size2;
        int i11;
        int size3;
        int i12;
        lw4 lw4Var;
        ArrayList arrayList4;
        ArrayList arrayList5;
        Map map3;
        int size4;
        int i13;
        int i14;
        if (fk1Var instanceof kw4) {
            kw4Var = (kw4) fk1Var;
            int i15 = kw4Var.v0;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                kw4Var.v0 = i15 - Integer.MIN_VALUE;
            } else {
                kw4Var = new kw4(this, fk1Var);
            }
        }
        Object obj = kw4Var.t0;
        int i16 = kw4Var.v0;
        byte b2 = 0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i16 == 0) {
            x32.R(obj);
            if (arrayList.isEmpty()) {
                return new Integer(0);
            }
            if (linkedHashSet == null || !linkedHashSet.isEmpty()) {
                Iterator it = linkedHashSet.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    kv4 kv4Var = (kv4) map.get((String) it.next());
                    if ((kv4Var != null ? kv4Var.j : null) == null && (i2 = i2 + 1) < 0) {
                        r55.k0();
                        throw null;
                    }
                }
            } else {
                i2 = 0;
            }
            if (arrayList.isEmpty()) {
                i3 = 0;
            } else {
                int size5 = arrayList.size();
                i3 = 0;
                int i17 = 0;
                while (i17 < size5) {
                    Object obj2 = arrayList.get(i17);
                    i17++;
                    kv4 kv4Var2 = (kv4) map.get((String) obj2);
                    if ((kv4Var2 != null ? kv4Var2.j : null) == null && (i3 = i3 + 1) < 0) {
                        r55.k0();
                        throw null;
                    }
                }
            }
            if (i == 0 && i2 > 0) {
                return new Integer(0);
            }
            if (i3 > 20 && i3 > i2 * 0.3d) {
                Log.w("AuvalysLocal", i3 + " of " + i2 + " phone songs missing; looks like an index reset, nothing removed");
                return new Integer(0);
            }
            AuvalysDatabase auvalysDatabaseA = bqVar.a();
            HashSet hashSet2 = new HashSet();
            mw4 mw4Var = new mw4(auvalysDatabaseA, ek1Var, b2);
            kw4Var.h0 = context;
            kw4Var.i0 = arrayList;
            kw4Var.j0 = map;
            kw4Var.k0 = auvalysDatabaseA;
            kw4Var.l0 = hashSet2;
            kw4Var.p0 = i;
            kw4Var.s0 = j;
            kw4Var.q0 = i2;
            kw4Var.r0 = i3;
            kw4Var.v0 = 1;
            Serializable serializableP = n72.p(arrayList, 500, mw4Var, kw4Var);
            if (serializableP != jm1Var) {
                arrayList2 = arrayList;
                i4 = i3;
                context2 = context;
                j2 = j;
                auvalysDatabase = auvalysDatabaseA;
                obj = serializableP;
                hashSet = hashSet2;
                map2 = map;
                i5 = i;
            }
            return jm1Var;
        }
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                arrayList4 = kw4Var.o0;
                arrayList5 = kw4Var.n0;
                map3 = kw4Var.j0;
                x32.R(obj);
                int size6 = arrayList4.size();
                if (arrayList5 == null && arrayList5.isEmpty()) {
                    i14 = 0;
                } else {
                    size4 = arrayList5.size();
                    i13 = 0;
                    i14 = 0;
                    while (i13 < size4) {
                        Object obj3 = arrayList5.get(i13);
                        i13++;
                        kv4 kv4Var3 = (kv4) map3.get((String) obj3);
                        if ((kv4Var3 != null ? kv4Var3.j : null) == null && (i14 = i14 + 1) < 0) {
                            r55.k0();
                            throw null;
                        }
                    }
                }
                return new Integer(size6 + i14);
            }
            i7 = kw4Var.r0;
            i8 = kw4Var.q0;
            long j3 = kw4Var.s0;
            i5 = kw4Var.p0;
            arrayList3 = kw4Var.m0;
            auvalysDatabase2 = kw4Var.k0;
            Map map4 = kw4Var.j0;
            x32.R(obj);
            map2 = map4;
            j2 = j3;
            objP = obj;
            i6 = 0;
            HashSet hashSetQ1 = i81.q1((Iterable) objP);
            ArrayList arrayList6 = new ArrayList();
            size = arrayList3.size();
            i10 = i6;
            while (i10 < size) {
                Object obj4 = arrayList3.get(i10);
                i10++;
                if (hashSetQ1.contains((String) obj4)) {
                    arrayList6.add(obj4);
                }
            }
            ArrayList arrayList7 = new ArrayList();
            size2 = arrayList3.size();
            i11 = 0;
            while (i11 < size2) {
                Object obj5 = arrayList3.get(i11);
                i11++;
                ArrayList arrayList8 = arrayList3;
                if (!hashSetQ1.contains((String) obj5)) {
                    arrayList7.add(obj5);
                }
                arrayList3 = arrayList8;
            }
            ArrayList arrayList9 = new ArrayList();
            size3 = arrayList6.size();
            i12 = 0;
            while (i12 < size3) {
                Object obj6 = arrayList6.get(i12);
                i12++;
                kv4 kv4Var4 = (kv4) map2.get((String) obj6);
                if ((kv4Var4 != null ? kv4Var4.j : null) == null) {
                    arrayList9.add(obj6);
                }
            }
            lw4Var = new lw4(arrayList9, auvalysDatabase2, j2, arrayList7, null);
            kw4Var.h0 = null;
            kw4Var.i0 = null;
            kw4Var.j0 = map2;
            kw4Var.k0 = null;
            kw4Var.l0 = null;
            kw4Var.m0 = null;
            kw4Var.n0 = arrayList7;
            kw4Var.o0 = arrayList9;
            kw4Var.p0 = i5;
            kw4Var.s0 = j2;
            kw4Var.q0 = i8;
            kw4Var.r0 = i7;
            kw4Var.v0 = 3;
            if (mj7.T0(auvalysDatabase2, lw4Var, kw4Var) != jm1Var) {
                arrayList4 = arrayList9;
                arrayList5 = arrayList7;
                map3 = map2;
                int size62 = arrayList4.size();
                if (arrayList5 == null) {
                    size4 = arrayList5.size();
                    i13 = 0;
                    i14 = 0;
                    while (i13 < size4) {
                    }
                }
                return new Integer(size62 + i14);
            }
            return jm1Var;
        }
        int i18 = kw4Var.r0;
        int i19 = kw4Var.q0;
        j2 = kw4Var.s0;
        i5 = kw4Var.p0;
        HashSet hashSet3 = kw4Var.l0;
        auvalysDatabase = kw4Var.k0;
        map2 = kw4Var.j0;
        arrayList2 = kw4Var.i0;
        context2 = kw4Var.h0;
        x32.R(obj);
        hashSet = hashSet3;
        i2 = i19;
        i4 = i18;
        Iterable<xb8> iterable = (Iterable) obj;
        int iG0 = r65.g0(j81.r0(iterable, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
        for (xb8 xb8Var : iterable) {
            linkedHashMap.put(xb8Var.a, xb8Var.p);
        }
        int size7 = arrayList2.size();
        int i20 = 0;
        while (i20 < size7) {
            int i21 = i20 + 1;
            String str2 = (String) arrayList2.get(i20);
            kv4 kv4Var5 = (kv4) map2.get(str2);
            if ((kv4Var5 != null && (str = kv4Var5.c) != null) || (str = (String) linkedHashMap.get(str2)) != null) {
                String str3 = str;
                try {
                    ContentResolver contentResolver = context2.getContentResolver();
                    i9 = size7;
                    try {
                        Uri uri = Uri.parse(str3);
                        context3 = context2;
                        try {
                            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                parcelFileDescriptorOpenFileDescriptor.close();
                                z = true;
                            } else {
                                z = false;
                            }
                            tg7Var = Boolean.valueOf(z);
                        } catch (Throwable th) {
                            th = th;
                            tg7Var = new tg7(th);
                            Object obj7 = Boolean.FALSE;
                            if (tg7Var instanceof tg7) {
                            }
                            if (((Boolean) tg7Var).booleanValue()) {
                            }
                            context2 = context3;
                            size7 = i9;
                            i20 = i21;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        context3 = context2;
                        tg7Var = new tg7(th);
                        Object obj72 = Boolean.FALSE;
                        if (tg7Var instanceof tg7) {
                        }
                        if (((Boolean) tg7Var).booleanValue()) {
                        }
                        context2 = context3;
                        size7 = i9;
                        i20 = i21;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    i9 = size7;
                }
                Object obj722 = Boolean.FALSE;
                if (tg7Var instanceof tg7) {
                    tg7Var = obj722;
                }
                if (((Boolean) tg7Var).booleanValue()) {
                    hashSet.add(str2);
                }
                context2 = context3;
                size7 = i9;
            }
            i20 = i21;
        }
        ArrayList arrayList10 = new ArrayList();
        int size8 = arrayList2.size();
        int i22 = 0;
        while (i22 < size8) {
            Object obj8 = arrayList2.get(i22);
            i22++;
            if (!hashSet.contains((String) obj8)) {
                arrayList10.add(obj8);
            }
        }
        if (arrayList10.isEmpty()) {
            return new Integer(0);
        }
        i6 = 0;
        mw4 mw4Var2 = new mw4(auvalysDatabase, null, (byte) 1);
        kw4Var.h0 = null;
        kw4Var.i0 = null;
        kw4Var.j0 = map2;
        kw4Var.k0 = auvalysDatabase;
        kw4Var.l0 = null;
        kw4Var.m0 = arrayList10;
        kw4Var.p0 = i5;
        kw4Var.s0 = j2;
        kw4Var.q0 = i2;
        kw4Var.r0 = i4;
        kw4Var.v0 = 2;
        objP = n72.p(arrayList10, 500, mw4Var2, kw4Var);
        if (objP != jm1Var) {
            arrayList3 = arrayList10;
            i7 = i4;
            i8 = i2;
            auvalysDatabase2 = auvalysDatabase;
            HashSet hashSetQ12 = i81.q1((Iterable) objP);
            ArrayList arrayList62 = new ArrayList();
            size = arrayList3.size();
            i10 = i6;
            while (i10 < size) {
            }
            ArrayList arrayList72 = new ArrayList();
            size2 = arrayList3.size();
            i11 = 0;
            while (i11 < size2) {
            }
            ArrayList arrayList92 = new ArrayList();
            size3 = arrayList62.size();
            i12 = 0;
            while (i12 < size3) {
            }
            lw4Var = new lw4(arrayList92, auvalysDatabase2, j2, arrayList72, null);
            kw4Var.h0 = null;
            kw4Var.i0 = null;
            kw4Var.j0 = map2;
            kw4Var.k0 = null;
            kw4Var.l0 = null;
            kw4Var.m0 = null;
            kw4Var.n0 = arrayList72;
            kw4Var.o0 = arrayList92;
            kw4Var.p0 = i5;
            kw4Var.s0 = j2;
            kw4Var.q0 = i8;
            kw4Var.r0 = i7;
            kw4Var.v0 = 3;
            if (mj7.T0(auvalysDatabase2, lw4Var, kw4Var) != jm1Var) {
            }
        }
        return jm1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0346, code lost:
    
        if (defpackage.mj7.T0(r11, r9, r2) == r8) goto L110;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:44:0x0195, B:47:0x01a0], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:79:0x0292, B:82:0x029c], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:82:0x029c, B:88:0x02b5], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:90:0x02bc, B:93:0x02c3], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:93:0x02c3, B:102:0x02f2], limit reached: 122 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0103 A[LOOP:5: B:29:0x0101->B:30:0x0103, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02cd  */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [dc, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0187 -> B:42:0x018f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0287 -> B:77:0x028c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(bq bqVar, fk1 fk1Var) throws Throwable {
        nw4 nw4Var;
        AuvalysDatabase auvalysDatabase;
        int size;
        int i;
        Object objV;
        sw4 sw4Var;
        HashSet hashSet;
        List list;
        ArrayList arrayList;
        sw4 sw4Var2;
        ArrayList arrayList2;
        AuvalysDatabase auvalysDatabase2;
        Iterator it;
        List list2;
        ArrayList arrayList3;
        Throwable th;
        ArrayList arrayList4;
        dc dcVar;
        sw4 sw4Var3;
        ArrayList arrayList5;
        AuvalysDatabase auvalysDatabase3;
        List list3;
        Iterable iterable;
        Iterator it2;
        int i2;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        List<dc> list4;
        sw4 sw4Var4;
        HashSet hashSet2;
        Iterator it3;
        Object obj;
        nw4 nw4Var2;
        Object obj2;
        bu buVar;
        Iterable iterable2;
        Iterator it4;
        sw4 sw4Var5 = this;
        if (fk1Var instanceof nw4) {
            nw4Var = (nw4) fk1Var;
            int i3 = nw4Var.v0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nw4Var.v0 = i3 - Integer.MIN_VALUE;
            } else {
                nw4Var = new nw4(sw4Var5, fk1Var);
            }
        }
        Object obj3 = nw4Var.t0;
        int i4 = nw4Var.v0;
        boolean z = true;
        ?? r7 = 0;
        jm1 jm1Var = jm1.X;
        switch (i4) {
            case 0:
                x32.R(obj3);
                AuvalysDatabase auvalysDatabaseA = bqVar.a();
                jv4 jv4VarS = auvalysDatabaseA.s();
                nw4Var.h0 = auvalysDatabaseA;
                nw4Var.i0 = sw4Var5;
                nw4Var.v0 = 1;
                Object objV2 = sd0.V(nw4Var, new wr4((byte) 16), jv4VarS.a, true, false);
                if (objV2 != jm1Var) {
                    auvalysDatabase = auvalysDatabaseA;
                    obj3 = objV2;
                    ArrayList arrayList9 = new ArrayList();
                    for (Object obj4 : (Iterable) obj3) {
                        if (((kv4) obj4).j != null) {
                            arrayList9.add(obj4);
                        }
                    }
                    HashSet hashSet3 = new HashSet();
                    size = arrayList9.size();
                    i = 0;
                    while (i < size) {
                        Object obj5 = arrayList9.get(i);
                        i++;
                        hashSet3.add(((kv4) obj5).a);
                    }
                    cc ccVarM = auvalysDatabase.m();
                    nw4Var.h0 = auvalysDatabase;
                    nw4Var.i0 = sw4Var5;
                    nw4Var.j0 = hashSet3;
                    nw4Var.v0 = 2;
                    objV = sd0.V(nw4Var, new a6((byte) 18), ccVarM.a, true, false);
                    if (objV != jm1Var) {
                        sw4Var = sw4Var5;
                        hashSet = hashSet3;
                        obj3 = objV;
                        list = (List) obj3;
                        arrayList = new ArrayList();
                        sw4Var2 = sw4Var;
                        arrayList2 = new ArrayList();
                        auvalysDatabase2 = auvalysDatabase;
                        it = list.iterator();
                        if (!it.hasNext()) {
                            dc dcVar2 = (dc) it.next();
                            vb8 vb8VarA = auvalysDatabase2.A();
                            String str = dcVar2.a;
                            nw4Var.h0 = auvalysDatabase2;
                            nw4Var.i0 = sw4Var2;
                            nw4Var.j0 = list;
                            nw4Var.k0 = arrayList;
                            nw4Var.l0 = arrayList2;
                            nw4Var.m0 = it;
                            nw4Var.n0 = dcVar2;
                            nw4Var.o0 = hashSet;
                            nw4Var.v0 = 3;
                            th = r7;
                            Object objV3 = sd0.V(nw4Var, new sj6(str, (byte) 27), vb8VarA.a, true, false);
                            if (objV3 != jm1Var) {
                                ArrayList arrayList10 = arrayList;
                                arrayList4 = arrayList2;
                                dcVar = dcVar2;
                                sw4Var3 = sw4Var2;
                                arrayList5 = arrayList10;
                                auvalysDatabase3 = auvalysDatabase2;
                                list3 = list;
                                obj3 = objV3;
                                iterable = (Iterable) obj3;
                                if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                    it2 = iterable.iterator();
                                    i2 = 0;
                                    while (it2.hasNext()) {
                                        if (!hashSet.contains(((xb8) it2.next()).a) && (i2 = i2 + 1) < 0) {
                                            r55.k0();
                                            throw th;
                                        }
                                    }
                                } else {
                                    i2 = 0;
                                }
                                if (i2 != 0) {
                                    Integer num = dcVar.h;
                                    if (num == null || num.intValue() != i2) {
                                        arrayList4.add(dc.a(dcVar, null, null, null, null, null, null, new Integer(i2), null, 0L, 1919));
                                    }
                                } else {
                                    arrayList5.add(dcVar.a);
                                }
                                arrayList2 = arrayList4;
                                arrayList = arrayList5;
                                list = list3;
                                sw4Var2 = sw4Var3;
                                auvalysDatabase2 = auvalysDatabase3;
                                r7 = th;
                                if (!it.hasNext()) {
                                    au auVarN = auvalysDatabase2.n();
                                    nw4Var.h0 = auvalysDatabase2;
                                    nw4Var.i0 = sw4Var2;
                                    nw4Var.j0 = list;
                                    nw4Var.k0 = arrayList;
                                    nw4Var.l0 = arrayList2;
                                    nw4Var.m0 = hashSet;
                                    nw4Var.n0 = r7;
                                    nw4Var.o0 = r7;
                                    nw4Var.v0 = 4;
                                    Object objV4 = sd0.V(nw4Var, new gk((byte) 21), auVarN.a, true, false);
                                    if (objV4 != jm1Var) {
                                        ArrayList arrayList11 = arrayList;
                                        list2 = list;
                                        obj3 = objV4;
                                        arrayList3 = arrayList11;
                                        arrayList6 = new ArrayList();
                                        arrayList7 = arrayList2;
                                        arrayList8 = arrayList3;
                                        list4 = list2;
                                        sw4Var4 = sw4Var2;
                                        hashSet2 = hashSet;
                                        it3 = ((Iterable) obj3).iterator();
                                        if (!it3.hasNext()) {
                                            Object next = it3.next();
                                            bu buVar2 = (bu) next;
                                            vb8 vb8VarA2 = auvalysDatabase2.A();
                                            String str2 = buVar2.a;
                                            nw4Var.h0 = auvalysDatabase2;
                                            nw4Var.i0 = sw4Var4;
                                            nw4Var.j0 = list4;
                                            nw4Var.k0 = arrayList8;
                                            nw4Var.l0 = arrayList7;
                                            nw4Var.m0 = null;
                                            nw4Var.n0 = null;
                                            nw4Var.o0 = arrayList6;
                                            nw4Var.p0 = hashSet2;
                                            nw4Var.q0 = it3;
                                            nw4Var.r0 = next;
                                            nw4Var.s0 = buVar2;
                                            nw4Var.v0 = 5;
                                            Object objV5 = sd0.V(nw4Var, new sj6(str2, (byte) 28), vb8VarA2.a, z, false);
                                            if (objV5 != jm1Var) {
                                                obj = next;
                                                nw4Var2 = nw4Var;
                                                obj2 = objV5;
                                                buVar = buVar2;
                                                iterable2 = (Iterable) obj2;
                                                if ((iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                                                    it4 = iterable2.iterator();
                                                    while (it4.hasNext()) {
                                                        if (!hashSet2.contains(((xb8) it4.next()).a)) {
                                                            nw4Var = nw4Var2;
                                                            z = true;
                                                            if (!it3.hasNext()) {
                                                                ArrayList arrayList12 = arrayList6;
                                                                ArrayList arrayList13 = arrayList7;
                                                                ArrayList arrayList14 = arrayList8;
                                                                ArrayList arrayList15 = new ArrayList(j81.r0(arrayList12, 10));
                                                                Iterator it5 = arrayList12.iterator();
                                                                while (it5.hasNext()) {
                                                                    arrayList15.add(((bu) it5.next()).a);
                                                                }
                                                                d9 d9Var = new d9(arrayList13, auvalysDatabase2, arrayList14, arrayList15, null, (byte) 3);
                                                                nw4Var.h0 = null;
                                                                nw4Var.i0 = null;
                                                                nw4Var.j0 = null;
                                                                nw4Var.k0 = null;
                                                                nw4Var.l0 = null;
                                                                nw4Var.m0 = null;
                                                                nw4Var.n0 = null;
                                                                nw4Var.o0 = null;
                                                                nw4Var.p0 = null;
                                                                nw4Var.q0 = null;
                                                                nw4Var.r0 = null;
                                                                nw4Var.s0 = null;
                                                                nw4Var.v0 = 6;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                String str3 = buVar.a;
                                                sw4Var4.getClass();
                                                if (list4 != null || !list4.isEmpty()) {
                                                    for (dc dcVar3 : list4) {
                                                        if (!arrayList8.contains(dcVar3.a) && rp8.s0(dcVar3.d, new String[]{","}, 6).contains(str3)) {
                                                            nw4Var = nw4Var2;
                                                            z = true;
                                                            if (!it3.hasNext()) {
                                                            }
                                                        }
                                                    }
                                                }
                                                arrayList6.add(obj);
                                                nw4Var = nw4Var2;
                                                z = true;
                                                if (!it3.hasNext()) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jm1Var;
            case 1:
                sw4Var5 = nw4Var.i0;
                AuvalysDatabase auvalysDatabase4 = nw4Var.h0;
                x32.R(obj3);
                auvalysDatabase = auvalysDatabase4;
                ArrayList arrayList92 = new ArrayList();
                while (r1.hasNext()) {
                }
                HashSet hashSet32 = new HashSet();
                size = arrayList92.size();
                i = 0;
                while (i < size) {
                }
                cc ccVarM2 = auvalysDatabase.m();
                nw4Var.h0 = auvalysDatabase;
                nw4Var.i0 = sw4Var5;
                nw4Var.j0 = hashSet32;
                nw4Var.v0 = 2;
                objV = sd0.V(nw4Var, new a6((byte) 18), ccVarM2.a, true, false);
                if (objV != jm1Var) {
                }
                return jm1Var;
            case 2:
                hashSet = (HashSet) nw4Var.j0;
                sw4Var = nw4Var.i0;
                auvalysDatabase = nw4Var.h0;
                x32.R(obj3);
                list = (List) obj3;
                arrayList = new ArrayList();
                sw4Var2 = sw4Var;
                arrayList2 = new ArrayList();
                auvalysDatabase2 = auvalysDatabase;
                it = list.iterator();
                if (!it.hasNext()) {
                }
                return jm1Var;
            case 3:
                hashSet = (HashSet) nw4Var.o0;
                dcVar = nw4Var.n0;
                it = (Iterator) nw4Var.m0;
                arrayList4 = nw4Var.l0;
                arrayList5 = nw4Var.k0;
                list3 = (List) nw4Var.j0;
                sw4Var3 = nw4Var.i0;
                auvalysDatabase3 = nw4Var.h0;
                x32.R(obj3);
                th = null;
                iterable = (Iterable) obj3;
                if (iterable instanceof Collection) {
                    break;
                }
                it2 = iterable.iterator();
                i2 = 0;
                while (it2.hasNext()) {
                }
                if (i2 != 0) {
                }
                arrayList2 = arrayList4;
                arrayList = arrayList5;
                list = list3;
                sw4Var2 = sw4Var3;
                auvalysDatabase2 = auvalysDatabase3;
                r7 = th;
                if (!it.hasNext()) {
                }
                return jm1Var;
            case 4:
                hashSet = (HashSet) nw4Var.m0;
                arrayList2 = nw4Var.l0;
                arrayList3 = nw4Var.k0;
                list2 = (List) nw4Var.j0;
                sw4Var2 = nw4Var.i0;
                auvalysDatabase2 = nw4Var.h0;
                x32.R(obj3);
                arrayList6 = new ArrayList();
                arrayList7 = arrayList2;
                arrayList8 = arrayList3;
                list4 = list2;
                sw4Var4 = sw4Var2;
                hashSet2 = hashSet;
                it3 = ((Iterable) obj3).iterator();
                if (!it3.hasNext()) {
                }
                return jm1Var;
            case 5:
                bu buVar3 = nw4Var.s0;
                Object obj6 = nw4Var.r0;
                it3 = nw4Var.q0;
                hashSet2 = nw4Var.p0;
                Collection collection = nw4Var.o0;
                arrayList7 = nw4Var.l0;
                arrayList8 = nw4Var.k0;
                list4 = (List) nw4Var.j0;
                sw4Var4 = nw4Var.i0;
                AuvalysDatabase auvalysDatabase5 = nw4Var.h0;
                x32.R(obj3);
                arrayList6 = collection;
                auvalysDatabase2 = auvalysDatabase5;
                obj = obj6;
                nw4Var2 = nw4Var;
                obj2 = obj3;
                buVar = buVar3;
                iterable2 = (Iterable) obj2;
                if (iterable2 instanceof Collection) {
                    break;
                }
                it4 = iterable2.iterator();
                while (it4.hasNext()) {
                }
                String str32 = buVar.a;
                sw4Var4.getClass();
                if (list4 != null) {
                    break;
                }
                while (r2.hasNext()) {
                }
                arrayList6.add(obj);
                nw4Var = nw4Var2;
                z = true;
                if (!it3.hasNext()) {
                }
                return jm1Var;
            case 6:
                x32.R(obj3);
                return dj9.a;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x045b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x050f A[LOOP:3: B:125:0x0509->B:127:0x050f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x057b A[LOOP:1: B:137:0x0575->B:139:0x057b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02c2 A[LOOP:4: B:59:0x02bc->B:61:0x02c2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02eb A[LOOP:5: B:66:0x02e5->B:68:0x02eb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x030f A[LOOP:6: B:70:0x0307->B:72:0x030f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03ac A[LOOP:8: B:82:0x03a6->B:84:0x03ac, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03d2  */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v34, types: [android.content.Context, bq, com.auvalys.music.core.db.AuvalysDatabase, java.util.ArrayList, java.util.HashSet, java.util.Iterator, java.util.LinkedHashMap, java.util.List, java.util.Map, jv4, vb8] */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r15v21, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v29, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:163:0x06b2 -> B:164:0x06c3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Context context, bq bqVar, fk1 fk1Var) {
        ow4 ow4Var;
        List list;
        ?? Y;
        bq bqVar2;
        AuvalysDatabase auvalysDatabase;
        jv4 jv4Var;
        ArrayList arrayList;
        vb8 vb8Var;
        Object objV;
        jv4 jv4Var2;
        List list2;
        Context context2;
        bq bqVar3;
        List list3;
        Iterator it;
        int iG0;
        Iterator it2;
        Iterator it3;
        Iterator it4;
        Iterator it5;
        Object objV2;
        HashSet hashSet;
        ArrayList arrayList2;
        vb8 vb8Var2;
        AuvalysDatabase auvalysDatabase2;
        List<jw4> list4;
        bq bqVar4;
        HashSet hashSet2;
        Map map;
        Context context3;
        jv4 jv4Var3;
        HashMap map2;
        HashMap map3;
        LinkedHashMap linkedHashMap;
        jw4 jw4Var;
        boolean z;
        Long lQ;
        int iG02;
        ArrayList arrayList3;
        Object objV3;
        Object obj;
        Map map4;
        Context context4;
        HashSet hashSet3;
        Map map5;
        HashSet hashSet4;
        Iterator it6;
        Context context5;
        ArrayList arrayList4;
        int i;
        Map map6;
        vb8 vb8Var3;
        List list5;
        LinkedHashMap linkedHashMap2;
        HashSet hashSet5;
        AuvalysDatabase auvalysDatabase3;
        yc7 yc7Var;
        jv4 jv4Var4;
        LinkedHashMap linkedHashMap3;
        long j;
        jm1 jm1Var;
        yc7 yc7Var2;
        HashSet hashSet6;
        Map map7;
        jm1 jm1Var2;
        ?? r13;
        sw4 sw4Var;
        long j2;
        bq bqVar5;
        yc7 yc7Var3;
        Context context6;
        jv4 jv4Var5;
        vb8 vb8Var4;
        int i2;
        jm1 jm1Var3;
        List list6;
        int i3;
        LinkedHashMap linkedHashMap4;
        int i4;
        int size;
        int iIntValue;
        Context context7 = context;
        if (fk1Var instanceof ow4) {
            ow4Var = (ow4) fk1Var;
            int i5 = ow4Var.C0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                ow4Var.C0 = i5 - Integer.MIN_VALUE;
            } else {
                ow4Var = new ow4(this, fk1Var);
            }
        }
        Object obj2 = ow4Var.A0;
        int i6 = ow4Var.C0;
        jm1 jm1Var4 = jm1.X;
        switch (i6) {
            case 0:
                list = null;
                x32.R(obj2);
                String string = context7.getString(R.string.local_untitled);
                string.getClass();
                String string2 = context7.getString(R.string.local_unknown_artist);
                string2.getClass();
                if (Build.VERSION.SDK_INT >= 29) {
                    Set externalVolumeNames = MediaStore.getExternalVolumeNames(context7);
                    externalVolumeNames.getClass();
                    Set<String> set = externalVolumeNames;
                    Y = new ArrayList(j81.r0(set, 10));
                    for (String str : set) {
                        Y.add(new g76(str, MediaStore.Audio.Media.getContentUri(str)));
                    }
                } else {
                    Y = r55.Y(new g76("external", MediaStore.Audio.Media.EXTERNAL_CONTENT_URI));
                }
                ArrayList arrayList5 = new ArrayList();
                HashSet hashSet7 = new HashSet();
                for (g76 g76Var : Y) {
                    String str2 = (String) g76Var.X;
                    Uri uri = (Uri) g76Var.Y;
                    jk4 jk4VarI = r55.I();
                    jk4VarI.add("_id");
                    jk4VarI.add("title");
                    jk4VarI.add("artist");
                    jk4VarI.add("album");
                    jk4VarI.add("album_id");
                    jk4VarI.add("duration");
                    jk4VarI.add("year");
                    jk4VarI.add("date_added");
                    jk4VarI.add("date_modified");
                    jk4VarI.add("_size");
                    jk4VarI.add("_display_name");
                    jk4VarI.add("is_alarm");
                    jk4VarI.add("is_notification");
                    jk4VarI.add("is_ringtone");
                    jk4VarI.add("is_podcast");
                    int i7 = Build.VERSION.SDK_INT;
                    jk4VarI.add(i7 >= 29 ? "relative_path" : "_data");
                    if (i7 >= 30) {
                        jk4VarI.add("album_artist");
                    }
                    Cursor cursorQuery = context7.getContentResolver().query(uri, (String[]) r55.A(jk4VarI).toArray(new String[0]), "is_music != 0 AND duration >= ?", new String[]{"30000"}, null);
                    if (cursorQuery == null) {
                        qi0.p("media index unavailable");
                        return null;
                    }
                    try {
                        e(cursorQuery, str2, uri, string, string2, hashSet7, arrayList5);
                        cursorQuery.close();
                        arrayList5 = arrayList5;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s38.w0(cursorQuery, th);
                            throw th2;
                        }
                    }
                }
                ArrayList arrayList6 = arrayList5;
                AuvalysDatabase auvalysDatabaseA = bqVar.a();
                vb8 vb8VarA = auvalysDatabaseA.A();
                jv4 jv4VarS = auvalysDatabaseA.s();
                ow4Var.h0 = context7;
                bqVar2 = bqVar;
                ow4Var.i0 = bqVar2;
                ow4Var.j0 = arrayList6;
                ow4Var.k0 = auvalysDatabaseA;
                ow4Var.l0 = vb8VarA;
                ow4Var.m0 = jv4VarS;
                ow4Var.C0 = 1;
                Object objV4 = sd0.V(ow4Var, new wr4((byte) 16), jv4VarS.a, true, false);
                if (objV4 != jm1Var4) {
                    auvalysDatabase = auvalysDatabaseA;
                    jv4Var = jv4VarS;
                    arrayList = arrayList6;
                    vb8Var = vb8VarA;
                    obj2 = objV4;
                    List list7 = (List) obj2;
                    ow4Var.h0 = context7;
                    ow4Var.i0 = bqVar2;
                    ow4Var.j0 = arrayList;
                    ow4Var.k0 = auvalysDatabase;
                    ow4Var.l0 = vb8Var;
                    ow4Var.m0 = jv4Var;
                    ow4Var.n0 = list7;
                    ow4Var.C0 = 2;
                    objV = sd0.V(ow4Var, new tb8((byte) 5), vb8Var.a, true, false);
                    if (objV != jm1Var4) {
                        Context context8 = context7;
                        jv4Var2 = jv4Var;
                        list2 = list7;
                        obj2 = objV;
                        context2 = context8;
                        ArrayList arrayList7 = arrayList;
                        bqVar3 = bqVar2;
                        list3 = arrayList7;
                        HashSet hashSet8 = new HashSet();
                        it = ((Iterable) obj2).iterator();
                        while (it.hasNext()) {
                            hashSet8.add(((xb8) it.next()).a);
                        }
                        iG0 = r65.g0(j81.r0(list2, 10));
                        if (iG0 < 16) {
                            iG0 = 16;
                        }
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap(iG0);
                        for (Object obj3 : list2) {
                            linkedHashMap5.put(((kv4) obj3).a, obj3);
                        }
                        HashMap map8 = new HashMap();
                        HashMap map9 = new HashMap();
                        it2 = list2.iterator();
                        while (it2.hasNext()) {
                            kv4 kv4Var = (kv4) it2.next();
                            String str3 = kv4Var.f;
                            Iterator it7 = it2;
                            String str4 = kv4Var.a;
                            jm1 jm1Var5 = jm1Var4;
                            HashSet hashSet9 = hashSet8;
                            jv4 jv4Var6 = jv4Var2;
                            String str5 = str3 + "|" + kv4Var.d + kv4Var.e;
                            Locale locale = Locale.ROOT;
                            locale.getClass();
                            String lowerCase = str5.toLowerCase(locale);
                            lowerCase.getClass();
                            map8.put(lowerCase, str4);
                            map9.put(new Long(kv4Var.b), str4);
                            it2 = it7;
                            hashSet8 = hashSet9;
                            jm1Var4 = jm1Var5;
                            jv4Var2 = jv4Var6;
                        }
                        jv4 jv4Var7 = jv4Var2;
                        HashSet hashSet10 = hashSet8;
                        jm1 jm1Var6 = jm1Var4;
                        it3 = hashSet10.iterator();
                        it3.getClass();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            next.getClass();
                            String str6 = (String) next;
                            if (!linkedHashMap5.containsKey(str6) && (lQ = zp8.Q(rp8.m0(str6, "local:"))) != null) {
                            }
                        }
                        HashSet hashSet11 = new HashSet();
                        it4 = list3.iterator();
                        while (it4.hasNext()) {
                            hashSet11.add(((jw4) it4.next()).a());
                        }
                        HashSet hashSet12 = new HashSet();
                        ArrayList arrayList8 = new ArrayList(list3.size());
                        it5 = list3.iterator();
                        while (it5.hasNext()) {
                            jw4 jw4Var2 = (jw4) it5.next();
                            Iterator it8 = it5;
                            String strA = jw4Var2.a();
                            vb8 vb8Var5 = vb8Var;
                            AuvalysDatabase auvalysDatabase4 = auvalysDatabase;
                            long j3 = jw4Var2.a;
                            Object string3 = (String) map8.get(strA);
                            if (string3 == null || hashSet12.contains(string3)) {
                                string3 = (String) map9.get(new Long(j3));
                                if (string3 != null) {
                                    map2 = map8;
                                    kv4 kv4Var2 = (kv4) linkedHashMap5.get(string3);
                                    map3 = map9;
                                    if (kv4Var2 != null) {
                                        jw4Var = jw4Var2;
                                        linkedHashMap = linkedHashMap5;
                                        String str7 = kv4Var2.f + "|" + kv4Var2.d + kv4Var2.e;
                                        Locale locale2 = Locale.ROOT;
                                        locale2.getClass();
                                        String lowerCase2 = str7.toLowerCase(locale2);
                                        lowerCase2.getClass();
                                        if (hashSet11.contains(lowerCase2)) {
                                        }
                                        if (string3 == null || !z || hashSet12.contains(string3)) {
                                            string3 = list;
                                        }
                                    } else {
                                        linkedHashMap = linkedHashMap5;
                                        jw4Var = jw4Var2;
                                    }
                                    z = true;
                                    if (string3 == null) {
                                        string3 = list;
                                    }
                                } else {
                                    map2 = map8;
                                    map3 = map9;
                                    linkedHashMap = linkedHashMap5;
                                    jw4Var = jw4Var2;
                                }
                                z = false;
                                if (string3 == null) {
                                }
                            } else {
                                map2 = map8;
                                map3 = map9;
                                linkedHashMap = linkedHashMap5;
                                jw4Var = jw4Var2;
                            }
                            if (string3 == null) {
                                string3 = um2.i("local:", j3);
                            }
                            if (hashSet12.contains(string3)) {
                                StringBuilder sbM = um2.m(j3, "local:", "-");
                                sbM.append(jw4Var.a().hashCode() & 4294967295L);
                                string3 = sbM.toString();
                            }
                            hashSet12.add(string3);
                            arrayList8.add(string3);
                            it5 = it8;
                            vb8Var = vb8Var5;
                            auvalysDatabase = auvalysDatabase4;
                            map9 = map3;
                            map8 = map2;
                            linkedHashMap5 = linkedHashMap;
                        }
                        LinkedHashMap linkedHashMap6 = linkedHashMap5;
                        au auVarN = auvalysDatabase.n();
                        ow4Var.h0 = context2;
                        ow4Var.i0 = bqVar3;
                        ow4Var.j0 = list3;
                        ow4Var.k0 = auvalysDatabase;
                        ow4Var.l0 = vb8Var;
                        ow4Var.m0 = jv4Var7;
                        ow4Var.n0 = list;
                        ow4Var.o0 = hashSet10;
                        ow4Var.p0 = linkedHashMap6;
                        ow4Var.q0 = hashSet12;
                        ow4Var.r0 = arrayList8;
                        ow4Var.C0 = 3;
                        objV2 = sd0.V(ow4Var, new gk((byte) 21), auVarN.a, true, false);
                        jm1Var4 = jm1Var6;
                        if (objV2 != jm1Var4) {
                            vb8 vb8Var6 = vb8Var;
                            hashSet = hashSet12;
                            arrayList2 = arrayList8;
                            vb8Var2 = vb8Var6;
                            auvalysDatabase2 = auvalysDatabase;
                            list4 = list3;
                            bqVar4 = bqVar3;
                            hashSet2 = hashSet10;
                            map = linkedHashMap6;
                            context3 = context2;
                            jv4Var3 = jv4Var7;
                            obj2 = objV2;
                            Iterable iterable = (Iterable) obj2;
                            iG02 = r65.g0(j81.r0(iterable, 10));
                            if (iG02 < 16) {
                                iG02 = 16;
                            }
                            LinkedHashMap linkedHashMap7 = new LinkedHashMap(iG02);
                            for (Object obj4 : iterable) {
                                linkedHashMap7.put(((bu) obj4).a, obj4);
                            }
                            cc ccVarM = auvalysDatabase2.m();
                            ow4Var.h0 = context3;
                            ow4Var.i0 = bqVar4;
                            ow4Var.j0 = list4;
                            ow4Var.k0 = auvalysDatabase2;
                            ow4Var.l0 = vb8Var2;
                            ow4Var.m0 = jv4Var3;
                            ow4Var.n0 = null;
                            ow4Var.o0 = hashSet2;
                            ow4Var.p0 = map;
                            ow4Var.q0 = hashSet;
                            ow4Var.r0 = arrayList2;
                            ow4Var.s0 = linkedHashMap7;
                            ow4Var.C0 = 4;
                            arrayList3 = arrayList2;
                            objV3 = sd0.V(ow4Var, new a6((byte) 18), ccVarM.a, true, false);
                            if (objV3 != jm1Var4) {
                                HashSet hashSet13 = hashSet;
                                obj = objV3;
                                map4 = linkedHashMap7;
                                context4 = context3;
                                hashSet3 = hashSet2;
                                map5 = map;
                                hashSet4 = hashSet13;
                                Iterable iterable2 = (Iterable) obj;
                                int iG03 = r65.g0(j81.r0(iterable2, 10));
                                LinkedHashMap linkedHashMap8 = new LinkedHashMap(iG03 >= 16 ? iG03 : 16);
                                for (Object obj5 : iterable2) {
                                    linkedHashMap8.put(((dc) obj5).a, obj5);
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                yc7 yc7Var4 = new yc7();
                                Map map10 = map4;
                                LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                                for (jw4 jw4Var3 : list4) {
                                    long j4 = jCurrentTimeMillis;
                                    String strA2 = a(jw4Var3);
                                    ow4 ow4Var2 = ow4Var;
                                    Integer num = jw4Var3.n;
                                    if (strA2 == null) {
                                        ow4Var = ow4Var2;
                                        jCurrentTimeMillis = j4;
                                    } else {
                                        Object obj6 = linkedHashMap9.get(strA2);
                                        if (obj6 == null) {
                                            yc7Var2 = yc7Var4;
                                            hashSet6 = hashSet4;
                                            String str8 = jw4Var3.k;
                                            str8.getClass();
                                            map7 = map5;
                                            String str9 = jw4Var3.m;
                                            if (str9 == null) {
                                                str9 = jw4Var3.j;
                                            }
                                            qw4 qw4Var = new qw4(str8, str9, num, jw4Var3.b);
                                            linkedHashMap9.put(strA2, qw4Var);
                                            obj6 = qw4Var;
                                        } else {
                                            yc7Var2 = yc7Var4;
                                            hashSet6 = hashSet4;
                                            map7 = map5;
                                        }
                                        qw4 qw4Var2 = (qw4) obj6;
                                        if (qw4Var2.c == null) {
                                            qw4Var2.c = num;
                                        }
                                        yc7Var4 = yc7Var2;
                                        ow4Var = ow4Var2;
                                        jCurrentTimeMillis = j4;
                                        hashSet4 = hashSet6;
                                        map5 = map7;
                                    }
                                }
                                long j5 = jCurrentTimeMillis;
                                yc7 yc7Var5 = yc7Var4;
                                it6 = i81.C0(r55.Q(list4), 200).iterator();
                                context5 = context4;
                                arrayList4 = arrayList3;
                                i = 0;
                                map6 = map10;
                                vb8Var3 = vb8Var2;
                                list5 = list4;
                                linkedHashMap2 = linkedHashMap9;
                                hashSet5 = hashSet3;
                                auvalysDatabase3 = auvalysDatabase2;
                                yc7Var = yc7Var5;
                                jv4Var4 = jv4Var3;
                                jm1 jm1Var7 = jm1Var4;
                                linkedHashMap3 = linkedHashMap8;
                                j = j5;
                                jm1Var = jm1Var7;
                                if (!it6.hasNext()) {
                                    bq bqVar6 = bqVar4;
                                    int i8 = i + 1;
                                    List list8 = (List) it6.next();
                                    HashSet hashSet14 = hashSet5;
                                    context6 = context5;
                                    ow4 ow4Var3 = ow4Var;
                                    Iterator it9 = it6;
                                    HashSet hashSet15 = hashSet4;
                                    List list9 = list5;
                                    ArrayList arrayList9 = arrayList4;
                                    int i9 = i;
                                    pw4 pw4Var = new pw4(list8, vb8Var3, list9, arrayList9, this, map5, yc7Var, map6, j, linkedHashMap2, linkedHashMap3, jv4Var4, auvalysDatabase3, null);
                                    LinkedHashMap linkedHashMap10 = linkedHashMap3;
                                    yc7 yc7Var6 = yc7Var;
                                    ow4Var3.h0 = context6;
                                    ow4Var3.i0 = bqVar6;
                                    ow4Var3.j0 = list9;
                                    ow4Var3.k0 = auvalysDatabase3;
                                    ow4Var3.l0 = vb8Var3;
                                    ow4Var3.m0 = jv4Var4;
                                    jv4Var5 = jv4Var4;
                                    ow4Var3.n0 = null;
                                    ow4Var3.o0 = hashSet14;
                                    ow4Var3.p0 = map5;
                                    ow4Var3.q0 = hashSet15;
                                    ow4Var3.r0 = arrayList9;
                                    ow4Var3.s0 = map6;
                                    ow4Var3.t0 = linkedHashMap10;
                                    ow4Var3.u0 = yc7Var6;
                                    ow4Var3.v0 = linkedHashMap2;
                                    vb8Var4 = vb8Var3;
                                    ow4Var3.w0 = it9;
                                    ow4Var3.x0 = j;
                                    ow4Var3.y0 = i8;
                                    i2 = i8;
                                    ow4Var3.z0 = i9;
                                    ow4Var3.C0 = 5;
                                    LinkedHashMap linkedHashMap11 = linkedHashMap2;
                                    jm1Var3 = jm1Var;
                                    if (mj7.T0(auvalysDatabase3, pw4Var, ow4Var3) == jm1Var3) {
                                        return jm1Var3;
                                    }
                                    bqVar4 = bqVar6;
                                    yc7Var = yc7Var6;
                                    linkedHashMap3 = linkedHashMap10;
                                    hashSet4 = hashSet15;
                                    list6 = list9;
                                    i3 = i9;
                                    ow4Var = ow4Var3;
                                    hashSet5 = hashSet14;
                                    linkedHashMap4 = linkedHashMap11;
                                    arrayList4 = arrayList9;
                                    it6 = it9;
                                    ow4 ow4Var4 = ow4Var;
                                    i4 = (i3 + 1) * 200;
                                    size = list6.size();
                                    if (i4 > size) {
                                        i4 = size;
                                    }
                                    hp7 hp7Var = new hp7(i4);
                                    sj8 sj8Var = e;
                                    sj8Var.getClass();
                                    sj8Var.n(null, hp7Var);
                                    ow4Var = ow4Var4;
                                    jm1Var = jm1Var3;
                                    linkedHashMap2 = linkedHashMap4;
                                    jv4Var4 = jv4Var5;
                                    vb8Var3 = vb8Var4;
                                    list5 = list6;
                                    i = i2;
                                    context5 = context6;
                                    if (!it6.hasNext()) {
                                        HashSet hashSet16 = hashSet5;
                                        Context context9 = context5;
                                        ow4 ow4Var5 = ow4Var;
                                        HashSet hashSet17 = hashSet4;
                                        yc7 yc7Var7 = yc7Var;
                                        bq bqVar7 = bqVar4;
                                        List list10 = list5;
                                        jm1Var2 = jm1Var;
                                        LinkedHashSet linkedHashSetS0 = kz7.s0(hashSet16, map5.keySet());
                                        ArrayList arrayList10 = new ArrayList();
                                        for (Object obj7 : linkedHashSetS0) {
                                            if (!hashSet17.contains((String) obj7)) {
                                                arrayList10.add(obj7);
                                            }
                                        }
                                        int size2 = list10.size();
                                        r13 = 0;
                                        ow4Var5.h0 = null;
                                        ow4Var5.i0 = bqVar7;
                                        ow4Var5.j0 = null;
                                        ow4Var5.k0 = null;
                                        ow4Var5.l0 = null;
                                        ow4Var5.m0 = null;
                                        ow4Var5.n0 = null;
                                        ow4Var5.o0 = null;
                                        ow4Var5.p0 = null;
                                        ow4Var5.q0 = null;
                                        ow4Var5.r0 = null;
                                        ow4Var5.s0 = null;
                                        ow4Var5.t0 = null;
                                        ow4Var5.u0 = yc7Var7;
                                        ow4Var5.v0 = null;
                                        ow4Var5.w0 = null;
                                        ow4Var5.x0 = j;
                                        ow4Var5.C0 = 6;
                                        long j6 = j;
                                        Object objB = b(context9, bqVar7, linkedHashSetS0, size2, arrayList10, map5, j6, ow4Var5);
                                        sw4Var = this;
                                        j2 = j6;
                                        if (objB == jm1Var2) {
                                            return jm1Var2;
                                        }
                                        ow4Var = ow4Var5;
                                        bqVar5 = bqVar7;
                                        obj2 = objB;
                                        yc7Var3 = yc7Var7;
                                        iIntValue = ((Number) obj2).intValue();
                                        ow4Var.h0 = r13;
                                        ow4Var.i0 = r13;
                                        ow4Var.j0 = r13;
                                        ow4Var.k0 = r13;
                                        ow4Var.l0 = r13;
                                        ow4Var.m0 = r13;
                                        ow4Var.n0 = r13;
                                        ow4Var.o0 = r13;
                                        ow4Var.p0 = r13;
                                        ow4Var.q0 = r13;
                                        ow4Var.r0 = r13;
                                        ow4Var.s0 = r13;
                                        ow4Var.t0 = r13;
                                        ow4Var.u0 = yc7Var3;
                                        ow4Var.v0 = r13;
                                        ow4Var.w0 = r13;
                                        ow4Var.x0 = j2;
                                        ow4Var.y0 = iIntValue;
                                        ow4Var.C0 = 7;
                                        if (sw4Var.f(bqVar5, ow4Var) == jm1Var2) {
                                            return jm1Var2;
                                        }
                                        return new ep7(yc7Var3.X, iIntValue);
                                    }
                                }
                            }
                        }
                    }
                }
                return jm1Var4;
            case 1:
                list = null;
                jv4Var = ow4Var.m0;
                vb8 vb8Var7 = ow4Var.l0;
                AuvalysDatabase auvalysDatabase5 = ow4Var.k0;
                ?? r5 = ow4Var.j0;
                bqVar2 = ow4Var.i0;
                Context context10 = ow4Var.h0;
                x32.R(obj2);
                vb8Var = vb8Var7;
                context7 = context10;
                arrayList = r5;
                auvalysDatabase = auvalysDatabase5;
                List list72 = (List) obj2;
                ow4Var.h0 = context7;
                ow4Var.i0 = bqVar2;
                ow4Var.j0 = arrayList;
                ow4Var.k0 = auvalysDatabase;
                ow4Var.l0 = vb8Var;
                ow4Var.m0 = jv4Var;
                ow4Var.n0 = list72;
                ow4Var.C0 = 2;
                objV = sd0.V(ow4Var, new tb8((byte) 5), vb8Var.a, true, false);
                if (objV != jm1Var4) {
                }
                return jm1Var4;
            case 2:
                list = null;
                list2 = ow4Var.n0;
                jv4Var2 = ow4Var.m0;
                vb8Var = ow4Var.l0;
                auvalysDatabase = ow4Var.k0;
                list3 = ow4Var.j0;
                bqVar3 = ow4Var.i0;
                context2 = ow4Var.h0;
                x32.R(obj2);
                HashSet hashSet82 = new HashSet();
                it = ((Iterable) obj2).iterator();
                while (it.hasNext()) {
                }
                iG0 = r65.g0(j81.r0(list2, 10));
                if (iG0 < 16) {
                }
                LinkedHashMap linkedHashMap52 = new LinkedHashMap(iG0);
                while (r2.hasNext()) {
                }
                HashMap map82 = new HashMap();
                HashMap map92 = new HashMap();
                it2 = list2.iterator();
                while (it2.hasNext()) {
                }
                jv4 jv4Var72 = jv4Var2;
                HashSet hashSet102 = hashSet82;
                jm1 jm1Var62 = jm1Var4;
                it3 = hashSet102.iterator();
                it3.getClass();
                while (it3.hasNext()) {
                }
                HashSet hashSet112 = new HashSet();
                it4 = list3.iterator();
                while (it4.hasNext()) {
                }
                HashSet hashSet122 = new HashSet();
                ArrayList arrayList82 = new ArrayList(list3.size());
                it5 = list3.iterator();
                while (it5.hasNext()) {
                }
                LinkedHashMap linkedHashMap62 = linkedHashMap52;
                au auVarN2 = auvalysDatabase.n();
                ow4Var.h0 = context2;
                ow4Var.i0 = bqVar3;
                ow4Var.j0 = list3;
                ow4Var.k0 = auvalysDatabase;
                ow4Var.l0 = vb8Var;
                ow4Var.m0 = jv4Var72;
                ow4Var.n0 = list;
                ow4Var.o0 = hashSet102;
                ow4Var.p0 = linkedHashMap62;
                ow4Var.q0 = hashSet122;
                ow4Var.r0 = arrayList82;
                ow4Var.C0 = 3;
                objV2 = sd0.V(ow4Var, new gk((byte) 21), auVarN2.a, true, false);
                jm1Var4 = jm1Var62;
                if (objV2 != jm1Var4) {
                }
                return jm1Var4;
            case 3:
                ArrayList arrayList11 = ow4Var.r0;
                HashSet hashSet18 = ow4Var.q0;
                Map map11 = ow4Var.p0;
                HashSet hashSet19 = ow4Var.o0;
                jv4 jv4Var8 = ow4Var.m0;
                vb8 vb8Var8 = ow4Var.l0;
                AuvalysDatabase auvalysDatabase6 = ow4Var.k0;
                List list11 = ow4Var.j0;
                bq bqVar8 = ow4Var.i0;
                Context context11 = ow4Var.h0;
                x32.R(obj2);
                vb8Var2 = vb8Var8;
                context3 = context11;
                list4 = list11;
                bqVar4 = bqVar8;
                auvalysDatabase2 = auvalysDatabase6;
                jv4Var3 = jv4Var8;
                hashSet2 = hashSet19;
                map = map11;
                hashSet = hashSet18;
                arrayList2 = arrayList11;
                Iterable iterable3 = (Iterable) obj2;
                iG02 = r65.g0(j81.r0(iterable3, 10));
                if (iG02 < 16) {
                }
                LinkedHashMap linkedHashMap72 = new LinkedHashMap(iG02);
                while (r0.hasNext()) {
                }
                cc ccVarM2 = auvalysDatabase2.m();
                ow4Var.h0 = context3;
                ow4Var.i0 = bqVar4;
                ow4Var.j0 = list4;
                ow4Var.k0 = auvalysDatabase2;
                ow4Var.l0 = vb8Var2;
                ow4Var.m0 = jv4Var3;
                ow4Var.n0 = null;
                ow4Var.o0 = hashSet2;
                ow4Var.p0 = map;
                ow4Var.q0 = hashSet;
                ow4Var.r0 = arrayList2;
                ow4Var.s0 = linkedHashMap72;
                ow4Var.C0 = 4;
                arrayList3 = arrayList2;
                objV3 = sd0.V(ow4Var, new a6((byte) 18), ccVarM2.a, true, false);
                if (objV3 != jm1Var4) {
                }
                return jm1Var4;
            case 4:
                map4 = ow4Var.s0;
                ArrayList arrayList12 = ow4Var.r0;
                HashSet hashSet20 = ow4Var.q0;
                Map map12 = ow4Var.p0;
                HashSet hashSet21 = ow4Var.o0;
                jv4Var3 = ow4Var.m0;
                vb8Var2 = ow4Var.l0;
                auvalysDatabase2 = ow4Var.k0;
                list4 = ow4Var.j0;
                bqVar4 = ow4Var.i0;
                Context context12 = ow4Var.h0;
                x32.R(obj2);
                obj = obj2;
                context4 = context12;
                hashSet3 = hashSet21;
                map5 = map12;
                hashSet4 = hashSet20;
                arrayList3 = arrayList12;
                Iterable iterable22 = (Iterable) obj;
                int iG032 = r65.g0(j81.r0(iterable22, 10));
                LinkedHashMap linkedHashMap82 = new LinkedHashMap(iG032 >= 16 ? iG032 : 16);
                while (r1.hasNext()) {
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                yc7 yc7Var42 = new yc7();
                Map map102 = map4;
                LinkedHashMap linkedHashMap92 = new LinkedHashMap();
                while (r19.hasNext()) {
                }
                long j52 = jCurrentTimeMillis2;
                yc7 yc7Var52 = yc7Var42;
                it6 = i81.C0(r55.Q(list4), 200).iterator();
                context5 = context4;
                arrayList4 = arrayList3;
                i = 0;
                map6 = map102;
                vb8Var3 = vb8Var2;
                list5 = list4;
                linkedHashMap2 = linkedHashMap92;
                hashSet5 = hashSet3;
                auvalysDatabase3 = auvalysDatabase2;
                yc7Var = yc7Var52;
                jv4Var4 = jv4Var3;
                jm1 jm1Var72 = jm1Var4;
                linkedHashMap3 = linkedHashMap82;
                j = j52;
                jm1Var = jm1Var72;
                if (!it6.hasNext()) {
                }
                break;
            case 5:
                i3 = ow4Var.z0;
                int i10 = ow4Var.y0;
                long j7 = ow4Var.x0;
                Iterator it10 = ow4Var.w0;
                linkedHashMap4 = ow4Var.v0;
                yc7 yc7Var8 = ow4Var.u0;
                ?? r15 = ow4Var.t0;
                Map map13 = ow4Var.s0;
                ArrayList arrayList13 = ow4Var.r0;
                hashSet4 = ow4Var.q0;
                Map map14 = ow4Var.p0;
                HashSet hashSet22 = ow4Var.o0;
                jv4 jv4Var9 = ow4Var.m0;
                vb8 vb8Var9 = ow4Var.l0;
                AuvalysDatabase auvalysDatabase7 = ow4Var.k0;
                list6 = ow4Var.j0;
                bq bqVar9 = ow4Var.i0;
                Context context13 = ow4Var.h0;
                x32.R(obj2);
                jv4Var5 = jv4Var9;
                context6 = context13;
                i2 = i10;
                it6 = it10;
                vb8Var4 = vb8Var9;
                hashSet5 = hashSet22;
                arrayList4 = arrayList13;
                jm1Var3 = jm1Var4;
                linkedHashMap3 = r15;
                bqVar4 = bqVar9;
                map6 = map13;
                map5 = map14;
                yc7Var = yc7Var8;
                auvalysDatabase3 = auvalysDatabase7;
                j = j7;
                ow4 ow4Var42 = ow4Var;
                i4 = (i3 + 1) * 200;
                size = list6.size();
                if (i4 > size) {
                }
                hp7 hp7Var2 = new hp7(i4);
                sj8 sj8Var2 = e;
                sj8Var2.getClass();
                sj8Var2.n(null, hp7Var2);
                ow4Var = ow4Var42;
                jm1Var = jm1Var3;
                linkedHashMap2 = linkedHashMap4;
                jv4Var4 = jv4Var5;
                vb8Var3 = vb8Var4;
                list5 = list6;
                i = i2;
                context5 = context6;
                if (!it6.hasNext()) {
                }
                break;
            case 6:
                long j8 = ow4Var.x0;
                yc7Var3 = ow4Var.u0;
                bqVar5 = ow4Var.i0;
                x32.R(obj2);
                j2 = j8;
                r13 = 0;
                jm1Var2 = jm1Var4;
                sw4Var = this;
                iIntValue = ((Number) obj2).intValue();
                ow4Var.h0 = r13;
                ow4Var.i0 = r13;
                ow4Var.j0 = r13;
                ow4Var.k0 = r13;
                ow4Var.l0 = r13;
                ow4Var.m0 = r13;
                ow4Var.n0 = r13;
                ow4Var.o0 = r13;
                ow4Var.p0 = r13;
                ow4Var.q0 = r13;
                ow4Var.r0 = r13;
                ow4Var.s0 = r13;
                ow4Var.t0 = r13;
                ow4Var.u0 = yc7Var3;
                ow4Var.v0 = r13;
                ow4Var.w0 = r13;
                ow4Var.x0 = j2;
                ow4Var.y0 = iIntValue;
                ow4Var.C0 = 7;
                if (sw4Var.f(bqVar5, ow4Var) == jm1Var2) {
                }
                return new ep7(yc7Var3.X, iIntValue);
            case 7:
                iIntValue = ow4Var.y0;
                yc7Var3 = ow4Var.u0;
                x32.R(obj2);
                return new ep7(yc7Var3.X, iIntValue);
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b6, code lost:
    
        if (r9.q1(r10, r1, r0) == r8) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e3, code lost:
    
        if (r9.q1(r10, r1, r0) != r8) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0106, code lost:
    
        if (r9.q1(r11, r12, r0) != r8) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Context context, bq bqVar, fk1 fk1Var) {
        rw4 rw4Var;
        if (fk1Var instanceof rw4) {
            rw4Var = (rw4) fk1Var;
            int i = rw4Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                rw4Var.l0 = i - Integer.MIN_VALUE;
            } else {
                rw4Var = new rw4(this, fk1Var);
            }
        }
        Object objX0 = rw4Var.j0;
        int i2 = rw4Var.l0;
        byte b2 = 4;
        sj8 sj8Var = e;
        or5 or5Var = d;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            try {
                try {
                    try {
                        try {
                        } catch (CancellationException e2) {
                            gp7 gp7Var = gp7.a;
                            sj8Var.getClass();
                            sj8Var.n(null, gp7Var);
                            throw e2;
                        }
                    } catch (Exception e3) {
                        Log.w("AuvalysLocal", "scan failed", e3);
                        fp7 fp7Var = fp7.a;
                        sj8Var.getClass();
                        sj8Var.n(null, fp7Var);
                        aj0 aj0Var = bqVar.e;
                        du6 du6Var = gw4.a;
                        Long l = new Long(System.currentTimeMillis());
                        rw4Var.h0 = null;
                        rw4Var.i0 = null;
                        rw4Var.l0 = 3;
                    }
                } catch (Throwable th) {
                    context = th;
                    aj0 aj0Var2 = bqVar.e;
                    du6 du6Var2 = gw4.a;
                    Long l2 = new Long(System.currentTimeMillis());
                    rw4Var.h0 = null;
                    rw4Var.i0 = context;
                    rw4Var.l0 = 4;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
        }
        if (i2 == 0) {
            x32.R(objX0);
            context.getClass();
            if (st3.m(context, Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0 && or5Var.f()) {
                hp7 hp7Var = new hp7(0);
                sj8Var.getClass();
                sj8Var.n(null, hp7Var);
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                b50 b50Var = new b50((Context) context, bqVar, ek1Var, b2);
                rw4Var.h0 = bqVar;
                rw4Var.l0 = 1;
                objX0 = rr5.x0(mw1Var, b50Var, rw4Var);
                if (objX0 == jm1Var) {
                }
                return jm1Var;
            }
            return dj9.a;
        }
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3) {
                x32.R(objX0);
                or5Var.j(null);
                return dj9.a;
            }
            if (i2 != 4) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            context = rw4Var.i0;
            x32.R(objX0);
            or5Var.j(null);
            throw context;
        }
        bqVar = rw4Var.h0;
        x32.R(objX0);
        sj8Var.m((ip7) objX0);
        aj0 aj0Var3 = bqVar.e;
        du6 du6Var3 = gw4.a;
        Long l3 = new Long(System.currentTimeMillis());
        rw4Var.h0 = null;
        rw4Var.i0 = null;
        rw4Var.l0 = 2;
    }
}
