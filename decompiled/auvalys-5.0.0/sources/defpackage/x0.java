package defpackage;

import android.content.Context;
import android.os.Trace;
import android.view.ActionMode;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x0 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ x0(iz1 iz1Var, hz1 hz1Var) {
        this.X = (byte) 22;
        this.Y = iz1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x029e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02a2, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x026d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        byte b = this.X;
        byte b2 = 10;
        int i = 0;
        ek1 ek1Var = null;
        Object obj = this.Y;
        switch (b) {
            case 0:
                ((y0) obj).b();
                return;
            case 1:
                zg zgVar = (zg) obj;
                rg rgVar = zgVar.h0;
                if (!rgVar.isAttachedToWindow()) {
                    zgVar.K0 = false;
                    return;
                }
                Trace.beginSection("Compose:semantics:measureAndLayout");
                try {
                    rgVar.r(true);
                    Trace.endSection();
                    Trace.beginSection("Compose:semantics:checkForSemanticsChanges");
                    try {
                        zgVar.h();
                        Trace.endSection();
                        zgVar.K0 = false;
                        return;
                    } finally {
                    }
                } finally {
                }
            case 2:
                gh ghVar = (gh) obj;
                boolean zD = ghVar.d();
                rg rgVar2 = ghVar.X;
                if (zD) {
                    if (!rgVar2.isAttachedToWindow()) {
                        ghVar.p0 = false;
                        return;
                    }
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        rgVar2.r(true);
                        yp5 yp5Var = ghVar.n0;
                        int[] iArr = yp5Var.b;
                        long[] jArr = yp5Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j2 = jArr[i2];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                                    for (int i4 = i; i4 < i3; i4++) {
                                        if ((255 & j2) < 128) {
                                            int i5 = iArr[(i2 << 3) + i4];
                                            if (ghVar.c().a(i5)) {
                                                j = j2;
                                            } else {
                                                j = j2;
                                                ghVar.h0.add(new wi1(i5, ghVar.m0, xi1.Y, null));
                                                ghVar.k0.b(dj9.a);
                                            }
                                        }
                                        j2 = j >> 8;
                                    }
                                    if (i3 == 8) {
                                        if (i2 != length) {
                                            i2++;
                                            i = 0;
                                        }
                                    }
                                }
                            }
                        }
                        Trace.beginSection("ContentCapture:sendAppearEvents");
                        ghVar.f(rgVar2.getSemanticsOwner().a(), ghVar.o0);
                        Trace.endSection();
                        ghVar.b(ghVar.c());
                        ghVar.k();
                        ghVar.p0 = false;
                        return;
                    } finally {
                    }
                }
                return;
            case 3:
                ActionMode actionMode = ((ml) obj).h;
                if (actionMode != null) {
                    actionMode.finish();
                    return;
                }
                return;
            case 4:
                iy iyVar = (iy) obj;
                synchronized (iyVar.a) {
                    try {
                        if (iyVar.m) {
                            return;
                        }
                        long j3 = iyVar.l - 1;
                        iyVar.l = j3;
                        if (j3 > 0) {
                            return;
                        }
                        if (j3 >= 0) {
                            iyVar.a();
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (iyVar.a) {
                            iyVar.n = illegalStateException;
                        }
                        return;
                    } finally {
                    }
                }
            case 5:
                vy vyVar = (vy) obj;
                if (vyVar.c.X) {
                    vyVar.a.a.y1(3, false);
                    return;
                }
                return;
            case 6:
                ((ao) obj).n();
                return;
            case 7:
                r55.B(((f00) obj).a, null);
                return;
            case 8:
                mu2 mu2Var = (mu2) obj;
                mu2Var.getClass();
                if (Thread.currentThread() == ((Thread) mu2Var.d)) {
                    mu2Var.g(-1, new qi0(b2));
                    return;
                }
                return;
            case 9:
                r55.B(((kl0) obj).f, null);
                return;
            case DictionaryEntry.BASE_FORM /* 10 */:
                yd5.K(new j9((pm0) obj, ek1Var, (byte) 4));
                return;
            case DictionaryEntry.READING /* 11 */:
                bq0 bq0Var = (bq0) obj;
                bq0Var.g.j(null);
                r55.B(bq0Var.b, null);
                return;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                r55.B((fw6) obj, null);
                return;
            case 13:
                qd1 qd1Var = (qd1) obj;
                Runnable runnable = qd1Var.Y;
                if (runnable != null) {
                    runnable.run();
                    qd1Var.Y = null;
                    return;
                }
                return;
            case 14:
                j22.h((j22) obj);
                return;
            case 15:
                ku1 ku1Var = (ku1) obj;
                ku1Var.a0(ku1Var.V(), 1028, new gu1((byte) 6));
                ku1Var.j0.e();
                return;
            case 16:
                uu1 uu1Var = (uu1) obj;
                if (uu1Var.c0 >= 300000) {
                    ((c95) uu1Var.p.X).W1 = true;
                    uu1Var.c0 = 0L;
                    return;
                }
                return;
            case 17:
                mv1 mv1Var = (mv1) obj;
                if (mv1Var.Z) {
                    return;
                }
                ba2 ba2Var = mv1Var.Y;
                if (ba2Var != null) {
                    ba2Var.c(mv1Var.X);
                }
                mv1Var.h0.n.remove(mv1Var);
                mv1Var.Z = true;
                return;
            case 18:
                ((jv1) obj).c(null);
                return;
            case 19:
                ((it8) obj).close();
                return;
            case 20:
                yx1 yx1Var = (yx1) obj;
                yx1Var.m0 = true;
                yx1Var.d();
                return;
            case 21:
                ((ty1) obj).i();
                return;
            case 22:
                ((iz1) obj).h.q();
                return;
            case 23:
                ((dr9) obj).u();
                return;
            case 24:
                ((lz1) obj).h.e();
                return;
            case 25:
                pa2 pa2Var = (pa2) obj;
                pa2Var.i0 = true;
                pa2Var.d();
                return;
            case 26:
                ra2 ra2Var = (ra2) ((r81) obj).h0;
                if (ra2Var != null) {
                    Iterator it = ra2Var.values().iterator();
                    while (it.hasNext()) {
                        ((at8) it.next()).b();
                    }
                    return;
                }
                return;
            case 27:
                el2 el2Var = (el2) obj;
                o80 o80Var = el2Var.C;
                Context context = el2Var.e;
                String str = ao9.a;
                int iGenerateAudioSessionId = oz.l0(context).generateAudioSessionId();
                if (iGenerateAudioSessionId == -1) {
                    iGenerateAudioSessionId = 0;
                }
                if (((Integer) o80Var.c()).intValue() != iGenerateAudioSessionId) {
                    Integer numValueOf = Integer.valueOf(iGenerateAudioSessionId);
                    o80Var.f = numValueOf;
                    n80 n80Var = new n80(o80Var, numValueOf, (byte) 0);
                    dx8 dx8Var = (dx8) o80Var.c;
                    if (dx8Var.a.getLooper().getThread().isAlive()) {
                        dx8Var.f(n80Var);
                    }
                    el2Var.o1(1, 10, Integer.valueOf(iGenerateAudioSessionId));
                    el2Var.o1(2, 10, Integer.valueOf(iGenerateAudioSessionId));
                    return;
                }
                return;
            case 28:
                ku1 ku1Var2 = ((ol2) obj).B0;
                ku1Var2.a0(ku1Var2.V(), 1034, new k91((byte) 18));
                return;
            default:
                ni6 ni6Var = (ni6) obj;
                try {
                    synchronized (ni6Var) {
                    }
                    try {
                        ni6Var.a.a(ni6Var.c, ni6Var.d);
                        return;
                    } finally {
                        ni6Var.a(true);
                    }
                } catch (hk2 e) {
                    r55.N("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    throw new RuntimeException(e);
                }
        }
    }

    public /* synthetic */ x0(ol2 ol2Var, int i) {
        this.X = (byte) 28;
        this.Y = ol2Var;
    }

    public /* synthetic */ x0(ol2 ol2Var, ni6 ni6Var) {
        this.X = (byte) 29;
        this.Y = ni6Var;
    }

    public /* synthetic */ x0(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
