package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class l6a {
    public static final jm8 A;
    public static hl3 B;
    public static hl3 C;
    public static final ce1 d;
    public static final ce1 f;
    public static final ce1 m;
    public static final ln0 p;
    public static final ln0 q;
    public static final tg r;
    public static final float[] a = new float[91];
    public static final Object[] b = new Object[0];
    public static final ce1 c = new ce1(-1741732170, false, new je1(28));
    public static final ce1 e = new ce1(1502128103, false, new ke1(7));
    public static final ce1 g = new ce1(-300529774, false, new le1(17));
    public static final ce1 h = new ce1(-1460762558, false, new le1(18));
    public static final ce1 i = new ce1(-2124089365, false, new le1(19));
    public static final ce1 j = new ce1(-974257078, false, new le1(20));
    public static final ce1 k = new ce1(175575209, false, new le1(21));
    public static final ce1 l = new ce1(1325407496, false, new le1(22));
    public static final ce1 n = new ce1(-669895226, false, new le1(24));
    public static final ce1 o = new ce1(-1557789053, false, new oe1(2));
    public static final String[] s = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    public static final int[] t = {44100, 48000, 32000};
    public static final int[] u = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] v = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] w = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] x = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] y = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
    public static final StackTraceElement[] z = new StackTraceElement[0];

    static {
        boolean z2 = false;
        byte b2 = 6;
        d = new ce1(-748787366, false, new ke1(b2));
        byte b3 = 16;
        f = new ce1(-799817766, false, new le1(b3));
        byte b4 = 23;
        m = new ce1(-1819727513, false, new le1(b4));
        p = new ln0(b2, "REMOVED_TASK", z2);
        q = new ln0(b2, "CLOSED_EMPTY", z2);
        r = new tg(b3);
        A = new jm8(b4);
    }

    public static float A(float f2, float f3, float f4, float f5) {
        if (f3 > 0.0f) {
            if (f2 >= f5) {
                return (f3 * 0.4f) + f2;
            }
            float f6 = f5 - f2;
            return f3 <= f6 ? f2 + f3 : wl1.b(f3, f6, 0.4f, f5);
        }
        if (f3 >= 0.0f) {
            return f2;
        }
        if (f2 <= f4) {
            return (f3 * 0.4f) + f2;
        }
        float f7 = f2 - f4;
        return (-f3) <= f7 ? f2 + f3 : ((f3 + f7) * 0.4f) + f4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [ge2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static kj6 B(fc5 fc5Var) {
        CharSequence charSequence;
        String string;
        ?? arrayList;
        Integer numValueOf;
        String string2;
        fc5Var.getClass();
        wc5 wc5Var = fc5Var.d;
        wc5Var.getClass();
        Integer num = wc5Var.I;
        if (num == null || num.intValue() != 3) {
            String str = fc5Var.a;
            str.getClass();
            if (!zp8.N(str, "local:", false) && (charSequence = wc5Var.a) != null && (string = charSequence.toString()) != null) {
                String str2 = !rp8.e0(string) ? string : null;
                if (str2 != null) {
                    CharSequence charSequence2 = wc5Var.b;
                    if (charSequence2 == null || (string2 = charSequence2.toString()) == null) {
                        arrayList = 0;
                    } else {
                        List listS0 = rp8.s0(string2, new String[]{", "}, 6);
                        arrayList = new ArrayList();
                        for (Object obj : listS0) {
                            if (!rp8.e0((String) obj)) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    if (arrayList == 0) {
                        arrayList = ge2.X;
                    }
                    List list = arrayList;
                    Bundle bundle = wc5Var.J;
                    CharSequence charSequence3 = wc5Var.c;
                    String string3 = charSequence3 != null ? charSequence3.toString() : null;
                    if (bundle != null) {
                        int i2 = bundle.getInt("duration_sec", 0);
                        numValueOf = i2 > 0 ? Integer.valueOf(i2) : null;
                    }
                    return new kj6(str2, list, string3, numValueOf, bundle != null && bundle.getBoolean("is_video", false));
                }
            }
        }
        return null;
    }

    public static final Object[] C(Collection collection) {
        collection.getClass();
        int size = collection.size();
        Object[] objArr = b;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            objArrCopyOf[i2] = it.next();
            if (i3 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i4 = ((i3 * 3) + 1) >>> 1;
                if (i4 <= i3) {
                    i4 = 2147483645;
                    if (i3 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArrCopyOf, i3);
            }
            i2 = i3;
        }
    }

    public static final Object[] D(Collection collection, Object[] objArr) throws NegativeArraySizeException {
        Object[] objArrCopyOf;
        collection.getClass();
        objArr.getClass();
        int size = collection.size();
        int i2 = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i3 = i2 + 1;
                    objArrCopyOf[i2] = it.next();
                    if (i3 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i4 = ((i3 * 3) + 1) >>> 1;
                        if (i4 <= i3) {
                            i4 = 2147483645;
                            if (i3 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i3);
                        }
                        objArr[i3] = null;
                        return objArr;
                    }
                    i2 = i3;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    public static final long E(long j2) {
        long j3 = 63 & j2;
        int i2 = (int) j3;
        return i2 <= 15 ? j2 : i2 == l91.u.c ? k75.v0(j2) : ((i2 == l91.v.c || i2 == l91.w.c) && Build.VERSION.SDK_INT < 34) ? k75.v0(j2) : (i2 != l91.x.c || Build.VERSION.SDK_INT >= 36) ? (j2 & (-64)) | (j3 - 1) : k75.v0(j2);
    }

    public static final long F(long j2) {
        int i2 = (int) (63 & j2);
        return (i2 == l91.x.c || i2 == l91.s.c || i2 == l91.t.c) ? E(p81.b(j2, l91.e)) : E(j2);
    }

    public static final oc9 G(u28 u28Var) {
        u28Var.getClass();
        String str = u28Var.a;
        String str2 = u28Var.b;
        List list = u28Var.c;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            arrayList.add(new fv((String) it.next(), null));
        }
        Integer num = u28Var.e;
        String str3 = u28Var.d;
        List listY = str3 != null ? r55.Y(new e99(str3, 544, 544)) : null;
        if (listY == null) {
            listY = ge2.X;
        }
        return new oc9(str, str2, arrayList, null, num, listY, false, false, null, null, false, null, null, 131016);
    }

    public static final List H(int i2, int i3, ArrayList arrayList, List list) {
        if (arrayList.isEmpty()) {
            return ge2.X;
        }
        ArrayList arrayList2 = new ArrayList(list);
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            oa4 oa4Var = (oa4) arrayList.get(i4);
            int index = oa4Var.getIndex();
            if (i2 <= index && index <= i3) {
                arrayList2.add(oa4Var);
            }
        }
        m81.u0(arrayList2, r);
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x024b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final ux uxVar, final ll5 ll5Var, final h13 h13Var, final qd qdVar, final lj1 lj1Var, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        qd qdVar2;
        int i5;
        yk3 yk3Var;
        Object obj;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1236588022);
        if ((i2 & 6) == 0) {
            i4 = (b33Var.g(uxVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        tx txVar = null;
        if ((i2 & 48) == 0) {
            i4 |= b33Var.g(null) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= b33Var.i(h13Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= b33Var.i(null) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            qdVar2 = qdVar;
            i4 |= b33Var.g(qdVar2) ? 131072 : 65536;
        } else {
            qdVar2 = qdVar;
        }
        if ((1572864 & i2) == 0) {
            i4 |= b33Var.g(lj1Var) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= b33Var.d(1.0f) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= b33Var.g(null) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= b33Var.e(1) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (b33Var.h(true) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if (b33Var.S(i4 & 1, ((306783379 & i4) == 306783378 && (i5 & 3) == 2) ? false : true)) {
            Object obj2 = uxVar.a;
            int i6 = co9.b;
            b33Var.b0(-329318062);
            boolean z2 = obj2 instanceof yk3;
            Object obj3 = kf1.a;
            if (z2) {
                b33Var.b0(-1008942344);
                yk3Var = (yk3) obj2;
                if (yk3Var.s.g != null) {
                    b33Var.b0(-1008902292);
                    b33Var.q(false);
                    b33Var.q(false);
                } else {
                    b33Var.b0(-1008854118);
                    n68 n68VarA = co9.a(lj1Var, b33Var);
                    boolean zG = b33Var.g(obj2) | b33Var.g(n68VarA);
                    Object objP = b33Var.P();
                    if (zG || objP == obj3) {
                        vk3 vk3VarA = yk3.a(yk3Var);
                        vk3VarA.l = n68VarA;
                        objP = vk3VarA.a();
                        b33Var.k0(objP);
                    }
                    yk3Var = (yk3) objP;
                    u06.w(b33Var, false, false, false);
                    obj = yk3Var.b;
                    if (!(obj instanceof vk3)) {
                        qi0.n("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
                        return;
                    }
                    if (obj instanceof lj3) {
                        co9.c("ImageBitmap");
                        throw null;
                    }
                    if (obj instanceof hl3) {
                        co9.c("ImageVector");
                        throw null;
                    }
                    if (obj instanceof d76) {
                        co9.c("Painter");
                        throw null;
                    }
                    if (yk3Var.c != null) {
                        qi0.n("request.target must be null.");
                        return;
                    }
                    if (((ei4) y12.W(yk3Var, bl3.e)) != null) {
                        qi0.n("request.lifecycle must be null.");
                        return;
                    }
                    p77 p77Var = uxVar.c;
                    jx jxVar = uxVar.b;
                    if (((Boolean) b33Var.k(vr3.a)).booleanValue()) {
                        b33Var.b0(2019030948);
                        txVar = (tx) b33Var.k(dv4.a);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(2019088453);
                        b33Var.q(false);
                    }
                    ll5 ll5VarC = ll5Var.c(new gj1(yk3Var, p77Var, jxVar, h13Var, qdVar2, lj1Var, txVar));
                    th thVar = th.n;
                    int iHashCode = Long.hashCode(b33Var.U);
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarC);
                    sb6 sb6VarM = b33Var.m();
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, thVar);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    b33Var.q(true);
                }
            } else {
                b33Var.b0(-1008595950);
                Context context = (Context) b33Var.k(ch.b);
                n68 n68VarA2 = co9.a(lj1Var, b33Var);
                boolean zG2 = b33Var.g(context) | b33Var.g(obj2) | b33Var.g(n68VarA2);
                Object objP2 = b33Var.P();
                if (zG2 || objP2 == obj3) {
                    vk3 vk3Var = new vk3(context);
                    vk3Var.c = obj2;
                    vk3Var.l = n68VarA2;
                    objP2 = vk3Var.a();
                    b33Var.k0(objP2);
                }
                yk3Var = (yk3) objP2;
                b33Var.q(false);
            }
            b33Var.q(false);
            obj = yk3Var.b;
            if (!(obj instanceof vk3)) {
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: ix
                @Override // defpackage.v13
                public final Object l(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    l6a.a(uxVar, ll5Var, h13Var, qdVar, lj1Var, (lf1) obj4, o42.t0(i2 | 1), o42.t0(i3));
                    return dj9.a;
                }
            };
        }
    }

    public static final ed1 b(Object obj) {
        ed1 ed1Var = new ed1();
        ed1Var.X(obj);
        return ed1Var;
    }

    public static final void c(wp7 wp7Var, m28 m28Var, s28 s28Var, ArrayList arrayList, lf1 lf1Var, int i2) {
        b33 b33Var;
        zh0 zh0Var;
        boolean z2;
        byte b2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-468949348);
        int i3 = i2 | (b33Var2.i(wp7Var) ? 4 : 2) | (b33Var2.g(m28Var) ? 32 : 16) | (b33Var2.i(s28Var) ? 256 : 128) | (b33Var2.g(arrayList) ? 2048 : 1024);
        if (b33Var2.S(i3 & 1, (i3 & 1171) != 1170)) {
            bq bqVar = wp7Var.a;
            Context context = (Context) b33Var2.k(ch.b);
            Object objP = b33Var2.P();
            zh0 zh0Var2 = kf1.a;
            if (objP == zh0Var2) {
                objP = bqVar.a().A().f();
                b33Var2.k0(objP);
            }
            zq5 zq5VarM = m52.m((js2) objP, ge2.X, b33Var2, 48, 6);
            boolean zG = b33Var2.g((List) zq5VarM.getValue());
            Object objP2 = b33Var2.P();
            Object obj = objP2;
            if (zG || objP2 == zh0Var2) {
                List list = (List) zq5VarM.getValue();
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    hashSet.add(((qi4) it.next()).a);
                }
                b33Var2.k0(hashSet);
                obj = hashSet;
            }
            HashSet hashSet2 = (HashSet) obj;
            int i4 = i3 & 7168;
            boolean zG2 = (i4 == 2048) | b33Var2.g(hashSet2);
            Object objP3 = b33Var2.P();
            Object obj2 = objP3;
            if (zG2 || objP3 == zh0Var2) {
                ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj3 = arrayList.get(i5);
                    i5++;
                    oc9 oc9Var = (oc9) obj3;
                    arrayList2.add(new rk4(oc9Var.a, xb8.a(n72.Z(oc9Var), null, null, null, null, null, null, null, false, false, hashSet2.contains(oc9Var.a) ? 1L : null, null, null, false, false, false, 523263), 0, null, 12));
                }
                b33Var2.k0(arrayList2);
                obj2 = arrayList2;
            }
            List list2 = (List) obj2;
            boolean z3 = i4 == 2048;
            Object objP4 = b33Var2.P();
            if (z3 || objP4 == zh0Var2) {
                int iG0 = r65.g0(j81.r0(arrayList, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0 >= 16 ? iG0 : 16);
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj4 = arrayList.get(i6);
                    i6++;
                    linkedHashMap.put(((oc9) obj4).a, obj4);
                }
                b33Var2.k0(linkedHashMap);
                objP4 = linkedHashMap;
            }
            Map map = (Map) objP4;
            boolean z4 = (i3 & 896) == 256 || b33Var2.g(s28Var);
            Object objP5 = b33Var2.P();
            if (z4 || objP5 == zh0Var2) {
                List list3 = s28Var.d;
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    String str = ((u28) it2.next()).d;
                    if (str != null) {
                        arrayList3.add(str);
                    }
                }
                List listM1 = i81.m1(i81.s1(i81.w1(arrayList3)), 4);
                b33Var2.k0(listM1);
                objP5 = listM1;
            }
            List list4 = (List) objP5;
            Object objP6 = b33Var2.P();
            if (objP6 == zh0Var2) {
                objP6 = new ku7();
                b33Var2.k0(objP6);
            }
            ku7 ku7Var = (ku7) objP6;
            Boolean boolL0 = sg0.l0(b33Var2);
            Object objP7 = b33Var2.P();
            if (objP7 == zh0Var2) {
                objP7 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP7);
            }
            zq5 zq5Var = (zq5) objP7;
            Object objP8 = b33Var2.P();
            if (objP8 == zh0Var2) {
                objP8 = n62.N(null);
                b33Var2.k0(objP8);
            }
            zq5 zq5Var2 = (zq5) objP8;
            String str2 = (String) m28Var.e.getValue();
            int i7 = i3 & 14;
            boolean zI = ((i3 & 112) == 32) | (i7 == 4 || b33Var2.i(wp7Var)) | b33Var2.i(context);
            Object objP9 = b33Var2.P();
            byte b3 = 23;
            if (zI || objP9 == zh0Var2) {
                objP9 = new i56(m28Var, wp7Var, context, b3);
                b33Var2.k0(objP9);
            }
            f13 f13Var = (f13) objP9;
            String str3 = s28Var.b;
            String strI = un9.i(R.string.share_pl_empty, b33Var2);
            ce1 ce1VarY = rw.Y(713130341, new t06(list2, wp7Var, list4, s28Var, arrayList, context, boolL0, zq5Var2, zq5Var, str2, m28Var, f13Var), b33Var2);
            boolean zI2 = b33Var2.i(map);
            Object objP10 = b33Var2.P();
            if (zI2 || objP10 == zh0Var2) {
                objP10 = new y41(map, (byte) 5);
                b33Var2.k0(objP10);
            }
            dt1.C(wp7Var, str3, list2, str3, strI, null, null, null, ce1VarY, null, false, null, null, null, null, null, ku7Var, (h13) objP10, rw.Y(427714072, new s06(wp7Var, map, (byte) 1), b33Var2), false, false, false, false, null, b33Var2, 100663304 | i7, 102760448, 48, 14221024);
            b33Var = b33Var2;
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var.b0(1062192085);
                Object objP11 = b33Var.P();
                zh0Var = zh0Var2;
                if (objP11 == zh0Var) {
                    objP11 = new f37(zq5Var, (byte) 22);
                    b33Var.k0(objP11);
                }
                f13 f13Var2 = (f13) objP11;
                b2 = 23;
                kz7.q(f13Var2, rw.Y(2095776237, new kl6(s28Var, list4, b2), b33Var), rw.Y(1083903550, new l37(arrayList, context, wp7Var, s28Var, f13Var2, str2, m28Var, f13Var, (byte) 5), b33Var), b33Var, 438, 0);
                z2 = false;
                b33Var.q(false);
            } else {
                zh0Var = zh0Var2;
                z2 = false;
                b2 = 23;
                b33Var.b0(1063930534);
                b33Var.q(false);
            }
            String str4 = (String) zq5Var2.getValue();
            if (str4 == null) {
                b33Var.b0(1063946746);
            } else {
                b33Var.b0(1063946747);
                Object objP12 = b33Var.P();
                if (objP12 == zh0Var) {
                    objP12 = new f37(zq5Var2, b2);
                    b33Var.k0(objP12);
                }
                k07.h(bqVar, str4, (f13) objP12, null, null, b33Var, 392, 24);
            }
            b33Var.q(z2);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq6((byte) 16, i2, (Object) wp7Var, (Object) m28Var, (Object) s28Var, (Object) arrayList);
        }
    }

    public static final void d(oe9 oe9Var, ll5 ll5Var, hq2 hq2Var, h13 h13Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        Object obj;
        h13 h13Var2;
        oe9 oe9Var2 = oe9Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1877370462);
        int i3 = (i2 & 6) == 0 ? (b33Var.g(oe9Var2) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            obj = hq2Var;
            i3 |= b33Var.i(obj) ? 256 : 128;
        } else {
            obj = hq2Var;
        }
        int i4 = i3 | 3072;
        Object obj2 = ce1Var;
        if ((i2 & 24576) == 0) {
            i4 |= b33Var.i(obj2) ? 16384 : 8192;
        }
        byte b2 = 1;
        if (b33Var.S(i4 & 1, (i4 & 9363) != 9362)) {
            Object objP = b33Var.P();
            Object obj3 = kf1.a;
            if (objP == obj3) {
                objP = new gk((byte) 8);
                b33Var.k0(objP);
            }
            h13 h13Var3 = (h13) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj3) {
                objP2 = r55.b0(oe9Var2.c());
                b33Var.k0(objP2);
            }
            List list = (List) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj3) {
                long[] jArr = jp7.a;
                objP3 = new tq5();
                b33Var.k0(objP3);
            }
            tq5 tq5Var = (tq5) objP3;
            Object value = oe9Var2.d.getValue();
            if (tt3.o0(oe9Var2.c(), value)) {
                b33Var.b0(321155112);
                if (list.size() == 1 && tt3.o0(list.get(0), value)) {
                    b33Var.b0(321479744);
                    b33Var.q(false);
                } else {
                    b33Var.b0(321289466);
                    boolean zI = b33Var.i(value);
                    Object objP4 = b33Var.P();
                    if (zI || objP4 == obj3) {
                        objP4 = new fn(value, b2);
                        b33Var.k0(objP4);
                    }
                    n81.x0(list, (h13) objP4);
                    tq5Var.a();
                    b33Var.q(false);
                }
                b33Var.q(false);
            } else {
                b33Var.b0(321485696);
                b33Var.q(false);
            }
            if (tq5Var.b(value)) {
                b33Var.b0(322289216);
                b33Var.q(false);
            } else {
                b33Var.b0(321546363);
                Iterator it = list.iterator();
                int i5 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i5 = -1;
                        break;
                    } else if (tt3.o0(h13Var3.b(it.next()), h13Var3.b(value))) {
                        break;
                    } else {
                        i5++;
                    }
                }
                if (i5 == -1) {
                    list.add(value);
                } else {
                    list.set(i5, value);
                }
                tq5Var.a();
                int size = list.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj4 = list.get(i6);
                    tq5Var.m(obj4, rw.Y(-934471669, new gh4(oe9Var2, obj, obj4, obj2, (byte) 8), b33Var));
                    i6++;
                    oe9Var2 = oe9Var;
                    obj = hq2Var;
                    obj2 = ce1Var;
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
            nl8.s(b33Var, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            b33Var.b0(-1312707512);
            int size2 = list.size();
            for (int i7 = 0; i7 < size2; i7++) {
                Object obj5 = list.get(i7);
                b33Var.Z(1171574969, h13Var3.b(obj5));
                v13 v13Var = (v13) tq5Var.g(obj5);
                if (v13Var == null) {
                    b33Var.b0(1959122128);
                } else {
                    b33Var.b0(1171576145);
                    v13Var.l(b33Var, 0);
                }
                b33Var.q(false);
                b33Var.q(false);
            }
            b33Var.q(false);
            b33Var.q(true);
            h13Var2 = h13Var3;
        } else {
            b33Var.V();
            h13Var2 = h13Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new sb(oe9Var, ll5Var, hq2Var, h13Var2, ce1Var, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(Object obj, ll5 ll5Var, hq2 hq2Var, String str, ce1 ce1Var, lf1 lf1Var, int i2, int i3) {
        int i4;
        String str2;
        ll5 ll5Var2;
        String str3;
        zb7 zb7VarU;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-513216493);
        int i5 = (b33Var.g(obj) ? 4 : 2) | i2;
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
        } else {
            i4 = i5 | (b33Var.g(ll5Var) ? 32 : 16);
        }
        if ((i2 & 384) == 0) {
            i4 |= b33Var.i(hq2Var) ? 256 : 128;
        }
        int i7 = i3 & 8;
        if (i7 == 0) {
            if ((i2 & 3072) == 0) {
                str2 = str;
                i4 |= b33Var.g(str2) ? 2048 : 1024;
            }
            if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
                b33Var.V();
                ll5Var2 = ll5Var;
                str3 = str2;
            } else {
                if (i6 != 0) {
                    ll5Var = il5.b;
                }
                ll5 ll5Var3 = ll5Var;
                String str4 = i7 != 0 ? "Crossfade" : str2;
                d(kl8.A(obj, str4, b33Var, (i4 & 14) | ((i4 >> 6) & 112), 0), ll5Var3, hq2Var, null, ce1Var, b33Var, i4 & 58352);
                str3 = str4;
                ll5Var2 = ll5Var3;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new xp1(obj, ll5Var2, hq2Var, str3, ce1Var, i2, i3);
                return;
            }
            return;
        }
        i4 |= 3072;
        str2 = str;
        if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void f(wp7 wp7Var, String str, String str2, f13 f13Var, lf1 lf1Var, int i2) {
        boolean z2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-866829861);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2 | (b33Var.g(str) ? 32 : 16) | (b33Var.g(str2) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.i(f13Var) ? 2048 : 1024;
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            mp2 mp2Var = l68.c;
            ll5 ll5VarH = bi1.h(mp2Var, k76Var.a, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarJ0 = rr5.j0(rr5.h0(mp2Var, 32.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, wp7Var.h.a(), 7);
            ka1 ka1VarA = ia1.a(rw.g, t.w0, b33Var, 54);
            int i4 = i3;
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarJ0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            r55.c(null, b33Var, 48);
            il5 il5Var = il5.b;
            d6.j(b33Var, l68.h(il5Var, 16.0f));
            rb2 rb2Var = i89.b;
            z69.b(str, null, k76Var.e, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).b, b33Var, (i4 >> 3) & 14, 0, 130042);
            b33Var = b33Var;
            if (str2 == null || rp8.e0(str2)) {
                z2 = false;
                b33Var.b0(-1219351709);
                b33Var.q(false);
            } else {
                fo0.C(6.0f, -1219502586, b33Var, b33Var, il5Var);
                z69.b(str2, null, k76Var.f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).e, b33Var, (i4 >> 6) & 14, 0, 130042);
                b33Var = b33Var;
                z2 = false;
                b33Var.q(false);
            }
            if (f13Var != null) {
                fo0.C(20.0f, -1219315222, b33Var, b33Var, il5Var);
                b33 b33Var2 = b33Var;
                n62.e(un9.i(R.string.playlists_retry, b33Var), null, null, 0.0f, f13Var, b33Var2, (i4 << 6) & 458752, 30);
                b33Var = b33Var2;
                b33Var.q(z2);
            } else {
                b33Var.b0(-1219168189);
                b33Var.q(z2);
            }
            b33Var.q(true);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new su7((byte) 15);
                b33Var.k0(objP);
            }
            a66.g("", (f13) objP, wp7Var.f, null, b33Var, 54, 8);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ri2((byte) 9, i2, wp7Var, str, str2, f13Var);
        }
    }

    public static final void g(r28 r28Var, f13 f13Var, lf1 lf1Var, int i2) {
        ll5 ll5Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1931819180);
        int i3 = (b33Var.g(r28Var) ? 4 : 2) | i2 | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            ll5 ll5VarZ = il5.b;
            ll5 ll5VarB = rr5.B(rr5.j0(ll5VarZ, 0.0f, 8.0f, 0.0f, 0.0f, 13), hk7.b(14.0f));
            if (f13Var != null) {
                ll5Var = ll5VarZ;
                ll5VarZ = eh9.Z(ll5Var, false, null, null, f13Var, 15);
            } else {
                ll5Var = ll5VarZ;
            }
            ll5 ll5VarC = ll5VarB.c(ll5VarZ);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB2);
            String str = r28Var.b;
            String str2 = r28Var.d;
            String str3 = r28Var.a;
            if (str3.length() == 0) {
                str3 = null;
            }
            vm9.a(str, str2, 24.0f, null, str3, null, b33Var, 384, 40);
            d6.j(b33Var, l68.o(ll5Var, 8.0f));
            z69.b(un9.j(R.string.share_pl_from, new Object[]{r28Var.b}, b33Var), null, ((k76) b33Var.k(i89.a)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).i, b33Var, 0, 24960, 110586);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(r28Var, f13Var, i2, (byte) 24);
        }
    }

    public static final void h(wp7 wp7Var, lf1 lf1Var, int i2) {
        zb7 zb7VarU;
        wv4 wv4Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1322329244);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            ta7 ta7Var = w22.h;
            if (ta7Var == null) {
                b33Var.b0(70553538);
                dj9 dj9Var = dj9.a;
                boolean z2 = (i3 & 14) == 4 || b33Var.i(wp7Var);
                Object objP = b33Var.P();
                if (z2 || objP == kf1.a) {
                    objP = new cw4(wp7Var, null, b2);
                    b33Var.k0(objP);
                }
                mj7.W(b33Var, (v13) objP, dj9Var);
                b33Var.q(false);
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    wv4Var = new wv4(wp7Var, i2, (byte) 10);
                    zb7VarU.d = wv4Var;
                }
                return;
            }
            b33Var.b0(70618886);
            b33Var.q(false);
            i(ta7Var, w22.g, wp7Var.f, b33Var, ta7.h);
        } else {
            b33Var.V();
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            wv4Var = new wv4(wp7Var, i2, (byte) 11);
            zb7VarU.d = wv4Var;
        }
    }

    public static final void i(ta7 ta7Var, String str, f13 f13Var, lf1 lf1Var, int i2) {
        ta7Var.getClass();
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2057618402);
        int i3 = ((i2 & 8) == 0 ? b33Var.g(ta7Var) : b33Var.i(ta7Var) ? 4 : 2) | i2 | (b33Var.g(str) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            bi1.a(f13Var, new h22(false, false, false, false, 4071), rw.Y(1095097845, new hx4(ta7Var, str, f13Var), b33Var), b33Var, ((i3 >> 6) & 14) | 432);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fa7(ta7Var, str, f13Var, i2, (byte) 0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final void j(wp7 wp7Var, lf1 lf1Var, int i2) {
        zb7 zb7VarU;
        wv4 wv4Var;
        wp7 wp7Var2 = wp7Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1848553466);
        int i3 = (b33Var.i(wp7Var2) ? 4 : 2) | i2;
        final byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            bq bqVar = wp7Var2.a;
            String strP = op8.p((String) wp7Var2.d.get("code"));
            int iB = R.string.share_pl_gone_line;
            byte b3 = 14;
            if (strP == null) {
                b33Var.b0(185791451);
                f(wp7Var2, un9.i(R.string.share_pl_gone_title, b33Var), un9.i(R.string.share_pl_gone_line, b33Var), null, b33Var, 3080 | (i3 & 14));
                b33Var.q(false);
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    wv4Var = new wv4(wp7Var2, i2, (byte) 15);
                    zb7VarU.d = wv4Var;
                }
                return;
            }
            b33Var.b0(185926952);
            b33Var.q(false);
            zf2 zf2Var = wp7Var2.g;
            boolean zI = b33Var.i(bqVar) | b33Var.g(strP);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (zI || objP == obj) {
                objP = new hc(bqVar, strP, (byte) 11);
                b33Var.k0(objP);
            }
            final m28 m28Var = (m28) zf2Var.a((h13) objP, "shared_playlist");
            k28 k28Var = (k28) m28Var.d.getValue();
            if (tt3.o0(k28Var, i28.a)) {
                b33Var.b0(-1656564832);
                mp2 mp2Var = l68.c;
                ll5 ll5VarH = bi1.h(mp2Var, ((k76) b33Var.k(i89.a)).a, oz.z);
                b85 b85VarC = de0.c(t.j0, false);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
                ff1.l.getClass();
                b33Var.e0();
                boolean z2 = b33Var.T;
                f13 f13Var = p74.W0;
                if (z2) {
                    b33Var.l(f13Var);
                } else {
                    b33Var.n0();
                }
                ne1 ne1Var = t.O0;
                nl8.B(b33Var, ne1Var, b85VarC);
                ne1 ne1Var2 = t.N0;
                nl8.B(b33Var, ne1Var2, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var3 = t.P0;
                nl8.B(b33Var, ne1Var3, numValueOf);
                nl8.y(b33Var);
                ne1 ne1Var4 = t.M0;
                nl8.B(b33Var, ne1Var4, ll5VarB);
                b85 b85VarC2 = de0.c(t.n0, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, mp2Var);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(f13Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, b85VarC2);
                nl8.B(b33Var, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB2);
                r55.g(null, b33Var, 0);
                b33Var.q(true);
                Object objP2 = b33Var.P();
                if (objP2 == obj) {
                    objP2 = new su7(b3);
                    b33Var.k0(objP2);
                }
                a66.g("", (f13) objP2, wp7Var2.f, null, b33Var, 54, 8);
                b33Var.q(true);
                b33Var.q(false);
            } else if (k28Var instanceof h28) {
                b33Var.b0(186425432);
                m18 m18Var = ((h28) k28Var).a;
                int iOrdinal = m18Var.ordinal();
                if (iOrdinal == 0) {
                    b33Var.b0(-1656548183);
                    f(wp7Var, un9.i(R.string.share_pl_old_title, b33Var), un9.i(R.string.share_pl_err_too_old, b33Var), null, b33Var, 3080 | (i3 & 14));
                    b33Var.q(false);
                } else if (iOrdinal == 1) {
                    b33Var.b0(-1656553016);
                    f(wp7Var, un9.i(R.string.share_pl_gone_title, b33Var), un9.i(R.string.share_pl_gone_line, b33Var), null, b33Var, 3080 | (i3 & 14));
                    b33Var.q(false);
                } else if (iOrdinal == 2) {
                    b33Var.b0(-1656543304);
                    String strI = un9.i(R.string.share_pl_offline_title, b33Var);
                    String strI2 = un9.i(R.string.share_pl_offline_line, b33Var);
                    boolean zI2 = b33Var.i(m28Var);
                    Object objP3 = b33Var.P();
                    if (zI2 || objP3 == obj) {
                        objP3 = new f13() { // from class: t28
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b4 = b2;
                                dj9 dj9Var = dj9.a;
                                m28 m28Var2 = m28Var;
                                switch (b4) {
                                    case 0:
                                        m28Var2.b();
                                        break;
                                    default:
                                        m28Var2.b();
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        b33Var.k0(objP3);
                    }
                    f(wp7Var, strI, strI2, (f13) objP3, b33Var, 8 | (i3 & 14));
                    b33Var.q(false);
                } else if (iOrdinal != 8) {
                    b33Var.b0(-1656533258);
                    String strI3 = un9.i(R.string.playlists_load_failed, b33Var);
                    String strI4 = un9.i(R.string.share_pl_failed_line, b33Var);
                    boolean zI3 = b33Var.i(m28Var);
                    Object objP4 = b33Var.P();
                    if (zI3 || objP4 == obj) {
                        final byte b4 = 1;
                        objP4 = new f13() { // from class: t28
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b42 = b4;
                                dj9 dj9Var = dj9.a;
                                m28 m28Var2 = m28Var;
                                switch (b42) {
                                    case 0:
                                        m28Var2.b();
                                        break;
                                    default:
                                        m28Var2.b();
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        b33Var.k0(objP4);
                    }
                    f(wp7Var2, strI3, strI4, (f13) objP4, b33Var, 8 | (i3 & 14));
                    b33Var.q(false);
                } else {
                    b33Var.b0(-1656537809);
                    String strI5 = un9.i(R.string.share_pl_old_title, b33Var);
                    switch (m18Var.ordinal()) {
                        case 0:
                            iB = R.string.share_pl_err_too_old;
                            f(wp7Var, strI5, un9.i(iB, b33Var), null, b33Var, 3080 | (i3 & 14));
                            b33Var.q(false);
                            break;
                        case 1:
                            f(wp7Var, strI5, un9.i(iB, b33Var), null, b33Var, 3080 | (i3 & 14));
                            b33Var.q(false);
                            break;
                        case 2:
                            iB = R.string.social_err_offline;
                            f(wp7Var, strI5, un9.i(iB, b33Var), null, b33Var, 3080 | (i3 & 14));
                            b33Var.q(false);
                            break;
                        case 3:
                            iB = R.string.share_pl_err_failed;
                            f(wp7Var, strI5, un9.i(iB, b33Var), null, b33Var, 3080 | (i3 & 14));
                            b33Var.q(false);
                            break;
                        case 4:
                            iB = R.string.share_pl_err_limit;
                            f(wp7Var, strI5, un9.i(iB, b33Var), null, b33Var, 3080 | (i3 & 14));
                            b33Var.q(false);
                            break;
                        case 5:
                            iB = R.string.share_pl_err_rate;
                            f(wp7Var, strI5, un9.i(iB, b33Var), null, b33Var, 3080 | (i3 & 14));
                            b33Var.q(false);
                            break;
                        case 6:
                            p34 p34Var = ua8.a;
                            iB = ua8.b(gb8.p0);
                            f(wp7Var, strI5, un9.i(iB, b33Var), null, b33Var, 3080 | (i3 & 14));
                            b33Var.q(false);
                            break;
                        case 7:
                            p34 p34Var2 = ua8.a;
                            iB = ua8.b(gb8.h0);
                            f(wp7Var, strI5, un9.i(iB, b33Var), null, b33Var, 3080 | (i3 & 14));
                            b33Var.q(false);
                            break;
                        case 8:
                            p34 p34Var3 = ua8.a;
                            iB = ua8.b(gb8.t0);
                            f(wp7Var, strI5, un9.i(iB, b33Var), null, b33Var, 3080 | (i3 & 14));
                            b33Var.q(false);
                            break;
                        case 9:
                            iB = R.string.share_pl_none_shareable;
                            f(wp7Var, strI5, un9.i(iB, b33Var), null, b33Var, 3080 | (i3 & 14));
                            b33Var.q(false);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            iB = R.string.share_pl_err_rejected;
                            f(wp7Var, strI5, un9.i(iB, b33Var), null, b33Var, 3080 | (i3 & 14));
                            b33Var.q(false);
                            break;
                        default:
                            k91.d();
                            return;
                    }
                }
                b33Var.q(false);
                wp7Var2 = wp7Var;
            } else {
                if (!(k28Var instanceof j28)) {
                    throw yf9.c(b33Var, -1656566235, false);
                }
                b33Var.b0(-1656527708);
                j28 j28Var = (j28) k28Var;
                wp7Var2 = wp7Var;
                c(wp7Var2, m28Var, j28Var.a, j28Var.b, b33Var, (i3 & 14) | 520);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            wv4Var = new wv4(wp7Var2, i2, (byte) 16);
            zb7VarU.d = wv4Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04a2  */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(final ta7 ta7Var, final String str, final f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        char c2;
        im1 im1Var;
        Object od3Var;
        Object obj;
        float f2;
        int i3;
        im1 im1Var2;
        ?? r14;
        final Context context;
        um umVar;
        final b86 b86Var;
        zq5 zq5Var;
        char c3;
        List list;
        final b86 b86Var2;
        int i4;
        Object obj2;
        im1 im1Var3;
        boolean zI;
        Object objP;
        Object obj3;
        final im1 im1Var4;
        final zq5 zq5Var2;
        final um umVar2;
        boolean zI2;
        Object objP2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-158653759);
        int i5 = i2 | ((i2 & 8) == 0 ? b33Var2.g(ta7Var) : b33Var2.i(ta7Var) ? 4 : 2) | (b33Var2.g(str) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128);
        if (b33Var2.S(i5 & 1, (i5 & 147) != 146)) {
            Context context2 = (Context) b33Var2.k(ch.b);
            Object objP3 = b33Var2.P();
            Object obj4 = kf1.a;
            if (objP3 == obj4) {
                objP3 = mj7.s0(b33Var2);
                b33Var2.k0(objP3);
            }
            im1 im1Var5 = (im1) objP3;
            boolean zF = sa7.f(b33Var2);
            int i6 = i5 & 14;
            boolean z2 = i6 == 4 || ((i5 & 8) != 0 && b33Var2.g(ta7Var));
            Object objP4 = b33Var2.P();
            if (z2 || objP4 == obj4) {
                ta7Var.getClass();
                jk4 jk4VarI = r55.I();
                c2 = ' ';
                l87 l87Var = ta7Var.b;
                jk4VarI.add(v87.X);
                jk4VarI.add(v87.Y);
                j67 j67Var = ta7Var.a;
                List list2 = j67Var.a;
                List list3 = j67Var.b;
                if (!list2.isEmpty()) {
                    jk4VarI.add(v87.Z);
                }
                if (list2.size() >= 2) {
                    jk4VarI.add(v87.h0);
                }
                if (!list3.isEmpty()) {
                    jk4VarI.add(v87.i0);
                }
                if (list3.size() >= 2) {
                    jk4VarI.add(v87.j0);
                }
                if (!ta7Var.f.a.isEmpty()) {
                    jk4VarI.add(v87.k0);
                }
                if (l87Var.f >= 0 && l87Var.g >= 2) {
                    jk4VarI.add(v87.l0);
                }
                if (l87Var.h >= 2) {
                    jk4VarI.add(v87.m0);
                }
                if (l87Var.b() >= 0) {
                    jk4VarI.add(v87.n0);
                }
                jk4VarI.add(v87.o0);
                jk4VarI.add(v87.p0);
                objP4 = r55.A(jk4VarI);
                b33Var2.k0(objP4);
            } else {
                c2 = ' ';
            }
            List list4 = (List) objP4;
            g76 g76Var = (g76) b33Var2.k(u87.d);
            Object objP5 = b33Var2.P();
            if (objP5 == obj4) {
                objP5 = fo0.i(v62.B(g76Var != null ? ((Number) g76Var.X).intValue() : 0, 0, r55.R(list4)), b33Var2);
            }
            final b86 b86Var3 = (b86) objP5;
            Object objP6 = b33Var2.P();
            if (objP6 == obj4) {
                objP6 = n62.N(Boolean.TRUE);
                b33Var2.k0(objP6);
            }
            final zq5 zq5Var3 = (zq5) objP6;
            Object objP7 = b33Var2.P();
            if (objP7 == obj4) {
                objP7 = wl1.i(0.0f, b33Var2);
            }
            final a86 a86Var = (a86) objP7;
            Object objP8 = b33Var2.P();
            if (objP8 == obj4) {
                objP8 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP8);
            }
            final zq5 zq5Var4 = (zq5) objP8;
            boolean z3 = g76Var != null && ((Boolean) g76Var.Y).booleanValue();
            Object objP9 = b33Var2.P();
            if (objP9 == obj4) {
                objP9 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP9);
            }
            final zq5 zq5Var5 = (zq5) objP9;
            y67 y67VarK = s22.k(((bi4) b33Var2.k(mv4.a)).g().j);
            boolean z4 = ((oh4) m52.m(y67VarK, y67VarK.getValue(), b33Var2, 0, 0).getValue()).compareTo(oh4.i0) >= 0;
            Object objP10 = b33Var2.P();
            if (objP10 == obj4) {
                objP10 = rr5.a(0.0f);
                b33Var2.k0(objP10);
            }
            um umVar3 = (um) objP10;
            Object objP11 = b33Var2.P();
            if (objP11 == obj4) {
                objP11 = rr5.a(0.0f);
                b33Var2.k0(objP11);
            }
            final um umVar4 = (um) objP11;
            Object objP12 = b33Var2.P();
            if (objP12 == obj4) {
                objP12 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP12);
            }
            zq5 zq5Var6 = (zq5) objP12;
            boolean zI3 = b33Var2.i(umVar3) | b33Var2.h(zF);
            Object objP13 = b33Var2.P();
            ek1 ek1Var = null;
            if (zI3 || objP13 == obj4) {
                im1Var = im1Var5;
                objP13 = new ir((byte) 7, umVar3, ek1Var, zF);
                b33Var2.k0(objP13);
            } else {
                im1Var = im1Var5;
            }
            mj7.W(b33Var2, (v13) objP13, dj9.a);
            Integer numValueOf = Integer.valueOf(b86Var3.h());
            Boolean bool = (Boolean) zq5Var4.getValue();
            bool.getClass();
            Boolean boolValueOf = Boolean.valueOf(z4);
            Boolean bool2 = (Boolean) zq5Var5.getValue();
            bool2.getClass();
            Object[] objArr = {numValueOf, bool, boolValueOf, bool2};
            boolean zH = b33Var2.h(z4) | b33Var2.h(z3) | b33Var2.i(list4);
            Object objP14 = b33Var2.P();
            if (zH || objP14 == obj4) {
                objP14 = new ha7(z4, z3, a86Var, list4, zq5Var4, zq5Var5, b86Var3, zq5Var3, null);
                zq5Var5 = zq5Var5;
                b33Var2.k0(objP14);
            }
            mj7.Z(objArr, (v13) objP14, b33Var2);
            boolean zI4 = b33Var2.i(context2) | (i6 == 4 || ((i5 & 8) != 0 && b33Var2.i(ta7Var)));
            Object objP15 = b33Var2.P();
            if (zI4 || objP15 == obj4) {
                objP15 = new re(context2, ta7Var, (ek1) null);
                b33Var2.k0(objP15);
            }
            final zq5 zq5VarP = i52.P(null, ta7Var, (v13) objP15, b33Var2, (ta7.h << 3) | 6 | ((i5 << 3) & 112));
            int iD0 = s38.D0(ta7Var.e, (v87) list4.get(b86Var3.h()));
            Object objP16 = b33Var2.P();
            if (objP16 == obj4) {
                objP16 = fo0.i(iD0, b33Var2);
            }
            b86 b86Var4 = (b86) objP16;
            Object objP17 = b33Var2.P();
            if (objP17 == obj4) {
                objP17 = fo0.i(iD0, b33Var2);
            }
            b86 b86Var5 = (b86) objP17;
            Object objP18 = b33Var2.P();
            if (objP18 == obj4) {
                objP18 = n62.N(Boolean.TRUE);
                b33Var2.k0(objP18);
            }
            zq5 zq5Var7 = (zq5) objP18;
            Object objP19 = b33Var2.P();
            if (objP19 == obj4) {
                objP19 = rr5.a(1.0f);
                b33Var2.k0(objP19);
            }
            um umVar5 = (um) objP19;
            Integer numValueOf2 = Integer.valueOf(b86Var3.h());
            boolean zI5 = (i6 == 4 || ((i5 & 8) != 0 && b33Var2.i(ta7Var))) | b33Var2.i(list4) | b33Var2.i(umVar5) | b33Var2.h(zF);
            Object objP20 = b33Var2.P();
            if (zI5 || objP20 == obj4) {
                obj = obj4;
                f2 = 1.0f;
                i3 = i5;
                im1Var2 = im1Var;
                r14 = 0;
                context = context2;
                od3Var = new od3(ta7Var, list4, umVar5, zF, b86Var3, b86Var5, b86Var4, zq5Var3, zq5Var7, null);
                umVar = umVar5;
                b86Var = b86Var5;
                zq5Var = zq5Var7;
                c3 = c2;
                list = list4;
                b86Var2 = b86Var4;
                i4 = 4;
                b33Var2.k0(od3Var);
            } else {
                umVar = umVar5;
                b86Var = b86Var5;
                obj = obj4;
                od3Var = objP20;
                c3 = c2;
                f2 = 1.0f;
                i3 = i5;
                im1Var2 = im1Var;
                r14 = 0;
                context = context2;
                b86Var2 = b86Var4;
                zq5Var = zq5Var7;
                i4 = 4;
                list = list4;
            }
            mj7.W(b33Var2, (v13) od3Var, numValueOf2);
            final vm vmVarA = w58.a(o97.c(iD0) << c3, rw.h0(zF ? 360 : r14, r14, null, 6), "storyInk", b33Var2, 384, 8);
            final vm vmVarB = wm.b((((Boolean) zq5Var4.getValue()).booleanValue() && ((Number) umVar4.e()).floatValue() == 0.0f) ? 0.0f : f2, rw.h0(((Boolean) zq5Var4.getValue()).booleanValue() ? 220 : 160, r14, null, 6), "storyChrome", b33Var2, 3072, 20);
            final vm vmVarB2 = wm.b((((Boolean) zq5Var4.getValue()).booleanValue() && ((Number) umVar4.e()).floatValue() == 0.0f) ? 0.985f : f2, rw.f0(0.8f, 600.0f, null, i4), "storyHold", b33Var2, 3120, 20);
            View view = (View) b33Var2.k(ch.f);
            boolean z5 = o97.c(iD0) == -1 ? true : r14;
            Boolean boolValueOf2 = Boolean.valueOf(z5);
            boolean zI6 = b33Var2.i(view) | b33Var2.h(z5);
            Object objP21 = b33Var2.P();
            if (zI6) {
                obj2 = obj;
            } else {
                obj2 = obj;
                if (objP21 == obj2) {
                }
                mj7.X(boolValueOf2, view, (v13) objP21, b33Var2);
                im1Var3 = im1Var2;
                zI = b33Var2.i(im1Var3) | b33Var2.i(umVar3) | ((i3 & 896) != 256 ? true : r14);
                objP = b33Var2.P();
                if (!zI || objP == obj2) {
                    obj3 = obj2;
                    im1Var4 = im1Var3;
                    objP = new ea7(im1Var4, zq5Var6, umVar3, f13Var, (byte) 1);
                    zq5Var2 = zq5Var6;
                    umVar2 = umVar3;
                    b33Var2.k0(objP);
                } else {
                    obj3 = obj2;
                    im1Var4 = im1Var3;
                    umVar2 = umVar3;
                    zq5Var2 = zq5Var6;
                }
                sd0.a(r14, (f13) objP, b33Var2, r14, 1);
                final r02 r02Var = (r02) b33Var2.k(jg1.i);
                mp2 mp2Var = l68.c;
                zI2 = b33Var2.i(umVar2);
                objP2 = b33Var2.P();
                if (!zI2 || objP2 == obj3) {
                    objP2 = new cc1(umVar2, (byte) 14);
                    b33Var2.k0(objP2);
                }
                ll5 ll5VarC = yd5.C(mp2Var, (h13) objP2);
                final List list5 = list;
                final zq5 zq5Var8 = zq5Var;
                final um umVar6 = umVar;
                x13 x13Var = new x13() { // from class: ga7
                    @Override // defpackage.x13
                    public final Object d(Object obj5, Object obj6, Object obj7) {
                        Object ja7Var;
                        um umVar7;
                        f13 f13Var2;
                        b86 b86Var6;
                        a86 a86Var2;
                        List list6;
                        zq5 zq5Var9;
                        qe0 qe0Var = (qe0) obj5;
                        lf1 lf1Var2 = (lf1) obj6;
                        int iIntValue = ((Integer) obj7).intValue();
                        qe0Var.getClass();
                        long j2 = qe0Var.b;
                        byte b2 = 2;
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((b33) lf1Var2).g(qe0Var) ? 4 : 2;
                        }
                        b33 b33Var3 = (b33) lf1Var2;
                        if (b33Var3.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                            float fH = qi1.h(j2);
                            float fG = qi1.g(j2);
                            mp2 mp2Var2 = l68.c;
                            um umVar8 = umVar4;
                            boolean zI7 = b33Var3.i(umVar8) | b33Var3.d(fG);
                            Object objP22 = b33Var3.P();
                            Object obj8 = kf1.a;
                            if (zI7 || objP22 == obj8) {
                                objP22 = new ex4(umVar8, fG, b2);
                                b33Var3.k0(objP22);
                            }
                            ll5 ll5VarC2 = yd5.C(mp2Var2, (h13) objP22);
                            r02 r02Var2 = r02Var;
                            boolean zG = b33Var3.g(r02Var2);
                            im1 im1Var6 = im1Var4;
                            boolean zI8 = zG | b33Var3.i(im1Var6) | b33Var3.i(umVar8) | b33Var3.d(fG);
                            um umVar9 = umVar2;
                            boolean zI9 = zI8 | b33Var3.i(umVar9);
                            f13 f13Var3 = f13Var;
                            boolean zG2 = zI9 | b33Var3.g(f13Var3);
                            List list7 = list5;
                            boolean zI10 = zG2 | b33Var3.i(list7) | b33Var3.d(fH);
                            Object objP23 = b33Var3.P();
                            zq5 zq5Var10 = zq5Var2;
                            b86 b86Var7 = b86Var3;
                            a86 a86Var3 = a86Var;
                            zq5 zq5Var11 = zq5Var3;
                            if (zI10 || objP23 == obj8) {
                                ja7Var = new ja7(r02Var2, im1Var6, fG, fH, zq5Var4, umVar8, zq5Var10, umVar9, f13Var3, b86Var7, a86Var3, list7, zq5Var11);
                                umVar7 = umVar9;
                                f13Var2 = f13Var3;
                                b86Var6 = b86Var7;
                                a86Var2 = a86Var3;
                                list6 = list7;
                                zq5Var9 = zq5Var11;
                                b33Var3.k0(ja7Var);
                            } else {
                                zq5Var9 = zq5Var11;
                                list6 = list7;
                                umVar7 = umVar9;
                                b86Var6 = b86Var7;
                                a86Var2 = a86Var3;
                                ja7Var = objP23;
                                f13Var2 = f13Var3;
                            }
                            ll5 ll5VarB = xt8.b(ll5VarC2, list6, (PointerInputEventHandler) ja7Var);
                            b85 b85VarC = de0.c(t.j0, false);
                            int iHashCode = Long.hashCode(b33Var3.U);
                            sb6 sb6VarM = b33Var3.m();
                            ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarB);
                            ff1.l.getClass();
                            b33Var3.e0();
                            List list8 = list6;
                            if (b33Var3.T) {
                                b33Var3.l(p74.W0);
                            } else {
                                b33Var3.n0();
                            }
                            nl8.B(b33Var3, t.O0, b85VarC);
                            nl8.B(b33Var3, t.N0, sb6VarM);
                            nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                            nl8.y(b33Var3);
                            nl8.B(b33Var3, t.M0, ll5VarB2);
                            Object obj9 = umVar6;
                            boolean zI11 = b33Var3.i(obj9);
                            Object objP24 = b33Var3.P();
                            if (zI11 || objP24 == obj8) {
                                Object kbVar = new kb(obj9, (Object) b86Var2, (Object) b86Var, zq5Var8, (byte) 26);
                                b33Var3.k0(kbVar);
                                objP24 = kbVar;
                            }
                            l80.a(mp2Var2, (h13) objP24, b33Var3, 6);
                            int iH = b86Var6.h();
                            pj8 pj8Var = vmVarB2;
                            boolean zG3 = b33Var3.g(pj8Var);
                            Object objP25 = b33Var3.P();
                            if (zG3 || objP25 == obj8) {
                                objP25 = new lq(pj8Var, (byte) 21);
                                b33Var3.k0(objP25);
                            }
                            ll5 ll5VarC3 = yd5.C(mp2Var2, (h13) objP25);
                            Integer numValueOf3 = Integer.valueOf(iH);
                            Object objP26 = b33Var3.P();
                            if (objP26 == obj8) {
                                objP26 = new mq4(zq5Var9, (byte) 29);
                                b33Var3.k0(objP26);
                            }
                            ce1 ce1VarY = rw.Y(1474710107, new pq4(ta7Var, list8, im1Var6, context, zq5VarP, zq5Var5), b33Var3);
                            a86 a86Var4 = a86Var2;
                            y76.b(numValueOf3, ll5VarC3, (h13) objP26, null, "storyPage", null, ce1VarY, b33Var3, 1597824, 40);
                            int size = list8.size();
                            Object objP27 = b33Var3.P();
                            if (objP27 == obj8) {
                                objP27 = new he(b86Var6, (byte) 2);
                                b33Var3.k0(objP27);
                            }
                            f13 f13Var4 = (f13) objP27;
                            Object objP28 = b33Var3.P();
                            if (objP28 == obj8) {
                                objP28 = new bq4(a86Var4, (byte) 1);
                                b33Var3.k0(objP28);
                            }
                            f13 f13Var5 = (f13) objP28;
                            long j3 = ((p81) vmVarA.getValue()).a;
                            boolean zI12 = b33Var3.i(im1Var6) | b33Var3.i(umVar7) | b33Var3.g(f13Var2);
                            Object objP29 = b33Var3.P();
                            if (zI12 || objP29 == obj8) {
                                Object ea7Var = new ea7(im1Var6, zq5Var10, umVar7, f13Var2, (byte) 0);
                                b33Var3.k0(ea7Var);
                                objP29 = ea7Var;
                            }
                            f13 f13Var6 = (f13) objP29;
                            pj8 pj8Var2 = vmVarB;
                            boolean zG4 = b33Var3.g(pj8Var2);
                            Object objP30 = b33Var3.P();
                            if (zG4 || objP30 == obj8) {
                                objP30 = new lq(pj8Var2, (byte) 22);
                                b33Var3.k0(objP30);
                            }
                            s38.c0(size, f13Var4, f13Var5, j3, str, f13Var6, yd5.C(il5.b, (h13) objP30), b33Var3, 432);
                            b33Var3.q(true);
                        } else {
                            b33Var3.V();
                        }
                        return dj9.a;
                    }
                };
                b33Var = b33Var2;
                st3.c(ll5VarC, null, rw.Y(309266091, x13Var, b33Var), b33Var, 3072, 6);
            }
            objP21 = new a45(view, z5, null, (byte) 1);
            b33Var2.k0(objP21);
            mj7.X(boolValueOf2, view, (v13) objP21, b33Var2);
            im1Var3 = im1Var2;
            zI = b33Var2.i(im1Var3) | b33Var2.i(umVar3) | ((i3 & 896) != 256 ? true : r14);
            objP = b33Var2.P();
            if (zI) {
                obj3 = obj2;
                im1Var4 = im1Var3;
                objP = new ea7(im1Var4, zq5Var6, umVar3, f13Var, (byte) 1);
                zq5Var2 = zq5Var6;
                umVar2 = umVar3;
                b33Var2.k0(objP);
                sd0.a(r14, (f13) objP, b33Var2, r14, 1);
                final r02 r02Var2 = (r02) b33Var2.k(jg1.i);
                mp2 mp2Var2 = l68.c;
                zI2 = b33Var2.i(umVar2);
                objP2 = b33Var2.P();
                if (!zI2) {
                    objP2 = new cc1(umVar2, (byte) 14);
                    b33Var2.k0(objP2);
                    ll5 ll5VarC2 = yd5.C(mp2Var2, (h13) objP2);
                    final List list52 = list;
                    final zq5 zq5Var82 = zq5Var;
                    final um umVar62 = umVar;
                    x13 x13Var2 = new x13() { // from class: ga7
                        @Override // defpackage.x13
                        public final Object d(Object obj5, Object obj6, Object obj7) {
                            Object ja7Var;
                            um umVar7;
                            f13 f13Var2;
                            b86 b86Var6;
                            a86 a86Var2;
                            List list6;
                            zq5 zq5Var9;
                            qe0 qe0Var = (qe0) obj5;
                            lf1 lf1Var2 = (lf1) obj6;
                            int iIntValue = ((Integer) obj7).intValue();
                            qe0Var.getClass();
                            long j2 = qe0Var.b;
                            byte b2 = 2;
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((b33) lf1Var2).g(qe0Var) ? 4 : 2;
                            }
                            b33 b33Var3 = (b33) lf1Var2;
                            if (b33Var3.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                                float fH = qi1.h(j2);
                                float fG = qi1.g(j2);
                                mp2 mp2Var22 = l68.c;
                                um umVar8 = umVar4;
                                boolean zI7 = b33Var3.i(umVar8) | b33Var3.d(fG);
                                Object objP22 = b33Var3.P();
                                Object obj8 = kf1.a;
                                if (zI7 || objP22 == obj8) {
                                    objP22 = new ex4(umVar8, fG, b2);
                                    b33Var3.k0(objP22);
                                }
                                ll5 ll5VarC22 = yd5.C(mp2Var22, (h13) objP22);
                                r02 r02Var22 = r02Var2;
                                boolean zG = b33Var3.g(r02Var22);
                                im1 im1Var6 = im1Var4;
                                boolean zI8 = zG | b33Var3.i(im1Var6) | b33Var3.i(umVar8) | b33Var3.d(fG);
                                um umVar9 = umVar2;
                                boolean zI9 = zI8 | b33Var3.i(umVar9);
                                f13 f13Var3 = f13Var;
                                boolean zG2 = zI9 | b33Var3.g(f13Var3);
                                List list7 = list52;
                                boolean zI10 = zG2 | b33Var3.i(list7) | b33Var3.d(fH);
                                Object objP23 = b33Var3.P();
                                zq5 zq5Var10 = zq5Var2;
                                b86 b86Var7 = b86Var3;
                                a86 a86Var3 = a86Var;
                                zq5 zq5Var11 = zq5Var3;
                                if (zI10 || objP23 == obj8) {
                                    ja7Var = new ja7(r02Var22, im1Var6, fG, fH, zq5Var4, umVar8, zq5Var10, umVar9, f13Var3, b86Var7, a86Var3, list7, zq5Var11);
                                    umVar7 = umVar9;
                                    f13Var2 = f13Var3;
                                    b86Var6 = b86Var7;
                                    a86Var2 = a86Var3;
                                    list6 = list7;
                                    zq5Var9 = zq5Var11;
                                    b33Var3.k0(ja7Var);
                                } else {
                                    zq5Var9 = zq5Var11;
                                    list6 = list7;
                                    umVar7 = umVar9;
                                    b86Var6 = b86Var7;
                                    a86Var2 = a86Var3;
                                    ja7Var = objP23;
                                    f13Var2 = f13Var3;
                                }
                                ll5 ll5VarB = xt8.b(ll5VarC22, list6, (PointerInputEventHandler) ja7Var);
                                b85 b85VarC = de0.c(t.j0, false);
                                int iHashCode = Long.hashCode(b33Var3.U);
                                sb6 sb6VarM = b33Var3.m();
                                ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarB);
                                ff1.l.getClass();
                                b33Var3.e0();
                                List list8 = list6;
                                if (b33Var3.T) {
                                    b33Var3.l(p74.W0);
                                } else {
                                    b33Var3.n0();
                                }
                                nl8.B(b33Var3, t.O0, b85VarC);
                                nl8.B(b33Var3, t.N0, sb6VarM);
                                nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                                nl8.y(b33Var3);
                                nl8.B(b33Var3, t.M0, ll5VarB2);
                                Object obj9 = umVar62;
                                boolean zI11 = b33Var3.i(obj9);
                                Object objP24 = b33Var3.P();
                                if (zI11 || objP24 == obj8) {
                                    Object kbVar = new kb(obj9, (Object) b86Var2, (Object) b86Var, zq5Var82, (byte) 26);
                                    b33Var3.k0(kbVar);
                                    objP24 = kbVar;
                                }
                                l80.a(mp2Var22, (h13) objP24, b33Var3, 6);
                                int iH = b86Var6.h();
                                pj8 pj8Var = vmVarB2;
                                boolean zG3 = b33Var3.g(pj8Var);
                                Object objP25 = b33Var3.P();
                                if (zG3 || objP25 == obj8) {
                                    objP25 = new lq(pj8Var, (byte) 21);
                                    b33Var3.k0(objP25);
                                }
                                ll5 ll5VarC3 = yd5.C(mp2Var22, (h13) objP25);
                                Integer numValueOf3 = Integer.valueOf(iH);
                                Object objP26 = b33Var3.P();
                                if (objP26 == obj8) {
                                    objP26 = new mq4(zq5Var9, (byte) 29);
                                    b33Var3.k0(objP26);
                                }
                                ce1 ce1VarY = rw.Y(1474710107, new pq4(ta7Var, list8, im1Var6, context, zq5VarP, zq5Var5), b33Var3);
                                a86 a86Var4 = a86Var2;
                                y76.b(numValueOf3, ll5VarC3, (h13) objP26, null, "storyPage", null, ce1VarY, b33Var3, 1597824, 40);
                                int size = list8.size();
                                Object objP27 = b33Var3.P();
                                if (objP27 == obj8) {
                                    objP27 = new he(b86Var6, (byte) 2);
                                    b33Var3.k0(objP27);
                                }
                                f13 f13Var4 = (f13) objP27;
                                Object objP28 = b33Var3.P();
                                if (objP28 == obj8) {
                                    objP28 = new bq4(a86Var4, (byte) 1);
                                    b33Var3.k0(objP28);
                                }
                                f13 f13Var5 = (f13) objP28;
                                long j3 = ((p81) vmVarA.getValue()).a;
                                boolean zI12 = b33Var3.i(im1Var6) | b33Var3.i(umVar7) | b33Var3.g(f13Var2);
                                Object objP29 = b33Var3.P();
                                if (zI12 || objP29 == obj8) {
                                    Object ea7Var = new ea7(im1Var6, zq5Var10, umVar7, f13Var2, (byte) 0);
                                    b33Var3.k0(ea7Var);
                                    objP29 = ea7Var;
                                }
                                f13 f13Var6 = (f13) objP29;
                                pj8 pj8Var2 = vmVarB;
                                boolean zG4 = b33Var3.g(pj8Var2);
                                Object objP30 = b33Var3.P();
                                if (zG4 || objP30 == obj8) {
                                    objP30 = new lq(pj8Var2, (byte) 22);
                                    b33Var3.k0(objP30);
                                }
                                s38.c0(size, f13Var4, f13Var5, j3, str, f13Var6, yd5.C(il5.b, (h13) objP30), b33Var3, 432);
                                b33Var3.q(true);
                            } else {
                                b33Var3.V();
                            }
                            return dj9.a;
                        }
                    };
                    b33Var = b33Var2;
                    st3.c(ll5VarC2, null, rw.Y(309266091, x13Var2, b33Var), b33Var, 3072, 6);
                }
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fa7(ta7Var, str, f13Var, i2, (byte) 1);
        }
    }

    public static final void l(um umVar, im1 im1Var, f13 f13Var, zq5 zq5Var) {
        if (((Boolean) zq5Var.getValue()).booleanValue()) {
            return;
        }
        zq5Var.setValue(Boolean.TRUE);
        rr5.Y(im1Var, null, null, new jo1(umVar, f13Var, null, (byte) 1), 3);
    }

    public static final void m(a86 a86Var, List list, b86 b86Var, zq5 zq5Var, int i2) {
        if (i2 < 0) {
            a86Var.i(0.0f);
        } else {
            if (i2 > r55.R(list)) {
                a86Var.i(1.0f);
                return;
            }
            zq5Var.setValue(Boolean.valueOf(i2 >= b86Var.h()));
            a86Var.i(0.0f);
            b86Var.i(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(tk7 tk7Var, wp7 wp7Var, lf1 lf1Var, int i2) {
        wp7 wp7Var2;
        Integer num;
        Integer numValueOf;
        boolean z2;
        zh0 zh0Var;
        ne1 ne1Var;
        k76 k76Var;
        vs vsVar;
        il5 il5Var;
        int i3;
        ne1 ne1Var2;
        lb0 lb0Var;
        ne1 ne1Var3;
        ne1 ne1Var4;
        rk7 rk7Var;
        mp2 mp2Var;
        do3 do3Var;
        boolean z3;
        zh0 zh0Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(990090371);
        int i4 = i2 | (b33Var.i(wp7Var) ? 32 : 16);
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            zt5 zt5Var = (zt5) b33Var.k(cu5.a);
            boolean zO0 = tt3.o0(tk7Var, mk7.a);
            rk7 rk7Var2 = rk7.a;
            if (zO0) {
                numValueOf = Integer.valueOf(R.string.look_tab_library);
            } else if (tt3.o0(tk7Var, rk7Var2)) {
                numValueOf = Integer.valueOf(R.string.look_tab_you);
            } else {
                num = null;
                mp2 mp2Var2 = l68.c;
                ll5 ll5VarO = bi1.O(mp2Var2, bi1.m);
                vs vsVar2 = rw.e;
                lb0 lb0Var2 = t.v0;
                ka1 ka1VarA = ia1.a(vsVar2, lb0Var2, b33Var, 0);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarO);
                ff1.l.getClass();
                b33Var.e0();
                z2 = b33Var.T;
                do3 do3Var2 = p74.W0;
                if (z2) {
                    b33Var.n0();
                } else {
                    b33Var.l(do3Var2);
                }
                ne1 ne1Var5 = t.O0;
                nl8.B(b33Var, ne1Var5, ka1VarA);
                ne1 ne1Var6 = t.N0;
                nl8.B(b33Var, ne1Var6, sb6VarM);
                Integer numValueOf2 = Integer.valueOf(iHashCode);
                ne1 ne1Var7 = t.P0;
                nl8.B(b33Var, ne1Var7, numValueOf2);
                nl8.y(b33Var);
                ne1 ne1Var8 = t.M0;
                nl8.B(b33Var, ne1Var8, ll5VarB);
                zh0 zh0Var3 = kf1.a;
                il5 il5Var2 = il5.b;
                if (num != null) {
                    b33Var.b0(-538115262);
                    yq yqVar = wp7Var.f;
                    boolean zI = b33Var.i(zt5Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var3) {
                        zh0Var2 = zh0Var3;
                        objP = new yq(zt5Var, (byte) 15);
                        b33Var.k0(objP);
                    } else {
                        zh0Var2 = zh0Var3;
                    }
                    zh0Var = zh0Var2;
                    ne1Var = ne1Var6;
                    rw.d(yqVar, (f13) objP, rr5.j0(il5Var2, 8.0f, 4.0f, 0.0f, 0.0f, 12), b33Var, 384, 0);
                    b33Var.q(false);
                    i3 = 0;
                    ne1Var2 = ne1Var7;
                    ne1Var3 = ne1Var8;
                    lb0Var = lb0Var2;
                    k76Var = k76Var2;
                    rk7Var = rk7Var2;
                    ne1Var4 = ne1Var5;
                    mp2Var = mp2Var2;
                    do3Var = do3Var2;
                    vsVar = vsVar2;
                    il5Var = il5Var2;
                } else {
                    zh0Var = zh0Var3;
                    ne1Var = ne1Var6;
                    b33Var.b0(-537949784);
                    k76Var = k76Var2;
                    vsVar = vsVar2;
                    il5Var = il5Var2;
                    i3 = 0;
                    ne1Var2 = ne1Var7;
                    lb0Var = lb0Var2;
                    ne1Var3 = ne1Var8;
                    ne1Var4 = ne1Var5;
                    rk7Var = rk7Var2;
                    mp2Var = mp2Var2;
                    do3Var = do3Var2;
                    z69.b(un9.i(num.intValue(), b33Var), rr5.j0(il5Var2, 20.0f, 18.0f, 0.0f, 12.0f, 4), k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).a, b33Var, 48, 0, 131064);
                    b33Var = b33Var;
                    b33Var.q(false);
                }
                if (tt3.o0(tk7Var, rk7Var)) {
                    boolean z4 = i3;
                    k76 k76Var3 = k76Var;
                    ne1 ne1Var9 = ne1Var;
                    ne1 ne1Var10 = ne1Var4;
                    ne1 ne1Var11 = ne1Var2;
                    ne1 ne1Var12 = ne1Var3;
                    do3 do3Var3 = do3Var;
                    wp7Var2 = wp7Var;
                    b33Var.b0(-537330280);
                    b85 b85VarC = de0.c(t.n0, z4);
                    int iHashCode2 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM2 = b33Var.m();
                    ll5 ll5VarB2 = bi1.B(b33Var, mp2Var);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var3);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var10, b85VarC);
                    nl8.B(b33Var, ne1Var9, sb6VarM2);
                    fo0.t(iHashCode2, b33Var, ne1Var11, b33Var);
                    nl8.B(b33Var, ne1Var12, ll5VarB2);
                    b33 b33Var2 = b33Var;
                    z69.b(un9.i(num == null ? R.string.look_page_missing : R.string.coming_soon, b33Var), null, k76Var3.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var2, 0, 0, 131066);
                    b33Var = b33Var2;
                    z3 = true;
                    b33Var.q(true);
                    b33Var.q(false);
                } else {
                    b33Var.b0(-537758266);
                    ll5 ll5VarH = bi1.h(rr5.B(l68.f(rr5.h0(il5Var, 16.0f, 0.0f, 2), 1.0f), hk7.b(22.0f)), k76Var.b, oz.z);
                    ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var, i3);
                    int iHashCode3 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM3 = b33Var.m();
                    ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, ka1VarA2);
                    nl8.B(b33Var, ne1Var, sb6VarM3);
                    fo0.t(iHashCode3, b33Var, ne1Var2, b33Var);
                    nl8.B(b33Var, ne1Var3, ll5VarB3);
                    String strI = un9.i(R.string.settings, b33Var);
                    hl3 hl3Var = tq1.p;
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(hl3Var, "settings");
                    int i5 = i4 & 112;
                    int i6 = (i5 == 32 || b33Var.i(wp7Var)) ? 1 : i3;
                    Object objP2 = b33Var.P();
                    zh0 zh0Var4 = zh0Var;
                    if (i6 != 0 || objP2 == zh0Var4) {
                        objP2 = new i8(wp7Var, (byte) 21);
                        b33Var.k0(objP2);
                    }
                    b33 b33Var3 = b33Var;
                    wp7Var2 = wp7Var;
                    am7.i(strI, null, hl3VarF, false, (f13) objP2, null, null, null, 0, 0, 0L, false, null, b33Var3, 0, 0, 65514);
                    String strI2 = un9.i(R.string.settings_part_about, b33Var3);
                    hl3 hl3VarF2 = wl1.f(null, "info");
                    boolean z5 = i5 == 32 || b33Var3.i(wp7Var2);
                    Object objP3 = b33Var3.P();
                    if (z5 || objP3 == zh0Var4) {
                        objP3 = new i8(wp7Var2, (byte) 22);
                        b33Var3.k0(objP3);
                    }
                    am7.i(strI2, null, hl3VarF2, false, (f13) objP3, null, null, null, 0, 0, 0L, false, null, b33Var3, 0, 0, 65514);
                    b33Var = b33Var3;
                    b33Var.q(true);
                    b33Var.q(false);
                    z3 = true;
                }
                b33Var.q(z3);
            }
            num = numValueOf;
            mp2 mp2Var22 = l68.c;
            ll5 ll5VarO2 = bi1.O(mp2Var22, bi1.m);
            vs vsVar22 = rw.e;
            lb0 lb0Var22 = t.v0;
            ka1 ka1VarA3 = ia1.a(vsVar22, lb0Var22, b33Var, 0);
            int iHashCode4 = Long.hashCode(b33Var.U);
            sb6 sb6VarM4 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, ll5VarO2);
            ff1.l.getClass();
            b33Var.e0();
            z2 = b33Var.T;
            do3 do3Var22 = p74.W0;
            if (z2) {
            }
            ne1 ne1Var52 = t.O0;
            nl8.B(b33Var, ne1Var52, ka1VarA3);
            ne1 ne1Var62 = t.N0;
            nl8.B(b33Var, ne1Var62, sb6VarM4);
            Integer numValueOf22 = Integer.valueOf(iHashCode4);
            ne1 ne1Var72 = t.P0;
            nl8.B(b33Var, ne1Var72, numValueOf22);
            nl8.y(b33Var);
            ne1 ne1Var82 = t.M0;
            nl8.B(b33Var, ne1Var82, ll5VarB4);
            zh0 zh0Var32 = kf1.a;
            il5 il5Var22 = il5.b;
            if (num != null) {
            }
            if (tt3.o0(tk7Var, rk7Var)) {
            }
            b33Var.q(z3);
        } else {
            wp7Var2 = wp7Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8((Object) tk7Var, (Object) wp7Var2, i2, (byte) 12);
        }
    }

    public static void o(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            df5.d(i4, u06.u("startIndex: ", i2, ", endIndex: ", i3, ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            qi0.n(u06.j(i2, i3, "startIndex: ", " > endIndex: "));
        }
    }

    public static void p(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            df5.d(i4, u06.u("fromIndex: ", i2, ", toIndex: ", i3, ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            qi0.n(u06.j(i2, i3, "fromIndex: ", " > toIndex: "));
        }
    }

    public static final void q(long j2, q26 q26Var) {
        if (q26Var == q26.X) {
            if (qi1.g(j2) != Integer.MAX_VALUE) {
                return;
            }
            jq3.c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        } else {
            if (qi1.h(j2) != Integer.MAX_VALUE) {
                return;
            }
            jq3.c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static final long r(InputStream inputStream, OutputStream outputStream, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        int i3 = inputStream.read(bArr);
        long j2 = 0;
        while (i3 >= 0) {
            outputStream.write(bArr, 0, i3);
            j2 += i3;
            i3 = inputStream.read(bArr);
        }
        return j2;
    }

    public static String s(zn0 zn0Var, Integer num) {
        if (num == null) {
            return null;
        }
        try {
            if (num.intValue() == 1) {
                vo0.a("0");
                lp0 lp0VarB = zn0Var.b("0");
                CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
                key.getClass();
                Integer num2 = (Integer) ((uk0) lp0VarB).h(key);
                if (num2 != null && num2.intValue() == 1) {
                    return "1";
                }
            } else if (num.intValue() == 0) {
                vo0.a("1");
                lp0 lp0VarB2 = zn0Var.b("1");
                CameraCharacteristics.Key key2 = CameraCharacteristics.LENS_FACING;
                key2.getClass();
                Integer num3 = (Integer) ((uk0) lp0VarB2).h(key2);
                if (num3 != null && num3.intValue() == 0) {
                    return "0";
                }
            }
            return null;
        } catch (y42 unused) {
            if (!o32.P(6, "CXCP")) {
                return null;
            }
            Log.e("CXCP", "Received Do Not Disturb exception while deciding camera id to skip. Please turn off Do Not Disturb mode");
            return null;
        }
    }

    public static Bitmap t(byte[] bArr, int i2, BitmapFactory.Options options, int i3) throws IOException {
        int i4 = 0;
        if (i3 != -1) {
            if (options == null) {
                options = new BitmapFactory.Options();
            }
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, i2, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = 1;
            for (int iMax = Math.max(options.outWidth, options.outHeight); iMax > i3; iMax /= 2) {
                options.inSampleSize *= 2;
            }
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i2, options);
        if (options != null) {
            options.inSampleSize = 1;
        }
        if (bitmapDecodeByteArray == null) {
            throw m86.a(new IllegalStateException(), "Could not decode image data");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            vj2 vj2Var = new vj2(byteArrayInputStream);
            byteArrayInputStream.close();
            switch (vj2Var.c(1, "Orientation")) {
                case 3:
                case 4:
                    i4 = 180;
                    break;
                case 5:
                case 8:
                    i4 = 270;
                    break;
                case 6:
                case 7:
                    i4 = 90;
                    break;
            }
            if (i4 == 0) {
                return bitmapDecodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i4);
            return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
        } finally {
        }
    }

    public static final hl3 u() {
        hl3 hl3Var = B;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.CloudDone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(19.35f, 10.04f);
        w86VarD.d(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
        w86VarD.d(9.11f, 4.0f, 6.6f, 5.64f, 5.35f, 8.04f);
        w86VarD.d(2.34f, 8.36f, 0.0f, 10.91f, 0.0f, 14.0f);
        w86VarD.e(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        w86VarD.g(13.0f);
        w86VarD.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        w86VarD.e(0.0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
        w86VarD.c();
        w86VarD.j(10.71f, 16.29f);
        w86VarD.e(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        w86VarD.h(7.2f, 14.2f);
        w86VarD.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        w86VarD.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        w86VarD.h(10.0f, 14.18f);
        w86VarD.i(4.48f, -4.48f);
        w86VarD.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        w86VarD.e(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        w86VarD.i(-5.18f, 5.18f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        B = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 v() {
        hl3 hl3Var = C;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Contrast", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 22.0f);
        w86VarD.e(5.52f, 0.0f, 10.0f, -4.48f, 10.0f, -10.0f);
        w86VarD.k(17.52f, 2.0f, 12.0f, 2.0f);
        w86VarD.k(2.0f, 6.48f, 2.0f, 12.0f);
        w86VarD.k(6.48f, 22.0f, 12.0f, 22.0f);
        w86VarD.c();
        w86VarD.j(13.0f, 4.07f);
        w86VarD.e(3.94f, 0.49f, 7.0f, 3.85f, 7.0f, 7.93f);
        w86VarD.l(-3.05f, 7.44f, -7.0f, 7.93f);
        w86VarD.m(4.07f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        C = hl3VarD;
        return hl3VarD;
    }

    public static int w(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i7 = t[i6];
        if (i3 == 2) {
            i7 /= 2;
        } else if (i3 == 0) {
            i7 /= 4;
        }
        int i8 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? u[i5 - 1] : v[i5 - 1]) * 12) / i7) + i8) * 4;
        }
        int i9 = i3 == 3 ? i4 == 2 ? w[i5 - 1] : x[i5 - 1] : y[i5 - 1];
        if (i3 == 3) {
            return ((i9 * 144) / i7) + i8;
        }
        return (((i4 == 1 ? 72 : 144) * i9) / i7) + i8;
    }

    public static ll5 x(ll5 ll5Var, aq5 aq5Var) {
        return ll5Var.c(new hf3(aq5Var));
    }

    public static final int y(oa4 oa4Var, boolean z2) {
        int i2;
        int iA;
        if (z2) {
            i2 = oa4Var.c();
            iA = oa4Var.f();
        } else {
            i2 = oa4Var.i();
            iA = oa4Var.a();
        }
        return iA + i2;
    }

    public static final View z(b02 b02Var) {
        if (!((kl5) b02Var).X.r0) {
            gq3.b("Cannot get View because the Modifier node is not currently attached.");
        }
        return (View) s74.a(eh9.A0(b02Var));
    }
}
