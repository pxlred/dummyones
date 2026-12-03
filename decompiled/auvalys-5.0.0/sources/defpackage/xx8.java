package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.HandlerThread;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xx8 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ xx8(ws0 ws0Var, long j) {
        this.X = (byte) 8;
        this.Y = ws0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Boolean] */
    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        View viewFindFocus;
        byte b = this.X;
        byte b2 = 1;
        ek1 ek1Var = null;
        int i = 0;
        Object obj = this.Y;
        switch (b) {
            case 0:
                ((yx8) obj).b();
                break;
            case 1:
                s69 s69Var = (s69) obj;
                eq eqVar = s69Var.b;
                s69Var.n = null;
                dr5 dr5Var = s69Var.m;
                View view = s69Var.a;
                if (!view.isFocused() && (viewFindFocus = view.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
                    dr5Var.g();
                    break;
                } else {
                    Object[] objArr = dr5Var.X;
                    int i2 = dr5Var.Z;
                    ?? ValueOf = null;
                    int i3 = 0;
                    while (i3 < i2) {
                        r69 r69Var = (r69) objArr[i3];
                        int iOrdinal = r69Var.ordinal();
                        if (iOrdinal == 0) {
                            ek1Var = Boolean.TRUE;
                        } else if (iOrdinal == 1) {
                            ek1Var = Boolean.FALSE;
                        } else if (iOrdinal != 2 && iOrdinal != 3) {
                            k91.d();
                            break;
                        } else {
                            if (!tt3.o0(ek1Var, Boolean.FALSE)) {
                                ValueOf = Boolean.valueOf(r69Var == r69.Z);
                            }
                            i3++;
                            ek1Var = ek1Var;
                        }
                        ValueOf = ek1Var;
                        i3++;
                        ek1Var = ek1Var;
                    }
                    dr5Var.g();
                    if (tt3.o0(ek1Var, Boolean.TRUE)) {
                        ((InputMethodManager) ((g84) eqVar.Z).getValue()).restartInput((View) eqVar.Y);
                    }
                    if (ValueOf != null) {
                        if (ValueOf.booleanValue()) {
                            ((tc7) ((tc7) eqVar.h0).Y).K();
                        } else {
                            ((tc7) ((tc7) eqVar.h0).Y).y();
                        }
                    }
                    if (tt3.o0(ek1Var, Boolean.FALSE)) {
                        ((InputMethodManager) ((g84) eqVar.Z).getValue()).restartInput((View) eqVar.Y);
                        break;
                    }
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    ((ExecutorService) obj2).shutdownNow();
                }
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((ExecutorService) obj3).awaitTermination(1L, TimeUnit.SECONDS);
                }
                break;
            case 3:
                ExecutorService executorService = (ExecutorService) obj;
                executorService.shutdownNow();
                executorService.awaitTermination(1L, TimeUnit.SECONDS);
                break;
            case 4:
                e86 e86Var = jb9.a;
                jb9.a.setValue((ib9) obj);
                break;
            case 5:
                Activity activity = (Activity) obj;
                ek9 ek9Var = ek9.a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                gd7 gd7Var = qk9.a;
                long j = ek9.h;
                if (j <= 0 || jCurrentTimeMillis < j || jCurrentTimeMillis - j >= 60000) {
                    ek9.h = jCurrentTimeMillis;
                    Context applicationContext = activity.getApplicationContext();
                    applicationContext.getClass();
                    rr5.Y(y76.D(applicationContext).b, null, null, new bk9(applicationContext, ek1Var, b2), 3);
                    break;
                }
                break;
            case 6:
                kr9 kr9Var = (kr9) obj;
                kr9Var.X.postVsyncCallback(kr9Var);
                break;
            case 7:
                pr9 pr9Var = (pr9) obj;
                try {
                    zd9 zd9Var = pr9Var.w;
                    if (zd9Var != null) {
                        zd9Var.b();
                    }
                } catch (Throwable unused) {
                }
                pr9Var.w = null;
                HandlerThread handlerThread = pr9Var.u;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                    break;
                }
                break;
            case 8:
                dt0 dt0Var = ((ws0) obj).a;
                if (dt0Var.p() instanceof mw5) {
                    dt0Var.u(dj9.a);
                    break;
                }
                break;
            case 9:
                qv9 qv9Var = (qv9) obj;
                if (qv9Var.p0) {
                    qv9Var.p0 = false;
                    tc7 tc7Var = qv9Var.s0;
                    tc7Var.getClass();
                    eo8 eo8Var = (eo8) tc7Var.Y;
                    kl8.h();
                    if (eo8Var.d() != null) {
                        o32.z("StreamSharing", "StreamSharing.Control updateConfigAndOutput");
                        String strF = eo8Var.f();
                        String strI = eo8Var.j() != null ? eo8Var.j().r().i() : null;
                        im9 im9Var = eo8Var.h;
                        z30 z30Var = eo8Var.i;
                        Objects.requireNonNull(z30Var);
                        eo8Var.K(strF, strI, im9Var, z30Var, eo8Var.j);
                        eo8Var.p();
                        qv9 qv9Var2 = eo8Var.v;
                        qv9Var2.getClass();
                        kl8.h();
                        Iterator it = qv9Var2.X.iterator();
                        while (it.hasNext()) {
                            qv9Var2.c((jl9) it.next());
                        }
                        break;
                    }
                }
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                zd9 zd9Var2 = (zd9) ((dp5) obj).Y;
                long j2 = zd9Var2.g;
                LinkedHashMap linkedHashMap = et1.a;
                synchronized (et1.class) {
                }
                Locale locale = Locale.US;
                gm2 gm2Var = new gm2("Muxer error", new IllegalStateException(fo0.p(j2, "Abort: no output sample written in the last ", " milliseconds. DebugTrace: \"Tracing disabled\"")), 7002, 0);
                zv1 zv1Var = zd9Var2.u;
                if (zv1Var == null) {
                    zd9Var2.s.E(new jm2().a(), gm2Var);
                    break;
                } else {
                    ce9 ce9Var = zv1Var.u;
                    ce9Var.getClass();
                    ce9Var.c(gm2Var);
                    break;
                }
            default:
                g6a g6aVar = (g6a) obj;
                ((bq5) g6aVar.l0.getValue()).i(g6aVar.k0.get());
                break;
        }
    }

    public /* synthetic */ xx8(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
