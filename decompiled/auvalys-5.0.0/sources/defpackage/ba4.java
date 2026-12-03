package defpackage;

import android.app.NotificationManager;
import android.net.Uri;
import android.os.Bundle;
import com.auvalys.music.playback.PlaybackService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ba4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public byte j0;
    public final /* synthetic */ boolean k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba4(boolean z, ca4 ca4Var, hq2 hq2Var, v63 v63Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = z;
        this.l0 = ca4Var;
        this.m0 = hq2Var;
        this.n0 = v63Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((ba4) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        switch (b) {
            case 0:
                return new ba4(this.k0, (ca4) this.l0, (hq2) obj3, (v63) obj2, ek1Var);
            default:
                ba4 ba4Var = new ba4((PlaybackService) obj3, this.k0, (String) obj2, ek1Var);
                ba4Var.l0 = obj;
                return ba4Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x029e  */
    /* JADX WARN: Type inference failed for: r1v31, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v34, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2, types: [bc5] */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4, types: [yb5] */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r9v4, types: [android.os.BaseBundle, android.os.Bundle] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objB;
        Object tg7Var;
        int i;
        fk6 fk6Var;
        boolean z;
        boolean z2;
        ?? bc5Var;
        Object objX0;
        byte b = this.i0;
        boolean z3 = this.k0;
        Object obj2 = this.n0;
        jm1 jm1Var = jm1.X;
        Object obj3 = this.m0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        int i2 = 0;
        switch (b) {
            case 0:
                ca4 ca4Var = (ca4) this.l0;
                e86 e86Var = ca4Var.i;
                um umVar = ca4Var.q;
                byte b2 = this.j0;
                try {
                    if (b2 == 0) {
                        x32.R(obj);
                        if (z3) {
                            Float f = new Float(0.0f);
                            this.j0 = (byte) 1;
                            if (umVar.g(this, f) == jm1Var) {
                                return jm1Var;
                            }
                        }
                    } else {
                        if (b2 != 1) {
                            if (b2 != 2) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x32.R(obj);
                            objB = obj;
                            return dj9Var;
                        }
                        x32.R(obj);
                    }
                    Float f2 = new Float(1.0f);
                    hq2 hq2Var = (hq2) obj3;
                    aa4 aa4Var = new aa4((v63) obj2, ca4Var, (byte) 0);
                    this.j0 = (byte) 2;
                    objB = um.b(umVar, f2, hq2Var, null, aa4Var, this, 4);
                    if (objB == jm1Var) {
                        return jm1Var;
                    }
                    return dj9Var;
                } finally {
                    e86Var.setValue(Boolean.FALSE);
                }
            default:
                PlaybackService playbackService = (PlaybackService) obj3;
                byte b3 = this.j0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (b3 == 0) {
                    x32.R(obj);
                    String str = (String) obj2;
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    gb gbVar = new gb((Object) playbackService, (Object) str, ek1Var, (byte) 18);
                    this.l0 = null;
                    this.j0 = (byte) 1;
                    objX0 = rr5.x0(mw1Var, gbVar, this);
                    if (objX0 == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        i = 0;
                        int i3 = PlaybackService.T0;
                        if (playbackService.P0) {
                            playbackService.P0 = i;
                            try {
                                ((NotificationManager) playbackService.getSystemService(NotificationManager.class)).cancel(4711);
                            } catch (Throwable unused) {
                            }
                        }
                        return dj9Var;
                    }
                    x32.R(obj);
                    objX0 = obj;
                }
                tg7Var = (g76) objX0;
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                g76 g76Var = (g76) tg7Var;
                List list = g76Var != null ? (List) g76Var.Y : null;
                if (list == null) {
                    list = ge2.X;
                }
                if (list.isEmpty()) {
                    int i4 = PlaybackService.T0;
                    if (playbackService.P0) {
                        playbackService.P0 = false;
                        try {
                            ((NotificationManager) playbackService.getSystemService(NotificationManager.class)).cancel(4711);
                        } catch (Throwable unused2) {
                        }
                    }
                    el2 el2Var = playbackService.p0;
                    if (el2Var == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    if (el2Var.O0() == 0) {
                        playbackService.stopSelf();
                    }
                    return dj9Var;
                }
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    xb8 xb8Var = (xb8) it.next();
                    xb8Var.getClass();
                    String str2 = xb8Var.c;
                    int i5 = i2;
                    String str3 = xb8Var.d;
                    String str4 = xb8Var.a;
                    ek1 ek1Var2 = ek1Var;
                    ?? bundle = new Bundle();
                    Integer num = xb8Var.g;
                    if (num != null) {
                        z = z3;
                        bundle.putInt("duration_sec", num.intValue());
                    } else {
                        z = z3;
                    }
                    char[] cArr = new char[1];
                    cArr[i5] = ',';
                    String str5 = (String) i81.L0(rp8.r0(str3, cArr));
                    if (str5 != null) {
                        boolean zE0 = rp8.e0(str5);
                        ?? r1 = str5;
                        if (zE0) {
                            r1 = ek1Var2;
                        }
                        if (r1 != 0) {
                            bundle.putString("artist_id", r1);
                        }
                    }
                    bundle.putString("artist_ids", str3);
                    bundle.putString("artist_names", i81.Q0(rp8.s0(str2, new String[]{", "}, 6), "\u001f", null, null, null, 62));
                    String str6 = xb8Var.e;
                    if (str6 != null) {
                        bundle.putString("album_id", str6);
                    }
                    if (xb8Var.i) {
                        z2 = true;
                        bundle.putBoolean("explicit", true);
                    } else {
                        z2 = true;
                    }
                    if (xb8Var.j) {
                        bundle.putBoolean("is_video", z2);
                    }
                    String str7 = xb8Var.p;
                    if (str7 != null) {
                        bundle.putString("local_uri", str7);
                    }
                    ub5 ub5Var = new ub5();
                    xb5 xb5Var = new xb5();
                    List list2 = Collections.EMPTY_LIST;
                    xt2 xt2Var = fm3.Y;
                    jd7 jd7Var = jd7.i0;
                    zb5 zb5Var = new zb5();
                    cc5 cc5Var = cc5.d;
                    str4.getClass();
                    Uri uriX = n72.X(str4);
                    Iterator it2 = it;
                    vc5 vc5Var = new vc5();
                    vc5Var.a = xb8Var.b;
                    vc5Var.b = str2;
                    vc5Var.c = xb8Var.f;
                    String str8 = xb8Var.h;
                    vc5Var.n = str8 != null ? Uri.parse(str8) : ek1Var2;
                    vc5Var.s = Boolean.TRUE;
                    vc5Var.r = Boolean.FALSE;
                    vc5Var.H = 1;
                    vc5Var.I = bundle;
                    wc5 wc5Var = new wc5(vc5Var);
                    w02.L((((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null) ? 1 : i5);
                    if (uriX != null) {
                        bc5Var = new bc5(uriX, null, ((UUID) xb5Var.d) != null ? new yb5(xb5Var) : ek1Var2, null, list2, null, jd7Var, -9223372036854775807L);
                    } else {
                        bc5Var = ek1Var2;
                    }
                    arrayList.add(new fc5(str4, new wb5(ub5Var), bc5Var, new ac5(zb5Var), wc5Var, cc5Var));
                    it = it2;
                    i2 = i5;
                    ek1Var = ek1Var2;
                    z3 = z;
                }
                ?? r24 = ek1Var;
                i = i2;
                if (z3) {
                    ps3 ps3VarQ = r55.Q(arrayList);
                    x57 x57Var = y57.X;
                    int iD0 = v62.d0(ps3VarQ);
                    List listY = r55.Y(arrayList.get(iD0));
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i6 = i;
                    int i7 = i6;
                    while (i7 < size) {
                        Object obj4 = arrayList.get(i7);
                        i7++;
                        int i8 = i6 + 1;
                        if (i6 < 0) {
                            r55.l0();
                            throw r24;
                        }
                        if (i6 != iD0) {
                            arrayList2.add(obj4);
                        }
                        i6 = i8;
                    }
                    arrayList = i81.b1(listY, arrayList2);
                }
                ArrayList arrayList3 = arrayList;
                el2 el2Var2 = playbackService.p0;
                if (el2Var2 == null) {
                    tt3.N0("exo");
                    throw r24;
                }
                el2Var2.stop();
                xf6 xf6Var = playbackService.C0;
                if (xf6Var == null) {
                    tt3.N0("guard");
                    throw r24;
                }
                xf6Var.d();
                j27 j27Var = playbackService.B0;
                if (j27Var == null) {
                    tt3.N0("queue");
                    throw null;
                }
                j27Var.s(new r27(arrayList3, 0, 0L, (g76Var == null || (fk6Var = (fk6) g76Var.X) == null) ? r24 : fk6Var.b, Boolean.FALSE, null, false, 228));
                this.l0 = r24;
                this.j0 = (byte) 2;
                if (s38.z0(3000L, this) == jm1Var) {
                    return jm1Var;
                }
                int i32 = PlaybackService.T0;
                if (playbackService.P0) {
                }
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba4(PlaybackService playbackService, boolean z, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = playbackService;
        this.k0 = z;
        this.n0 = str;
    }
}
