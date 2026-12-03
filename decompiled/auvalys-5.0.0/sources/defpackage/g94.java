package defpackage;

import android.os.Bundle;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class g94 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ g94(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03dc  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        x84 x84Var;
        qb4 qb4Var;
        aj0 aj0Var;
        byte b = this.X;
        x84 x84Var2 = null;
        qb4 qb4Var2 = null;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                k94 k94Var = (k94) obj2;
                sw8 sw8Var = k94Var.n;
                boolean z = k94Var.h;
                float f = -((Float) obj).floatValue();
                if ((f >= 0.0f || k94Var.d()) && (f <= 0.0f || k94Var.b())) {
                    if (Math.abs(k94Var.f) > 0.5f) {
                        jq3.c("entered drag with non-zero pending scroll");
                    }
                    float f2 = k94Var.f + f;
                    k94Var.f = f2;
                    if (Math.abs(f2) > 0.5f) {
                        float f3 = k94Var.f;
                        int iM0 = k75.m0(f3);
                        x84 x84VarH = ((x84) k94Var.d.getValue()).h(iM0, !k94Var.a);
                        if (x84VarH == null || (x84Var = k94Var.b) == null) {
                            x84Var2 = x84VarH;
                            if (x84Var2 == null) {
                                k94Var.f(x84Var2, k94Var.a, true);
                                v62.U(k94Var.p);
                                float f4 = f3 - k94Var.f;
                                k84 k84VarJ = k94Var.j();
                                if (k84VarJ != null && z) {
                                    k84VarJ.f((h94) sw8Var.getValue(), f4, x84Var2);
                                }
                            } else {
                                p74 p74Var = k94Var.i;
                                if (p74Var != null) {
                                    p74Var.k();
                                }
                                float f5 = f3 - k94Var.f;
                                x84 x84VarI = k94Var.i();
                                k84 k84VarJ2 = k94Var.j();
                                if (k84VarJ2 != null && z) {
                                    k84VarJ2.f((h94) sw8Var.getValue(), f5, x84VarI);
                                }
                            }
                        } else {
                            x84 x84VarH2 = x84Var.h(iM0, true);
                            if (x84VarH2 != null) {
                                k94Var.b = x84VarH2;
                                x84Var2 = x84VarH;
                            }
                            if (x84Var2 == null) {
                            }
                        }
                    }
                    if (Math.abs(k94Var.f) > 0.5f) {
                        f -= k94Var.f;
                        k94Var.f = 0.0f;
                    }
                    f = f;
                }
                return Float.valueOf(-f);
            case 1:
                return new ca((ha4) obj2, (byte) 9);
            case 2:
                return new ca((ta4) obj2, (byte) 11);
            case 3:
                ob4 ob4Var = (ob4) obj2;
                return ob4Var.w(((Integer) obj).intValue(), ob4Var.d);
            case 4:
                wb4 wb4Var = (wb4) obj2;
                float f6 = -((Float) obj).floatValue();
                if ((f6 >= 0.0f || wb4Var.d()) && (f6 <= 0.0f || wb4Var.b())) {
                    if (Math.abs(wb4Var.h) > 0.5f) {
                        jq3.c("entered drag with non-zero pending scroll");
                    }
                    wb4Var.d = true;
                    float f7 = wb4Var.h + f6;
                    wb4Var.h = f7;
                    if (Math.abs(f7) > 0.5f) {
                        float f8 = wb4Var.h;
                        int iRound = Math.round(f8);
                        qb4 qb4VarH = ((qb4) wb4Var.f.getValue()).h(iRound, !wb4Var.b);
                        if (qb4VarH == null || (qb4Var = wb4Var.c) == null) {
                            qb4Var2 = qb4VarH;
                            if (qb4Var2 == null) {
                                wb4Var.g(qb4Var2, wb4Var.b, true);
                                v62.U(wb4Var.w);
                                wb4Var.k(f8 - wb4Var.h, qb4Var2);
                            } else {
                                p74 p74Var2 = wb4Var.l;
                                if (p74Var2 != null) {
                                    p74Var2.k();
                                }
                                wb4Var.k(f8 - wb4Var.h, wb4Var.j());
                            }
                        } else {
                            qb4 qb4VarH2 = qb4Var.h(iRound, true);
                            if (qb4VarH2 != null) {
                                wb4Var.c = qb4VarH2;
                                qb4Var2 = qb4VarH;
                            }
                            if (qb4Var2 == null) {
                            }
                        }
                    }
                    if (Math.abs(wb4Var.h) > 0.5f) {
                        f6 -= wb4Var.h;
                        wb4Var.h = 0.0f;
                    }
                    f = f6;
                }
                return Float.valueOf(-f);
            case 5:
                qn7 qn7Var = (qn7) obj2;
                return Boolean.valueOf(qn7Var != null ? qn7Var.c(obj) : true);
            case 6:
                kb8 kb8Var = (kb8) obj2;
                ((h54) obj).getClass();
                if (kb8Var != null) {
                    ((e02) kb8Var).a();
                }
                return dj9Var;
            case 7:
                String str = (String) obj;
                str.getClass();
                sj8 sj8Var = ((fh4) obj2).d;
                sj8Var.getClass();
                sj8Var.n(null, str);
                return dj9Var;
            case 8:
                return ((ec) ((cg4) obj2).a.get(((Integer) obj).intValue())).getKey();
            case 9:
                return ((cu) ((eg4) obj2).a.get(((Integer) obj).intValue())).getKey();
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((gk6) ((fg4) obj2).a.get(((Integer) obj).intValue())).getKey();
            case DictionaryEntry.READING /* 11 */:
                return ((cs0) obj2).m;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((r02) obj).getClass();
                return new ms3(k75.m0(((eu8) obj2).a.h()) << 32);
            case 13:
                mt4 mt4Var = (mt4) obj2;
                String str2 = (String) obj;
                str2.getClass();
                gd7 gd7Var = fq4.a;
                mt4Var.getClass();
                y34 y34Var = new y34();
                s22.b0(y34Var, "t", "room.suggest");
                gd7 gd7Var2 = fq4.a;
                y34Var.b(fq4.d(mt4Var), "song");
                s22.b0(y34Var, "n", rp8.A0(32, str2));
                return y34Var.a().toString();
            case 14:
                String str3 = (String) obj;
                str3.getClass();
                gd7 gd7Var3 = fq4.a;
                String str4 = ((js4) obj2).a;
                str4.getClass();
                y34 y34Var2 = new y34();
                s22.b0(y34Var2, "t", "room.join");
                s22.b0(y34Var2, "id", str4);
                s22.b0(y34Var2, "n", rp8.A0(32, str3));
                return y34Var2.a().toString();
            case 15:
                ((mx8) obj2).a.i(((Integer) obj).intValue());
                return dj9Var;
            case 16:
                h80 h80Var = (h80) obj2;
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                float fFloatValue = h80Var != null ? ((Number) h80Var.c.getValue()).floatValue() : 0.5f;
                z63Var.e(h80Var != null ? ((Number) h80Var.a.getValue()).floatValue() : 0.0f);
                z63Var.q(h80Var != null ? ((Number) h80Var.b.getValue()).floatValue() : 1.07f);
                z63Var.i(h80Var != null ? ((Number) h80Var.b.getValue()).floatValue() : 1.07f);
                z63Var.s(Float.intBitsToFloat((int) (z63Var.b() >> 32)) * (fFloatValue - 0.5f) * 0.06f);
                z63Var.f(Float.intBitsToFloat((int) (z63Var.b() & 4294967295L)) * (0.5f - fFloatValue) * 0.04f);
                z63Var.m(0.9f);
                return dj9Var;
            case 17:
                ((r74) obj2).d();
                return dj9Var;
            case 18:
                return ((d75) obj2).b(((Integer) obj).intValue());
            case 19:
                al5 al5Var = ((al5[]) obj2)[((Integer) obj).intValue()];
                al5Var.getClass();
                return al5Var;
            case 20:
                ((or5) obj2).j(null);
                return dj9Var;
            case 21:
                ((lq5) obj2).a((jl5) obj);
                return Boolean.TRUE;
            case 22:
                l21 l21Var = (l21) obj;
                l21Var.getClass();
                List list = ((mx5) obj2).b;
                list.getClass();
                l21Var.b = list;
                return dj9Var;
            case 23:
                float fFloatValue2 = ((Float) obj).floatValue();
                v66 v66Var = ((y66) obj2).b;
                v66Var.q.i(v66Var.j(v66Var.k() + k75.m0(v66Var.p() != 0 ? fFloatValue2 / v66Var.p() : 0.0f)));
                return dj9Var;
            case 24:
                qc7 qc7Var = (qc7) obj2;
                ((r02) obj).getClass();
                return new ms3((k75.m0(qc7Var.b) & 4294967295L) | (k75.m0(qc7Var.a) << 32));
            case 25:
                du6 du6Var = (du6) obj2;
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                e86 e86Var = hb6.a;
                du6Var.getClass();
                bq bqVar = hb6.d;
                if (bqVar != null && (aj0Var = bqVar.e) != null) {
                    aj0Var.c1(du6Var, bool);
                }
                return dj9Var;
            case 26:
                Bundle bundle = (Bundle) obj;
                bundle.getClass();
                ((z66) obj2).b(Integer.valueOf(bundle.getInt("count")));
                return dj9Var;
            case 27:
                x64 x64Var = (x64) obj;
                x64Var.getClass();
                ((sr2) obj2).a = x64Var.m0(0L);
                return dj9Var;
            case 28:
                String str5 = (String) obj;
                str5.getClass();
                return Boolean.valueOf(new File((File) obj2, str5).exists());
            default:
                tx7 tx7Var = (tx7) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return tx7Var.g(iIntValue) + ": " + tx7Var.j(iIntValue).a();
        }
    }

    public /* synthetic */ g94(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
