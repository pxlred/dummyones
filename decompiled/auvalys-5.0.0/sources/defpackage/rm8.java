package defpackage;

import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rm8 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ rm8(g79 g79Var, bp bpVar, sj4 sj4Var) {
        this.X = (byte) 13;
        this.Y = bpVar;
        this.Z = sj4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x035c  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        h79 h79VarB;
        h79 h79VarB2;
        h79 h79VarB3;
        c79 c79Var;
        sj sjVarK;
        b79 b79Var;
        ke8 ke8VarC = null;
        ke8VarC = null;
        byte b = 1;
        switch (this.X) {
            case 0:
                sm8 sm8Var = (sm8) this.Y;
                rr5.Y(sm8Var.b, null, null, new fq7(sm8Var, (pr8) this.Z, ((Float) obj).floatValue(), null), 3);
                return dj9.a;
            case 1:
                HashMap map = (HashMap) this.Y;
                cp0 cp0Var = (cp0) this.Z;
                jl9 jl9Var = (jl9) obj;
                jl9Var.getClass();
                Object obj2 = map.get(jl9Var);
                if (obj2 == null) {
                    qi0.n("Required value was null.");
                    return null;
                }
                sr0 sr0Var = (sr0) obj2;
                im9 im9VarO = jl9Var.o(cp0Var, sr0Var.a, sr0Var.b);
                im9VarO.getClass();
                return im9VarO;
            case 2:
                nu8 nu8Var = (nu8) this.Y;
                List list = (List) this.Z;
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                return nu8Var.b.h0(pm7Var, list);
            case 3:
                nu8 nu8Var2 = (nu8) this.Y;
                dc dcVar = (dc) this.Z;
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                return Long.valueOf(nu8Var2.e.g0(pm7Var2, dcVar));
            case 4:
                nu8 nu8Var3 = (nu8) this.Y;
                ef6 ef6Var = (ef6) this.Z;
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                return Long.valueOf(nu8Var3.g.g0(pm7Var3, ef6Var));
            case 5:
                nu8 nu8Var4 = (nu8) this.Y;
                fk6 fk6Var = (fk6) this.Z;
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                return Long.valueOf(nu8Var4.d.g0(pm7Var4, fk6Var));
            case 6:
                nu8 nu8Var5 = (nu8) this.Y;
                wr7 wr7Var = (wr7) this.Z;
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                return Long.valueOf(nu8Var5.h.g0(pm7Var5, wr7Var));
            case 7:
                nu8 nu8Var6 = (nu8) this.Y;
                bu buVar = (bu) this.Z;
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                return Long.valueOf(nu8Var6.f.g0(pm7Var6, buVar));
            case 8:
                nu8 nu8Var7 = (nu8) this.Y;
                ArrayList arrayList = (ArrayList) this.Z;
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                nu8Var7.c.e0(pm7Var7, arrayList);
                return dj9.a;
            case 9:
                bq bqVar = (bq) this.Y;
                l0 l0Var = (l0) this.Z;
                im1 im1Var = (im1) obj;
                im1Var.getClass();
                return new o09(bqVar, im1Var, l0Var, new eo3(l0Var));
            case DictionaryEntry.BASE_FORM /* 10 */:
                ni0 ni0Var = (ni0) obj;
                return ni0Var.d(new rm8((Object) ((p08) this.Y).a(ni0Var.X.b(), ni0Var.X.getLayoutDirection(), ni0Var), this.Z, (byte) 11));
            case DictionaryEntry.READING /* 11 */:
                v62.M((n92) obj, (m52) this.Y, ((t49) this.Z).a(), null, 60);
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new e0(this.Y, this.Z, (byte) 18);
            case 13:
                bp bpVar = (bp) this.Y;
                b86 b86Var = ((sj4) this.Z).b;
                r39 r39Var = (r39) obj;
                nj4 nj4Var = (nj4) bpVar.a;
                h79 h79VarB4 = nj4Var.b();
                ke8 ke8Var = h79VarB4 != null ? h79VarB4.a : null;
                ke8 ke8VarC2 = ((b86Var.h() & 1) == 0 || (h79VarB3 = nj4Var.b()) == null) ? null : h79VarB3.b;
                if (ke8Var != null) {
                    ke8VarC2 = ke8Var.c(ke8VarC2);
                }
                ke8 ke8VarC3 = ((b86Var.h() & 2) == 0 || (h79VarB2 = nj4Var.b()) == null) ? null : h79VarB2.c;
                if (ke8VarC2 != null) {
                    ke8VarC3 = ke8VarC2.c(ke8VarC3);
                }
                if ((b86Var.h() & 4) != 0 && (h79VarB = nj4Var.b()) != null) {
                    ke8VarC = h79VarB.d;
                }
                if (ke8VarC3 != null) {
                    ke8VarC = ke8VarC3.c(ke8VarC);
                }
                r39Var.b = r39Var.a.b(new zu7(new vc7(), bpVar, ke8VarC));
                return dj9.a;
            case 14:
                g79 g79Var = (g79) this.Y;
                bp bpVar2 = (bp) this.Z;
                z63 z63Var = (z63) obj;
                cp cpVar = g79Var.b;
                e86 e86Var = g79Var.a;
                c79 c79Var2 = (c79) e86Var.getValue();
                if (tt3.o0(cpVar, (c79Var2 == null || (b79Var = c79Var2.a) == null) ? null : b79Var.a) && (c79Var = (c79) e86Var.getValue()) != null) {
                    oo5 oo5Var = c79Var.b;
                    bp bpVarC = g79.c(bpVar2, c79Var);
                    if (bpVarC == null) {
                        sjVarK = null;
                    } else {
                        int i = bpVarC.c;
                        int i2 = bpVarC.b;
                        sjVarK = c79Var.k(i2, i);
                        qc7 qc7VarB = c79Var.b(i2);
                        sjVarK.m(((Float.floatToRawIntBits(qc7VarB.b) & 4294967295L) | (Float.floatToRawIntBits(oo5Var.d(i2) == oo5Var.d(i - 1) ? Math.min(c79Var.b(r8).a, qc7VarB.a) : 0.0f) << 32)) ^ (-9223372034707292160L));
                    }
                }
                r08 r08Var = sjVarK != null ? new r08(sjVarK, b) : null;
                if (r08Var != null) {
                    z63Var.B0(r08Var);
                    z63Var.r(true);
                }
                return dj9.a;
            case 15:
                List list2 = (List) this.Y;
                List list3 = (List) this.Z;
                td6 td6Var = (td6) obj;
                if (list2 != null) {
                    int size = list2.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        g76 g76Var = (g76) list2.get(i3);
                        td6.z(td6Var, (ud6) g76Var.X, ((ms3) g76Var.Y).a);
                    }
                }
                if (list3 != null) {
                    int size2 = list3.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        g76 g76Var2 = (g76) list3.get(i4);
                        ud6 ud6Var = (ud6) g76Var2.X;
                        f13 f13Var = (f13) g76Var2.Y;
                        td6.z(td6Var, ud6Var, f13Var != null ? ((ms3) f13Var.a()).a : 0L);
                    }
                }
                return dj9.a;
            case 16:
                xe xeVar = (xe) this.Y;
                k99 k99Var = (k99) this.Z;
                r74 r74Var = (r74) obj;
                long jFloatToRawIntBits = (Float.floatToRawIntBits(r74Var.D0(g72.a(aa9.r(xeVar)))) << 32) | (Float.floatToRawIntBits(r74Var.D0(g72.b(aa9.r(xeVar)))) & 4294967295L);
                float fD0 = r74Var.D0(48.0f) / 2.0f;
                float fO = xeVar.o();
                lt0 lt0Var = r74Var.X;
                float fM0 = (fD0 * lt0Var.M0(fO)) / lt0Var.M0(256.0f);
                long j = k99Var.b;
                n92.X0(r74Var, -72057594037927936L, fM0, jFloatToRawIntBits, 0.0f, null, 0, 56);
                r74Var.d();
                n92.X0(r74Var, j, fM0, jFloatToRawIntBits, 0.0f, null, 11, 56);
                n92.b1(r74Var, j, w02.V(lt0Var.b()), dy5.e(jFloatToRawIntBits, (Float.floatToRawIntBits(((float) Math.cos(((Number) xeVar.o0.e()).floatValue())) * fM0) << 32) | (Float.floatToRawIntBits(((float) Math.sin(((Number) xeVar.o0.e()).floatValue())) * fM0) & 4294967295L)), r74Var.D0(2.0f), 0, null, 240);
                n92.X0(r74Var, j, r74Var.D0(8.0f) / 2.0f, w02.V(lt0Var.b()), 0.0f, null, 0, 120);
                n92.X0(r74Var, k99Var.e, fM0, jFloatToRawIntBits, 0.0f, null, 4, 56);
                return dj9.a;
            case 17:
                rr5.Y((im1) this.Y, null, lm1.h0, new vd4((ne9) this.Z, null), 1);
                return new ik((byte) 15);
            case 18:
                ne9 ne9Var = (ne9) this.Y;
                le9 le9Var = (le9) this.Z;
                ne9Var.j.add(le9Var);
                return new e0((Object) ne9Var, (Object) le9Var, (byte) 22);
            case 19:
                oe9 oe9Var = (oe9) this.Y;
                oe9 oe9Var2 = (oe9) this.Z;
                oe9Var.k.add(oe9Var2);
                return new e0((Object) oe9Var, (Object) oe9Var2, (byte) 20);
            case 20:
                return new e0(this.Y, this.Z, (byte) 21);
            case 21:
                aj0 aj0Var = (aj0) this.Y;
                String str = (String) this.Z;
                String str2 = (String) obj;
                str2.getClass();
                du6 du6Var = ff9.e;
                if (tt3.o0(rp8.D0(str2).toString(), rp8.D0(str).toString())) {
                    str2 = "";
                }
                aj0Var.c1(du6Var, str2);
                return dj9.a;
            case 22:
                ka4 ka4Var = (ka4) this.Y;
                nh9 nh9Var = (nh9) this.Z;
                qh9 qh9Var = (qh9) obj;
                synchronized (((jm8) ka4Var.Y)) {
                    try {
                        boolean zC = qh9Var.c();
                        l78 l78Var = (l78) ka4Var.Z;
                        if (zC) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return dj9.a;
            case 23:
                yj9 yj9Var = (yj9) this.Y;
                h13 h13Var = (h13) this.Z;
                ((Long) obj).getClass();
                float f = yj9Var.e;
                yj9Var.e = 0.0f;
                h13Var.b(Float.valueOf(f));
                return dj9.a;
            case 24:
                nm9 nm9Var = (nm9) this.Y;
                g24 g24Var = (g24) this.Z;
                synchronized (nm9Var.l) {
                    nm9Var.w.remove(g24Var);
                }
                return dj9.a;
            case 25:
                el2 el2Var = (el2) this.Y;
                TextureView textureView = (TextureView) this.Z;
                ((k42) obj).getClass();
                el2Var.v1(textureView);
                return new e0((Object) el2Var, (Object) textureView, (byte) 25);
            case 26:
                r02 r02Var = (r02) this.Y;
                um umVar = (um) this.Z;
                ((r02) obj).getClass();
                return new ms3(k75.m0(((Number) umVar.e()).floatValue() * r02Var.D0(81.0f)) << 32);
            case 27:
                f0a f0aVar = (f0a) this.Y;
                View view = (View) this.Z;
                f0aVar.a(view);
                return new e0((Object) f0aVar, (Object) view, (byte) 26);
            case 28:
                p1a p1aVar = (p1a) this.Y;
                ce1 ce1Var = (ce1) this.Z;
                if1 if1Var = (if1) obj;
                if (!p1aVar.Z) {
                    bi4 bi4VarD = if1Var.d();
                    View view2 = if1Var.a;
                    ei4 ei4VarG = bi4VarD.g();
                    p1aVar.i0 = ce1Var;
                    if (p1aVar.h0 == null) {
                        if (tt3.o0(Looper.myLooper(), view2.getHandler().getLooper())) {
                            p1aVar.h0 = ei4VarG;
                            ei4VarG.a(p1aVar);
                        } else {
                            view2.post(new wy9(p1aVar, ei4VarG, b));
                        }
                    } else if (ei4VarG.i.compareTo(oh4.Z) >= 0) {
                        p1aVar.Y.A(new ce1(-1723985096, true, new oc8((Object) p1aVar, (Object) if1Var, (Object) ce1Var, (byte) 14)));
                    }
                }
                return dj9.a;
            default:
                String str3 = (String) this.Y;
                mr7 mr7Var = (mr7) this.Z;
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                s22.b0(y34Var, "query", str3);
                String str4 = mr7Var.X;
                if (str4 != null) {
                    s22.b0(y34Var, "params", str4);
                }
                return dj9.a;
        }
    }

    public /* synthetic */ rm8(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }
}
