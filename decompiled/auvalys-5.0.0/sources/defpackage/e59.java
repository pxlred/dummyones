package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class e59 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ e59(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        h79 h79VarB;
        ke8 ke8Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                p59 p59Var = (p59) obj;
                Integer numB = p59Var.b();
                if (numB == null) {
                    return null;
                }
                int iIntValue = numB.intValue();
                long j = p59Var.f;
                int i = q79.c;
                return new l02(0, iIntValue - ((int) (j & 4294967295L)));
            case 1:
                List list = (List) obj;
                Object obj2 = list.get(1);
                obj2.getClass();
                q26 q26Var = ((Boolean) obj2).booleanValue() ? q26.X : q26.Y;
                Object obj3 = list.get(0);
                obj3.getClass();
                return new t59(q26Var, ((Float) obj3).floatValue());
            case 2:
                return dj9Var;
            case 3:
                return dj9Var;
            case 4:
                return dj9Var;
            case 5:
                return dj9Var;
            case 6:
                return dj9Var;
            case 7:
                return dj9Var;
            case 8:
                bp bpVar = (bp) obj;
                Object obj4 = bpVar.a;
                if (!(obj4 instanceof nj4) || (h79VarB = ((nj4) obj4).b()) == null || (h79VarB.a == null && h79VarB.b == null && h79VarB.c == null && h79VarB.d == null)) {
                    return r55.x(bpVar);
                }
                Object obj5 = bpVar.a;
                obj5.getClass();
                h79 h79VarB2 = ((nj4) obj5).b();
                if (h79VarB2 == null || (ke8Var = h79VarB2.a) == null) {
                    ke8Var = new ke8(0L, 0L, (ax2) null, (ww2) null, (xw2) null, (aw2) null, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, (l49) null, (g08) null, 65535);
                }
                return r55.x(bpVar, new bp(bpVar.b, bpVar.c, ke8Var));
            case 9:
                ((ww7) obj).a(tw7.C, dj9Var);
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                v44[] v44VarArr = uw7.a;
                ((ww7) obj).a(tw7.e, dj9Var);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                uw7.q((ww7) obj);
                return dj9Var;
            case 13:
                uw7.q((ww7) obj);
                return dj9Var;
            case 14:
                List list2 = (List) obj;
                int i2 = (list2.size() <= 3 || !tt3.o0(list2.get(3), 1)) ? 0 : 1;
                Object obj6 = list2.get(0);
                obj6.getClass();
                int iIntValue2 = ((Integer) obj6).intValue();
                Object obj7 = list2.get(1);
                obj7.getClass();
                int iIntValue3 = ((Integer) obj7).intValue();
                Object obj8 = list2.get(2);
                obj8.getClass();
                return new da9(iIntValue2, iIntValue3, i2, ((Boolean) obj8).booleanValue());
            case 15:
                ((String) obj).getClass();
                return Boolean.FALSE;
            case 16:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf((ab9.f(str) || ab9.d(str)) ? false : true);
            case 17:
                String str2 = (String) obj;
                str2.getClass();
                return Boolean.valueOf((ab9.e(str2) || ab9.f(str2)) ? false : true);
            case 18:
                ((String) obj).getClass();
                return Boolean.valueOf(!ab9.f(r0));
            case 19:
                String str3 = (String) obj;
                str3.getClass();
                return rp8.D0(str3).toString();
            case 20:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 21:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 22:
                uw7.l((ww7) obj, 1);
                return dj9Var;
            case 23:
                fv fvVar = (fv) obj;
                fvVar.getClass();
                return fvVar.a;
            case 24:
                rm7 rm7Var = (rm7) obj;
                rm7Var.getClass();
                return Boolean.valueOf(rm7Var.u0());
            case 25:
                h34 h34Var = (h34) obj;
                h34Var.getClass();
                String strX = ym8.x(ym8.f(h34Var, "text"));
                return strX == null ? "" : strX;
            case 26:
                rm7 rm7Var2 = (rm7) obj;
                rm7Var2.getClass();
                cz7 cz7Var = new cz7();
                while (rm7Var2.u0()) {
                    cz7Var.add(Integer.valueOf((int) rm7Var2.getLong(0)));
                }
                return kz7.M(cz7Var);
            case 27:
                File file = (File) obj;
                file.getClass();
                return Long.valueOf(file.getUsableSpace());
            case 28:
                Throwable th = (Throwable) obj;
                th.getClass();
                return th.getCause();
            default:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                return th2.getMessage();
        }
    }
}
