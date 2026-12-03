package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pu implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ pu(bq bqVar, wp7 wp7Var, ArrayList arrayList, boolean z, f13 f13Var, f13 f13Var2) {
        this.X = (byte) 6;
        this.h0 = bqVar;
        this.Y = wp7Var;
        this.i0 = arrayList;
        this.Z = z;
        this.j0 = f13Var;
        this.k0 = f13Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018b  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [ge2] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        m38 m38Var;
        String str;
        Object arrayList;
        List list;
        kj4 kj4Var;
        List list2;
        Object next;
        byte b = this.X;
        int iCharCount = 0;
        boolean z = this.Z;
        dj9 dj9Var = dj9.a;
        Object obj = this.k0;
        Object obj2 = this.j0;
        Object obj3 = this.i0;
        Object obj4 = this.Y;
        Object obj5 = this.h0;
        switch (b) {
            case 0:
                uv uvVar = (uv) obj5;
                Context context = (Context) obj4;
                b66 b66Var = (b66) obj3;
                bj1 bj1Var = (bj1) obj2;
                List list3 = (List) obj;
                b66Var.getClass();
                bj1Var.getClass();
                list3.getClass();
                if (z) {
                    b66.b(b66Var, bj1Var.a(list3), 0, 6);
                    break;
                } else {
                    ArrayList arrayList2 = uvVar.j;
                    if (arrayList2 != null) {
                        b66.b(b66Var, bj1Var.a(arrayList2), 0, 6);
                        break;
                    } else {
                        iv ivVar = (iv) uvVar.e.getValue();
                        if (ivVar == null || (list2 = ivVar.c) == null) {
                            m38Var = null;
                        } else {
                            Iterator it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (y76.K((m38) next)) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            m38Var = (m38) next;
                        }
                        if (m38Var == null || (kj4Var = m38Var.c) == null || (str = kj4Var.a) == null || !zp8.N(str, "VL", false)) {
                            str = null;
                        }
                        if (m38Var == null || (list = m38Var.b) == null) {
                            arrayList = 0;
                        } else {
                            arrayList = new ArrayList();
                            for (Object obj6 : list) {
                                if (obj6 instanceof oc9) {
                                    arrayList.add(obj6);
                                }
                            }
                        }
                        if (arrayList == 0) {
                            arrayList = ge2.X;
                        }
                        rr5.Y(uvVar.a, null, null, new un(str, uvVar, b66Var, bj1Var, arrayList, ivVar != null ? ivVar.d : null, context, null, (byte) 1), 3);
                        break;
                    }
                }
                break;
            case 1:
                bq bqVar = (bq) obj5;
                rr5.Y(bqVar.b, null, null, new q04(bqVar, (String) obj3, (String) obj2, (Context) obj4, this.Z, (zq5) obj, null), 3);
                break;
            case 2:
                bq bqVar2 = (bq) obj5;
                rr5.Y(bqVar2.b, null, null, new h04(bqVar2, (String) obj4, (String) obj3, (String) obj2, (yt) obj, this.Z, null, (byte) 0), 3);
                break;
            case 3:
                qf1 qf1Var = (qf1) obj5;
                Context context2 = (Context) obj4;
                im1 im1Var = (im1) obj3;
                fw0 fw0Var = (fw0) obj2;
                Integer num = (Integer) obj;
                e86 e86Var = qf1Var.d;
                e86 e86Var2 = qf1Var.d;
                if (!((Boolean) e86Var.getValue()).booleanValue()) {
                    ps3 ps3Var = lx0.a;
                    String str2 = ((h69) qf1Var.a.getValue()).a.Y;
                    str2.getClass();
                    String string = rp8.D0(str2).toString();
                    if (string.length() != 0 && string.codePointCount(0, string.length()) <= 300) {
                        int i = 0;
                        for (int i2 = 0; i2 < string.length(); i2++) {
                            if (string.charAt(i2) == '\n') {
                                i++;
                            }
                        }
                        if (i > 5) {
                            string = null;
                            if (string == null) {
                                e86 e86Var3 = jb9.a;
                                wl1.x(context2, R.string.live_chat_bad_text, null);
                                break;
                            } else {
                                yp4 yp4Var = (yp4) qf1Var.c.getValue();
                                boolean z2 = this.Z;
                                if (yp4Var != null) {
                                    if (string.equals(yp4Var.d)) {
                                        qf1Var.a(true);
                                        break;
                                    } else {
                                        e86Var2.setValue(Boolean.TRUE);
                                        rr5.Y(im1Var, null, null, new qm4(fw0Var, yp4Var, string, qf1Var, context2, z2, num, null), 3);
                                        break;
                                    }
                                } else {
                                    String str3 = string;
                                    yp4 yp4Var2 = (yp4) qf1Var.b.getValue();
                                    String str4 = yp4Var2 != null ? yp4Var2.a : null;
                                    e86Var2.setValue(Boolean.TRUE);
                                    rr5.Y(im1Var, null, null, new h04(fw0Var, str3, str4, qf1Var, context2, z2, null, (byte) 2), 3);
                                    break;
                                }
                            }
                        } else {
                            while (iCharCount < string.length()) {
                                int iCodePointAt = string.codePointAt(iCharCount);
                                if (iCodePointAt == 10 || Character.getType(iCodePointAt) != 15) {
                                    iCharCount += Character.charCount(iCodePointAt);
                                } else {
                                    string = null;
                                    if (string == null) {
                                    }
                                }
                            }
                            if (string == null) {
                            }
                        }
                    }
                }
                break;
            case 4:
                Context context3 = (Context) obj4;
                im1 im1Var2 = (im1) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                fk6 fk6Var = (fk6) obj;
                th6 th6Var = ((wp7) obj5).b;
                if (z) {
                    th6Var.u();
                    break;
                } else {
                    ArrayList arrayList4 = new ArrayList(j81.r0(arrayList3, 10));
                    int size = arrayList3.size();
                    while (iCharCount < size) {
                        Object obj7 = arrayList3.get(iCharCount);
                        iCharCount++;
                        arrayList4.add(n72.d0((xb8) obj7));
                    }
                    String str5 = fk6Var.b;
                    context3.getClass();
                    im1Var2.getClass();
                    th6Var.getClass();
                    if (!arrayList4.isEmpty()) {
                        rr5.Y(im1Var2, null, null, new pi6(th6Var, context3, false, arrayList4, 0, str5, null), 3);
                        break;
                    }
                }
                break;
            case 5:
                th6 th6Var2 = (th6) obj3;
                fc5 fc5Var = (fc5) obj2;
                x13 x13Var = (x13) obj;
                Context context4 = (Context) obj4;
                ((f13) obj5).a();
                th6Var2.getClass();
                fc5Var.getClass();
                if (!n72.H(fc5Var)) {
                    th6.r(th6Var2, "auvalys.RADIO_ITEM", th6.t(fc5Var), null, 4);
                }
                if (z) {
                    String string2 = context4.getString(R.string.look_starting_radio);
                    string2.getClass();
                    x13Var.d(string2, null, null);
                    break;
                }
                break;
            case 6:
                rr5.Y(((bq) obj5).b, null, null, new s6(obj4, obj3, this.Z, (ek1) null, (byte) 16), 3);
                s57.l((f13) obj2, (f13) obj);
                break;
            default:
                Context context5 = (Context) obj4;
                im1 im1Var3 = (im1) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                s28 s28Var = (s28) obj;
                th6 th6Var3 = ((wp7) obj5).b;
                if (z) {
                    th6Var3.u();
                    break;
                } else {
                    String str6 = s28Var.b;
                    context5.getClass();
                    im1Var3.getClass();
                    th6Var3.getClass();
                    if (!arrayList5.isEmpty()) {
                        rr5.Y(im1Var3, null, null, new pi6(th6Var3, context5, false, arrayList5, 0, str6, null), 3);
                        break;
                    }
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ pu(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.X = b;
        this.h0 = obj;
        this.Y = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
        this.k0 = obj5;
        this.Z = z;
    }

    public /* synthetic */ pu(bq bqVar, String str, String str2, Context context, boolean z, zq5 zq5Var) {
        this.X = (byte) 1;
        this.h0 = bqVar;
        this.i0 = str;
        this.j0 = str2;
        this.Y = context;
        this.Z = z;
        this.k0 = zq5Var;
    }

    public /* synthetic */ pu(qf1 qf1Var, Context context, im1 im1Var, fw0 fw0Var, boolean z, Integer num) {
        this.X = (byte) 3;
        this.h0 = qf1Var;
        this.Y = context;
        this.i0 = im1Var;
        this.j0 = fw0Var;
        this.Z = z;
        this.k0 = num;
    }

    public /* synthetic */ pu(f13 f13Var, th6 th6Var, fc5 fc5Var, boolean z, x13 x13Var, Context context) {
        this.X = (byte) 5;
        this.h0 = f13Var;
        this.i0 = th6Var;
        this.j0 = fc5Var;
        this.Z = z;
        this.k0 = x13Var;
        this.Y = context;
    }

    public /* synthetic */ pu(boolean z, wp7 wp7Var, Context context, im1 im1Var, ArrayList arrayList, Object obj, byte b) {
        this.X = b;
        this.Z = z;
        this.h0 = wp7Var;
        this.Y = context;
        this.i0 = im1Var;
        this.j0 = arrayList;
        this.k0 = obj;
    }
}
