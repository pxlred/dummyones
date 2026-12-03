package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;
import android.view.TextureView;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ck implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ ck(List list, im1 im1Var, k35 k35Var, fc5 fc5Var, Context context, f13 f13Var) {
        this.X = (byte) 7;
        this.Y = list;
        this.h0 = im1Var;
        this.i0 = k35Var;
        this.j0 = fc5Var;
        this.k0 = context;
        this.Z = f13Var;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0444 A[LOOP:4: B:75:0x03bb->B:105:0x0444, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x041a  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        List list;
        ArrayList arrayList;
        int i;
        boolean z;
        int i2;
        byte b = 7;
        ek1 ek1Var = null;
        byte b2 = 3;
        byte b3 = 2;
        int i3 = 0;
        switch (this.X) {
            case 0:
                so6 so6Var = (so6) this.Y;
                f13 f13Var = (f13) this.Z;
                wo6 wo6Var = (wo6) this.h0;
                String str = (String) this.i0;
                y64 y64Var = (y64) this.j0;
                r02 r02Var = (r02) this.k0;
                so6Var.w0.addView(so6Var, so6Var.x0);
                so6Var.o(f13Var, wo6Var, str, y64Var, r02Var);
                return new ca(so6Var, (byte) 2);
            case 1:
                b31 b31Var = (b31) this.Y;
                zq5 zq5Var = (zq5) this.Z;
                fc5 fc5Var = (fc5) this.h0;
                File file = (File) this.i0;
                zq5 zq5Var2 = (zq5) this.j0;
                TextureView textureView = (TextureView) this.k0;
                ((k42) obj).getClass();
                b31Var.i = new q8(zq5Var, (byte) 4);
                b31Var.j = new eb(fc5Var, file, zq5Var2, (byte) 3);
                return new e0(b31Var, textureView, (byte) 2);
            case 2:
                List list2 = (List) this.Y;
                aj0 aj0Var = (aj0) this.Z;
                pj8 pj8Var = (pj8) this.h0;
                pj8 pj8Var2 = (pj8) this.j0;
                wp7 wp7Var = (wp7) this.k0;
                String str2 = (String) this.i0;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                lb4.b0(lb4Var, "head", new ce1(1527682049, true, new cw(aj0Var, pj8Var, list2, pj8Var2, (byte) 0)), 2);
                lb4Var.c0(list2.size(), new z8(new n((byte) 20), list2, (byte) 10), new b9(list2, (byte) 6), new ce1(2039820996, true, new pw(list2, wp7Var, str2, list2, (byte) 1)));
                return dj9.a;
            case 3:
                int i4 = 0;
                ud6[] ud6VarArr = (ud6[]) this.Y;
                List list3 = (List) this.Z;
                e85 e85Var = (e85) this.h0;
                yc7 yc7Var = (yc7) this.i0;
                yc7 yc7Var2 = (yc7) this.j0;
                fe0 fe0Var = (fe0) this.k0;
                td6 td6Var = (td6) obj;
                int length = ud6VarArr.length;
                while (i4 < length) {
                    ud6 ud6Var = ud6VarArr[i4];
                    ud6Var.getClass();
                    de0.d(td6Var, ud6Var, (x75) list3.get(i3), e85Var.getLayoutDirection(), yc7Var.X, yc7Var2.X, fe0Var.a);
                    i4++;
                    i3++;
                }
                return dj9.a;
            case 4:
                Context context = (Context) this.Y;
                bq bqVar = (bq) this.Z;
                zq5 zq5Var3 = (zq5) this.h0;
                zq5 zq5Var4 = (zq5) this.i0;
                zq5 zq5Var5 = (zq5) this.j0;
                zq5 zq5Var6 = (zq5) this.k0;
                List list4 = (List) obj;
                dj9 dj9Var = dj9.a;
                list4.getClass();
                if (!list4.isEmpty()) {
                    v2a v2aVar = sd0.s;
                    if (v2aVar == null || !v2aVar.d()) {
                        v2aVar = null;
                    }
                    v2a v2aVar2 = v2aVar != null ? v2aVar : null;
                    if (v2aVar2 == null) {
                        Handler handler = io5.a;
                        io5.a(context, R.string.menus_msg_not_available, new Object[0], false);
                    } else {
                        zq5Var6.setValue(rr5.Y(bqVar.b, null, null, new h81(list4, context, zq5Var3, zq5Var4, v2aVar2, zq5Var5, zq5Var6, null), 3));
                    }
                }
                return dj9Var;
            case 5:
                im1 im1Var = (im1) this.Y;
                Context context2 = (Context) this.Z;
                a30 a30Var = (a30) this.h0;
                wp7 wp7Var2 = (wp7) this.j0;
                i88 i88Var = (i88) this.k0;
                String str3 = (String) this.i0;
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    rr5.Y(im1Var, null, null, new gi2(i88Var, str3, null, (byte) 1), 3);
                } else {
                    Toast.makeText(context2, context2.getResources().getQuantityString(R.plurals.sound_eq_autoeq_saved, iIntValue, num), 0).show();
                    a30Var.i.setValue(null);
                    a30Var.j.clear();
                    wp7Var2.f.a();
                }
                return dj9.a;
            case 6:
                List list5 = (List) this.Y;
                t98 t98Var = (t98) this.Z;
                cp cpVar = (cp) this.h0;
                Context context3 = (Context) this.i0;
                th6 th6Var = (th6) this.j0;
                k76 k76Var = (k76) this.k0;
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                lb4Var2.c0(list5.size(), new yf4(new ff4((byte) 25), list5, b), new b9(list5, (byte) 24), new ce1(802480018, true, new se3(list5, t98Var, cpVar, context3, th6Var, k76Var, (byte) 1)));
                return dj9.a;
            case 7:
                List list6 = (List) this.Y;
                im1 im1Var2 = (im1) this.h0;
                k35 k35Var = (k35) this.i0;
                fc5 fc5Var2 = (fc5) this.j0;
                Context context4 = (Context) this.k0;
                f13 f13Var2 = (f13) this.Z;
                lb4 lb4Var3 = (lb4) obj;
                lb4Var3.getClass();
                lb4Var3.c0(list6.size(), null, new vv4(list6, (byte) 2), new ce1(802480018, true, new se3(list6, im1Var2, k35Var, fc5Var2, context4, f13Var2, (byte) 2)));
                return dj9.a;
            case 8:
                vz7 vz7Var = (vz7) this.Y;
                k76 k76Var2 = (k76) this.Z;
                zq5 zq5Var7 = (zq5) this.h0;
                xu2 xu2Var = (xu2) this.i0;
                wp7 wp7Var3 = (wp7) this.j0;
                List list7 = (List) this.k0;
                lb4 lb4Var4 = (lb4) obj;
                lb4Var4.getClass();
                lb4.b0(lb4Var4, "search", new ce1(10669259, true, new z6((Object) k76Var2, (Object) zq5Var7, (Object) xu2Var, (byte) 28)), 2);
                if (rp8.e0((String) zq5Var7.getValue())) {
                    lb4.b0(lb4Var4, "account", new ce1(1490212775, true, new fe3(b3, wp7Var3, list7)), 2);
                    int i5 = 0;
                    for (Object obj2 : bh3.a) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            r55.l0();
                            throw null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : (List) obj2) {
                            String str4 = (String) obj3;
                            if (list7 == null || !list7.isEmpty()) {
                                Iterator it = list7.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    if (((xz7) it.next()).a.equals(str4)) {
                                        arrayList2.add(obj3);
                                    }
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            lb4.b0(lb4Var4, u06.k(i5, "list"), new ce1(801973582, true, new z6((Object) arrayList2, (Object) list7, (Object) wp7Var3, (byte) 29)), 2);
                        }
                        i5 = i6;
                    }
                } else {
                    String str5 = (String) zq5Var7.getValue();
                    vz7Var.getClass();
                    str5.getClass();
                    gd7 gd7Var = vz7.b;
                    String strR = d6.R(str5);
                    List listR0 = rp8.r0(strR, new char[]{' '});
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : listR0) {
                        if (!rp8.e0((String) obj4)) {
                            arrayList3.add(obj4);
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        list = ge2.X;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = vz7Var.a;
                        int size = arrayList5.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj5 = arrayList5.get(i7);
                            i7++;
                            uz7 uz7Var = (uz7) obj5;
                            int size2 = arrayList3.size();
                            int i8 = 0;
                            int i9 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj6 = arrayList3.get(i8);
                                    i8++;
                                    String str6 = (String) obj6;
                                    String str7 = uz7Var.d;
                                    arrayList = arrayList5;
                                    String str8 = uz7Var.d;
                                    int i10 = size2;
                                    if (zp8.N(str7, str6, false)) {
                                        i = 120;
                                    } else {
                                        boolean z2 = false;
                                        List listR02 = rp8.r0(str8, new char[]{' '});
                                        if (listR02.isEmpty()) {
                                            z = z2;
                                            if (rp8.R(str8, str6, z)) {
                                                if (rp8.R(uz7Var.f, str6, z)) {
                                                    i2 = 40;
                                                } else if (rp8.R(uz7Var.g, str6, z)) {
                                                    i = 35;
                                                } else {
                                                    i2 = rp8.R(uz7Var.e, str6, z) ? 30 : 0;
                                                }
                                                if (i2 != 0) {
                                                    break;
                                                }
                                                i9 += i2;
                                                size2 = i10;
                                                arrayList5 = arrayList;
                                            } else {
                                                i = 80;
                                            }
                                        } else {
                                            Iterator it2 = listR02.iterator();
                                            while (it2.hasNext()) {
                                                String str9 = (String) it2.next();
                                                Iterator it3 = it2;
                                                boolean z3 = z2;
                                                if (zp8.N(str9, str6, z3)) {
                                                    i = 100;
                                                } else {
                                                    z2 = z3;
                                                    it2 = it3;
                                                }
                                            }
                                            z = z2;
                                            if (rp8.R(str8, str6, z)) {
                                            }
                                        }
                                    }
                                    i2 = i;
                                    if (i2 != 0) {
                                    }
                                } else {
                                    arrayList = arrayList5;
                                    if (tt3.o0(uz7Var.d, strR)) {
                                        i9 += 50;
                                    }
                                    arrayList4.add(new g76(uz7Var, Integer.valueOf(i9)));
                                }
                            }
                            arrayList5 = arrayList;
                        }
                        List listM1 = i81.m1(i81.k1(arrayList4, new iu(new sp7((byte) 2), (byte) 20)), 40);
                        ArrayList arrayList6 = new ArrayList(j81.r0(listM1, 10));
                        Iterator it4 = listM1.iterator();
                        while (it4.hasNext()) {
                            arrayList6.add((uz7) ((g76) it4.next()).X);
                        }
                        list = arrayList6;
                    }
                    if (list.isEmpty()) {
                        lb4.b0(lb4Var4, null, new ce1(1905291797, true, new vm3(k76Var2, (byte) 3)), 3);
                    } else {
                        lb4.b0(lb4Var4, "hits", new ce1(-230367124, true, new la4((Object) list, (Object) xu2Var, (Object) wp7Var3, (Object) zq5Var7, (byte) 24)), 2);
                    }
                }
                return dj9.a;
            case 9:
                qh8 qh8Var = (qh8) this.Y;
                List list8 = (List) this.Z;
                wp7 wp7Var4 = (wp7) this.h0;
                String str10 = (String) this.i0;
                List list9 = (List) this.j0;
                String str11 = (String) this.k0;
                lb4 lb4Var5 = (lb4) obj;
                lb4Var5.getClass();
                lb4.b0(lb4Var5, null, new ce1(-1895088602, true, new z38((Object) qh8Var, (Object) wp7Var4, (Object) str10, (byte) 1)), 3);
                e86 e86Var = qh8Var.k;
                if (!((Boolean) e86Var.getValue()).booleanValue() && list8.isEmpty()) {
                    lb4.b0(lb4Var5, null, bi1.e, 3);
                }
                if (((Boolean) e86Var.getValue()).booleanValue() && list8.isEmpty()) {
                    lb4.b0(lb4Var5, null, bi1.f, 3);
                }
                lb4Var5.c0(list8.size(), new ls7(new mh8((byte) 0), list8, (byte) 18), new vv4(list8, (byte) 24), new ce1(2039820996, true, new pw(list8, list9, str11, wp7Var4)));
                Integer num2 = (Integer) qh8Var.g.getValue();
                if (!((Boolean) e86Var.getValue()).booleanValue() && num2 != null && num2.intValue() > ((Number) qh8Var.h.getValue()).intValue() && !list8.isEmpty()) {
                    lb4.b0(lb4Var5, null, new ce1(1915827123, true, new ew(list8, b)), 3);
                }
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                i1a i1aVar = (i1a) this.Y;
                b86 b86Var = (b86) this.Z;
                a86 a86Var = (a86) this.h0;
                zq5 zq5Var8 = (zq5) this.i0;
                zq5 zq5Var9 = (zq5) this.j0;
                a86 a86Var2 = (a86) this.k0;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                b86Var.h();
                float fD0 = n92Var.D0(8.0f);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32));
                int i11 = i1aVar.a;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L));
                int i12 = i1aVar.b;
                float f = i12;
                float fH = a86Var.h() * Math.min(fIntBitsToFloat / i11, fIntBitsToFloat2 / f);
                float f2 = i11 * fH;
                float f3 = f * fH;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (((dy5) zq5Var8.getValue()).a >> 32)) + ((Float.intBitsToFloat((int) (n92Var.b() >> 32)) - f2) / 2.0f);
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (((dy5) zq5Var8.getValue()).a & 4294967295L)) + ((Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) - f3) / 2.0f);
                float f4 = fIntBitsToFloat3 + f2;
                float f5 = fIntBitsToFloat4 + f3;
                eq eqVarH0 = n92Var.H0();
                long jF = eqVarH0.F();
                eqVarH0.z().i();
                try {
                    ((n85) eqVarH0.Y).x(fIntBitsToFloat3, fIntBitsToFloat4, f4, f5, 1);
                    float f6 = ((int) (fIntBitsToFloat4 / fD0)) * fD0;
                    int i13 = 0;
                    while (f6 < f5) {
                        float f7 = ((int) (fIntBitsToFloat3 / fD0)) * fD0;
                        int i14 = i13;
                        while (f7 < f4) {
                            float f8 = fD0;
                            a86 a86Var3 = a86Var;
                            n92.I0(n92Var, i14 % 2 == 0 ? -3954994864717824L : -11017243949268992L, (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L), 0.0f, null, 0, 120);
                            f7 += f8;
                            i14++;
                            fD0 = f8;
                            a86Var = a86Var3;
                        }
                        f6 += fD0;
                        i13++;
                    }
                    a86 a86Var4 = a86Var;
                    wl1.t(eqVarH0, jF);
                    n92.v0(n92Var, i1aVar.i, 0L, (i11 << 32) | (i12 & 4294967295L), (k75.m0(fIntBitsToFloat3) << 32) | (k75.m0(fIntBitsToFloat4) & 4294967295L), (k75.m0(f2) << 32) | (k75.m0(f3) & 4294967295L), 0.0f, null, a86Var4.h() >= 3.0f ? 0 : 1, 480);
                    dy5 dy5Var = (dy5) zq5Var9.getValue();
                    if (dy5Var != null) {
                        long j = dy5Var.a;
                        float fD02 = n92Var.D0((a86Var2.h() * 64.0f) + 6.0f + 0.0f);
                        n92.X0(n92Var, -4294967296L, fD02, j, 0.0f, new bq8(n92Var.D0(2.0f), 0.0f, 0, 0, null, 30), 0, 104);
                        n92.X0(n92Var, p81.c(-72057594037927936L, 0.5f), fD02 + 1.5f, j, 0.0f, new bq8(n92Var.D0(1.0f), 0.0f, 0, 0, null, 30), 0, 104);
                    }
                    return dj9.a;
                } catch (Throwable th) {
                    wl1.t(eqVarH0, jF);
                    throw th;
                }
            default:
                aj0 aj0Var2 = (aj0) this.Y;
                im1 im1Var3 = (im1) this.Z;
                Context context5 = (Context) this.h0;
                bq bqVar2 = (bq) this.i0;
                zq5 zq5Var10 = (zq5) this.j0;
                zq5 zq5Var11 = (zq5) this.k0;
                Integer num3 = (Integer) obj;
                int iIntValue2 = num3.intValue();
                if (iIntValue2 == 0) {
                    aj0Var2.c1(r62.c, 0);
                    rr5.Y(im1Var3, mw1.Z, null, new u52(context5, bqVar2, ek1Var, b2), 2);
                } else if (iIntValue2 <= 0 || iIntValue2 * 1048576 >= ((q68) zq5Var10.getValue()).b) {
                    aj0Var2.c1(r62.c, num3);
                } else {
                    zq5Var11.setValue(num3);
                }
                return dj9.a;
        }
    }

    public /* synthetic */ ck(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.j0 = obj4;
        this.k0 = obj5;
        this.i0 = str;
    }

    public /* synthetic */ ck(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = obj5;
        this.k0 = obj6;
    }
}
