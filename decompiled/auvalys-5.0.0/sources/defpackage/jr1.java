package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import androidx.camera.camera2.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.camera2.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jr1 implements b07 {
    public final /* synthetic */ byte X;
    public final byte Y;
    public final Object Z;
    public final Object h0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jr1(Object obj, Object obj2, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = i;
    }

    @Override // defpackage.a07
    public final Object get() {
        Object gp0Var;
        Object nm9Var;
        Object rm9Var;
        Object g63Var;
        Object sn8Var;
        switch (this.X) {
            case 0:
                ir1 ir1Var = (ir1) this.Z;
                kr1 kr1Var = (kr1) this.h0;
                byte b = this.Y;
                switch (b) {
                    case 0:
                        ln0 ln0Var = kr1Var.a;
                        ln0Var.getClass();
                        gp0Var = new gp0(ln0Var, (nm9) kr1Var.K.get(), (cp0) kr1Var.H.get(), (rn0) kr1Var.L.get(), (rm9) kr1Var.k.get(), (sq0) kr1Var.C.get());
                        return gp0Var;
                    case 1:
                        w30 w30Var = ir1Var.a;
                        w30 w30Var2 = ir1Var.a;
                        tp0 tp0Var = (tp0) w30Var.c;
                        kz7.P(tp0Var);
                        wn0 wn0Var = (wn0) w30Var2.e;
                        kz7.P(wn0Var);
                        jr1 jr1Var = kr1Var.d;
                        i6a i6aVar = (i6a) kr1Var.g.get();
                        uz4 uz4Var = (uz4) kr1Var.n.get();
                        tl2 tl2Var = new tl2((byte) 5);
                        tl2Var.h(kr1Var.p.get());
                        tl2Var.h(kr1Var.r.get());
                        tl2Var.h(kr1Var.s.get());
                        tl2Var.h(kr1Var.l.get());
                        tl2Var.h(kr1Var.t.get());
                        tl2Var.h(kr1Var.q.get());
                        tl2Var.h(kr1Var.n.get());
                        tl2Var.h(kr1Var.u.get());
                        tl2Var.h(kr1Var.v.get());
                        tl2Var.h(kr1Var.y.get());
                        ArrayList arrayList = tl2Var.X;
                        Set setSingleton = arrayList.isEmpty() ? Collections.EMPTY_SET : arrayList.size() == 1 ? Collections.singleton(arrayList.get(0)) : Collections.unmodifiableSet(new HashSet(arrayList));
                        hk0 hk0Var = (hk0) kr1Var.A.get();
                        sq0 sq0Var = (sq0) kr1Var.C.get();
                        or1 or1Var = kr1Var.D;
                        b07 b07Var = kr1Var.k;
                        b07 b07Var2 = kr1Var.H;
                        pe2 pe2Var = (pe2) kr1Var.G.get();
                        sp0 sp0Var = (sp0) kr1Var.f.get();
                        es0 es0Var = (es0) w30Var2.f;
                        no0 no0Var = (no0) kr1Var.I.get();
                        ms8 ms8Var = (ms8) kr1Var.J.get();
                        Context context = (Context) w30Var2.a;
                        nm9Var = new nm9(tp0Var, wn0Var, jr1Var, i6aVar, uz4Var, setSingleton, hk0Var, sq0Var, or1Var, b07Var, b07Var2, pe2Var, sp0Var, es0Var, no0Var, ms8Var, context, b42.h.N(context));
                        return nm9Var;
                    case 2:
                        return new lr1(ir1Var, kr1Var);
                    case 3:
                        sp0 sp0Var2 = (sp0) kr1Var.f.get();
                        sp0Var2.getClass();
                        return new j6a(sp0Var2);
                    case 4:
                        ln0 ln0Var2 = kr1Var.a;
                        ln0Var2.getClass();
                        return new sp0(ln0Var2, (lp0) kr1Var.e.get());
                    case 5:
                        tp0 tp0Var2 = (tp0) ir1Var.a.c;
                        kz7.P(tp0Var2);
                        ln0 ln0Var3 = kr1Var.a;
                        ln0Var3.getClass();
                        try {
                            return tp0Var2.b().b(ln0Var3.Y);
                        } catch (y42 unused) {
                            if (!o32.P(6, "CXCP")) {
                                return null;
                            }
                            Log.e("CXCP", "Failed to inject camera metadata: Do Not Disturb mode is on.");
                            return null;
                        }
                    case 6:
                        return new uz4((lp0) kr1Var.e.get(), (oj8) kr1Var.l.get(), (rm9) kr1Var.k.get(), (gb1) kr1Var.m.get());
                    case 7:
                        sp0 sp0Var3 = (sp0) kr1Var.f.get();
                        lq0 lq0Var = (lq0) kr1Var.j.get();
                        lq0Var.getClass();
                        return new oj8(sp0Var3, (w12.a().b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) == null && !lq0Var.a().a(ImageCaptureFailWithAutoFlashQuirk.class)) ? js5.i0 : t.A0, (rm9) kr1Var.k.get());
                    case 8:
                        return new lq0((lp0) kr1Var.e.get(), (ln8) kr1Var.i.get());
                    case 9:
                        return new ln8((StreamConfigurationMap) kr1Var.h.get(), (lp0) kr1Var.e.get());
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        lp0 lp0Var = (lp0) kr1Var.e.get();
                        if (lp0Var == null) {
                            return null;
                        }
                        CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key.getClass();
                        return (StreamConfigurationMap) ((uk0) lp0Var).h(key);
                    case DictionaryEntry.READING /* 11 */:
                        ln0 ln0Var4 = kr1Var.a;
                        ln0Var4.getClass();
                        Executor executor = ((g30) ir1Var.a.b).a;
                        executor.getClass();
                        bm1 bm1VarV = q42.v(executor);
                        rm9Var = new rm9(r55.h(bi1.I(ur8.a(), bm1VarV).f0(new em1(u06.m("CXCP-UseCase-", ln0Var4.Y)))), executor, bm1VarV);
                        return rm9Var;
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                        return new gb1();
                    case 13:
                        return new ti2((vi2) kr1Var.o.get());
                    case 14:
                        return new vi2((sp0) kr1Var.f.get(), (rm9) kr1Var.k.get(), (gb1) kr1Var.m.get());
                    case 15:
                        sp0 sp0Var4 = (sp0) kr1Var.f.get();
                        oj8 oj8Var = (oj8) kr1Var.l.get();
                        rm9 rm9Var2 = (rm9) kr1Var.k.get();
                        jc9 jc9Var = (jc9) kr1Var.q.get();
                        lq0 lq0Var2 = (lq0) kr1Var.j.get();
                        lq0Var2.getClass();
                        return new or2(sp0Var4, oj8Var, rm9Var2, jc9Var, lq0Var2.a().a(TorchFlashRequiredFor3aUpdateQuirk.class) ? n69.m0 : js5.n0);
                    case 16:
                        return new jc9((sp0) kr1Var.f.get(), (oj8) kr1Var.l.get(), (rm9) kr1Var.k.get());
                    case 17:
                        sp0 sp0Var5 = (sp0) kr1Var.f.get();
                        lq0 lq0Var3 = (lq0) kr1Var.j.get();
                        lq0Var3.getClass();
                        rm9Var = new vu2(sp0Var5, lq0Var3.a().a(AfRegionFlipHorizontallyQuirk.class) ? u02.I0 : js5.k0, (oj8) kr1Var.l.get(), (rm9) kr1Var.k.get(), kr1Var.b());
                        return rm9Var;
                    case 18:
                        return new nm8((or2) kr1Var.r.get(), (rm9) kr1Var.k.get());
                    case 19:
                        return new lv5((lp0) kr1Var.e.get(), (gb1) kr1Var.m.get());
                    case 20:
                        return new st9();
                    case 21:
                        rm9Var = new g6a(kr1Var.b(), ir1Var.a(), (rt3) kr1Var.w.get(), (xm0) kr1Var.x.get(), (rm9) kr1Var.k.get());
                        return rm9Var;
                    case 22:
                        return new rt3(ir1Var.a());
                    case 23:
                        return new xm0();
                    case 24:
                        ik0 ik0Var = (ik0) kr1Var.z.get();
                        rm9 rm9Var3 = (rm9) kr1Var.k.get();
                        gb1 gb1Var = (gb1) kr1Var.m.get();
                        ik0Var.getClass();
                        rm9Var3.getClass();
                        gb1Var.getClass();
                        rm9Var = new hk0(ik0Var, rm9Var3, gb1Var);
                        return rm9Var;
                    case 25:
                        return new ik0();
                    case 26:
                        return new sq0((pq0) kr1Var.B.get());
                    case 27:
                        return new pq0();
                    case 28:
                        sp0 sp0Var6 = (sp0) kr1Var.f.get();
                        ln0 ln0Var5 = kr1Var.a;
                        ln0Var5.getClass();
                        return new ap0(sp0Var6, ln0Var5, (sq0) kr1Var.C.get(), (sn0) kr1Var.E.get(), (lv5) kr1Var.u.get(), (xm0) kr1Var.x.get(), (vu2) kr1Var.s.get(), (lq0) kr1Var.j.get(), (pe2) kr1Var.G.get(), (ln8) kr1Var.i.get(), (rt3) kr1Var.w.get(), kr1Var.b, (pq0) kr1Var.B.get());
                    case 29:
                        g6a g6aVar = (g6a) kr1Var.y.get();
                        ti2 ti2Var = (ti2) kr1Var.p.get();
                        jc9 jc9Var2 = (jc9) kr1Var.q.get();
                        uz4 uz4Var2 = (uz4) kr1Var.n.get();
                        g6aVar.getClass();
                        ti2Var.getClass();
                        jc9Var2.getClass();
                        uz4Var2.getClass();
                        return new sn0();
                    case 30:
                        String str = (String) kr1Var.F.get();
                        lq0 lq0Var4 = (lq0) kr1Var.j.get();
                        str.getClass();
                        lq0Var4.getClass();
                        return new qe2(str, lq0Var4.a());
                    case 31:
                        ln0 ln0Var6 = kr1Var.a;
                        ln0Var6.getClass();
                        String str2 = ln0Var6.Y;
                        kz7.P(str2);
                        return str2;
                    case 32:
                        xm0 xm0Var = (xm0) kr1Var.x.get();
                        gb1 gb1Var2 = (gb1) kr1Var.m.get();
                        ln0 ln0Var7 = kr1Var.a;
                        ln0Var7.getClass();
                        lq0 lq0Var5 = (lq0) kr1Var.j.get();
                        i6a i6aVar2 = (i6a) kr1Var.g.get();
                        zz8 zz8VarA = kr1Var.a();
                        lp0 lp0Var2 = (lp0) kr1Var.e.get();
                        w30 w30Var3 = ir1Var.a;
                        gp0Var = new no0(xm0Var, gb1Var2, ln0Var7, lq0Var5, i6aVar2, zz8VarA, lp0Var2, (es0) w30Var3.f, (yq3) w30Var3.d);
                        return gp0Var;
                    case 33:
                        Context context2 = (Context) ir1Var.a.a;
                        sp0 sp0Var7 = (sp0) kr1Var.f.get();
                        pe2 pe2Var2 = (pe2) kr1Var.G.get();
                        cn2 cn2Var = (cn2) ir1Var.c.get();
                        sp0Var7.getClass();
                        pe2Var2.getClass();
                        cn2Var.getClass();
                        nm9Var = new ms8(context2, sp0Var7.b, pe2Var2, sn2.p, cn2Var);
                        return nm9Var;
                    case 34:
                        return new pn0((sp0) kr1Var.f.get(), (ti2) kr1Var.p.get(), (or2) kr1Var.r.get(), (vu2) kr1Var.s.get(), (nm8) kr1Var.t.get(), (jc9) kr1Var.q.get(), (uz4) kr1Var.n.get(), (g6a) kr1Var.y.get(), (i6a) kr1Var.g.get(), (hk0) kr1Var.A.get(), (nm9) kr1Var.K.get(), (rm9) kr1Var.k.get(), (st9) kr1Var.v.get());
                    default:
                        throw new AssertionError((int) b);
                }
            case 1:
                rr1 rr1Var = (rr1) this.Z;
                go0 go0Var = (go0) this.h0;
                w30 w30Var4 = (w30) go0Var.b;
                byte b2 = this.Y;
                switch (b2) {
                    case 0:
                        oo0 oo0Var = (oo0) w30Var4.a;
                        jo0 jo0Var = (jo0) w30Var4.b;
                        im1 im1Var = (im1) ((b07) go0Var.d).get();
                        x89 x89Var = (x89) rr1Var.f.get();
                        hp8 hp8Var = (hp8) rr1Var.o.get();
                        hx8 hx8Var = (hx8) rr1Var.i.get();
                        jm0 jm0Var = (jm0) rr1Var.p.get();
                        dm0 dm0Var = (dm0) rr1Var.v.get();
                        mm0 mm0Var = (mm0) rr1Var.q.get();
                        wk0 wk0Var = (wk0) ((b07) go0Var.e).get();
                        tg1 tg1Var = (tg1) rr1Var.B.get();
                        sn8 sn8Var2 = (sn8) w30Var4.d;
                        mr0 mr0Var = (mr0) rr1Var.A.get();
                        bt8 bt8Var = (bt8) w30Var4.e;
                        hu0 hu0Var = (hu0) ((b07) go0Var.j).get();
                        rr1 rr1Var2 = (rr1) go0Var.c;
                        x89 x89Var2 = (x89) rr1Var2.f.get();
                        jo0 jo0Var2 = (jo0) w30Var4.b;
                        sn8 sn8Var3 = (sn8) w30Var4.d;
                        jm0 jm0Var2 = (jm0) rr1Var2.p.get();
                        hp8 hp8Var2 = (hp8) rr1Var2.o.get();
                        x89Var2.getClass();
                        jm0Var2.getClass();
                        hp8Var2.getClass();
                        r81 r81Var = new r81();
                        r81Var.X = x89Var2;
                        r81Var.Y = jo0Var2;
                        r81Var.Z = sn8Var3;
                        r81Var.h0 = jm0Var2;
                        r81Var.i0 = hp8Var2;
                        return new nk0(oo0Var, jo0Var, im1Var, x89Var, hp8Var, hx8Var, jm0Var, dm0Var, mm0Var, wk0Var, tg1Var, sn8Var2, mr0Var, bt8Var, hu0Var, r81Var, (g63) w30Var4.c, (bk0) w30Var4.f);
                    case 1:
                        x89 x89Var3 = (x89) rr1Var.f.get();
                        t14 t14Var = (t14) rr1Var.d.get();
                        x89Var3.getClass();
                        t14Var.getClass();
                        return r55.h(bi1.I(new tr8(t14Var), bi1.I(x89Var3.e, new em1("CXCP-Camera2Controller"))));
                    case 2:
                        b07 b07Var3 = rr1Var.g;
                        x89 x89Var4 = (x89) rr1Var.f.get();
                        jo0 jo0Var3 = (jo0) w30Var4.b;
                        t14 t14Var2 = (t14) rr1Var.d.get();
                        b07Var3.getClass();
                        x89Var4.getClass();
                        t14Var2.getClass();
                        return new wk0(b07Var3, x89Var4, jo0Var3.a, t14Var2);
                    case 3:
                        jr1 jr1Var2 = (jr1) go0Var.f;
                        jr1 jr1Var3 = (jr1) go0Var.g;
                        jr1 jr1Var4 = (jr1) go0Var.h;
                        jr1 jr1Var5 = (jr1) go0Var.i;
                        jo0 jo0Var4 = (jo0) w30Var4.b;
                        jr1Var2.getClass();
                        jr1Var3.getClass();
                        jr1Var4.getClass();
                        jr1Var5.getClass();
                        int i = jo0Var4.h;
                        if (i != 2) {
                            return Build.VERSION.SDK_INT >= 28 ? (hu0) jr1Var4.get() : i == 1 ? (hu0) jr1Var2.get() : (hu0) jr1Var3.get();
                        }
                        if (Build.VERSION.SDK_INT >= 31) {
                            return (hu0) jr1Var5.get();
                        }
                        qi0.p("Cannot use Extension sessions below Android S");
                        return null;
                    case 4:
                        return new pi((sn8) w30Var4.d, (x89) rr1Var.f.get());
                    case 5:
                        return new hj((jo0) w30Var4.b, (sn8) w30Var4.d, (x89) rr1Var.f.get());
                    case 6:
                        return new lj((jo0) w30Var4.b, (sn8) w30Var4.d, (x89) rr1Var.f.get());
                    case 7:
                        return new di((x89) rr1Var.f.get(), (jo0) w30Var4.b, (sn8) w30Var4.d, (im0) rr1Var.j.get(), (hp8) rr1Var.o.get());
                    default:
                        throw new AssertionError((int) b2);
                }
            default:
                byte b3 = this.Y;
                switch (b3) {
                    case 0:
                        pr1 pr1Var = (pr1) this.h0;
                        jo0 jo0Var5 = (jo0) pr1Var.a.Y;
                        lp0 lp0Var3 = (lp0) pr1Var.d.get();
                        g63 g63Var2 = (g63) ((pr1) this.h0).g.get();
                        g63 g63Var3 = (g63) ((pr1) this.h0).g.get();
                        sn8 sn8Var4 = (sn8) ((pr1) this.h0).h.get();
                        bt8 bt8Var2 = (bt8) ((pr1) this.h0).j.get();
                        nk0 nk0Var = (nk0) ((pr1) this.h0).i.get();
                        gy2 gy2Var = (gy2) ((pr1) this.h0).m.get();
                        ey2 ey2Var = (ey2) ((pr1) this.h0).k.get();
                        f00 f00Var = (f00) ((rr1) this.Z).s.get();
                        pr1 pr1Var2 = (pr1) this.h0;
                        return new qo0(jo0Var5, lp0Var3, g63Var2, g63Var3, sn8Var4, bt8Var2, nk0Var, gy2Var, ey2Var, f00Var, (oo0) pr1Var2.a.Z, (ro0) pr1Var2.r.get(), (so0) ((pr1) this.h0).s.get(), (j63) ((pr1) this.h0).p.get(), (im1) ((pr1) this.h0).q.get(), (jk1) ((pr1) this.h0).u.get());
                    case 1:
                        pr1 pr1Var3 = (pr1) this.h0;
                        jo0 jo0Var6 = (jo0) pr1Var3.a.Y;
                        bk0 bk0Var = (bk0) pr1Var3.c.get();
                        bk0Var.getClass();
                        String str3 = jo0Var6.a;
                        str3.getClass();
                        return bk0Var.c.a(str3);
                    case 2:
                        pm0 pm0Var = (pm0) ((rr1) this.Z).x.get();
                        yq3 yq3Var = ((pr1) this.h0).a;
                        aq0 aq0Var = (aq0) ((rr1) this.Z).z.get();
                        pm0Var.getClass();
                        aq0Var.getClass();
                        bk0 bk0Var2 = pm0Var.d;
                        kz7.P(bk0Var2);
                        return bk0Var2;
                    case 3:
                        x89 x89Var5 = (x89) ((rr1) this.Z).f.get();
                        pr1 pr1Var4 = (pr1) this.h0;
                        yq3 yq3Var2 = pr1Var4.a;
                        g63Var = new g63(x89Var5, (oo0) yq3Var2.Z, (jo0) yq3Var2.Y, (yk4) pr1Var4.e.get(), (List) ((pr1) this.h0).o.get(), (jm0) ((rr1) this.Z).p.get());
                        return g63Var;
                    case 4:
                        return new yk4();
                    case 5:
                        pr1 pr1Var5 = (pr1) this.h0;
                        jo0 jo0Var7 = (jo0) pr1Var5.a.Y;
                        yk4 yk4Var = (yk4) pr1Var5.e.get();
                        gy2 gy2Var2 = (gy2) ((pr1) this.h0).m.get();
                        ky2 ky2Var = (ky2) ((pr1) this.h0).n.get();
                        yk4Var.getClass();
                        gy2Var2.getClass();
                        ky2Var.getClass();
                        ArrayList arrayListB0 = r55.b0(yk4Var);
                        arrayListB0.add(yk4Var);
                        arrayListB0.add(gy2Var2);
                        arrayListB0.add(ky2Var);
                        arrayListB0.addAll(jo0Var7.j);
                        sn8Var = arrayListB0;
                        return sn8Var;
                    case 6:
                        sn8 sn8Var5 = (sn8) ((pr1) this.h0).h.get();
                        ey2 ey2Var2 = (ey2) ((pr1) this.h0).k.get();
                        lp0 lp0Var4 = (lp0) ((pr1) this.h0).d.get();
                        ax8 ax8Var = (ax8) ((pr1) this.h0).l.get();
                        sn8Var5.getClass();
                        ey2Var2.getClass();
                        lp0Var4.getClass();
                        ax8Var.getClass();
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE;
                        key2.getClass();
                        Integer num = (Integer) ((uk0) lp0Var4).h(key2);
                        if (num != null) {
                            num.intValue();
                        }
                        return new gy2(sn8Var5, ey2Var2);
                    case 7:
                        lp0 lp0Var5 = (lp0) ((pr1) this.h0).d.get();
                        pr1 pr1Var6 = (pr1) this.h0;
                        sn8Var = new sn8(lp0Var5, (jo0) pr1Var6.a.Y, (pk3) pr1Var6.f.get(), ((pr1) this.h0).i, (ng5) ((rr1) this.Z).C.get());
                        return sn8Var;
                    case 8:
                        pr1 pr1Var7 = (pr1) this.h0;
                        rr1 rr1Var3 = pr1Var7.b;
                        x89 x89Var6 = (x89) rr1Var3.f.get();
                        Object obj = rr1Var3.a.Y;
                        lp0 lp0Var6 = (lp0) pr1Var7.d.get();
                        ng5 ng5Var = (ng5) rr1Var3.C.get();
                        x89Var6.getClass();
                        lp0Var6.getClass();
                        ng5Var.getClass();
                        pk3 pk3Var = new pk3();
                        new sw8(new va(lp0Var6));
                        n85 n85Var = ((rr1) this.Z).a;
                        return pk3Var;
                    case 9:
                        pr1 pr1Var8 = (pr1) this.h0;
                        yq3 yq3Var3 = pr1Var8.a;
                        oo0 oo0Var2 = (oo0) yq3Var3.Z;
                        jo0 jo0Var8 = (jo0) yq3Var3.Y;
                        bk0 bk0Var3 = (bk0) pr1Var8.c.get();
                        aq0 aq0Var2 = (aq0) ((rr1) this.Z).z.get();
                        g63 g63Var4 = (g63) ((pr1) this.h0).g.get();
                        sn8 sn8Var6 = (sn8) ((pr1) this.h0).h.get();
                        bt8 bt8Var3 = (bt8) ((pr1) this.h0).j.get();
                        bk0Var3.getClass();
                        aq0Var2.getClass();
                        g63Var4.getClass();
                        sn8Var6.getClass();
                        bt8Var3.getClass();
                        or1 or1Var2 = bk0Var3.e;
                        w30 w30Var5 = new w30();
                        w30Var5.a = oo0Var2;
                        w30Var5.b = jo0Var8;
                        w30Var5.c = g63Var4;
                        w30Var5.d = sn8Var6;
                        w30Var5.e = bt8Var3;
                        w30Var5.f = bk0Var3;
                        nk0 nk0Var2 = (nk0) ((b07) new go0((rr1) or1Var2.Y, w30Var5).k).get();
                        synchronized (bk0Var3.f) {
                            bk0Var3.g.add(nk0Var2);
                        }
                        kz7.P(nk0Var2);
                        return nk0Var2;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        sn8 sn8Var7 = (sn8) ((pr1) this.h0).h.get();
                        or1 or1Var3 = ((pr1) this.h0).i;
                        mr0 mr0Var2 = (mr0) ((rr1) this.Z).A.get();
                        sn8Var7.getClass();
                        or1Var3.getClass();
                        mr0Var2.getClass();
                        sn8Var = new bt8(sn8Var7, or1Var3, mr0Var2, sn8Var7.j0);
                        return sn8Var;
                    case DictionaryEntry.READING /* 11 */:
                        return new ey2();
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                        long j = Long.MAX_VALUE;
                        long j2 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < 3; i2++) {
                            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                            System.currentTimeMillis();
                            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
                            if (jElapsedRealtimeNanos2 < j2) {
                                j2 = jElapsedRealtimeNanos2;
                            }
                        }
                        for (int i3 = 0; i3 < 3; i3++) {
                            long jNanoTime = System.nanoTime();
                            SystemClock.elapsedRealtimeNanos();
                            long jNanoTime2 = System.nanoTime() - jNanoTime;
                            if (jNanoTime2 < j) {
                                j = jNanoTime2;
                            }
                        }
                        return new ax8();
                    case 13:
                        return new ky2((sn8) ((pr1) this.h0).h.get(), (ey2) ((pr1) this.h0).k.get(), (ng5) ((rr1) this.Z).C.get(), (bq0) ((rr1) this.Z).D.get(), (lp0) ((pr1) this.h0).d.get());
                    case 14:
                        g63Var = new ro0((j63) ((pr1) this.h0).p.get(), (g63) ((pr1) this.h0).g.get(), (im1) ((pr1) this.h0).q.get());
                        return g63Var;
                    case 15:
                        return new j63();
                    case 16:
                        x89 x89Var7 = (x89) ((rr1) this.Z).f.get();
                        t14 t14Var3 = (t14) ((rr1) this.Z).d.get();
                        x89Var7.getClass();
                        t14Var3.getClass();
                        return r55.h(bi1.I(new tr8(t14Var3), bi1.I(x89Var7.e, new em1("CXCP-Graph"))));
                    case 17:
                        g63Var = new so0((j63) ((pr1) this.h0).p.get(), (g63) ((pr1) this.h0).g.get(), (im1) ((pr1) this.h0).q.get());
                        return g63Var;
                    case 18:
                        g63Var = new jk1((g63) ((pr1) this.h0).g.get(), (lp0) ((pr1) this.h0).d.get(), (o63) ((pr1) this.h0).t.get(), (yk4) ((pr1) this.h0).e.get());
                        return g63Var;
                    case 19:
                        return new o63();
                    default:
                        throw new AssertionError((int) b3);
                }
        }
    }
}
