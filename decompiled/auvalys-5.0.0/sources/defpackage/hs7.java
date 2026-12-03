package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hs7 implements v13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ hs7(byte b) {
        this.X = b;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        fu7 fu7Var;
        bg7 bg7Var;
        fu7 fu7Var2;
        fu7 fu7Var3;
        fu7 fu7Var4;
        bg7 bg7Var2;
        fu7 fu7Var5;
        fu7 fu7Var6;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int iA = 1;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                sp5 sp5Var = (sp5) obj2;
                sp5Var.getClass();
                pr7 pr7Var = tr7.p;
                return pr7.c(sp5Var) + ":" + iIntValue;
            case 1:
                ((Integer) obj2).getClass();
                n72.e(o42.t0(1), (lf1) obj);
                return dj9Var;
            case 2:
                ((Integer) obj2).getClass();
                n72.e(o42.t0(1), (lf1) obj);
                return dj9Var;
            case 3:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                nu7 nu7VarD = ((zo5) obj).d();
                if (nu7VarD != null) {
                    return zBooleanValue ? new nu7(nu7VarD.b, nu7VarD.a, true) : nu7VarD;
                }
                return null;
            case 4:
                return Long.valueOf(((hw7) obj2).d.get());
            case 5:
                mn7 mn7Var = (mn7) obj;
                jw7 jw7Var = (jw7) obj2;
                List list = (List) jw7Var.c.getValue();
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(((v13) cp.i0.X).l(mn7Var, (cp) list.get(i)));
                }
                nu7 nu7VarA = jw7Var.a();
                Integer numValueOf = (nu7VarA == null || (fu7Var6 = nu7VarA.a) == null) ? null : Integer.valueOf(fu7Var6.b);
                nu7 nu7VarA2 = jw7Var.a();
                Long lValueOf = (nu7VarA2 == null || (fu7Var5 = nu7VarA2.a) == null) ? null : Long.valueOf(fu7Var5.c);
                nu7 nu7VarA3 = jw7Var.a();
                String strName = (nu7VarA3 == null || (fu7Var4 = nu7VarA3.a) == null || (bg7Var2 = fu7Var4.a) == null) ? null : bg7Var2.name();
                nu7 nu7VarA4 = jw7Var.a();
                Integer numValueOf2 = (nu7VarA4 == null || (fu7Var3 = nu7VarA4.b) == null) ? null : Integer.valueOf(fu7Var3.b);
                nu7 nu7VarA5 = jw7Var.a();
                Long lValueOf2 = (nu7VarA5 == null || (fu7Var2 = nu7VarA5.b) == null) ? null : Long.valueOf(fu7Var2.c);
                nu7 nu7VarA6 = jw7Var.a();
                String strName2 = (nu7VarA6 == null || (fu7Var = nu7VarA6.b) == null || (bg7Var = fu7Var.a) == null) ? null : bg7Var.name();
                nu7 nu7VarA7 = jw7Var.a();
                return r55.Z(arrayList, numValueOf, lValueOf, strName, numValueOf2, lValueOf2, strName2, nu7VarA7 != null ? Boolean.valueOf(nu7VarA7.c) : null);
            case 6:
                Collection collection = (List) obj;
                List list2 = (List) obj2;
                if (collection == null) {
                    collection = ge2.X;
                }
                return i81.b1(collection, list2);
            case 7:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayList2 = new ArrayList(list3);
                arrayList2.addAll(list4);
                return arrayList2;
            case 8:
                Float f = (Float) obj;
                ((Float) obj2).getClass();
                return f;
            case 9:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case DictionaryEntry.BASE_FORM /* 10 */:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case DictionaryEntry.READING /* 11 */:
                return (zi7) obj;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return (String) obj;
            case 13:
                return (dj9) obj;
            case 14:
                List list5 = (List) obj;
                List list6 = (List) obj2;
                if (list5 == null) {
                    return list6;
                }
                ArrayList arrayList3 = new ArrayList(list5);
                arrayList3.addAll(list6);
                return arrayList3;
            case 15:
                return (p08) obj;
            case 16:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 17:
                return (rj1) obj;
            case 18:
                return (hh) obj;
            case 19:
                return (fi) obj;
            case 20:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).getClass();
                return bool;
            case 21:
                if (obj != null || obj2 != null) {
                    df5.b();
                }
                return null;
            case 22:
                return obj == null ? obj2 : obj;
            case 23:
                qw7 qw7Var = (qw7) obj2;
                Object objValueOf = Float.valueOf(0.0f);
                lw7 lw7Var = ((qw7) obj).d;
                vw7 vw7Var = tw7.u;
                Object objG = lw7Var.X.g(vw7Var);
                if (objG == null) {
                    objG = objValueOf;
                }
                float fFloatValue = ((Number) objG).floatValue();
                Object objG2 = qw7Var.d.X.g(vw7Var);
                if (objG2 != null) {
                    objValueOf = objG2;
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf).floatValue()));
            case 24:
                c58 c58Var = (c58) obj;
                c58 c58Var2 = (c58) obj2;
                long j = c58Var.j0;
                long j2 = c58Var2.j0;
                if (j < j2) {
                    iA = -1;
                } else if (j <= j2) {
                    iA = c58Var.compareTo(c58Var2);
                }
                return Integer.valueOf(iA);
            case 25:
                xb8 xb8Var = (xb8) obj2;
                vj6 vj6Var = j39.c;
                String str = ((xb8) obj).f;
                if (str == null) {
                    str = "";
                }
                String str2 = xb8Var.f;
                String str3 = str2 != null ? str2 : "";
                vj6Var.getClass();
                return Integer.valueOf(j39.a.compare(str, str3));
            case 26:
                vj6 vj6Var2 = j39.c;
                String str4 = ((xb8) obj).b;
                String str5 = ((xb8) obj2).b;
                vj6Var2.getClass();
                return Integer.valueOf(j39.a.compare(str4, str5));
            case 27:
                ((Integer) obj).intValue();
                rk4 rk4Var = (rk4) obj2;
                rk4Var.getClass();
                return rk4Var.a;
            case 28:
                lf1 lf1Var = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    hl3 hl3Var = tq1.f;
                    e86 e86Var = di3.a;
                    fi3.a(wl1.f(hl3Var, "more"), un9.i(R.string.spec_more_options, b33Var), l68.m(il5.b, 24.0f), p81.c(((k76) b33Var.k(i89.a)).e, 1.0f), b33Var, 384, 0);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            default:
                ((Integer) obj2).getClass();
                gf8.u(o42.t0(1), (lf1) obj);
                return dj9Var;
        }
    }

    public /* synthetic */ hs7(int i, byte b) {
        this.X = b;
    }
}
