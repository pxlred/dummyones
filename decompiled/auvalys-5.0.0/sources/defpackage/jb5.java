package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.SurfaceHolder;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jb5 implements x95 {
    public final Context a;
    public final y95 b;
    public final zy7 c;
    public final mu2 d;
    public final ib5 e;
    public final kc0 f;
    public final Bundle g;
    public final byte h;
    public ka4 i;
    public n85 j;
    public boolean k;
    public boolean l;
    public na6 m = new na6();
    public na6 n = new na6();
    public boolean o;
    public w30 p;
    public long q;
    public long r;
    public boolean s;

    public jb5(Context context, y95 y95Var, zy7 zy7Var, Bundle bundle, Looper looper, kc0 kc0Var) {
        w30 w30Var = new w30();
        w30Var.a = zh6.H.l(w47.g);
        w30Var.b = fy7.b;
        w30Var.c = jh6.b;
        xt2 xt2Var = fm3.Y;
        w30Var.d = jd7.i0;
        w30Var.e = Bundle.EMPTY;
        w30Var.f = null;
        this.p = w30Var;
        this.d = new mu2(looper, zw8.a, new gb5(this));
        this.a = context;
        this.b = y95Var;
        this.e = new ib5(this, looper);
        this.c = zy7Var;
        this.g = bundle;
        this.f = kc0Var;
        this.h = (byte) 100;
        this.q = -9223372036854775807L;
        this.r = -9223372036854775807L;
        xt2 xt2Var2 = fm3.Y;
        jd7 jd7Var = jd7.i0;
    }

    public static boolean V0(w30 w30Var) {
        zh6 zh6Var = (zh6) w30Var.a;
        if (zh6Var.A == 1 || zh6Var.j.p()) {
            return false;
        }
        return ((jh6) w30Var.c).a(2) || ((zh6) w30Var.a).v;
    }

    public static List W0(ArrayList arrayList) {
        if (arrayList == null) {
            return Collections.EMPTY_LIST;
        }
        ya4 ya4Var = kg5.a;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj != null) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static zg6 X0(zg6 zg6Var) {
        if (zg6Var == null) {
            return null;
        }
        if (zg6Var.h0 > 0.0f) {
            return zg6Var;
        }
        r55.p0("MCImplLegacy", "Adjusting playback speed to 1.0f because negative playback speed isn't supported.");
        ArrayList arrayList = new ArrayList();
        long j = zg6Var.Z;
        long j2 = zg6Var.i0;
        int i = zg6Var.j0;
        CharSequence charSequence = zg6Var.k0;
        List list = zg6Var.m0;
        if (list != null) {
            arrayList.addAll(list);
        }
        return new zg6(zg6Var.X, zg6Var.Y, j, 1.0f, j2, i, charSequence, zg6Var.l0, arrayList, zg6Var.n0, zg6Var.o0);
    }

    public static mh6 Y0(int i, long j, fc5 fc5Var, boolean z) {
        return new mh6(null, i, fc5Var, null, i, j, j, z ? 0 : -1, z ? 0 : -1);
    }

    @Override // defpackage.x95
    public final it9 A() {
        r55.p0("MCImplLegacy", "Session doesn't support getting VideoSize");
        return it9.d;
    }

    @Override // defpackage.x95
    public final void A0() {
        K(1);
    }

    @Override // defpackage.x95
    public final void B() {
        ((MediaController.TransportControls) this.i.V().X).skipToPrevious();
    }

    @Override // defpackage.x95
    public final boolean B0() {
        return ((zh6) this.p.a).i;
    }

    @Override // defpackage.x95
    public final float C() {
        return 1.0f;
    }

    @Override // defpackage.x95
    public final bd9 C0() {
        return bd9.J;
    }

    @Override // defpackage.x95
    public final void D() {
        c1(m0(), 0L);
    }

    @Override // defpackage.x95
    public final long D0() {
        return b0();
    }

    @Override // defpackage.x95
    public final ty E() {
        return ((zh6) this.p.a).q;
    }

    @Override // defpackage.x95
    public final void E0(int i) {
        I(i, 1);
    }

    @Override // defpackage.x95
    public final void F(int i, boolean z) {
        if (z != w0()) {
            zh6 zh6VarC = ((zh6) this.p.a).c(l(), z);
            w30 w30Var = this.p;
            e1(new w30(zh6VarC, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        }
        ((ca5) this.i.Y).a.adjustVolume(z ? -100 : 100, i);
    }

    @Override // defpackage.x95
    public final void F0() {
        ((MediaController.TransportControls) this.i.V().X).skipToNext();
    }

    @Override // defpackage.x95
    public final q12 G() {
        return ((zh6) this.p.a).s;
    }

    @Override // defpackage.x95
    public final void G0() {
        ((MediaController.TransportControls) this.i.V().X).fastForward();
    }

    @Override // defpackage.x95
    public final void H() {
        d0(1);
    }

    @Override // defpackage.x95
    public final void H0() {
        ((MediaController.TransportControls) this.i.V().X).rewind();
    }

    @Override // defpackage.x95
    public final void I(int i, int i2) {
        q12 q12VarG = G();
        int i3 = q12VarG.b;
        int i4 = q12VarG.c;
        if (i3 <= i && (i4 == 0 || i <= i4)) {
            zh6 zh6VarC = ((zh6) this.p.a).c(i, w0());
            w30 w30Var = this.p;
            e1(new w30(zh6VarC, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        }
        ((ca5) this.i.Y).a.setVolumeTo(i, i2);
    }

    @Override // defpackage.x95
    public final wc5 I0() {
        fc5 fc5VarS = ((zh6) this.p.a).s();
        return fc5VarS == null ? wc5.L : fc5VarS.d;
    }

    @Override // defpackage.x95
    public final boolean J() {
        return this.l;
    }

    @Override // defpackage.x95
    public final void J0(List list) {
        T(list, 0, -9223372036854775807L);
    }

    @Override // defpackage.x95
    public final void K(int i) {
        int iL = l();
        int i2 = G().c;
        if (i2 == 0 || iL + 1 <= i2) {
            zh6 zh6VarC = ((zh6) this.p.a).c(iL + 1, w0());
            w30 w30Var = this.p;
            e1(new w30(zh6VarC, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        }
        ((ca5) this.i.Y).a.adjustVolume(1, i);
    }

    @Override // defpackage.x95
    public final long K0() {
        long jC = kg5.c((zh6) this.p.a, this.q, this.r, this.b.f);
        this.q = jC;
        return jC;
    }

    @Override // defpackage.x95
    public final int L() {
        return -1;
    }

    @Override // defpackage.x95
    public final long L0() {
        return ((zh6) this.p.a).C;
    }

    @Override // defpackage.x95
    public final void M(int i, int i2, List list) {
        w02.A(i >= 0 && i <= i2);
        int iO = ((w47) ((zh6) this.p.a).j).o();
        if (i > iO) {
            return;
        }
        int iMin = Math.min(i2, iO);
        Z(iMin, list);
        Q(i, iMin);
    }

    @Override // defpackage.x95
    public final fy7 M0() {
        return (fy7) this.p.b;
    }

    @Override // defpackage.x95
    public final fm3 N0() {
        return (fm3) this.p.d;
    }

    @Override // defpackage.x95
    public final void O(int i) {
        Q(i, i + 1);
    }

    @Override // defpackage.x95
    public final Bundle O0() {
        return (Bundle) this.p.e;
    }

    @Override // defpackage.x95
    public final void P(long j) {
        c1(m0(), j);
    }

    @Override // defpackage.x95
    public final void P0() {
        zy7 zy7Var = this.c;
        int type = zy7Var.a.getType();
        y95 y95Var = this.b;
        if (type != 0) {
            y95Var.X0(new fb5(this, (byte) 1));
            return;
        }
        Object objC = zy7Var.a.c();
        objC.getClass();
        y95Var.X0(new vp2((Object) this, objC, (byte) 10));
        y95Var.e.postDelayed(new fb5(this, (byte) 0), 500L);
    }

    @Override // defpackage.x95
    public final void Q(int i, int i2) {
        w02.A(i >= 0 && i2 >= i);
        int iO = v0().o();
        int iMin = Math.min(i2, iO);
        if (i >= iO || i == iMin) {
            return;
        }
        w47 w47Var = (w47) ((zh6) this.p.a).j;
        w47Var.getClass();
        cm3 cm3Var = new cm3(4);
        fm3 fm3Var = w47Var.e;
        cm3Var.d(fm3Var.subList(0, i));
        cm3Var.d(fm3Var.subList(iMin, fm3Var.size()));
        w47 w47Var2 = new w47(cm3Var.f(), w47Var.f);
        int iM0 = m0();
        int i3 = iMin - i;
        if (iM0 >= i) {
            iM0 = iM0 < iMin ? -1 : iM0 - i3;
        }
        if (iM0 == -1) {
            iM0 = ao9.h(i, 0, w47Var2.o() - 1);
            r55.p0("MCImplLegacy", "Currently playing item is removed. Assumes item at " + iM0 + " is the new current item");
        }
        zh6 zh6VarM = ((zh6) this.p.a).m(w47Var2, iM0);
        w30 w30Var = this.p;
        e1(new w30(zh6VarM, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        if (this.s) {
            while (i < iMin && i < ((List) this.m.f).size()) {
                this.i.g0(((vd5) ((List) this.m.f).get(i)).X);
                i++;
            }
        }
    }

    @Override // defpackage.x95
    public final boolean Q0() {
        return this.l;
    }

    @Override // defpackage.x95
    public final void R(SurfaceHolder surfaceHolder) {
        r55.p0("MCImplLegacy", "Session doesn't support setting SurfaceHolder");
    }

    @Override // defpackage.x95
    public final Bundle R0() {
        return this.g;
    }

    @Override // defpackage.x95
    public final void S() {
        ((MediaController.TransportControls) this.i.V().X).skipToPrevious();
    }

    @Override // defpackage.x95
    public final tk4 S0(ey7 ey7Var, Bundle bundle) {
        Bundle bundle2 = ey7Var.c;
        if (this.i == null) {
            return new tl3(new uy7(-100));
        }
        if (bundle.isEmpty()) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        this.i.V().L(ey7Var.b, bundle);
        return new tl3(new uy7(0));
    }

    @Override // defpackage.x95
    public final void T(List list, int i, long j) {
        if (list.isEmpty()) {
            t();
            return;
        }
        zh6 zh6VarN = ((zh6) this.p.a).n(w47.g.q(0, list), new sy7(Y0(i, j == -9223372036854775807L ? 0L : j, (fc5) list.get(i), false), false, SystemClock.elapsedRealtime(), -9223372036854775807L, 0L, 0, 0L, -9223372036854775807L, -9223372036854775807L, 0L), 0);
        w30 w30Var = this.p;
        e1(new w30(zh6VarN, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        if (V0(this.p)) {
            a1();
        }
    }

    @Override // defpackage.x95
    public final void T0(List list) {
        J0(list);
    }

    @Override // defpackage.x95
    public final vf6 U() {
        return ((zh6) this.p.a).a;
    }

    public final void U0(int i, List list) {
        ArrayList arrayList = new ArrayList();
        hb5 hb5Var = new hb5((byte) 0, i, this, new AtomicInteger(0), list, arrayList);
        for (int i2 = 0; i2 < list.size(); i2++) {
            byte[] bArr = ((fc5) list.get(i2)).d.k;
            if (bArr == null) {
                arrayList.add(null);
                hb5Var.run();
            } else {
                tk4 tk4VarH = this.f.H(bArr);
                arrayList.add(tk4VarH);
                Handler handler = this.b.e;
                Objects.requireNonNull(handler);
                tk4VarH.a(hb5Var, new u00(handler, (byte) 1));
            }
        }
    }

    @Override // defpackage.x95
    public final void V(boolean z) {
        zh6 zh6Var = (zh6) this.p.a;
        if (zh6Var.v == z) {
            return;
        }
        this.q = kg5.c(zh6Var, this.q, this.r, this.b.f);
        this.r = SystemClock.elapsedRealtime();
        zh6 zh6VarD = ((zh6) this.p.a).d(1, 0, z);
        w30 w30Var = this.p;
        e1(new w30(zh6VarD, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        if (!this.s) {
            if (V0(this.p)) {
                a1();
            }
        } else {
            ka4 ka4Var = this.i;
            if (z) {
                ((MediaController.TransportControls) ka4Var.V().X).play();
            } else {
                ((MediaController.TransportControls) ka4Var.V().X).pause();
            }
        }
    }

    @Override // defpackage.x95
    public final void W(int i) {
        c1(i, 0L);
    }

    @Override // defpackage.x95
    public final long X() {
        return ((zh6) this.p.a).D;
    }

    @Override // defpackage.x95
    public final long Y() {
        return K0();
    }

    @Override // defpackage.x95
    public final void Z(int i, List list) {
        w02.A(i >= 0);
        if (list.isEmpty()) {
            return;
        }
        w47 w47Var = (w47) ((zh6) this.p.a).j;
        if (w47Var.p()) {
            T(list, 0, -9223372036854775807L);
            return;
        }
        int iMin = Math.min(i, v0().o());
        w47 w47VarQ = w47Var.q(iMin, list);
        int iM0 = m0();
        int size = list.size();
        if (iM0 >= iMin) {
            iM0 += size;
        }
        zh6 zh6VarM = ((zh6) this.p.a).m(w47VarQ, iM0);
        w30 w30Var = this.p;
        e1(new w30(zh6VarM, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        if (this.s) {
            U0(iMin, list);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0271 A[PHI: r4
      0x0271: PHI (r4v18 w47) = (r4v13 w47), (r4v21 w47) binds: [B:135:0x0277, B:132:0x026b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04c6 A[LOOP:4: B:252:0x04c2->B:254:0x04c6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x06cb A[PHI: r24
      0x06cb: PHI (r24v6 cg6) = (r24v5 cg6), (r24v7 cg6) binds: [B:363:0x06cf, B:360:0x06c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0745  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x07fd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0805  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0822  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x082b  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x08a7  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x068c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:461:0x083e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:475:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(boolean z, na6 na6Var) throws IOException, kc4 {
        boolean z2;
        String str;
        y95 y95Var;
        long j;
        l78 l78Var;
        boolean z3;
        String str2;
        w47 w47Var;
        long j2;
        long j3;
        boolean z4;
        int iO;
        wc5 wc5Var;
        wc5 wc5Var2;
        l78 l78Var2;
        int i;
        w47 w47Var2;
        l78 l78Var3;
        boolean z5;
        long j4;
        int i2;
        CharSequence charSequence;
        CharSequence charSequence2;
        wc5 wc5Var3;
        jd7 jd7Var;
        int i3;
        int i4;
        boolean z6;
        py7 py7Var;
        fm3 fm3VarJ;
        Bundle bundle;
        boolean z7;
        int i5;
        fy7 fy7Var;
        long j5;
        py7 py7Var2;
        l78 l78Var4;
        ty tyVar;
        boolean z8;
        cg6 cg6Var;
        int i6;
        q12 q12VarD;
        w47 w47Var3;
        fc5 fc5Var;
        w30 w30Var;
        boolean zP;
        v47 v47Var;
        int i7;
        fm3 fm3Var;
        boolean z9;
        boolean z10;
        Integer num;
        int i8;
        vd5 vd5Var;
        Bitmap bitmap;
        xc5 xc5Var;
        Bitmap bitmapB;
        if (this.k || !this.l) {
            return;
        }
        na6 na6Var2 = this.m;
        w30 w30Var2 = this.p;
        String packageName = ((ca5) this.i.Y).a.getPackageName();
        long flags = ((ca5) this.i.Y).a.getFlags();
        boolean z11 = ((ca5) this.i.Y).e.a() != null;
        int ratingType = ((ca5) this.i.Y).a.getRatingType();
        y95 y95Var2 = this.b;
        long j6 = y95Var2.f;
        boolean z12 = this.o;
        xc5 xc5Var2 = (xc5) na6Var2.e;
        zg6 zg6Var = (zg6) na6Var2.d;
        List list = (List) na6Var2.f;
        if (xc5Var2 == null || (xc5Var = (xc5) na6Var.e) == null || xc5Var2.Z == null || (bitmapB = xc5Var.b()) == null) {
            z2 = z11;
        } else {
            z2 = z11;
            Bitmap bitmapB2 = xc5Var2.b();
            if (bitmapB2 != null && bitmapB.sameAs(bitmapB2)) {
                xc5Var.Z = xc5Var2.Z;
            }
        }
        List list2 = (List) na6Var.f;
        Bundle bundle2 = (Bundle) na6Var.h;
        zg6 zg6Var2 = (zg6) na6Var.d;
        xc5 xc5Var3 = (xc5) na6Var.e;
        l78 l78Var5 = (l78) na6Var.c;
        if (list != list2) {
            y95Var = y95Var2;
            HashMap map = new HashMap();
            str = packageName;
            j = j6;
            int i9 = 0;
            while (i9 < list.size()) {
                vd5 vd5Var2 = (vd5) list.get(i9);
                l78 l78Var6 = l78Var5;
                if (vd5Var2.X.i0 != null) {
                    map.put(Long.valueOf(vd5Var2.Y), vd5Var2);
                }
                i9++;
                l78Var5 = l78Var6;
            }
            l78Var = l78Var5;
            int i10 = 0;
            while (i10 < list2.size()) {
                vd5 vd5Var3 = (vd5) list2.get(i10);
                if (vd5Var3.X.i0 == null || (vd5Var = (vd5) map.get(Long.valueOf(vd5Var3.Y))) == null) {
                    i8 = i10;
                } else {
                    pb5 pb5Var = vd5Var3.X;
                    pb5 pb5Var2 = vd5Var.X;
                    pb5Var.getClass();
                    if (pb5Var2.j0 != null && (bitmap = pb5Var.i0) != null) {
                        i8 = i10;
                        Bitmap bitmap2 = pb5Var2.i0;
                        if (bitmap2 != null && bitmap.sameAs(bitmap2)) {
                            pb5Var.j0 = pb5Var2.j0;
                        }
                    }
                }
                i10 = i8 + 1;
            }
        } else {
            str = packageName;
            y95Var = y95Var2;
            j = j6;
            l78Var = l78Var5;
        }
        boolean z13 = list != list2;
        String str3 = "initialCapacity";
        if (z13) {
            w47 w47Var4 = w47.g;
            dt1.J(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i11 = 0;
            int i12 = 0;
            while (i12 < list2.size()) {
                vd5 vd5Var4 = (vd5) list2.get(i12);
                qm3 qm3Var = lc4.a;
                boolean z14 = z13;
                String str4 = str3;
                v47 v47Var2 = new v47(lc4.j(vd5Var4.X), vd5Var4.Y, -9223372036854775807L);
                int i13 = i11 + 1;
                int iB = yl3.b(objArrCopyOf.length, i13);
                if (iB > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
                }
                objArrCopyOf[i11] = v47Var2;
                i12++;
                i11 = i13;
                z13 = z14;
                str3 = str4;
            }
            z3 = z13;
            str2 = str3;
            w47Var = new w47(fm3.i(i11, objArrCopyOf), null);
        } else {
            z3 = z13;
            str2 = "initialCapacity";
            w47 w47Var5 = (w47) ((zh6) w30Var2.a).j;
            w47Var = new w47(w47Var5.e, w47Var5.f);
        }
        boolean z15 = ((xc5) na6Var2.e) != xc5Var3 || z;
        long j7 = zg6Var == null ? -1L : zg6Var.n0;
        if (zg6Var2 == null) {
            j3 = -1;
            j2 = -1;
        } else {
            j2 = -1;
            j3 = zg6Var2.n0;
        }
        boolean z16 = j7 != j3 || z;
        long jD = lc4.d(xc5Var3);
        if (z15 || z16 || z3) {
            if (list2 == null || j3 == j2) {
                z4 = z15;
            } else {
                z4 = z15;
                long j8 = j3;
                iO = 0;
                while (iO < list2.size()) {
                    if (((vd5) list2.get(iO)).Y == j8) {
                        break;
                    } else {
                        iO++;
                    }
                }
            }
            iO = -1;
            boolean z17 = xc5Var3 != null;
            wc5 wc5VarM = (z17 && z4) ? lc4.m(xc5Var3, ratingType) : (z17 || !z16) ? ((zh6) w30Var2.a).B : iO == -1 ? wc5.L : lc4.l(((vd5) list2.get(iO)).X, ratingType);
            fm3 fm3Var2 = w47Var.e;
            int i14 = -1;
            if (iO != -1) {
                if (iO == i14) {
                    w47Var = new w47(fm3Var2, null);
                    if (z17) {
                        fc5 fc5Var2 = iO >= w47Var.o() ? null : w47Var.s(iO).a;
                        fc5Var2.getClass();
                        fc5 fc5VarK = lc4.k(fc5Var2.a, xc5Var3, ratingType);
                        fm3 fm3Var3 = w47Var.e;
                        int size = fm3Var3.size();
                        v47 v47Var3 = w47Var.f;
                        w02.A(iO < size || (iO == fm3Var3.size() && v47Var3 != null));
                        if (iO == fm3Var3.size()) {
                            w47Var = new w47(fm3Var3, new v47(fc5VarK, -1L, jD));
                            wc5Var = wc5VarM;
                        } else {
                            long j9 = ((v47) fm3Var3.get(iO)).b;
                            wc5Var = wc5VarM;
                            cm3 cm3Var = new cm3(4);
                            cm3Var.d(fm3Var3.subList(0, iO));
                            cm3Var.c(new v47(fc5VarK, j9, jD));
                            cm3Var.d(fm3Var3.subList(iO + 1, fm3Var3.size()));
                            w47Var = new w47(cm3Var.f(), v47Var3);
                        }
                    } else {
                        wc5Var = wc5VarM;
                    }
                } else {
                    wc5Var = wc5VarM;
                    iO = 0;
                }
                wc5Var2 = wc5Var;
            } else if (!z4) {
                i14 = -1;
                if (iO == i14) {
                }
                wc5Var2 = wc5Var;
            } else if (z17) {
                r55.p0("MCImplLegacy", "Adding a fake MediaItem at the end of the list because there's no QueueItem with the active queue id and current Timeline should have currently playing MediaItem.");
                CharSequence charSequence3 = xc5Var3.X.getCharSequence("android.media.metadata.MEDIA_ID");
                w47Var = new w47(fm3Var2, new v47(lc4.k(charSequence3 != null ? charSequence3.toString() : null, xc5Var3, ratingType), -1L, jD));
                iO = w47Var.o() - 1;
                wc5Var = wc5VarM;
                wc5Var2 = wc5Var;
            } else {
                w47Var = new w47(fm3Var2, null);
                wc5Var = wc5VarM;
                iO = 0;
                wc5Var2 = wc5Var;
            }
        } else {
            zh6 zh6Var = (zh6) w30Var2.a;
            iO = zh6Var.c.a.b;
            wc5Var2 = zh6Var.B;
        }
        if (l78Var != null) {
            l78Var2 = l78Var;
            i = l78Var2.c;
        } else {
            l78Var2 = l78Var;
            i = 0;
        }
        as0 as0Var = new as0((byte) 2);
        long j10 = zg6Var2 == null ? 0L : zg6Var2.i0;
        if (zg6Var2 == null) {
            w47Var2 = w47Var;
        } else {
            w47Var2 = w47Var;
            switch (zg6Var2.X) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 9:
                case DictionaryEntry.BASE_FORM /* 10 */:
                case DictionaryEntry.READING /* 11 */:
                    l78Var3 = l78Var2;
                    z5 = true;
                    break;
            }
            if (lc4.y(j10, 4L) || z5) {
                j4 = 4;
                if ((lc4.y(j10, 2L) && z5) || lc4.y(j10, 512L)) {
                }
                if (lc4.y(j10, 1024L) || lc4.y(j10, 2048L) || lc4.y(j10, 8192L)) {
                    as0Var.a(31);
                }
                if (lc4.y(j10, 16384L) || lc4.y(j10, 32768L) || lc4.y(j10, 65536L) || lc4.y(j10, 131072L)) {
                    as0Var.a(2);
                }
                if (lc4.y(j10, 8L)) {
                    as0Var.a(11);
                }
                if (lc4.y(j10, 64L)) {
                    as0Var.a(12);
                }
                i2 = iO;
                if (lc4.y(j10, 256L)) {
                    as0Var.c(5, 4);
                }
                Bundle bundle3 = bundle2;
                if (lc4.y(j10, 32L)) {
                    as0Var.c(9, 8);
                }
                if (lc4.y(j10, 16L)) {
                    as0Var.c(7, 6);
                }
                if (lc4.y(j10, 4194304L)) {
                    as0Var.a(13);
                }
                if (lc4.y(j10, 1L)) {
                    as0Var.a(3);
                }
                if (i == 1) {
                    as0Var.c(26, 34);
                } else if (i == 2) {
                    as0Var.c(26, 34, 25, 33);
                }
                as0Var.c(23, 17, 18, 16, 21, 32);
                if ((flags & j4) != 0) {
                    as0Var.a(20);
                }
                if (lc4.y(j10, 4096L)) {
                    as0Var.a(10);
                }
                if (z2) {
                    if (lc4.y(j10, 262144L)) {
                        as0Var.a(15);
                    }
                    if (lc4.y(j10, 2097152L)) {
                        as0Var.a(14);
                    }
                }
                jh6 jh6Var = new jh6(as0Var.d());
                charSequence = (CharSequence) na6Var2.g;
                charSequence2 = (CharSequence) na6Var.g;
                if (charSequence == charSequence2) {
                    wc5Var3 = ((zh6) w30Var2.a).m;
                } else if (charSequence2 == null) {
                    wc5Var3 = wc5.L;
                } else {
                    vc5 vc5Var = new vc5();
                    vc5Var.a = charSequence2;
                    wc5Var3 = new wc5(vc5Var);
                }
                wc5 wc5Var4 = wc5Var3;
                int iS = lc4.s(na6Var.a);
                boolean zU = lc4.u(na6Var.b);
                if (zg6Var != zg6Var2 || z12) {
                    HashSet hashSet = new HashSet();
                    jd7Var = ey7.d;
                    for (i3 = 0; i3 < jd7Var.h0; i3++) {
                        hashSet.add(new ey7(((Integer) jd7Var.get(i3)).intValue()));
                    }
                    if (!z2) {
                        Iterator it = hashSet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ey7 ey7Var = (ey7) it.next();
                                if (ey7Var.a == 40010) {
                                    hashSet.remove(ey7Var);
                                }
                            }
                        }
                    }
                    if (zg6Var2 != null) {
                        for (yg6 yg6Var : zg6Var2.m0) {
                            String str5 = yg6Var.X;
                            Bundle bundle4 = yg6Var.h0;
                            if (bundle4 == null) {
                                bundle4 = Bundle.EMPTY;
                            }
                            hashSet.add(new ey7(str5, bundle4));
                        }
                    }
                    fy7 fy7Var2 = new fy7(hashSet);
                    if (zg6Var2 != null) {
                        xt2 xt2Var = fm3.Y;
                        i4 = iS;
                        fm3VarJ = jd7.i0;
                        z6 = zU;
                        py7Var = null;
                    } else {
                        List list3 = zg6Var2.m0;
                        dt1.J(4, str2);
                        Object[] objArrCopyOf2 = new Object[4];
                        Iterator it2 = list3.iterator();
                        int i15 = 0;
                        while (it2.hasNext()) {
                            yg6 yg6Var2 = (yg6) it2.next();
                            String str6 = yg6Var2.X;
                            int i16 = iS;
                            Bundle bundle5 = yg6Var2.h0;
                            if (bundle5 != null) {
                                bundle = bundle3;
                                z7 = zU;
                                i5 = bundle5.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0);
                            } else {
                                bundle = bundle3;
                                z7 = zU;
                                i5 = 0;
                            }
                            Iterator it3 = it2;
                            hb1 hb1Var = new hb1(i5, yg6Var2.Z);
                            ey7 ey7Var2 = new ey7(str6, bundle5 == null ? Bundle.EMPTY : bundle5);
                            w02.z("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", hb1Var.c == -1);
                            hb1Var.b = ey7Var2;
                            hb1Var.j = null;
                            hb1Var.f = yg6Var2.Y;
                            hb1Var.h = true;
                            if (bundle5 != null) {
                                hb1Var.g = new Bundle(bundle5);
                            }
                            String string = bundle5 != null ? bundle5.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT") : null;
                            if (string != null) {
                                Uri uri = Uri.parse(string);
                                String scheme = uri.getScheme();
                                if (Objects.equals(scheme, "content") || Objects.equals(scheme, "android.resource")) {
                                    hb1Var.b(uri);
                                }
                            }
                            ib1 ib1VarA = hb1Var.a();
                            int i17 = i15 + 1;
                            int iB2 = yl3.b(objArrCopyOf2.length, i17);
                            if (iB2 > objArrCopyOf2.length) {
                                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iB2);
                            }
                            objArrCopyOf2[i15] = ib1VarA;
                            i15 = i17;
                            iS = i16;
                            bundle3 = bundle;
                            zU = z7;
                            it2 = it3;
                        }
                        i4 = iS;
                        z6 = zU;
                        py7Var = null;
                        fm3VarJ = ib1.j(fm3.i(i15, objArrCopyOf2), jh6Var, bundle3);
                    }
                    fy7Var = fy7Var2;
                } else {
                    fy7Var = (fy7) w30Var2.b;
                    fm3VarJ = (fm3) w30Var2.d;
                    i4 = iS;
                    z6 = zU;
                    py7Var = null;
                }
                Context context = this.a;
                vf6 vf6VarO = lc4.o(zg6Var2, context);
                if (zg6Var2 == null) {
                    py7Var2 = py7Var;
                } else {
                    int i18 = zg6Var2.X;
                    int i19 = zg6Var2.j0;
                    CharSequence charSequence4 = zg6Var2.k0;
                    Bundle bundle6 = zg6Var2.o0;
                    if (i18 == 7 || i19 == 0) {
                        j5 = j;
                        py7Var2 = null;
                        long jC = lc4.c(zg6Var2, xc5Var3, j5);
                        long jB = lc4.b(zg6Var2, xc5Var3, j5);
                        int iB3 = kg5.b(lc4.b(zg6Var2, xc5Var3, j5), lc4.d(xc5Var3));
                        long jB2 = lc4.b(zg6Var2, xc5Var3, j5) - lc4.c(zg6Var2, xc5Var3, j5);
                        boolean z18 = xc5Var3 == null && xc5Var3.a("android.media.metadata.ADVERTISEMENT") != 0;
                        cg6 cg6Var2 = zg6Var2 != null ? cg6.d : new cg6(zg6Var2.h0);
                        if (l78Var3 != null) {
                            tyVar = ty.i;
                            l78Var4 = l78Var3;
                        } else {
                            l78Var4 = l78Var3;
                            tyVar = (ty) l78Var4.f;
                        }
                        if (zg6Var2 == null) {
                            switch (zg6Var2.X) {
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 9:
                                case DictionaryEntry.BASE_FORM /* 10 */:
                                case DictionaryEntry.READING /* 11 */:
                                    z8 = true;
                                    break;
                            }
                        } else {
                            z8 = false;
                        }
                        if (zg6Var2 != null) {
                            cg6Var = cg6Var2;
                            i6 = 1;
                        } else {
                            try {
                                int i20 = zg6Var2.X;
                                long jD2 = lc4.d(xc5Var3);
                                boolean z19 = jD2 != -9223372036854775807L && lc4.c(zg6Var2, xc5Var3, j5) >= jD2;
                                switch (i20) {
                                    case 0:
                                    case 7:
                                    case 8:
                                        break;
                                    case 1:
                                        cg6Var = cg6Var2;
                                        if (z19) {
                                            i6 = 4;
                                            break;
                                        } else {
                                            i6 = 1;
                                            break;
                                        }
                                    case 2:
                                        cg6Var = cg6Var2;
                                        if (!z19) {
                                            i6 = 3;
                                            break;
                                        }
                                        break;
                                    case 3:
                                        cg6Var = cg6Var2;
                                        i6 = 3;
                                        break;
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 9:
                                    case DictionaryEntry.BASE_FORM /* 10 */:
                                    case DictionaryEntry.READING /* 11 */:
                                        cg6Var = cg6Var2;
                                        i6 = 2;
                                        break;
                                    default:
                                        cg6Var = cg6Var2;
                                        try {
                                            throw new kc4("Invalid state of PlaybackStateCompat: " + i20);
                                        } catch (kc4 unused) {
                                            r55.M("MCImplLegacy", "Received invalid playback state " + zg6Var2.X + " from package " + str + ". Keeping the previous state.");
                                            i6 = ((zh6) w30Var2.a).A;
                                            int i21 = i6;
                                            if (zg6Var2 != null) {
                                            }
                                            if (l78Var4 == null) {
                                            }
                                            q12 q12Var = q12VarD;
                                            if (l78Var4 == null) {
                                            }
                                            if (l78Var4 != null) {
                                            }
                                            zh6 zh6Var2 = (zh6) w30Var2.a;
                                            long j11 = zh6Var2.C;
                                            long j12 = zh6Var2.D;
                                            fy7 fy7Var3 = fy7Var;
                                            long j13 = zh6Var2.E;
                                            Bundle bundle7 = (Bundle) na6Var.h;
                                            if (i2 >= w47Var2.o()) {
                                            }
                                            sy7 sy7Var = new sy7(Y0(i2, jC, fc5Var, z18), z18, SystemClock.elapsedRealtime(), jD, jB, iB3, jB2, -9223372036854775807L, jD, jB);
                                            mh6 mh6Var = sy7.k;
                                            int i22 = i4;
                                            zh6 zh6Var3 = new zh6(vf6VarO, 0, sy7Var, mh6Var, mh6Var, 0, cg6Var, i22, z6, it9.d, w47Var3, 0, wc5Var4, 1.0f, 1.0f, tyVar, 0, lq1.d, q12Var, i, z, z8, 1, 0, i21, z, false, wc5Var2, j11, j12, j13, id9.b, bd9.J);
                                            w30 w30Var3 = new w30(zh6Var3, fy7Var3, jh6Var, fm3VarJ, bundle7, py7Var2);
                                            na6 na6Var3 = this.m;
                                            w30Var = this.p;
                                            y95 y95Var3 = y95Var;
                                            long j14 = y95Var3.f;
                                            Integer num2 = 3;
                                            Integer num3 = 0;
                                            zP = ((zh6) w30Var.a).j.p();
                                            boolean zP2 = w47Var3.p();
                                            if (!zP) {
                                            }
                                            Pair pairCreate = Pair.create(num3, num2);
                                            d1(z, na6Var, true, w30Var3, (Integer) pairCreate.first, (Integer) pairCreate.second);
                                            if (this.o) {
                                            }
                                        }
                                        break;
                                }
                            } catch (kc4 unused2) {
                                cg6Var = cg6Var2;
                            }
                        }
                        int i212 = i6;
                        boolean z20 = zg6Var2 != null && zg6Var2.X == 3;
                        if (l78Var4 == null) {
                            q12VarD = q12.e;
                        } else {
                            int i23 = l78Var4.b == 2 ? 1 : 0;
                            h21 h21Var = new h21(i23);
                            h21Var.h0 = l78Var4.d;
                            String str7 = (String) l78Var4.g;
                            w02.A(i23 != 0 || str7 == null);
                            h21Var.i0 = str7;
                            q12VarD = h21Var.d();
                        }
                        q12 q12Var2 = q12VarD;
                        int i24 = l78Var4 == null ? 0 : l78Var4.e;
                        boolean z21 = l78Var4 != null && l78Var4.e == 0;
                        zh6 zh6Var22 = (zh6) w30Var2.a;
                        long j112 = zh6Var22.C;
                        long j122 = zh6Var22.D;
                        fy7 fy7Var32 = fy7Var;
                        long j132 = zh6Var22.E;
                        Bundle bundle72 = (Bundle) na6Var.h;
                        if (i2 >= w47Var2.o()) {
                            w47Var3 = w47Var2;
                            fc5Var = null;
                        } else {
                            w47Var3 = w47Var2;
                            fc5Var = w47Var3.s(i2).a;
                        }
                        sy7 sy7Var2 = new sy7(Y0(i2, jC, fc5Var, z18), z18, SystemClock.elapsedRealtime(), jD, jB, iB3, jB2, -9223372036854775807L, jD, jB);
                        mh6 mh6Var2 = sy7.k;
                        int i222 = i4;
                        zh6 zh6Var32 = new zh6(vf6VarO, 0, sy7Var2, mh6Var2, mh6Var2, 0, cg6Var, i222, z6, it9.d, w47Var3, 0, wc5Var4, 1.0f, 1.0f, tyVar, 0, lq1.d, q12Var2, i24, z21, z8, 1, 0, i212, z20, false, wc5Var2, j112, j122, j132, id9.b, bd9.J);
                        w30 w30Var32 = new w30(zh6Var32, fy7Var32, jh6Var, fm3VarJ, bundle72, py7Var2);
                        na6 na6Var32 = this.m;
                        w30Var = this.p;
                        y95 y95Var32 = y95Var;
                        long j142 = y95Var32.f;
                        Integer num22 = 3;
                        Integer num32 = 0;
                        zP = ((zh6) w30Var.a).j.p();
                        boolean zP22 = w47Var3.p();
                        if (!zP || !zP22) {
                            if (zP || zP22) {
                                fc5 fc5VarS = ((zh6) w30Var.a).s();
                                fc5VarS.getClass();
                                v47Var = w47Var3.f;
                                if (v47Var == null && fc5VarS.equals(v47Var.a)) {
                                    z9 = true;
                                    if (!z9) {
                                    }
                                } else {
                                    i7 = 0;
                                    while (true) {
                                        fm3Var = w47Var3.e;
                                        if (i7 < fm3Var.size()) {
                                            z9 = false;
                                        } else if (!fc5VarS.equals(((v47) fm3Var.get(i7)).a)) {
                                            i7++;
                                        }
                                    }
                                    if (!z9) {
                                        num32 = 4;
                                    } else if (fc5VarS.equals(zh6Var32.s())) {
                                        long jC2 = lc4.c((zg6) na6Var32.d, (xc5) na6Var32.e, j142);
                                        long jC3 = lc4.c(zg6Var2, xc5Var3, j142);
                                        if (jC3 == 0 && i222 == 1) {
                                            num = num32;
                                        } else {
                                            num32 = Math.abs(jC2 - jC3) > 100 ? 5 : null;
                                            num = null;
                                        }
                                        num22 = num;
                                    } else {
                                        z10 = true;
                                        num22 = 1;
                                    }
                                }
                            }
                            Pair pairCreate2 = Pair.create(num32, num22);
                            d1(z, na6Var, true, w30Var32, (Integer) pairCreate2.first, (Integer) pairCreate2.second);
                            if (this.o) {
                                return;
                            }
                            this.o = false;
                            w02.L(Looper.myLooper() == y95Var32.e.getLooper() ? z10 : false);
                            y95Var32.d.getClass();
                            return;
                        }
                        num22 = null;
                        num32 = null;
                        z10 = true;
                        Pair pairCreate22 = Pair.create(num32, num22);
                        d1(z, na6Var, true, w30Var32, (Integer) pairCreate22.first, (Integer) pairCreate22.second);
                        if (this.o) {
                        }
                    } else {
                        int iT = lc4.t(i19);
                        String string2 = charSequence4 != null ? charSequence4.toString() : lc4.x(iT, context);
                        if (bundle6 == null) {
                            bundle6 = Bundle.EMPTY;
                        }
                        py7Var2 = new py7(string2, iT, bundle6);
                    }
                }
                j5 = j;
                long jC4 = lc4.c(zg6Var2, xc5Var3, j5);
                long jB3 = lc4.b(zg6Var2, xc5Var3, j5);
                int iB32 = kg5.b(lc4.b(zg6Var2, xc5Var3, j5), lc4.d(xc5Var3));
                long jB22 = lc4.b(zg6Var2, xc5Var3, j5) - lc4.c(zg6Var2, xc5Var3, j5);
                if (xc5Var3 == null) {
                }
                if (zg6Var2 != null) {
                }
                if (l78Var3 != null) {
                }
                if (zg6Var2 == null) {
                }
                if (zg6Var2 != null) {
                }
                int i2122 = i6;
                if (zg6Var2 != null) {
                }
                if (l78Var4 == null) {
                }
                q12 q12Var22 = q12VarD;
                if (l78Var4 == null) {
                }
                if (l78Var4 != null) {
                }
                zh6 zh6Var222 = (zh6) w30Var2.a;
                long j1122 = zh6Var222.C;
                long j1222 = zh6Var222.D;
                fy7 fy7Var322 = fy7Var;
                long j1322 = zh6Var222.E;
                Bundle bundle722 = (Bundle) na6Var.h;
                if (i2 >= w47Var2.o()) {
                }
                sy7 sy7Var22 = new sy7(Y0(i2, jC4, fc5Var, z18), z18, SystemClock.elapsedRealtime(), jD, jB3, iB32, jB22, -9223372036854775807L, jD, jB3);
                mh6 mh6Var22 = sy7.k;
                int i2222 = i4;
                zh6 zh6Var322 = new zh6(vf6VarO, 0, sy7Var22, mh6Var22, mh6Var22, 0, cg6Var, i2222, z6, it9.d, w47Var3, 0, wc5Var4, 1.0f, 1.0f, tyVar, 0, lq1.d, q12Var22, i24, z21, z8, 1, 0, i2122, z20, false, wc5Var2, j1122, j1222, j1322, id9.b, bd9.J);
                w30 w30Var322 = new w30(zh6Var322, fy7Var322, jh6Var, fm3VarJ, bundle722, py7Var2);
                na6 na6Var322 = this.m;
                w30Var = this.p;
                y95 y95Var322 = y95Var;
                long j1422 = y95Var322.f;
                Integer num222 = 3;
                Integer num322 = 0;
                zP = ((zh6) w30Var.a).j.p();
                boolean zP222 = w47Var3.p();
                if (!zP) {
                    if (zP) {
                        fc5 fc5VarS2 = ((zh6) w30Var.a).s();
                        fc5VarS2.getClass();
                        v47Var = w47Var3.f;
                        if (v47Var == null) {
                            i7 = 0;
                            while (true) {
                                fm3Var = w47Var3.e;
                                if (i7 < fm3Var.size()) {
                                }
                                i7++;
                            }
                            if (!z9) {
                            }
                            z10 = true;
                        }
                    }
                }
                Pair pairCreate222 = Pair.create(num322, num222);
                d1(z, na6Var, true, w30Var322, (Integer) pairCreate222.first, (Integer) pairCreate222.second);
                if (this.o) {
                }
            } else {
                j4 = 4;
            }
            as0Var.a(1);
            if (lc4.y(j10, 1024L)) {
                as0Var.a(31);
            }
            if (lc4.y(j10, 16384L)) {
                as0Var.a(2);
            }
            if (lc4.y(j10, 8L)) {
            }
            if (lc4.y(j10, 64L)) {
            }
            i2 = iO;
            if (lc4.y(j10, 256L)) {
            }
            Bundle bundle32 = bundle2;
            if (lc4.y(j10, 32L)) {
            }
            if (lc4.y(j10, 16L)) {
            }
            if (lc4.y(j10, 4194304L)) {
            }
            if (lc4.y(j10, 1L)) {
            }
            if (i == 1) {
            }
            as0Var.c(23, 17, 18, 16, 21, 32);
            if ((flags & j4) != 0) {
            }
            if (lc4.y(j10, 4096L)) {
            }
            if (z2) {
            }
            jh6 jh6Var2 = new jh6(as0Var.d());
            charSequence = (CharSequence) na6Var2.g;
            charSequence2 = (CharSequence) na6Var.g;
            if (charSequence == charSequence2) {
            }
            wc5 wc5Var42 = wc5Var3;
            int iS2 = lc4.s(na6Var.a);
            boolean zU2 = lc4.u(na6Var.b);
            if (zg6Var != zg6Var2) {
                HashSet hashSet2 = new HashSet();
                jd7Var = ey7.d;
                while (i3 < jd7Var.h0) {
                }
                if (!z2) {
                }
                if (zg6Var2 != null) {
                }
                fy7 fy7Var22 = new fy7(hashSet2);
                if (zg6Var2 != null) {
                }
                fy7Var = fy7Var22;
            }
            Context context2 = this.a;
            vf6 vf6VarO2 = lc4.o(zg6Var2, context2);
            if (zg6Var2 == null) {
            }
            j5 = j;
            long jC42 = lc4.c(zg6Var2, xc5Var3, j5);
            long jB32 = lc4.b(zg6Var2, xc5Var3, j5);
            int iB322 = kg5.b(lc4.b(zg6Var2, xc5Var3, j5), lc4.d(xc5Var3));
            long jB222 = lc4.b(zg6Var2, xc5Var3, j5) - lc4.c(zg6Var2, xc5Var3, j5);
            if (xc5Var3 == null) {
            }
            if (zg6Var2 != null) {
            }
            if (l78Var3 != null) {
            }
            if (zg6Var2 == null) {
            }
            if (zg6Var2 != null) {
            }
            int i21222 = i6;
            if (zg6Var2 != null) {
            }
            if (l78Var4 == null) {
            }
            q12 q12Var222 = q12VarD;
            if (l78Var4 == null) {
            }
            if (l78Var4 != null) {
            }
            zh6 zh6Var2222 = (zh6) w30Var2.a;
            long j11222 = zh6Var2222.C;
            long j12222 = zh6Var2222.D;
            fy7 fy7Var3222 = fy7Var;
            long j13222 = zh6Var2222.E;
            Bundle bundle7222 = (Bundle) na6Var.h;
            if (i2 >= w47Var2.o()) {
            }
            sy7 sy7Var222 = new sy7(Y0(i2, jC42, fc5Var, z18), z18, SystemClock.elapsedRealtime(), jD, jB32, iB322, jB222, -9223372036854775807L, jD, jB32);
            mh6 mh6Var222 = sy7.k;
            int i22222 = i4;
            zh6 zh6Var3222 = new zh6(vf6VarO2, 0, sy7Var222, mh6Var222, mh6Var222, 0, cg6Var, i22222, z6, it9.d, w47Var3, 0, wc5Var42, 1.0f, 1.0f, tyVar, 0, lq1.d, q12Var222, i24, z21, z8, 1, 0, i21222, z20, false, wc5Var2, j11222, j12222, j13222, id9.b, bd9.J);
            w30 w30Var3222 = new w30(zh6Var3222, fy7Var3222, jh6Var2, fm3VarJ, bundle7222, py7Var2);
            na6 na6Var3222 = this.m;
            w30Var = this.p;
            y95 y95Var3222 = y95Var;
            long j14222 = y95Var3222.f;
            Integer num2222 = 3;
            Integer num3222 = 0;
            zP = ((zh6) w30Var.a).j.p();
            boolean zP2222 = w47Var3.p();
            if (!zP) {
            }
            Pair pairCreate2222 = Pair.create(num3222, num2222);
            d1(z, na6Var, true, w30Var3222, (Integer) pairCreate2222.first, (Integer) pairCreate2222.second);
            if (this.o) {
            }
        }
        l78Var3 = l78Var2;
        z5 = false;
        if (lc4.y(j10, 4L)) {
            j4 = 4;
            if (lc4.y(j10, 2L)) {
                as0Var.a(1);
            } else {
                as0Var.a(1);
            }
        }
        if (lc4.y(j10, 1024L)) {
        }
        if (lc4.y(j10, 16384L)) {
        }
        if (lc4.y(j10, 8L)) {
        }
        if (lc4.y(j10, 64L)) {
        }
        i2 = iO;
        if (lc4.y(j10, 256L)) {
        }
        Bundle bundle322 = bundle2;
        if (lc4.y(j10, 32L)) {
        }
        if (lc4.y(j10, 16L)) {
        }
        if (lc4.y(j10, 4194304L)) {
        }
        if (lc4.y(j10, 1L)) {
        }
        if (i == 1) {
        }
        as0Var.c(23, 17, 18, 16, 21, 32);
        if ((flags & j4) != 0) {
        }
        if (lc4.y(j10, 4096L)) {
        }
        if (z2) {
        }
        jh6 jh6Var22 = new jh6(as0Var.d());
        charSequence = (CharSequence) na6Var2.g;
        charSequence2 = (CharSequence) na6Var.g;
        if (charSequence == charSequence2) {
        }
        wc5 wc5Var422 = wc5Var3;
        int iS22 = lc4.s(na6Var.a);
        boolean zU22 = lc4.u(na6Var.b);
        if (zg6Var != zg6Var2) {
        }
        Context context22 = this.a;
        vf6 vf6VarO22 = lc4.o(zg6Var2, context22);
        if (zg6Var2 == null) {
        }
        j5 = j;
        long jC422 = lc4.c(zg6Var2, xc5Var3, j5);
        long jB322 = lc4.b(zg6Var2, xc5Var3, j5);
        int iB3222 = kg5.b(lc4.b(zg6Var2, xc5Var3, j5), lc4.d(xc5Var3));
        long jB2222 = lc4.b(zg6Var2, xc5Var3, j5) - lc4.c(zg6Var2, xc5Var3, j5);
        if (xc5Var3 == null) {
        }
        if (zg6Var2 != null) {
        }
        if (l78Var3 != null) {
        }
        if (zg6Var2 == null) {
        }
        if (zg6Var2 != null) {
        }
        int i212222 = i6;
        if (zg6Var2 != null) {
        }
        if (l78Var4 == null) {
        }
        q12 q12Var2222 = q12VarD;
        if (l78Var4 == null) {
        }
        if (l78Var4 != null) {
        }
        zh6 zh6Var22222 = (zh6) w30Var2.a;
        long j112222 = zh6Var22222.C;
        long j122222 = zh6Var22222.D;
        fy7 fy7Var32222 = fy7Var;
        long j132222 = zh6Var22222.E;
        Bundle bundle72222 = (Bundle) na6Var.h;
        if (i2 >= w47Var2.o()) {
        }
        sy7 sy7Var2222 = new sy7(Y0(i2, jC422, fc5Var, z18), z18, SystemClock.elapsedRealtime(), jD, jB322, iB3222, jB2222, -9223372036854775807L, jD, jB322);
        mh6 mh6Var2222 = sy7.k;
        int i222222 = i4;
        zh6 zh6Var32222 = new zh6(vf6VarO22, 0, sy7Var2222, mh6Var2222, mh6Var2222, 0, cg6Var, i222222, z6, it9.d, w47Var3, 0, wc5Var422, 1.0f, 1.0f, tyVar, 0, lq1.d, q12Var2222, i24, z21, z8, 1, 0, i212222, z20, false, wc5Var2, j112222, j122222, j132222, id9.b, bd9.J);
        w30 w30Var32222 = new w30(zh6Var32222, fy7Var32222, jh6Var22, fm3VarJ, bundle72222, py7Var2);
        na6 na6Var32222 = this.m;
        w30Var = this.p;
        y95 y95Var32222 = y95Var;
        long j142222 = y95Var32222.f;
        Integer num22222 = 3;
        Integer num32222 = 0;
        zP = ((zh6) w30Var.a).j.p();
        boolean zP22222 = w47Var3.p();
        if (!zP) {
        }
        Pair pairCreate22222 = Pair.create(num32222, num22222);
        d1(z, na6Var, true, w30Var32222, (Integer) pairCreate22222.first, (Integer) pairCreate22222.second);
        if (this.o) {
        }
    }

    @Override // defpackage.x95
    public final void a() {
        Messenger messenger;
        if (this.k) {
            return;
        }
        this.k = true;
        n85 n85Var = this.j;
        if (n85Var != null) {
            l85 l85Var = (l85) n85Var.Y;
            ka4 ka4Var = l85Var.f;
            if (ka4Var != null && (messenger = l85Var.g) != null) {
                try {
                    ka4Var.h0(7, null, messenger);
                } catch (RemoteException unused) {
                    r55.V("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            l85Var.b.disconnect();
            this.j = null;
        }
        ka4 ka4Var2 = this.i;
        if (ka4Var2 != null) {
            Set set = (Set) ka4Var2.Z;
            ib5 ib5Var = this.e;
            if (set.remove(ib5Var)) {
                try {
                    ((ca5) ka4Var2.Y).b(ib5Var);
                } finally {
                    ib5Var.d(null);
                }
            } else {
                r55.p0("MediaControllerCompat", "the callback has never been registered");
            }
            ib5Var.d.removeCallbacksAndMessages(null);
            this.i = null;
        }
        this.l = false;
        this.d.e();
    }

    @Override // defpackage.x95
    public final void a0() {
        r55.p0("MCImplLegacy", "Session doesn't support unmuting the player");
    }

    public final void a1() {
        this.s = true;
        ka9 ka9Var = new ka9();
        zh6 zh6Var = (zh6) this.p.a;
        w47 w47Var = (w47) zh6Var.j;
        int i = zh6Var.c.a.b;
        w47Var.m(i, ka9Var, 0L);
        fc5 fc5Var = ka9Var.b;
        if (w47Var.r(i) != -1) {
            boolean z = ((zh6) this.p.a).v;
            ka4 ka4Var = this.i;
            if (z) {
                ((MediaController.TransportControls) ka4Var.V().X).play();
            } else {
                ((MediaController.TransportControls) ka4Var.V().X).prepare();
            }
        } else {
            cc5 cc5Var = fc5Var.f;
            String str = fc5Var.a;
            if (cc5Var.a != null) {
                boolean z2 = ((zh6) this.p.a).v;
                ka4 ka4Var2 = this.i;
                if (z2) {
                    cj4 cj4VarV = ka4Var2.V();
                    Uri uri = cc5Var.a;
                    Bundle bundle = cc5Var.c;
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    ((MediaController.TransportControls) cj4VarV.X).playFromUri(uri, bundle);
                } else {
                    cj4 cj4VarV2 = ka4Var2.V();
                    Uri uri2 = cc5Var.a;
                    Bundle bundle2 = cc5Var.c;
                    if (bundle2 == null) {
                        bundle2 = Bundle.EMPTY;
                    }
                    ((MediaController.TransportControls) cj4VarV2.X).prepareFromUri(uri2, bundle2);
                }
            } else {
                String str2 = cc5Var.b;
                w30 w30Var = this.p;
                if (str2 != null) {
                    boolean z3 = ((zh6) w30Var.a).v;
                    ka4 ka4Var3 = this.i;
                    if (z3) {
                        cj4 cj4VarV3 = ka4Var3.V();
                        String str3 = cc5Var.b;
                        Bundle bundle3 = cc5Var.c;
                        if (bundle3 == null) {
                            bundle3 = Bundle.EMPTY;
                        }
                        ((MediaController.TransportControls) cj4VarV3.X).playFromSearch(str3, bundle3);
                    } else {
                        cj4 cj4VarV4 = ka4Var3.V();
                        String str4 = cc5Var.b;
                        Bundle bundle4 = cc5Var.c;
                        if (bundle4 == null) {
                            bundle4 = Bundle.EMPTY;
                        }
                        ((MediaController.TransportControls) cj4VarV4.X).prepareFromSearch(str4, bundle4);
                    }
                } else {
                    boolean z4 = ((zh6) w30Var.a).v;
                    ka4 ka4Var4 = this.i;
                    if (z4) {
                        cj4 cj4VarV5 = ka4Var4.V();
                        Bundle bundle5 = cc5Var.c;
                        if (bundle5 == null) {
                            bundle5 = Bundle.EMPTY;
                        }
                        ((MediaController.TransportControls) cj4VarV5.X).playFromMediaId(str, bundle5);
                    } else {
                        cj4 cj4VarV6 = ka4Var4.V();
                        Bundle bundle6 = cc5Var.c;
                        if (bundle6 == null) {
                            bundle6 = Bundle.EMPTY;
                        }
                        ((MediaController.TransportControls) cj4VarV6.X).prepareFromMediaId(str, bundle6);
                    }
                }
            }
        }
        if (((zh6) this.p.a).c.a.f != 0) {
            ((MediaController.TransportControls) this.i.V().X).seekTo(((zh6) this.p.a).c.a.f);
        }
        if (((jh6) this.p.c).a(20)) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < w47Var.o(); i2++) {
                if (i2 != i && w47Var.r(i2) == -1) {
                    w47Var.m(i2, ka9Var, 0L);
                    arrayList.add(ka9Var.b);
                }
            }
            U0(0, arrayList);
        }
    }

    @Override // defpackage.x95
    public final void b(cg6 cg6Var) {
        if (!cg6Var.equals(d())) {
            zh6 zh6VarE = ((zh6) this.p.a).e(cg6Var);
            w30 w30Var = this.p;
            e1(new w30(zh6VarE, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        }
        this.i.V().N(cg6Var.a);
    }

    @Override // defpackage.x95
    public final long b0() {
        return ((zh6) this.p.a).c.e;
    }

    public final void b1() throws IOException, kc4 {
        xc5 xc5VarCreateFromParcel;
        int i;
        int iU;
        if (this.k || this.l) {
            return;
        }
        this.l = true;
        l78 l78VarT = this.i.T();
        zg6 zg6VarX0 = X0(this.i.U());
        MediaMetadata metadata = ((ca5) this.i.Y).a.getMetadata();
        if (metadata != null) {
            ot otVar = xc5.h0;
            Parcel parcelObtain = Parcel.obtain();
            metadata.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            xc5VarCreateFromParcel = xc5.CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
            xc5VarCreateFromParcel.Y = metadata;
        } else {
            xc5VarCreateFromParcel = null;
        }
        List<MediaSession.QueueItem> queue = ((ca5) this.i.Y).a.getQueue();
        List listW0 = W0(queue != null ? vd5.a(queue) : null);
        CharSequence queueTitle = ((ca5) this.i.Y).a.getQueueTitle();
        oh3 oh3VarA = ((ca5) this.i.Y).e.a();
        int iK = -1;
        if (oh3VarA != null) {
            try {
                i = -1;
                iK = oh3VarA.k();
            } catch (RemoteException | SecurityException e) {
                r55.N("MediaControllerCompat", "Dead object in getRepeatMode.", e);
            }
        } else {
            i = -1;
        }
        oh3 oh3VarA2 = ((ca5) this.i.Y).e.a();
        if (oh3VarA2 != null) {
            try {
                iU = oh3VarA2.U();
            } catch (RemoteException | SecurityException e2) {
                r55.N("MediaControllerCompat", "Dead object in getShuffleMode.", e2);
            }
        } else {
            iU = i;
        }
        Z0(true, new na6(l78VarT, zg6VarX0, xc5VarCreateFromParcel, listW0, queueTitle, iK, iU, ao9.k(((ca5) this.i.Y).a.getExtras())));
    }

    @Override // defpackage.x95
    public final void c() {
        zh6 zh6Var = (zh6) this.p.a;
        if (zh6Var.A != 1) {
            return;
        }
        zh6 zh6VarF = zh6Var.f(zh6Var.j.p() ? 4 : 2, null);
        w30 w30Var = this.p;
        e1(new w30(zh6VarF, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        if (V0(this.p)) {
            a1();
        }
    }

    @Override // defpackage.x95
    public final void c0() {
        ((MediaController.TransportControls) this.i.V().X).skipToNext();
    }

    public final void c1(int i, long j) {
        Integer num;
        Integer num2;
        int i2;
        long j2;
        long j3;
        long j4;
        int i3 = i;
        long j5 = j;
        w02.A(i3 >= 0);
        int iM0 = m0();
        la9 la9Var = ((zh6) this.p.a).j;
        if ((la9Var.p() || i3 < la9Var.o()) && !m()) {
            if (i3 != iM0) {
                long jR = ((w47) ((zh6) this.p.a).j).r(i3);
                if (jR != -1) {
                    ((MediaController.TransportControls) this.i.V().X).skipToQueueItem(jR);
                    num = 2;
                } else {
                    wl1.z("Cannot seek to new media item due to the missing queue Id at media item, mediaItemIndex=", i3, "MCImplLegacy");
                    i3 = iM0;
                    num = null;
                }
            } else {
                i3 = iM0;
                num = null;
            }
            long jK0 = K0();
            if (j5 == -9223372036854775807L) {
                j5 = jK0;
                num2 = null;
            } else {
                ((MediaController.TransportControls) this.i.V().X).seekTo(j5);
                num2 = 1;
            }
            if (num == null) {
                long jB0 = b0();
                long duration = getDuration();
                long jMax = j5 < jK0 ? j5 : Math.max(j5, jB0);
                j2 = jMax;
                i2 = duration == -9223372036854775807L ? 0 : (int) ((100 * jMax) / duration);
                j3 = jMax - j5;
                j4 = duration;
            } else {
                i2 = 0;
                j2 = 0;
                j3 = 0;
                j4 = -9223372036854775807L;
            }
            zh6 zh6VarJ = ((zh6) this.p.a).j(new sy7(Y0(i3, j5, !la9Var.p() ? la9Var.m(i3, new ka9(), 0L).b : null, false), false, SystemClock.elapsedRealtime(), j4, j2, i2, j3, -9223372036854775807L, j4, j2));
            if (zh6VarJ.A != 1) {
                zh6VarJ = zh6VarJ.f(2, null);
            }
            zh6 zh6Var = zh6VarJ;
            w30 w30Var = this.p;
            e1(new w30(zh6Var, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), num2, num);
        }
    }

    @Override // defpackage.x95
    public final cg6 d() {
        return ((zh6) this.p.a).g;
    }

    @Override // defpackage.x95
    public final void d0(int i) {
        int iL = l() - 1;
        if (iL >= G().b) {
            zh6 zh6VarC = ((zh6) this.p.a).c(iL, w0());
            w30 w30Var = this.p;
            e1(new w30(zh6VarC, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        }
        ((ca5) this.i.Y).a.adjustVolume(-1, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v1, types: [mu2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1(boolean z, na6 na6Var, boolean z2, final w30 w30Var, Integer num, Integer num2) {
        final byte b;
        boolean z3;
        final ?? r4;
        fy7 fy7Var = (fy7) w30Var.b;
        fm3 fm3Var = (fm3) w30Var.d;
        na6 na6Var2 = this.m;
        w30 w30Var2 = this.p;
        if (z2) {
            this.m = na6Var;
            this.n = na6Var;
            if (V0(w30Var)) {
                this.s = true;
            }
        }
        this.p = w30Var;
        y95 y95Var = this.b;
        if (z) {
            y95Var.U0();
            if (((fm3) w30Var2.d).equals(fm3Var)) {
                return;
            }
            y95Var.e.post(new fb5(this, w30Var));
            return;
        }
        zh6 zh6Var = (zh6) w30Var2.a;
        la9 la9Var = zh6Var.j;
        zh6 zh6Var2 = (zh6) w30Var.a;
        py7 py7Var = (py7) w30Var.f;
        boolean zEquals = la9Var.equals(zh6Var2.j);
        final byte b2 = 4;
        ?? r9 = this.d;
        if (!zEquals) {
            r9.d(0, new bl4() { // from class: eb5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b3 = b2;
                    w30 w30Var3 = w30Var;
                    lh6 lh6Var = (lh6) obj;
                    switch (b3) {
                        case 0:
                            lh6Var.r(((zh6) w30Var3.a).p);
                            break;
                        case 1:
                            lh6Var.P(((zh6) w30Var3.a).s);
                            break;
                        case 2:
                            zh6 zh6Var3 = (zh6) w30Var3.a;
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 3:
                            lh6Var.O((jh6) w30Var3.c);
                            break;
                        case 4:
                            zh6 zh6Var4 = (zh6) w30Var3.a;
                            lh6Var.H(zh6Var4.j, zh6Var4.k);
                            break;
                        case 5:
                            lh6Var.F(((zh6) w30Var3.a).m);
                            break;
                        case 6:
                            lh6Var.s(((zh6) w30Var3.a).A);
                            break;
                        case 7:
                            lh6Var.n(4, ((zh6) w30Var3.a).v);
                            break;
                        case 8:
                            lh6Var.U(((zh6) w30Var3.a).x);
                            break;
                        case 9:
                            lh6Var.N(((zh6) w30Var3.a).g);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.e(((zh6) w30Var3.a).h);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.u(((zh6) w30Var3.a).i);
                            break;
                        default:
                            lh6Var.i(((zh6) w30Var3.a).q);
                            break;
                    }
                }
            });
        }
        CharSequence charSequence = (CharSequence) na6Var2.g;
        CharSequence charSequence2 = (CharSequence) na6Var.g;
        zg6 zg6Var = (zg6) na6Var.d;
        boolean zEquals2 = TextUtils.equals(charSequence, charSequence2);
        final byte b3 = 5;
        if (!zEquals2) {
            r9.d(15, new bl4() { // from class: eb5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b32 = b3;
                    w30 w30Var3 = w30Var;
                    lh6 lh6Var = (lh6) obj;
                    switch (b32) {
                        case 0:
                            lh6Var.r(((zh6) w30Var3.a).p);
                            break;
                        case 1:
                            lh6Var.P(((zh6) w30Var3.a).s);
                            break;
                        case 2:
                            zh6 zh6Var3 = (zh6) w30Var3.a;
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 3:
                            lh6Var.O((jh6) w30Var3.c);
                            break;
                        case 4:
                            zh6 zh6Var4 = (zh6) w30Var3.a;
                            lh6Var.H(zh6Var4.j, zh6Var4.k);
                            break;
                        case 5:
                            lh6Var.F(((zh6) w30Var3.a).m);
                            break;
                        case 6:
                            lh6Var.s(((zh6) w30Var3.a).A);
                            break;
                        case 7:
                            lh6Var.n(4, ((zh6) w30Var3.a).v);
                            break;
                        case 8:
                            lh6Var.U(((zh6) w30Var3.a).x);
                            break;
                        case 9:
                            lh6Var.N(((zh6) w30Var3.a).g);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.e(((zh6) w30Var3.a).h);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.u(((zh6) w30Var3.a).i);
                            break;
                        default:
                            lh6Var.i(((zh6) w30Var3.a).q);
                            break;
                    }
                }
            });
        }
        byte b4 = 2;
        if (num != null) {
            r9.d(11, new oo1(w30Var2, w30Var, num, b4));
        }
        if (num2 != null) {
            r9.d(1, new tc((Object) w30Var, (Object) num2, (byte) 17));
        }
        zg6 zg6Var2 = (zg6) na6Var2.d;
        ya4 ya4Var = kg5.a;
        boolean z4 = zg6Var2 != null && zg6Var2.X == 7;
        boolean z5 = zg6Var != null && zg6Var.X == 7;
        final byte b5 = 3;
        final byte b6 = 10;
        if (z4 && z5) {
            String str = ao9.a;
            if (zg6Var2.j0 != zg6Var.j0 || !TextUtils.equals(zg6Var2.k0, zg6Var.k0)) {
            }
        } else if (z4 != z5) {
            vf6 vf6VarO = lc4.o(zg6Var, this.a);
            r9.d(10, new eu1(vf6VarO, (byte) 3));
            if (vf6VarO != null) {
                r9.d(10, new eu1(vf6VarO, (byte) 4));
            }
        }
        if (((xc5) na6Var2.e) != ((xc5) na6Var.e)) {
            r9.d(14, new gb5(this));
        }
        if (zh6Var.A != zh6Var2.A) {
            final byte b7 = 6;
            r9.d(4, new bl4() { // from class: eb5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b32 = b7;
                    w30 w30Var3 = w30Var;
                    lh6 lh6Var = (lh6) obj;
                    switch (b32) {
                        case 0:
                            lh6Var.r(((zh6) w30Var3.a).p);
                            break;
                        case 1:
                            lh6Var.P(((zh6) w30Var3.a).s);
                            break;
                        case 2:
                            zh6 zh6Var3 = (zh6) w30Var3.a;
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 3:
                            lh6Var.O((jh6) w30Var3.c);
                            break;
                        case 4:
                            zh6 zh6Var4 = (zh6) w30Var3.a;
                            lh6Var.H(zh6Var4.j, zh6Var4.k);
                            break;
                        case 5:
                            lh6Var.F(((zh6) w30Var3.a).m);
                            break;
                        case 6:
                            lh6Var.s(((zh6) w30Var3.a).A);
                            break;
                        case 7:
                            lh6Var.n(4, ((zh6) w30Var3.a).v);
                            break;
                        case 8:
                            lh6Var.U(((zh6) w30Var3.a).x);
                            break;
                        case 9:
                            lh6Var.N(((zh6) w30Var3.a).g);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.e(((zh6) w30Var3.a).h);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.u(((zh6) w30Var3.a).i);
                            break;
                        default:
                            lh6Var.i(((zh6) w30Var3.a).q);
                            break;
                    }
                }
            });
        }
        if (zh6Var.v != zh6Var2.v) {
            b = 7;
            r9.d(5, new bl4() { // from class: eb5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b32 = b;
                    w30 w30Var3 = w30Var;
                    lh6 lh6Var = (lh6) obj;
                    switch (b32) {
                        case 0:
                            lh6Var.r(((zh6) w30Var3.a).p);
                            break;
                        case 1:
                            lh6Var.P(((zh6) w30Var3.a).s);
                            break;
                        case 2:
                            zh6 zh6Var3 = (zh6) w30Var3.a;
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 3:
                            lh6Var.O((jh6) w30Var3.c);
                            break;
                        case 4:
                            zh6 zh6Var4 = (zh6) w30Var3.a;
                            lh6Var.H(zh6Var4.j, zh6Var4.k);
                            break;
                        case 5:
                            lh6Var.F(((zh6) w30Var3.a).m);
                            break;
                        case 6:
                            lh6Var.s(((zh6) w30Var3.a).A);
                            break;
                        case 7:
                            lh6Var.n(4, ((zh6) w30Var3.a).v);
                            break;
                        case 8:
                            lh6Var.U(((zh6) w30Var3.a).x);
                            break;
                        case 9:
                            lh6Var.N(((zh6) w30Var3.a).g);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.e(((zh6) w30Var3.a).h);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.u(((zh6) w30Var3.a).i);
                            break;
                        default:
                            lh6Var.i(((zh6) w30Var3.a).q);
                            break;
                    }
                }
            });
        } else {
            b = 7;
        }
        final byte b8 = 8;
        if (zh6Var.x != zh6Var2.x) {
            r9.d(b, new bl4() { // from class: eb5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b32 = b8;
                    w30 w30Var3 = w30Var;
                    lh6 lh6Var = (lh6) obj;
                    switch (b32) {
                        case 0:
                            lh6Var.r(((zh6) w30Var3.a).p);
                            break;
                        case 1:
                            lh6Var.P(((zh6) w30Var3.a).s);
                            break;
                        case 2:
                            zh6 zh6Var3 = (zh6) w30Var3.a;
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 3:
                            lh6Var.O((jh6) w30Var3.c);
                            break;
                        case 4:
                            zh6 zh6Var4 = (zh6) w30Var3.a;
                            lh6Var.H(zh6Var4.j, zh6Var4.k);
                            break;
                        case 5:
                            lh6Var.F(((zh6) w30Var3.a).m);
                            break;
                        case 6:
                            lh6Var.s(((zh6) w30Var3.a).A);
                            break;
                        case 7:
                            lh6Var.n(4, ((zh6) w30Var3.a).v);
                            break;
                        case 8:
                            lh6Var.U(((zh6) w30Var3.a).x);
                            break;
                        case 9:
                            lh6Var.N(((zh6) w30Var3.a).g);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.e(((zh6) w30Var3.a).h);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.u(((zh6) w30Var3.a).i);
                            break;
                        default:
                            lh6Var.i(((zh6) w30Var3.a).q);
                            break;
                    }
                }
            });
        }
        final byte b9 = 9;
        final byte b10 = 12;
        if (!zh6Var.g.equals(zh6Var2.g)) {
            r9.d(12, new bl4() { // from class: eb5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b32 = b9;
                    w30 w30Var3 = w30Var;
                    lh6 lh6Var = (lh6) obj;
                    switch (b32) {
                        case 0:
                            lh6Var.r(((zh6) w30Var3.a).p);
                            break;
                        case 1:
                            lh6Var.P(((zh6) w30Var3.a).s);
                            break;
                        case 2:
                            zh6 zh6Var3 = (zh6) w30Var3.a;
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 3:
                            lh6Var.O((jh6) w30Var3.c);
                            break;
                        case 4:
                            zh6 zh6Var4 = (zh6) w30Var3.a;
                            lh6Var.H(zh6Var4.j, zh6Var4.k);
                            break;
                        case 5:
                            lh6Var.F(((zh6) w30Var3.a).m);
                            break;
                        case 6:
                            lh6Var.s(((zh6) w30Var3.a).A);
                            break;
                        case 7:
                            lh6Var.n(4, ((zh6) w30Var3.a).v);
                            break;
                        case 8:
                            lh6Var.U(((zh6) w30Var3.a).x);
                            break;
                        case 9:
                            lh6Var.N(((zh6) w30Var3.a).g);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.e(((zh6) w30Var3.a).h);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.u(((zh6) w30Var3.a).i);
                            break;
                        default:
                            lh6Var.i(((zh6) w30Var3.a).q);
                            break;
                    }
                }
            });
        }
        if (zh6Var.h != zh6Var2.h) {
            r9.d(8, new bl4() { // from class: eb5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b32 = b6;
                    w30 w30Var3 = w30Var;
                    lh6 lh6Var = (lh6) obj;
                    switch (b32) {
                        case 0:
                            lh6Var.r(((zh6) w30Var3.a).p);
                            break;
                        case 1:
                            lh6Var.P(((zh6) w30Var3.a).s);
                            break;
                        case 2:
                            zh6 zh6Var3 = (zh6) w30Var3.a;
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 3:
                            lh6Var.O((jh6) w30Var3.c);
                            break;
                        case 4:
                            zh6 zh6Var4 = (zh6) w30Var3.a;
                            lh6Var.H(zh6Var4.j, zh6Var4.k);
                            break;
                        case 5:
                            lh6Var.F(((zh6) w30Var3.a).m);
                            break;
                        case 6:
                            lh6Var.s(((zh6) w30Var3.a).A);
                            break;
                        case 7:
                            lh6Var.n(4, ((zh6) w30Var3.a).v);
                            break;
                        case 8:
                            lh6Var.U(((zh6) w30Var3.a).x);
                            break;
                        case 9:
                            lh6Var.N(((zh6) w30Var3.a).g);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.e(((zh6) w30Var3.a).h);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.u(((zh6) w30Var3.a).i);
                            break;
                        default:
                            lh6Var.i(((zh6) w30Var3.a).q);
                            break;
                    }
                }
            });
        }
        if (zh6Var.i != zh6Var2.i) {
            final byte b11 = 11;
            r9.d(9, new bl4() { // from class: eb5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b32 = b11;
                    w30 w30Var3 = w30Var;
                    lh6 lh6Var = (lh6) obj;
                    switch (b32) {
                        case 0:
                            lh6Var.r(((zh6) w30Var3.a).p);
                            break;
                        case 1:
                            lh6Var.P(((zh6) w30Var3.a).s);
                            break;
                        case 2:
                            zh6 zh6Var3 = (zh6) w30Var3.a;
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 3:
                            lh6Var.O((jh6) w30Var3.c);
                            break;
                        case 4:
                            zh6 zh6Var4 = (zh6) w30Var3.a;
                            lh6Var.H(zh6Var4.j, zh6Var4.k);
                            break;
                        case 5:
                            lh6Var.F(((zh6) w30Var3.a).m);
                            break;
                        case 6:
                            lh6Var.s(((zh6) w30Var3.a).A);
                            break;
                        case 7:
                            lh6Var.n(4, ((zh6) w30Var3.a).v);
                            break;
                        case 8:
                            lh6Var.U(((zh6) w30Var3.a).x);
                            break;
                        case 9:
                            lh6Var.N(((zh6) w30Var3.a).g);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.e(((zh6) w30Var3.a).h);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.u(((zh6) w30Var3.a).i);
                            break;
                        default:
                            lh6Var.i(((zh6) w30Var3.a).q);
                            break;
                    }
                }
            });
        }
        if (!zh6Var.q.equals(zh6Var2.q)) {
            r9.d(20, new bl4() { // from class: eb5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b32 = b10;
                    w30 w30Var3 = w30Var;
                    lh6 lh6Var = (lh6) obj;
                    switch (b32) {
                        case 0:
                            lh6Var.r(((zh6) w30Var3.a).p);
                            break;
                        case 1:
                            lh6Var.P(((zh6) w30Var3.a).s);
                            break;
                        case 2:
                            zh6 zh6Var3 = (zh6) w30Var3.a;
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 3:
                            lh6Var.O((jh6) w30Var3.c);
                            break;
                        case 4:
                            zh6 zh6Var4 = (zh6) w30Var3.a;
                            lh6Var.H(zh6Var4.j, zh6Var4.k);
                            break;
                        case 5:
                            lh6Var.F(((zh6) w30Var3.a).m);
                            break;
                        case 6:
                            lh6Var.s(((zh6) w30Var3.a).A);
                            break;
                        case 7:
                            lh6Var.n(4, ((zh6) w30Var3.a).v);
                            break;
                        case 8:
                            lh6Var.U(((zh6) w30Var3.a).x);
                            break;
                        case 9:
                            lh6Var.N(((zh6) w30Var3.a).g);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.e(((zh6) w30Var3.a).h);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.u(((zh6) w30Var3.a).i);
                            break;
                        default:
                            lh6Var.i(((zh6) w30Var3.a).q);
                            break;
                    }
                }
            });
        }
        if (zh6Var.p != zh6Var2.p) {
            z3 = false;
            final ?? r1 = 0 == true ? 1 : 0;
            r9.d(21, new bl4() { // from class: eb5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b32 = r1;
                    w30 w30Var3 = w30Var;
                    lh6 lh6Var = (lh6) obj;
                    switch (b32) {
                        case 0:
                            lh6Var.r(((zh6) w30Var3.a).p);
                            break;
                        case 1:
                            lh6Var.P(((zh6) w30Var3.a).s);
                            break;
                        case 2:
                            zh6 zh6Var3 = (zh6) w30Var3.a;
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 3:
                            lh6Var.O((jh6) w30Var3.c);
                            break;
                        case 4:
                            zh6 zh6Var4 = (zh6) w30Var3.a;
                            lh6Var.H(zh6Var4.j, zh6Var4.k);
                            break;
                        case 5:
                            lh6Var.F(((zh6) w30Var3.a).m);
                            break;
                        case 6:
                            lh6Var.s(((zh6) w30Var3.a).A);
                            break;
                        case 7:
                            lh6Var.n(4, ((zh6) w30Var3.a).v);
                            break;
                        case 8:
                            lh6Var.U(((zh6) w30Var3.a).x);
                            break;
                        case 9:
                            lh6Var.N(((zh6) w30Var3.a).g);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.e(((zh6) w30Var3.a).h);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.u(((zh6) w30Var3.a).i);
                            break;
                        default:
                            lh6Var.i(((zh6) w30Var3.a).q);
                            break;
                    }
                }
            });
        } else {
            z3 = false;
        }
        if (zh6Var.s.equals(zh6Var2.s)) {
            r4 = 1;
        } else {
            r4 = 1;
            r9.d(29, new bl4() { // from class: eb5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b32 = r4;
                    w30 w30Var3 = w30Var;
                    lh6 lh6Var = (lh6) obj;
                    switch (b32) {
                        case 0:
                            lh6Var.r(((zh6) w30Var3.a).p);
                            break;
                        case 1:
                            lh6Var.P(((zh6) w30Var3.a).s);
                            break;
                        case 2:
                            zh6 zh6Var3 = (zh6) w30Var3.a;
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 3:
                            lh6Var.O((jh6) w30Var3.c);
                            break;
                        case 4:
                            zh6 zh6Var4 = (zh6) w30Var3.a;
                            lh6Var.H(zh6Var4.j, zh6Var4.k);
                            break;
                        case 5:
                            lh6Var.F(((zh6) w30Var3.a).m);
                            break;
                        case 6:
                            lh6Var.s(((zh6) w30Var3.a).A);
                            break;
                        case 7:
                            lh6Var.n(4, ((zh6) w30Var3.a).v);
                            break;
                        case 8:
                            lh6Var.U(((zh6) w30Var3.a).x);
                            break;
                        case 9:
                            lh6Var.N(((zh6) w30Var3.a).g);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.e(((zh6) w30Var3.a).h);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.u(((zh6) w30Var3.a).i);
                            break;
                        default:
                            lh6Var.i(((zh6) w30Var3.a).q);
                            break;
                    }
                }
            });
        }
        if (zh6Var.t != zh6Var2.t || zh6Var.u != zh6Var2.u) {
            final byte b12 = 2;
            r9.d(30, new bl4() { // from class: eb5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b32 = b12;
                    w30 w30Var3 = w30Var;
                    lh6 lh6Var = (lh6) obj;
                    switch (b32) {
                        case 0:
                            lh6Var.r(((zh6) w30Var3.a).p);
                            break;
                        case 1:
                            lh6Var.P(((zh6) w30Var3.a).s);
                            break;
                        case 2:
                            zh6 zh6Var3 = (zh6) w30Var3.a;
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 3:
                            lh6Var.O((jh6) w30Var3.c);
                            break;
                        case 4:
                            zh6 zh6Var4 = (zh6) w30Var3.a;
                            lh6Var.H(zh6Var4.j, zh6Var4.k);
                            break;
                        case 5:
                            lh6Var.F(((zh6) w30Var3.a).m);
                            break;
                        case 6:
                            lh6Var.s(((zh6) w30Var3.a).A);
                            break;
                        case 7:
                            lh6Var.n(4, ((zh6) w30Var3.a).v);
                            break;
                        case 8:
                            lh6Var.U(((zh6) w30Var3.a).x);
                            break;
                        case 9:
                            lh6Var.N(((zh6) w30Var3.a).g);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.e(((zh6) w30Var3.a).h);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.u(((zh6) w30Var3.a).i);
                            break;
                        default:
                            lh6Var.i(((zh6) w30Var3.a).q);
                            break;
                    }
                }
            });
        }
        if (!((jh6) w30Var2.c).equals((jh6) w30Var.c)) {
            r9.d(13, new bl4() { // from class: eb5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b32 = b5;
                    w30 w30Var3 = w30Var;
                    lh6 lh6Var = (lh6) obj;
                    switch (b32) {
                        case 0:
                            lh6Var.r(((zh6) w30Var3.a).p);
                            break;
                        case 1:
                            lh6Var.P(((zh6) w30Var3.a).s);
                            break;
                        case 2:
                            zh6 zh6Var3 = (zh6) w30Var3.a;
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 3:
                            lh6Var.O((jh6) w30Var3.c);
                            break;
                        case 4:
                            zh6 zh6Var4 = (zh6) w30Var3.a;
                            lh6Var.H(zh6Var4.j, zh6Var4.k);
                            break;
                        case 5:
                            lh6Var.F(((zh6) w30Var3.a).m);
                            break;
                        case 6:
                            lh6Var.s(((zh6) w30Var3.a).A);
                            break;
                        case 7:
                            lh6Var.n(4, ((zh6) w30Var3.a).v);
                            break;
                        case 8:
                            lh6Var.U(((zh6) w30Var3.a).x);
                            break;
                        case 9:
                            lh6Var.N(((zh6) w30Var3.a).g);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.e(((zh6) w30Var3.a).h);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.u(((zh6) w30Var3.a).i);
                            break;
                        default:
                            lh6Var.i(((zh6) w30Var3.a).q);
                            break;
                    }
                }
            });
        }
        if (!((fy7) w30Var2.b).equals(fy7Var)) {
            y95Var.getClass();
            w02.L(Looper.myLooper() == y95Var.e.getLooper() ? r4 : z3);
            y95Var.d.h();
        }
        if (!((fm3) w30Var2.d).equals(fm3Var)) {
            y95Var.getClass();
            w02.L(Looper.myLooper() == y95Var.e.getLooper() ? r4 : z3);
            w95 w95Var = y95Var.d;
            w95Var.getClass();
            w95.t();
            w95Var.q();
        }
        if (py7Var != null) {
            y95Var.getClass();
            if (Looper.myLooper() == y95Var.e.getLooper()) {
                z3 = r4;
            }
            w02.L(z3);
            y95Var.d.getClass();
        }
        r9.b();
    }

    @Override // defpackage.x95
    public final void e() {
        V(false);
    }

    @Override // defpackage.x95
    public final id9 e0() {
        return id9.b;
    }

    public final void e1(w30 w30Var, Integer num, Integer num2) {
        d1(false, this.m, false, w30Var, num, num2);
    }

    @Override // defpackage.x95
    public final void f(float f) {
        r55.p0("MCImplLegacy", "Session doesn't support setting player volume");
    }

    @Override // defpackage.x95
    public final boolean f0() {
        return this.l;
    }

    @Override // defpackage.x95
    public final void g(float f) {
        if (f != d().a) {
            zh6 zh6VarE = ((zh6) this.p.a).e(new cg6(f));
            w30 w30Var = this.p;
            e1(new w30(zh6VarE, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        }
        this.i.V().N(f);
    }

    @Override // defpackage.x95
    public final wc5 g0() {
        return ((zh6) this.p.a).m;
    }

    @Override // defpackage.x95
    public final long getDuration() {
        return ((zh6) this.p.a).c.d;
    }

    @Override // defpackage.x95
    public final boolean h() {
        return false;
    }

    @Override // defpackage.x95
    public final boolean h0() {
        return ((zh6) this.p.a).x;
    }

    @Override // defpackage.x95
    public final int i() {
        return ((zh6) this.p.a).A;
    }

    @Override // defpackage.x95
    public final lq1 i0() {
        r55.p0("MCImplLegacy", "Session doesn't support getting Cue");
        return lq1.d;
    }

    @Override // defpackage.x95
    public final void j() {
        V(true);
    }

    @Override // defpackage.x95
    public final void j0(ty tyVar, boolean z) {
        r55.p0("MCImplLegacy", "Legacy session doesn't support setting audio attributes remotely");
    }

    @Override // defpackage.x95
    public final int k() {
        return ((zh6) this.p.a).h;
    }

    @Override // defpackage.x95
    public final void k0(wc5 wc5Var) {
        r55.p0("MCImplLegacy", "Session doesn't support setting playlist metadata");
    }

    @Override // defpackage.x95
    public final int l() {
        zh6 zh6Var = (zh6) this.p.a;
        if (zh6Var.s.a == 1) {
            return zh6Var.t;
        }
        ka4 ka4Var = this.i;
        if (ka4Var == null) {
            return 0;
        }
        l78 l78VarT = ka4Var.T();
        qm3 qm3Var = lc4.a;
        if (l78VarT == null) {
            return 0;
        }
        return l78VarT.e;
    }

    @Override // defpackage.x95
    public final int l0() {
        return -1;
    }

    @Override // defpackage.x95
    public final boolean m() {
        return ((zh6) this.p.a).c.b;
    }

    @Override // defpackage.x95
    public final int m0() {
        return ((zh6) this.p.a).c.a.b;
    }

    @Override // defpackage.x95
    public final long n() {
        return -9223372036854775807L;
    }

    @Override // defpackage.x95
    public final void n0(int i) {
        if (i != k()) {
            zh6 zh6VarI = ((zh6) this.p.a).i(i);
            w30 w30Var = this.p;
            e1(new w30(zh6VarI, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        }
        cj4 cj4VarV = this.i.V();
        int iP = lc4.p(i);
        Bundle bundle = new Bundle();
        bundle.putInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE", iP);
        cj4VarV.L("android.support.v4.media.session.action.SET_REPEAT_MODE", bundle);
    }

    @Override // defpackage.x95
    public final long o() {
        return ((zh6) this.p.a).c.g;
    }

    @Override // defpackage.x95
    public final void o0(boolean z) {
        F(1, z);
    }

    @Override // defpackage.x95
    public final void p(int i, long j) {
        c1(i, j);
    }

    @Override // defpackage.x95
    public final void p0(lh6 lh6Var) {
        this.d.f(lh6Var);
    }

    @Override // defpackage.x95
    public final jh6 q() {
        return (jh6) this.p.c;
    }

    @Override // defpackage.x95
    public final void q0(fc5 fc5Var) {
        r(fc5Var, -9223372036854775807L);
    }

    @Override // defpackage.x95
    public final void r(fc5 fc5Var, long j) {
        T(fm3.n(fc5Var), 0, j);
    }

    @Override // defpackage.x95
    public final void r0(int i, int i2) {
        s0(i, i + 1, i2);
    }

    @Override // defpackage.x95
    public final boolean s() {
        return ((zh6) this.p.a).v;
    }

    @Override // defpackage.x95
    public final void s0(int i, int i2, int i3) {
        w02.A(i >= 0 && i <= i2 && i3 >= 0);
        w47 w47Var = (w47) ((zh6) this.p.a).j;
        int iO = w47Var.o();
        int iMin = Math.min(i2, iO);
        int i4 = iMin - i;
        int i5 = iO - i4;
        int i6 = i5 - 1;
        int iMin2 = Math.min(i3, i5);
        if (i >= iO || i == iMin || i == iMin2) {
            return;
        }
        int iM0 = m0();
        if (iM0 >= i) {
            iM0 = iM0 < iMin ? -1 : iM0 - i4;
        }
        if (iM0 == -1) {
            iM0 = ao9.h(i, 0, i6);
            r55.p0("MCImplLegacy", "Currently playing item will be removed and added back to mimic move. Assumes item at " + iM0 + " would be the new current item");
        }
        if (iM0 >= iMin2) {
            iM0 += i4;
        }
        ArrayList arrayList = new ArrayList(w47Var.e);
        ao9.K(arrayList, i, iMin, iMin2);
        zh6 zh6VarM = ((zh6) this.p.a).m(new w47(fm3.k(arrayList), w47Var.f), iM0);
        w30 w30Var = this.p;
        e1(new w30(zh6VarM, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        if (this.s) {
            ArrayList arrayList2 = new ArrayList();
            for (int i7 = 0; i7 < i4; i7++) {
                arrayList2.add((vd5) ((List) this.m.f).get(i));
                this.i.g0(((vd5) ((List) this.m.f).get(i)).X);
            }
            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                this.i.Q(((vd5) arrayList2.get(i8)).X, i8 + iMin2);
            }
        }
    }

    @Override // defpackage.x95
    public final void stop() {
        zh6 zh6Var = (zh6) this.p.a;
        if (zh6Var.A == 1) {
            return;
        }
        sy7 sy7Var = zh6Var.c;
        mh6 mh6Var = sy7Var.a;
        boolean z = sy7Var.b;
        long j = sy7Var.d;
        long j2 = mh6Var.f;
        zh6 zh6VarJ = zh6Var.j(new sy7(mh6Var, z, SystemClock.elapsedRealtime(), j, j2, kg5.b(j2, j), 0L, -9223372036854775807L, j, j2));
        zh6 zh6Var2 = (zh6) this.p.a;
        if (zh6Var2.A != 1) {
            zh6VarJ = zh6VarJ.f(1, zh6Var2.a);
        }
        zh6 zh6Var3 = zh6VarJ;
        w30 w30Var = this.p;
        e1(new w30(zh6Var3, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        this.s = false;
        ((MediaController.TransportControls) this.i.V().X).stop();
    }

    @Override // defpackage.x95
    public final void t() {
        Q(0, Integer.MAX_VALUE);
    }

    @Override // defpackage.x95
    public final int t0() {
        return 0;
    }

    @Override // defpackage.x95
    public final void u(boolean z) {
        if (z != B0()) {
            zh6 zh6VarK = ((zh6) this.p.a).k(z);
            w30 w30Var = this.p;
            e1(new w30(zh6VarK, (fy7) w30Var.b, (jh6) w30Var.c, (fm3) w30Var.d, (Bundle) w30Var.e, (py7) null), null, null);
        }
        cj4 cj4VarV = this.i.V();
        qm3 qm3Var = lc4.a;
        Bundle bundle = new Bundle();
        bundle.putInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE", z ? 1 : 0);
        cj4VarV.L("android.support.v4.media.session.action.SET_SHUFFLE_MODE", bundle);
    }

    @Override // defpackage.x95
    public final void u0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    @Override // defpackage.x95
    public final int v() {
        return ((zh6) this.p.a).c.f;
    }

    @Override // defpackage.x95
    public final la9 v0() {
        return ((zh6) this.p.a).j;
    }

    @Override // defpackage.x95
    public final long w() {
        return ((zh6) this.p.a).E;
    }

    @Override // defpackage.x95
    public final boolean w0() {
        zh6 zh6Var = (zh6) this.p.a;
        if (zh6Var.s.a == 1) {
            return zh6Var.u;
        }
        ka4 ka4Var = this.i;
        if (ka4Var == null) {
            return false;
        }
        l78 l78VarT = ka4Var.T();
        qm3 qm3Var = lc4.a;
        return l78VarT != null && l78VarT.e == 0;
    }

    @Override // defpackage.x95
    public final void x(lh6 lh6Var) {
        this.d.a(lh6Var);
    }

    @Override // defpackage.x95
    public final void x0(int i, fc5 fc5Var) {
        M(i, i + 1, fm3.n(fc5Var));
    }

    @Override // defpackage.x95
    public final long y() {
        return getDuration();
    }

    @Override // defpackage.x95
    public final void y0() {
        r55.p0("MCImplLegacy", "Session doesn't support muting the player");
    }

    @Override // defpackage.x95
    public final int z() {
        return m0();
    }

    @Override // defpackage.x95
    public final void z0(fc5 fc5Var) {
        q0(fc5Var);
    }

    @Override // defpackage.x95
    public final void N(bd9 bd9Var) {
    }
}
