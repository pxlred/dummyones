package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bl0 {
    public static final long m;
    public final hn0 a;
    public final x89 b;
    public final Map c;
    public final Map d;
    public final sn8 e;
    public final hp8 f;
    public final boolean g;
    public final int h;
    public final Object i;
    public boolean j;
    public zk0 k;
    public final yi l;

    static {
        ww1 ww1Var = ta2.Y;
        m = o32.b0(2, xa2.SECONDS);
    }

    public bl0(hn0 hn0Var, x89 x89Var, Map map, Map map2, sn8 sn8Var, hp8 hp8Var, boolean z) {
        hn0Var.getClass();
        x89Var.getClass();
        map.getClass();
        map2.getClass();
        hp8Var.getClass();
        this.a = hn0Var;
        this.b = x89Var;
        this.c = map;
        this.d = map2;
        this.e = sn8Var;
        this.f = hp8Var;
        this.g = z;
        my myVar = cl0.a;
        myVar.getClass();
        this.h = my.b.incrementAndGet(myVar);
        this.i = new Object();
        List list = sn8Var.k0;
        yi yiVarH = null;
        if (!list.isEmpty()) {
            pn8 pn8Var = (pn8) i81.J0(list);
            Surface inputSurface = hn0Var.getInputSurface();
            if (inputSurface == null) {
                qi0.p("inputSurface is required to create instance of imageWriter.");
                throw null;
            }
            try {
                yiVarH = r55.H(inputSurface, pn8Var.a, new nn8(pn8Var.b), x89Var.a());
            } catch (RuntimeException e) {
                Log.e("CXCP", "Failed to create ImageWriter for session " + this.a + "! Reprocessing will not be supported!", e);
            }
            if (yiVarH != null) {
                Log.d("CXCP", "Created ImageWriter " + yiVarH + " for session " + this.a);
            }
        }
        this.l = yiVarH;
    }

    public final void a(zk0 zk0Var) {
        Log.d("CXCP", "Waiting for the last repeating request sequence: " + zk0Var);
        if (((dj9) this.b.b(m, new al0(zk0Var, null, (byte) 0))) == null) {
            Log.e("CXCP", this + "#close: awaitStarted on last repeating request timed out, lastSingleRepeatingRequestSequence = " + zk0Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05c5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zk0 b(boolean z, List list, Map map, Map map2, Map map3, or1 or1Var, ArrayList arrayList) {
        String str;
        sn8 sn8Var;
        String str2;
        ArrayMap arrayMap;
        int i;
        boolean zA;
        long j;
        boolean zA2;
        Iterator it;
        String str3;
        hn0 hn0Var;
        int i2;
        Iterator it2;
        ArrayList arrayList2;
        boolean zA3;
        boolean z2;
        Boolean bool;
        ArrayList arrayList3;
        int i3;
        Iterator it3;
        boolean zA4;
        boolean z3;
        Map map4 = map2;
        map4.getClass();
        map3.getClass();
        ArrayList arrayList4 = new ArrayList(list.size());
        ArrayList arrayList5 = new ArrayList(list.size());
        ArrayMap arrayMap2 = new ArrayMap();
        ArrayMap arrayMap3 = new ArrayMap();
        ArrayMap arrayMap4 = new ArrayMap();
        String str4 = "build(...) should never be called with an empty request list!";
        if (list.isEmpty()) {
            qi0.p("build(...) should never be called with an empty request list!");
            return null;
        }
        hn0 hn0Var2 = this.a;
        boolean z4 = hn0Var2 instanceof pf;
        String str5 = "CXCP";
        sn8 sn8Var2 = this.e;
        if (z4) {
            Iterator it4 = list.iterator();
            Boolean bool2 = null;
            Boolean bool3 = null;
            while (it4.hasNext()) {
                ef7 ef7Var = (ef7) it4.next();
                List list2 = ef7Var.a;
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it5 = list2.iterator();
                    while (it5.hasNext()) {
                        it = it4;
                        int i4 = ((tn8) it5.next()).a;
                        ArrayList arrayList6 = sn8Var2.m0;
                        if (arrayList6 == null || !arrayList6.isEmpty()) {
                            str3 = str4;
                            int size = arrayList6.size();
                            hn0Var = hn0Var2;
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj = arrayList6.get(i5);
                                int i6 = i5 + 1;
                                ArrayList arrayList7 = arrayList6;
                                rn8 rn8Var = (rn8) obj;
                                int i7 = size;
                                u36 u36Var = rn8Var.h;
                                v36 v36Var = rn8Var.j;
                                if (u36Var == null) {
                                    i2 = i6;
                                    it2 = it5;
                                    arrayList2 = arrayList4;
                                    zA3 = false;
                                } else {
                                    i2 = i6;
                                    it2 = it5;
                                    arrayList2 = arrayList4;
                                    zA3 = u36.a(u36Var.a, 1L);
                                }
                                if (!zA3) {
                                    if (!(v36Var == null ? false : v36.a(v36Var.a, 0L)) && v36Var != null) {
                                        size = i7;
                                        arrayList6 = arrayList7;
                                        i5 = i2;
                                        arrayList4 = arrayList2;
                                        it5 = it2;
                                    }
                                }
                                z2 = true;
                                break;
                            }
                        }
                        str3 = str4;
                        hn0Var = hn0Var2;
                        str4 = str3;
                        it4 = it;
                        hn0Var2 = hn0Var;
                        arrayList4 = arrayList4;
                        it5 = it5;
                    }
                    it = it4;
                    str3 = str4;
                    hn0Var = hn0Var2;
                    arrayList2 = arrayList4;
                    z2 = false;
                } else {
                    it = it4;
                    str3 = str4;
                    hn0Var = hn0Var2;
                    arrayList2 = arrayList4;
                    z2 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                if (bool2 != null && !bool2.equals(boolValueOf)) {
                    Log.e("CXCP", "The previous high speed request and the current high speed request must both have a preview stream use case or hint. Previous request contains preview stream use case or hint: " + bool2 + ". Current request contains preview stream use case or hint: " + boolValueOf + ".");
                }
                List list3 = ef7Var.a;
                if (list3 == null || !list3.isEmpty()) {
                    Iterator it6 = list3.iterator();
                    while (it6.hasNext()) {
                        int i8 = ((tn8) it6.next()).a;
                        ArrayList arrayList8 = sn8Var2.m0;
                        if (arrayList8 == null || !arrayList8.isEmpty()) {
                            int size2 = arrayList8.size();
                            int i9 = 0;
                            while (i9 < size2) {
                                Object obj2 = arrayList8.get(i9);
                                i9++;
                                rn8 rn8Var2 = (rn8) obj2;
                                bool = boolValueOf;
                                u36 u36Var2 = rn8Var2.h;
                                if (u36Var2 == null) {
                                    it3 = it6;
                                    arrayList3 = arrayList8;
                                    i3 = size2;
                                    zA4 = false;
                                } else {
                                    arrayList3 = arrayList8;
                                    i3 = size2;
                                    long j2 = u36Var2.a;
                                    it3 = it6;
                                    zA4 = u36.a(j2, 3L);
                                }
                                if (!zA4) {
                                    v36 v36Var2 = rn8Var2.j;
                                    if (!(v36Var2 == null ? false : v36.a(v36Var2.a, 1L))) {
                                        it6 = it3;
                                        boolValueOf = bool;
                                        arrayList8 = arrayList3;
                                        size2 = i3;
                                    }
                                }
                                z3 = true;
                                break;
                            }
                        }
                        it6 = it6;
                        boolValueOf = boolValueOf;
                    }
                    bool = boolValueOf;
                    z3 = false;
                } else {
                    bool = boolValueOf;
                    z3 = false;
                }
                Object objValueOf = Boolean.valueOf(z3);
                Boolean bool4 = bool3;
                if (bool4 != null && !bool4.equals(objValueOf)) {
                    Log.e("CXCP", "The previous high speed request and the current high speed request do not have the same video stream use case. Previous request contains video stream use case: " + bool4 + ". Current request contains video stream use case: " + objValueOf + ".");
                }
                ArrayList arrayList9 = sn8Var2.m0;
                if (arrayList9 == null || !arrayList9.isEmpty()) {
                    int size3 = arrayList9.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj3 = arrayList9.get(i10);
                        i10++;
                        if (!((rn8) obj3).a()) {
                            Log.e("CXCP", "HIGH_SPEED CameraGraph must only contain Preview and/or Video streams. Configured outputs are " + sn8Var2.m0);
                            return null;
                        }
                    }
                }
                bool3 = objValueOf;
                str4 = str3;
                it4 = it;
                hn0Var2 = hn0Var;
                bool2 = bool;
                arrayList4 = arrayList2;
            }
        }
        String str6 = str4;
        hn0 hn0Var3 = hn0Var2;
        ArrayList arrayList10 = arrayList4;
        if (list.isEmpty()) {
            qi0.p(str6);
            return null;
        }
        Iterator it7 = list.iterator();
        while (true) {
            String str7 = "Check failed.";
            String str8 = "!";
            if (!it7.hasNext()) {
                Iterator it8 = list.iterator();
                while (it8.hasNext()) {
                    ef7 ef7Var2 = (ef7) it8.next();
                    Log.d(str5, "Building CaptureRequest for " + ef7Var2);
                    tf7 tf7Var = ef7Var2.e;
                    int i11 = tf7Var != null ? tf7Var.a : 1;
                    CaptureRequest.Builder builderN = hn0Var3.T().N(i11);
                    if (builderN == null) {
                        Log.i(str5, "Failed to create a CaptureRequest.Builder from " + tf7.b(i11) + str8);
                        builderN = null;
                    }
                    if (builderN == null) {
                        return null;
                    }
                    ki5 ki5Var = up0.b;
                    Object obj4 = map3.get(ki5Var);
                    Map map5 = map;
                    if (obj4 == null) {
                        obj4 = map5.get(ki5Var);
                    }
                    builderN.setTag(obj4);
                    int size4 = ef7Var2.a.size();
                    int i12 = 0;
                    boolean z5 = false;
                    while (i12 < size4) {
                        int i13 = size4;
                        Surface surface = (Surface) arrayMap4.get(ef7Var2.a.get(i12));
                        if (surface != null) {
                            builderN.addTarget(surface);
                            z5 = true;
                        }
                        i12++;
                        size4 = i13;
                    }
                    if (!z5) {
                        qi0.p(str7);
                        return null;
                    }
                    y12.z0(builderN, map5);
                    y12.z0(builderN, map4);
                    y12.z0(builderN, ef7Var2.b);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map3.entrySet()) {
                        ArrayMap arrayMap5 = arrayMap3;
                        Object key = entry.getKey();
                        String str9 = str8;
                        if (key instanceof CaptureRequest.Key) {
                            vn0.h.getClass();
                            if (!un0.b.contains(key) || (!map5.containsKey(key) && !map4.containsKey(key) && !ef7Var2.b.containsKey(key))) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        arrayMap3 = arrayMap5;
                        str8 = str9;
                    }
                    ArrayMap arrayMap6 = arrayMap3;
                    String str10 = str8;
                    y12.z0(builderN, linkedHashMap);
                    oy oyVar = cl0.c;
                    oyVar.getClass();
                    long jIncrementAndGet = oy.b.incrementAndGet(oyVar);
                    CaptureRequest captureRequestBuild = builderN.build();
                    captureRequestBuild.getClass();
                    hn0 hn0Var4 = this.a;
                    if (hn0Var4 instanceof pf) {
                        pf pfVar = (pf) hn0Var4;
                        qf qfVar = pfVar.X;
                        try {
                            Trace.beginSection("CXCP#createHighSpeedRequestList");
                            List<CaptureRequest> listCreateHighSpeedRequestList = pfVar.i0.createHighSpeedRequestList(captureRequestBuild);
                            try {
                                Trace.endSection();
                            } catch (IllegalArgumentException unused) {
                                Log.w(str5, "Failed to createHighSpeedRequestList from " + qfVar + " because the output surface was destroyed before calling createHighSpeedRequestList.");
                                listCreateHighSpeedRequestList = null;
                                if (listCreateHighSpeedRequestList != null) {
                                }
                            } catch (IllegalStateException unused2) {
                                Log.w(str5, "Failed to createHighSpeedRequestList. " + qfVar + " may be closed.");
                                listCreateHighSpeedRequestList = null;
                                if (listCreateHighSpeedRequestList != null) {
                                }
                            } catch (UnsupportedOperationException unused3) {
                                Log.w(str5, "Failed to createHighSpeedRequestList from " + qfVar + " because the output surface was not available.");
                                listCreateHighSpeedRequestList = null;
                                if (listCreateHighSpeedRequestList != null) {
                                }
                            }
                            if (listCreateHighSpeedRequestList != null) {
                                return null;
                            }
                            List list4 = ef7Var2.a;
                            if (list4 == null || !list4.isEmpty()) {
                                Iterator it9 = list4.iterator();
                                while (it9.hasNext()) {
                                    int i14 = ((tn8) it9.next()).a;
                                    ArrayList arrayList11 = sn8Var2.m0;
                                    if (arrayList11 == null || !arrayList11.isEmpty()) {
                                        int size5 = arrayList11.size();
                                        int i15 = 0;
                                        while (i15 < size5) {
                                            Object obj5 = arrayList11.get(i15);
                                            i15++;
                                            Iterator it10 = it9;
                                            rn8 rn8Var3 = (rn8) obj5;
                                            ArrayList arrayList12 = arrayList11;
                                            u36 u36Var3 = rn8Var3.h;
                                            if (u36Var3 == null) {
                                                i = size5;
                                                zA = false;
                                            } else {
                                                i = size5;
                                                zA = u36.a(u36Var3.a, 3L);
                                            }
                                            if (zA) {
                                                j = 1;
                                            } else {
                                                v36 v36Var3 = rn8Var3.j;
                                                if (v36Var3 == null) {
                                                    zA2 = false;
                                                    j = 1;
                                                } else {
                                                    j = 1;
                                                    zA2 = v36.a(v36Var3.a, 1L);
                                                }
                                                if (!zA2) {
                                                    it9 = it10;
                                                    arrayList11 = arrayList12;
                                                    size5 = i;
                                                }
                                            }
                                            int size6 = listCreateHighSpeedRequestList.size();
                                            int i16 = 0;
                                            while (i16 < size6) {
                                                int i17 = size6;
                                                int i18 = i16;
                                                long j3 = jIncrementAndGet;
                                                km0 km0Var = new km0(this.a, listCreateHighSpeedRequestList.get(i16), map5, map2, map3, arrayMap4, z, ef7Var2, j3);
                                                arrayList5.add(listCreateHighSpeedRequestList.get(i18));
                                                arrayList10.add(km0Var);
                                                str7 = str7;
                                                str5 = str5;
                                                sn8Var2 = sn8Var2;
                                                j = j;
                                                arrayMap2 = arrayMap2;
                                                i16 = i18 + 1;
                                                jIncrementAndGet = j3;
                                                size6 = i17;
                                                map5 = map;
                                            }
                                            arrayMap = arrayMap2;
                                            map4 = map2;
                                            arrayMap3 = arrayMap6;
                                            str8 = str10;
                                            arrayMap2 = arrayMap;
                                        }
                                    }
                                    it9 = it9;
                                    arrayList10 = arrayList10;
                                    jIncrementAndGet = jIncrementAndGet;
                                    str7 = str7;
                                    str5 = str5;
                                    sn8Var2 = sn8Var2;
                                    arrayMap2 = arrayMap2;
                                    map5 = map;
                                }
                            }
                            str = str5;
                            sn8Var = sn8Var2;
                            str2 = str7;
                            arrayMap = arrayMap2;
                            arrayList10 = arrayList10;
                            map4 = map2;
                            km0 km0Var2 = new km0(this.a, listCreateHighSpeedRequestList.get(0), map, map4, map3, arrayMap4, z, ef7Var2, jIncrementAndGet);
                            arrayList5.add(listCreateHighSpeedRequestList.get(0));
                            arrayList10.add(km0Var2);
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } else {
                        str = str5;
                        sn8Var = sn8Var2;
                        str2 = str7;
                        arrayMap = arrayMap2;
                        map4 = map2;
                        km0 km0Var3 = new km0(hn0Var4, captureRequestBuild, map, map4, map3, arrayMap4, z, ef7Var2, jIncrementAndGet);
                        arrayList5.add(captureRequestBuild);
                        arrayList10.add(km0Var3);
                    }
                    str7 = str2;
                    str5 = str;
                    sn8Var2 = sn8Var;
                    arrayMap3 = arrayMap6;
                    str8 = str10;
                    arrayMap2 = arrayMap;
                }
                return new zk0(hn0Var3.T().s(), z, arrayList5, arrayList10, arrayList, or1Var, arrayMap2, arrayMap3, this.e, this.f);
            }
            ef7 ef7Var3 = (ef7) it7.next();
            Iterator it11 = ef7Var3.a.iterator();
            boolean z6 = false;
            while (it11.hasNext()) {
                tn8 tn8Var = (tn8) it11.next();
                int i19 = tn8Var.a;
                if (arrayMap4.containsKey(tn8Var)) {
                    z6 = true;
                } else {
                    Iterator it12 = it7;
                    Surface surface2 = (Surface) this.c.get(tn8Var);
                    if (surface2 != null) {
                        arrayMap2.put(surface2, tn8Var);
                        arrayMap4.put(tn8Var, surface2);
                        ir0 ir0VarD = sn8Var2.d(i19);
                        String str11 = "Required value was null.";
                        if (ir0VarD == null) {
                            qi0.p("Required value was null.");
                            return null;
                        }
                        ArrayList arrayList13 = ir0VarD.b;
                        int size7 = arrayList13.size();
                        int i20 = 0;
                        while (i20 < size7) {
                            Object obj6 = arrayList13.get(i20);
                            i20++;
                            ArrayList arrayList14 = arrayList13;
                            rn8 rn8Var4 = (rn8) obj6;
                            Iterator it13 = it11;
                            String str12 = str11;
                            Object obj7 = this.d.get(new h36(rn8Var4.a));
                            if (obj7 == null) {
                                qi0.p(str12);
                                return null;
                            }
                            arrayMap3.put((Surface) obj7, new h36(rn8Var4.a));
                            it11 = it13;
                            arrayList13 = arrayList14;
                            str11 = str12;
                        }
                        z6 = true;
                    }
                    it7 = it12;
                }
            }
            Iterator it14 = it7;
            if (!z6) {
                Log.i("CXCP", "  Failed to bind any surfaces for " + ef7Var3 + "!");
                return null;
            }
            if (!z6) {
                qi0.p("Check failed.");
                return null;
            }
            it7 = it14;
        }
    }

    public final void c() {
        zk0 zk0Var;
        try {
            Trace.beginSection(this + "#disconnect");
            synchronized (this.i) {
                try {
                    if (this.j) {
                        zk0Var = null;
                    } else {
                        this.j = true;
                        yi yiVar = this.l;
                        if (yiVar != null) {
                            wl1.y(yiVar);
                        }
                        Surface inputSurface = this.a.getInputSurface();
                        if (inputSurface != null) {
                            inputSurface.release();
                        }
                        zk0Var = this.k;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.g && zk0Var != null) {
                a(zk0Var);
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:12:0x002a, B:14:0x0033, B:16:0x0039, B:18:0x003e, B:20:0x0042, B:21:0x0044, B:22:0x0051, B:23:0x005e, B:26:0x0066, B:27:0x006b), top: B:32:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer d(zk0 zk0Var) {
        Integer numL0;
        synchronized (this.i) {
            if (this.j) {
                Log.w("CXCP", this + " disconnected. " + zk0Var + " won't be submitted");
                return null;
            }
            if (zk0Var.c.size() == 1) {
                hn0 hn0Var = this.a;
                if (hn0Var instanceof pf) {
                    boolean z = zk0Var.b;
                    hn0 hn0Var2 = this.a;
                    ArrayList arrayList = zk0Var.c;
                    numL0 = z ? hn0Var2.l0(arrayList, zk0Var) : hn0Var2.t0(arrayList, zk0Var);
                } else if (zk0Var.b) {
                    if (this.g) {
                        this.k = zk0Var;
                    }
                    numL0 = hn0Var.p0((CaptureRequest) zk0Var.c.get(0), zk0Var);
                } else {
                    numL0 = hn0Var.u((CaptureRequest) zk0Var.c.get(0), zk0Var);
                }
            }
            return numL0;
        }
    }

    public final String toString() {
        return u06.k(this.h, "Camera2CaptureSequenceProcessor-");
    }
}
