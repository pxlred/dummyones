package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kl0 {
    public static final long n;
    public static final /* synthetic */ int o = 0;
    public final a07 a;
    public final im0 b;
    public final x89 c;
    public final fm0 d;
    public final a07 e;
    public final ck1 f;
    public final Object g;
    public ArrayList h;
    public final LinkedHashMap i;
    public final LinkedHashMap j;
    public final int k;
    public final w67 l;
    public final sw8 m;

    static {
        ww1 ww1Var = ta2.Y;
        n = o32.b0(300, xa2.MILLISECONDS);
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [boolean, int] */
    public kl0(a07 a07Var, im0 im0Var, x89 x89Var, Context context, PackageManager packageManager, fm0 fm0Var, a07 a07Var2, yp0 yp0Var, t14 t14Var) {
        a07Var.getClass();
        im0Var.getClass();
        x89Var.getClass();
        packageManager.getClass();
        fm0Var.getClass();
        a07Var2.getClass();
        yp0Var.getClass();
        t14Var.getClass();
        this.a = a07Var;
        this.b = im0Var;
        this.c = x89Var;
        this.d = fm0Var;
        this.e = a07Var2;
        ck1 ck1VarH = r55.h(bi1.I(new tr8(t14Var), x89Var.e).f0(new em1("Camera2DeviceCache")));
        this.f = ck1VarH;
        this.g = new Object();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        int iHasSystemFeature = packageManager.hasSystemFeature("android.hardware.camera");
        int i = packageManager.hasSystemFeature("android.hardware.camera.front") ? iHasSystemFeature + 1 : iHasSystemFeature;
        this.k = i;
        Log.d("CXCP", "Camera2DeviceCache: Expected minimum camera count = " + i);
        yp0Var.a(wp0.Y, new x0((Object) this, (byte) 9));
        js2 js2VarF = l80.F(new pj0(new k0((Object) this, (ek1) null, (byte) 20), de2.X, -2, xf0.X));
        kj8 kj8Var = new kj8(0L, Long.MAX_VALUE);
        jn2 jn2VarW = s22.w(js2VarF);
        f28 f28VarS = eh9.s(1, jn2VarW.b, (xf0) jn2VarW.d);
        this.l = new w67(f28VarS, rr5.X(ck1VarH, (zl1) jn2VarW.e, kj8Var.equals(w28.a) ? lm1.X : lm1.h0, new re((Object) kj8Var, jn2VarW.c, (Object) f28VarS, (Object) eh9.s, (ek1) null, (byte) 6)));
        this.m = new sw8(new x6(this, (byte) 17));
    }

    public static void f(gw6 gw6Var, ArrayList arrayList) {
        if (y06.l0(gw6Var, arrayList) instanceof hw0) {
            Log.e("CXCP", "Failed to send camera ID list: " + arrayList + "!");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fk1 fk1Var) {
        fl0 fl0Var;
        pz1 pz1Var;
        if (fk1Var instanceof fl0) {
            fl0Var = (fl0) fk1Var;
            int i = fl0Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                fl0Var.l0 = i - Integer.MIN_VALUE;
            } else {
                fl0Var = new fl0(this, fk1Var);
            }
        }
        Object objH0 = fl0Var.j0;
        jm1 jm1Var = jm1.X;
        int i2 = fl0Var.l0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(objH0);
            if (Build.VERSION.SDK_INT < 35) {
                return null;
            }
            synchronized (this.g) {
                try {
                    LinkedHashMap linkedHashMap = this.i;
                    vo0 vo0Var = new vo0(str);
                    Object objV = linkedHashMap.get(vo0Var);
                    if (objV == null) {
                        objV = rr5.v(this.f, this.c.d, new gl0(str, this, ek1Var, (byte) 0), 2);
                        linkedHashMap.put(vo0Var, objV);
                    }
                    pz1Var = (pz1) objV;
                } catch (Throwable th) {
                    throw th;
                }
            }
            fl0Var.h0 = str;
            fl0Var.i0 = pz1Var;
            fl0Var.l0 = 1;
            objH0 = pz1Var.h0(fl0Var);
            if (objH0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pz1 pz1Var2 = fl0Var.i0;
            String str2 = fl0Var.h0;
            x32.R(objH0);
            pz1Var = pz1Var2;
            str = str2;
        }
        za zaVar = (za) objH0;
        if (zaVar != null) {
            return zaVar;
        }
        Log.d("CXCP", "Removing null CameraDeviceSetupCompat from cache for ".concat(vo0.b(str)));
        synchronized (this.g) {
            this.i.remove(new vo0(str), pz1Var);
        }
        return zaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, fk1 fk1Var) {
        hl0 hl0Var;
        pz1 pz1Var;
        if (fk1Var instanceof hl0) {
            hl0Var = (hl0) fk1Var;
            int i = hl0Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hl0Var.l0 = i - Integer.MIN_VALUE;
            } else {
                hl0Var = new hl0(this, fk1Var);
            }
        }
        Object objH0 = hl0Var.j0;
        jm1 jm1Var = jm1.X;
        int i2 = hl0Var.l0;
        ek1 ek1Var = null;
        byte b = 1;
        if (i2 == 0) {
            x32.R(objH0);
            synchronized (this.g) {
                try {
                    LinkedHashMap linkedHashMap = this.j;
                    vo0 vo0Var = new vo0(str);
                    Object objV = linkedHashMap.get(vo0Var);
                    if (objV == null) {
                        objV = rr5.v(this.f, this.c.d, new gl0(str, this, ek1Var, b), 2);
                        linkedHashMap.put(vo0Var, objV);
                    }
                    pz1Var = (pz1) objV;
                } catch (Throwable th) {
                    throw th;
                }
            }
            hl0Var.h0 = str;
            hl0Var.i0 = pz1Var;
            hl0Var.l0 = 1;
            objH0 = pz1Var.h0(hl0Var);
            if (objH0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pz1 pz1Var2 = hl0Var.i0;
            String str2 = hl0Var.h0;
            x32.R(objH0);
            pz1Var = pz1Var2;
            str = str2;
        }
        em0 em0Var = (em0) objH0;
        if (em0Var != null) {
            return em0Var;
        }
        Log.d("CXCP", "Removing null camera2DeviceSetupWrapper from cache for ".concat(vo0.b(str)));
        synchronized (this.g) {
            this.j.remove(new vo0(str), pz1Var);
        }
        return em0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, fk1 fk1Var) {
        il0 il0Var;
        if (fk1Var instanceof il0) {
            il0Var = (il0) fk1Var;
            int i = il0Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                il0Var.j0 = i - Integer.MIN_VALUE;
            } else {
                il0Var = new il0(this, fk1Var);
            }
        }
        Object objE = il0Var.h0;
        int i2 = il0Var.j0;
        if (i2 == 0) {
            x32.R(objE);
            il0Var.j0 = 1;
            objE = this.b.e(str, il0Var);
            jm1 jm1Var = jm1.X;
            if (objE == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objE);
        }
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
        key.getClass();
        Integer num = (Integer) ((uk0) ((lp0) objE)).h(key);
        return Boolean.valueOf(num != null && num.intValue() == 2);
    }

    public final void d(gw6 gw6Var, String str, boolean z) {
        ArrayList arrayList;
        synchronized (this.g) {
            arrayList = this.h;
        }
        int i = 0;
        ArrayList arrayListE = null;
        if (z) {
            if (arrayList == null || arrayList.isEmpty()) {
                Log.i("CXCP", "New camera " + str + " detected");
                arrayListE = e();
            } else {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (tt3.o0(((vo0) obj).a, str)) {
                        break;
                    }
                }
                Log.i("CXCP", "New camera " + str + " detected");
                arrayListE = e();
            }
        } else {
            if (z) {
                k91.d();
                return;
            }
            if (arrayList == null) {
                Log.i("CXCP", "Unavailable camera " + str + " detected");
                arrayListE = e();
                break;
            }
            if (!arrayList.isEmpty()) {
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (tt3.o0(((vo0) obj2).a, str)) {
                        Log.i("CXCP", "Unavailable camera " + str + " detected");
                        arrayListE = e();
                        break;
                    }
                }
            }
        }
        if (arrayListE != null && (arrayListE.size() >= this.k || arrayList == null)) {
            arrayList = arrayListE;
        }
        if (arrayList != null) {
            f(gw6Var, arrayList);
        }
    }

    public final ArrayList e() {
        try {
            String[] cameraIdList = ((CameraManager) this.a.get()).getCameraIdList();
            cameraIdList.getClass();
            ArrayList arrayList = new ArrayList();
            for (String str : cameraIdList) {
                str.getClass();
                vo0.a(str);
                arrayList.add(new vo0(str));
            }
            if (arrayList.size() < this.k) {
                Log.w("CXCP", "Failed to query camera ID list: Invalid list returned: " + arrayList + ".");
                return arrayList;
            }
            synchronized (this.g) {
                this.h = arrayList;
            }
            Log.i("CXCP", "Loaded CameraIdList " + arrayList);
            return arrayList;
        } catch (CameraAccessException e) {
            Log.w("CXCP", "Failed to query CameraManager#getCameraIdList!", e);
            return null;
        } catch (ArrayIndexOutOfBoundsException e2) {
            Log.w("CXCP", "Failed to query CameraManager#getCameraIdList!Unexpected ArrayIndexOutOfBoundsException thrown by framework.", e2);
            return null;
        } catch (NullPointerException e3) {
            Log.w("CXCP", "Failed to query CameraManager#getCameraIdList!Null was returned by framework.", e3);
            return null;
        }
    }
}
