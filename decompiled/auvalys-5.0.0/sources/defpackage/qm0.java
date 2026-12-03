package defpackage;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qm0 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ qm0(oc5 oc5Var, md5 md5Var, p85 p85Var, String str, Bundle bundle) {
        this.X = (byte) 5;
        this.Y = oc5Var;
        this.Z = md5Var;
        this.h0 = p85Var;
        this.i0 = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        Bitmap bitmap2;
        jh3 jh3Var;
        Bundle bundleB;
        int i = 0;
        switch (this.X) {
            case 0:
                ((rr0) this.Y).a.onCaptureCompleted((CameraCaptureSession) this.Z, (CaptureRequest) this.h0, (TotalCaptureResult) this.i0);
                return;
            case 1:
                ((rr0) this.Y).a.onCaptureFailed((CameraCaptureSession) this.Z, (CaptureRequest) this.h0, (CaptureFailure) this.i0);
                return;
            case 2:
                aj0 aj0Var = (aj0) this.Y;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.Z;
                fh1 fh1Var = (fh1) this.h0;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.i0;
                synchronized (aj0Var.X) {
                    try {
                        if (atomicBoolean.get()) {
                            atomicBoolean2.set(true);
                        } else {
                            aj0Var.r0(fh1Var);
                        }
                    } finally {
                    }
                }
                return;
            case 3:
                AtomicInteger atomicInteger = (AtomicInteger) this.Y;
                fm3 fm3Var = (fm3) this.Z;
                ArrayList arrayList = (ArrayList) this.h0;
                lz7 lz7Var = (lz7) this.i0;
                if (atomicInteger.incrementAndGet() == fm3Var.size()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i < arrayList.size()) {
                        tk4 tk4Var = (tk4) arrayList.get(i);
                        if (tk4Var != null) {
                            try {
                                bitmap = (Bitmap) w22.u(tk4Var);
                            } catch (CancellationException | ExecutionException e) {
                                r55.K("MLSLegacyStub", "Failed to get bitmap", e);
                            }
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(lc4.a((fc5) fm3Var.get(i), bitmap));
                        i++;
                    }
                    lz7Var.k(arrayList2);
                    return;
                }
                return;
            case 4:
                oc5 oc5Var = (oc5) this.Y;
                md5 md5Var = (md5) this.Z;
                Bundle bundle = (Bundle) this.h0;
                String str = (String) this.i0;
                tc5 tc5Var = oc5Var.p0;
                if (oc5Var.o0.K0(md5Var, 50001)) {
                    tc5Var.x(md5Var, str, lc4.h(tc5Var.f, bundle));
                    return;
                }
                return;
            case 5:
                oc5 oc5Var2 = (oc5) this.Y;
                md5 md5Var2 = (md5) this.Z;
                p85 p85Var = (p85) this.h0;
                Bundle bundle2 = (Bundle) this.i0;
                if (!oc5Var2.o0.K0(md5Var2, 50005)) {
                    p85Var.f(null);
                    return;
                }
                ld5 ld5Var = md5Var2.d;
                ld5Var.getClass();
                nc5 nc5Var = (nc5) ld5Var;
                synchronized (nc5Var.X) {
                    nc5Var.Z.add(new r24((byte) 8));
                }
                lc4.h(oc5Var2.p0.f, bundle2);
                oc5Var2.p0.v(md5Var2);
                return;
            case 6:
                tc5 tc5Var2 = (tc5) this.Y;
                lz7 lz7Var2 = (lz7) this.Z;
                md5 md5Var3 = (md5) this.h0;
                String str2 = (String) this.i0;
                de4 de4Var = (de4) tc5.F(lz7Var2);
                if (de4Var == null || de4Var.a != 0) {
                    tc5Var2.B(md5Var3, str2);
                    return;
                }
                return;
            case 7:
                ed5 ed5Var = (ed5) this.Y;
                ed5Var.i0.execute(new g0(ed5Var, (y95) this.i0, (String) this.Z, (Bundle) this.h0));
                return;
            case 8:
                ed5 ed5Var2 = (ed5) this.Y;
                fa5 fa5Var = (fa5) this.Z;
                dd5 dd5Var = (dd5) this.h0;
                jc5 jc5Var = (jc5) this.i0;
                try {
                    y95 y95Var = (y95) fa5Var.get(0L, TimeUnit.MILLISECONDS);
                    if (ed5Var2.d(jc5Var)) {
                        dd5Var.X.m(dd5Var.Y, false);
                    }
                    y95Var.x(dd5Var);
                    return;
                } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException unused) {
                    ed5Var2.X.o(jc5Var);
                    return;
                }
            case 9:
                qe5 qe5Var = (qe5) this.Y;
                AtomicInteger atomicInteger2 = (AtomicInteger) this.Z;
                ArrayList arrayList3 = (ArrayList) this.h0;
                ArrayList arrayList4 = (ArrayList) this.i0;
                if (atomicInteger2.incrementAndGet() == arrayList3.size()) {
                    ArrayList arrayList5 = new ArrayList();
                    while (i < arrayList4.size()) {
                        tk4 tk4Var2 = (tk4) arrayList4.get(i);
                        if (tk4Var2 != null) {
                            try {
                                bitmap2 = (Bitmap) w22.u(tk4Var2);
                            } catch (CancellationException | ExecutionException e2) {
                                r55.K("MediaSessionLegacyStub", "Failed to get bitmap", e2);
                            }
                        } else {
                            bitmap2 = null;
                        }
                        arrayList5.add(new vd5(null, lc4.i((fc5) arrayList3.get(i), bitmap2), i == -1 ? -1L : i));
                        i++;
                    }
                    ((se5) qe5Var.i0).m.N(arrayList5);
                    return;
                }
                return;
            case DictionaryEntry.BASE_FORM /* 10 */:
                oc5 oc5Var3 = (oc5) this.Y;
                AtomicReference atomicReference = (AtomicReference) this.Z;
                md5 md5Var4 = (md5) this.h0;
                ug1 ug1Var = (ug1) this.i0;
                atomicReference.set(oc5Var3.n0.o(md5Var4));
                ug1Var.e();
                return;
            case DictionaryEntry.READING /* 11 */:
                rf5 rf5Var = (rf5) this.Y;
                md5 md5Var5 = (md5) this.Z;
                tc5 tc5Var3 = (tc5) this.h0;
                jh3 jh3Var2 = (jh3) this.i0;
                aj0 aj0Var2 = rf5Var.h;
                try {
                    rf5Var.i.remove(md5Var5);
                    if (!tc5Var3.j()) {
                        mf5 mf5Var = (mf5) md5Var5.d;
                        mf5Var.getClass();
                        IBinder iBinderAsBinder = mf5Var.X.asBinder();
                        kd5 kd5VarO = tc5Var3.o(md5Var5);
                        if (aj0Var2.I0(md5Var5)) {
                            r55.p0("MediaSessionStub", "Controller " + md5Var5 + " has sent connection request multiple times");
                        }
                        aj0Var2.M(iBinderAsBinder, md5Var5, kd5VarO.a, kd5VarO.b);
                        ar5 ar5VarY0 = aj0Var2.y0(md5Var5);
                        if (ar5VarY0 != null) {
                            jj6 jj6Var = tc5Var3.t;
                            zh6 zh6Var = tc5Var3.s;
                            jh6 jh6Var = kd5VarO.b;
                            zh6 zh6VarQ0 = rf5Var.Q0(zh6Var);
                            MediaSession.Token token = ((sd5) tc5Var3.h.m.Y).c.Y;
                            PendingIntent pendingIntent = tc5Var3.u;
                            fm3 fm3Var2 = kd5VarO.c;
                            if (fm3Var2 == null) {
                                fm3Var2 = tc5Var3.B;
                            }
                            fm3 fm3Var3 = kd5VarO.d;
                            if (fm3Var3 == null) {
                                fm3Var3 = tc5Var3.C;
                            }
                            jh3Var = jh3Var2;
                            try {
                                sh1 sh1Var = new sh1(1010001300, 9, rf5Var, pendingIntent, fm3Var2, fm3Var3, tc5Var3.r, kd5VarO.a, jh6Var, jj6Var.q(), tc5Var3.j.a.getExtras(), tc5Var3.D, zh6VarQ0, token);
                                if (!tc5Var3.j()) {
                                    try {
                                        int iD = ar5VarY0.d();
                                        if (jh3Var instanceof mb5) {
                                            bundleB = new Bundle();
                                            bundleB.putBinder(sh1.B, new rh1(sh1Var));
                                        } else {
                                            bundleB = sh1Var.b(md5Var5.c);
                                        }
                                        jh3Var.q(iD, bundleB);
                                        i = 1;
                                    } catch (RemoteException unused2) {
                                    }
                                    if (i != 0 && (!tc5Var3.A || !tc5.k(md5Var5))) {
                                        tc5Var3.e.getClass();
                                    }
                                    if (i != 0) {
                                        return;
                                    }
                                }
                                k02.q(jh3Var);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (i == 0) {
                                    k02.q(jh3Var);
                                }
                                throw th;
                            }
                        }
                        r55.p0("MediaSessionStub", "Ignoring connection request from unknown controller info");
                    }
                    k02.q(jh3Var2);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    jh3Var = jh3Var2;
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                tc5 tc5Var4 = (tc5) this.Y;
                lz7 lz7Var3 = (lz7) this.Z;
                ui1 ui1Var = (ui1) this.h0;
                tk4 tk4Var3 = (tk4) this.i0;
                if (tc5Var4.j()) {
                    lz7Var3.k(null);
                    return;
                }
                try {
                    ui1Var.accept(tk4Var3);
                    lz7Var3.k(null);
                    return;
                } catch (Throwable th3) {
                    lz7Var3.l(th3);
                    return;
                }
            default:
                tc5 tc5Var5 = (tc5) this.Y;
                of5 of5Var = (of5) this.Z;
                md5 md5Var6 = (md5) this.h0;
                List list = (List) this.i0;
                if (tc5Var5.j()) {
                    return;
                }
                of5Var.f(tc5Var5.t, md5Var6, list);
                return;
        }
    }

    public /* synthetic */ qm0(oc5 oc5Var, AtomicInteger atomicInteger, fm3 fm3Var, ArrayList arrayList, lz7 lz7Var) {
        this.X = (byte) 3;
        this.Y = atomicInteger;
        this.Z = fm3Var;
        this.h0 = arrayList;
        this.i0 = lz7Var;
    }

    public /* synthetic */ qm0(ed5 ed5Var, jc5 jc5Var, String str, Bundle bundle, y95 y95Var) {
        this.X = (byte) 7;
        this.Y = ed5Var;
        this.Z = str;
        this.h0 = bundle;
        this.i0 = y95Var;
    }

    public /* synthetic */ qm0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
    }
}
