package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.view.Choreographer;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class by1 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ by1(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v69 */
    /* JADX WARN: Type inference failed for: r0v70, types: [kl5] */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r0v73, types: [kl5] */
    /* JADX WARN: Type inference failed for: r0v74, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v75 */
    /* JADX WARN: Type inference failed for: r0v76 */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r0v81 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [dr5] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [dr5] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    @Override // defpackage.f13
    public final Object a() {
        String str;
        String str2;
        String[] strArrNames;
        byte b = this.X;
        ah5 ah5Var = null;
        dj9 dj9Var = dj9.a;
        Object obj = this.Z;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                return new ms3(t32.I(((w39) obj2).x((x64) ((f13) obj).a())));
            case 1:
                ((c49) obj2).d.b((h49) obj);
                return dj9Var;
            case 2:
                ((a86) obj).i(((Float) obj2).floatValue());
                return dj9Var;
            case 3:
                Enum[] enumArr = ((eg2) obj2).a;
                bg2 bg2Var = new bg2((String) obj, enumArr.length);
                for (Enum r0 : enumArr) {
                    bg2Var.l(r0.name(), false);
                }
                return bg2Var;
            case 4:
                a30 a30Var = (a30) obj2;
                wp7 wp7Var = (wp7) obj;
                e86 e86Var = a30Var.i;
                if (((u20) e86Var.getValue()) != null) {
                    e86Var.setValue(null);
                    a30Var.j.clear();
                } else {
                    wp7Var.f.a();
                }
                return dj9Var;
            case 5:
                Context context = (Context) obj2;
                m52.o(context, "Auvalys", ((ri9) obj).e);
                e86 e86Var2 = jb9.a;
                wl1.x(context, R.string.look_copied, null);
                return dj9Var;
            case 6:
                ul5 ul5Var = (ul5) obj2;
                wp7 wp7Var2 = (wp7) obj;
                kj4 kj4Var = ul5Var.b;
                String str3 = kj4Var.a;
                if (str3 != null) {
                    l0 l0Var = wp7Var2.e;
                    String str4 = kj4Var.b;
                    String str5 = ul5Var.a;
                    str = str4 != null ? "explore.browse" : "explore.plain";
                    a65 a65Var = new a65();
                    a65Var.put("id", str3);
                    if (str4 != null) {
                    }
                    if (str5 != null) {
                        a65Var.put("title", str5);
                    }
                    l0Var.b(new kk7(str, a65Var.b()));
                }
                return dj9Var;
            case 7:
                return Boolean.valueOf(((xq2) obj2).b.h() > 0 && !((Boolean) ((pj8) obj).getValue()).booleanValue());
            case 8:
                ((ad7) obj2).X = dt1.M((qv2) obj, od6.a);
                return dj9Var;
            case 9:
                ((ad7) obj2).X = ((sv2) obj).t1();
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((ad7) obj2).X = dt1.M((xv2) obj, od6.a);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                return (x64) ((HashMap) obj2).get(((zq5) obj).getValue());
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                h13 h13Var = (h13) obj;
                x64 x64Var = ((x64[]) obj2)[0];
                if (x64Var != null && x64Var.N()) {
                    long jR = x64Var.R(0L);
                    int i = (int) (jR >> 32);
                    int i2 = (int) (jR & 4294967295L);
                    ah5Var = new ah5(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat(i) + ((int) (x64Var.D() >> 32)), Float.intBitsToFloat(i2) + ((int) (4294967295L & x64Var.D())));
                }
                h13Var.b(ah5Var);
                return dj9Var;
            case 13:
                zq5 zq5Var = (zq5) obj;
                zq5Var.setValue(kz7.t0((Set) zq5Var.getValue(), Long.valueOf(((va3) obj2).a)));
                return dj9Var;
            case 14:
                ((ob3) obj2).d((kl5) obj);
                return dj9Var;
            case 15:
                v13 v13Var = ((ny3) obj2).a;
                oc9 oc9Var = ((kz2) obj).a;
                v13Var.l(oc9Var, r55.Y(oc9Var));
                return dj9Var;
            case 16:
                ((ny3) obj2).b.b(((pc1) obj).a);
                return dj9Var;
            case 17:
                th6.j(((wp7) obj2).b, ((pc1) obj).b, 0, 4);
                return dj9Var;
            case 18:
                ul5 ul5Var2 = (ul5) obj2;
                h13 h13Var2 = (h13) obj;
                kj4 kj4Var2 = ul5Var2.b;
                String str6 = kj4Var2.a;
                if (str6 != null) {
                    String str7 = kj4Var2.b;
                    String str8 = ul5Var2.a;
                    str = str7 != null ? "explore.browse" : "explore.plain";
                    a65 a65Var2 = new a65();
                    a65Var2.put("id", str6);
                    if (str7 != null) {
                    }
                    if (str8 != null) {
                        a65Var2.put("title", str8);
                    }
                    h13Var2.b(new kk7(str, a65Var2.b()));
                }
                return dj9Var;
            case 19:
                return Boolean.valueOf(!((List) obj2).isEmpty() && ((Boolean) ((pj8) obj).getValue()).booleanValue());
            case 20:
                oc9 oc9Var2 = (oc9) obj;
                ((ny3) obj2).a.l(oc9Var2, r55.Y(oc9Var2));
                return dj9Var;
            case 21:
                wp7 wp7Var3 = (wp7) obj2;
                ArrayList arrayList = new ArrayList();
                for (rs7 rs7Var : (List) obj) {
                    ArrayList arrayListB1 = i81.b1(rs7Var.d, rs7Var.c);
                    List list = rs7Var.e;
                    ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((c22) it.next()).b);
                    }
                    ArrayList arrayListB12 = i81.b1(arrayListB1, arrayList2);
                    List list2 = rs7Var.f;
                    ArrayList arrayList3 = new ArrayList(j81.r0(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((kz2) it2.next()).a);
                    }
                    n81.v0(arrayList, i81.b1(arrayListB12, arrayList3));
                }
                x57 x57Var = y57.X;
                sp5 sp5Var = (sp5) (arrayList.isEmpty() ? null : arrayList.get(y57.Y.e(arrayList.size())));
                if (sp5Var instanceof oc9) {
                    wp7Var3.b.l((oc9) sp5Var);
                } else if ((sp5Var instanceof bc) || (sp5Var instanceof yt) || (sp5Var instanceof nj6)) {
                    wp7Var3.c.b.b(sp5Var);
                } else if (sp5Var != null) {
                    k91.d();
                    return null;
                }
                return dj9Var;
            case 22:
                sp5 sp5Var2 = (sp5) obj2;
                h13 h13Var3 = (h13) obj;
                if (sp5Var2 instanceof oc9) {
                    ad adVar = ((oc9) sp5Var2).d;
                    if (adVar != null && (str2 = adVar.b) != null) {
                        h13Var3.b(new ik7(str2));
                    }
                } else if (sp5Var2 instanceof bc) {
                    h13Var3.b(new ik7(((bc) sp5Var2).a));
                } else if (sp5Var2 instanceof yt) {
                    h13Var3.b(new jk7(((yt) sp5Var2).a));
                }
                return dj9Var;
            case 23:
                ((h13) obj2).b((oo6) obj);
                return dj9Var;
            case 24:
                h38 h38Var = (h38) obj2;
                f13 f13Var = (f13) obj;
                if (h38Var.d) {
                    h38Var.f.a();
                    f13Var.a();
                }
                return dj9Var;
            case 25:
                vc7 vc7Var = (vc7) obj2;
                f13 f13Var2 = (f13) obj;
                if (!vc7Var.X) {
                    vc7Var.X = true;
                    Choreographer.getInstance().postFrameCallback(new iw3(f13Var2));
                }
                return dj9Var;
            case 26:
                kz7.R((wp7) obj2, r55.Y((xb8) obj), null, null);
                return dj9Var;
            case 27:
                tx7 tx7Var = (tx7) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                st3.z((u24) obj, tx7Var);
                int iF = tx7Var.f();
                for (int i3 = 0; i3 < iF; i3++) {
                    List listI = tx7Var.i(i3);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : listI) {
                        if (obj3 instanceof t34) {
                            arrayList4.add(obj3);
                        }
                    }
                    t34 t34Var = (t34) (arrayList4.size() == 1 ? arrayList4.get(0) : null);
                    if (t34Var != null && (strArrNames = t34Var.names()) != null) {
                        for (String str9 : strArrNames) {
                            String str10 = tt3.o0(tx7Var.e(), xx7.i) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str9)) {
                                throw new f34(e32.m(-1, "The suggested name '" + str9 + "' for " + str10 + ' ' + tx7Var.g(i3) + " is already one of the names for " + str10 + ' ' + tx7Var.g(((Number) q65.h0(str9, linkedHashMap)).intValue()) + " in " + tx7Var, null, null, null));
                            }
                            linkedHashMap.put(str9, Integer.valueOf(i3));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? he2.X : linkedHashMap;
            case 28:
                ad7 ad7Var = (ad7) obj;
                go0 go0Var = ((p74) obj2).J0;
                if ((((kl5) go0Var.g).h0 & 8) != 0) {
                    for (kl5 kl5Var = (wx8) go0Var.f; kl5Var != null; kl5Var = kl5Var.i0) {
                        if ((kl5Var.Z & 8) != 0) {
                            c02 c02VarT0 = kl5Var;
                            ?? dr5Var = 0;
                            while (c02VarT0 != 0) {
                                if (c02VarT0 instanceof ow7) {
                                    ow7 ow7Var = (ow7) c02VarT0;
                                    if (ow7Var.a0()) {
                                        lw7 lw7Var = new lw7();
                                        ad7Var.X = lw7Var;
                                        lw7Var.h0 = true;
                                    }
                                    if (ow7Var.a1()) {
                                        ((lw7) ad7Var.X).Z = true;
                                    }
                                    ow7Var.Z0((ww7) ad7Var.X);
                                } else if ((c02VarT0.Z & 8) != 0 && (c02VarT0 instanceof c02)) {
                                    kl5 kl5Var2 = c02VarT0.t0;
                                    int i4 = 0;
                                    c02VarT0 = c02VarT0;
                                    dr5Var = dr5Var;
                                    while (kl5Var2 != null) {
                                        if ((kl5Var2.Z & 8) != 0) {
                                            i4++;
                                            dr5Var = dr5Var;
                                            if (i4 == 1) {
                                                c02VarT0 = kl5Var2;
                                            } else {
                                                if (dr5Var == 0) {
                                                    dr5Var = new dr5(new kl5[16]);
                                                }
                                                if (c02VarT0 != 0) {
                                                    dr5Var.b(c02VarT0);
                                                    c02VarT0 = 0;
                                                }
                                                dr5Var.b(kl5Var2);
                                            }
                                        }
                                        kl5Var2 = kl5Var2.j0;
                                        c02VarT0 = c02VarT0;
                                        dr5Var = dr5Var;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                c02VarT0 = eh9.t0(dr5Var);
                            }
                        }
                    }
                }
                return dj9Var;
            default:
                k94 k94Var = (k94) obj;
                p84 p84Var = (p84) ((j12) obj2).getValue();
                return new q84(k94Var, p84Var, new yy2((ps3) k94Var.c.f.getValue(), p84Var));
        }
    }
}
