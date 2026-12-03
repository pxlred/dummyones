package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class uo7 implements v13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ uo7(byte b) {
        this.X = b;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        fp fpVar;
        Object objA;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return Integer.valueOf(((ww2) obj2).a);
            case 1:
                return Integer.valueOf(((xw2) obj2).a);
            case 2:
                mj4 mj4Var = (mj4) obj2;
                return r55.x(mj4Var.a, yo7.a(mj4Var.b, yo7.k, (mn7) obj));
            case 3:
                e89 e89Var = (e89) obj2;
                return e89Var != null ? e89.a(e89Var.a, hk8.m(0L, Float.NaN)) : false ? Boolean.FALSE : r55.x(Float.valueOf(e89.c(e89Var.a)), yo7.a(new f89(e89.b(e89Var.a)), yo7.y, (mn7) obj));
            case 4:
                long j = ((f89) obj2).a;
                if (f89.a(j, 8589934592L)) {
                    return 0;
                }
                if (f89.a(j, 4294967296L)) {
                    return 1;
                }
                return Boolean.FALSE;
            case 5:
                bp bpVar = (bp) obj2;
                Object obj3 = bpVar.a;
                obj3.getClass();
                return r55.x(yo7.a((yo) obj3, yo7.d, (mn7) obj), Integer.valueOf(bpVar.b), Integer.valueOf(bpVar.c), bpVar.d);
            case 6:
                dy5 dy5Var = (dy5) obj2;
                return dy5Var != null ? dy5.c(dy5Var.a, 9205357640488583168L) : false ? Boolean.FALSE : r55.x(Float.valueOf(Float.intBitsToFloat((int) (dy5Var.a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (dy5Var.a & 4294967295L))));
            case 7:
                mn7 mn7Var = (mn7) obj;
                List list = ((vw4) obj2).X;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(yo7.a((uw4) list.get(i), yo7.B, mn7Var));
                }
                return arrayList;
            case 8:
                return ((uw4) obj2).a.toLanguageTag();
            case 9:
                mn7 mn7Var2 = (mn7) obj;
                aj4 aj4Var = (aj4) obj2;
                return r55.x(yo7.a(new xi4(aj4Var.a), yo7.D, mn7Var2), yo7.a(new zi4(aj4Var.b), yo7.E, mn7Var2), yo7.a(new yi4(aj4Var.c), yo7.F, mn7Var2));
            case DictionaryEntry.BASE_FORM /* 10 */:
                return Float.valueOf(((xi4) obj2).a);
            case DictionaryEntry.READING /* 11 */:
                return Integer.valueOf(((zi4) obj2).a);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return Integer.valueOf(((yi4) obj2).a);
            case 13:
                lj4 lj4Var = (lj4) obj2;
                return r55.x(lj4Var.a, yo7.a(lj4Var.b, yo7.k, (mn7) obj));
            case 14:
                mn7 mn7Var3 = (mn7) obj;
                yo yoVar = (yo) obj2;
                if (yoVar instanceof s76) {
                    fpVar = fp.X;
                } else if (yoVar instanceof ke8) {
                    fpVar = fp.Y;
                } else if (yoVar instanceof kp9) {
                    fpVar = fp.Z;
                } else if (yoVar instanceof gl9) {
                    fpVar = fp.h0;
                } else if (yoVar instanceof mj4) {
                    fpVar = fp.i0;
                } else if (yoVar instanceof lj4) {
                    fpVar = fp.j0;
                } else {
                    if (!(yoVar instanceof ip8)) {
                        throw new UnsupportedOperationException();
                    }
                    fpVar = fp.k0;
                }
                switch (fpVar.ordinal()) {
                    case 0:
                        yoVar.getClass();
                        objA = yo7.a((s76) yoVar, yo7.i, mn7Var3);
                        break;
                    case 1:
                        yoVar.getClass();
                        objA = yo7.a((ke8) yoVar, yo7.j, mn7Var3);
                        break;
                    case 2:
                        yoVar.getClass();
                        objA = yo7.a((kp9) yoVar, yo7.e, mn7Var3);
                        break;
                    case 3:
                        yoVar.getClass();
                        objA = yo7.a((gl9) yoVar, yo7.f, mn7Var3);
                        break;
                    case 4:
                        yoVar.getClass();
                        objA = yo7.a((mj4) yoVar, yo7.g, mn7Var3);
                        break;
                    case 5:
                        yoVar.getClass();
                        objA = yo7.a((lj4) yoVar, yo7.h, mn7Var3);
                        break;
                    case 6:
                        yoVar.getClass();
                        objA = ((ip8) yoVar).a;
                        break;
                    default:
                        k91.d();
                        return null;
                }
                return r55.x(fpVar, objA);
            case 15:
                return ((kp9) obj2).a;
            case 16:
                mn7 mn7Var4 = (mn7) obj;
                s76 s76Var = (s76) obj2;
                Object objA2 = yo7.a(new k39(s76Var.a), yo7.s, mn7Var4);
                Object objA3 = yo7.a(new n49(s76Var.b), yo7.t, mn7Var4);
                Object objA4 = yo7.a(new e89(s76Var.c), yo7.x, mn7Var4);
                o69 o69Var = s76Var.d;
                o69 o69Var2 = o69.c;
                Object objA5 = yo7.a(o69Var, yo7.n, mn7Var4);
                Object objA6 = yo7.a(s76Var.e, dt1.q, mn7Var4);
                aj4 aj4Var2 = s76Var.f;
                aj4 aj4Var3 = aj4.d;
                return r55.x(objA2, objA3, objA4, objA5, objA6, yo7.a(aj4Var2, yo7.C, mn7Var4), yo7.a(new vi4(s76Var.g), dt1.s, mn7Var4), yo7.a(new dh3(s76Var.h), yo7.u, mn7Var4), yo7.a(s76Var.i, dt1.t, mn7Var4));
            case 17:
                mn7 mn7Var5 = (mn7) obj;
                ke8 ke8Var = (ke8) obj2;
                p81 p81Var = new p81(ke8Var.a.a());
                xo7 xo7Var = yo7.r;
                Object objA7 = yo7.a(p81Var, xo7Var, mn7Var5);
                e89 e89Var2 = new e89(ke8Var.b);
                xo7 xo7Var2 = yo7.x;
                Object objA8 = yo7.a(e89Var2, xo7Var2, mn7Var5);
                ax2 ax2Var = ke8Var.c;
                ax2 ax2Var2 = ax2.Y;
                Object objA9 = yo7.a(ax2Var, yo7.o, mn7Var5);
                Object objA10 = yo7.a(ke8Var.d, yo7.v, mn7Var5);
                Object objA11 = yo7.a(ke8Var.e, yo7.w, mn7Var5);
                String str = ke8Var.g;
                Object objA12 = yo7.a(new e89(ke8Var.h), xo7Var2, mn7Var5);
                Object objA13 = yo7.a(ke8Var.i, yo7.p, mn7Var5);
                Object objA14 = yo7.a(ke8Var.j, yo7.m, mn7Var5);
                vw4 vw4Var = ke8Var.k;
                vw4 vw4Var2 = vw4.Z;
                return r55.x(objA7, objA8, objA9, objA10, objA11, -1, str, objA12, objA13, objA14, yo7.a(vw4Var, yo7.A, mn7Var5), yo7.a(new p81(ke8Var.l), xo7Var, mn7Var5), yo7.a(ke8Var.m, yo7.l, mn7Var5), yo7.a(ke8Var.n, yo7.q, mn7Var5));
            case 18:
                ne6 ne6Var = (ne6) obj2;
                Boolean boolValueOf = Boolean.valueOf(ne6Var.a);
                ya4 ya4Var = yo7.a;
                return r55.x(boolValueOf, yo7.a(new zd2(ne6Var.b), dt1.r, (mn7) obj));
            case 19:
                return Integer.valueOf(((zd2) obj2).a);
            case 20:
                return Integer.valueOf(((vi4) obj2).a);
            case 21:
                n79 n79Var = (n79) obj2;
                return r55.x(yo7.a(new m79(n79Var.a), dt1.u, (mn7) obj), Boolean.valueOf(n79Var.b));
            case 22:
                return Integer.valueOf(((m79) obj2).a);
            case 23:
                return Integer.valueOf(((lq7) obj2).a.h());
            case 24:
                ((Integer) obj2).getClass();
                v62.r(o42.t0(1), (lf1) obj);
                return dj9Var;
            case 25:
                ((Integer) obj2).getClass();
                v62.r(o42.t0(1), (lf1) obj);
                return dj9Var;
            case 26:
                int iIntValue = ((Integer) obj).intValue();
                oc9 oc9Var = (oc9) obj2;
                oc9Var.getClass();
                return oc9Var.a + ":" + iIntValue;
            case 27:
                ((Integer) obj).intValue();
                String str2 = (String) obj2;
                str2.getClass();
                return "h:".concat(str2);
            case 28:
                ((Integer) obj).intValue();
                String str3 = (String) obj2;
                str3.getClass();
                return "q:".concat(str3);
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                oc9 oc9Var2 = (oc9) obj2;
                oc9Var2.getClass();
                return "s:" + oc9Var2.a + ":" + iIntValue2;
        }
    }

    public /* synthetic */ uo7(int i, byte b) {
        this.X = b;
    }
}
