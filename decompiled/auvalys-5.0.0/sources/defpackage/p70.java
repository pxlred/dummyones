package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.about.CrashActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class p70 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ p70(fv1 fv1Var, c92 c92Var, q26 q26Var) {
        this.X = (byte) 23;
        this.Y = fv1Var;
        this.Z = q26Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        int i = 0;
        byte b2 = 1;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        switch (b) {
            case 0:
                q70 q70Var = (q70) obj3;
                r70 r70Var = (r70) obj2;
                y89 y89Var = q70Var.s0;
                if (y89Var != null) {
                    y89Var.b();
                }
                q70Var.s0 = null;
                ed1 ed1Var = r70Var.c;
                if (ed1Var != null) {
                    ed1Var.X(dj9Var);
                }
                r70Var.c = null;
                return dj9Var;
            case 1:
                b80 b80Var = (b80) obj3;
                pe1 pe1Var = (pe1) obj2;
                b80Var.a(pe1Var);
                return new e0((Object) b80Var, (Object) pe1Var, (byte) 4);
            case 2:
                h13 h13Var = (h13) obj2;
                h69 h69Var = (h69) obj;
                if (!tt3.o0((h69) obj3, h69Var)) {
                    h13Var.b(h69Var);
                }
                return dj9Var;
            case 3:
                td6.G((td6) obj, (ud6) obj3, 0, 0, ((cd0) obj2).s0, 4);
                return dj9Var;
            case 4:
                nf0 nf0Var = (nf0) obj2;
                r74 r74Var = (r74) obj;
                r74Var.d();
                n92.E0(r74Var, (sj) obj3, nf0Var, 0.0f, null, 0, 60);
                return dj9Var;
            case 5:
                r74 r74Var2 = (r74) obj;
                r74Var2.d();
                n92.E0(r74Var2, ((t26) obj3).f, (nf0) obj2, 0.0f, null, 0, 60);
                return dj9Var;
            case 6:
                ((ye0) obj3).a.j((cj1) obj2);
                return dj9Var;
            case 7:
                tt0 tt0Var = (tt0) obj3;
                h13 h13Var2 = (h13) obj2;
                long jLongValue = ((Long) obj).longValue();
                long j = tt0Var.Y;
                long jC = j < 0 ? jLongValue : tt0Var.Z + v62.C(jLongValue - j, 0L, 32000000L);
                tt0Var.Z = jC;
                tt0Var.Y = jLongValue;
                return h13Var2.b(Long.valueOf(jC));
            case 8:
                return ((double[][]) obj3)[((int[]) obj2)[((Integer) obj).intValue()]];
            case 9:
                a21 a21Var = (a21) obj3;
                h13 h13Var3 = (h13) obj2;
                a21 a21Var2 = (a21) obj;
                a21Var2.getClass();
                if (a21Var2 != a21Var) {
                    h13Var3.b(a21Var2);
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                gc7 gc7Var = (gc7) obj;
                gc7Var.getClass();
                gc7Var.f("format", "auvalys-cloud");
                gc7Var.b(1, "v");
                gc7Var.f("app", "5.0.0");
                s41 s41Var = (s41) ((xd5) obj3).Z;
                gc7Var.f("dev", (String) s41Var.c);
                gc7Var.b(Integer.valueOf(s41Var.a), "months");
                String string = ((d51) obj2).a().toString();
                gc7Var.c("counts");
                gc7Var.a.append(string);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                fk6 fk6Var = (fk6) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                gc7 gc7Var2 = (gc7) obj;
                gc7Var2.getClass();
                gc7Var2.f("id", fk6Var.a);
                gc7Var2.f("t", fk6Var.b);
                gc7Var2.f("au", fk6Var.c);
                h51 h51Var = h51.a;
                gc7Var2.f("th", h51.d(fk6Var.d));
                gc7Var2.f("r", fk6Var.e);
                boolean z = fk6Var.f;
                gc7Var2.c("ed");
                StringBuilder sb = gc7Var2.a;
                sb.append(z);
                gc7Var2.a("pn", fk6Var.g);
                gc7Var2.e("c", Long.valueOf(fk6Var.h));
                gc7Var2.e("up", Long.valueOf(fk6Var.i));
                gc7Var2.f("im", fk6Var.j);
                gc7Var2.b(fk6Var.k, "rc");
                gc7Var2.c("s");
                sb.append('[');
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    int i3 = i + 1;
                    if (i < 0) {
                        r55.l0();
                        throw null;
                    }
                    int iIntValue = ((Number) obj4).intValue();
                    if (i > 0) {
                        sb.append(',');
                    }
                    sb.append(iIntValue);
                    i = i3;
                }
                sb.append(']');
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                gc7 gc7Var3 = (gc7) obj;
                gc7Var3.getClass();
                gc7Var3.d("r", (long[]) obj3, ((yc7) obj2).X * 3);
                return dj9Var;
            case 13:
                yy2 yy2Var = (yy2) obj2;
                l25 l25Var = (l25) obj;
                l25Var.getClass();
                Integer num = (Integer) ((HashMap) obj3).get(l25Var.a);
                if (num != null) {
                    yy2Var.x(new oc(num.intValue(), l25Var, b2), "pick");
                }
                return dj9Var;
            case 14:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                ((g51) obj3).d.e0(pm7Var, (ArrayList) obj2);
                return dj9Var;
            case 15:
                ((r02) obj).getClass();
                return new ms3(k75.m0(((Number) ((zq5) obj2).getValue()).floatValue() * r1.D0((((qe0) obj3).d() - 28.0f) + 0.0f)) << 32);
            case 16:
                ((zq5) obj2).setValue(Boolean.TRUE);
                ((xc7) obj3).X = 0.0f;
                return dj9Var;
            case 17:
                rc4 rc4Var = (rc4) obj3;
                nf0 nf0Var2 = (nf0) obj2;
                r74 r74Var3 = (r74) obj;
                r74Var3.d();
                if (((Boolean) rc4Var.s.getValue()).booleanValue() || ((Boolean) rc4Var.t.getValue()).booleanValue()) {
                    n92.T0(r74Var3, nf0Var2, 0L, 0L, 0.0f, null, 0, 126);
                }
                return dj9Var;
            case 18:
                pz1 pz1Var = (pz1) obj3;
                ed1 ed1Var2 = (ed1) obj2;
                Throwable th = (Throwable) obj;
                pz1Var.getClass();
                ed1Var2.getClass();
                if (th == null) {
                    ed1Var2.X(pz1Var.l());
                } else if (th instanceof CancellationException) {
                    ed1Var2.i((CancellationException) th);
                } else {
                    ed1Var2.q0(th);
                }
                return dj9Var;
            case 19:
                qj0 qj0Var = (qj0) obj3;
                ed1 ed1Var3 = (ed1) obj2;
                Throwable th2 = (Throwable) obj;
                if (th2 == null) {
                    qj0Var.a(ed1Var3.I());
                } else if (th2 instanceof CancellationException) {
                    qj0Var.b();
                } else {
                    qj0Var.c(th2);
                }
                return dj9Var;
            case 20:
                CrashActivity crashActivity = (CrashActivity) obj3;
                ko1 ko1Var = (ko1) obj;
                int i4 = CrashActivity.A0;
                ko1Var.getClass();
                ((zq5) obj2).setValue(Boolean.FALSE);
                File file = crashActivity.z0;
                if (file != null) {
                    int iOrdinal = ko1Var.ordinal();
                    if (iOrdinal == 0) {
                        crashActivity.i(file, false);
                    } else if (iOrdinal == 1) {
                        crashActivity.i(file, true);
                    } else if (iOrdinal != 2) {
                        k91.d();
                        return null;
                    }
                }
                return dj9Var;
            case 21:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                ((l52) obj3).c.U(pm7Var2, (ej0) obj2);
                return dj9Var;
            case 22:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                ((l52) obj3).b.U(pm7Var3, (m62) obj2);
                return dj9Var;
            case 23:
                fv1 fv1Var = (fv1) obj3;
                q26 q26Var = (q26) obj2;
                long jG = dy5.g(((v72) obj).a, 1.0f);
                a92 a92Var = b92.a;
                fv1Var.a.a.b(Float.valueOf(Float.intBitsToFloat((int) (q26Var == q26.X ? jG & 4294967295L : jG >> 32))));
                return dj9Var;
            case 24:
                td6 td6Var = (td6) obj;
                td6Var.getClass();
                td6.K(td6Var, (ud6) obj3, 0L, ((g92) obj2).A0, 2);
                return dj9Var;
            case 25:
                n92 n92Var = (n92) obj3;
                h13 h13Var4 = (h13) obj2;
                n92 n92Var2 = (n92) obj;
                r02 r02VarC = n92Var2.H0().C();
                y64 y64VarE = n92Var2.H0().E();
                it0 it0VarZ = n92Var2.H0().z();
                long jF = n92Var2.H0().F();
                v63 v63Var = (v63) n92Var2.H0().Z;
                r02 r02VarC2 = n92Var.H0().C();
                y64 y64VarE2 = n92Var.H0().E();
                it0 it0VarZ2 = n92Var.H0().z();
                long jF2 = n92Var.H0().F();
                v63 v63Var2 = (v63) n92Var.H0().Z;
                eq eqVarH0 = n92Var.H0();
                eqVarH0.P(r02VarC);
                eqVarH0.Q(y64VarE);
                eqVarH0.O(it0VarZ);
                eqVarH0.R(jF);
                eqVarH0.Z = v63Var;
                it0VarZ.i();
                try {
                    h13Var4.b(n92Var);
                    return dj9Var;
                } finally {
                    it0VarZ.q();
                    eq eqVarH02 = n92Var.H0();
                    eqVarH02.P(r02VarC2);
                    eqVarH02.Q(y64VarE2);
                    eqVarH02.O(it0VarZ2);
                    eqVarH02.R(jF2);
                    eqVarH02.Z = v63Var2;
                }
            case 26:
                b91 b91Var = (b91) obj;
                b91Var.getClass();
                return (b91) ((v13) obj3).l((qb2) obj2, b91Var);
            case 27:
                List list = (List) obj3;
                ac9 ac9Var = (ac9) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                p34 p34Var = kh2.a;
                list.getClass();
                double dRound = (Math.round(v62.z(fFloatValue, -12.0d, 12.0d) * 2.0d) / 2.0d) - s22.u0(list, ac9Var);
                ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
                for (Object obj5 : list) {
                    int i5 = i + 1;
                    if (i < 0) {
                        r55.l0();
                        throw null;
                    }
                    double dDoubleValue = ((Number) obj5).doubleValue();
                    ps3 ps3Var = ac9Var.X;
                    int i6 = ps3Var.X;
                    if (i <= ps3Var.Y && i6 <= i) {
                        dDoubleValue = Math.round(v62.z(dDoubleValue + dRound, -12.0d, 12.0d) * 2.0d) / 2.0d;
                    }
                    arrayList2.add(Double.valueOf(dDoubleValue));
                    i = i5;
                }
                kh2.h(arrayList2);
                return dj9Var;
            case 28:
                ((vi2) obj3).b.b((ui2) obj2);
                return dj9Var;
            default:
                ArrayList arrayList3 = (ArrayList) obj3;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                lb4.d0(lb4Var, arrayList3.size(), null, new ce1(-2080196622, true, new bm2(arrayList3, (wp7) obj2)), 6);
                return dj9Var;
        }
    }

    public /* synthetic */ p70(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }
}
