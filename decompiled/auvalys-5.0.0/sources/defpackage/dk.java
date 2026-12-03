package defpackage;

import ai.onnxruntime.OrtSession;
import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dk implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ dk(f13 f13Var, Context context, wp7 wp7Var, String str, bq bqVar, String str2) {
        this.X = (byte) 8;
        this.h0 = f13Var;
        this.Z = context;
        this.i0 = wp7Var;
        this.Y = str;
        this.j0 = bqVar;
        this.k0 = str2;
    }

    @Override // defpackage.f13
    public final Object a() throws IOException {
        int i = 0;
        int i2 = 1;
        byte b = 3;
        ek1 ek1Var = null;
        switch (this.X) {
            case 0:
                ((so6) this.Z).o((f13) this.h0, (wo6) this.i0, (String) this.Y, (y64) this.j0, (r02) this.k0);
                return dj9.a;
            case 1:
                vm vmVar = (vm) this.Z;
                Object obj = this.h0;
                bh9 bh9Var = (bh9) this.i0;
                Object li8Var = (qo) this.j0;
                Object obj2 = this.k0;
                String str = (String) this.Y;
                um umVar = vmVar.Y;
                if (umVar.a != bh9Var || !tt3.o0(umVar.c, str)) {
                    vmVar.Y = new um(vmVar.Y.e(), bh9Var, obj2, str);
                    i = 1;
                }
                if (!obj.equals(vmVar.Y.f.getValue())) {
                    i = 1;
                }
                if (obj2 != null && (li8Var instanceof li8)) {
                    li8 li8Var2 = (li8) li8Var;
                    if (!tt3.o0(li8Var2.c, obj2)) {
                        li8Var = new li8(li8Var2.a, li8Var2.b, obj2);
                    }
                }
                Object obj3 = li8Var;
                if (i != 0) {
                    yi8 yi8Var = vmVar.Z;
                    ek1 ek1Var2 = null;
                    if (yi8Var != null) {
                        yi8Var.j(null);
                    }
                    if (!tt3.o0(vmVar.Y.f.getValue(), obj)) {
                        vmVar.Z = rr5.Y(vmVar.X, null, lm1.h0, new m0((Object) vmVar, obj, obj3, ek1Var2, (byte) 3), 1);
                    }
                }
                return dj9.a;
            case 2:
                a30 a30Var = (a30) this.Z;
                e86 e86Var = a30Var.k;
                ck ckVar = new ck(this.h0, this.i0, (Object) a30Var, this.j0, this.k0, (String) this.Y, (byte) 5);
                u20 u20Var = (u20) a30Var.i.getValue();
                if (u20Var != null) {
                    List list = u20Var.b;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : list) {
                        if (a30Var.j.contains(((s20) obj4).a)) {
                            arrayList.add(obj4);
                        }
                    }
                    if (!arrayList.isEmpty() && !((Boolean) e86Var.getValue()).booleanValue()) {
                        e86Var.setValue(Boolean.TRUE);
                        rr5.Y(a30Var.c, null, null, new z20(arrayList, a30Var, ckVar, (ek1) null), 3);
                    }
                }
                return dj9.a;
            case 3:
                f13 f13Var = (f13) this.h0;
                Context context = (Context) this.Z;
                wp7 wp7Var = (wp7) this.i0;
                fk6 fk6Var = (fk6) this.j0;
                bq bqVar = (bq) this.k0;
                String str2 = (String) this.Y;
                f13Var.a();
                jn3 jn3Var = new jn3(bqVar, str2, ek1Var, b);
                String str3 = fk6Var.b;
                context.getClass();
                rr5.Y(qh5.a, null, null, new h04(context, wp7Var, false, str3, jn3Var, null), 3);
                return dj9.a;
            case 4:
                bq bqVar2 = (bq) this.Z;
                rr5.Y(bqVar2.b, null, null, new un(this.h0, this.i0, this.Y, (Object) bqVar2, this.j0, this.k0, (ek1) null, (byte) 5), 3);
                return dj9.a;
            case 5:
                h13 h13Var = (h13) this.Z;
                Context context2 = (Context) this.i0;
                String str4 = (String) this.Y;
                bq bqVar3 = (bq) this.j0;
                List list2 = (List) this.k0;
                f13 f13Var2 = (f13) this.h0;
                String string = context2.getString(R.string.menus_remove_download);
                string.getClass();
                String string2 = context2.getString(R.string.menus_remove_downloads_confirm, str4);
                String string3 = context2.getString(R.string.menus_delete);
                string3.getClass();
                h13Var.b(new eh5(string, string2, string3, true, false, new y40((Object) context2, (Object) bqVar3, (Object) list2, (Object) f13Var2, (byte) 13)));
                return dj9.a;
            case 6:
                bq bqVar4 = (bq) this.Z;
                f13 f13Var3 = (f13) this.h0;
                rr5.Y(bqVar4.b, null, null, new cj((Object) bqVar4, this.Y, this.i0, this.j0, this.k0, (ek1) null, (byte) 6), 3);
                f13Var3.a();
                return dj9.a;
            case 7:
                f13 f13Var4 = (f13) this.h0;
                Context context3 = (Context) this.Z;
                wp7 wp7Var2 = (wp7) this.i0;
                bq bqVar5 = (bq) this.j0;
                kj4 kj4Var = (kj4) this.k0;
                String str5 = (String) this.Y;
                f13Var4.a();
                context3.getClass();
                bqVar5.getClass();
                rr5.Y(qh5.a, null, null, new h04(context3, wp7Var2, false, str5, new ll(bqVar5, kj4Var, ek1Var, (byte) 8), null), 3);
                return dj9.a;
            case 8:
                f13 f13Var5 = (f13) this.h0;
                Context context4 = (Context) this.Z;
                wp7 wp7Var3 = (wp7) this.i0;
                String str6 = (String) this.Y;
                bq bqVar6 = (bq) this.j0;
                String str7 = (String) this.k0;
                f13Var5.a();
                jn3 jn3Var2 = new jn3(bqVar6, str7, ek1Var, (byte) 2);
                context4.getClass();
                rr5.Y(qh5.a, null, null, new h04(context4, wp7Var3, false, str6, jn3Var2, null), 3);
                return dj9.a;
            case 9:
                gp4 gp4Var = (gp4) this.Z;
                mx0 mx0Var = (mx0) this.h0;
                im1 im1Var = (im1) this.i0;
                bq bqVar7 = (bq) this.Y;
                Context context5 = (Context) this.j0;
                zt5 zt5Var = (zt5) this.k0;
                if (((String) mx0Var.c.getValue()) == null) {
                    mx0Var.c.setValue(gp4Var.a);
                    rr5.Y(im1Var, null, null, new cj((Object) bqVar7, (Object) gp4Var, (Object) mx0Var, (Object) context5, (Object) zt5Var, (ek1) null, (byte) 8), 3);
                }
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                im1 im1Var2 = (im1) this.Z;
                zq5 zq5Var = (zq5) this.h0;
                bq bqVar8 = (bq) this.i0;
                Context context6 = (Context) this.Y;
                zq5 zq5Var2 = (zq5) this.j0;
                zq5 zq5Var3 = (zq5) this.k0;
                zq5Var.setValue(Boolean.TRUE);
                rr5.Y(im1Var2, null, null, new cj((Object) bqVar8, (Object) context6, (Object) zq5Var2, (Object) zq5Var3, (Object) zq5Var, (ek1) null, (byte) 10), 3);
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                im1 im1Var3 = (im1) this.Z;
                zq5 zq5Var4 = (zq5) this.i0;
                k35 k35Var = (k35) this.Y;
                fc5 fc5Var = (fc5) this.j0;
                f13 f13Var6 = (f13) this.h0;
                Context context7 = (Context) this.k0;
                dj9 dj9Var = dj9.a;
                if (!((Boolean) zq5Var4.getValue()).booleanValue()) {
                    zq5Var4.setValue(Boolean.TRUE);
                    rr5.Y(im1Var3, null, null, new cj((Object) k35Var, (Object) fc5Var, (Object) f13Var6, (Object) context7, (Object) zq5Var4, (ek1) null, (byte) 13), 3);
                }
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                bq bqVar9 = (bq) this.Z;
                f13 f13Var7 = (f13) this.h0;
                zq5 zq5Var5 = (zq5) this.i0;
                zq5 zq5Var6 = (zq5) this.Y;
                xb8 xb8Var = (xb8) this.j0;
                wp7 wp7Var4 = (wp7) this.k0;
                String string4 = rp8.D0((String) zq5Var5.getValue()).toString();
                List listS0 = rp8.s0((String) zq5Var6.getValue(), new String[]{","}, 6);
                ArrayList arrayList2 = new ArrayList(j81.r0(listS0, 10));
                Iterator it = listS0.iterator();
                while (it.hasNext()) {
                    um2.u((String) it.next(), arrayList2);
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                while (i < size) {
                    Object obj5 = arrayList2.get(i);
                    i++;
                    if (((String) obj5).length() > 0) {
                        arrayList3.add(obj5);
                    }
                }
                rr5.Y(bqVar9.b, null, null, new nh5(xb8Var, arrayList3, bqVar9, string4, wp7Var4, null), 3);
                f13Var7.a();
                return dj9.a;
            case 13:
                mn7 mn7Var = (mn7) this.Z;
                to7 to7Var = (to7) this.h0;
                qn7 qn7Var = (qn7) this.i0;
                String str8 = (String) this.Y;
                Object obj6 = this.j0;
                Object[] objArr = (Object[]) this.k0;
                if (mn7Var.Y != qn7Var) {
                    mn7Var.Y = qn7Var;
                    i = 1;
                }
                if (tt3.o0(mn7Var.Z, str8)) {
                    i2 = i;
                } else {
                    mn7Var.Z = str8;
                }
                mn7Var.X = to7Var;
                mn7Var.h0 = obj6;
                mn7Var.i0 = objArr;
                pn7 pn7Var = mn7Var.j0;
                if (pn7Var != null && i2 != 0) {
                    ((z44) pn7Var).Q();
                    mn7Var.j0 = null;
                    mn7Var.a();
                }
                return dj9.a;
            case 14:
                bq bqVar10 = (bq) this.Z;
                Context context8 = (Context) this.i0;
                String str9 = (String) this.Y;
                List list3 = (List) this.j0;
                f13 f13Var8 = (f13) this.h0;
                f13 f13Var9 = (f13) this.k0;
                rr5.Y(bqVar10.b, null, null, new ys5(bqVar10, str9, list3, null, (byte) 26), 3);
                Handler handler = io5.a;
                io5.a(context8, R.string.menus_msg_removed_playlist, new Object[0], false);
                s57.n(f13Var8, f13Var9);
                return dj9.a;
            case 15:
                ArrayList arrayList4 = (ArrayList) this.Z;
                wp7 wp7Var5 = (wp7) this.i0;
                zq5 zq5Var7 = (zq5) this.Y;
                zq5 zq5Var8 = (zq5) this.j0;
                f13 f13Var10 = (f13) this.h0;
                f13 f13Var11 = (f13) this.k0;
                zq5Var7.setValue(Boolean.FALSE);
                zq5Var8.setValue(new g76(0, Integer.valueOf(arrayList4.size())));
                kz7.R(wp7Var5, arrayList4, new oh(zq5Var8, (byte) 5), new zu7((Object) zq5Var8, (Object) f13Var10, (Object) f13Var11, (byte) (1 == true ? 1 : 0)));
                return dj9.a;
            case 16:
                zq5 zq5Var9 = (zq5) this.Z;
                x13 x13Var = (x13) this.h0;
                zq5 zq5Var10 = (zq5) this.i0;
                zq5 zq5Var11 = (zq5) this.Y;
                zq5 zq5Var12 = (zq5) this.j0;
                zq5 zq5Var13 = (zq5) this.k0;
                if (((Float) zq5Var10.getValue()) != null) {
                    hc6 hc6Var = (hc6) zq5Var9.getValue();
                    if (hc6Var != null) {
                        hc6Var.a = true;
                        try {
                            OrtSession.RunOptions runOptions = hc6Var.b;
                            if (runOptions != null) {
                                runOptions.setTerminate(true);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                } else if (((Boolean) zq5Var11.getValue()).booleanValue()) {
                    zq5Var12.setValue(Boolean.TRUE);
                } else {
                    x13Var.d(null, Boolean.FALSE, ((am8) zq5Var13.getValue()).a());
                }
                return dj9.a;
            case 17:
                im1 im1Var4 = (im1) this.Z;
                zq5 zq5Var14 = (zq5) this.h0;
                zq5 zq5Var15 = (zq5) this.i0;
                x13 x13Var2 = (x13) this.Y;
                Context context9 = (Context) this.j0;
                zq5 zq5Var16 = (zq5) this.k0;
                dj9 dj9Var2 = dj9.a;
                i1a i1aVar = (i1a) zq5Var14.getValue();
                if (i1aVar != null && ((Float) zq5Var15.getValue()) == null) {
                    rr5.Y(im1Var4, null, null, new cj((Object) x13Var2, (Object) zq5Var15, (Object) i1aVar, (Object) context9, (Object) zq5Var16, (ek1) null, (byte) 25), 3);
                }
                return dj9Var2;
            case 18:
                return Boolean.valueOf(((ms8) this.Z).a((ls8) this.h0, (ArrayList) this.i0, (LinkedHashMap) this.Y, (List) this.j0, (ArrayList) this.k0));
            case 19:
                String str10 = (String) this.Y;
                im1 im1Var5 = (im1) this.Z;
                zq5 zq5Var17 = (zq5) this.i0;
                bq bqVar11 = (bq) this.j0;
                f13 f13Var12 = (f13) this.h0;
                zq5 zq5Var18 = (zq5) this.k0;
                dj9 dj9Var3 = dj9.a;
                if (str10 != null) {
                    zq5Var17.setValue(Boolean.TRUE);
                    rr5.Y(im1Var5, null, null, new o50(bqVar11, str10, f13Var12, zq5Var18, zq5Var17, null, (byte) 18), 3);
                }
                return dj9Var3;
            default:
                z83 z83Var = (z83) this.Z;
                zq5 zq5Var19 = (zq5) this.h0;
                zq5 zq5Var20 = (zq5) this.i0;
                a86 a86Var = (a86) this.Y;
                th6 th6Var = (th6) this.j0;
                Context context10 = (Context) this.k0;
                Float f = (Float) zq5Var19.getValue();
                float fFloatValue = f != null ? f.floatValue() : ((kx8) zq5Var20.getValue()).a;
                if (fFloatValue > 0.0f) {
                    if (fFloatValue >= 0.05f) {
                        a86Var.i(fFloatValue);
                    }
                    ((de6) z83Var).a(22);
                    o32.d0(th6Var, context10, 0.0f);
                } else {
                    ((de6) z83Var).a(21);
                    float fH = a86Var.h();
                    o32.d0(th6Var, context10, fH >= 0.05f ? fH : 0.05f);
                }
                return dj9.a;
        }
    }

    public /* synthetic */ dk(f13 f13Var, Context context, wp7 wp7Var, Object obj, Object obj2, String str, byte b) {
        this.X = b;
        this.h0 = f13Var;
        this.Z = context;
        this.i0 = wp7Var;
        this.j0 = obj;
        this.k0 = obj2;
        this.Y = str;
    }

    public /* synthetic */ dk(bq bqVar, f13 f13Var, String str, String str2, String str3, pj8 pj8Var) {
        this.X = (byte) 6;
        this.Z = bqVar;
        this.h0 = f13Var;
        this.Y = str;
        this.i0 = str2;
        this.j0 = str3;
        this.k0 = pj8Var;
    }

    public /* synthetic */ dk(h13 h13Var, Context context, String str, bq bqVar, List list, f13 f13Var) {
        this.X = (byte) 5;
        this.Z = h13Var;
        this.i0 = context;
        this.Y = str;
        this.j0 = bqVar;
        this.k0 = list;
        this.h0 = f13Var;
    }

    public /* synthetic */ dk(Object obj, Object obj2, Object obj3, Object obj4, f13 f13Var, Object obj5, byte b) {
        this.X = b;
        this.Z = obj;
        this.i0 = obj2;
        this.Y = obj3;
        this.j0 = obj4;
        this.h0 = f13Var;
        this.k0 = obj5;
    }

    public /* synthetic */ dk(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.Y = obj4;
        this.j0 = obj5;
        this.k0 = obj6;
    }

    public /* synthetic */ dk(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
        this.k0 = obj5;
        this.Y = str;
    }

    public /* synthetic */ dk(String str, im1 im1Var, zq5 zq5Var, bq bqVar, f13 f13Var, zq5 zq5Var2) {
        this.X = (byte) 19;
        this.Y = str;
        this.Z = im1Var;
        this.i0 = zq5Var;
        this.j0 = bqVar;
        this.h0 = f13Var;
        this.k0 = zq5Var2;
    }
}
