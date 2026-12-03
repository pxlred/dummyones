package defpackage;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qr1 implements b07 {
    public final byte X;
    public final Object Y;

    /* JADX WARN: Multi-variable type inference failed */
    public qr1(int i, int i2) {
        this.X = i;
        double[][] dArr = new double[i][];
        for (int i3 = 0; i3 < i; i3++) {
            dArr[i3] = new double[i2];
        }
        this.Y = dArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r3v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r3v14, types: [ok0] */
    /* JADX WARN: Type inference failed for: r3v18, types: [ok0] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    @Override // defpackage.a07
    public Object get() {
        LinkedHashMap linkedHashMap;
        String string;
        rr1 rr1Var = (rr1) this.Y;
        ?? r2 = 0;
        ?? r3 = 0;
        r3 = 0;
        r3 = 0;
        byte b = this.X;
        switch (b) {
            case 0:
                return new yp0((t14) rr1Var.d.get());
            case 1:
                return new v14(null);
            case 2:
                return new zn0((pm0) rr1Var.x.get());
            case 3:
                pp0 pp0Var = (pp0) rr1Var.a.Y;
                qr1 qr1Var = rr1Var.w;
                Context contextA = rr1Var.a();
                x89 x89Var = (x89) rr1Var.f.get();
                yp0 yp0Var = (yp0) rr1Var.e.get();
                qr1Var.getClass();
                x89Var.getClass();
                yp0Var.getClass();
                Map map = (Map) pp0Var.c.Y;
                try {
                    Trace.beginSection("Initialize defaultCameraBackend");
                    bk0 bk0Var = (bk0) qr1Var.get();
                    Trace.endSection();
                    String str = "CXCP-Camera2";
                    if (map.containsKey(new om0(str))) {
                        w57.d(u06.n("CameraBackendConfig#cameraBackends should not contain a backend with ", om0.a("CXCP-Camera2"), ". Use CameraBackendConfig#internalBackend field instead."));
                        return null;
                    }
                    om0 om0Var = new om0(str);
                    zp0 zp0Var = new zp0(bk0Var);
                    if (map.isEmpty()) {
                        ?? SingletonMap = Collections.singletonMap(om0Var, zp0Var);
                        SingletonMap.getClass();
                        linkedHashMap = SingletonMap;
                    } else {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
                        linkedHashMap2.put(om0Var, zp0Var);
                        linkedHashMap = linkedHashMap2;
                    }
                    if (linkedHashMap.containsKey(new om0(str))) {
                        return new pm0("CXCP-Camera2", linkedHashMap, contextA, x89Var, yp0Var);
                    }
                    qi0.o("Failed to find ", om0.a("CXCP-Camera2"), " in the list of available CameraPipe backends! Available values are ", linkedHashMap.keySet());
                    return null;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            case 4:
                return new bk0((x89) rr1Var.f.get(), (kl0) rr1Var.l.get(), (im0) rr1Var.j.get(), (dm0) rr1Var.v.get(), new or1(rr1Var, (byte) (r2 == true ? 1 : 0)), rr1Var.a());
            case 5:
                jd1 jd1Var = rr1Var.b;
                yp0 yp0Var2 = (yp0) rr1Var.e.get();
                t14 t14Var = (t14) rr1Var.d.get();
                yp0Var2.getClass();
                t14Var.getClass();
                ArrayList arrayList = new ArrayList();
                ThreadFactory threadFactory = ul.b;
                int i = -1;
                ScheduledExecutorService scheduledExecutorServiceA = ul.a(new rl(i, ul.b(threadFactory, "CXCP-IO-")), 8);
                arrayList.add(scheduledExecutorServiceA);
                bm1 bm1VarV = q42.v(scheduledExecutorServiceA);
                ScheduledExecutorService scheduledExecutorServiceA2 = ul.a(new rl(i, ul.b(threadFactory, "CXCP-BG-")), 4);
                arrayList.add(scheduledExecutorServiceA2);
                bm1 bm1VarV2 = q42.v(scheduledExecutorServiceA2);
                ScheduledExecutorService scheduledExecutorServiceA3 = ul.a(new rl(-3, ul.b(threadFactory, "CXCP-")), jd1Var.Y);
                arrayList.add(scheduledExecutorServiceA3);
                bm1 bm1VarV3 = q42.v(scheduledExecutorServiceA3);
                yp0Var2.a(wp0.Z, new xx8((Object) arrayList, (byte) 2));
                qg8 qg8Var = new qg8(jd1Var, yp0Var2);
                w78 w78Var = new w78(jd1Var, yp0Var2, (byte) 21);
                ck1 ck1VarH = r55.h(bi1.I(new tr8(t14Var), bm1VarV3).f0(new em1("CXCP")));
                ck1 ck1VarH2 = r55.h(bi1.I(new tr8(t14Var), new em1("CXCP-Dispatch")));
                yp0Var2.a(wp0.Y, new vl5((Object) ck1VarH, (Object) ck1VarH2, (byte) 15));
                return new x89(ck1VarH, ck1VarH2, scheduledExecutorServiceA, bm1VarV, scheduledExecutorServiceA2, bm1VarV2, scheduledExecutorServiceA3, bm1VarV3, qg8Var, w78Var);
            case 6:
                return new kl0(rr1Var.g, (im0) rr1Var.j.get(), (x89) rr1Var.f.get(), rr1Var.a(), (PackageManager) rr1Var.k.get(), (fm0) rr1Var.m.get(), rr1Var.n, (yp0) rr1Var.e.get(), (t14) rr1Var.d.get());
            case 7:
                Object systemService = rr1Var.a().getSystemService("camera");
                systemService.getClass();
                return (CameraManager) systemService;
            case 8:
                return new im0(rr1Var.a(), (x89) rr1Var.f.get(), (qb6) rr1Var.h.get(), (hx8) rr1Var.i.get());
            case 9:
                return new qb6(rr1Var.a());
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new hx8();
            case DictionaryEntry.READING /* 11 */:
                PackageManager packageManager = rr1Var.a().getPackageManager();
                packageManager.getClass();
                return packageManager;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new fm0(rr1Var.l);
            case 13:
                Context contextA2 = rr1Var.a();
                xn0 xn0Var = new xn0();
                if (Build.VERSION.SDK_INT >= 35) {
                    xn0Var.b = new ok0(contextA2);
                }
                try {
                    ServiceInfo[] serviceInfoArr = contextA2.getPackageManager().getPackageInfo(contextA2.getPackageName(), 132).services;
                    if (serviceInfoArr != null) {
                        String str2 = null;
                        for (ServiceInfo serviceInfo : serviceInfoArr) {
                            Bundle bundle = serviceInfo.metaData;
                            if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                if (str2 != null) {
                                    qi0.p("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                    return null;
                                }
                                str2 = string;
                            }
                        }
                        if (str2 != null) {
                            try {
                                r3 = (ok0) Class.forName(str2).getConstructor(Context.class).newInstance(contextA2);
                            } catch (Exception e) {
                                throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e);
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                xn0Var.a = r3;
                return xn0Var;
            case 14:
                return new dm0((qb6) rr1Var.h.get(), (rh7) rr1Var.t.get(), (ml0) rr1Var.u.get(), (fm0) rr1Var.m.get(), (mm0) rr1Var.q.get(), ((pp0) rr1Var.a.Y).e, (x89) rr1Var.f.get());
            case 15:
                rr1Var.getClass();
                n85 n85Var = rr1Var.a;
                ar0 ar0Var = new ar0(new xd5(rr1Var.g, (x89) rr1Var.f.get()), (im0) rr1Var.j.get(), (fm0) rr1Var.m.get(), (jm0) rr1Var.p.get(), (mm0) rr1Var.q.get(), (hx8) rr1Var.i.get(), ((pp0) n85Var.Y).d, (x89) rr1Var.f.get());
                fm0 fm0Var = (fm0) rr1Var.m.get();
                b07 b07Var = rr1Var.g;
                x89 x89Var2 = (x89) rr1Var.f.get();
                t14 t14Var2 = (t14) rr1Var.d.get();
                b07Var.getClass();
                x89Var2.getClass();
                t14Var2.getClass();
                aj0 aj0Var = new aj0();
                aj0Var.X = b07Var;
                aj0Var.Y = x89Var2;
                aj0Var.Z = t14Var2;
                aj0Var.h0 = new pj0(new k0((Object) aj0Var, (ek1) r3, (byte) 18), de2.X, -2, xf0.X);
                return new rh7(ar0Var, fm0Var, aj0Var, (hx8) rr1Var.i.get(), (nh) rr1Var.r.get(), (f00) rr1Var.s.get(), ((pp0) n85Var.Y).d, (x89) rr1Var.f.get());
            case 16:
                return new jm0((im0) rr1Var.j.get(), (hp8) rr1Var.o.get());
            case 17:
                n85 n85Var2 = rr1Var.a;
                return new hp8();
            case 18:
                return new mm0(((pp0) rr1Var.a.Y).d, (x89) rr1Var.f.get());
            case 19:
                Object systemService2 = rr1Var.a().getSystemService("device_policy");
                systemService2.getClass();
                return new nh((DevicePolicyManager) systemService2);
            case 20:
                return new f00((x89) rr1Var.f.get(), (yp0) rr1Var.e.get(), (t14) rr1Var.d.get());
            case 21:
                return new ml0((x89) rr1Var.f.get(), (jm0) rr1Var.p.get(), (rh7) rr1Var.t.get());
            case 22:
                rr1Var.getClass();
                x89 x89Var3 = (x89) rr1Var.f.get();
                pm0 pm0Var = (pm0) rr1Var.x.get();
                x89Var3.getClass();
                pm0Var.getClass();
                return new aq0();
            case 23:
                return new mr0();
            case 24:
                return new tg1();
            case 25:
                return ((pp0) rr1Var.a.Y).f;
            case 26:
                return new bq0((ng5) rr1Var.C.get(), (x89) rr1Var.f.get(), (yp0) rr1Var.e.get(), (t14) rr1Var.d.get());
            default:
                throw new AssertionError((int) b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qr1(int i, Object obj) {
        this.X = i;
        this.Y = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qr1(rr1 rr1Var, int i) {
        this.Y = rr1Var;
        this.X = i;
    }
}
