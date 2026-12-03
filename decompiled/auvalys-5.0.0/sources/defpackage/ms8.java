package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ms8 {
    public final jm8 A;
    public final xi B;
    public final ia3 C;
    public final List D;
    public final lp0 a;
    public final pe2 b;
    public final sn2 c;
    public final String d;
    public final int e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public final ArrayList k;
    public final LinkedHashMap l;
    public final ArrayList m;
    public final ArrayList n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public e40 v;
    public final ArrayList w;
    public final ln8 x;
    public final b42 y;
    public final v75 z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x059c  */
    /* JADX WARN: Type inference failed for: r5v34, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v36, types: [ge2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ms8(Context context, lp0 lp0Var, pe2 pe2Var, sn2 sn2Var, cn2 cn2Var) {
        boolean z;
        ArrayList arrayListY;
        context.getClass();
        lp0Var.getClass();
        cn2Var.getClass();
        this.a = lp0Var;
        this.b = pe2Var;
        this.c = sn2Var;
        uk0 uk0Var = (uk0) lp0Var;
        String str = uk0Var.X;
        this.d = str;
        CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        key.getClass();
        Integer num = (Integer) uk0Var.h(key);
        int iIntValue = num != null ? num.intValue() : 2;
        this.e = iIntValue;
        this.f = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new LinkedHashMap();
        this.m = new ArrayList();
        this.n = new ArrayList();
        lp0.i.getClass();
        this.t = kp0.a(lp0Var);
        this.w = new ArrayList();
        this.x = j();
        this.y = b42.h.N(context);
        this.z = new v75((byte) 1);
        this.A = new jm8((byte) 9);
        this.B = new xi(lp0Var);
        this.C = new ia3(lp0Var);
        this.D = r55.E(lp0Var);
        CameraCharacteristics.Key key2 = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        key2.getClass();
        int[] iArr = (int[]) uk0Var.h(key2);
        if (iArr != null) {
            this.o = rt.t0(3, iArr);
            this.p = rt.t0(6, iArr);
            this.s = rt.t0(16, iArr);
            this.u = rt.t0(1, iArr);
        }
        boolean z2 = this.o;
        boolean z3 = this.p;
        sw8 sw8Var = x73.a;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ns8 ns8Var = new ns8();
        bp8 bp8Var = rs8.e;
        os8 os8Var = os8.q0;
        bp8 bp8Var2 = rs8.e;
        qs8 qs8Var = qs8.X;
        ns8Var.a(jm8.b(qs8Var, os8Var, bp8Var2));
        arrayList3.add(ns8Var);
        ns8 ns8Var2 = new ns8();
        qs8 qs8Var2 = qs8.Z;
        ns8Var2.a(jm8.b(qs8Var2, os8Var, bp8Var2));
        arrayList3.add(ns8Var2);
        ns8 ns8Var3 = new ns8();
        qs8 qs8Var3 = qs8.Y;
        ns8Var3.a(jm8.b(qs8Var3, os8Var, bp8Var2));
        arrayList3.add(ns8Var3);
        ns8 ns8Var4 = new ns8();
        os8 os8Var2 = os8.j0;
        ns8Var4.a(jm8.b(qs8Var, os8Var2, bp8Var2));
        ns8Var4.a(jm8.b(qs8Var2, os8Var, bp8Var2));
        ns8 ns8VarG = um2.g(arrayList3, ns8Var4);
        ns8VarG.a(jm8.b(qs8Var3, os8Var2, bp8Var2));
        ns8VarG.a(jm8.b(qs8Var2, os8Var, bp8Var2));
        ns8 ns8VarG2 = um2.g(arrayList3, ns8VarG);
        ns8VarG2.a(jm8.b(qs8Var, os8Var2, bp8Var2));
        ns8VarG2.a(jm8.b(qs8Var, os8Var2, bp8Var2));
        ns8 ns8VarG3 = um2.g(arrayList3, ns8VarG2);
        ns8VarG3.a(jm8.b(qs8Var, os8Var2, bp8Var2));
        ns8VarG3.a(jm8.b(qs8Var3, os8Var2, bp8Var2));
        ns8 ns8VarG4 = um2.g(arrayList3, ns8VarG3);
        ns8VarG4.a(jm8.b(qs8Var, os8Var2, bp8Var2));
        ns8VarG4.a(jm8.b(qs8Var3, os8Var2, bp8Var2));
        ns8VarG4.a(jm8.b(qs8Var2, os8Var, bp8Var2));
        arrayList3.add(ns8VarG4);
        arrayList2.addAll(arrayList3);
        if (iIntValue == 0 || iIntValue == 1 || iIntValue == 3 || iIntValue == 4) {
            ArrayList arrayList4 = new ArrayList();
            ns8 ns8Var5 = new ns8();
            ns8Var5.a(jm8.b(qs8Var, os8Var2, bp8Var2));
            os8 os8Var3 = os8.p0;
            ns8Var5.a(jm8.b(qs8Var, os8Var3, bp8Var2));
            arrayList4.add(ns8Var5);
            ns8 ns8Var6 = new ns8();
            ns8Var6.a(jm8.b(qs8Var, os8Var2, bp8Var2));
            ns8Var6.a(jm8.b(qs8Var3, os8Var3, bp8Var2));
            ns8 ns8VarG5 = um2.g(arrayList4, ns8Var6);
            ns8VarG5.a(jm8.b(qs8Var3, os8Var2, bp8Var2));
            ns8VarG5.a(jm8.b(qs8Var3, os8Var3, rs8.e));
            ns8 ns8VarG6 = um2.g(arrayList4, ns8VarG5);
            u06.z(qs8Var, os8Var2, ns8VarG6, qs8Var, os8Var3);
            ns8 ns8VarH = u06.h(qs8Var2, os8Var3, ns8VarG6, arrayList4, ns8VarG6);
            u06.z(qs8Var, os8Var2, ns8VarH, qs8Var3, os8Var3);
            ns8 ns8VarH2 = u06.h(qs8Var2, os8Var3, ns8VarH, arrayList4, ns8VarH);
            u06.z(qs8Var3, os8Var2, ns8VarH2, qs8Var3, os8Var2);
            ns8VarH2.a(jm8.b(qs8Var2, os8Var, rs8.e));
            arrayList4.add(ns8VarH2);
            arrayList2.addAll(arrayList4);
        }
        if (iIntValue == 1 || iIntValue == 3) {
            ArrayList arrayList5 = new ArrayList();
            ns8 ns8Var7 = new ns8();
            u06.z(qs8Var, os8Var2, ns8Var7, qs8Var, os8Var);
            ns8 ns8VarG7 = um2.g(arrayList5, ns8Var7);
            u06.z(qs8Var, os8Var2, ns8VarG7, qs8Var3, os8Var);
            ns8 ns8VarG8 = um2.g(arrayList5, ns8VarG7);
            u06.z(qs8Var3, os8Var2, ns8VarG8, qs8Var3, os8Var);
            ns8 ns8VarG9 = um2.g(arrayList5, ns8VarG8);
            u06.z(qs8Var, os8Var2, ns8VarG9, qs8Var, os8Var2);
            ns8 ns8VarH3 = u06.h(qs8Var2, os8Var, ns8VarG9, arrayList5, ns8VarG9);
            os8 os8Var4 = os8.Z;
            u06.z(qs8Var3, os8Var4, ns8VarH3, qs8Var, os8Var2);
            ns8 ns8VarH4 = u06.h(qs8Var3, os8Var, ns8VarH3, arrayList5, ns8VarH3);
            u06.z(qs8Var3, os8Var4, ns8VarH4, qs8Var3, os8Var2);
            ns8VarH4.a(jm8.b(qs8Var3, os8Var, rs8.e));
            arrayList5.add(ns8VarH4);
            arrayList2.addAll(arrayList5);
        }
        qs8 qs8Var4 = qs8.i0;
        if (z2) {
            ArrayList arrayList6 = new ArrayList();
            ns8 ns8Var8 = new ns8();
            ns8 ns8VarH5 = u06.h(qs8Var4, os8Var, ns8Var8, arrayList6, ns8Var8);
            u06.z(qs8Var, os8Var2, ns8VarH5, qs8Var4, os8Var);
            ns8 ns8VarG10 = um2.g(arrayList6, ns8VarH5);
            u06.z(qs8Var3, os8Var2, ns8VarG10, qs8Var4, os8Var);
            ns8 ns8VarG11 = um2.g(arrayList6, ns8VarG10);
            u06.z(qs8Var, os8Var2, ns8VarG11, qs8Var, os8Var2);
            ns8 ns8VarH6 = u06.h(qs8Var4, os8Var, ns8VarG11, arrayList6, ns8VarG11);
            u06.z(qs8Var, os8Var2, ns8VarH6, qs8Var3, os8Var2);
            ns8 ns8VarH7 = u06.h(qs8Var4, os8Var, ns8VarH6, arrayList6, ns8VarH6);
            u06.z(qs8Var3, os8Var2, ns8VarH7, qs8Var3, os8Var2);
            ns8 ns8VarH8 = u06.h(qs8Var4, os8Var, ns8VarH7, arrayList6, ns8VarH7);
            u06.z(qs8Var, os8Var2, ns8VarH8, qs8Var2, os8Var);
            ns8 ns8VarH9 = u06.h(qs8Var4, os8Var, ns8VarH8, arrayList6, ns8VarH8);
            u06.z(qs8Var3, os8Var2, ns8VarH9, qs8Var2, os8Var);
            ns8VarH9.a(jm8.b(qs8Var4, os8Var, rs8.e));
            arrayList6.add(ns8VarH9);
            arrayList2.addAll(arrayList6);
        }
        if (z3 && iIntValue == 0) {
            ArrayList arrayList7 = new ArrayList();
            ns8 ns8Var9 = new ns8();
            u06.z(qs8Var, os8Var2, ns8Var9, qs8Var, os8Var);
            ns8 ns8VarG12 = um2.g(arrayList7, ns8Var9);
            u06.z(qs8Var, os8Var2, ns8VarG12, qs8Var3, os8Var);
            ns8 ns8VarG13 = um2.g(arrayList7, ns8VarG12);
            u06.z(qs8Var3, os8Var2, ns8VarG13, qs8Var3, os8Var);
            arrayList7.add(ns8VarG13);
            arrayList2.addAll(arrayList7);
        }
        if (iIntValue == 3) {
            ArrayList arrayList8 = new ArrayList();
            ns8 ns8Var10 = new ns8();
            ns8Var10.a(jm8.b(qs8Var, os8Var2, rs8.e));
            os8 os8Var5 = os8.Z;
            u06.z(qs8Var, os8Var5, ns8Var10, qs8Var3, os8Var);
            ns8 ns8VarH10 = u06.h(qs8Var4, os8Var, ns8Var10, arrayList8, ns8Var10);
            u06.z(qs8Var, os8Var2, ns8VarH10, qs8Var, os8Var5);
            u06.z(qs8Var2, os8Var, ns8VarH10, qs8Var4, os8Var);
            arrayList8.add(ns8VarH10);
            arrayList2.addAll(arrayList8);
        }
        arrayList.addAll(arrayList2);
        str.getClass();
        ArrayList arrayList9 = new ArrayList();
        if (cn2Var.a != null) {
            ns8 ns8Var11 = ExtraSupportedSurfaceCombinationsQuirk.a;
            String str2 = Build.DEVICE;
            if ("heroqltevzw".equalsIgnoreCase(str2) || "heroqltetmo".equalsIgnoreCase(str2)) {
                ArrayList arrayList10 = new ArrayList();
                arrayListY = arrayList10;
                if (tt3.o0(str, "1")) {
                    arrayList10.add(ExtraSupportedSurfaceCombinationsQuirk.a);
                    arrayListY = arrayList10;
                }
            } else {
                arrayListY = (kz7.D0() || kz7.E0()) ? r55.Y(ExtraSupportedSurfaceCombinationsQuirk.b) : ge2.X;
            }
            arrayList9.addAll(arrayListY);
        }
        List list = cn2Var.b;
        ArrayList arrayList11 = new ArrayList();
        for (Object obj : list) {
            String str3 = ((bn2) obj).a;
            if (str3 == null || tt3.o0(str3, str)) {
                arrayList11.add(obj);
            }
        }
        int size = arrayList11.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList11.get(i);
            i++;
            bn2 bn2Var = (bn2) obj2;
            arrayList9.add(bn2Var.b);
            if (o32.P(3, "CXCP")) {
                Log.d("CXCP", "Added extra surface combination for camera " + str + ": " + bn2Var.b);
            }
        }
        arrayList.addAll(arrayList9);
        if (this.s) {
            ArrayList arrayList12 = this.i;
            sw8 sw8Var2 = x73.a;
            ArrayList arrayList13 = new ArrayList();
            ns8 ns8Var12 = new ns8();
            bp8 bp8Var3 = rs8.e;
            os8 os8Var6 = os8.t0;
            ns8Var12.a(jm8.b(qs8Var3, os8Var6, rs8.e));
            os8 os8Var7 = os8.j0;
            ns8Var12.a(jm8.b(qs8Var, os8Var7, rs8.e));
            os8 os8Var8 = os8.p0;
            ns8 ns8VarH11 = u06.h(qs8Var, os8Var8, ns8Var12, arrayList13, ns8Var12);
            u06.z(qs8Var2, os8Var6, ns8VarH11, qs8Var, os8Var7);
            ns8 ns8VarH12 = u06.h(qs8Var, os8Var8, ns8VarH11, arrayList13, ns8VarH11);
            u06.z(qs8Var4, os8Var6, ns8VarH12, qs8Var, os8Var7);
            ns8 ns8VarH13 = u06.h(qs8Var, os8Var8, ns8VarH12, arrayList13, ns8VarH12);
            u06.z(qs8Var3, os8Var6, ns8VarH13, qs8Var, os8Var7);
            os8 os8Var9 = os8.q0;
            ns8 ns8VarH14 = u06.h(qs8Var2, os8Var9, ns8VarH13, arrayList13, ns8VarH13);
            u06.z(qs8Var2, os8Var6, ns8VarH14, qs8Var, os8Var7);
            ns8 ns8VarH15 = u06.h(qs8Var2, os8Var9, ns8VarH14, arrayList13, ns8VarH14);
            u06.z(qs8Var4, os8Var6, ns8VarH15, qs8Var, os8Var7);
            ns8 ns8VarH16 = u06.h(qs8Var2, os8Var9, ns8VarH15, arrayList13, ns8VarH15);
            u06.z(qs8Var3, os8Var6, ns8VarH16, qs8Var, os8Var7);
            ns8 ns8VarH17 = u06.h(qs8Var3, os8Var9, ns8VarH16, arrayList13, ns8VarH16);
            u06.z(qs8Var2, os8Var6, ns8VarH17, qs8Var, os8Var7);
            ns8 ns8VarH18 = u06.h(qs8Var3, os8Var9, ns8VarH17, arrayList13, ns8VarH17);
            u06.z(qs8Var4, os8Var6, ns8VarH18, qs8Var, os8Var7);
            ns8 ns8VarH19 = u06.h(qs8Var3, os8Var9, ns8VarH18, arrayList13, ns8VarH18);
            u06.z(qs8Var3, os8Var6, ns8VarH19, qs8Var, os8Var7);
            ns8 ns8VarH20 = u06.h(qs8Var4, os8Var9, ns8VarH19, arrayList13, ns8VarH19);
            u06.z(qs8Var2, os8Var6, ns8VarH20, qs8Var, os8Var7);
            ns8 ns8VarH21 = u06.h(qs8Var4, os8Var9, ns8VarH20, arrayList13, ns8VarH20);
            u06.z(qs8Var4, os8Var6, ns8VarH21, qs8Var, os8Var7);
            ns8VarH21.a(jm8.b(qs8Var4, os8Var9, rs8.e));
            arrayList13.add(ns8VarH21);
            arrayList12.addAll(arrayList13);
        }
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
        this.q = zHasSystemFeature;
        if (zHasSystemFeature) {
            ArrayList arrayList14 = this.f;
            sw8 sw8Var3 = x73.a;
            ArrayList arrayList15 = new ArrayList();
            ns8 ns8Var13 = new ns8();
            bp8 bp8Var4 = rs8.e;
            os8 os8Var10 = os8.m0;
            ns8 ns8VarH22 = u06.h(qs8Var3, os8Var10, ns8Var13, arrayList15, ns8Var13);
            ns8 ns8VarH23 = u06.h(qs8Var, os8Var10, ns8VarH22, arrayList15, ns8VarH22);
            ns8 ns8VarH24 = u06.h(qs8Var2, os8Var10, ns8VarH23, arrayList15, ns8VarH23);
            os8 os8Var11 = os8.i0;
            u06.z(qs8Var3, os8Var11, ns8VarH24, qs8Var2, os8Var10);
            ns8 ns8VarG14 = um2.g(arrayList15, ns8VarH24);
            u06.z(qs8Var, os8Var11, ns8VarG14, qs8Var2, os8Var10);
            ns8 ns8VarG15 = um2.g(arrayList15, ns8VarG14);
            u06.z(qs8Var3, os8Var11, ns8VarG15, qs8Var3, os8Var10);
            ns8 ns8VarG16 = um2.g(arrayList15, ns8VarG15);
            u06.z(qs8Var3, os8Var11, ns8VarG16, qs8Var, os8Var10);
            ns8 ns8VarG17 = um2.g(arrayList15, ns8VarG16);
            u06.z(qs8Var, os8Var11, ns8VarG17, qs8Var3, os8Var10);
            ns8 ns8VarG18 = um2.g(arrayList15, ns8VarG17);
            u06.z(qs8Var, os8Var11, ns8VarG18, qs8Var, os8Var10);
            arrayList15.add(ns8VarG18);
            arrayList14.addAll(arrayList15);
        }
        if (this.B.Y) {
            ArrayList arrayList16 = this.m;
            sw8 sw8Var4 = x73.a;
            ns8 ns8Var14 = new ns8();
            bp8 bp8Var5 = rs8.e;
            os8 os8Var12 = os8.q0;
            ns8Var14.a(jm8.b(qs8Var, os8Var12, rs8.e));
            ns8 ns8Var15 = new ns8();
            ns8Var15.a(jm8.b(qs8Var3, os8Var12, rs8.e));
            ns8 ns8Var16 = new ns8();
            os8 os8Var13 = os8.j0;
            ns8Var16.a(jm8.b(qs8Var, os8Var13, rs8.e));
            ns8Var16.a(jm8.b(qs8Var2, os8Var12, rs8.e));
            ns8 ns8Var17 = new ns8();
            ns8Var17.a(jm8.b(qs8Var, os8Var13, rs8.e));
            ns8Var17.a(jm8.b(qs8Var3, os8Var12, rs8.e));
            ns8 ns8Var18 = new ns8();
            ns8Var18.a(jm8.b(qs8Var3, os8Var13, rs8.e));
            ns8Var18.a(jm8.b(qs8Var3, os8Var12, rs8.e));
            ns8 ns8Var19 = new ns8();
            ns8Var19.a(jm8.b(qs8Var, os8Var13, rs8.e));
            os8 os8Var14 = os8.p0;
            ns8Var19.a(jm8.b(qs8Var, os8Var14, rs8.e));
            ns8 ns8Var20 = new ns8();
            u06.z(qs8Var, os8Var13, ns8Var20, qs8Var, os8Var14);
            ns8Var20.a(jm8.b(qs8Var3, os8Var14, rs8.e));
            ns8 ns8Var21 = new ns8();
            u06.z(qs8Var, os8Var13, ns8Var21, qs8Var, os8Var14);
            ns8Var21.a(jm8.b(qs8Var2, os8Var14, rs8.e));
            arrayList16.addAll(r55.Z(ns8Var14, ns8Var15, ns8Var16, ns8Var17, ns8Var18, ns8Var19, ns8Var20, ns8Var21));
        }
        if (this.t) {
            ArrayList arrayList17 = this.j;
            sw8 sw8Var5 = x73.a;
            ArrayList arrayList18 = new ArrayList();
            ns8 ns8Var22 = new ns8();
            bp8 bp8Var6 = rs8.e;
            os8 os8Var15 = os8.m0;
            ns8 ns8VarH25 = u06.h(qs8Var, os8Var15, ns8Var22, arrayList18, ns8Var22);
            ns8 ns8VarH26 = u06.h(qs8Var3, os8Var15, ns8VarH25, arrayList18, ns8VarH25);
            ns8VarH26.a(jm8.b(qs8Var, os8Var15, rs8.e));
            os8 os8Var16 = os8.q0;
            ns8 ns8VarH27 = u06.h(qs8Var2, os8Var16, ns8VarH26, arrayList18, ns8VarH26);
            u06.z(qs8Var3, os8Var15, ns8VarH27, qs8Var2, os8Var16);
            ns8 ns8VarG19 = um2.g(arrayList18, ns8VarH27);
            u06.z(qs8Var, os8Var15, ns8VarG19, qs8Var3, os8Var16);
            ns8 ns8VarG20 = um2.g(arrayList18, ns8VarG19);
            u06.z(qs8Var3, os8Var15, ns8VarG20, qs8Var3, os8Var16);
            ns8 ns8VarG21 = um2.g(arrayList18, ns8VarG20);
            os8 os8Var17 = os8.j0;
            u06.z(qs8Var, os8Var17, ns8VarG21, qs8Var, os8Var15);
            ns8 ns8VarG22 = um2.g(arrayList18, ns8VarG21);
            u06.z(qs8Var3, os8Var17, ns8VarG22, qs8Var, os8Var15);
            ns8 ns8VarG23 = um2.g(arrayList18, ns8VarG22);
            u06.z(qs8Var, os8Var17, ns8VarG23, qs8Var3, os8Var15);
            ns8 ns8VarG24 = um2.g(arrayList18, ns8VarG23);
            u06.z(qs8Var3, os8Var17, ns8VarG24, qs8Var3, os8Var15);
            arrayList18.add(ns8VarG24);
            arrayList17.addAll(arrayList18);
        }
        i30 i30Var = cp8.a;
        lp0 lp0Var2 = this.a;
        lp0Var2.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 33) {
            z = false;
        } else {
            CameraCharacteristics.Key key3 = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
            key3.getClass();
            long[] jArr = (long[]) ((uk0) lp0Var2).h(key3);
            if (jArr != null && jArr.length != 0) {
                z = true;
            }
        }
        this.r = z;
        if (z && i2 >= 33) {
            ArrayList arrayList19 = this.h;
            sw8 sw8Var6 = x73.a;
            ns8 ns8Var23 = new ns8();
            bp8 bp8Var7 = rs8.e;
            os8 os8Var18 = os8.m0;
            bp8 bp8Var8 = bp8.PREVIEW_VIDEO_STILL;
            ns8Var23.a(jm8.b(qs8Var, os8Var18, bp8Var8));
            ns8 ns8Var24 = new ns8();
            ns8Var24.a(jm8.b(qs8Var3, os8Var18, bp8Var8));
            ns8 ns8Var25 = new ns8();
            os8 os8Var19 = os8.p0;
            bp8 bp8Var9 = bp8.VIDEO_RECORD;
            ns8Var25.a(jm8.b(qs8Var, os8Var19, bp8Var9));
            ns8 ns8Var26 = new ns8();
            ns8Var26.a(jm8.b(qs8Var3, os8Var19, bp8Var9));
            ns8 ns8Var27 = new ns8();
            os8 os8Var20 = os8.q0;
            bp8 bp8Var10 = bp8.STILL_CAPTURE;
            ns8Var27.a(jm8.b(qs8Var2, os8Var20, bp8Var10));
            ns8 ns8Var28 = new ns8();
            ns8Var28.a(jm8.b(qs8Var3, os8Var20, bp8Var10));
            ns8 ns8Var29 = new ns8();
            os8 os8Var21 = os8.j0;
            bp8 bp8Var11 = bp8.PREVIEW;
            ns8Var29.a(jm8.b(qs8Var, os8Var21, bp8Var11));
            ns8Var29.a(jm8.b(qs8Var2, os8Var20, bp8Var10));
            ns8 ns8Var30 = new ns8();
            ns8Var30.a(jm8.b(qs8Var, os8Var21, bp8Var11));
            ns8Var30.a(jm8.b(qs8Var3, os8Var20, bp8Var10));
            ns8 ns8Var31 = new ns8();
            ns8Var31.a(jm8.b(qs8Var, os8Var21, bp8Var11));
            ns8Var31.a(jm8.b(qs8Var, os8Var19, bp8Var9));
            ns8 ns8Var32 = new ns8();
            ns8Var32.a(jm8.b(qs8Var, os8Var21, bp8Var11));
            ns8Var32.a(jm8.b(qs8Var3, os8Var19, bp8Var9));
            ns8 ns8Var33 = new ns8();
            ns8Var33.a(jm8.b(qs8Var, os8Var21, bp8Var11));
            ns8Var33.a(jm8.b(qs8Var3, os8Var21, bp8Var11));
            ns8 ns8Var34 = new ns8();
            ns8Var34.a(jm8.b(qs8Var, os8Var21, bp8Var11));
            ns8Var34.a(jm8.b(qs8Var, os8Var19, bp8Var9));
            ns8Var34.a(jm8.b(qs8Var2, os8Var19, bp8Var10));
            ns8 ns8Var35 = new ns8();
            ns8Var35.a(jm8.b(qs8Var, os8Var21, bp8Var11));
            ns8Var35.a(jm8.b(qs8Var3, os8Var19, bp8Var9));
            ns8Var35.a(jm8.b(qs8Var2, os8Var19, bp8Var10));
            ns8 ns8Var36 = new ns8();
            ns8Var36.a(jm8.b(qs8Var, os8Var21, bp8Var11));
            ns8Var36.a(jm8.b(qs8Var3, os8Var21, bp8Var11));
            ns8Var36.a(jm8.b(qs8Var2, os8Var20, bp8Var10));
            arrayList19.addAll(r55.Z(ns8Var23, ns8Var24, ns8Var25, ns8Var26, ns8Var27, ns8Var28, ns8Var29, ns8Var30, ns8Var31, ns8Var32, ns8Var33, ns8Var34, ns8Var35, ns8Var36));
        }
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Range c(Range range, int i, Range[] rangeArr) {
        Range range2 = z30.h;
        if (tt3.o0(range, range2)) {
            range2.getClass();
            return range2;
        }
        if (rangeArr == null) {
            range2.getClass();
            return range2;
        }
        Object lower = range.getLower();
        lower.getClass();
        Integer numValueOf = Integer.valueOf(Math.min(((Number) lower).intValue(), i));
        Object upper = range.getUpper();
        upper.getClass();
        Range range3 = new Range(numValueOf, Integer.valueOf(Math.min(((Number) upper).intValue(), i)));
        int length = rangeArr.length;
        int i2 = 0;
        int iH = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            Range range4 = rangeArr[i2];
            if (i >= ((Number) range4.getLower()).intValue()) {
                if (tt3.o0(range2, z30.h)) {
                    range2 = range4;
                }
                if (range4.equals(range3)) {
                    range2 = range4;
                    break;
                }
                try {
                    Range rangeIntersect = range4.intersect(range3);
                    rangeIntersect.getClass();
                    int iH2 = h(rangeIntersect);
                    if (iH == 0) {
                        range2 = range4;
                        iH = iH2;
                    } else if (iH2 >= iH) {
                        range2.getClass();
                        Range rangeIntersect2 = range2.intersect(range3);
                        rangeIntersect2.getClass();
                        double dH = h(rangeIntersect2);
                        Range rangeIntersect3 = range4.intersect(range3);
                        rangeIntersect3.getClass();
                        double dH2 = h(rangeIntersect3);
                        double dH3 = dH2 / h(range4);
                        double dH4 = dH / h(range2);
                        if (dH2 > dH) {
                            if (dH3 >= 0.5d || dH3 >= dH4) {
                                range2 = range4;
                            }
                            Range rangeIntersect4 = range3.intersect(range2);
                            rangeIntersect4.getClass();
                            iH = h(rangeIntersect4);
                        } else if (dH2 == dH) {
                            if (dH3 > dH4 || (dH3 == dH4 && ((Number) range4.getLower()).intValue() > ((Number) range2.getLower()).intValue())) {
                                range2 = range4;
                            }
                            Range rangeIntersect42 = range3.intersect(range2);
                            rangeIntersect42.getClass();
                            iH = h(rangeIntersect42);
                        } else {
                            if (dH4 < 0.5d && dH3 > dH4) {
                            }
                            Range rangeIntersect422 = range3.intersect(range2);
                            rangeIntersect422.getClass();
                            iH = h(rangeIntersect422);
                        }
                    }
                } catch (IllegalArgumentException unused) {
                    if (iH == 0) {
                        int iG = g(range4, range3);
                        range2.getClass();
                        if (iG < g(range2, range3) || (g(range4, range3) == g(range2, range3) && (((Number) range4.getLower()).intValue() > ((Number) range2.getUpper()).intValue() || h(range4) < h(range2)))) {
                            range2 = range4;
                        }
                    }
                }
            }
            i2++;
        }
        range2.getClass();
        return range2;
    }

    public static Size e(StreamConfigurationMap streamConfigurationMap, int i, boolean z, Rational rational) {
        Object tg7Var;
        Object outputSizes;
        try {
            if (i == 34) {
                if (streamConfigurationMap != null) {
                    outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
                }
                outputSizes = null;
            } else {
                if (streamConfigurationMap != null) {
                    outputSizes = streamConfigurationMap.getOutputSizes(i);
                }
                outputSizes = null;
            }
            tg7Var = outputSizes;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        Size[] sizeArr = (Size[]) tg7Var;
        if (sizeArr == null) {
            sizeArr = null;
        } else if (rational != null) {
            ArrayList arrayList = new ArrayList();
            for (Size size : sizeArr) {
                if (vw.a(rational, size)) {
                    arrayList.add(size);
                }
            }
            sizeArr = (Size[]) arrayList.toArray(new Size[0]);
        }
        if (sizeArr == null || sizeArr.length == 0) {
            return null;
        }
        xc1 xc1Var = new xc1(false);
        List listAsList = Arrays.asList(sizeArr);
        listAsList.getClass();
        Size size2 = (Size) Collections.max(listAsList, xc1Var);
        Size size3 = p68.a;
        if (z) {
            Size[] highResolutionOutputSizes = streamConfigurationMap != null ? streamConfigurationMap.getHighResolutionOutputSizes(i) : null;
            if (highResolutionOutputSizes != null && highResolutionOutputSizes.length != 0) {
                List listAsList2 = Arrays.asList(highResolutionOutputSizes);
                listAsList2.getClass();
                size3 = (Size) Collections.max(listAsList2, xc1Var);
            }
        }
        return (Size) Collections.max(r55.Z(size2, size3), xc1Var);
    }

    public static int g(Range range, Range range2) {
        if (range.contains((Range) range2.getUpper()) || range.contains((Range) range2.getLower())) {
            qi0.n("Ranges must not intersect");
            return 0;
        }
        if (((Number) range.getLower()).intValue() > ((Number) range2.getUpper()).intValue()) {
            int iIntValue = ((Number) range.getLower()).intValue();
            Object upper = range2.getUpper();
            upper.getClass();
            return iIntValue - ((Number) upper).intValue();
        }
        int iIntValue2 = ((Number) range2.getLower()).intValue();
        Object upper2 = range.getUpper();
        upper2.getClass();
        return iIntValue2 - ((Number) upper2).intValue();
    }

    public static int h(Range range) {
        int iIntValue = ((Number) range.getUpper()).intValue();
        Object lower = range.getLower();
        lower.getClass();
        return (iIntValue - ((Number) lower).intValue()) + 1;
    }

    public static Range n(Range range, Range range2, boolean z) {
        Range range3 = z30.h;
        if (tt3.o0(range2, range3) && tt3.o0(range, range3)) {
            range3.getClass();
            return range3;
        }
        if (tt3.o0(range2, range3)) {
            return range;
        }
        if (!tt3.o0(range, range3)) {
            if (z) {
                d6.w("All targetFrameRate should be the same if strict fps is required", tt3.o0(range, range2));
                return range;
            }
            try {
                Range rangeIntersect = range2.intersect(range);
                rangeIntersect.getClass();
                return rangeIntersect;
            } catch (IllegalArgumentException unused) {
            }
        }
        return range2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(ls8 ls8Var, ArrayList arrayList, Map map, List list, List list2) {
        boolean z;
        Integer num;
        boolean z2;
        mt9 mt9Var;
        String str;
        ArrayList arrayList2;
        boolean z3;
        List list3;
        boolean z4;
        boolean z5;
        Size size;
        mt9 mt9Var2;
        Integer num2;
        mt9 mt9Var3 = ls8Var.d;
        boolean z6 = ls8Var.h;
        LinkedHashMap linkedHashMap = this.l;
        boolean zContainsKey = linkedHashMap.containsKey(ls8Var);
        mt9 mt9Var4 = mt9.h0;
        mt9 mt9Var5 = mt9.i0;
        if (zContainsKey) {
            Object obj = linkedHashMap.get(ls8Var);
            obj.getClass();
            list3 = (List) obj;
            num = 2;
            z2 = z6;
            mt9Var = mt9Var4;
            str = "Required value was null.";
            z4 = 0;
        } else {
            ArrayList arrayList3 = new ArrayList();
            int i = ls8Var.a;
            if (z6) {
                sw8 sw8Var = x73.a;
                lp0 lp0Var = this.a;
                lp0Var.getClass();
                mt9Var3.getClass();
                z = false;
                ArrayList arrayList4 = new ArrayList();
                if (Build.VERSION.SDK_INT >= 35) {
                    CameraCharacteristics.Key key = CameraCharacteristics.INFO_SESSION_CONFIGURATION_QUERY_VERSION;
                    key.getClass();
                    Object objH = ((uk0) lp0Var).h(key);
                    if (objH == null) {
                        qi0.n("Required value was null.");
                        return false;
                    }
                    int iIntValue = ((Number) objH).intValue();
                    if (iIntValue >= 35 && mt9Var3 != mt9Var4) {
                        arrayList4.addAll((List) x73.a.getValue());
                    }
                    if (iIntValue >= 36 && mt9Var3 != mt9Var5) {
                        arrayList4.addAll((List) x73.b.getValue());
                    }
                }
                arrayList3.addAll(arrayList4);
                num = 2;
                z2 = z6;
                mt9Var = mt9Var4;
                str = "Required value was null.";
            } else {
                z = false;
                z = false;
                z = false;
                z = false;
                z = false;
                z = false;
                z3 = false;
                z = false;
                z = false;
                if (ls8Var.e) {
                    ArrayList arrayList5 = this.n;
                    if (arrayList5.isEmpty()) {
                        sw8 sw8Var2 = x73.a;
                        ArrayList arrayList6 = new ArrayList();
                        ns8 ns8Var = new ns8();
                        bp8 bp8Var = rs8.e;
                        z2 = z6;
                        os8 os8Var = os8.q0;
                        str = "Required value was null.";
                        bp8 bp8Var2 = rs8.e;
                        mt9Var = mt9Var4;
                        qs8 qs8Var = qs8.h0;
                        num = 2;
                        ns8Var.a(jm8.b(qs8Var, os8Var, bp8Var2));
                        arrayList6.add(ns8Var);
                        ns8 ns8Var2 = new ns8();
                        ns8Var2.a(jm8.b(qs8.X, os8.j0, bp8Var2));
                        ns8Var2.a(jm8.b(qs8Var, os8Var, bp8Var2));
                        arrayList6.add(ns8Var2);
                        arrayList5.addAll(arrayList6);
                    } else {
                        num = 2;
                        z2 = z6;
                        mt9Var = mt9Var4;
                        str = "Required value was null.";
                    }
                    if (i == 0) {
                        arrayList3.addAll(arrayList5);
                    }
                } else {
                    num = 2;
                    z2 = z6;
                    mt9Var = mt9Var4;
                    str = "Required value was null.";
                    if (ls8Var.f) {
                        ArrayList arrayList7 = this.k;
                        if (arrayList7.isEmpty()) {
                            ia3 ia3Var = this.C;
                            if (((Boolean) ia3Var.b.getValue()).booleanValue()) {
                                arrayList7.clear();
                                Size size2 = (Size) ia3Var.c.getValue();
                                if (size2 != null) {
                                    e40 e40VarM = m(34);
                                    sw8 sw8Var3 = x73.a;
                                    ArrayList arrayList8 = new ArrayList();
                                    bp8 bp8Var3 = rs8.e;
                                    rs8 rs8VarL = jm8.l(34, size2, e40VarM, 0, ps8.Y, rs8.e);
                                    ns8 ns8Var3 = new ns8();
                                    ns8Var3.a(rs8VarL);
                                    arrayList8.add(ns8Var3);
                                    ns8 ns8Var4 = new ns8();
                                    ns8Var4.a(rs8VarL);
                                    ns8Var4.a(rs8VarL);
                                    arrayList8.add(ns8Var4);
                                    arrayList7.addAll(arrayList8);
                                }
                            }
                        }
                        arrayList3.addAll(arrayList7);
                    } else {
                        int i2 = ls8Var.b;
                        if (i2 == 8) {
                            if (i != 1) {
                                ArrayList arrayList9 = this.g;
                                if (i != 2) {
                                    if (mt9Var3 == mt9Var5) {
                                        arrayList9 = this.j;
                                    }
                                    arrayList3.addAll(arrayList9);
                                } else {
                                    arrayList3.addAll(this.i);
                                    arrayList3.addAll(arrayList9);
                                }
                            } else {
                                arrayList2 = this.f;
                                linkedHashMap.put(ls8Var, arrayList2);
                                list3 = arrayList2;
                                z4 = z3;
                            }
                        } else if (i2 == 10 && i == 0) {
                            arrayList3.addAll(this.m);
                        }
                    }
                }
            }
            arrayList2 = arrayList3;
            z3 = z;
            linkedHashMap.put(ls8Var, arrayList2);
            list3 = arrayList2;
            z4 = z3;
        }
        if (list3 == null || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (((ns8) it.next()).c(arrayList) != null) {
                    z5 = true;
                    break;
                }
            }
            z5 = z4;
        } else {
            z5 = z4;
        }
        if (!z5 || !z2) {
            return z5;
        }
        ky7 ky7Var = new ky7();
        int size3 = arrayList.size();
        int i3 = z4;
        int i4 = i3;
        while (i4 < size3) {
            Object obj2 = arrayList.get(i4);
            int i5 = i4 + 1;
            int i6 = i3 + 1;
            if (i3 < 0) {
                r55.l0();
                throw null;
            }
            rs8 rs8Var = (rs8) obj2;
            e40 e40VarM2 = m(rs8Var.d);
            LinkedHashMap linkedHashMap2 = e40VarM2.f;
            int i7 = rs8Var.d;
            os8 os8Var2 = rs8Var.b;
            int iOrdinal = os8Var2.ordinal();
            int i8 = size3;
            if (iOrdinal != 3) {
                switch (iOrdinal) {
                    case 9:
                        size = e40VarM2.e;
                        break;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        size = (Size) linkedHashMap2.get(Integer.valueOf(i7));
                        break;
                    case DictionaryEntry.READING /* 11 */:
                        size = (Size) linkedHashMap2.get(Integer.valueOf(i7));
                        break;
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                        size = (Size) linkedHashMap2.get(Integer.valueOf(i7));
                        break;
                    case 13:
                        size = (Size) e40VarM2.i.get(Integer.valueOf(i7));
                        break;
                    case 14:
                        qi0.p("Not supported config size");
                        return z4;
                    default:
                        size = os8Var2.Y;
                        break;
                }
            } else {
                size = e40VarM2.c;
            }
            size.getClass();
            im9 im9Var = (im9) list.get(((Number) list2.get(i3)).intValue());
            Object obj3 = map.get(rs8Var);
            if (obj3 == null) {
                qi0.n(str);
                return z4;
            }
            sb2 sb2Var = (sb2) obj3;
            im9Var.getClass();
            rn2 rn2Var = new rn2(im9Var.b(), size);
            sm9.Y.getClass();
            int iOrdinal2 = im9Var.o().ordinal();
            Class cls = (iOrdinal2 != 0 ? iOrdinal2 != 1 ? iOrdinal2 != 2 ? iOrdinal2 != 3 ? iOrdinal2 != 4 ? sm9.UNDEFINED : sm9.STREAM_SHARING : sm9.VIDEO_CAPTURE : sm9.IMAGE_ANALYSIS : sm9.PREVIEW : sm9.IMAGE_CAPTURE).X;
            if (cls != null) {
                rn2Var.j = cls;
            }
            hy7 hy7VarD = hy7.d(im9Var, size);
            cd9 cd9Var = hy7VarD.b;
            hy7VarD.b(rn2Var, sb2Var, null, -1);
            Range range = ls8Var.i;
            Range range2 = !tt3.o0(range, z30.h) ? range : null;
            if (range2 == null) {
                range2 = xx2.a;
            }
            ((mq5) cd9Var.h0).y(ut0.f, range2);
            if (mt9Var3 == mt9Var5) {
                num2 = num;
                ((mq5) cd9Var.h0).y(im9.c0, num2);
                mt9Var2 = mt9Var;
            } else {
                mt9Var2 = mt9Var;
                num2 = num;
                if (mt9Var3 == mt9Var2) {
                    ((mq5) cd9Var.h0).y(im9.d0, num2);
                }
            }
            ky7Var.a(hy7VarD.c());
            d6.w("Cannot create a combined SessionConfig for feature combo after adding " + im9Var + " with " + rs8Var + " due to [" + (!ky7Var.m ? "Template is not set" : ky7Var.l.toString()) + "]; surfaceConfigList = " + arrayList + ", featureSettings = " + ls8Var + ", newUseCaseConfigs = " + list, ky7Var.c());
            mt9Var = mt9Var2;
            num = num2;
            size3 = i8;
            i4 = i5;
            i3 = i6;
        }
        ly7 ly7VarB = ky7Var.b();
        boolean zB = this.c.b(ly7VarB);
        List listB = ly7VarB.b();
        listB.getClass();
        Iterator it2 = listB.iterator();
        while (it2.hasNext()) {
            ((oz1) it2.next()).a();
        }
        return zB;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        Object tg7Var;
        Object outputSizes;
        Size sizeI;
        Size sizeC = this.y.c();
        try {
            Integer.parseInt(this.d);
            sizeI = i();
        } catch (NumberFormatException unused) {
        }
        if (sizeI == null) {
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.x.f.Y;
            if (streamConfigurationMap != null) {
                try {
                    outputSizes = streamConfigurationMap.getOutputSizes(MediaRecorder.class);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
            } else {
                outputSizes = null;
            }
            tg7Var = outputSizes;
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            Size[] sizeArr = (Size[]) tg7Var;
            if (sizeArr == null) {
                sizeI = null;
                if (sizeI == null) {
                    sizeI = p68.c;
                    sizeI.getClass();
                }
            } else {
                Arrays.sort(sizeArr, new xc1(true));
                for (Size size : sizeArr) {
                    int width = size.getWidth();
                    Size size2 = p68.e;
                    if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                        sizeI = size;
                        break;
                    }
                }
                sizeI = null;
                if (sizeI == null) {
                }
            }
        }
        this.v = new e40(p68.b, new LinkedHashMap(), sizeC, new LinkedHashMap(), sizeI, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap());
    }

    public final int d(int i, Size size, boolean z, int i2) {
        long jV;
        int iIntValue = 0;
        if (!z) {
            ln8 ln8VarJ = j();
            size.getClass();
            try {
                jV = ln8VarJ.f.v(i, size);
            } catch (RuntimeException e) {
                if (o32.P(5, "CXCP")) {
                    Log.w("CXCP", "Unable to get min frame duration for format = " + i + " and size = " + size, e);
                }
                jV = 0;
            }
            if (jV > 0) {
                iIntValue = (int) ((1.0E9d / jV) + 0.5d);
            } else if (!this.u) {
                iIntValue = Integer.MAX_VALUE;
            } else if (o32.P(5, "CXCP")) {
                Log.w("CXCP", "minFrameDuration: " + jV + " is invalid for imageFormat = " + i + ", size = " + size);
            }
        } else {
            if (i != 34) {
                qi0.p("Check failed.");
                return 0;
            }
            ia3 ia3Var = this.C;
            ia3Var.getClass();
            size.getClass();
            List listC = ia3Var.c(size);
            if (listC.isEmpty()) {
                listC = null;
            }
            if (listC == null) {
                o32.e0("HighSpeedResolver", "No supported high speed  fps for " + size);
            } else {
                Iterator it = listC.iterator();
                if (!it.hasNext()) {
                    ju1.p();
                    return 0;
                }
                Integer num = (Integer) ((Range) it.next()).getUpper();
                while (it.hasNext()) {
                    Integer num2 = (Integer) ((Range) it.next()).getUpper();
                    if (num.compareTo(num2) < 0) {
                        num = num2;
                    }
                }
                num.getClass();
                iIntValue = num.intValue();
            }
        }
        return Math.min(i2, iIntValue);
    }

    public final List f(ls8 ls8Var, ArrayList arrayList, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        boolean z;
        ArrayList arrayList2;
        List list;
        i30 i30Var = cp8.a;
        if (ls8Var.a != 0 || ls8Var.b != 8 || ls8Var.f) {
            return null;
        }
        ArrayList arrayList3 = this.h;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            List listC = ((ns8) obj).c(arrayList);
            if (listC != null) {
                i30 i30Var2 = cp8.a;
                int size2 = listC.size();
                int i2 = 0;
                while (true) {
                    z = true;
                    if (i2 >= size2) {
                        arrayList2 = arrayList3;
                        break;
                    }
                    long j = ((rs8) listC.get(i2)).c.X;
                    boolean zContainsKey = linkedHashMap.containsKey(Integer.valueOf(i2));
                    km9 km9Var = km9.i0;
                    if (zContainsKey) {
                        d30 d30Var = (d30) linkedHashMap.get(Integer.valueOf(i2));
                        d30Var.getClass();
                        List list2 = d30Var.e;
                        arrayList2 = arrayList3;
                        if (list2.size() == 1) {
                            km9Var = (km9) list2.get(0);
                        }
                        km9Var.getClass();
                        if (!cp8.c(km9Var, j, list2)) {
                            break;
                        }
                        i2++;
                        arrayList3 = arrayList2;
                    } else {
                        arrayList2 = arrayList3;
                        if (!linkedHashMap2.containsKey(Integer.valueOf(i2))) {
                            throw new AssertionError("SurfaceConfig does not map to any use case");
                        }
                        Object obj2 = linkedHashMap2.get(Integer.valueOf(i2));
                        obj2.getClass();
                        im9 im9Var = (im9) obj2;
                        km9 km9VarO = im9Var.o();
                        km9VarO.getClass();
                        if (im9Var.o() == km9Var) {
                            list = (List) ((fo8) im9Var).d(fo8.Y);
                            list.getClass();
                        } else {
                            list = ge2.X;
                        }
                        if (!cp8.c(km9VarO, j, list)) {
                            break;
                        }
                        i2++;
                        arrayList3 = arrayList2;
                    }
                }
                z = false;
                sw8 sw8Var = new sw8(new w78(this, listC, (byte) 6));
                if (z && ((Boolean) sw8Var.getValue()).booleanValue()) {
                    return listC;
                }
                arrayList3 = arrayList2;
            }
        }
        return null;
    }

    public final Size i() {
        n30 n30VarB;
        Iterator it = r55.Z(1, 13, 10, 8, 12, 6, 5, 4).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            pe2 pe2Var = this.b;
            if (pe2Var.a(iIntValue) && (n30VarB = pe2Var.b(iIntValue)) != null) {
                List list = n30VarB.d;
                list.getClass();
                if (!list.isEmpty()) {
                    Object obj = list.get(0);
                    obj.getClass();
                    o30 o30Var = (o30) obj;
                    return new Size(o30Var.e, o30Var.f);
                }
            }
        }
        return null;
    }

    public final ln8 j() {
        CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
        key.getClass();
        lp0 lp0Var = this.a;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((uk0) lp0Var).h(key);
        if (streamConfigurationMap != null) {
            return new ln8(streamConfigurationMap, lp0Var);
        }
        qi0.n("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
        return null;
    }

    public final ArrayList k(int i, ArrayList arrayList, List list, List list2, ArrayList arrayList2, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, boolean z) {
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            d30 d30Var = (d30) obj;
            arrayList3.add(d30Var.a);
            linkedHashMap.put(Integer.valueOf(arrayList3.size() - 1), d30Var);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int i4 = i2 + 1;
            Size size2 = (Size) it.next();
            im9 im9Var = (im9) list2.get(((Number) arrayList2.get(i2)).intValue());
            int iB = im9Var.b();
            bp8 bp8VarN = im9Var.n();
            bp8 bp8Var = rs8.e;
            arrayList3.add(jm8.l(iB, size2, m(iB), i, z ? ps8.X : ps8.Y, bp8VarN));
            linkedHashMap2.put(Integer.valueOf(arrayList3.size() - 1), im9Var);
            i2 = i4;
        }
        return arrayList3;
    }

    public final e40 l() {
        e40 e40Var = this.v;
        if (e40Var != null) {
            return e40Var;
        }
        tt3.N0("surfaceSizeDefinition");
        throw null;
    }

    public final e40 m(int i) {
        Size sizeE;
        Integer numValueOf = Integer.valueOf(i);
        ArrayList arrayList = this.w;
        if (!arrayList.contains(numValueOf)) {
            LinkedHashMap linkedHashMap = l().b;
            Size size = p68.d;
            size.getClass();
            r(linkedHashMap, size, i);
            LinkedHashMap linkedHashMap2 = l().d;
            Size size2 = p68.f;
            size2.getClass();
            r(linkedHashMap2, size2, i);
            q(l().f, i, null);
            q(l().g, i, vw.a);
            q(l().h, i, vw.c);
            LinkedHashMap linkedHashMap3 = l().i;
            if (Build.VERSION.SDK_INT >= 31 && this.s) {
                CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION;
                key.getClass();
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((uk0) this.a).h(key);
                if (streamConfigurationMap != null && (sizeE = e(streamConfigurationMap, i, true, null)) != null) {
                    linkedHashMap3.put(Integer.valueOf(i), sizeE);
                }
            }
            arrayList.add(Integer.valueOf(i));
        }
        return l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x060f A[PHI: r9 r19 r23
      0x060f: PHI (r9v47 int) = (r9v46 int), (r9v46 int), (r9v54 int), (r9v56 int) binds: [B:182:0x05e4, B:184:0x05f0, B:190:0x05fd, B:193:0x060a] A[DONT_GENERATE, DONT_INLINE]
      0x060f: PHI (r19v7 boolean) = (r19v6 boolean), (r19v6 boolean), (r19v6 boolean), (r19v8 boolean) binds: [B:182:0x05e4, B:184:0x05f0, B:190:0x05fd, B:193:0x060a] A[DONT_GENERATE, DONT_INLINE]
      0x060f: PHI (r23v7 java.util.List) = (r23v6 java.util.List), (r23v6 java.util.List), (r23v9 java.util.List), (r23v10 java.util.List) binds: [B:182:0x05e4, B:184:0x05f0, B:190:0x05fd, B:193:0x060a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0930  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x09d7  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x09e0  */
    /* JADX WARN: Type inference failed for: r31v16 */
    /* JADX WARN: Type inference failed for: r31v17 */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r31v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v44, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pt8 o(ls8 ls8Var, ArrayList arrayList, Map map, List list, ArrayList arrayList2, LinkedHashMap linkedHashMap) {
        String str;
        ge2 ge2Var;
        String str2;
        boolean z;
        String str3;
        String str4;
        LinkedHashMap linkedHashMap2;
        lp0 lp0Var;
        LinkedHashMap linkedHashMap3;
        boolean z2;
        ge2 ge2Var2;
        ls8 ls8Var2;
        ArrayList arrayList3;
        String str5;
        LinkedHashMap linkedHashMap4;
        LinkedHashMap linkedHashMap5;
        List listF;
        int i;
        ls8 ls8Var3;
        ArrayList arrayList4;
        List list2;
        LinkedHashMap linkedHashMap6;
        lp0 lp0Var2;
        ?? r31;
        ia3 ia3Var;
        LinkedHashMap linkedHashMap7;
        LinkedHashMap linkedHashMap8;
        int i2;
        List list3;
        List list4;
        ArrayList arrayList5;
        int size;
        int i3;
        LinkedHashMap linkedHashMap9;
        boolean z3;
        boolean z4;
        int size2;
        int i4;
        Range[] rangeArrB;
        int i5;
        sb2 sb2Var;
        Size size3;
        LinkedHashMap linkedHashMap10;
        ArrayList arrayList6;
        Size sizeB;
        im9 im9Var;
        ms8 ms8Var = this;
        ls8 ls8Var4 = ls8Var;
        ArrayList arrayList7 = arrayList;
        ?? r7 = map;
        ArrayList arrayList8 = arrayList2;
        boolean z5 = ls8Var4.f;
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "resolveSpecsBySettings: featureSettings = " + ls8Var4);
        }
        boolean z6 = ls8Var4.g;
        Range range = ls8Var4.i;
        ge2 ge2Var3 = ge2.X;
        ps8 ps8Var = ps8.Y;
        String str6 = ms8Var.d;
        if (!z6) {
            ArrayList arrayList9 = new ArrayList();
            int size4 = arrayList7.size();
            for (int i6 = 0; i6 < size4; i6++) {
                arrayList9.add(((d30) arrayList7.get(i6)).a);
            }
            xc1 xc1Var = new xc1(false);
            Iterator it = r7.keySet().iterator();
            while (true) {
                Iterator it2 = it;
                if (it.hasNext()) {
                    ge2 ge2Var4 = ge2Var3;
                    im9Var = (im9) it2.next();
                    String str7 = str6;
                    List list5 = (List) r7.get(im9Var);
                    if (list5 == null || list5.isEmpty()) {
                        break;
                    }
                    Size size5 = (Size) Collections.min(list5, xc1Var);
                    int iB = im9Var.b();
                    bp8 bp8VarN = im9Var.n();
                    bp8 bp8Var = rs8.e;
                    size5.getClass();
                    arrayList9.add(jm8.l(iB, size5, ms8Var.m(iB), ls8Var4.a, ps8Var, bp8VarN));
                    it = it2;
                    ge2Var3 = ge2Var4;
                    str6 = str7;
                } else {
                    ge2Var = ge2Var3;
                    str2 = "CXCP";
                    z = z6;
                    str3 = ". New configs: ";
                    str = "No supported surface combination is found for camera device - Id : ";
                    str4 = str6;
                    if (!ms8Var.a(ls8Var4, arrayList9, he2.X, ge2Var3, ge2Var)) {
                        throw new IllegalArgumentException((str + str4 + ". May be attempting to bind too many use cases. Existing surfaces: " + arrayList7 + str3 + list + ". GroupableFeature settings: " + ls8Var4 + ".").toString());
                    }
                }
            }
            ju1.o("No available output size is found for ", im9Var, ".");
            return null;
        }
        str = "No supported surface combination is found for camera device - Id : ";
        ge2Var = ge2Var3;
        str2 = "CXCP";
        z = z6;
        str3 = ". New configs: ";
        str4 = str6;
        if (z5) {
            linkedHashMap2 = r7;
        } else {
            linkedHashMap2 = new LinkedHashMap();
            Iterator it3 = r7.keySet().iterator();
            Map map2 = r7;
            while (it3.hasNext()) {
                im9 im9Var2 = (im9) it3.next();
                ArrayList arrayList10 = new ArrayList();
                LinkedHashMap linkedHashMap11 = new LinkedHashMap();
                Object obj = map2.get(im9Var2);
                obj.getClass();
                for (Size size6 : (List) obj) {
                    Iterator it4 = it3;
                    int iB2 = im9Var2.b();
                    String str8 = str;
                    int iR = im9Var2.r(size6);
                    bp8 bp8VarN2 = im9Var2.n();
                    bp8 bp8Var2 = rs8.e;
                    String str9 = str4;
                    os8 os8Var = jm8.l(iB2, size6, ms8Var.m(iB2), ls8Var4.a, ls8Var4.h ? ps8.X : ps8Var, bp8VarN2).b;
                    String str10 = str3;
                    Range range2 = z30.h;
                    int iD = tt3.o0(range, range2) ? Integer.MAX_VALUE : ms8Var.d(iB2, size6, z5, iR);
                    if (!z || (os8Var != os8.u0 && (tt3.o0(range, range2) || iD >= ((Number) range.getUpper()).intValue()))) {
                        Set linkedHashSet = (Set) linkedHashMap11.get(os8Var);
                        if (linkedHashSet == null) {
                            linkedHashSet = new LinkedHashSet();
                            linkedHashMap11.put(os8Var, linkedHashSet);
                        }
                        if (!linkedHashSet.contains(Integer.valueOf(iD))) {
                            arrayList10.add(size6);
                            linkedHashSet.add(Integer.valueOf(iD));
                        }
                    }
                    str3 = str10;
                    it3 = it4;
                    str = str8;
                    str4 = str9;
                }
                linkedHashMap2.put(im9Var2, arrayList10);
                map2 = map;
            }
        }
        String str11 = str;
        String str12 = str4;
        String str13 = str3;
        ArrayList arrayList11 = new ArrayList();
        int size7 = arrayList8.size();
        int i7 = 0;
        while (true) {
            lp0Var = ms8Var.a;
            if (i7 >= size7) {
                break;
            }
            Object obj2 = arrayList8.get(i7);
            i7++;
            int iIntValue = ((Number) obj2).intValue();
            Object obj3 = linkedHashMap2.get(list.get(iIntValue));
            obj3.getClass();
            List<Size> list6 = (List) obj3;
            int iB3 = ((im9) list.get(iIntValue)).b();
            ms8Var.A.getClass();
            lp0Var.getClass();
            ln8 ln8Var = ms8Var.x;
            ln8Var.getClass();
            Rational rational = ((((Nexus4AndroidLTargetAspectRatioQuirk) w12.a().b(Nexus4AndroidLTargetAspectRatioQuirk.class)) == null && ((AspectRatioLegacyApi21Quirk) new lq0(lp0Var, ln8Var).a().b(AspectRatioLegacyApi21Quirk.class)) == null) || (size3 = (Size) ms8Var.m(256).f.get(256)) == null) ? null : new Rational(size3.getWidth(), size3.getHeight());
            if (rational == null) {
                arrayList6 = new ArrayList(list6);
                linkedHashMap10 = linkedHashMap2;
            } else {
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                for (Size size8 : list6) {
                    LinkedHashMap linkedHashMap12 = linkedHashMap2;
                    if (vw.a(rational, size8)) {
                        arrayList12.add(size8);
                    } else {
                        arrayList13.add(size8);
                    }
                    linkedHashMap2 = linkedHashMap12;
                }
                linkedHashMap10 = linkedHashMap2;
                arrayList13.addAll(0, arrayList12);
                arrayList6 = arrayList13;
            }
            bp8 bp8Var3 = rs8.e;
            qs8 qs8Var = (qs8) rs8.h.get(Integer.valueOf(iB3));
            if (qs8Var == null) {
                qs8Var = qs8.X;
            }
            v75 v75Var = ms8Var.z;
            v75Var.getClass();
            if (v75Var.a != null && (sizeB = ExtraCroppingQuirk.b(qs8Var)) != null) {
                ArrayList arrayList14 = new ArrayList();
                arrayList14.add(sizeB);
                int size9 = arrayList6.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj4 = arrayList6.get(i8);
                    i8++;
                    Size size10 = (Size) obj4;
                    if (!tt3.o0(size10, sizeB)) {
                        arrayList14.add(size10);
                    }
                }
                arrayList6 = arrayList14;
            }
            arrayList11.add(arrayList6);
            linkedHashMap2 = linkedHashMap10;
        }
        LinkedHashMap linkedHashMap13 = new LinkedHashMap();
        LinkedHashMap linkedHashMap14 = new LinkedHashMap();
        ia3 ia3Var2 = ms8Var.C;
        if (z5) {
            ia3Var2.getClass();
            if (arrayList11.isEmpty()) {
                ge2Var2 = ge2Var;
            } else {
                List listA = ia3.a(arrayList11);
                ?? arrayList15 = new ArrayList(j81.r0(listA, 10));
                Iterator it5 = listA.iterator();
                while (it5.hasNext()) {
                    Size size11 = (Size) it5.next();
                    int size12 = arrayList11.size();
                    LinkedHashMap linkedHashMap15 = linkedHashMap13;
                    ArrayList arrayList16 = new ArrayList(size12);
                    Iterator it6 = it5;
                    for (int i9 = 0; i9 < size12; i9++) {
                        arrayList16.add(size11);
                    }
                    arrayList15.add(arrayList16);
                    linkedHashMap13 = linkedHashMap15;
                    it5 = it6;
                }
                ge2Var2 = arrayList15;
            }
            linkedHashMap3 = linkedHashMap13;
            z2 = true;
        } else {
            linkedHashMap3 = linkedHashMap13;
            z2 = true;
            int size13 = arrayList11.size();
            int size14 = 1;
            int i10 = 0;
            while (i10 < size13) {
                Object obj5 = arrayList11.get(i10);
                i10++;
                size14 *= ((List) obj5).size();
            }
            if (size14 == 0) {
                qi0.n("Failed to find supported resolutions.");
                return null;
            }
            ?? arrayList17 = new ArrayList();
            for (int i11 = 0; i11 < size14; i11++) {
                arrayList17.add(new ArrayList());
            }
            int i12 = 0;
            int size15 = size14 / ((List) arrayList11.get(0)).size();
            int size16 = arrayList11.size();
            int i13 = size14;
            ge2Var2 = arrayList17;
            while (i12 < size16) {
                int i14 = size15;
                List list7 = (List) arrayList11.get(i12);
                LinkedHashMap linkedHashMap16 = linkedHashMap14;
                int i15 = 0;
                Object obj6 = ge2Var2;
                while (i15 < size14) {
                    ((List) obj6.get(i15)).add(list7.get((i15 % i13) / i14));
                    i15++;
                    obj6 = obj6;
                    size14 = size14;
                }
                ge2 ge2Var5 = obj6;
                int i16 = size14;
                if (i12 < arrayList11.size() - 1) {
                    size15 = i14 / ((List) arrayList11.get(i12 + 1)).size();
                    i13 = i14;
                } else {
                    size15 = i14;
                }
                i12++;
                linkedHashMap14 = linkedHashMap16;
                ge2Var2 = ge2Var5;
                size14 = i16;
            }
        }
        ge2 ge2Var6 = ge2Var2;
        LinkedHashMap linkedHashMap17 = linkedHashMap14;
        boolean zA = cp8.a(arrayList7, list);
        if (!ms8Var.r || zA) {
            ls8Var2 = ls8Var4;
            arrayList3 = arrayList7;
            str5 = str2;
            linkedHashMap4 = linkedHashMap3;
            linkedHashMap5 = linkedHashMap17;
            listF = null;
        } else {
            Iterator it7 = ge2Var6.iterator();
            listF = null;
            while (true) {
                if (!it7.hasNext()) {
                    ls8Var2 = ls8Var4;
                    arrayList3 = arrayList7;
                    linkedHashMap4 = linkedHashMap3;
                    linkedHashMap5 = linkedHashMap17;
                    break;
                }
                List list8 = (List) it7.next();
                ls8 ls8Var5 = ls8Var4;
                int i17 = ls8Var5.a;
                ArrayList arrayList18 = arrayList8;
                LinkedHashMap linkedHashMap18 = linkedHashMap17;
                ls8Var2 = ls8Var5;
                ArrayList arrayList19 = arrayList7;
                LinkedHashMap linkedHashMap19 = linkedHashMap3;
                ArrayList arrayListK = ms8Var.k(i17, arrayList19, list8, list, arrayList18, linkedHashMap19, linkedHashMap18, false);
                arrayList3 = arrayList19;
                linkedHashMap4 = linkedHashMap19;
                linkedHashMap5 = linkedHashMap18;
                listF = ms8Var.f(ls8Var2, arrayListK, linkedHashMap4, linkedHashMap5);
                if (listF != null) {
                    break;
                }
                linkedHashMap4.clear();
                linkedHashMap5.clear();
                linkedHashMap17 = linkedHashMap5;
                arrayList7 = arrayList3;
                ls8Var4 = ls8Var2;
                linkedHashMap3 = linkedHashMap4;
                arrayList8 = arrayList2;
            }
            str5 = str2;
            if (o32.P(3, str5)) {
                Log.d(str5, "orderedSurfaceConfigListForStreamUseCase = " + listF);
            }
        }
        int i18 = 0;
        int iMin = Integer.MAX_VALUE;
        for (int size17 = arrayList3.size(); i18 < size17; size17 = size17) {
            Object obj7 = arrayList3.get(i18);
            i18++;
            d30 d30Var = (d30) obj7;
            iMin = Math.min(iMin, ms8Var.d(d30Var.b, d30Var.c, z5, d30Var.j));
        }
        Iterator it8 = ge2Var6.iterator();
        List list9 = null;
        List list10 = null;
        int i19 = Integer.MAX_VALUE;
        int i20 = Integer.MAX_VALUE;
        boolean z7 = false;
        boolean z8 = false;
        while (true) {
            if (!it8.hasNext()) {
                ls8 ls8Var6 = ls8Var2;
                i = i19;
                ls8Var3 = ls8Var6;
                arrayList4 = arrayList2;
                list2 = listF;
                linkedHashMap6 = linkedHashMap5;
                lp0Var2 = lp0Var;
                r31 = z5;
                ia3Var = ia3Var2;
                linkedHashMap7 = linkedHashMap4;
                linkedHashMap8 = linkedHashMap;
                i2 = i20;
                list3 = list9;
                list4 = list10;
                break;
            }
            List list11 = (List) it8.next();
            int i21 = iMin;
            LinkedHashMap linkedHashMap20 = new LinkedHashMap();
            LinkedHashMap linkedHashMap21 = new LinkedHashMap();
            int i22 = i19;
            int i23 = ls8Var2.a;
            boolean z9 = ls8Var2.h;
            linkedHashMap6 = linkedHashMap5;
            i = i22;
            lp0Var2 = lp0Var;
            linkedHashMap7 = linkedHashMap4;
            int i24 = i20;
            ia3Var = ia3Var2;
            List list12 = list;
            List list13 = listF;
            ArrayList arrayListK2 = ms8Var.k(i23, arrayList3, list11, list12, arrayList2, linkedHashMap20, linkedHashMap21, z9);
            List<Size> list14 = list11;
            int iMin2 = i21;
            int i25 = 0;
            for (Size size18 : list14) {
                int i26 = i25 + 1;
                im9 im9Var3 = (im9) list12.get(((Number) arrayList2.get(i25)).intValue());
                iMin2 = Math.min(iMin2, ms8Var.d(im9Var3.b(), size18, z5, im9Var3.r(size18)));
                list12 = list;
                i25 = i26;
                list14 = list14;
            }
            List list15 = list14;
            boolean z10 = (tt3.o0(range, z30.h) || iMin2 >= i21 || iMin2 >= ((Number) range.getUpper()).intValue()) ? z2 : false;
            LinkedHashMap linkedHashMap22 = new LinkedHashMap();
            int size19 = arrayListK2.size();
            int i27 = 0;
            int i28 = 0;
            while (i27 < size19) {
                Object obj8 = arrayListK2.get(i27);
                int i29 = i27 + 1;
                int i30 = i28 + 1;
                if (i28 < 0) {
                    r55.l0();
                    throw null;
                }
                rs8 rs8Var = (rs8) obj8;
                ArrayList arrayList20 = arrayListK2;
                d30 d30Var2 = (d30) linkedHashMap20.get(Integer.valueOf(i28));
                if (d30Var2 == null || (sb2Var = d30Var2.d) == null) {
                    Object obj9 = linkedHashMap21.get(Integer.valueOf(i28));
                    i5 = iMin2;
                    Object obj10 = linkedHashMap.get(obj9);
                    if (obj10 == null) {
                        qi0.n("Required value was null.");
                        return null;
                    }
                    sb2Var = (sb2) obj10;
                } else {
                    i5 = iMin2;
                }
                linkedHashMap22.put(rs8Var, sb2Var);
                iMin2 = i5;
                arrayListK2 = arrayList20;
                i28 = i30;
                i27 = i29;
            }
            ArrayList arrayList21 = arrayListK2;
            int i31 = iMin2;
            boolean z11 = z10;
            list2 = list13;
            boolean z12 = z5;
            linkedHashMap8 = linkedHashMap;
            ms8Var = this;
            ls8Var3 = ls8Var;
            arrayList4 = arrayList2;
            g84 g84VarI = q42.I(fc4.Y, new dk((Object) this, (Object) ls8Var, (Object) arrayList21, (Object) linkedHashMap22, (Object) list, (Object) arrayList2, (byte) 18));
            if (z7 || !((Boolean) g84VarI.getValue()).booleanValue()) {
                if (list2 != null || z8 || ms8Var.f(ls8Var3, arrayList21, linkedHashMap20, linkedHashMap21) == null) {
                    int i32 = i;
                    ls8Var2 = ls8Var3;
                    i19 = i32;
                    arrayList3 = arrayList;
                    i20 = i24;
                } else {
                    if (i24 != Integer.MAX_VALUE && i24 >= i31) {
                        i20 = i24;
                    } else {
                        i20 = i31;
                        list10 = list15;
                    }
                    if (!z11) {
                        int i33 = i;
                        ls8Var2 = ls8Var3;
                        i19 = i33;
                        arrayList3 = arrayList;
                    } else {
                        if (z7) {
                            i2 = i31;
                            list3 = list9;
                            list4 = list15;
                            r31 = z12;
                            break;
                        }
                        int i34 = i;
                        ls8Var2 = ls8Var3;
                        i19 = i34;
                        arrayList3 = arrayList;
                        z8 = z2;
                        i20 = i31;
                        lp0Var = lp0Var2;
                        linkedHashMap4 = linkedHashMap7;
                        ia3Var2 = ia3Var;
                        z5 = z12 ? 1 : 0;
                        iMin = i21;
                        linkedHashMap5 = linkedHashMap6;
                        list10 = list15;
                        listF = list2;
                    }
                }
                lp0Var = lp0Var2;
                linkedHashMap4 = linkedHashMap7;
                ia3Var2 = ia3Var;
                z5 = z12 ? 1 : 0;
                iMin = i21;
                linkedHashMap5 = linkedHashMap6;
                listF = list2;
            } else {
                if (i == Integer.MAX_VALUE || i < i31) {
                    i = i31;
                    list9 = list15;
                }
                if (z11) {
                    if (z8) {
                        i = i31;
                        i2 = i24;
                        list4 = list10;
                        list3 = list15;
                        r31 = z12;
                        break;
                    }
                    z7 = z2;
                    i = i31;
                    list9 = list15;
                    if (list2 != null) {
                        int i322 = i;
                        ls8Var2 = ls8Var3;
                        i19 = i322;
                        arrayList3 = arrayList;
                        i20 = i24;
                        lp0Var = lp0Var2;
                        linkedHashMap4 = linkedHashMap7;
                        ia3Var2 = ia3Var;
                        z5 = z12 ? 1 : 0;
                        iMin = i21;
                        linkedHashMap5 = linkedHashMap6;
                    }
                    listF = list2;
                }
            }
        }
        js8 js8Var = (list3 != null && (!z || tt3.o0(range, z30.h) || (i != Integer.MAX_VALUE && i >= ((Number) range.getUpper()).intValue()))) ? new js8(list3, list4, i, i2, Integer.MAX_VALUE) : null;
        if (js8Var == null) {
            w57.i(str11, str12, " and Hardware level: ", ms8Var.e, ". May be the specified resolution is too large and not supported. Existing surfaces: ", arrayList, str13, list);
            return null;
        }
        int i35 = js8Var.c;
        List list16 = js8Var.a;
        if (o32.P(3, str5)) {
            Log.d(str5, "resolveSpecsBySettings: bestSizesAndFps = " + js8Var);
        }
        LinkedHashMap linkedHashMap23 = new LinkedHashMap();
        Range rangeC = z30.h;
        if (tt3.o0(range, rangeC)) {
            arrayList5 = arrayList4;
            ia3 ia3Var3 = ia3Var;
            if (r31 != 0) {
                rangeC = c(ia3.f, i35, ia3Var3.b(list16));
            }
        } else {
            if (r31 != 0) {
                rangeArrB = ia3Var.b(list16);
            } else {
                CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES;
                key.getClass();
                rangeArrB = (Range[]) ((uk0) lp0Var2).h(key);
            }
            arrayList5 = arrayList4;
            Range rangeC2 = c(range, i35, rangeArrB);
            if ((z || ls8Var3.j) && !rangeC2.equals(range)) {
                String string = Arrays.toString(rangeArrB);
                string.getClass();
                w57.i("Target FPS range ", range, " is not supported. Max FPS supported by the calculated best combination: ", i35, ". Calculated best FPS range for device: ", rangeC2, ". Device supported FPS ranges: ", string);
                return null;
            }
            rangeC = rangeC2;
        }
        Iterator it9 = list.iterator();
        int i36 = 0;
        while (it9.hasNext()) {
            int i37 = i36 + 1;
            im9 im9Var4 = (im9) it9.next();
            eb2 eb2VarA = z30.a((Size) list16.get(arrayList5.indexOf(Integer.valueOf(i36))));
            eb2VarA.h0 = Integer.valueOf((int) r31);
            Object obj11 = linkedHashMap8.get(im9Var4);
            if (obj11 == null) {
                qi0.p("Required value was null.");
                return null;
            }
            eb2VarA.Z = (sb2) obj11;
            i30 i30Var = cp8.a;
            im9Var4.getClass();
            mq5 mq5VarV = mq5.v();
            i30 i30Var2 = hm0.q0;
            if (im9Var4.g(i30Var2)) {
                mq5VarV.y(i30Var2, im9Var4.d(i30Var2));
            }
            i30 i30Var3 = im9.W;
            if (im9Var4.g(i30Var3)) {
                mq5VarV.y(i30Var3, im9Var4.d(i30Var3));
            }
            i30 i30Var4 = uj3.Y;
            if (im9Var4.g(i30Var4)) {
                mq5VarV.y(i30Var4, im9Var4.d(i30Var4));
            }
            i30 i30Var5 = bk3.q;
            if (im9Var4.g(i30Var5)) {
                mq5VarV.y(i30Var5, im9Var4.d(i30Var5));
            }
            eb2VarA.j0 = new hm0(mq5VarV, (byte) 22);
            eb2VarA.k0 = Boolean.valueOf(ls8Var3.c);
            if (!tt3.o0(rangeC, z30.h)) {
                if (rangeC == null) {
                    w57.e("Null expectedFrameRateRange");
                    return null;
                }
                eb2VarA.i0 = rangeC;
            }
            linkedHashMap23.put(im9Var4, eb2VarA.a());
            i36 = i37;
        }
        LinkedHashMap linkedHashMap24 = new LinkedHashMap();
        if (list2 != null) {
            List list17 = js8Var.b;
            if (i35 == js8Var.d) {
                int size20 = list16.size();
                list17.getClass();
                if (size20 == list17.size()) {
                    ArrayList arrayListZ1 = i81.z1(list16, list17);
                    if (arrayListZ1.isEmpty()) {
                        i30 i30Var6 = cp8.a;
                        lp0Var2.getClass();
                        if (Build.VERSION.SDK_INT >= 33) {
                            i30 i30Var7 = cp8.a;
                            size = list2.size();
                            i3 = 0;
                            while (i3 < size) {
                                List list18 = list2;
                                long j = ((rs8) list18.get(i3)).c.X;
                                LinkedHashMap linkedHashMap25 = linkedHashMap7;
                                if (linkedHashMap25.containsKey(Integer.valueOf(i3))) {
                                    d30 d30Var3 = (d30) linkedHashMap25.get(Integer.valueOf(i3));
                                    d30Var3.getClass();
                                    wg1 wg1Var = d30Var3.f;
                                    wg1Var.getClass();
                                    hm0 hm0VarB = cp8.b(wg1Var, Long.valueOf(j));
                                    if (hm0VarB != null) {
                                        eb2 eb2VarA2 = z30.a(d30Var3.c);
                                        eb2VarA2.h0 = Integer.valueOf(d30Var3.g);
                                        Range range3 = d30Var3.h;
                                        if (range3 == null) {
                                            w57.e("Null expectedFrameRateRange");
                                            return null;
                                        }
                                        eb2VarA2.i0 = range3;
                                        sb2 sb2Var2 = d30Var3.d;
                                        if (sb2Var2 == null) {
                                            w57.e("Null dynamicRange");
                                            return null;
                                        }
                                        eb2VarA2.Z = sb2Var2;
                                        eb2VarA2.j0 = hm0VarB;
                                        linkedHashMap24.put(d30Var3, eb2VarA2.a());
                                    }
                                    linkedHashMap9 = linkedHashMap6;
                                } else {
                                    linkedHashMap9 = linkedHashMap6;
                                    if (!linkedHashMap9.containsKey(Integer.valueOf(i3))) {
                                        throw new AssertionError("SurfaceConfig does not map to any use case");
                                    }
                                    Object obj12 = linkedHashMap9.get(Integer.valueOf(i3));
                                    obj12.getClass();
                                    im9 im9Var5 = (im9) obj12;
                                    z30 z30Var = (z30) linkedHashMap23.get(im9Var5);
                                    z30Var.getClass();
                                    wg1 wg1Var2 = z30Var.f;
                                    wg1Var2.getClass();
                                    hm0 hm0VarB2 = cp8.b(wg1Var2, Long.valueOf(j));
                                    if (hm0VarB2 != null) {
                                        eb2 eb2VarB = z30Var.b();
                                        eb2VarB.j0 = hm0VarB2;
                                        linkedHashMap23.put(im9Var5, eb2VarB.a());
                                    }
                                }
                                i3++;
                                list2 = list18;
                                linkedHashMap6 = linkedHashMap9;
                                linkedHashMap7 = linkedHashMap25;
                            }
                        } else {
                            ArrayList arrayList22 = new ArrayList(linkedHashMap23.keySet());
                            int size21 = arrayList.size();
                            int i38 = 0;
                            while (i38 < size21) {
                                Object obj13 = arrayList.get(i38);
                                i38++;
                                if (((d30) obj13).f == null) {
                                    qi0.p("Required value was null.");
                                    return null;
                                }
                            }
                            int size22 = arrayList22.size();
                            int i39 = 0;
                            while (i39 < size22) {
                                Object obj14 = arrayList22.get(i39);
                                i39++;
                                Object obj15 = linkedHashMap23.get((im9) obj14);
                                if (obj15 == null) {
                                    qi0.p("Required value was null.");
                                    return null;
                                }
                                if (((z30) obj15).f == null) {
                                    qi0.p("Required value was null.");
                                    return null;
                                }
                            }
                            CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                            key2.getClass();
                            long[] jArr = (long[]) ((uk0) lp0Var2).h(key2);
                            if (jArr != null && jArr.length != 0) {
                                HashSet hashSet = new HashSet();
                                for (long j2 : jArr) {
                                    hashSet.add(Long.valueOf(j2));
                                }
                                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                Iterator it10 = arrayList.iterator();
                                long j3 = 0;
                                if (it10.hasNext()) {
                                    d30 d30Var4 = (d30) it10.next();
                                    wg1 wg1Var3 = d30Var4.f;
                                    wg1Var3.getClass();
                                    i30 i30Var8 = hm0.q0;
                                    if (wg1Var3.g(i30Var8)) {
                                        wg1 wg1Var4 = d30Var4.f;
                                        wg1Var4.getClass();
                                        Object objD = wg1Var4.d(i30Var8);
                                        objD.getClass();
                                        z3 = ((Number) objD).longValue() != 0 ? z2 : false;
                                    }
                                    z4 = z2;
                                    z3 = false;
                                    size2 = arrayList22.size();
                                    i4 = 0;
                                    while (i4 < size2) {
                                        Object obj16 = arrayList22.get(i4);
                                        i4++;
                                        im9 im9Var6 = (im9) obj16;
                                        long j4 = j3;
                                        i30 i30Var9 = hm0.q0;
                                        if (im9Var6.g(i30Var9)) {
                                            Object objD2 = im9Var6.d(i30Var9);
                                            objD2.getClass();
                                            long jLongValue = ((Number) objD2).longValue();
                                            if (jLongValue != j4) {
                                                if (z4) {
                                                    qi0.n("Either all use cases must have non-default stream use case assigned or none should have it");
                                                    return null;
                                                }
                                                linkedHashSet2.add(Long.valueOf(jLongValue));
                                                j3 = j4;
                                                z3 = z2;
                                            } else if (z3) {
                                                qi0.n("Either all use cases must have non-default stream use case assigned or none should have it");
                                                return null;
                                            }
                                        } else if (z3) {
                                            qi0.n("Either all use cases must have non-default stream use case assigned or none should have it");
                                            return null;
                                        }
                                        j3 = j4;
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        Iterator it11 = linkedHashSet2.iterator();
                                        while (it11.hasNext()) {
                                            if (!hashSet.contains(Long.valueOf(((Number) it11.next()).longValue()))) {
                                                i30 i30Var72 = cp8.a;
                                                size = list2.size();
                                                i3 = 0;
                                                while (i3 < size) {
                                                }
                                            }
                                        }
                                        int size23 = arrayList.size();
                                        int i40 = 0;
                                        while (i40 < size23) {
                                            Object obj17 = arrayList.get(i40);
                                            i40++;
                                            d30 d30Var5 = (d30) obj17;
                                            wg1 wg1Var5 = d30Var5.f;
                                            wg1Var5.getClass();
                                            hm0 hm0VarB3 = cp8.b(wg1Var5, (Long) wg1Var5.d(hm0.q0));
                                            if (hm0VarB3 != null) {
                                                eb2 eb2VarA3 = z30.a(d30Var5.c);
                                                eb2VarA3.h0 = Integer.valueOf(d30Var5.g);
                                                Range range4 = d30Var5.h;
                                                if (range4 == null) {
                                                    w57.e("Null expectedFrameRateRange");
                                                    return null;
                                                }
                                                eb2VarA3.i0 = range4;
                                                sb2 sb2Var3 = d30Var5.d;
                                                if (sb2Var3 == null) {
                                                    w57.e("Null dynamicRange");
                                                    return null;
                                                }
                                                eb2VarA3.Z = sb2Var3;
                                                eb2VarA3.j0 = hm0VarB3;
                                                linkedHashMap24.put(d30Var5, eb2VarA3.a());
                                            }
                                        }
                                        int size24 = arrayList22.size();
                                        int i41 = 0;
                                        while (i41 < size24) {
                                            Object obj18 = arrayList22.get(i41);
                                            i41++;
                                            im9 im9Var7 = (im9) obj18;
                                            z30 z30Var2 = (z30) linkedHashMap23.get(im9Var7);
                                            z30Var2.getClass();
                                            wg1 wg1Var6 = z30Var2.f;
                                            wg1Var6.getClass();
                                            hm0 hm0VarB4 = cp8.b(wg1Var6, (Long) wg1Var6.d(hm0.q0));
                                            if (hm0VarB4 != null) {
                                                eb2 eb2VarB2 = z30Var2.b();
                                                eb2VarB2.j0 = hm0VarB4;
                                                linkedHashMap23.put(im9Var7, eb2VarB2.a());
                                            }
                                        }
                                    }
                                }
                                z4 = false;
                                size2 = arrayList22.size();
                                i4 = 0;
                                while (i4 < size2) {
                                }
                                if (z4) {
                                }
                            }
                        }
                    } else {
                        int size25 = arrayListZ1.size();
                        int i42 = 0;
                        while (i42 < size25) {
                            Object obj19 = arrayListZ1.get(i42);
                            i42++;
                            g76 g76Var = (g76) obj19;
                            if (!tt3.o0(g76Var.X, g76Var.Y)) {
                                break;
                            }
                        }
                        i30 i30Var62 = cp8.a;
                        lp0Var2.getClass();
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                }
            }
        }
        return new pt8(linkedHashMap23, linkedHashMap24, js8Var.e);
    }

    public final rs8 p(int i, int i2, Size size, bp8 bp8Var) {
        size.getClass();
        bp8 bp8Var2 = rs8.e;
        return jm8.l(i2, size, m(i2), i, ps8.Y, bp8Var);
    }

    public final void q(LinkedHashMap linkedHashMap, int i, Rational rational) {
        Size sizeE = e((StreamConfigurationMap) this.x.f.Y, i, true, rational);
        if (sizeE != null) {
            linkedHashMap.put(Integer.valueOf(i), sizeE);
        }
    }

    public final void r(LinkedHashMap linkedHashMap, Size size, int i) {
        if (this.q) {
            Size sizeE = e((StreamConfigurationMap) this.x.f.Y, i, false, null);
            Integer numValueOf = Integer.valueOf(i);
            if (sizeE != null) {
                size = (Size) Collections.min(r55.Z(size, sizeE), new xc1(false));
            }
            linkedHashMap.put(numValueOf, size);
        }
    }

    public final void s(ls8 ls8Var) {
        int i = ls8Var.a;
        boolean z = ls8Var.g;
        String str = this.d;
        if (i != 0 && ls8Var.e) {
            qi0.m(u06.o("Camera device Id is ", str, ". Ultra HDR is not currently supported in ", i != 1 ? i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA" : "CONCURRENT_CAMERA", " camera mode."));
            return;
        }
        if (i != 0 && ls8Var.b == 10) {
            qi0.m(u06.o("Camera device Id is ", str, ". 10 bit dynamic range is not currently supported in ", i != 1 ? i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA" : "CONCURRENT_CAMERA", " camera mode."));
            return;
        }
        if (i != 0 && z) {
            qi0.m(u06.o("Camera device Id is ", str, ". feature combination is not currently supported in ", i != 1 ? i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA" : "CONCURRENT_CAMERA", " camera mode."));
            return;
        }
        boolean z2 = ls8Var.f;
        if (z2 && z) {
            qi0.n("High-speed session is not supported with feature combination");
        } else {
            if (!z2 || ((Boolean) this.C.b.getValue()).booleanValue()) {
                return;
            }
            qi0.n("High-speed session is not supported on this device.");
        }
    }
}
