package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class oc implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ oc(int i, it6 it6Var, h13 h13Var) {
        this.X = (byte) 9;
        this.Y = i;
        this.Z = h13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        float f;
        byte b = this.X;
        float f2 = 0.3f;
        int i = 0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.Z;
        int i2 = this.Y;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                ((mu7) obj2).e(i2);
                return dj9Var;
            case 1:
                l25 l25Var = (l25) obj2;
                gc7 gc7Var = (gc7) obj;
                gc7Var.getClass();
                gc7Var.b(Integer.valueOf(i2), "s");
                gc7Var.f("src", l25Var.b);
                gc7Var.e("at", Long.valueOf(l25Var.c));
                return dj9Var;
            case 2:
                xb8 xb8Var = (xb8) obj2;
                gc7 gc7Var2 = (gc7) obj;
                gc7Var2.getClass();
                gc7Var2.b(Integer.valueOf(i2), "i");
                gc7Var2.f("id", xb8Var.a);
                gc7Var2.f("t", xb8Var.b);
                String str = xb8Var.c;
                if (str.length() == 0) {
                    str = null;
                }
                gc7Var2.f("an", str);
                String str2 = xb8Var.d;
                gc7Var2.f("ai", str2.length() != 0 ? str2 : null);
                gc7Var2.f("al", xb8Var.e);
                gc7Var2.f("alt", xb8Var.f);
                gc7Var2.b(xb8Var.g, "d");
                h51 h51Var = h51.a;
                gc7Var2.f("th", h51.d(xb8Var.h));
                gc7Var2.a("x", xb8Var.i);
                gc7Var2.a("v", xb8Var.j);
                gc7Var2.e("lk", xb8Var.k);
                gc7Var2.e("ad", xb8Var.l);
                gc7Var2.a("b", xb8Var.q);
                gc7Var2.a("u", xb8Var.r);
                gc7Var2.a("e", xb8Var.s);
                return dj9Var;
            case 3:
                long[] jArr = (long[]) obj2;
                gc7 gc7Var3 = (gc7) obj;
                gc7Var3.getClass();
                gc7Var3.b(Integer.valueOf(i2), "s");
                gc7Var3.d("m", jArr, jArr.length);
                return dj9Var;
            case 4:
                gc7 gc7Var4 = (gc7) obj;
                gc7Var4.getClass();
                gc7Var4.b(Integer.valueOf(i2), "n");
                String string = ((d51) obj2).a().toString();
                gc7Var4.c("counts");
                gc7Var4.a.append(string);
                return dj9Var;
            case 5:
                boolean zY1 = ((sv2) obj).y1(i2);
                ((ad7) obj2).X = Boolean.valueOf(zY1);
                return Boolean.valueOf(zY1);
            case 6:
                int iIntValue = ((Integer) obj).intValue();
                String str3 = ((oc9) ((List) obj2).get(iIntValue)).a;
                StringBuilder sbU = u06.u("r:", i2, ":", iIntValue, ":");
                sbU.append(str3);
                return sbU.toString();
            case 7:
                va4 va4Var = (va4) obj;
                pw1 pw1Var = ((wb4) obj2).a;
                z88 z88VarC = ww6.c();
                ww6.v(z88VarC, ww6.g(z88VarC), z88VarC != null ? z88VarC.e() : null);
                pw1Var.getClass();
                int i3 = va4Var.a;
                if (i3 == -1) {
                    i3 = 2;
                }
                while (i < i3) {
                    va4Var.a(i2 + i);
                    i++;
                }
                return dj9Var;
            case 8:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.m(v62.A((ot5.b((um) obj2, i2) * 1.3f) - 0.3f, 0.0f, 1.0f));
                return dj9Var;
            case 9:
                h13 h13Var = (h13) obj2;
                fp6 fp6Var = (fp6) obj;
                fp6Var.getClass();
                List list = fp6Var.c;
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                for (Object obj3 : list) {
                    int i4 = i + 1;
                    if (i < 0) {
                        r55.l0();
                        throw null;
                    }
                    vu0 vu0VarA = (vu0) obj3;
                    if (i == i2) {
                        vu0 vu0Var = (vu0) h13Var.b(vu0VarA);
                        vu0Var.getClass();
                        float f3 = vu0Var.a;
                        or6 or6Var = fp6Var.a;
                        f = f2;
                        vu0VarA = vu0.a(vu0.a(vu0Var, v62.A(f3, -120.0f, or6Var.X + 120.0f), v62.A(vu0Var.b, -120.0f, or6Var.Y + 120.0f), v62.A(vu0Var.c, f2, 1.8f), v62.A(vu0Var.d, -45.0f, 45.0f), v62.A(vu0Var.e, -60.0f, 60.0f), v62.A(vu0Var.f, -45.0f, 45.0f), v62.A(vu0Var.g, 0.0f, 1.0f), 128), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 127);
                    } else {
                        f = f2;
                    }
                    arrayList.add(vu0VarA);
                    i = i4;
                    f2 = f;
                }
                return fp6.a(fp6Var, null, null, arrayList, null, null, null, 0.0f, null, null, null, null, null, 0, null, null, 32763);
            case DictionaryEntry.BASE_FORM /* 10 */:
                zq5 zq5Var = (zq5) obj2;
                zq5Var.setValue(u68.a((u68) zq5Var.getValue(), null, null, null, null, ((Boolean) obj).booleanValue() ? kz7.t0(((u68) zq5Var.getValue()).e, Integer.valueOf(i2)) : kz7.n0(((u68) zq5Var.getValue()).e, Integer.valueOf(i2)), null, false, false, 239));
                return dj9Var;
            default:
                return Boolean.valueOf(((List) obj).addAll(i2, (Collection) obj2));
        }
    }

    public /* synthetic */ oc(int i, Object obj, byte b) {
        this.X = b;
        this.Y = i;
        this.Z = obj;
    }

    public /* synthetic */ oc(Object obj, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = i;
    }
}
