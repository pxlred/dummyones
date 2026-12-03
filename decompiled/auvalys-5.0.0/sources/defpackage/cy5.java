package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.util.Log;
import java.io.File;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cy5 {
    public static final cy5 a = new cy5();
    public static final or5 b = new or5();
    public static volatile sy5 c;

    public static File b(Context context) {
        context.getClass();
        return new File(context.getFilesDir(), "covers_offline");
    }

    public static File c(Context context, String str) {
        context.getClass();
        str.getClass();
        if (!zp8.N(str, "http", false)) {
            return null;
        }
        File file = new File(b(context), d(e(str)));
        if (!file.isFile() || file.length() <= 0) {
            return null;
        }
        return file;
    }

    public static String d(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        byte[] bytes = str.getBytes(cx0.a);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return rt.R0(bArrDigest, "", new lj5((byte) 24), 30);
    }

    public static String e(String str) {
        Character chY;
        str.getClass();
        if (!rp8.R(str, "googleusercontent.com", false) && !rp8.R(str, "ggpht.com", false)) {
            return rp8.R(str, "ytimg.com", false) ? rp8.w0(str, '?') : str;
        }
        int iG0 = rp8.g0(str, '=', 0, 6);
        if (iG0 <= 0) {
            return str;
        }
        String strSubstring = str.substring(iG0 + 1);
        return (strSubstring.length() <= 0 || !rp8.S("wsh", strSubstring.charAt(0)) || (chY = rp8.Y(1, strSubstring)) == null || !Character.isDigit(chY.charValue())) ? str : str.substring(0, iG0);
    }

    public static Object f(Context context, bq bqVar, String str, fk1 fk1Var) {
        if (str == null || !zp8.N(str, "http", false)) {
            return Boolean.FALSE;
        }
        if (c(context, str) != null) {
            return Boolean.TRUE;
        }
        px1 px1Var = w32.a;
        return rr5.x0(mw1.Z, new x62(str, context, bqVar, (ek1) null), fk1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[PHI: r1 r12 r13 r14
      PHI (r1v24 android.content.Context) = (r1v20 android.content.Context), (r1v23 android.content.Context), (r1v25 android.content.Context) binds: [B:84:0x01da, B:108:0x024b, B:13:0x0034] A[DONT_GENERATE, DONT_INLINE]
      PHI (r12v25 java.util.Iterator) = (r12v19 java.util.Iterator), (r12v24 java.util.Iterator), (r12v26 java.util.Iterator) binds: [B:84:0x01da, B:108:0x024b, B:13:0x0034] A[DONT_GENERATE, DONT_INLINE]
      PHI (r13v19 cy5) = (r13v15 cy5), (r13v18 cy5), (r13v21 cy5) binds: [B:84:0x01da, B:108:0x024b, B:13:0x0034] A[DONT_GENERATE, DONT_INLINE]
      PHI (r14v15 bq) = (r14v11 bq), (r14v14 bq), (r14v16 bq) binds: [B:84:0x01da, B:108:0x024b, B:13:0x0034] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c4 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:13:0x0034, B:85:0x01e1, B:87:0x01e7, B:89:0x01f8, B:92:0x0202, B:95:0x020d, B:98:0x0216, B:101:0x021d, B:104:0x0224, B:107:0x0238, B:18:0x0044, B:21:0x0055, B:78:0x01c0, B:79:0x01c6, B:81:0x01cc, B:83:0x01d6, B:84:0x01da, B:24:0x0064, B:68:0x018c, B:70:0x0190, B:72:0x0194, B:62:0x0160, B:64:0x0166, B:74:0x019a, B:27:0x0071, B:49:0x0118, B:50:0x011e, B:52:0x0124, B:54:0x012e, B:55:0x0132, B:56:0x013b, B:58:0x0141, B:60:0x014b, B:61:0x014f, B:30:0x007e, B:36:0x00b3, B:37:0x00be, B:39:0x00c4, B:41:0x00d5, B:42:0x00d9, B:44:0x00eb, B:45:0x00f9, B:33:0x008a), top: B:116:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00eb A[Catch: all -> 0x0039, LOOP:5: B:43:0x00e9->B:44:0x00eb, LOOP_END, TryCatch #0 {all -> 0x0039, blocks: (B:13:0x0034, B:85:0x01e1, B:87:0x01e7, B:89:0x01f8, B:92:0x0202, B:95:0x020d, B:98:0x0216, B:101:0x021d, B:104:0x0224, B:107:0x0238, B:18:0x0044, B:21:0x0055, B:78:0x01c0, B:79:0x01c6, B:81:0x01cc, B:83:0x01d6, B:84:0x01da, B:24:0x0064, B:68:0x018c, B:70:0x0190, B:72:0x0194, B:62:0x0160, B:64:0x0166, B:74:0x019a, B:27:0x0071, B:49:0x0118, B:50:0x011e, B:52:0x0124, B:54:0x012e, B:55:0x0132, B:56:0x013b, B:58:0x0141, B:60:0x014b, B:61:0x014f, B:30:0x007e, B:36:0x00b3, B:37:0x00be, B:39:0x00c4, B:41:0x00d5, B:42:0x00d9, B:44:0x00eb, B:45:0x00f9, B:33:0x008a), top: B:116:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0124 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:13:0x0034, B:85:0x01e1, B:87:0x01e7, B:89:0x01f8, B:92:0x0202, B:95:0x020d, B:98:0x0216, B:101:0x021d, B:104:0x0224, B:107:0x0238, B:18:0x0044, B:21:0x0055, B:78:0x01c0, B:79:0x01c6, B:81:0x01cc, B:83:0x01d6, B:84:0x01da, B:24:0x0064, B:68:0x018c, B:70:0x0190, B:72:0x0194, B:62:0x0160, B:64:0x0166, B:74:0x019a, B:27:0x0071, B:49:0x0118, B:50:0x011e, B:52:0x0124, B:54:0x012e, B:55:0x0132, B:56:0x013b, B:58:0x0141, B:60:0x014b, B:61:0x014f, B:30:0x007e, B:36:0x00b3, B:37:0x00be, B:39:0x00c4, B:41:0x00d5, B:42:0x00d9, B:44:0x00eb, B:45:0x00f9, B:33:0x008a), top: B:116:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0141 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:13:0x0034, B:85:0x01e1, B:87:0x01e7, B:89:0x01f8, B:92:0x0202, B:95:0x020d, B:98:0x0216, B:101:0x021d, B:104:0x0224, B:107:0x0238, B:18:0x0044, B:21:0x0055, B:78:0x01c0, B:79:0x01c6, B:81:0x01cc, B:83:0x01d6, B:84:0x01da, B:24:0x0064, B:68:0x018c, B:70:0x0190, B:72:0x0194, B:62:0x0160, B:64:0x0166, B:74:0x019a, B:27:0x0071, B:49:0x0118, B:50:0x011e, B:52:0x0124, B:54:0x012e, B:55:0x0132, B:56:0x013b, B:58:0x0141, B:60:0x014b, B:61:0x014f, B:30:0x007e, B:36:0x00b3, B:37:0x00be, B:39:0x00c4, B:41:0x00d5, B:42:0x00d9, B:44:0x00eb, B:45:0x00f9, B:33:0x008a), top: B:116:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0166 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:13:0x0034, B:85:0x01e1, B:87:0x01e7, B:89:0x01f8, B:92:0x0202, B:95:0x020d, B:98:0x0216, B:101:0x021d, B:104:0x0224, B:107:0x0238, B:18:0x0044, B:21:0x0055, B:78:0x01c0, B:79:0x01c6, B:81:0x01cc, B:83:0x01d6, B:84:0x01da, B:24:0x0064, B:68:0x018c, B:70:0x0190, B:72:0x0194, B:62:0x0160, B:64:0x0166, B:74:0x019a, B:27:0x0071, B:49:0x0118, B:50:0x011e, B:52:0x0124, B:54:0x012e, B:55:0x0132, B:56:0x013b, B:58:0x0141, B:60:0x014b, B:61:0x014f, B:30:0x007e, B:36:0x00b3, B:37:0x00be, B:39:0x00c4, B:41:0x00d5, B:42:0x00d9, B:44:0x00eb, B:45:0x00f9, B:33:0x008a), top: B:116:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019a A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:13:0x0034, B:85:0x01e1, B:87:0x01e7, B:89:0x01f8, B:92:0x0202, B:95:0x020d, B:98:0x0216, B:101:0x021d, B:104:0x0224, B:107:0x0238, B:18:0x0044, B:21:0x0055, B:78:0x01c0, B:79:0x01c6, B:81:0x01cc, B:83:0x01d6, B:84:0x01da, B:24:0x0064, B:68:0x018c, B:70:0x0190, B:72:0x0194, B:62:0x0160, B:64:0x0166, B:74:0x019a, B:27:0x0071, B:49:0x0118, B:50:0x011e, B:52:0x0124, B:54:0x012e, B:55:0x0132, B:56:0x013b, B:58:0x0141, B:60:0x014b, B:61:0x014f, B:30:0x007e, B:36:0x00b3, B:37:0x00be, B:39:0x00c4, B:41:0x00d5, B:42:0x00d9, B:44:0x00eb, B:45:0x00f9, B:33:0x008a), top: B:116:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cc A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:13:0x0034, B:85:0x01e1, B:87:0x01e7, B:89:0x01f8, B:92:0x0202, B:95:0x020d, B:98:0x0216, B:101:0x021d, B:104:0x0224, B:107:0x0238, B:18:0x0044, B:21:0x0055, B:78:0x01c0, B:79:0x01c6, B:81:0x01cc, B:83:0x01d6, B:84:0x01da, B:24:0x0064, B:68:0x018c, B:70:0x0190, B:72:0x0194, B:62:0x0160, B:64:0x0166, B:74:0x019a, B:27:0x0071, B:49:0x0118, B:50:0x011e, B:52:0x0124, B:54:0x012e, B:55:0x0132, B:56:0x013b, B:58:0x0141, B:60:0x014b, B:61:0x014f, B:30:0x007e, B:36:0x00b3, B:37:0x00be, B:39:0x00c4, B:41:0x00d5, B:42:0x00d9, B:44:0x00eb, B:45:0x00f9, B:33:0x008a), top: B:116:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e7 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:13:0x0034, B:85:0x01e1, B:87:0x01e7, B:89:0x01f8, B:92:0x0202, B:95:0x020d, B:98:0x0216, B:101:0x021d, B:104:0x0224, B:107:0x0238, B:18:0x0044, B:21:0x0055, B:78:0x01c0, B:79:0x01c6, B:81:0x01cc, B:83:0x01d6, B:84:0x01da, B:24:0x0064, B:68:0x018c, B:70:0x0190, B:72:0x0194, B:62:0x0160, B:64:0x0166, B:74:0x019a, B:27:0x0071, B:49:0x0118, B:50:0x011e, B:52:0x0124, B:54:0x012e, B:55:0x0132, B:56:0x013b, B:58:0x0141, B:60:0x014b, B:61:0x014f, B:30:0x007e, B:36:0x00b3, B:37:0x00be, B:39:0x00c4, B:41:0x00d5, B:42:0x00d9, B:44:0x00eb, B:45:0x00f9, B:33:0x008a), top: B:116:0x0023 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x024b -> B:85:0x01e1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0188 -> B:68:0x018c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, bq bqVar, fk1 fk1Var) {
        ay5 ay5Var;
        Object tg7Var;
        Throwable thA;
        LinkedHashSet linkedHashSet;
        Object objV;
        int size;
        int i;
        Serializable serializableP;
        cy5 cy5Var;
        LinkedHashSet linkedHashSet2;
        Context context2;
        Iterator it;
        Iterator it2;
        LinkedHashSet linkedHashSet3;
        Iterator it3;
        bq bqVar2;
        cy5 cy5Var2;
        LinkedHashSet linkedHashSet4;
        cy5 cy5Var3;
        bq bqVar3;
        bq bqVar4;
        Context context3;
        dc dcVar;
        String str;
        Iterator it4;
        Iterator it5;
        if (fk1Var instanceof ay5) {
            ay5Var = (ay5) fk1Var;
            int i2 = ay5Var.o0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ay5Var.o0 = i2 - Integer.MIN_VALUE;
            } else {
                ay5Var = new ay5(this, fk1Var);
            }
        }
        Object obj = ay5Var.m0;
        int i3 = ay5Var.o0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        switch (i3) {
            case 0:
                x32.R(obj);
                linkedHashSet = new LinkedHashSet();
                l52 l52VarP = bqVar.a().p();
                ay5Var.h0 = context;
                ay5Var.i0 = bqVar;
                ay5Var.j0 = this;
                ay5Var.k0 = linkedHashSet;
                ay5Var.o0 = 1;
                objV = sd0.V(ay5Var, new o22((byte) 13), l52VarP.a, true, false);
                if (objV != jm1Var) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : (Iterable) objV) {
                        if (tt3.o0(((m62) obj2).b, "DONE")) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                    size = arrayList.size();
                    i = 0;
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        arrayList2.add(((m62) obj3).a);
                    }
                    w50 w50Var = new w50(bqVar, ek1Var, (byte) 2);
                    ay5Var.h0 = context;
                    ay5Var.i0 = bqVar;
                    ay5Var.j0 = this;
                    ay5Var.k0 = linkedHashSet;
                    ay5Var.o0 = 2;
                    serializableP = n72.p(arrayList2, 500, w50Var, ay5Var);
                    if (serializableP == jm1Var) {
                        Context context4 = context;
                        cy5Var = this;
                        linkedHashSet2 = linkedHashSet;
                        obj = serializableP;
                        context2 = context4;
                        List list = (List) obj;
                        it = list.iterator();
                        while (it.hasNext()) {
                            String str2 = ((xb8) it.next()).h;
                            if (str2 != null) {
                                linkedHashSet2.add(str2);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            String str3 = ((xb8) it2.next()).e;
                            if (str3 != null) {
                                arrayList3.add(str3);
                            }
                        }
                        cy5 cy5Var4 = cy5Var;
                        linkedHashSet3 = linkedHashSet2;
                        it3 = i81.s1(i81.w1(arrayList3)).iterator();
                        bqVar2 = bqVar;
                        cy5Var2 = cy5Var4;
                        if (!it3.hasNext()) {
                            String str4 = (String) it3.next();
                            cc ccVarM = bqVar2.a().m();
                            ay5Var.h0 = context2;
                            ay5Var.i0 = bqVar2;
                            ay5Var.j0 = cy5Var2;
                            ay5Var.k0 = linkedHashSet3;
                            ay5Var.l0 = it3;
                            ay5Var.o0 = 3;
                            Object objA = ccVarM.a(str4, ay5Var);
                            if (objA != jm1Var) {
                                Context context5 = context2;
                                bqVar4 = bqVar2;
                                obj = objA;
                                context3 = context5;
                                dcVar = (dc) obj;
                                if (dcVar != null && (str = dcVar.f) != null) {
                                    linkedHashSet3.add(str);
                                }
                                bqVar2 = bqVar4;
                                context2 = context3;
                                if (!it3.hasNext()) {
                                    lt2 lt2VarE = bqVar2.a().A().e();
                                    ay5Var.h0 = context2;
                                    ay5Var.i0 = bqVar2;
                                    ay5Var.j0 = cy5Var2;
                                    ay5Var.k0 = linkedHashSet3;
                                    ay5Var.l0 = null;
                                    ay5Var.o0 = 4;
                                    Object objU = y12.U(lt2VarE, ay5Var);
                                    if (objU != jm1Var) {
                                        bq bqVar5 = bqVar2;
                                        obj = objU;
                                        linkedHashSet4 = linkedHashSet3;
                                        cy5Var3 = cy5Var2;
                                        bqVar3 = bqVar5;
                                        it4 = ((List) obj).iterator();
                                        while (it4.hasNext()) {
                                            String str5 = ((xb8) it4.next()).h;
                                            if (str5 != null) {
                                                linkedHashSet4.add(str5);
                                            }
                                        }
                                        it5 = linkedHashSet4.iterator();
                                        it5.getClass();
                                        while (it5.hasNext()) {
                                            Object next = it5.next();
                                            next.getClass();
                                            String str6 = (String) next;
                                            if (zp8.N(str6, "http", false)) {
                                                cy5Var3.getClass();
                                                if (c(context2, str6) == null) {
                                                    ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService(ConnectivityManager.class);
                                                    if (connectivityManager != null) {
                                                        l62 l62Var = l62.a;
                                                        if (l62.l(context2) && !connectivityManager.isActiveNetworkMetered() && connectivityManager.getRestrictBackgroundStatus() != 3) {
                                                            ay5Var.h0 = context2;
                                                            ay5Var.i0 = bqVar3;
                                                            ay5Var.j0 = cy5Var3;
                                                            ay5Var.k0 = null;
                                                            ay5Var.l0 = it5;
                                                            ay5Var.o0 = 5;
                                                            if (f(context2, bqVar3, str6, ay5Var) != jm1Var) {
                                                                ay5Var.h0 = context2;
                                                                ay5Var.i0 = bqVar3;
                                                                ay5Var.j0 = cy5Var3;
                                                                ay5Var.k0 = null;
                                                                ay5Var.l0 = it5;
                                                                ay5Var.o0 = 6;
                                                                if (s38.z0(120L, ay5Var) != jm1Var) {
                                                                    while (it5.hasNext()) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    return dj9Var;
                                                }
                                            }
                                        }
                                        tg7Var = dj9Var;
                                        thA = ug7.a(tg7Var);
                                        if (thA != null) {
                                            Log.w("AuvalysCovers", "background cover pass stopped", thA);
                                        }
                                        return dj9Var;
                                    }
                                }
                            }
                        }
                    }
                }
                return jm1Var;
            case 1:
                LinkedHashSet linkedHashSet5 = ay5Var.k0;
                cy5 cy5Var5 = ay5Var.j0;
                bqVar = ay5Var.i0;
                Context context6 = ay5Var.h0;
                x32.R(obj);
                linkedHashSet = linkedHashSet5;
                this = cy5Var5;
                context = context6;
                objV = obj;
                ArrayList arrayList4 = new ArrayList();
                while (r1.hasNext()) {
                }
                ArrayList arrayList22 = new ArrayList(j81.r0(arrayList4, 10));
                size = arrayList4.size();
                i = 0;
                while (i < size) {
                }
                w50 w50Var2 = new w50(bqVar, ek1Var, (byte) 2);
                ay5Var.h0 = context;
                ay5Var.i0 = bqVar;
                ay5Var.j0 = this;
                ay5Var.k0 = linkedHashSet;
                ay5Var.o0 = 2;
                serializableP = n72.p(arrayList22, 500, w50Var2, ay5Var);
                if (serializableP == jm1Var) {
                }
                break;
            case 2:
                linkedHashSet2 = ay5Var.k0;
                cy5Var = ay5Var.j0;
                bqVar = ay5Var.i0;
                context2 = ay5Var.h0;
                x32.R(obj);
                List list2 = (List) obj;
                it = list2.iterator();
                while (it.hasNext()) {
                }
                ArrayList arrayList32 = new ArrayList();
                it2 = list2.iterator();
                while (it2.hasNext()) {
                }
                cy5 cy5Var42 = cy5Var;
                linkedHashSet3 = linkedHashSet2;
                it3 = i81.s1(i81.w1(arrayList32)).iterator();
                bqVar2 = bqVar;
                cy5Var2 = cy5Var42;
                if (!it3.hasNext()) {
                }
                return jm1Var;
            case 3:
                it3 = ay5Var.l0;
                linkedHashSet3 = ay5Var.k0;
                cy5Var2 = ay5Var.j0;
                bqVar4 = ay5Var.i0;
                context3 = ay5Var.h0;
                x32.R(obj);
                dcVar = (dc) obj;
                if (dcVar != null) {
                    linkedHashSet3.add(str);
                    break;
                }
                bqVar2 = bqVar4;
                context2 = context3;
                if (!it3.hasNext()) {
                }
                return jm1Var;
            case 4:
                linkedHashSet4 = ay5Var.k0;
                cy5Var3 = ay5Var.j0;
                bqVar3 = ay5Var.i0;
                context2 = ay5Var.h0;
                x32.R(obj);
                it4 = ((List) obj).iterator();
                while (it4.hasNext()) {
                }
                it5 = linkedHashSet4.iterator();
                it5.getClass();
                while (it5.hasNext()) {
                }
                tg7Var = dj9Var;
                thA = ug7.a(tg7Var);
                if (thA != null) {
                }
                return dj9Var;
            case 5:
                it5 = ay5Var.l0;
                cy5Var3 = ay5Var.j0;
                bqVar3 = ay5Var.i0;
                context2 = ay5Var.h0;
                x32.R(obj);
                ay5Var.h0 = context2;
                ay5Var.i0 = bqVar3;
                ay5Var.j0 = cy5Var3;
                ay5Var.k0 = null;
                ay5Var.l0 = it5;
                ay5Var.o0 = 6;
                if (s38.z0(120L, ay5Var) != jm1Var) {
                }
                return jm1Var;
            case 6:
                it5 = ay5Var.l0;
                cy5Var3 = ay5Var.j0;
                bqVar3 = ay5Var.i0;
                context2 = ay5Var.h0;
                x32.R(obj);
                while (it5.hasNext()) {
                }
                tg7Var = dj9Var;
                thA = ug7.a(tg7Var);
                if (thA != null) {
                }
                return dj9Var;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Context context, fk1 fk1Var) {
        by5 by5Var;
        or5 or5Var;
        if (fk1Var instanceof by5) {
            by5Var = (by5) fk1Var;
            int i = by5Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                by5Var.l0 = i - Integer.MIN_VALUE;
            } else {
                by5Var = new by5(this, fk1Var);
            }
        }
        Object obj = by5Var.j0;
        int i2 = by5Var.l0;
        if (i2 == 0) {
            x32.R(obj);
            by5Var.h0 = context;
            or5Var = b;
            by5Var.i0 = or5Var;
            by5Var.l0 = 1;
            Object objD = or5Var.d(by5Var);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            or5 or5Var2 = by5Var.i0;
            Context context2 = by5Var.h0;
            x32.R(obj);
            or5Var = or5Var2;
            context = context2;
        }
        try {
            File[] fileArrListFiles = b(context).listFiles();
            dj9 dj9Var = dj9.a;
            if (fileArrListFiles == null) {
                or5Var.j(null);
                return dj9Var;
            }
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    name.getClass();
                    if (!zp8.F(name, ".tmp", false)) {
                        arrayList.add(file);
                    }
                }
            }
            int size = arrayList.size();
            long length = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                length += ((File) obj2).length();
            }
            if (length <= 157286400) {
                or5Var.j(null);
                return dj9Var;
            }
            for (File file2 : i81.k1(arrayList, new sg5((byte) 2))) {
                if (length <= 141557760) {
                    break;
                }
                long length2 = file2.length();
                if (file2.delete()) {
                    length -= length2;
                }
            }
            or5Var.j(null);
            return dj9Var;
        } catch (Throwable th) {
            or5Var.j(null);
            throw th;
        }
    }
}
