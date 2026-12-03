package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
import android.os.CancellationSignal;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x41 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ x41(sc2 sc2Var, xd5 xd5Var) {
        this.X = (byte) 11;
        this.Y = sc2Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        String strConcat;
        int length;
        int i;
        String str;
        byte b = this.X;
        int i2 = 0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                yy2 yy2Var = (yy2) obj2;
                nd6 nd6Var = (nd6) obj;
                nd6Var.getClass();
                if (!rp8.e0(nd6Var.a)) {
                    yy2Var.x(new t0(nd6Var, (byte) 27), "pin");
                }
                return dj9Var;
            case 1:
                gc7 gc7Var = (gc7) obj;
                gc7Var.getClass();
                String string = ((w24) obj2).toString();
                gc7Var.c("prefs");
                gc7Var.a.append(string);
                return dj9Var;
            case 2:
                q7 q7Var = (q7) obj;
                q7Var.getClass();
                return q7.a(q7Var, null, null, null, 0L, false, 0L, Math.max(q7Var.h, ((t80) obj2).b), null, null, null, 0L, 0L, 0L, 0L, null, null, 130943);
            case 3:
                CancellationSignal cancellationSignal = (CancellationSignal) obj2;
                if (((Throwable) obj) != null) {
                    cancellationSignal.cancel();
                }
                return dj9Var;
            case 4:
                if1 if1Var = (if1) obj2;
                cl clVar = if1Var.D;
                if (clVar != null) {
                    return clVar;
                }
                cl clVar2 = new cl(if1Var.a);
                if1Var.D = clVar2;
                return clVar2;
            case 5:
                qj0 qj0Var = (qj0) obj2;
                Throwable th = (Throwable) obj;
                if (th == null) {
                    qj0Var.a(null);
                } else if (th instanceof CancellationException) {
                    qj0Var.b();
                } else {
                    qj0Var.c(th);
                }
                return dj9Var;
            case 6:
                zc7 zc7Var = (zc7) obj2;
                long jLongValue = ((Long) obj).longValue();
                if (zc7Var.X != 0) {
                    a86 a86Var = jn1.b;
                    a86Var.i(((((jLongValue - zc7Var.X) / 1.0E9f) * 25.714285f) + a86Var.h()) % 360.0f);
                }
                zc7Var.X = jLongValue;
                return dj9Var;
            case 7:
                xs1 xs1Var = (xs1) obj2;
                sw8 sw8Var = xs1Var.m0;
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    xs1Var.k0.c(new up2(th2));
                }
                if (sw8Var.a()) {
                    ((yo2) sw8Var.getValue()).close();
                }
                return dj9Var;
            case 8:
                ((n32) obj2).p0 = true;
                return dj9Var;
            case 9:
                or1 or1Var = (or1) obj2;
                m72 m72Var = (m72) obj;
                if (!m72Var.X.r0) {
                    return nf9.Y;
                }
                m72 m72Var2 = m72Var.t0;
                nf9 nf9Var = nf9.X;
                if (m72Var2 != null) {
                    x41 x41Var = new x41((Object) or1Var, (byte) 9);
                    if (x41Var.b(m72Var2) == nf9Var) {
                        zl8.k(m72Var2, x41Var);
                    }
                }
                m72Var.t0 = null;
                m72Var.s0 = null;
                return nf9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                v33 v33Var = (v33) obj;
                return Boolean.valueOf(v33Var instanceof z82 ? ((Boolean) ((o82) obj2).b(v33Var)).booleanValue() : true);
            case DictionaryEntry.READING /* 11 */:
                sc2 sc2Var = (sc2) obj;
                String str2 = ((sc2) obj2) == sc2Var ? " > " : "   ";
                if (sc2Var instanceof kb1) {
                    kb1 kb1Var = (kb1) sc2Var;
                    length = kb1Var.a.Y.length();
                    i = kb1Var.b;
                    str = "CommitTextCommand(text.length=";
                } else {
                    if (!(sc2Var instanceof ez7)) {
                        if (sc2Var instanceof dz7) {
                            strConcat = ((dz7) sc2Var).toString();
                        } else if (sc2Var instanceof l02) {
                            strConcat = ((l02) sc2Var).toString();
                        } else if (sc2Var instanceof m02) {
                            strConcat = ((m02) sc2Var).toString();
                        } else if (sc2Var instanceof fz7) {
                            strConcat = ((fz7) sc2Var).toString();
                        } else if (sc2Var instanceof gq2) {
                            strConcat = "FinishComposingTextCommand()";
                        } else if (sc2Var instanceof j02) {
                            strConcat = "DeleteAllCommand()";
                        } else {
                            String strC = dd7.a(sc2Var.getClass()).c();
                            if (strC == null) {
                                strC = "{anonymous EditCommand}";
                            }
                            strConcat = "Unknown EditCommand: ".concat(strC);
                        }
                        return str2.concat(strConcat);
                    }
                    ez7 ez7Var = (ez7) sc2Var;
                    length = ez7Var.a.Y.length();
                    i = ez7Var.b;
                    str = "SetComposingTextCommand(text.length=";
                }
                strConcat = wl1.l(str, length, ", newCursorPosition=", i, ")");
                return str2.concat(strConcat);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                hf2 hf2Var = (hf2) obj2;
                fp6 fp6Var = (fp6) obj;
                fp6Var.getClass();
                return fp6.a(fp6Var, null, null, null, null, null, null, 0.0f, dd6.a(fp6Var.h, 0.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f, 0.0f, null, false, hf2Var, 1023), null, null, null, null, 0, null, null, 32639);
            case 13:
                long j = ((us3) obj).a;
                int i3 = (int) (j >> 32);
                ((o22) obj2).b(Integer.valueOf((int) (j & 4294967295L)));
                Integer num = 0;
                return new us3((i3 << 32) | (num.intValue() & 4294967295L));
            case 14:
                long j2 = ((us3) obj).a;
                int i4 = (int) (j2 >> 32);
                ((o22) obj2).b(Integer.valueOf((int) (j2 & 4294967295L)));
                Integer num2 = 0;
                return new us3((i4 << 32) | (num2.intValue() & 4294967295L));
            case 15:
                int iIntValue = ((Integer) obj).intValue();
                return "g:" + ((zl5) obj2).a + ":" + iIntValue;
            case 16:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                dr2.a((dr2) obj2, n92Var, 0.31f, 2);
                return dj9Var;
            case 17:
                dr5 dr5Var = (dr5) obj2;
                Object[] objArr = dr5Var.X;
                int i5 = dr5Var.Z;
                while (i2 < i5) {
                    ((c85) objArr[i2]).c();
                    i2++;
                }
                return dj9Var;
            case 18:
                nh9 nh9Var = (nh9) obj;
                return ((bw2) obj2).a(new nh9(null, nh9Var.b, nh9Var.c, nh9Var.d, nh9Var.e)).getValue();
            case 19:
                dp7 dp7Var = (dp7) obj2;
                f92 f92Var = (f92) obj;
                f92Var.getClass();
                if (dp7Var == null) {
                    oz.Z(f92Var, f92Var.X * 16.0f);
                }
                return dj9Var;
            case 20:
                hg0 hg0Var = (hg0) obj2;
                if (j53.b.compareAndSet(false, true)) {
                    hg0Var.b(dj9Var);
                }
                return dj9Var;
            case 21:
                v63 v63Var = (v63) obj2;
                n92 n92Var2 = (n92) obj;
                sj sjVar = v63Var.l;
                if (v63Var.n && v63Var.A && sjVar != null) {
                    eq eqVarH0 = n92Var2.H0();
                    long jF = eqVarH0.F();
                    eqVarH0.z().i();
                    try {
                        ((n85) eqVarH0.Y).w(sjVar);
                        v63Var.c(n92Var2);
                    } finally {
                        wl1.t(eqVarH0, jF);
                    }
                } else {
                    v63Var.c(n92Var2);
                }
                return dj9Var;
            case 22:
                n92 n92Var3 = (n92) obj;
                it0 it0VarZ = n92Var3.H0().z();
                v13 v13Var = ((y63) obj2).h0;
                if (v13Var != null) {
                    v13Var.l(it0VarZ, (v63) n92Var3.H0().Z);
                }
                return dj9Var;
            case 23:
                l73 l73Var = (l73) obj2;
                io9 io9Var = (io9) obj;
                l73Var.g(io9Var);
                h13 h13Var = l73Var.i;
                if (h13Var != null) {
                    h13Var.b(io9Var);
                }
                return dj9Var;
            case 24:
                return um2.i("e:", ((va3) ((lv4) obj2).b.get(((Integer) obj).intValue())).a);
            case 25:
                hp3 hp3Var = (hp3) obj2;
                ni0 ni0Var = (ni0) obj;
                float fA = ni0Var.a() * ((d72) hp3Var.E0.e()).X;
                sj sjVarA = vj.a();
                p08 p08VarA = hp3Var.D0;
                if (p08VarA == null) {
                    p08VarA = v08.a(((h75) dt1.M(hp3Var, j75.b)).c, 5);
                }
                m52 m52VarA = p08VarA.a(ni0Var.X.b(), ni0Var.X.getLayoutDirection(), ni0Var);
                if (m52VarA instanceof u26) {
                    sj.b(sjVarA, ((u26) m52VarA).f);
                } else if (m52VarA instanceof v26) {
                    sj.c(sjVarA, ((v26) m52VarA).f);
                } else {
                    if (!(m52VarA instanceof t26)) {
                        k91.d();
                        return null;
                    }
                    sj.a(sjVarA, ((t26) m52VarA).f);
                }
                sj sjVarA2 = vj.a();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ni0Var.X.b() & 4294967295L)) - fA;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ni0Var.X.b() >> 32));
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (ni0Var.X.b() & 4294967295L));
                if (Float.isNaN(0.0f) || Float.isNaN(fIntBitsToFloat) || Float.isNaN(fIntBitsToFloat2) || Float.isNaN(fIntBitsToFloat3)) {
                    vj.b("Invalid rectangle, make sure no value is NaN");
                }
                RectF rectF = sjVarA2.b;
                if (rectF == null) {
                    rectF = new RectF();
                    sjVarA2.b = rectF;
                }
                rectF.set(0.0f, fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3);
                Path path = sjVarA2.a;
                RectF rectF2 = sjVarA2.b;
                rectF2.getClass();
                path.addRect(rectF2, vj.c(u86.X));
                sj sjVarA3 = vj.a();
                sjVarA3.i(sjVarA2, sjVarA, 1);
                return ni0Var.j(new jr2(sjVarA3, hp3Var, (byte) 19));
            case 26:
                zq3 zq3Var = (zq3) obj2;
                ex5 ex5Var = (ex5) obj;
                kc7 kc7Var = ex5Var.b;
                if (kc7Var != null) {
                    kc7Var.closeConnection();
                    ex5Var.b = null;
                }
                dr5 dr5Var2 = zq3Var.d;
                Object[] objArr2 = dr5Var2.X;
                int i6 = dr5Var2.Z;
                while (true) {
                    if (i2 >= i6) {
                        i2 = -1;
                    } else if (!tt3.o0((yw9) objArr2[i2], ex5Var)) {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    dr5Var2.k(i2);
                }
                if (dr5Var2.Z == 0) {
                    zq3Var.b.a();
                }
                return dj9Var;
            case 27:
                af afVar = (af) obj2;
                x64 x64Var = (x64) obj;
                x64Var.getClass();
                x64 x64VarA0 = x64Var.a0();
                if (x64VarA0 != null) {
                    long jR = x64VarA0.R(0L);
                    int i7 = (int) (jR >> 32);
                    int i8 = (int) (jR & 4294967295L);
                    afVar.a = new ah5(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i7) + ((int) (x64VarA0.D() >> 32)), Float.intBitsToFloat(i8) + ((int) (x64VarA0.D() & 4294967295L)));
                }
                return dj9Var;
            case 28:
                Long l = (Long) obj;
                l.longValue();
                ((fw6) obj2).setValue(l);
                return dj9Var;
            default:
                return Integer.valueOf(((f94) obj2).d(((Integer) obj).intValue()));
        }
    }

    public /* synthetic */ x41(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
