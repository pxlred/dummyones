package defpackage;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.os.Trace;
import android.util.SparseArray;
import androidx.camera.core.impl.MetadataHolderService;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cs0 {
    public static final Object s = new Object();
    public static final SparseArray t = new SparseArray();
    public final es0 c;
    public final Executor d;
    public final Handler e;
    public final HandlerThread f;
    public go0 g;
    public kr0 h;
    public xr0 i;
    public ya4 j;
    public aj0 k;
    public final ph7 l;
    public final tj0 m;
    public final hq0 n;
    public final sw8 o;
    public int p;
    public final Integer r;
    public final mq0 a = new mq0();
    public final Object b = new Object();
    public tk4 q = sl3.Z;

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0289, code lost:
    
        r5 = r11;
        r11 = r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cs0(Context context, rh4 rh4Var) {
        ComponentCallbacks2 componentCallbacks2;
        ds0 ds0Var;
        String string;
        Bundle bundle;
        ph7 sa9Var;
        tj0 tj0Var;
        boolean z = true;
        this.p = 1;
        Context contextA = dk1.a(context);
        Context applicationContext = context.getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                componentCallbacks2 = null;
                break;
            } else {
                if (applicationContext instanceof Application) {
                    componentCallbacks2 = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
        }
        if (componentCallbacks2 instanceof ds0) {
            ds0Var = (ds0) componentCallbacks2;
        } else {
            try {
                Context contextA2 = dk1.a(context);
                Bundle bundle2 = contextA2.getPackageManager().getServiceInfo(new ComponentName(contextA2, (Class<?>) MetadataHolderService.class), 640).metaData;
                string = bundle2 != null ? bundle2.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            } catch (PackageManager.NameNotFoundException e) {
                e = e;
                o32.E("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                ds0Var = null;
                if (ds0Var != null) {
                }
            } catch (ClassNotFoundException e2) {
                e = e2;
                o32.E("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                ds0Var = null;
                if (ds0Var != null) {
                }
            } catch (IllegalAccessException e3) {
                e = e3;
                o32.E("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                ds0Var = null;
                if (ds0Var != null) {
                }
            } catch (InstantiationException e4) {
                e = e4;
                o32.E("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                ds0Var = null;
                if (ds0Var != null) {
                }
            } catch (NoSuchMethodException e5) {
                e = e5;
                o32.E("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                ds0Var = null;
                if (ds0Var != null) {
                }
            } catch (NullPointerException e6) {
                e = e6;
                o32.E("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                ds0Var = null;
                if (ds0Var != null) {
                }
            } catch (InvocationTargetException e7) {
                e = e7;
                o32.E("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                ds0Var = null;
                if (ds0Var != null) {
                }
            }
            if (string == null) {
                o32.D("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
                ds0Var = null;
            } else {
                ds0Var = (ds0) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
            }
        }
        if (ds0Var != null) {
            qi0.p("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            throw null;
        }
        es0 cameraXConfig = ds0Var.getCameraXConfig();
        this.c = cameraXConfig;
        e57 e57VarO = (e57) cameraXConfig.X.a(es0.o0, null);
        if (e57VarO != null) {
            o32.z("CameraX", "QuirkSettings from CameraXConfig: " + e57VarO);
        } else {
            try {
                bundle = contextA.getPackageManager().getServiceInfo(new ComponentName(contextA, (Class<?>) g57.class), 640).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                o32.z("QuirkSettingsLoader", "QuirkSettings$MetadataHolderService is not found.");
            }
            if (bundle == null) {
                o32.e0("QuirkSettingsLoader", "No metadata in MetadataHolderService.");
                e57VarO = null;
                o32.z("CameraX", "QuirkSettings from app metadata: " + e57VarO);
            } else {
                e57VarO = q42.o(contextA, bundle);
                o32.z("CameraX", "QuirkSettings from app metadata: " + e57VarO);
            }
        }
        if (e57VarO == null) {
            e57VarO = f57.b;
            o32.z("CameraX", "QuirkSettings by default: " + e57VarO);
        }
        ar5 ar5Var = f57.c.a;
        synchronized (ar5Var.c) {
            try {
                if (!Objects.equals(((AtomicReference) ar5Var.d).getAndSet(e57VarO), e57VarO)) {
                    int i = ar5Var.a + 1;
                    ar5Var.a = i;
                    if (!ar5Var.b) {
                        ar5Var.b = true;
                        Iterator it = ((CopyOnWriteArraySet) ar5Var.f).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ((ak8) it.next()).a(i);
                            } else {
                                synchronized (ar5Var.c) {
                                    if (ar5Var.a == i) {
                                        break;
                                    }
                                    Iterator it2 = ((CopyOnWriteArraySet) ar5Var.f).iterator();
                                    int i2 = ar5Var.a;
                                }
                            }
                        }
                        ar5Var.b = false;
                    }
                }
            } finally {
            }
        }
        Executor eo0Var = (Executor) this.c.X.a(es0.i0, null);
        Handler handlerZ = (Handler) this.c.X.a(es0.j0, null);
        eo0Var = eo0Var == null ? new eo0() : eo0Var;
        this.d = eo0Var;
        if (handlerZ == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f = handlerThread;
            handlerThread.start();
            handlerZ = f72.z(handlerThread.getLooper());
            this.e = handlerZ;
        } else {
            this.f = null;
            this.e = handlerZ;
        }
        Integer num = (Integer) this.c.a(es0.k0, null);
        this.r = num;
        synchronized (s) {
            try {
                if (num != null) {
                    d6.s(num.intValue(), 3, 6, "minLogLevel");
                    SparseArray sparseArray = t;
                    sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? ((Integer) sparseArray.get(num.intValue())).intValue() + 1 : 1));
                    c();
                }
            } finally {
            }
        }
        ph7 ph7Var = (ph7) this.c.X.a(es0.n0, ph7.a);
        Objects.requireNonNull(ph7Var);
        long jA = ph7Var.a();
        if (ph7Var instanceof kq0) {
            switch (((kq0) ph7Var).b) {
                case 0:
                    sa9Var = new kq0(jA, (byte) 0);
                    break;
                default:
                    sa9Var = new kq0(jA, (byte) 1);
                    break;
            }
        } else {
            sa9Var = new sa9(jA, ph7Var);
        }
        this.l = sa9Var;
        this.n = new hq0(eo0Var, new u83(handlerZ));
        this.o = new sw8(new l(contextA, (byte) 7));
        synchronized (this.b) {
            if (this.p != 1) {
                z = false;
            }
            d6.w("CameraX.initInternal() should only be called once per instance", z);
            this.p = 2;
            qj0 qj0Var = new qj0();
            qj0Var.c = new zf7();
            tj0Var = new tj0(qj0Var);
            qj0Var.b = tj0Var;
            qj0Var.a = wl1.class;
            try {
                Executor executor = eo0Var;
                try {
                    executor.execute(new bs0(this, contextA, executor, 1, qj0Var, SystemClock.elapsedRealtime()));
                    qj0Var.a = "CameraX initInternal";
                } catch (Exception e8) {
                    e = e8;
                    this = this;
                    tj0Var.b(e);
                    this.m = tj0Var;
                }
            } catch (Exception e9) {
                e = e9;
            }
        }
        this.m = tj0Var;
    }

    public static void a(Integer num) {
        synchronized (s) {
            try {
                if (num == null) {
                    return;
                }
                SparseArray sparseArray = t;
                int iIntValue = ((Integer) sparseArray.get(num.intValue())).intValue() - 1;
                if (iIntValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(iIntValue));
                }
                c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(iq0 iq0Var) throws Throwable {
        if (or8.h()) {
            byte b = iq0Var != null ? iq0Var.a : (byte) -1;
            if (Build.VERSION.SDK_INT >= 29) {
                fq.r(b, or8.o("CX:CameraProvider-RetryStatus"));
                return;
            }
            String strO = or8.o("CX:CameraProvider-RetryStatus");
            try {
                Method method = or8.c;
                if (method == null) {
                    method = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
                    or8.c = method;
                }
                if (method == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                method.invoke(null, Long.valueOf(or8.a), strO, Integer.valueOf(b));
            } catch (Exception e) {
                or8.g("traceCounter", e);
            }
        }
    }

    public static void c() {
        SparseArray sparseArray = t;
        if (sparseArray.size() == 0) {
            o32.b = (byte) 3;
            return;
        }
        if (sparseArray.get(3) != null) {
            o32.b = (byte) 3;
            return;
        }
        if (sparseArray.get(4) != null) {
            o32.b = (byte) 4;
        } else if (sparseArray.get(5) != null) {
            o32.b = (byte) 5;
        } else if (sparseArray.get(6) != null) {
            o32.b = (byte) 6;
        }
    }
}
