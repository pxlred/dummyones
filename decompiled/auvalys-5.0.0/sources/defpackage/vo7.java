package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vo7 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ vo7(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        zd2Var = null;
        zd2 zd2Var = null;
        n79Var = null;
        n79 n79Var = null;
        yoVar = null;
        yo yoVar = null;
        yoVar = null;
        yo yoVar2 = null;
        yoVar = null;
        yo yoVar3 = null;
        yoVar = null;
        yo yoVar4 = null;
        yoVar = null;
        yo yoVar5 = null;
        yoVar = null;
        yo yoVar6 = null;
        switch (this.X) {
            case 0:
                obj.getClass();
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Object obj2 = list.get(i);
                    uw4 uw4Var = (tt3.o0(obj2, Boolean.FALSE) || obj2 == null) ? null : (uw4) ((h13) yo7.B.Y).b(obj2);
                    uw4Var.getClass();
                    arrayList.add(uw4Var);
                }
                return new vw4(arrayList);
            case 1:
                obj.getClass();
                List list2 = (List) obj;
                Object obj3 = list2.get(0);
                String str = obj3 != null ? (String) obj3 : null;
                str.getClass();
                Object obj4 = list2.get(1);
                return new mj4(str, (tt3.o0(obj4, Boolean.FALSE) || obj4 == null) ? null : (h79) ((h13) yo7.k.Y).b(obj4), null);
            case 2:
                obj.getClass();
                String str2 = (String) obj;
                Locale localeForLanguageTag = Locale.forLanguageTag(str2);
                if (tt3.o0(localeForLanguageTag.toLanguageTag(), "und")) {
                    System.err.println("The language tag " + str2 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new uw4(localeForLanguageTag);
            case 3:
                obj.getClass();
                List list3 = (List) obj;
                Object obj5 = list3.get(0);
                xo7 xo7Var = yo7.D;
                Boolean bool = Boolean.FALSE;
                tt3.o0(obj5, bool);
                xi4 xi4Var = obj5 != null ? (xi4) xo7Var.Y.b(obj5) : null;
                xi4Var.getClass();
                float f = xi4Var.a;
                Object obj6 = list3.get(1);
                xo7 xo7Var2 = yo7.E;
                tt3.o0(obj6, bool);
                zi4 zi4Var = obj6 != null ? (zi4) xo7Var2.Y.b(obj6) : null;
                zi4Var.getClass();
                int i2 = zi4Var.a;
                Object obj7 = list3.get(2);
                xo7 xo7Var3 = yo7.F;
                tt3.o0(obj7, bool);
                yi4 yi4Var = obj7 != null ? (yi4) xo7Var3.Y.b(obj7) : null;
                yi4Var.getClass();
                return new aj4(f, i2, yi4Var.a);
            case 4:
                obj.getClass();
                float fFloatValue = ((Float) obj).floatValue();
                xi4.a(fFloatValue);
                return new xi4(fFloatValue);
            case 5:
                obj.getClass();
                List list4 = (List) obj;
                Object obj8 = list4.get(0);
                yo yoVar7 = (tt3.o0(obj8, Boolean.FALSE) || obj8 == null) ? null : (yo) ((h13) yo7.d.Y).b(obj8);
                yoVar7.getClass();
                Object obj9 = list4.get(1);
                Integer num = obj9 != null ? (Integer) obj9 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj10 = list4.get(2);
                Integer num2 = obj10 != null ? (Integer) obj10 : null;
                num2.getClass();
                int iIntValue2 = num2.intValue();
                Object obj11 = list4.get(3);
                String str3 = obj11 != null ? (String) obj11 : null;
                str3.getClass();
                return new bp(yoVar7, iIntValue, iIntValue2, str3);
            case 6:
                obj.getClass();
                return new zi4(((Integer) obj).intValue());
            case 7:
                obj.getClass();
                return new yi4(((Integer) obj).intValue());
            case 8:
                obj.getClass();
                List list5 = (List) obj;
                Object obj12 = list5.get(0);
                fp fpVar = obj12 != null ? (fp) obj12 : null;
                fpVar.getClass();
                switch (fpVar.ordinal()) {
                    case 0:
                        Object obj13 = list5.get(1);
                        ya4 ya4Var = yo7.i;
                        if (!tt3.o0(obj13, Boolean.FALSE) && obj13 != null) {
                            yoVar6 = (yo) ((h13) ya4Var.Y).b(obj13);
                        }
                        yoVar6.getClass();
                        return yoVar6;
                    case 1:
                        Object obj14 = list5.get(1);
                        ya4 ya4Var2 = yo7.j;
                        if (!tt3.o0(obj14, Boolean.FALSE) && obj14 != null) {
                            yoVar5 = (yo) ((h13) ya4Var2.Y).b(obj14);
                        }
                        yoVar5.getClass();
                        return yoVar5;
                    case 2:
                        Object obj15 = list5.get(1);
                        ya4 ya4Var3 = yo7.e;
                        if (!tt3.o0(obj15, Boolean.FALSE) && obj15 != null) {
                            yoVar4 = (yo) ((h13) ya4Var3.Y).b(obj15);
                        }
                        yoVar4.getClass();
                        return yoVar4;
                    case 3:
                        Object obj16 = list5.get(1);
                        ya4 ya4Var4 = yo7.f;
                        if (!tt3.o0(obj16, Boolean.FALSE) && obj16 != null) {
                            yoVar3 = (yo) ((h13) ya4Var4.Y).b(obj16);
                        }
                        yoVar3.getClass();
                        return yoVar3;
                    case 4:
                        Object obj17 = list5.get(1);
                        ya4 ya4Var5 = yo7.g;
                        if (!tt3.o0(obj17, Boolean.FALSE) && obj17 != null) {
                            yoVar2 = (yo) ((h13) ya4Var5.Y).b(obj17);
                        }
                        yoVar2.getClass();
                        return yoVar2;
                    case 5:
                        Object obj18 = list5.get(1);
                        ya4 ya4Var6 = yo7.h;
                        if (!tt3.o0(obj18, Boolean.FALSE) && obj18 != null) {
                            yoVar = (yo) ((h13) ya4Var6.Y).b(obj18);
                        }
                        yoVar.getClass();
                        return yoVar;
                    case 6:
                        Object obj19 = list5.get(1);
                        String str4 = obj19 != null ? (String) obj19 : null;
                        str4.getClass();
                        return new ip8(str4);
                    default:
                        k91.d();
                        return null;
                }
            case 9:
                String str5 = obj != null ? (String) obj : null;
                str5.getClass();
                return new kp9(str5);
            case DictionaryEntry.BASE_FORM /* 10 */:
                obj.getClass();
                List list6 = (List) obj;
                Object obj20 = list6.get(0);
                String str6 = obj20 != null ? (String) obj20 : null;
                str6.getClass();
                Object obj21 = list6.get(1);
                return new lj4(str6, (tt3.o0(obj21, Boolean.FALSE) || obj21 == null) ? null : (h79) ((h13) yo7.k.Y).b(obj21), null);
            case DictionaryEntry.READING /* 11 */:
                obj.getClass();
                List list7 = (List) obj;
                Object obj22 = list7.get(0);
                xo7 xo7Var4 = yo7.s;
                Boolean bool2 = Boolean.FALSE;
                tt3.o0(obj22, bool2);
                k39 k39Var = obj22 != null ? (k39) xo7Var4.Y.b(obj22) : null;
                k39Var.getClass();
                int i3 = k39Var.a;
                Object obj23 = list7.get(1);
                xo7 xo7Var5 = yo7.t;
                tt3.o0(obj23, bool2);
                n49 n49Var = obj23 != null ? (n49) xo7Var5.Y.b(obj23) : null;
                n49Var.getClass();
                int i4 = n49Var.a;
                Object obj24 = list7.get(2);
                xo7 xo7Var6 = yo7.x;
                tt3.o0(obj24, bool2);
                e89 e89Var = obj24 != null ? (e89) xo7Var6.Y.b(obj24) : null;
                e89Var.getClass();
                long j = e89Var.a;
                Object obj25 = list7.get(3);
                o69 o69Var = o69.c;
                o69 o69Var2 = (tt3.o0(obj25, bool2) || obj25 == null) ? null : (o69) ((h13) yo7.n.Y).b(obj25);
                Object obj26 = list7.get(4);
                ne6 ne6Var = (tt3.o0(obj26, bool2) || obj26 == null) ? null : (ne6) ((h13) dt1.q.Y).b(obj26);
                Object obj27 = list7.get(5);
                aj4 aj4Var = aj4.d;
                aj4 aj4Var2 = (tt3.o0(obj27, bool2) || obj27 == null) ? null : (aj4) ((h13) yo7.C.Y).b(obj27);
                Object obj28 = list7.get(6);
                vi4 vi4Var = (tt3.o0(obj28, bool2) || obj28 == null) ? null : (vi4) ((h13) dt1.s.Y).b(obj28);
                vi4Var.getClass();
                int i5 = vi4Var.a;
                Object obj29 = list7.get(7);
                xo7 xo7Var7 = yo7.u;
                tt3.o0(obj29, bool2);
                dh3 dh3Var = obj29 != null ? (dh3) xo7Var7.Y.b(obj29) : null;
                dh3Var.getClass();
                int i6 = dh3Var.a;
                Object obj30 = list7.get(8);
                ya4 ya4Var7 = dt1.t;
                if (!tt3.o0(obj30, bool2) && obj30 != null) {
                    n79Var = (n79) ((h13) ya4Var7.Y).b(obj30);
                }
                return new s76(i3, i4, j, o69Var2, ne6Var, aj4Var2, i5, i6, n79Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                obj.getClass();
                List list8 = (List) obj;
                Object obj31 = list8.get(0);
                Boolean bool3 = obj31 != null ? (Boolean) obj31 : null;
                bool3.getClass();
                boolean zBooleanValue = bool3.booleanValue();
                Object obj32 = list8.get(1);
                ya4 ya4Var8 = dt1.r;
                if (!tt3.o0(obj32, Boolean.FALSE) && obj32 != null) {
                    zd2Var = (zd2) ((h13) ya4Var8.Y).b(obj32);
                }
                zd2Var.getClass();
                return new ne6(zd2Var.a, zBooleanValue);
            case 13:
                obj.getClass();
                return new zd2(((Integer) obj).intValue());
            case 14:
                obj.getClass();
                return new vi4(((Integer) obj).intValue());
            case 15:
                obj.getClass();
                List list9 = (List) obj;
                Object obj33 = list9.get(0);
                m79 m79Var = (tt3.o0(obj33, Boolean.FALSE) || obj33 == null) ? null : (m79) ((h13) dt1.u.Y).b(obj33);
                m79Var.getClass();
                int i7 = m79Var.a;
                Object obj34 = list9.get(1);
                Boolean bool4 = obj34 != null ? (Boolean) obj34 : null;
                bool4.getClass();
                return new n79(i7, bool4.booleanValue());
            case 16:
                obj.getClass();
                return new m79(((Integer) obj).intValue());
            case 17:
                ((r02) obj).getClass();
                return Float.valueOf(0.0f);
            case 18:
                return Integer.valueOf(((bq7) obj).b);
            case 19:
                qs3 qs3Var = ((bq7) obj).c;
                return Integer.valueOf(qs3Var.d - qs3Var.b);
            case 20:
                return new lq7(((Integer) obj).intValue());
            case 21:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM search_query WHERE `query` LIKE ? || '%' ORDER BY usedAt DESC LIMIT ?");
                try {
                    rm7VarZ0.C(1, "");
                    rm7VarZ0.g(2, 10000L);
                    int iD = d6.D(rm7VarZ0, "query");
                    int iD2 = d6.D(rm7VarZ0, "usedAt");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(new wr7(rm7VarZ0.X(iD), rm7VarZ0.getLong(iD2)));
                    }
                    return arrayList2;
                } finally {
                }
            case 22:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7 rm7VarZ02 = pm7Var2.z0("DELETE FROM search_query");
                try {
                    rm7VarZ02.u0();
                    rm7VarZ02.close();
                    return dj9.a;
                } finally {
                }
            case 23:
                e75 e75Var = (e75) obj;
                e75Var.getClass();
                pr7 pr7Var = tr7.p;
                return rp8.D0(tr7.r.f(pr7.g(e75Var.c()), "")).toString();
            case 24:
                String str7 = (String) obj;
                str7.getClass();
                return Boolean.valueOf(str7.length() > 0);
            case 25:
                bu buVar = (bu) obj;
                buVar.getClass();
                return buVar.a;
            case 26:
                ((jn) obj).getClass();
                return new pj1(qf2.c(rw.h0(140, 0, null, 6), 0.0f, 2).a(qf2.e(rw.h0(140, 0, null, 6), 0.8f, 4)), qf2.d(rw.h0(100, 0, null, 6), 0.0f, 2).a(qf2.f(rw.h0(100, 0, null, 6), 0.8f, 4)));
            case 27:
                sp5 sp5Var = (sp5) obj;
                sp5Var.getClass();
                pr7 pr7Var2 = tr7.p;
                return "i:".concat(pr7.c(sp5Var));
            case 28:
                sp5 sp5Var2 = (sp5) obj;
                sp5Var2.getClass();
                return sp5Var2 instanceof oc9 ? "song" : "item";
            default:
                dc dcVar = (dc) obj;
                dcVar.getClass();
                return u06.m("a:", dcVar.a);
        }
    }
}
