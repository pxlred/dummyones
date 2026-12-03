package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tg implements Comparator {
    public final /* synthetic */ byte X;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        p26 p26Var;
        p26 p26VarA;
        switch (this.X) {
            case 0:
                return ((Number) xw7.b.l(obj, obj2)).intValue();
            case 1:
                return tt3.s0(((vv6) obj2).a ? 1 : 0, ((vv6) obj).a ? 1 : 0);
            case 2:
                return Integer.bitCount(((Integer) obj2).intValue()) - Integer.bitCount(((Integer) obj).intValue());
            case 3:
                return ((jx2) obj2).j - ((jx2) obj).j;
            case 4:
                return Integer.compare(((zu0) obj2).b, ((zu0) obj).b);
            case 5:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 6:
                return Integer.compare(((ly1) ((List) obj).get(0)).j0, ((ly1) ((List) obj2).get(0)).j0);
            case 7:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b = 10;
                byte b2 = 11;
                return yc1.g(sy1.c((sy1) Collections.max(list, new tg(b)), (sy1) Collections.max(list2, new tg(b)))).a(list.size(), list2.size()).c((sy1) Collections.max(list, new tg(b2)), (sy1) Collections.max(list2, new tg(b2)), new tg(b2)).f();
            case 8:
                return ((ky1) Collections.max((List) obj)).compareTo((ky1) Collections.max((List) obj2));
            case 9:
                return ((py1) ((List) obj).get(0)).compareTo((py1) ((List) obj2).get(0));
            case DictionaryEntry.BASE_FORM /* 10 */:
                return sy1.c((sy1) obj, (sy1) obj2);
            case DictionaryEntry.READING /* 11 */:
                sy1 sy1Var = (sy1) obj;
                sy1 sy1Var2 = (sy1) obj2;
                boolean z = sy1Var.i0;
                int i = sy1Var.n0;
                if (z && sy1Var.l0) {
                    p26VarA = ty1.k;
                    p26Var = p26VarA;
                } else {
                    p26 p26Var2 = ty1.k;
                    p26Var = p26Var2;
                    p26VarA = p26Var2.a();
                }
                boolean z2 = sy1Var.j0.F;
                ad1 ad1VarC = ad1.a;
                if (z2) {
                    ad1VarC = ad1VarC.c(Integer.valueOf(i), Integer.valueOf(sy1Var2.n0), p26Var.a());
                }
                ad1 ad1VarC2 = ad1VarC.d(sy1Var.C0, sy1Var2.C0).c(Integer.valueOf(sy1Var.o0), Integer.valueOf(sy1Var2.o0), p26VarA);
                if (sy1Var.y0 && sy1Var.A0) {
                    ad1VarC2 = ad1VarC2.a(sy1Var.B0, sy1Var2.B0);
                }
                return ad1VarC2.d(sy1Var.z0, sy1Var2.z0).c(Integer.valueOf(i), Integer.valueOf(sy1Var2.n0), p26VarA).f();
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    byte b3 = bArr[i2];
                    byte b4 = bArr2[i2];
                    if (b3 != b4) {
                        return b3 - b4;
                    }
                }
                return 0;
            case 13:
                return tt3.s0(((eu3) obj).b, ((eu3) obj2).b);
            case 14:
                ps3 ps3Var = (ps3) obj;
                ps3 ps3Var2 = (ps3) obj2;
                return (ps3Var.Y - ps3Var.X) - (ps3Var2.Y - ps3Var2.X);
            case 15:
                p74 p74Var = (p74) obj;
                p74 p74Var2 = (p74) obj2;
                float f = p74Var.K0.p.J0;
                float f2 = p74Var2.K0.p.J0;
                return f == f2 ? tt3.s0(p74Var.v(), p74Var2.v()) : Float.compare(f, f2);
            case 16:
                return tt3.s0(((oa4) obj).getIndex(), ((oa4) obj2).getIndex());
            case 17:
                vj6 vj6Var = j39.c;
                String str = ((gk6) obj).a.b;
                String str2 = ((gk6) obj2).a.b;
                vj6Var.getClass();
                return j39.a.compare(str, str2);
            case 18:
                vj6 vj6Var2 = j39.c;
                String str3 = ((ec) obj).b;
                String str4 = ((ec) obj2).b;
                vj6Var2.getClass();
                return j39.a.compare(str3, str4);
            case 19:
                vj6 vj6Var3 = j39.c;
                String str5 = ((ec) obj).c;
                String str6 = ((ec) obj2).c;
                vj6Var3.getClass();
                return j39.a.compare(str5, str6);
            case 20:
                zc4 zc4Var = (zc4) obj;
                zc4 zc4Var2 = (zc4) obj2;
                vj6 vj6Var4 = j39.c;
                zc4Var.getClass();
                String str7 = "";
                String str8 = zc4Var instanceof ec ? ((ec) zc4Var).b : zc4Var instanceof cu ? ((cu) zc4Var).b : "";
                zc4Var2.getClass();
                if (zc4Var2 instanceof ec) {
                    str7 = ((ec) zc4Var2).b;
                } else if (zc4Var2 instanceof cu) {
                    str7 = ((cu) zc4Var2).b;
                }
                vj6Var4.getClass();
                return j39.a.compare(str8, str7);
            case 21:
                j39.c.getClass();
                return j39.a.compare((String) obj, (String) obj2);
            case 22:
                vj6 vj6Var5 = j39.c;
                String str9 = ((cu) obj).b;
                String str10 = ((cu) obj2).b;
                vj6Var5.getClass();
                return j39.a.compare(str9, str10);
            case 23:
                vj6 vj6Var6 = j39.c;
                String str11 = ((xb8) obj).b;
                String str12 = ((xb8) obj2).b;
                vj6Var6.getClass();
                return j39.a.compare(str11, str12);
            case 24:
                vj6 vj6Var7 = j39.c;
                String str13 = ((ok6) obj).a.b;
                String str14 = ((ok6) obj2).a.b;
                vj6Var7.getClass();
                return j39.a.compare(str13, str14);
            case 25:
                vj6 vj6Var8 = j39.c;
                String str15 = ((ok6) obj).a.c;
                String str16 = ((ok6) obj2).a.c;
                vj6Var8.getClass();
                return j39.a.compare(str15, str16);
            case 26:
                ((nc9) obj).getClass();
                ((nc9) obj2).getClass();
                return Integer.compare(1, 1);
            case 27:
                vj6 vj6Var9 = j39.c;
                String str17 = ((xb8) obj).b;
                String str18 = ((xb8) obj2).b;
                vj6Var9.getClass();
                return j39.a.compare(str17, str18);
            case 28:
                vj6 vj6Var10 = j39.c;
                String str19 = ((xb8) obj).c;
                String str20 = ((xb8) obj2).c;
                vj6Var10.getClass();
                return j39.a.compare(str19, str20);
            default:
                return ((i30) obj).a.compareTo(((i30) obj2).a);
        }
    }

    public /* synthetic */ tg(byte b) {
        this.X = b;
    }
}
