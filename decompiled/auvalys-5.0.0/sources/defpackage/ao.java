package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.Spatializer;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import com.auvalys.music.core.db.AuvalysDatabase_Impl;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ao {
    public static final Object l = new Object();
    public static final String[] m = {"INSERT", "UPDATE", "DELETE"};
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    public ao(AuvalysDatabase_Impl auvalysDatabase_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String[] strArr, boolean z, l0 l0Var) {
        String lowerCase;
        this.b = auvalysDatabase_Impl;
        this.c = linkedHashMap;
        this.d = linkedHashMap2;
        this.a = z;
        this.e = l0Var;
        this.j = new AtomicBoolean(false);
        this.k = new f79((byte) 13);
        this.f = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            ((LinkedHashMap) this.f).put(lowerCase2, Integer.valueOf(i));
            String str2 = (String) ((LinkedHashMap) this.c).get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.g = strArr2;
        for (Map.Entry entry : ((LinkedHashMap) this.c).entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (((LinkedHashMap) this.f).containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) this.f;
                linkedHashMap3.put(lowerCase4, q65.h0(lowerCase3, linkedHashMap3));
            }
        }
        this.h = new px5(((String[]) this.g).length);
        this.i = new ys1(((String[]) this.g).length);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(fo6 fo6Var, fk1 fk1Var) {
        zf9 zf9Var;
        if (fk1Var instanceof zf9) {
            zf9Var = (zf9) fk1Var;
            int i = zf9Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                zf9Var.k0 = i - Integer.MIN_VALUE;
            } else {
                zf9Var = new zf9(this, fk1Var);
            }
        }
        Object objA = zf9Var.i0;
        int i2 = zf9Var.k0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objA);
            e59 e59Var = new e59((byte) 26);
            zf9Var.h0 = fo6Var;
            zf9Var.k0 = 1;
            objA = fo6Var.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1", e59Var, zf9Var);
            if (objA != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) zf9Var.h0;
            x32.R(objA);
            return set;
        }
        fo6Var = (fo6) zf9Var.h0;
        x32.R(objA);
        Set set2 = (Set) objA;
        if (!set2.isEmpty()) {
            zf9Var.h0 = set2;
            zf9Var.k0 = 2;
            if (ur8.d(fo6Var, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", zf9Var) == jm1Var) {
                return jm1Var;
            }
        }
        return set2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
    
        if (r15 != r11) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v0, types: [ao] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v2, types: [mr5] */
    /* JADX WARN: Type inference failed for: r12v9, types: [mr5] */
    /* JADX WARN: Type inference failed for: r13v12, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(fc5 fc5Var, boolean z, fk1 fk1Var) throws Throwable {
        sn snVar;
        Object tg7Var;
        ao aoVar;
        fc5 fc5Var2;
        boolean z2;
        or5 or5Var;
        if (fk1Var instanceof sn) {
            snVar = (sn) fk1Var;
            int i = snVar.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                snVar.n0 = i - Integer.MIN_VALUE;
            } else {
                snVar = new sn(this, fk1Var);
            }
        }
        Object objX0 = snVar.l0;
        int i2 = snVar.n0;
        Object obj = null;
        boolean z3 = false;
        jm1 jm1Var = jm1.X;
        try {
            try {
            } catch (Throwable th) {
                this.j(null);
                throw th;
            }
        } catch (Throwable th2) {
            tg7Var = new tg7(th2);
        }
        if (i2 == 0) {
            x32.R(objX0);
            snVar.h0 = fc5Var;
            snVar.k0 = z;
            snVar.n0 = 1;
            objX0 = null;
        } else if (i2 == 1) {
            z = snVar.k0;
            fc5Var = snVar.h0;
            x32.R(objX0);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5 mr5Var = snVar.j0;
                x32.R(objX0);
                this = mr5Var;
                Object obj2 = (File) objX0;
                this.j(null);
                tg7Var = obj2;
                Throwable thA = ug7.a(tg7Var);
                if (thA == null) {
                    obj = tg7Var;
                } else {
                    if (thA instanceof CancellationException) {
                        throw thA;
                    }
                    Log.w("AuvalysCanvas", "lookup failed: ".concat(thA.getClass().getSimpleName()));
                }
                return (File) obj;
            }
            boolean z4 = snVar.k0;
            ?? r13 = snVar.j0;
            ao aoVar2 = snVar.i0;
            fc5 fc5Var3 = snVar.h0;
            x32.R(objX0);
            z2 = z4;
            or5Var = r13;
            aoVar = aoVar2;
            fc5Var2 = fc5Var3;
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            s6 s6Var = new s6((Object) aoVar, (Object) fc5Var2, z2, (ek1) (z3 ? 1 : 0), (byte) 4);
            snVar.h0 = null;
            snVar.i0 = null;
            snVar.j0 = or5Var;
            snVar.k0 = z2;
            snVar.n0 = 3;
            objX0 = rr5.x0(mw1Var, s6Var, snVar);
            this = or5Var;
        }
        File file = (File) objX0;
        if (file != null) {
            return file;
        }
        or5 or5Var2 = (or5) this.e;
        snVar.h0 = fc5Var;
        snVar.i0 = this;
        snVar.j0 = or5Var2;
        snVar.k0 = z;
        snVar.n0 = 2;
        if (or5Var2.d(snVar) != jm1Var) {
            aoVar = this;
            fc5Var2 = fc5Var;
            z2 = z;
            or5Var = or5Var2;
            px1 px1Var2 = w32.a;
            mw1 mw1Var2 = mw1.Z;
            s6 s6Var2 = new s6((Object) aoVar, (Object) fc5Var2, z2, (ek1) (z3 ? 1 : 0), (byte) 4);
            snVar.h0 = null;
            snVar.i0 = null;
            snVar.j0 = or5Var;
            snVar.k0 = z2;
            snVar.n0 = 3;
            objX0 = rr5.x0(mw1Var2, s6Var2, snVar);
            this = or5Var;
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(String str, v13 v13Var, fk1 fk1Var) throws NoSuchAlgorithmException {
        tn tnVar;
        File file;
        File file2;
        File file3 = (File) this.c;
        if (fk1Var instanceof tn) {
            tnVar = (tn) fk1Var;
            int i = tnVar.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                tnVar.l0 = i - Integer.MIN_VALUE;
            } else {
                tnVar = new tn(this, fk1Var);
            }
        }
        Object objX = tnVar.j0;
        int i2 = tnVar.l0;
        if (i2 == 0) {
            x32.R(objX);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = str.getBytes(cx0.a);
            bytes.getClass();
            byte[] bArrDigest = messageDigest.digest(bytes);
            bArrDigest.getClass();
            String strConcat = i81.Q0(rt.d1(12, bArrDigest), "", null, null, new gk((byte) 11), 30).concat(".mp4");
            File file4 = new File(file3, strConcat);
            File file5 = new File(file3, strConcat.concat(".part"));
            un unVar = new un(file5, file4, v13Var, (ek1) null);
            tnVar.h0 = file4;
            tnVar.i0 = file5;
            tnVar.l0 = 1;
            objX = c0a.x(45000L, unVar, tnVar);
            jm1 jm1Var = jm1.X;
            if (objX == jm1Var) {
                return jm1Var;
            }
            file = file4;
            file2 = file5;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            file2 = tnVar.i0;
            file = tnVar.h0;
            x32.R(objX);
        }
        Boolean bool = (Boolean) objX;
        if (!(bool != null ? bool.booleanValue() : false)) {
            file2.delete();
            return null;
        }
        File[] fileArrListFiles = file3.listFiles(new qn((byte) 0));
        if (fileArrListFiles != null) {
            List<File> listZ0 = rt.Z0(fileArrListFiles, new vv2((byte) 8));
            Iterator it = listZ0.iterator();
            long length = 0;
            while (it.hasNext()) {
                length += ((File) it.next()).length();
            }
            for (File file6 : listZ0) {
                if (length <= 62914560) {
                    break;
                }
                length -= file6.length();
                file6.delete();
            }
        }
        return file;
    }

    public List d() {
        eq2 eq2Var;
        Spatializer spatializer;
        int i = Build.VERSION.SDK_INT;
        if (i < 32 || (eq2Var = (eq2) this.h) == null) {
            xt2 xt2Var = fm3.Y;
            return jd7.i0;
        }
        Spatializer spatializer2 = (Spatializer) eq2Var.Y;
        if (spatializer2 == null || !eq2Var.X || !spatializer2.isAvailable() || (spatializer = (Spatializer) eq2Var.Y) == null || !spatializer.isEnabled()) {
            xt2 xt2Var2 = fm3.Y;
            return jd7.i0;
        }
        if (i < 36) {
            return fm3.n(252);
        }
        Spatializer spatializer3 = (Spatializer) eq2Var.Y;
        spatializer3.getClass();
        return g4.e(spatializer3).getSpatializedChannelMasks();
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0258 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0111 A[Catch: all -> 0x00c9, TRY_LEAVE, TryCatch #5 {all -> 0x00c9, blocks: (B:38:0x00b0, B:39:0x00b6, B:41:0x00bc, B:43:0x00c6, B:49:0x00d0, B:51:0x00da, B:54:0x00e0, B:57:0x00e7, B:59:0x00f1, B:62:0x00f7, B:67:0x0101, B:69:0x0107, B:71:0x0111, B:75:0x0117, B:79:0x0123), top: B:200:0x00b0, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e(fc5 fc5Var, boolean z, fk1 fk1Var) {
        wn wnVar;
        Object tg7Var;
        ConnectivityManager connectivityManager;
        boolean z2;
        String str;
        fc5 fc5Var2;
        qz1 qz1Var;
        String strA;
        String strA2;
        c44 c44Var;
        Long lValueOf;
        if (fk1Var instanceof wn) {
            wnVar = (wn) fk1Var;
            int i = wnVar.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wnVar.l0 = i - Integer.MIN_VALUE;
            } else {
                wnVar = new wn(this, fk1Var);
            }
        }
        wn wnVar2 = wnVar;
        Object objX = wnVar2.j0;
        jm1 jm1Var = jm1.X;
        int i2 = wnVar2.l0;
        if (i2 == 0) {
            x32.R(objX);
            synchronized (this) {
                File file = (File) ((vn) this.h).get(fc5Var.a);
                if (file != null) {
                    if (!file.exists()) {
                        file = null;
                    }
                    if (file != null) {
                        return file;
                    }
                }
                kj6 kj6VarB = l6a.B(fc5Var);
                if (kj6VarB != null) {
                    Map map = j79.a;
                    i79 i79VarJ = j79.j(kj6VarB.a, kj6VarB.b);
                    String strO = u06.o(j79.a(kj6VarB.a()), "|", i79VarJ.a, "|", i81.Q0(i81.j1(i79VarJ.b), ",", null, null, null, 62));
                    if (!this.a) {
                        this.a = true;
                        try {
                            h34 h34VarD = ((p34) this.f).d(kp2.A0((File) this.d, cx0.a));
                            h34VarD.getClass();
                            w24 w24Var = (w24) h34VarD;
                            synchronized (this) {
                                try {
                                    for (h34 h34Var : w24Var.X) {
                                        x34 x34Var = h34Var instanceof x34 ? (x34) h34Var : null;
                                        if (x34Var != null) {
                                            Object obj = x34Var.get("k");
                                            c44 c44Var2 = obj instanceof c44 ? (c44) obj : null;
                                            if (c44Var2 != null && (strA = c44Var2.a()) != null) {
                                                Object obj2 = x34Var.get("f");
                                                c44 c44Var3 = obj2 instanceof c44 ? (c44) obj2 : null;
                                                if (c44Var3 == null) {
                                                    strA2 = null;
                                                    Object obj3 = x34Var.get("t");
                                                    c44Var = !(obj3 instanceof c44) ? (c44) obj3 : null;
                                                    if (c44Var == null) {
                                                        try {
                                                            lValueOf = Long.valueOf(i34.h(c44Var));
                                                        } catch (f34 unused) {
                                                            lValueOf = null;
                                                        }
                                                        if (lValueOf != null) {
                                                            ((vn) this.g).put(strA, new rn(strA2, lValueOf.longValue()));
                                                        }
                                                    }
                                                } else {
                                                    if (!c44Var3.b()) {
                                                        c44Var3 = null;
                                                    }
                                                    if (c44Var3 != null) {
                                                        strA2 = c44Var3.a();
                                                    }
                                                    Object obj32 = x34Var.get("t");
                                                    if (!(obj32 instanceof c44)) {
                                                    }
                                                    if (c44Var == null) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } finally {
                                }
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    synchronized (this) {
                        rn rnVar = (rn) ((vn) this.g).get(strO);
                        if (rnVar != null) {
                            long j = jCurrentTimeMillis - rnVar.b;
                            String str2 = rnVar.a;
                            if (str2 == null && j < 259200000) {
                                return null;
                            }
                            if (str2 != null && j < 1209600000) {
                                File file2 = new File((File) this.c, rnVar.a);
                                if (file2.exists()) {
                                    file2.setLastModified(jCurrentTimeMillis);
                                    ((vn) this.h).put(fc5Var.a, file2);
                                    return file2;
                                }
                            }
                        }
                        Long l2 = (Long) ((HashMap) this.i).get(strO);
                        if (l2 != null && jCurrentTimeMillis - l2.longValue() < 600000) {
                            return null;
                        }
                        try {
                            sj8 sj8Var = rt0.a;
                            tg7Var = (Boolean) rt0.c.b((Context) this.b);
                            tg7Var.getClass();
                        } catch (Throwable th) {
                            tg7Var = new tg7(th);
                        }
                        Object obj4 = Boolean.FALSE;
                        if (tg7Var instanceof tg7) {
                            tg7Var = obj4;
                        }
                        if (!((Boolean) tg7Var).booleanValue() && ((connectivityManager = (ConnectivityManager) ((Context) this.b).getSystemService(ConnectivityManager.class)) == null || !connectivityManager.isActiveNetworkMetered() || connectivityManager.getRestrictBackgroundStatus() != 3)) {
                            if (z) {
                                ig8 ig8Var = k.e;
                                if (ig8Var == null) {
                                    qi0.p("Spotify not started");
                                    return null;
                                }
                                if (((Boolean) ig8Var.a.e.X.getValue()).booleanValue() && System.currentTimeMillis() >= ig8Var.y && ((qz1Var = ig8Var.j) == null || !qz1Var.d())) {
                                    synchronized (this) {
                                        Long l3 = (Long) ((HashMap) this.j).get(strO);
                                        if (l3 != null) {
                                            if (System.currentTimeMillis() < l3.longValue()) {
                                                z2 = false;
                                                if (z2) {
                                                }
                                                yn ynVar = new yn(z2, this, strO, kj6VarB, (ek1) null);
                                                wnVar2.h0 = fc5Var;
                                                wnVar2.i0 = strO;
                                                wnVar2.l0 = 1;
                                                objX = c0a.x(j, ynVar, wnVar2);
                                                if (objX == jm1Var) {
                                                }
                                            }
                                        }
                                        z2 = true;
                                        if (z2) {
                                        }
                                        yn ynVar2 = new yn(z2, this, strO, kj6VarB, (ek1) null);
                                        wnVar2.h0 = fc5Var;
                                        wnVar2.i0 = strO;
                                        wnVar2.l0 = 1;
                                        objX = c0a.x(j, ynVar2, wnVar2);
                                        if (objX == jm1Var) {
                                        }
                                    }
                                }
                            } else {
                                z2 = false;
                                long j2 = z2 ? 26000L : 20000L;
                                yn ynVar22 = new yn(z2, this, strO, kj6VarB, (ek1) null);
                                wnVar2.h0 = fc5Var;
                                wnVar2.i0 = strO;
                                wnVar2.l0 = 1;
                                objX = c0a.x(j2, ynVar22, wnVar2);
                                if (objX == jm1Var) {
                                    return jm1Var;
                                }
                                str = strO;
                                fc5Var2 = fc5Var;
                            }
                        }
                    }
                }
                return null;
            }
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = wnVar2.i0;
        fc5Var2 = wnVar2.h0;
        x32.R(objX);
        synchronized (this) {
            try {
                if (objX == null) {
                    ((HashMap) this.i).put(str, new Long(System.currentTimeMillis()));
                } else if (objX.equals(l)) {
                    ((vn) this.g).put(str, new rn(null, System.currentTimeMillis()));
                } else if (objX instanceof File) {
                    ((vn) this.g).put(str, new rn(((File) objX).getName(), System.currentTimeMillis()));
                    ((vn) this.h).put(fc5Var2.a, objX);
                }
                i();
                if (objX instanceof File) {
                    return (File) objX;
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(fk1 fk1Var) throws Throwable {
        bg9 bg9Var;
        aj0 aj0Var;
        Object value;
        int[] iArr;
        AuvalysDatabase_Impl auvalysDatabase_Impl = (AuvalysDatabase_Impl) this.b;
        if (fk1Var instanceof bg9) {
            bg9Var = (bg9) fk1Var;
            int i = bg9Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                bg9Var.k0 = i - Integer.MIN_VALUE;
            } else {
                bg9Var = new bg9(this, fk1Var);
            }
        }
        Object obj = bg9Var.i0;
        int i2 = bg9Var.k0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            aj0 aj0Var2 = auvalysDatabase_Impl.g;
            boolean zX = aj0Var2.X();
            le2 le2Var = le2.X;
            if (!zX) {
                return le2Var;
            }
            try {
                if (!((AtomicBoolean) this.j).compareAndSet(true, false)) {
                    aj0Var2.A1();
                    return le2Var;
                }
                if (!((Boolean) ((f13) this.k).a()).booleanValue()) {
                    aj0Var2.A1();
                    return le2Var;
                }
                d7 d7Var = new d7((Object) this, ek1Var, (byte) 24);
                bg9Var.h0 = aj0Var2;
                bg9Var.k0 = 1;
                Object objL = auvalysDatabase_Impl.l(false, d7Var, bg9Var);
                jm1 jm1Var = jm1.X;
                if (objL == jm1Var) {
                    return jm1Var;
                }
                aj0Var = aj0Var2;
                obj = objL;
            } catch (Throwable th) {
                th = th;
                aj0Var = aj0Var2;
                aj0Var.A1();
                throw th;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            aj0Var = bg9Var.h0;
            try {
                x32.R(obj);
            } catch (Throwable th2) {
                th = th2;
                aj0Var.A1();
                throw th;
            }
        }
        Set set = (Set) obj;
        if (!set.isEmpty()) {
            ys1 ys1Var = (ys1) this.i;
            set.getClass();
            if (!set.isEmpty()) {
                sj8 sj8Var = ys1Var.a;
                do {
                    value = sj8Var.getValue();
                    int[] iArr2 = (int[]) value;
                    int length = iArr2.length;
                    iArr = new int[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr[i3] = set.contains(Integer.valueOf(i3)) ? iArr2[i3] + 1 : iArr2[i3];
                    }
                } while (!sj8Var.l(value, iArr));
            }
            ((l0) this.e).b(set);
        }
        aj0Var.A1();
        return set;
    }

    public void g(xy xyVar) {
        if (!this.a || xyVar.equals((xy) this.i)) {
            return;
        }
        this.i = xyVar;
        x00 x00Var = (x00) ((vl1) this.c).Y;
        x00Var.f();
        xy xyVar2 = x00Var.g;
        if (xyVar2 == null || xyVar.equals(xyVar2)) {
            return;
        }
        x00Var.g = xyVar;
        mu2 mu2Var = x00Var.e;
        if (mu2Var != null) {
            mu2Var.g(-1, new qi0((byte) 13));
        }
    }

    public void h(f13 f13Var, f13 f13Var2) {
        f13Var.getClass();
        f13Var2.getClass();
        if (((AtomicBoolean) this.j).compareAndSet(false, true)) {
            f13Var.a();
            ck1 ck1Var = ((AuvalysDatabase_Impl) this.b).a;
            ek1 ek1Var = null;
            if (ck1Var != null) {
                rr5.Y(ck1Var, new em1("Room Invalidation Tracker Refresh"), null, new ub7((Object) this, (Object) f13Var2, ek1Var, (byte) 27), 2);
            } else {
                tt3.N0("coroutineScope");
                throw null;
            }
        }
    }

    public void i() {
        String string;
        try {
            synchronized (this) {
                try {
                    vn vnVar = (vn) this.g;
                    ArrayList arrayList = new ArrayList(vnVar.size());
                    Iterator it = vnVar.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        String str = (String) entry.getKey();
                        rn rnVar = (rn) entry.getValue();
                        y34 y34Var = new y34();
                        s22.b0(y34Var, "k", str);
                        String str2 = rnVar.a;
                        if (str2 != null) {
                            s22.b0(y34Var, "f", str2);
                        }
                        s22.a0(y34Var, "t", Long.valueOf(rnVar.b));
                        arrayList.add(y34Var.a());
                    }
                    string = new w24(arrayList).toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
            File file = new File((File) this.c, "index.tmp");
            kp2.B0(file, string, cx0.a);
            if (file.renameTo((File) this.d)) {
                return;
            }
            ((File) this.d).delete();
            file.renameTo((File) this.d);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a9, code lost:
    
        if (r9 == r11) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092 A[Catch: Exception -> 0x0036, CancellationException -> 0x0039, bi8 -> 0x00dd, sg8 -> 0x00e5, TryCatch #2 {bi8 -> 0x00dd, CancellationException -> 0x0039, sg8 -> 0x00e5, Exception -> 0x0036, blocks: (B:14:0x0031, B:47:0x00ac, B:39:0x008c, B:41:0x0092, B:44:0x009d, B:50:0x00b1, B:52:0x00ba, B:23:0x0046, B:38:0x007d, B:26:0x004e, B:35:0x006c, B:30:0x0059, B:32:0x005f), top: B:63:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00a9 -> B:47:0x00ac). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object j(kj6 kj6Var, fk1 fk1Var) {
        zn znVar;
        ig8 ig8Var;
        ig8 ig8Var2;
        Iterator it;
        ig8 ig8Var3;
        if (fk1Var instanceof zn) {
            znVar = (zn) fk1Var;
            int i = znVar.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                znVar.m0 = i - Integer.MIN_VALUE;
            } else {
                znVar = new zn(this, fk1Var);
            }
        }
        Object objM = znVar.k0;
        jm1 jm1Var = jm1.X;
        ig8 ig8Var4 = znVar.m0;
        try {
        } catch (bi8 unused) {
            ig8Var4.y = System.currentTimeMillis() + 60000;
        } catch (CancellationException e) {
            ig8Var4.y = System.currentTimeMillis() + 60000;
            throw e;
        } catch (sg8 unused2) {
            ig8Var4.y = System.currentTimeMillis() + 600000;
        } catch (Exception e2) {
            Log.w("AuvalysCanvas", "canvas lookup: ".concat(e2.getClass().getSimpleName()));
        }
        if (ig8Var4 == 0) {
            x32.R(objM);
            ig8 ig8Var5 = k.e;
            if (ig8Var5 == null) {
                qi0.p("Spotify not started");
                return null;
            }
            ci8 ci8VarA = ig8Var5.a();
            ig8Var = ig8Var5;
            if (ci8VarA == null) {
                znVar.h0 = kj6Var;
                znVar.i0 = ig8Var5;
                znVar.m0 = 1;
                Object objN = ig8Var5.n(znVar);
                ig8Var = ig8Var5;
                if (objN == jm1Var) {
                }
                return jm1Var;
            }
            while (it.hasNext()) {
            }
            return null;
        }
        if (ig8Var4 != 1) {
            if (ig8Var4 == 2) {
                ig8 ig8Var6 = znVar.i0;
                kj6Var = znVar.h0;
                x32.R(objM);
                ig8Var2 = ig8Var6;
                it = i81.m1(sd0.W(kj6Var, (List) objM), 3).iterator();
                ig8Var3 = ig8Var2;
                while (it.hasNext()) {
                }
                return null;
            }
            if (ig8Var4 != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = znVar.j0;
            ig8 ig8Var7 = znVar.i0;
            x32.R(objM);
            ig8Var4 = ig8Var7;
            String str = (String) objM;
            if (str == null) {
                ig8Var3 = ig8Var4;
            } else {
                ig8Var3 = ig8Var4;
                if (zp8.N(str, "https://", false)) {
                    ig8Var3 = ig8Var4;
                    if (zp8.F(rp8.w0(str, '?'), ".mp4", false)) {
                        return str;
                    }
                }
            }
            while (it.hasNext()) {
                String str2 = ((di8) it.next()).e;
                if (str2 != null) {
                    znVar.h0 = null;
                    znVar.i0 = ig8Var3;
                    znVar.j0 = it;
                    znVar.m0 = 3;
                    objM = ig8Var3.b(str2, znVar);
                    ig8Var4 = ig8Var3;
                }
            }
            return null;
        }
        ig8 ig8Var8 = znVar.i0;
        kj6Var = znVar.h0;
        x32.R(objM);
        ig8Var = ig8Var8;
        String strX = sd0.X(kj6Var);
        znVar.h0 = kj6Var;
        znVar.i0 = ig8Var;
        znVar.m0 = 2;
        objM = ig8Var.m(strX, znVar);
        ig8Var2 = ig8Var;
        if (objM == jm1Var) {
            return jm1Var;
        }
        it = i81.m1(sd0.W(kj6Var, (List) objM), 3).iterator();
        ig8Var3 = ig8Var2;
        while (it.hasNext()) {
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0075, code lost:
    
        if (defpackage.ur8.d(r1, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d7, code lost:
    
        if (defpackage.ur8.d(r11, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d9, code lost:
    
        return r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r2v6, types: [fo6] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d7 -> B:28:0x00da). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object k(md9 md9Var, int i, fk1 fk1Var) {
        cg9 cg9Var;
        int i2;
        int i3;
        String[] strArr;
        fo6 fo6Var;
        int i4;
        String str;
        md9 md9Var2 = md9Var;
        int i5 = i;
        if (fk1Var instanceof cg9) {
            cg9Var = (cg9) fk1Var;
            int i6 = cg9Var.p0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                cg9Var.p0 = i6 - Integer.MIN_VALUE;
            } else {
                cg9Var = new cg9(this, fk1Var);
            }
        }
        Object obj = cg9Var.n0;
        int i7 = cg9Var.p0;
        boolean z = true;
        jm1 jm1Var = jm1.X;
        if (i7 == 0) {
            x32.R(obj);
            String str2 = "INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i5 + ", 0)";
            cg9Var.h0 = md9Var2;
            cg9Var.k0 = i5;
            cg9Var.p0 = 1;
        } else if (i7 == 1) {
            int i8 = cg9Var.k0;
            ?? r2 = cg9Var.h0;
            x32.R(obj);
            i5 = i8;
            md9Var2 = r2;
        } else {
            if (i7 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i4 = cg9Var.m0;
            i3 = cg9Var.l0;
            i2 = cg9Var.k0;
            strArr = cg9Var.j0;
            str = cg9Var.i0;
            fo6Var = cg9Var.h0;
            x32.R(obj);
            boolean z2 = true;
            i3++;
            z = z2;
            if (i3 < i4) {
                return dj9.a;
            }
            String str3 = strArr[i3];
            z2 = z;
            StringBuilder sbO = um2.o("CREATE ", this.a ? "TEMP" : "", " TRIGGER IF NOT EXISTS `", "room_table_modification_trigger_" + str + '_' + str3, "` AFTER ");
            um2.v(sbO, str3, " ON `", str, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
            String strP = u06.p(sbO, i2, " AND invalidated = 0; END");
            cg9Var.h0 = fo6Var;
            cg9Var.i0 = str;
            cg9Var.j0 = strArr;
            cg9Var.k0 = i2;
            cg9Var.l0 = i3;
            cg9Var.m0 = i4;
            cg9Var.p0 = 2;
        }
        String str4 = ((String[]) this.g)[i5];
        i2 = i5;
        i3 = 0;
        strArr = m;
        fo6Var = md9Var2;
        i4 = 3;
        str = str4;
        if (i3 < i4) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v4, types: [fo6] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0080 -> B:19:0x0083). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object l(md9 md9Var, int i, fk1 fk1Var) {
        dg9 dg9Var;
        String str;
        int i2;
        md9 md9Var2;
        int i3;
        String[] strArr;
        if (fk1Var instanceof dg9) {
            dg9Var = (dg9) fk1Var;
            int i4 = dg9Var.o0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dg9Var.o0 = i4 - Integer.MIN_VALUE;
            } else {
                dg9Var = new dg9(this, fk1Var);
            }
        }
        Object obj = dg9Var.m0;
        int i5 = dg9Var.o0;
        if (i5 == 0) {
            x32.R(obj);
            str = ((String[]) this.g)[i];
            i2 = 3;
            md9Var2 = md9Var;
            i3 = 0;
            strArr = m;
            if (i3 < i2) {
            }
        } else {
            if (i5 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = dg9Var.l0;
            i3 = dg9Var.k0;
            String[] strArr2 = dg9Var.j0;
            str = dg9Var.i0;
            ?? r3 = dg9Var.h0;
            x32.R(obj);
            strArr = strArr2;
            md9Var2 = r3;
            i3++;
            if (i3 < i2) {
                String strF = yf9.f('`', "DROP TRIGGER IF EXISTS `", "room_table_modification_trigger_" + str + '_' + strArr[i3]);
                dg9Var.h0 = md9Var2;
                dg9Var.i0 = str;
                dg9Var.j0 = strArr;
                dg9Var.k0 = i3;
                dg9Var.l0 = i2;
                dg9Var.o0 = 1;
                Object objD = ur8.d(md9Var2, strF, dg9Var);
                jm1 jm1Var = jm1.X;
                if (objD == jm1Var) {
                    return jm1Var;
                }
                i3++;
                if (i3 < i2) {
                    return dj9.a;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m(fk1 fk1Var) {
        eg9 eg9Var;
        Throwable th;
        aj0 aj0Var;
        AuvalysDatabase_Impl auvalysDatabase_Impl = (AuvalysDatabase_Impl) this.b;
        if (fk1Var instanceof eg9) {
            eg9Var = (eg9) fk1Var;
            int i = eg9Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                eg9Var.k0 = i - Integer.MIN_VALUE;
            } else {
                eg9Var = new eg9(this, fk1Var);
            }
        }
        Object obj = eg9Var.i0;
        int i2 = eg9Var.k0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            aj0 aj0Var2 = auvalysDatabase_Impl.g;
            if (aj0Var2.X()) {
                try {
                    dl8 dl8Var = new dl8((Object) this, ek1Var, (byte) 6);
                    eg9Var.h0 = aj0Var2;
                    eg9Var.k0 = 1;
                    Object objL = auvalysDatabase_Impl.l(false, dl8Var, eg9Var);
                    jm1 jm1Var = jm1.X;
                    if (objL == jm1Var) {
                        return jm1Var;
                    }
                    aj0Var = aj0Var2;
                    aj0Var.A1();
                } catch (Throwable th2) {
                    th = th2;
                    aj0Var = aj0Var2;
                    aj0Var.A1();
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            aj0Var = eg9Var.h0;
            try {
                x32.R(obj);
                aj0Var.A1();
            } catch (Throwable th3) {
                th = th3;
                aj0Var.A1();
                throw th;
            }
        }
        return dj9.a;
    }

    public void n() {
        List listD = d();
        Context context = (Context) this.b;
        ty tyVar = (ty) this.k;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.j;
        jd7 jd7Var = xy.e;
        g(xy.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), tyVar, audioDeviceInfo, listD));
    }

    public ao(Context context, vl1 vl1Var, ty tyVar, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = vl1Var;
        this.k = tyVar;
        this.j = audioDeviceInfo;
        Handler handler = new Handler(ao9.t(), null);
        this.d = handler;
        this.e = new yy(this, (byte) 0);
        this.f = new jf(this, (byte) 1);
        jd7 jd7Var = xy.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.g = uriFor != null ? new zy(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    public ao(bq bqVar, Context context) {
        this.b = context;
        File file = new File(context.getCacheDir(), "canvas");
        file.mkdirs();
        this.c = file;
        this.d = new File(file, "index.json");
        this.e = new or5();
        this.f = o32.e(new gk((byte) 10));
        float f = 0.75f;
        this.g = new vn(64, f, true, (byte) 0);
        this.h = new vn(16, f, 1 == true ? 1 : 0, 1 == true ? 1 : 0);
        this.i = new HashMap();
        this.j = new HashMap();
        this.k = new is(bqVar.c, new fg2(context));
    }
}
