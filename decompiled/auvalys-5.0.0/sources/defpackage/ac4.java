package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ac4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ ac4(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        x43 x43Var = x43.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        switch (b) {
            case 0:
                bc4 bc4Var = (bc4) obj3;
                bc4Var.Z.i(obj2);
                return new e0((Object) bc4Var, obj2, (byte) 10);
            case 1:
                return new bc4((qn7) obj3, (Map) obj, (nn7) obj2);
            case 2:
                fh4 fh4Var = (fh4) obj3;
                zq5 zq5Var = (zq5) obj2;
                dd4 dd4Var = (dd4) obj;
                dd4Var.getClass();
                if (dd4Var != ((dd4) zq5Var.getValue())) {
                    fh4Var.c.setValue(Boolean.FALSE);
                    sj8 sj8Var = fh4Var.d;
                    sj8Var.getClass();
                    sj8Var.n(null, "");
                    zq5Var.setValue(dd4Var);
                    n62.a = dd4Var;
                }
                return dj9Var;
            case 3:
                td6 td6Var = (td6) obj;
                ArrayList arrayListB0 = k75.b0((List) obj3, (f13) ((pv3) obj2).b);
                if (arrayListB0 != null) {
                    int size = arrayListB0.size();
                    for (int i = 0; i < size; i++) {
                        g76 g76Var = (g76) arrayListB0.get(i);
                        ud6 ud6Var = (ud6) g76Var.X;
                        f13 f13Var = (f13) g76Var.Y;
                        td6.z(td6Var, ud6Var, f13Var != null ? ((ms3) f13Var.a()).a : 0L);
                    }
                }
                return dj9Var;
            case 4:
                zt5 zt5Var = (zt5) obj3;
                zq5 zq5Var2 = (zq5) obj2;
                gp4 gp4Var = (gp4) obj;
                gp4Var.getClass();
                js4 js4Var = (js4) gs4.c.getValue();
                if (!tt3.o0(js4Var != null ? js4Var.b : null, gp4Var.a)) {
                    zq5Var2.setValue(gp4Var);
                } else if (zt5Var != null) {
                    zt5Var.d(new kk7("live.room"));
                }
                return dj9Var;
            case 5:
                eu8 eu8Var = (eu8) obj2;
                t14 t14Var = (t14) ((ad7) obj3).X;
                if (t14Var != null) {
                    t14Var.j(null);
                }
                eu8Var.b = eu8Var.a.h();
                eu8Var.c = false;
                return dj9Var;
            case 6:
                zq5 zq5Var3 = (zq5) obj2;
                np4 np4Var = (np4) obj;
                np4Var.getClass();
                if (!tt3.o0(np4Var.a, (String) obj3)) {
                    zq5Var3.setValue(np4Var);
                }
                return dj9Var;
            case 7:
                a86 a86Var = (a86) obj2;
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                float fFloatValue = ((Number) ((um) obj3).e()).floatValue();
                z63Var.m(v62.A(fFloatValue, 0.0f, 1.0f));
                if (!po6.a()) {
                    float fA = ((z63Var.a() * 24.0f) + Float.intBitsToFloat((int) (z63Var.b() & 4294967295L))) * (-(1.0f - fFloatValue));
                    float fH = a86Var.h();
                    f = (fH <= 0.0f ? fH : 0.0f) + fA;
                }
                z63Var.f(f);
                return dj9Var;
            case 8:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                ((jv4) obj3).b.T(pm7Var, (List) obj2);
                return dj9Var;
            case 9:
                ((zq5) obj2).setValue(Float.valueOf(v62.A(Float.intBitsToFloat((int) (((dy5) obj).a >> 32)) / ((int) (((cu8) ((vn6) obj3)).C0 >> 32)), 0.0f, 1.0f)));
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                ((a15) obj3).d.U(pm7Var2, (l25) obj2);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                ((a15) obj3).b.U(pm7Var3, (c15) obj2);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                ((a15) obj3).c.U(pm7Var4, (q25) obj2);
                return dj9Var;
            case 13:
                ud6 ud6Var2 = (ud6) obj2;
                td6 td6Var2 = (td6) obj;
                td6Var2.getClass();
                if (!((Boolean) ((pj8) obj3).getValue()).booleanValue()) {
                    td6Var2.x(ud6Var2, 0, 0, 0.0f);
                }
                return dj9Var;
            case 14:
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                s22.b0(y34Var, "role", "user");
                ((lu1) obj3).getClass();
                s22.b0(y34Var, "content", lu1.D((List) obj2));
                return dj9Var;
            case 15:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                return Long.valueOf(((ej5) obj3).d.g0(pm7Var5, (fk6) obj2));
            case 16:
                ((xo5) obj3).c.add(new uo5((ex7) obj2, obj));
                return dj9Var;
            case 17:
                ud6 ud6Var3 = (ud6) obj3;
                td6 td6Var3 = (td6) obj;
                td6Var3.getClass();
                int iH = qi1.h(((qi1) obj2).a);
                int i2 = ud6Var3.X;
                if (iH > i2) {
                    iH = i2;
                }
                td6Var3.x(ud6Var3, (iH - i2) / 2, 0, 0.0f);
                return dj9Var;
            case 18:
                x43 x43Var2 = (x43) obj2;
                f92 f92Var = (f92) obj;
                f92Var.getClass();
                t81.b(f92Var, t81.a);
                oz.Z(f92Var, f92Var.X * 8.0f);
                float fFloatValue2 = ((Number) ((um) obj3).e()).floatValue();
                if (x43Var2 == x43Var && !z43.b() && !z43.a() && fFloatValue2 > 0.01f) {
                    float f = f92Var.X * 24.0f * fFloatValue2;
                    float fB = f68.b(f92Var.Z) / 2.0f;
                    if (f > fB) {
                        f = fB;
                    }
                    w43.g(f92Var, f, f92Var.X * 24.0f * fFloatValue2, false);
                }
                return dj9Var;
            case 19:
                x43 x43Var3 = (x43) obj2;
                f92 f92Var2 = (f92) obj;
                f92Var2.getClass();
                float fFloatValue3 = ((Number) ((f13) obj3).a()).floatValue();
                if (x43Var3 == x43Var && !z43.b() && !z43.a() && fFloatValue3 > 0.01f) {
                    float f2 = f92Var2.X * 12.0f * fFloatValue3;
                    float fB2 = f68.b(f92Var2.Z) / 2.0f;
                    if (f2 > fB2) {
                        f2 = fB2;
                    }
                    w43.g(f92Var2, f2, f92Var2.X * 14.0f * fFloatValue3, false);
                }
                return dj9Var;
            case 20:
                hy5 hy5Var = (hy5) obj3;
                ud6 ud6Var4 = (ud6) obj2;
                td6 td6Var4 = (td6) obj;
                boolean z = hy5Var.u0;
                float f3 = hy5Var.s0;
                if (z) {
                    td6.C(td6Var4, ud6Var4, td6Var4.M0(f3), td6Var4.M0(hy5Var.t0));
                } else {
                    td6Var4.x(ud6Var4, td6Var4.M0(f3), td6Var4.M0(hy5Var.t0), 0.0f);
                }
                return dj9Var;
            case 21:
                ky5 ky5Var = (ky5) obj3;
                ud6 ud6Var5 = (ud6) obj2;
                td6 td6Var5 = (td6) obj;
                long j = ((ms3) ky5Var.s0.b(td6Var5)).a;
                if (ky5Var.t0) {
                    td6.D(td6Var5, ud6Var5, (int) (j >> 32), (int) (j & 4294967295L), null, 12);
                } else {
                    td6.G(td6Var5, ud6Var5, (int) (j >> 32), (int) (j & 4294967295L), null, 12);
                }
                return dj9Var;
            case 22:
                x46 x46Var = (x46) obj2;
                r74 r74Var = (r74) obj;
                long j2 = ((f68) ((a59) obj3).get()).a;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
                if (fIntBitsToFloat > 0.0f) {
                    float fD0 = r74Var.D0(4.0f);
                    lt0 lt0Var = r74Var.X;
                    float fM0 = (k75.m0((Float.intBitsToFloat((int) (lt0Var.b() >> 32)) - r6) - r74Var.D0(x46Var.c(r74Var.getLayoutDirection()))) - k75.m0(fIntBitsToFloat)) / 2.0f;
                    float f4 = fIntBitsToFloat / 2.0f;
                    float fRound = Math.round((1.0f + (r74Var.getLayoutDirection() != y64.X ? (-1.0f) * (-1.0f) : -1.0f)) * fM0) + r74Var.D0(x46Var.b(r74Var.getLayoutDirection())) + f4;
                    float f5 = (fRound - f4) - fD0;
                    float f6 = f5 < 0.0f ? 0.0f : f5;
                    float f7 = fRound + f4 + fD0;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lt0Var.b() >> 32));
                    float f8 = f7 > fIntBitsToFloat2 ? fIntBitsToFloat2 : f7;
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 & 4294967295L));
                    float f9 = (-fIntBitsToFloat3) / 2.0f;
                    float f10 = fIntBitsToFloat3 / 2.0f;
                    eq eqVar = lt0Var.Y;
                    long jF = eqVar.F();
                    eqVar.z().i();
                    try {
                        ((n85) eqVar.Y).x(f6, f9, f8, f10, 0);
                        r74Var.d();
                    } finally {
                        wl1.t(eqVar, jF);
                    }
                } else {
                    r74Var.d();
                }
                return dj9Var;
            case 23:
                w46 w46Var = (w46) obj3;
                ud6 ud6Var6 = (ud6) obj2;
                td6 td6Var6 = (td6) obj;
                boolean z2 = w46Var.w0;
                float f11 = w46Var.s0;
                if (z2) {
                    td6.C(td6Var6, ud6Var6, td6Var6.M0(f11), td6Var6.M0(w46Var.t0));
                } else {
                    td6Var6.x(ud6Var6, td6Var6.M0(f11), td6Var6.M0(w46Var.t0), 0.0f);
                }
                return dj9Var;
            case 24:
                ((h13) obj3).b(Integer.valueOf(((z44) obj2).x().b));
                return dj9Var;
            case 25:
                td6 td6Var7 = (td6) obj;
                sh shVar = new sh((ArrayList) obj2, (byte) 8);
                td6Var7.X = true;
                shVar.b(td6Var7);
                td6Var7.X = false;
                ((zq5) obj3).getValue();
                return dj9Var;
            case 26:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                ((a76) obj3).e.U(pm7Var6, (du) obj2);
                return dj9Var;
            case 27:
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                ((a76) obj3).f.U(pm7Var7, (rk6) obj2);
                return dj9Var;
            case 28:
                pm7 pm7Var8 = (pm7) obj;
                pm7Var8.getClass();
                ((a76) obj3).d.U(pm7Var8, (zc8) obj2);
                return dj9Var;
            default:
                pm7 pm7Var9 = (pm7) obj;
                pm7Var9.getClass();
                ((a76) obj3).b.f0(pm7Var9, (bu) obj2);
                return dj9Var;
        }
    }
}
