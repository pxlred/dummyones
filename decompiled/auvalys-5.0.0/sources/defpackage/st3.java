package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class st3 {
    public static final ce1 b;
    public static final ce1 d;
    public static final ak o;
    public static final ak p;
    public static final Object q;
    public static final ak r;
    public static final String[] s;
    public static final String[] t;
    public static final String[] u;
    public static hl3 v;
    public static final ce1 a = new ce1(1088902235, false, new je1(13));
    public static final ce1 c = new ce1(1384176756, false, new ie1(10));
    public static final ce1 e = new ce1(-1096806169, false, new ke1(15));
    public static final ce1 f = new ce1(-1158358548, false, new le1(26));
    public static final ce1 g = new ce1(2077882275, false, new le1(27));
    public static final ce1 h = new ce1(-744806428, false, new le1(28));
    public static final jm1 i = jm1.X;
    public static final byte[] j = {65, 85, 70, 80, 1};
    public static final byte[] k = {65, 85, 70, 88};
    public static final ww1 l = new ww1();
    public static final tg m = new tg((byte) 23);
    public static final ak n = new ak(1000);

    static {
        byte b2 = 14;
        b = new ce1(1010911964, false, new je1(b2));
        d = new ce1(-297174967, false, new ke1(b2));
        new ak(1007);
        o = new ak(1008);
        p = new ak(1002);
        q = new Object();
        r = new ak(1022);
        s = new String[]{"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
        t = new String[]{"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
        u = new String[]{"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
    }

    public static final ll5 A(ll5 ll5Var, h13 h13Var) {
        return ll5Var.c(new a06(h13Var));
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c8, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static uy0 B(String str) throws XmlPullParserException, IOException, NumberFormatException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!or8.j(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw m86.a(null, "Couldn't find xmp metadata");
        }
        xt2 xt2Var = fm3.Y;
        jd7 jd7VarC = jd7.i0;
        long j2 = -9223372036854775807L;
        loop0: while (true) {
            xmlPullParserNewPullParser.next();
            if (or8.j(xmlPullParserNewPullParser, "rdf:Description")) {
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i3 >= 4) {
                        break loop0;
                    }
                    String strE = or8.e(xmlPullParserNewPullParser, s[i3]);
                    if (strE == null) {
                        i3++;
                    } else {
                        if (Integer.parseInt(strE) != 1) {
                            break;
                        }
                        int i4 = 0;
                        while (true) {
                            if (i4 >= 4) {
                                break;
                            }
                            String strE2 = or8.e(xmlPullParserNewPullParser, t[i4]);
                            if (strE2 != null) {
                                j2 = Long.parseLong(strE2);
                                if (j2 == -1) {
                                    break;
                                }
                            } else {
                                i4++;
                            }
                        }
                        j2 = -9223372036854775807L;
                        while (true) {
                            if (i2 >= 2) {
                                xt2 xt2Var2 = fm3.Y;
                                jd7VarC = jd7.i0;
                                break;
                            }
                            String strE3 = or8.e(xmlPullParserNewPullParser, u[i2]);
                            if (strE3 != null) {
                                jd7VarC = fm3.o(new um5(0L, 0L, "image/jpeg"), new um5(Long.parseLong(strE3), 0L, "video/mp4"));
                                break;
                            }
                            i2++;
                        }
                    }
                }
            } else if (or8.j(xmlPullParserNewPullParser, "Container:Directory")) {
                jd7VarC = C(xmlPullParserNewPullParser, "Container", "Item");
            } else if (or8.j(xmlPullParserNewPullParser, "GContainer:Directory")) {
                jd7VarC = C(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
            if (or8.i(xmlPullParserNewPullParser, "x:xmpmeta")) {
                if (!jd7VarC.isEmpty()) {
                    return new uy0(j2, jd7VarC);
                }
            }
        }
    }

    public static jd7 C(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        cm3 cm3VarJ = fm3.j();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (or8.j(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strE = or8.e(xmlPullParser, strConcat3);
                String strE2 = or8.e(xmlPullParser, strConcat4);
                String strE3 = or8.e(xmlPullParser, strConcat5);
                String strE4 = or8.e(xmlPullParser, strConcat6);
                if (strE == null || strE2 == null) {
                    return jd7.i0;
                }
                cm3VarJ.c(new um5(strE3 != null ? Long.parseLong(strE3) : 0L, strE4 != null ? Long.parseLong(strE4) : 0L, strE));
            }
        } while (!or8.i(xmlPullParser, strConcat2));
        return cm3VarJ.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004d, code lost:
    
        if (defpackage.k02.o(r8, r8) == 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void D(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            context.registerReceiver(broadcastReceiver, intentFilter, null, null, 4);
            return;
        }
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (k02.o(context, str) != 0) {
            if (i2 >= 29) {
                str = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
            }
            throw new RuntimeException(u06.n("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
        }
        context.registerReceiver(broadcastReceiver, intentFilter, str, null);
    }

    public static final lq7 E(lf1 lf1Var) {
        Object[] objArr = new Object[0];
        boolean zE = ((b33) lf1Var).e(0);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        if (zE || objP == kf1.a) {
            objP = new e87((byte) 27);
            b33Var.k0(objP);
        }
        return (lq7) f72.V(objArr, lq7.k, (f13) objP, b33Var, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List F(long j2, long j3, List list) {
        long j4;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pz0 pz0Var = (pz0) it.next();
            if (pz0Var.b > j2) {
                long j5 = pz0Var.a;
                if (j5 >= j3) {
                    j4 = j2;
                    long j6 = j3;
                    arrayList.add(pz0Var);
                    j3 = j6;
                } else {
                    if (j5 < j2) {
                        long j7 = j2;
                        j4 = j7;
                        arrayList.add(pz0.a(pz0Var, 0L, j7, 5));
                    } else {
                        j4 = j2;
                    }
                    if (pz0Var.b > j3) {
                        arrayList.add(pz0.a(pz0Var, j3, 0L, 6));
                    }
                }
            }
            j2 = j4;
        }
        return i81.k1(arrayList, new vv2((byte) 21));
    }

    public static ll5 G(ll5 ll5Var, lq7 lq7Var, boolean z, boolean z2) {
        q26 q26Var = q26.X;
        q26 q26Var2 = z2 ? q26Var : q26.Y;
        aq5 aq5Var = lq7Var.e;
        il5 il5Var = il5.b;
        return ll5Var.c(q26Var2 == q26Var ? rr5.B(il5Var, bf3.c) : rr5.B(il5Var, bf3.b)).c(new nq7(null, null, aq5Var, q26Var2, null, lq7Var, z, false, true)).c(new yq7(lq7Var, z2));
    }

    public static final void H(p4 p4Var, qw7 qw7Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = p4Var.a;
        Object objG = qw7Var.k().X.g(tw7.f);
        if (objG == null) {
            objG = null;
        }
        k71 k71Var = (k71) objG;
        if (k71Var != null) {
            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(k71Var.a, k71Var.b, false, 0));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Object objG2 = qw7Var.k().X.g(tw7.e);
        if ((objG2 != null ? objG2 : null) != null) {
            List listI = qw7Var.i((4 & 1) != 0 ? !qw7Var.b : false, (4 & 2) == 0);
            int size = listI.size();
            for (int i2 = 0; i2 < size; i2++) {
                qw7 qw7Var2 = (qw7) listI.get(i2);
                if (qw7Var2.k().X.c(tw7.L)) {
                    arrayList.add(qw7Var2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zL = l(arrayList);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(zL ? 1 : arrayList.size(), zL ? arrayList.size() : 1, false, 0));
    }

    public static final void I(p4 p4Var, qw7 qw7Var) {
        Object objG = qw7Var.k().X.g(tw7.g);
        if (objG == null) {
            objG = null;
        }
        if (objG != null) {
            df5.b();
            return;
        }
        qw7 qw7VarL = qw7Var.l();
        if (qw7VarL == null) {
            return;
        }
        Object objG2 = qw7VarL.k().X.g(tw7.e);
        if (objG2 == null) {
            objG2 = null;
        }
        if (objG2 != null) {
            Object objG3 = qw7VarL.k().X.g(tw7.f);
            k71 k71Var = (k71) (objG3 != null ? objG3 : null);
            if (k71Var == null || (k71Var.a >= 0 && k71Var.b >= 0)) {
                if (qw7Var.k().X.c(tw7.L)) {
                    ArrayList arrayList = new ArrayList();
                    List listI = qw7VarL.i((4 & 1) != 0 ? !qw7VarL.b : false, (4 & 2) == 0);
                    int size = listI.size();
                    int i2 = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        qw7 qw7Var2 = (qw7) listI.get(i3);
                        if (qw7Var2.k().X.c(tw7.L)) {
                            arrayList.add(qw7Var2);
                            if (qw7Var2.c.v() < qw7Var.c.v()) {
                                i2++;
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    boolean zL = l(arrayList);
                    int i4 = zL ? 0 : i2;
                    int i5 = zL ? i2 : 0;
                    Object objG4 = qw7Var.k().X.g(tw7.L);
                    if (objG4 == null) {
                        objG4 = Boolean.FALSE;
                    }
                    p4Var.a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i4, 1, i5, 1, false, ((Boolean) objG4).booleanValue()));
                }
            }
        }
    }

    public static boolean J(Activity activity, String str) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (i2 >= 32) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        if (i2 != 31) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        try {
            return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    public static List K(Context context, bq bqVar, File file) throws IOException {
        Object tg7Var;
        bz2 bz2VarS = bqVar.a().f().S();
        int i2 = 0;
        if (Build.VERSION.SDK_INT >= 30) {
            File file2 = new File(file, "auvalys.db");
            try {
                bz2VarS.X.execSQL("VACUUM INTO ?", new Object[]{file2.getAbsolutePath()});
                tg7Var = Boolean.valueOf(file2.isFile() && file2.length() > 0);
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            Throwable thA = ug7.a(tg7Var);
            if (thA != null) {
                Log.w("AuvalysBackup", "VACUUM INTO failed, copying files", thA);
            }
            Boolean bool = Boolean.FALSE;
            if (tg7Var instanceof tg7) {
                tg7Var = bool;
            }
            if (((Boolean) tg7Var).booleanValue()) {
                return r55.Y(file2);
            }
            file2.delete();
        }
        try {
            Cursor cursorW = bz2VarS.w("PRAGMA wal_checkpoint(FULL)");
            try {
                cursorW.moveToFirst();
                cursorW.close();
            } finally {
            }
        } catch (Throwable unused) {
        }
        File databasePath = context.getDatabasePath("auvalys.db");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListB1 = i81.b1(r55.Y(""), q80.a);
        int size = arrayListB1.size();
        while (i2 < size) {
            Object obj = arrayListB1.get(i2);
            i2++;
            String str = (String) obj;
            File file3 = new File(wl1.n(databasePath.getPath(), str));
            if (file3.isFile()) {
                File file4 = new File(file, u06.m("auvalys.db", str));
                kp2.v0(file3, file4, 4);
                arrayList.add(file4);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        ju1.q("database file not found");
        return null;
    }

    public static final String L(String str, Map map) {
        map.getClass();
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        if ((obj instanceof Long) || (obj instanceof Integer)) {
            return obj.toString();
        }
        return null;
    }

    public static final LinkedHashMap M(wg1 wg1Var) {
        Object objD;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (i30 i30Var : wg1Var.c()) {
            Object obj = i30Var.c;
            CaptureRequest.Key key = obj instanceof CaptureRequest.Key ? (CaptureRequest.Key) obj : null;
            if (key != null && (objD = wg1Var.d(i30Var)) != null) {
                linkedHashMap.put(key, objD);
            }
        }
        return linkedHashMap;
    }

    public static ll5 N(ll5 ll5Var, lq7 lq7Var, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        return G(ll5Var, lq7Var, z, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x080e  */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v43 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(zf2 zf2Var, String str, ny3 ny3Var, h13 h13Var, h13 h13Var2, f13 f13Var, z46 z46Var, String str2, wp7 wp7Var, lf1 lf1Var, int i2) {
        h13 h13Var3;
        b33 b33Var;
        String str3;
        List list;
        int i3;
        Object obj;
        dc dcVar;
        ?? r8;
        Object obj2;
        Object obj3;
        ArrayList arrayList;
        int i4;
        int i5;
        int i6;
        b33 b33Var2;
        List list2;
        ?? r0;
        String str4;
        List list3;
        b66 b66Var;
        final mu7 mu7Var;
        boolean z;
        boolean z2;
        boolean zG;
        Object obj4;
        boolean zG2;
        Object obj5;
        zq5 zq5Var;
        f13 f13Var2;
        boolean zI;
        Object obj6;
        Object obj7;
        b33 b33Var3;
        boolean z3;
        Object objP;
        th6 th6Var;
        th6 th6Var2;
        fc5 fc5VarC;
        nb0 nb0Var = t.n0;
        str.getClass();
        ny3Var.getClass();
        h13Var.getClass();
        h13Var2.getClass();
        f13Var.getClass();
        b33 b33Var4 = (b33) lf1Var;
        b33Var4.c0(1377891689);
        int i7 = (i2 & 6) == 0 ? ((i2 & 8) == 0 ? b33Var4.g(zf2Var) : b33Var4.i(zf2Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i7 |= b33Var4.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i7 |= (i2 & 512) == 0 ? b33Var4.g(ny3Var) : b33Var4.i(ny3Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            h13Var3 = h13Var;
            i7 |= b33Var4.i(h13Var3) ? 2048 : 1024;
        } else {
            h13Var3 = h13Var;
        }
        if ((i2 & 24576) == 0) {
            i7 |= b33Var4.i(h13Var2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i7 |= b33Var4.i(f13Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i7 |= b33Var4.g(z46Var) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i7 |= b33Var4.g(str2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i7 |= (i2 & 134217728) == 0 ? b33Var4.g(wp7Var) : b33Var4.i(wp7Var) ? 67108864 : 33554432;
        }
        if (b33Var4.S(i7 & 1, (i7 & 38347923) != 38347922)) {
            Context context = (Context) b33Var4.k(ch.b);
            bq bqVarD = y76.D(context);
            boolean zI2 = b33Var4.i(bqVarD) | ((i7 & 112) == 32);
            Object objP2 = b33Var4.P();
            Object obj8 = kf1.a;
            Object obj9 = objP2;
            if (zI2 || objP2 == obj8) {
                Object hcVar = new hc(bqVarD, str, (byte) 0);
                b33Var4.k0(hcVar);
                obj9 = hcVar;
            }
            md mdVar = (md) zf2Var.a((h13) obj9, "pages.album");
            bj1 bj1VarU = yd5.u(bqVarD.e, b33Var4);
            zq5 zq5VarN = m52.n(mdVar.l, b33Var4);
            int i8 = (i7 >> 24) & 14;
            int i9 = i7 >> 3;
            int i10 = i7;
            b66 b66VarU = a66.u(wp7Var, ny3Var, h13Var3, b33Var4, 8 | i8 | (i9 & 112) | (i9 & 896), 0);
            if (wp7Var == null || (th6Var2 = wp7Var.b) == null || (fc5VarC = th6Var2.c()) == null || (str3 = fc5VarC.a) == null) {
                str3 = str2;
            }
            boolean z4 = (wp7Var == null || (th6Var = wp7Var.b) == null || !th6Var.e()) ? false : true;
            gc gcVar = (gc) mdVar.e.getValue();
            dc dcVar2 = (dc) mdVar.h.getValue();
            List list4 = (List) mdVar.i.getValue();
            boolean zIsEmpty = list4.isEmpty();
            ge2 ge2Var = ge2.X;
            if (zIsEmpty) {
                list = gcVar != null ? gcVar.c : null;
                if (list == null) {
                    list = ge2Var;
                }
            } else {
                list = list4;
            }
            boolean zG3 = b33Var4.g(list) | b33Var4.g(bj1VarU);
            Object objP3 = b33Var4.P();
            if (zG3 || objP3 == obj8) {
                ps3 ps3VarQ = r55.Q(list);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = ps3VarQ.iterator();
                while (true) {
                    os3 os3Var = (os3) it;
                    i3 = i10;
                    if (!os3Var.Z) {
                        break;
                    }
                    Object next = os3Var.next();
                    if (bj1VarU.b((sp5) list.get(((Number) next).intValue()))) {
                        arrayList2.add(next);
                    }
                    i10 = i3;
                }
                b33Var4.k0(arrayList2);
                obj = arrayList2;
            } else {
                i3 = i10;
                obj = objP3;
            }
            List list5 = (List) obj;
            boolean zG4 = b33Var4.g(list5) | b33Var4.g(list);
            Object objP4 = b33Var4.P();
            Object obj10 = objP4;
            if (zG4 || objP4 == obj8) {
                ArrayList arrayList3 = new ArrayList(j81.r0(list5, 10));
                Iterator it2 = list5.iterator();
                while (it2.hasNext()) {
                    arrayList3.add((oc9) list.get(((Number) it2.next()).intValue()));
                }
                b33Var4.k0(arrayList3);
                obj10 = arrayList3;
            }
            List list6 = (List) obj10;
            boolean zG5 = b33Var4.g(gcVar) | b33Var4.g(dcVar2);
            Object objP5 = b33Var4.P();
            if (zG5 || objP5 == obj8) {
                Object objE = gcVar != null ? gcVar.a : dcVar2 != null ? xk1.e(dcVar2) : null;
                b33Var4.k0(objE);
                objP5 = objE;
            }
            bc bcVar = (bc) objP5;
            final mu7 mu7Var2 = mdVar.k;
            boolean zA = mu7Var2.a();
            boolean zG6 = b33Var4.g(mu7Var2);
            Object objP6 = b33Var4.P();
            if (zG6 || objP6 == obj8) {
                dcVar = dcVar2;
                r8 = 0;
                final boolean z5 = false ? 1 : 0;
                Object obj11 = new f13() { // from class: vc
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b2 = z5;
                        dj9 dj9Var = dj9.a;
                        le2 le2Var = le2.X;
                        mu7 mu7Var3 = mu7Var2;
                        switch (b2) {
                            case 0:
                                mu7Var3.a.setValue(le2Var);
                                mu7Var3.b = -1;
                                break;
                            default:
                                mu7Var3.a.setValue(le2Var);
                                mu7Var3.b = -1;
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var4.k0(obj11);
                obj2 = obj11;
            } else {
                dcVar = dcVar2;
                r8 = 0;
                obj2 = objP6;
            }
            sd0.a(zA, (f13) obj2, b33Var4, r8, r8);
            wb4 wb4VarA = yb4.a(r8, 3, b33Var4);
            f13 f13VarR = a66.r(wb4VarA, r8, b33Var4, 48);
            String str5 = bcVar != null ? bcVar.b : null;
            if (str5 == null) {
                str5 = "";
            }
            Object objP7 = b33Var4.P();
            Object obj12 = objP7;
            if (objP7 == obj8) {
                Object objN = n62.N(Boolean.FALSE);
                b33Var4.k0(objN);
                obj12 = objN;
            }
            zq5 zq5Var2 = (zq5) obj12;
            mp2 mp2Var = l68.c;
            b85 b85VarC = de0.c(t.j0, false);
            boolean z6 = z4;
            int iHashCode = Long.hashCode(b33Var4.U);
            sb6 sb6VarM = b33Var4.m();
            ll5 ll5VarB = bi1.B(b33Var4, mp2Var);
            ff1.l.getClass();
            b33Var4.e0();
            boolean z7 = b33Var4.T;
            do3 do3Var = p74.W0;
            if (z7) {
                b33Var4.l(do3Var);
            } else {
                b33Var4.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var4, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var4, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            String str6 = str3;
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var4, ne1Var3, numValueOf);
            nl8.y(b33Var4);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var4, ne1Var4, ll5VarB);
            if (bcVar == null && list.isEmpty()) {
                b33Var4.b0(179583043);
                Throwable th = (Throwable) mdVar.f.getValue();
                if (th != null && !((Boolean) mdVar.g.getValue()).booleanValue()) {
                    b33Var4.b0(1806911062);
                    b85 b85VarC2 = de0.c(nb0Var, false);
                    int iHashCode2 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM2 = b33Var4.m();
                    ll5 ll5VarB2 = bi1.B(b33Var4, mp2Var);
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, ne1Var, b85VarC2);
                    nl8.B(b33Var4, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var4, ne1Var3, b33Var4);
                    nl8.B(b33Var4, ne1Var4, ll5VarB2);
                    boolean zI3 = b33Var4.i(mdVar);
                    Object objP8 = b33Var4.P();
                    Object obj13 = objP8;
                    if (zI3 || objP8 == obj8) {
                        Object x6Var = new x6(mdVar, (byte) 3);
                        b33Var4.k0(x6Var);
                        obj13 = x6Var;
                    }
                    z3 = false;
                    r55.p(th, (f13) obj13, null, b33Var4, 0);
                    b33Var4.q(true);
                    b33Var4.q(false);
                } else if (mdVar.d && ((Boolean) mdVar.j.getValue()).booleanValue()) {
                    b33Var4.b0(1806915949);
                    b85 b85VarC3 = de0.c(nb0Var, false);
                    int iHashCode3 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM3 = b33Var4.m();
                    ll5 ll5VarB3 = bi1.B(b33Var4, mp2Var);
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, ne1Var, b85VarC3);
                    nl8.B(b33Var4, ne1Var2, sb6VarM3);
                    fo0.t(iHashCode3, b33Var4, ne1Var3, b33Var4);
                    nl8.B(b33Var4, ne1Var4, ll5VarB3);
                    z3 = false;
                    r55.j(un9.i(R.string.pages_nothing_here, b33Var4), null, b33Var4, 0);
                    b33Var4.q(true);
                    b33Var4.q(false);
                } else {
                    b33Var4.b0(1806920872);
                    ll5 ll5VarF0 = rr5.f0(rr5.j0(bi1.O(l68.f(il5.b, 1.0f), bi1.m), 0.0f, 64.0f, 0.0f, 0.0f, 13), 32.0f);
                    b85 b85VarC4 = de0.c(t.k0, false);
                    int iHashCode4 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM4 = b33Var4.m();
                    ll5 ll5VarB4 = bi1.B(b33Var4, ll5VarF0);
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, ne1Var, b85VarC4);
                    nl8.B(b33Var4, ne1Var2, sb6VarM4);
                    fo0.t(iHashCode4, b33Var4, ne1Var3, b33Var4);
                    nl8.B(b33Var4, ne1Var4, ll5VarB4);
                    z3 = false;
                    r55.g(null, b33Var4, 0);
                    z = true;
                    b33Var4.q(true);
                    b33Var4.q(false);
                    objP = b33Var4.P();
                    Object obj14 = objP;
                    if (objP == obj8) {
                        Object w6Var = new w6((byte) 8);
                        b33Var4.k0(w6Var);
                        obj14 = w6Var;
                    }
                    b33 b33Var5 = b33Var4;
                    a66.g("", (f13) obj14, f13Var, null, b33Var5, ((i3 >> 9) & 896) | 54, 8);
                    b33Var5.q(z3);
                    b33Var3 = b33Var5;
                }
                z = true;
                objP = b33Var4.P();
                Object obj142 = objP;
                if (objP == obj8) {
                }
                b33 b33Var52 = b33Var4;
                a66.g("", (f13) obj142, f13Var, null, b33Var52, ((i3 >> 9) & 896) | 54, 8);
                b33Var52.q(z3);
                b33Var3 = b33Var52;
            } else {
                b33Var4.b0(180409627);
                List list7 = bcVar != null ? bcVar.c : null;
                if (list7 == null) {
                    b33Var4.b0(180299700);
                } else {
                    b33Var4.b0(1806931437);
                    Object objP9 = b33Var4.P();
                    Object obj15 = objP9;
                    if (objP9 == obj8) {
                        Object a6Var = new a6((byte) 20);
                        b33Var4.k0(a6Var);
                        obj15 = a6Var;
                    }
                    i81.Q0(list7, ", ", null, null, (h13) obj15, 30);
                }
                b33Var4.q(false);
                List list8 = gcVar != null ? gcVar.g : null;
                List list9 = list8 == null ? ge2Var : list8;
                boolean zG7 = b33Var4.g(gcVar);
                Object objP10 = b33Var4.P();
                if (zG7 || objP10 == obj8) {
                    if (gcVar != null) {
                        List list10 = gcVar.g;
                        ArrayList arrayList4 = new ArrayList(j81.r0(list10, 10));
                        Iterator it3 = list10.iterator();
                        while (it3.hasNext()) {
                            arrayList4.add(((bc) it3.next()).a);
                        }
                        Set setX1 = i81.x1(arrayList4);
                        ArrayList arrayList5 = gcVar.f;
                        ArrayList arrayList6 = new ArrayList();
                        int size = arrayList5.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj16 = arrayList5.get(i11);
                            int i12 = i11 + 1;
                            m38 m38Var = (m38) obj16;
                            Set set = setX1;
                            Set set2 = set;
                            if (set2.isEmpty()) {
                                arrayList = arrayList5;
                                i4 = size;
                                i5 = i12;
                            } else {
                                List list11 = m38Var.b;
                                ArrayList arrayList7 = new ArrayList();
                                for (Object obj17 : list11) {
                                    ArrayList arrayList8 = arrayList5;
                                    int i13 = size;
                                    if (obj17 instanceof bc) {
                                        arrayList7.add(obj17);
                                    }
                                    arrayList5 = arrayList8;
                                    size = i13;
                                }
                                arrayList = arrayList5;
                                i4 = size;
                                i5 = i12;
                                ArrayList arrayList9 = new ArrayList(j81.r0(arrayList7, 10));
                                int size2 = arrayList7.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj18 = arrayList7.get(i14);
                                    i14++;
                                    arrayList9.add(((bc) obj18).a);
                                    arrayList7 = arrayList7;
                                }
                                if (arrayList9.containsAll(set2)) {
                                }
                                setX1 = set;
                                i11 = i5;
                                arrayList5 = arrayList;
                                size = i4;
                            }
                            arrayList6.add(obj16);
                            setX1 = set;
                            i11 = i5;
                            arrayList5 = arrayList;
                            size = i4;
                        }
                        obj3 = arrayList6;
                    } else {
                        obj3 = null;
                    }
                    if (obj3 == null) {
                        obj3 = ge2Var;
                    }
                    b33Var4.k0(obj3);
                    objP10 = obj3;
                }
                mp2 mp2Var2 = l68.c;
                dc dcVar3 = dcVar;
                boolean zI4 = b33Var4.i(bcVar) | b33Var4.g(str5) | ((i3 & 57344) == 16384) | b33Var4.i(list) | b33Var4.i(context) | b33Var4.g(str6) | b33Var4.i(list6) | b33Var4.h(z6) | b33Var4.i(b66VarU) | b33Var4.i(dcVar3) | b33Var4.i(mdVar) | b33Var4.i(list5) | b33Var4.g(zq5VarN) | b33Var4.g(mu7Var2);
                int i15 = i3;
                List list12 = list;
                boolean zI5 = zI4 | ((i15 & 896) == 256 || ((i15 & 512) != 0 && b33Var4.i(ny3Var))) | b33Var4.i(list9);
                Object objP11 = b33Var4.P();
                if (zI5 || objP11 == obj8) {
                    i6 = i15;
                    b33Var2 = b33Var4;
                    list2 = list12;
                    r0 = 0;
                    str4 = str5;
                    list3 = list5;
                    objP11 = new wc(list2, mdVar, list3, list9, bcVar, str4, h13Var2, context, str6, list6, z6, b66VarU, dcVar3, mu7Var2, ny3Var, zq5VarN);
                    b66Var = b66VarU;
                    mu7Var = mu7Var2;
                    b33Var2.k0(objP11);
                } else {
                    i6 = i15;
                    b33Var2 = b33Var4;
                    b66Var = b66VarU;
                    str4 = str5;
                    list2 = list12;
                    list3 = list5;
                    mu7Var = mu7Var2;
                    r0 = 0;
                }
                b33 b33Var6 = b33Var2;
                e32.b(mp2Var2, wb4VarA, z46Var, false, null, null, null, false, null, (h13) objP11, b33Var6, ((i6 >> 12) & 896) | 6, 504);
                b33 b33Var7 = b33Var6;
                if (mu7Var.a()) {
                    b33Var7.b0(184478036);
                    int size3 = mu7Var.b().size();
                    if (list3.isEmpty()) {
                        z2 = r0;
                        zG = b33Var7.g(mu7Var);
                        Object objP12 = b33Var7.P();
                        obj4 = objP12;
                        if (!zG || objP12 == obj8) {
                            final byte b2 = 1;
                            Object obj19 = new f13() { // from class: vc
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b22 = b2;
                                    dj9 dj9Var = dj9.a;
                                    le2 le2Var = le2.X;
                                    mu7 mu7Var3 = mu7Var;
                                    switch (b22) {
                                        case 0:
                                            mu7Var3.a.setValue(le2Var);
                                            mu7Var3.b = -1;
                                            break;
                                        default:
                                            mu7Var3.a.setValue(le2Var);
                                            mu7Var3.b = -1;
                                            break;
                                    }
                                    return dj9Var;
                                }
                            };
                            b33Var7.k0(obj19);
                            obj4 = obj19;
                        }
                        f13 f13Var3 = (f13) obj4;
                        zG2 = b33Var7.g(mu7Var) | b33Var7.i(list3);
                        Object objP13 = b33Var7.P();
                        obj5 = objP13;
                        if (!zG2 || objP13 == obj8) {
                            Object icVar = new ic(mu7Var, list3, r0);
                            b33Var7.k0(icVar);
                            obj5 = icVar;
                        }
                        h13 h13Var4 = (h13) obj5;
                        if (wp7Var == null) {
                            b33Var7.b0(184837729);
                            Object objP14 = b33Var7.P();
                            if (objP14 == obj8) {
                                zq5Var = zq5Var2;
                                Object pVar = new p(zq5Var, (byte) 11);
                                b33Var7.k0(pVar);
                                obj7 = pVar;
                            } else {
                                zq5Var = zq5Var2;
                                obj7 = objP14;
                            }
                            b33Var7.q(r0);
                            f13Var2 = (f13) obj7;
                        } else {
                            zq5Var = zq5Var2;
                            b33Var7.b0(184862094);
                            b33Var7.q(r0);
                            f13Var2 = null;
                        }
                        zI = b33Var7.i(list3) | b33Var7.g(mu7Var) | b33Var7.i(list2);
                        Object objP15 = b33Var7.P();
                        obj6 = objP15;
                        if (!zI || objP15 == obj8) {
                            Object ebVar = new eb((Object) list3, (Object) mu7Var, (Object) list2, (byte) 2);
                            b33Var7.k0(ebVar);
                            obj6 = ebVar;
                        }
                        a66.n(size3, z2, f13Var3, h13Var4, b66Var, null, f13Var2, (f13) obj6, b33Var7, 32768, 96);
                        if (((Boolean) zq5Var.getValue()).booleanValue() || wp7Var == null) {
                            b33Var7.b0(185262739);
                            b33Var7.q(r0);
                        } else {
                            b33Var7.b0(185029216);
                            ArrayList arrayList10 = new ArrayList();
                            for (Object obj20 : list3) {
                                if (mu7Var.b().contains(Integer.valueOf(((Number) obj20).intValue()))) {
                                    arrayList10.add(obj20);
                                }
                            }
                            ArrayList arrayList11 = new ArrayList(j81.r0(arrayList10, 10));
                            int size4 = arrayList10.size();
                            int i16 = r0;
                            while (i16 < size4) {
                                Object obj21 = arrayList10.get(i16);
                                i16++;
                                arrayList11.add((oc9) list2.get(((Number) obj21).intValue()));
                            }
                            Object objP16 = b33Var7.P();
                            Object obj22 = objP16;
                            if (objP16 == obj8) {
                                Object pVar2 = new p(zq5Var, (byte) 12);
                                b33Var7.k0(pVar2);
                                obj22 = pVar2;
                            }
                            f13 f13Var4 = (f13) obj22;
                            boolean zG8 = b33Var7.g(mu7Var);
                            Object objP17 = b33Var7.P();
                            Object obj23 = objP17;
                            if (zG8 || objP17 == obj8) {
                                Object r4Var = new r4(mu7Var, zq5Var, (byte) 5);
                                b33Var7.k0(r4Var);
                                obj23 = r4Var;
                            }
                            t32.c(wp7Var, arrayList11, f13Var4, (f13) obj23, b33Var7, 392 | i8);
                            b33Var7.q(r0);
                        }
                        b33Var7.q(r0);
                    } else {
                        if (!list3.isEmpty()) {
                            Iterator it4 = list3.iterator();
                            while (it4.hasNext()) {
                                if (!mu7Var.b().contains(Integer.valueOf(((Number) it4.next()).intValue()))) {
                                    z2 = r0;
                                    break;
                                }
                            }
                        }
                        z2 = true;
                        zG = b33Var7.g(mu7Var);
                        Object objP122 = b33Var7.P();
                        obj4 = objP122;
                        if (!zG) {
                            final byte b22 = 1;
                            Object obj192 = new f13() { // from class: vc
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b222 = b22;
                                    dj9 dj9Var = dj9.a;
                                    le2 le2Var = le2.X;
                                    mu7 mu7Var3 = mu7Var;
                                    switch (b222) {
                                        case 0:
                                            mu7Var3.a.setValue(le2Var);
                                            mu7Var3.b = -1;
                                            break;
                                        default:
                                            mu7Var3.a.setValue(le2Var);
                                            mu7Var3.b = -1;
                                            break;
                                    }
                                    return dj9Var;
                                }
                            };
                            b33Var7.k0(obj192);
                            obj4 = obj192;
                            f13 f13Var32 = (f13) obj4;
                            zG2 = b33Var7.g(mu7Var) | b33Var7.i(list3);
                            Object objP132 = b33Var7.P();
                            obj5 = objP132;
                            if (!zG2) {
                                Object icVar2 = new ic(mu7Var, list3, r0);
                                b33Var7.k0(icVar2);
                                obj5 = icVar2;
                                h13 h13Var42 = (h13) obj5;
                                if (wp7Var == null) {
                                }
                                zI = b33Var7.i(list3) | b33Var7.g(mu7Var) | b33Var7.i(list2);
                                Object objP152 = b33Var7.P();
                                obj6 = objP152;
                                if (!zI) {
                                    Object ebVar2 = new eb((Object) list3, (Object) mu7Var, (Object) list2, (byte) 2);
                                    b33Var7.k0(ebVar2);
                                    obj6 = ebVar2;
                                    a66.n(size3, z2, f13Var32, h13Var42, b66Var, null, f13Var2, (f13) obj6, b33Var7, 32768, 96);
                                    if (((Boolean) zq5Var.getValue()).booleanValue()) {
                                        b33Var7.b0(185262739);
                                        b33Var7.q(r0);
                                        b33Var7.q(r0);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    b33Var7.b0(185284470);
                    a66.g(str4, f13VarR, f13Var, null, b33Var7, (i6 >> 9) & 896, 8);
                    b33Var7.q(r0);
                }
                b33Var7.q(r0);
                z = true;
                b33Var3 = b33Var7;
            }
            b33Var3.q(z);
            b33Var = b33Var3;
        } else {
            b33Var4.V();
            b33Var = b33Var4;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new uc(zf2Var, str, ny3Var, h13Var, h13Var2, f13Var, z46Var, str2, wp7Var, i2);
        }
    }

    public static final void b(List list, h13 h13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        zb7 zb7VarU;
        sc scVar;
        Iterator it;
        byte b2;
        h13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(304349453);
        int i3 = (b33Var2.g(list) ? 4 : 2) | i2 | (b33Var2.i(h13Var) ? 32 : 16);
        byte b3 = 0;
        int i4 = 1;
        if (!b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            b33Var = b33Var2;
            b33Var.V();
        } else {
            if (list.isEmpty()) {
                zb7VarU = b33Var2.u();
                if (zb7VarU != null) {
                    scVar = new sc(list, h13Var, i2, b3);
                    zb7VarU.d = scVar;
                }
                return;
            }
            zq5 zq5VarT = n62.T(h13Var, b33Var2);
            long j2 = ((k76) b33Var2.k(i89.a)).e;
            boolean zF = ((i3 & 14) == 4) | b33Var2.f(j2);
            Object objP = b33Var2.P();
            if (zF || objP == kf1.a) {
                ap apVar = new ap();
                Iterator it2 = list.iterator();
                int i5 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        r55.l0();
                        throw null;
                    }
                    fv fvVar = (fv) next;
                    if (i5 > 0) {
                        apVar.c(i5 == list.size() - i4 ? " dan " : ", ");
                    }
                    String str = fvVar.b;
                    String str2 = fvVar.a;
                    if (str == null || str.length() == 0) {
                        it = it2;
                        b2 = b3;
                        apVar.c(str2);
                    } else {
                        it = it2;
                        b2 = 0;
                        int iF = apVar.f(new lj4(str, new h79(new ke8(j2, 0L, (ax2) null, (ww2) null, (xw2) null, (aw2) null, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, (l49) null, (g08) null, 65534), null, null, null), new tc(str, zq5VarT, b2)));
                        try {
                            apVar.c(str2);
                        } finally {
                            apVar.e(iF);
                        }
                    }
                    b3 = b2;
                    i5 = i6;
                    it2 = it;
                    i4 = 1;
                }
                objP = apVar.h();
                b33Var2.k0(objP);
            }
            b33Var = b33Var2;
            z69.c((cp) objP, rr5.j0(il5.b, 0.0f, 5.0f, 0.0f, 0.0f, 13), ((k76) b33Var2.k(i89.a)).e, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((dh9) b33Var2.k(i89.b)).c, b33Var, 48, 0, 262136);
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            scVar = new sc(list, h13Var, i2, (byte) 1);
            zb7VarU.d = scVar;
        }
    }

    public static final void c(ll5 ll5Var, qd qdVar, ce1 ce1Var, lf1 lf1Var, int i2, int i3) {
        int i4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(380139498);
        if ((i2 & 6) == 0) {
            i4 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= b33Var.g(qdVar) ? 32 : 16;
        }
        int i6 = i4 | 384;
        if ((i2 & 3072) == 0) {
            i6 |= b33Var.i(ce1Var) ? 2048 : 1024;
        }
        if (b33Var.S(i6 & 1, (i6 & 1171) != 1170)) {
            if (i5 != 0) {
                qdVar = t.j0;
            }
            b85 b85VarC = de0.c(qdVar, false);
            boolean zG = b33Var.g(b85VarC) | ((i6 & 7168) == 2048);
            Object objP = b33Var.P();
            byte b2 = 14;
            if (zG || objP == kf1.a) {
                objP = new i(b85VarC, ce1Var, b2);
                b33Var.k0(objP);
            }
            mj7.g0(ll5Var, (v13) objP, b33Var, i6 & 14);
        } else {
            b33Var.V();
        }
        qd qdVar2 = qdVar;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new mm(ll5Var, qdVar2, ce1Var, i2, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(zz6 zz6Var, v13 v13Var, lf1 lf1Var, int i2) {
        jo9 jo9Var;
        boolean z;
        zb7 zb7VarU;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-149765515);
        hs3 hs3Var = b33Var.x;
        sb6 sb6VarM = b33Var.m();
        b33Var.Y(201, pf1.b);
        Object objP = b33Var.P();
        if (tt3.o0(objP, kf1.a)) {
            jo9Var = null;
        } else {
            objP.getClass();
            jo9Var = (jo9) objP;
        }
        xz6 xz6Var = zz6Var.a;
        jo9 jo9VarD = xz6Var.d(zz6Var, jo9Var);
        boolean zEquals = jo9VarD.equals(jo9Var);
        if (!zEquals) {
            b33Var.k0(jo9VarD);
        }
        if (!b33Var.T) {
            n78 n78Var = b33Var.H;
            Object objB = n78Var.b(n78Var.g, n78Var.b);
            objB.getClass();
            sb6 sb6Var = (sb6) objB;
            if (!(b33Var.E() && zEquals) && (zz6Var.g || !sb6VarM.containsKey(xz6Var))) {
                sb6VarM = sb6VarM.e(xz6Var, jo9VarD);
            } else if ((zEquals && !b33Var.w) || !b33Var.w) {
                sb6VarM = sb6Var;
            }
            if (b33Var.y || sb6Var != sb6VarM) {
                z = true;
            }
            if (z && !b33Var.T) {
                b33Var.N(sb6VarM);
            }
            hs3Var.c(b33Var.w ? 1 : 0);
            b33Var.w = z;
            b33Var.L = sb6VarM;
            b33Var.W(202, 0, pf1.c, sb6VarM);
            v13Var.l(b33Var, Integer.valueOf((i2 >> 3) & 14));
            b33Var.q(false);
            b33Var.q(false);
            b33Var.w = hs3Var.b() != 0;
            b33Var.L = null;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new r(zz6Var, v13Var, i2, (byte) 6);
                return;
            }
            return;
        }
        if (zz6Var.g || !sb6VarM.containsKey(xz6Var)) {
            sb6VarM = sb6VarM.e(xz6Var, jo9VarD);
        }
        b33Var.K = true;
        z = false;
        if (z) {
            b33Var.N(sb6VarM);
        }
        hs3Var.c(b33Var.w ? 1 : 0);
        b33Var.w = z;
        b33Var.L = sb6VarM;
        b33Var.W(202, 0, pf1.c, sb6VarM);
        v13Var.l(b33Var, Integer.valueOf((i2 >> 3) & 14));
        b33Var.q(false);
        b33Var.q(false);
        b33Var.w = hs3Var.b() != 0;
        b33Var.L = null;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(zz6[] zz6VarArr, v13 v13Var, lf1 lf1Var, int i2) {
        sb6 sb6VarA;
        boolean z;
        zb7 zb7VarU;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(415205898);
        hs3 hs3Var = b33Var.x;
        sb6 sb6VarM = b33Var.m();
        b33Var.Y(201, pf1.b);
        boolean z2 = b33Var.T;
        v06 v06Var = pf1.d;
        if (z2) {
            sb6 sb6VarP0 = tt3.P0(zz6VarArr, sb6VarM, sb6.h0);
            rb6 rb6VarA = sb6VarM.a();
            rb6VarA.putAll(sb6VarP0);
            sb6VarA = rb6VarA.a();
            b33Var.Y(204, v06Var);
            b33Var.H();
            b33Var.l0(sb6VarA);
            b33Var.H();
            b33Var.l0(sb6VarP0);
            b33Var.q(false);
            b33Var.K = true;
        } else {
            n78 n78Var = b33Var.H;
            Object objH = n78Var.h(n78Var.g, 0);
            objH.getClass();
            sb6 sb6Var = (sb6) objH;
            n78 n78Var2 = b33Var.H;
            Object objH2 = n78Var2.h(n78Var2.g, 1);
            objH2.getClass();
            sb6 sb6Var2 = (sb6) objH2;
            sb6 sb6VarP02 = tt3.P0(zz6VarArr, sb6VarM, sb6Var2);
            if (!b33Var.E() || b33Var.y || !sb6Var2.equals(sb6VarP02)) {
                rb6 rb6VarA2 = sb6VarM.a();
                rb6VarA2.putAll(sb6VarP02);
                sb6VarA = rb6VarA2.a();
                b33Var.Y(204, v06Var);
                b33Var.H();
                b33Var.l0(sb6VarA);
                b33Var.H();
                b33Var.l0(sb6VarP02);
                b33Var.q(false);
                if (b33Var.y || !sb6VarA.equals(sb6Var)) {
                    z = true;
                }
                if (z && !b33Var.T) {
                    b33Var.N(sb6VarA);
                }
                hs3Var.c(b33Var.w ? 1 : 0);
                b33Var.w = z;
                b33Var.L = sb6VarA;
                b33Var.W(202, 0, pf1.c, sb6VarA);
                v13Var.l(b33Var, Integer.valueOf((i2 >> 3) & 14));
                b33Var.q(false);
                b33Var.q(false);
                b33Var.w = hs3Var.b() != 0;
                b33Var.L = null;
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                    zb7VarU.d = new r(zz6VarArr, v13Var, i2, (byte) 7);
                    return;
                }
                return;
            }
            b33Var.l = b33Var.H.s() + b33Var.l;
            sb6VarA = sb6Var;
        }
        z = false;
        if (z) {
            b33Var.N(sb6VarA);
        }
        hs3Var.c(b33Var.w ? 1 : 0);
        b33Var.w = z;
        b33Var.L = sb6VarA;
        b33Var.W(202, 0, pf1.c, sb6VarA);
        v13Var.l(b33Var, Integer.valueOf((i2 >> 3) & 14));
        b33Var.q(false);
        b33Var.q(false);
        b33Var.w = hs3Var.b() != 0;
        b33Var.L = null;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0126 A[PHI: r6
      0x0126: PHI (r6v36 java.lang.String) = (r6v17 java.lang.String), (r6v37 java.lang.String) binds: [B:60:0x0135, B:53:0x0123] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        String str;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-766714969);
        int i3 = i2 | (b33Var2.i(wp7Var) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            String str2 = (String) wp7Var.d.get("id");
            String str3 = str2 == null ? "" : str2;
            bq bqVar = wp7Var.a;
            Context context = (Context) b33Var2.k(ch.b);
            Object objP = b33Var2.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = mj7.s0(b33Var2);
                b33Var2.k0(objP);
            }
            im1 im1Var = (im1) objP;
            zf2 zf2Var = wp7Var.g;
            String strConcat = "local_album:".concat(str3);
            boolean zI = b33Var2.i(bqVar) | b33Var2.g(str3);
            Object objP2 = b33Var2.P();
            if (zI || objP2 == obj) {
                objP2 = new hc(bqVar, str3, (byte) 3);
                b33Var2.k0(objP2);
            }
            zu4 zu4Var = (zu4) zf2Var.a((h13) objP2, strConcat);
            wb4 wb4Var = zu4Var.a;
            y67 y67Var = zu4Var.b;
            zq5 zq5VarM = m52.m(y67Var, y67Var.getValue(), b33Var2, 0, 0);
            y67 y67Var2 = zu4Var.c;
            zq5 zq5VarM2 = m52.m(y67Var2, y67Var2.getValue(), b33Var2, 0, 0);
            List list = (List) zq5VarM2.getValue();
            if (list == null) {
                list = ge2.X;
            }
            boolean zG = b33Var2.g(list);
            Object objP3 = b33Var2.P();
            Object obj2 = objP3;
            if (zG || objP3 == obj) {
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(n72.d0((xb8) it.next()));
                }
                b33Var2.k0(arrayList);
                obj2 = arrayList;
            }
            List list2 = (List) obj2;
            boolean zG2 = b33Var2.g(list);
            Object objP4 = b33Var2.P();
            Object obj3 = objP4;
            if (zG2 || objP4 == obj) {
                HashSet hashSet = new HashSet();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    hashSet.add(((xb8) it2.next()).a);
                }
                b33Var2.k0(hashSet);
                obj3 = hashSet;
            }
            HashSet hashSet2 = (HashSet) obj3;
            th6 th6Var = wp7Var.b;
            fc5 fc5VarC = th6Var.c();
            boolean z = (fc5VarC == null || (str = fc5VarC.a) == null || !hashSet2.contains(str)) ? false : true;
            dc dcVar = (dc) zq5VarM.getValue();
            if (dcVar == null || (str = dcVar.b) == null) {
                xb8 xb8Var = (xb8) i81.L0(list);
                String str4 = xb8Var != null ? xb8Var.f : null;
                String str5 = str4 == null ? "" : str4;
                Iterator it3 = list.iterator();
                long jIntValue = 0;
                while (it3.hasNext()) {
                    jIntValue += ((xb8) it3.next()).g != null ? r6.intValue() : 0;
                }
                mp2 mp2Var = l68.c;
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
                int iHashCode = Long.hashCode(b33Var2.U);
                sb6 sb6VarM = b33Var2.m();
                ll5 ll5VarB = bi1.B(b33Var2, mp2Var);
                ff1.l.getClass();
                b33Var2.e0();
                boolean z2 = b33Var2.T;
                List list3 = list;
                f13 f13Var = p74.W0;
                if (z2) {
                    b33Var2.l(f13Var);
                } else {
                    b33Var2.n0();
                }
                ne1 ne1Var = t.O0;
                nl8.B(b33Var2, ne1Var, ka1VarA);
                ne1 ne1Var2 = t.N0;
                nl8.B(b33Var2, ne1Var2, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var3 = t.P0;
                nl8.B(b33Var2, ne1Var3, numValueOf);
                nl8.y(b33Var2);
                ne1 ne1Var4 = t.M0;
                nl8.B(b33Var2, ne1Var4, ll5VarB);
                String str6 = str3;
                o42.t(null, wp7Var.f, null, null, b33Var2, 6, 12);
                b85 b85VarC = de0.c(t.j0, false);
                int iHashCode2 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM2 = b33Var2.m();
                ll5 ll5VarB2 = bi1.B(b33Var2, mp2Var);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(f13Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, b85VarC);
                nl8.B(b33Var2, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB2);
                x46 x46Var = wp7Var.h;
                boolean zG3 = b33Var2.g(zq5VarM) | b33Var2.i(list3) | b33Var2.g(str6);
                String str7 = str5;
                long j2 = jIntValue;
                boolean z3 = z;
                boolean zG4 = zG3 | b33Var2.g(str7) | b33Var2.f(j2) | b33Var2.h(z3) | b33Var2.i(th6Var) | b33Var2.i(context) | b33Var2.i(im1Var) | b33Var2.i(list2) | b33Var2.g(zq5VarM2);
                Object objP5 = b33Var2.P();
                if (zG4 || objP5 == obj) {
                    objP5 = new xq4(list3, str6, str7, j2, zq5VarM, z3, th6Var, context, im1Var, list2, zq5VarM2);
                    b33Var2.k0(objP5);
                }
                e32.b(mp2Var, wb4Var, x46Var, false, null, null, null, false, null, (h13) objP5, b33Var2, 6, 504);
                o42.i(wb4Var, 0.0f, 0.0f, b33Var2, 6, 6);
                b33Var = b33Var2;
                b33Var.q(true);
                b33Var.q(true);
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var, i2, (byte) 28);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0236 A[PHI: r1
      0x0236: PHI (r1v44 java.lang.String) = (r1v14 java.lang.String), (r1v45 java.lang.String) binds: [B:89:0x0244, B:82:0x0233] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(final wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        wp7 wp7Var2;
        pj8 pj8Var;
        Object obj;
        String str;
        im1 im1Var;
        zq5 zq5Var;
        List list;
        int i3;
        int i4;
        x46 x46Var;
        b33 b33Var2;
        String str2;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-2040595367);
        byte b2 = 4;
        int i5 = i2 | (b33Var3.i(wp7Var) ? 4 : 2);
        if (b33Var3.S(i5 & 1, (i5 & 3) != 2)) {
            String str3 = (String) wp7Var.d.get("id");
            String str4 = "";
            String str5 = str3 == null ? "" : str3;
            bq bqVar = wp7Var.a;
            final Context context = (Context) b33Var3.k(ch.b);
            Object objP = b33Var3.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = mj7.s0(b33Var3);
                b33Var3.k0(objP);
            }
            im1 im1Var2 = (im1) objP;
            zf2 zf2Var = wp7Var.g;
            String strConcat = "local_artist:".concat(str5);
            boolean zI = b33Var3.i(bqVar) | b33Var3.g(str5);
            Object objP2 = b33Var3.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new hc(bqVar, str5, b2);
                b33Var3.k0(objP2);
            }
            av4 av4Var = (av4) zf2Var.a((h13) objP2, strConcat);
            wb4 wb4Var = av4Var.a;
            y67 y67Var = av4Var.b;
            final zq5 zq5VarM = m52.m(y67Var, y67Var.getValue(), b33Var3, 0, 0);
            y67 y67Var2 = av4Var.c;
            zq5 zq5VarM2 = m52.m(y67Var2, y67Var2.getValue(), b33Var3, 0, 0);
            pj8 pj8VarO0 = o42.o0(bqVar, b33Var3);
            List list2 = (List) zq5VarM2.getValue();
            if (list2 == null) {
                list2 = ge2.X;
            }
            boolean zG = b33Var3.g(list2);
            Object objP3 = b33Var3.P();
            if (zG || objP3 == zh0Var) {
                ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(n72.d0((xb8) it.next()));
                    pj8VarO0 = pj8VarO0;
                }
                pj8Var = pj8VarO0;
                b33Var3.k0(arrayList);
                obj = arrayList;
            } else {
                pj8Var = pj8VarO0;
                obj = objP3;
            }
            final List list3 = (List) obj;
            boolean zG2 = b33Var3.g(list2);
            Object objP4 = b33Var3.P();
            Object obj2 = objP4;
            if (zG2 || objP4 == zh0Var) {
                HashSet hashSet = new HashSet();
                for (Iterator it2 = list2.iterator(); it2.hasNext(); it2 = it2) {
                    hashSet.add(((xb8) it2.next()).a);
                }
                b33Var3.k0(hashSet);
                obj2 = hashSet;
            }
            HashSet hashSet2 = (HashSet) obj2;
            boolean zG3 = b33Var3.g(list2);
            Object objP5 = b33Var3.P();
            if (zG3 || objP5 == zh0Var) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list2) {
                    String str6 = str4;
                    im1 im1Var3 = im1Var2;
                    if (((xb8) obj3).e != null) {
                        arrayList2.add(obj3);
                    }
                    str4 = str6;
                    im1Var2 = im1Var3;
                }
                str = str4;
                im1Var = im1Var2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayList2.size();
                zq5Var = zq5VarM2;
                int i6 = 0;
                while (i6 < size) {
                    int i7 = size;
                    Object obj4 = arrayList2.get(i6);
                    int i8 = i6 + 1;
                    ArrayList arrayList3 = arrayList2;
                    String str7 = ((xb8) obj4).e;
                    str7.getClass();
                    Object obj5 = linkedHashMap.get(str7);
                    if (obj5 == null) {
                        i4 = i8;
                        ArrayList arrayList4 = new ArrayList();
                        linkedHashMap.put(str7, arrayList4);
                        obj5 = arrayList4;
                    } else {
                        i4 = i8;
                    }
                    ((List) obj5).add(obj4);
                    size = i7;
                    arrayList2 = arrayList3;
                    i6 = i4;
                }
                ArrayList arrayList5 = new ArrayList(linkedHashMap.size());
                Iterator it3 = linkedHashMap.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    String str8 = (String) entry.getKey();
                    List list4 = (List) entry.getValue();
                    Iterator it4 = it3;
                    String str9 = ((xb8) i81.J0(list4)).f;
                    if (str9 == null) {
                        str9 = str;
                    }
                    arrayList5.add(new od(list4.size(), str8, str9, ((xb8) i81.J0(list4)).h));
                    it3 = it4;
                    i5 = i5;
                    list2 = list2;
                }
                list = list2;
                i3 = i5;
                objP5 = i81.k1(arrayList5, new dd1(new o84((byte) 13), (byte) 2));
                b33Var3.k0(objP5);
            } else {
                str = "";
                im1Var = im1Var2;
                zq5Var = zq5VarM2;
                list = list2;
                i3 = i5;
            }
            final List list5 = (List) objP5;
            final th6 th6Var = wp7Var.b;
            fc5 fc5VarC = th6Var.c();
            boolean z = (fc5VarC == null || (str2 = fc5VarC.a) == null || !hashSet2.contains(str2)) ? false : true;
            bu buVar = (bu) zq5VarM.getValue();
            if (buVar == null || (str = buVar.b) == null) {
                xb8 xb8Var = (xb8) i81.L0(list);
                String str10 = xb8Var != null ? xb8Var.c : null;
                String str11 = str10 == null ? str : str10;
                mp2 mp2Var = l68.c;
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, 0);
                final String str12 = str11;
                int iHashCode = Long.hashCode(b33Var3.U);
                sb6 sb6VarM = b33Var3.m();
                ll5 ll5VarB = bi1.B(b33Var3, mp2Var);
                ff1.l.getClass();
                b33Var3.e0();
                boolean z2 = b33Var3.T;
                final boolean z3 = z;
                do3 do3Var = p74.W0;
                if (z2) {
                    b33Var3.l(do3Var);
                } else {
                    b33Var3.n0();
                }
                ne1 ne1Var = t.O0;
                nl8.B(b33Var3, ne1Var, ka1VarA);
                ne1 ne1Var2 = t.N0;
                nl8.B(b33Var3, ne1Var2, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var3 = t.P0;
                nl8.B(b33Var3, ne1Var3, numValueOf);
                nl8.y(b33Var3);
                ne1 ne1Var4 = t.M0;
                nl8.B(b33Var3, ne1Var4, ll5VarB);
                final im1 im1Var4 = im1Var;
                final List list6 = list;
                o42.t(null, wp7Var.f, null, null, b33Var3, 6, 12);
                b85 b85VarC = de0.c(t.j0, false);
                int iHashCode2 = Long.hashCode(b33Var3.U);
                sb6 sb6VarM2 = b33Var3.m();
                ll5 ll5VarB2 = bi1.B(b33Var3, mp2Var);
                b33Var3.e0();
                if (b33Var3.T) {
                    b33Var3.l(do3Var);
                } else {
                    b33Var3.n0();
                }
                nl8.B(b33Var3, ne1Var, b85VarC);
                nl8.B(b33Var3, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
                nl8.B(b33Var3, ne1Var4, ll5VarB2);
                x46 x46Var2 = wp7Var.h;
                final zq5 zq5Var2 = zq5Var;
                boolean zG4 = b33Var3.g(zq5VarM) | b33Var3.g(str5) | b33Var3.g(str12) | b33Var3.i(list6) | b33Var3.h(z3) | b33Var3.i(th6Var) | b33Var3.i(context) | b33Var3.i(im1Var4) | b33Var3.i(list3) | b33Var3.i(list5) | ((i3 & 14) == 4 || b33Var3.i(wp7Var)) | b33Var3.g(zq5Var2) | b33Var3.g(pj8Var);
                Object objP6 = b33Var3.P();
                if (zG4 || objP6 == zh0Var) {
                    final String str13 = str5;
                    x46Var = x46Var2;
                    b33Var2 = b33Var3;
                    final pj8 pj8Var2 = pj8Var;
                    objP6 = new h13() { // from class: sv4
                        @Override // defpackage.h13
                        public final Object b(Object obj6) {
                            lb4 lb4Var = (lb4) obj6;
                            lb4Var.getClass();
                            String str14 = str13;
                            String str15 = str12;
                            List list7 = list6;
                            lb4.b0(lb4Var, "header", new ce1(1114025322, true, new la4((Object) str14, (Object) str15, (Object) list7, (Object) zq5VarM, (byte) 19)), 2);
                            boolean z4 = z3;
                            th6 th6Var2 = th6Var;
                            Context context2 = context;
                            im1 im1Var5 = im1Var4;
                            List list8 = list3;
                            lb4.b0(lb4Var, "buttons", new ce1(-837755423, true, new pv4(z4, th6Var2, list7, context2, im1Var5, list8, str15, (byte) 0)), 2);
                            List list9 = list5;
                            if (!list9.isEmpty()) {
                                lb4.b0(lb4Var, "albums_title", y06.c, 2);
                                lb4.b0(lb4Var, "albums", new ce1(1031682748, true, new fe3(wp7Var, list9)), 2);
                            }
                            if (!list7.isEmpty()) {
                                lb4.b0(lb4Var, "songs_title", y06.d, 2);
                            }
                            if (((List) zq5Var2.getValue()) != null && list7.isEmpty()) {
                                lb4.b0(lb4Var, "empty", y06.e, 2);
                            }
                            o84 o84Var = new o84((byte) 11);
                            lb4Var.c0(list7.size(), new yf4(o84Var, list7, (byte) 12), new r29(list7, (byte) 1), new ce1(2039820996, true, new wf4(list7, th6Var2, context2, im1Var5, list8, str15, pj8Var2, (byte) 1)));
                            return dj9.a;
                        }
                    };
                    wp7Var2 = wp7Var;
                    b33Var2.k0(objP6);
                } else {
                    wp7Var2 = wp7Var;
                    x46Var = x46Var2;
                    b33Var2 = b33Var3;
                }
                b33 b33Var4 = b33Var2;
                e32.b(mp2Var, wb4Var, x46Var, false, null, null, null, false, null, (h13) objP6, b33Var4, 6, 504);
                o42.i(wb4Var, 0.0f, 0.0f, b33Var4, 6, 6);
                b33Var = b33Var4;
                b33Var.q(true);
                b33Var.q(true);
            }
        } else {
            b33Var = b33Var3;
            wp7Var2 = wp7Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var2, i2, (byte) 29);
        }
    }

    public static final void h(String str, String str2, boolean z, String str3, List list, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1561517760);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.g(str2) ? 32 : 16) | (b33Var.g(str3) ? 2048 : 1024) | (b33Var.g(list) ? 16384 : 8192);
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 8.0f, 0.0f, 4.0f, 5);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            o42.g(str, l68.m(il5Var, 200.0f), hk7.b(16.0f), str2, z, b33Var, (i3 & 14) | 48 | ((i3 << 6) & 7168) | 24576, 0);
            il5 il5Var2 = il5Var;
            z69.b(str3, rr5.j0(il5Var, 24.0f, 16.0f, 24.0f, 0.0f, 8), ((k76) b33Var.k(i89.a)).e, 0L, null, 0L, new k39(3), 0L, 2, false, 3, 0, ((dh9) b33Var.k(i89.b)).a, b33Var, (i3 >> 9) & 14, 24960, 109560);
            b33Var = b33Var;
            b33Var.b0(898401617);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!rp8.e0((String) obj)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                il5 il5Var3 = il5Var2;
                b33 b33Var2 = b33Var;
                il5Var2 = il5Var3;
                z69.b((String) arrayList.get(i4), rr5.g0(il5Var3, 24.0f, 2.0f), ((k76) b33Var.k(i89.a)).f, 0L, null, 0L, new k39(3), 0L, 2, false, 2, 0, ((dh9) b33Var.k(i89.b)).d, b33Var2, 48, 24960, 109560);
                b33Var = b33Var2;
                i4++;
                size = size;
                arrayList = arrayList;
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new b60((Object) str, (Object) str2, z, (Object) str3, (Object) list, i2, (byte) 5);
        }
    }

    public static final void i(String str, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1306583745);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.i0(il5.b, 16.0f, 18.0f, 16.0f, 6.0f), ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).b, b33Var, i3 & 14, 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 16, i2, str);
        }
    }

    public static ll5 j(int i2) {
        int i3 = (i2 & 1) != 0 ? 3 : 1;
        int i4 = (i2 & 8) != 0 ? 1200 : 3000;
        w65 w65Var = y06.q;
        if ((i2 & 32) != 0) {
            float f2 = y06.r;
        }
        return new u65(i3, i4, w65Var, 30.0f);
    }

    public static final boolean k(Map map, String str, boolean z) {
        Object obj = map.get(str);
        if (obj instanceof Long) {
            if (!obj.equals(0L)) {
                return true;
            }
        } else if (obj instanceof Integer) {
            if (!obj.equals(0)) {
                return true;
            }
        } else {
            if (!(obj instanceof Double)) {
                if (obj instanceof String) {
                    String lowerCase = rp8.D0((String) obj).toString().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    int iHashCode = lowerCase.hashCode();
                    if (iHashCode != 48) {
                        if (iHashCode != 49) {
                            if (iHashCode != 3569038) {
                                if (iHashCode == 97196323 && lowerCase.equals("false")) {
                                }
                            } else if (lowerCase.equals("true")) {
                                return true;
                            }
                        } else if (lowerCase.equals("1")) {
                            return true;
                        }
                    } else if (!lowerCase.equals("0")) {
                    }
                }
                return z;
            }
            if (((Double) obj).doubleValue() != 0.0d) {
                return true;
            }
        }
        return false;
    }

    public static final boolean l(ArrayList arrayList) {
        List list;
        long j2;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = ge2.X;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int size = arrayList.size() - 1;
                int i2 = 0;
                while (i2 < size) {
                    i2++;
                    Object obj2 = arrayList.get(i2);
                    qw7 qw7Var = (qw7) obj2;
                    qw7 qw7Var2 = (qw7) obj;
                    float fAbs = Math.abs(Float.intBitsToFloat((int) (qw7Var2.g().c() >> 32)) - Float.intBitsToFloat((int) (qw7Var.g().c() >> 32)));
                    float fAbs2 = Math.abs(Float.intBitsToFloat((int) (qw7Var2.g().c() & 4294967295L)) - Float.intBitsToFloat((int) (qw7Var.g().c() & 4294967295L)));
                    arrayList2.add(new dy5((Float.floatToRawIntBits(fAbs) << 32) | (Float.floatToRawIntBits(fAbs2) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j2 = ((dy5) i81.J0(list)).a;
            } else {
                if (list.isEmpty()) {
                    sk4.c("Empty collection can't be reduced.");
                }
                Object objJ0 = i81.J0(list);
                int size2 = list.size() - 1;
                if (1 <= size2) {
                    int i3 = 1;
                    while (true) {
                        objJ0 = new dy5(dy5.f(((dy5) objJ0).a, ((dy5) list.get(i3)).a));
                        if (i3 == size2) {
                            break;
                        }
                        i3++;
                    }
                }
                j2 = ((dy5) objJ0).a;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j2)) >= Float.intBitsToFloat((int) (j2 >> 32))) {
                return false;
            }
        }
        return true;
    }

    public static int m(Context context, String str) {
        return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : new xw5(context).b.areNotificationsEnabled() ? 0 : -1;
    }

    public static final Object n(me8 me8Var, int i2) {
        Object obj;
        me8Var.getClass();
        int iX = l80.x(me8Var.Z, i2, me8Var.X);
        if (iX < 0 || (obj = me8Var.Y[iX]) == q) {
            return null;
        }
        return obj;
    }

    public static final i30 o(CaptureRequest.Key key) {
        key.getClass();
        return new i30(u06.m("camera2.captureRequest.option.", key.getName()), Object.class, key);
    }

    public static final int p(int i2, ax2 ax2Var) {
        boolean z = ax2Var.compareTo(ax2.h0) >= 0;
        boolean z2 = i2 == 1;
        if (z2 && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return z2 ? 2 : 0;
    }

    public static final hl3 q() {
        hl3 hl3Var = v;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Cast", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(21.0f, 3.0f, 3.0f, 3.0f);
        w86VarG.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarG.n(2.0f);
        w86VarG.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarG.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86VarG.h(3.0f, 6.0f);
        w86VarG.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarG.g(16.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarG.n(12.0f);
        w86VarG.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86VarG.g(-5.0f);
        w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarG.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarG.g(6.0f);
        w86VarG.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarG.h(23.0f, 5.0f);
        w86VarG.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarG.c();
        w86VarG.j(2.14f, 14.09f);
        w86VarG.e(-0.6f, -0.1f, -1.14f, 0.39f, -1.14f, 1.0f);
        w86VarG.e(0.0f, 0.49f, 0.36f, 0.9f, 0.85f, 0.98f);
        w86VarG.e(2.08f, 0.36f, 3.72f, 2.0f, 4.08f, 4.08f);
        w86VarG.e(0.08f, 0.49f, 0.49f, 0.85f, 0.98f, 0.85f);
        w86VarG.e(0.61f, 0.0f, 1.09f, -0.54f, 1.0f, -1.14f);
        w86VarG.e(-0.48f, -2.96f, -2.82f, -5.29f, -5.77f, -5.77f);
        w86VarG.c();
        w86VarG.j(1.0f, 18.0f);
        w86VarG.n(3.0f);
        w86VarG.g(3.0f);
        w86VarG.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        w86VarG.c();
        w86VarG.j(2.1f, 10.05f);
        w86VarG.e(-0.59f, -0.05f, -1.1f, 0.41f, -1.1f, 1.0f);
        w86VarG.e(0.0f, 0.51f, 0.38f, 0.94f, 0.88f, 0.99f);
        w86VarG.e(4.27f, 0.41f, 7.67f, 3.81f, 8.08f, 8.08f);
        w86VarG.e(0.05f, 0.5f, 0.48f, 0.87f, 0.99f, 0.87f);
        w86VarG.e(0.6f, 0.0f, 1.06f, -0.52f, 1.0f, -1.11f);
        w86VarG.e(-0.53f, -5.19f, -4.66f, -9.31f, -9.85f, -9.83f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        v = hl3VarD;
        return hl3VarD;
    }

    public static final int r(tx7 tx7Var, u24 u24Var, String str) {
        tx7Var.getClass();
        str.getClass();
        z(u24Var, tx7Var);
        int iD = tx7Var.d(str);
        if (iD != -3 || !u24Var.a.h) {
            return iD;
        }
        k12 k12Var = u24Var.c;
        by1 by1Var = new by1(tx7Var, u24Var, (byte) 27);
        ConcurrentHashMap concurrentHashMap = k12Var.a;
        Map map = (Map) concurrentHashMap.get(tx7Var);
        ww1 ww1Var = l;
        Object obj = map != null ? map.get(ww1Var) : null;
        Object objA = obj != null ? obj : null;
        if (objA == null) {
            objA = by1Var.a();
            Object concurrentHashMap2 = concurrentHashMap.get(tx7Var);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(tx7Var, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(ww1Var, objA);
        }
        Integer num = (Integer) ((Map) objA).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int s(tx7 tx7Var, u24 u24Var, String str, String str2) {
        tx7Var.getClass();
        str.getClass();
        int iR = r(tx7Var, u24Var, str);
        if (iR != -3) {
            return iR;
        }
        throw new yx7(tx7Var.a() + " does not contain element with name '" + str + '\'' + str2);
    }

    public static Executor t(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? tj1.e(context) : new lj2(new Handler(context.getMainLooper()), (byte) 0);
    }

    public static final void u(zl1 zl1Var, Throwable th) {
        Throwable runtimeException;
        Iterator it = dm1.a.iterator();
        while (it.hasNext()) {
            try {
                ((cm1) it.next()).w(zl1Var, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    x32.e(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                try {
                    threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
                } catch (Throwable unused) {
                }
            }
        }
        try {
            x32.e(th, new b22(zl1Var));
        } catch (Throwable unused2) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
        } catch (Throwable unused3) {
        }
    }

    public static final boolean v(u24 u24Var, tx7 tx7Var) {
        tx7Var.getClass();
        if (u24Var.a.b) {
            return true;
        }
        List annotations = tx7Var.getAnnotations();
        if (annotations != null && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof o34) {
                return true;
            }
        }
        return false;
    }

    public static final int w(qt qtVar, Object obj, int i2) {
        int i3 = qtVar.Z;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iX = l80.x(i3, i2, qtVar.X);
            if (iX < 0 || tt3.o0(obj, qtVar.Y[iX])) {
                return iX;
            }
            int i4 = iX + 1;
            while (i4 < i3 && qtVar.X[i4] == i2) {
                if (tt3.o0(obj, qtVar.Y[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iX - 1; i5 >= 0 && qtVar.X[i5] == i2; i5--) {
                if (tt3.o0(obj, qtVar.Y[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            qi0.i();
            return 0;
        }
    }

    public static String x(Context context, long j2) {
        context.getClass();
        long j3 = j2 / 1000;
        if (j3 < 0) {
            j3 = 0;
        }
        long j4 = j3 / 3600;
        long j5 = (j3 % 3600) / 60;
        if (j4 > 0) {
            String string = context.getString(R.string.you_time_h_m, Integer.valueOf((int) j4), Integer.valueOf((int) j5));
            string.getClass();
            return string;
        }
        if (j5 > 0) {
            String string2 = context.getString(R.string.you_time_m, Integer.valueOf((int) j5));
            string2.getClass();
            return string2;
        }
        String string3 = context.getString(R.string.you_time_s, Integer.valueOf((int) j3));
        string3.getClass();
        return string3;
    }

    public static final Long y(String str, Map map) {
        map.getClass();
        Object obj = map.get(str);
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof Double) {
            return Long.valueOf((long) ((Number) obj).doubleValue());
        }
        if (obj instanceof Float) {
            return Long.valueOf((long) ((Number) obj).floatValue());
        }
        if (!(obj instanceof String)) {
            return null;
        }
        String str2 = (String) obj;
        Long lQ = zp8.Q(rp8.D0(str2).toString());
        if (lQ != null) {
            return lQ;
        }
        Double D = yp8.D(rp8.D0(str2).toString());
        if (D != null) {
            return Long.valueOf((long) D.doubleValue());
        }
        return null;
    }

    public static final void z(u24 u24Var, tx7 tx7Var) {
        tx7Var.getClass();
        tt3.o0(tx7Var.e(), cq8.i);
    }
}
