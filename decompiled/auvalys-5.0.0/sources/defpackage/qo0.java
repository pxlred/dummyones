package defpackage;

import android.content.res.TypedArray;
import android.hardware.camera2.CameraCharacteristics;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qo0 implements AutoCloseable, vn0 {
    public final g63 X;
    public final g63 Y;
    public final sn8 Z;
    public final bt8 h0;
    public final nk0 i0;
    public final gy2 j0;
    public final ey2 k0;
    public final f00 l0;
    public final oo0 m0;
    public final ro0 n0;
    public final so0 o0;
    public final j63 p0;
    public final im1 q0;
    public final jk1 r0;
    public final ky s0;

    public qo0(jo0 jo0Var, lp0 lp0Var, g63 g63Var, g63 g63Var2, sn8 sn8Var, bt8 bt8Var, nk0 nk0Var, gy2 gy2Var, ey2 ey2Var, f00 f00Var, oo0 oo0Var, ro0 ro0Var, so0 so0Var, j63 j63Var, im1 im1Var, jk1 jk1Var) {
        String strA;
        int i;
        sn8 sn8Var2 = sn8Var;
        ArrayList arrayList = jo0Var.d;
        int i2 = jo0Var.h;
        lp0Var.getClass();
        g63Var.getClass();
        g63Var2.getClass();
        sn8Var2.getClass();
        List list = sn8Var2.k0;
        bt8Var.getClass();
        nk0Var.getClass();
        gy2Var.getClass();
        ey2Var.getClass();
        f00Var.getClass();
        ro0Var.getClass();
        so0Var.getClass();
        j63Var.getClass();
        im1Var.getClass();
        jk1Var.getClass();
        this.X = g63Var;
        this.Y = g63Var2;
        this.Z = sn8Var2;
        this.h0 = bt8Var;
        this.i0 = nk0Var;
        this.j0 = gy2Var;
        this.k0 = ey2Var;
        this.l0 = f00Var;
        this.m0 = oo0Var;
        this.n0 = ro0Var;
        this.o0 = so0Var;
        this.p0 = j63Var;
        this.q0 = im1Var;
        this.r0 = jk1Var;
        this.s0 = rw.t(false);
        String str = jo0Var.a;
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
        key.getClass();
        uk0 uk0Var = (uk0) lp0Var;
        Integer num = (Integer) uk0Var.h(key);
        String str2 = "External";
        String str3 = "Unknown";
        String str4 = (num != null && num.intValue() == 0) ? "Front" : (num != null && num.intValue() == 1) ? "Back" : (num != null && num.intValue() == 2) ? "External" : "Unknown";
        CameraCharacteristics.Key key2 = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        key2.getClass();
        Integer num2 = (Integer) uk0Var.h(key2);
        if (num2 != null && num2.intValue() == 0) {
            str2 = "Limited";
        } else if (num2 != null && num2.intValue() == 1) {
            str2 = "Full";
        } else if (num2 != null && num2.intValue() == 2) {
            str2 = "Legacy";
        } else if (num2 != null && num2.intValue() == 3) {
            str2 = "Level 3";
        } else if (num2 == null || num2.intValue() != 4) {
            str2 = "Unknown";
        }
        if (i2 == 1) {
            str3 = "High Speed";
        } else if (i2 == 0) {
            str3 = "Normal";
        } else if (i2 == 2) {
            str3 = "Extension";
        }
        CameraCharacteristics.Key key3 = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        key3.getClass();
        int[] iArr = (int[]) uk0Var.h(key3);
        String str5 = (iArr == null || !rt.t0(11, iArr)) ? "Physical" : "Logical";
        StringBuilder sb = new StringBuilder();
        sb.append(this + " (Camera " + str + ")\n");
        StringBuilder sbO = um2.o("  Facing:    ", str4, " (", str5, ", ");
        sbO.append(str2);
        sbO.append(")\n");
        sb.append(sbO.toString());
        sb.append("  Mode:      " + str3 + "\n");
        sb.append("Outputs:\n");
        ArrayList arrayList2 = sn8Var2.l0;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            ir0 ir0Var = (ir0) obj;
            ArrayList arrayList3 = ir0Var.b;
            int size2 = arrayList3.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList3.get(i5);
                i5++;
                int i6 = i4 + 1;
                if (i4 < 0) {
                    r55.l0();
                    throw null;
                }
                rn8 rn8Var = (rn8) obj2;
                ArrayList arrayList4 = arrayList;
                sb.append("  ");
                if (i4 == 0) {
                    ir0 ir0Var2 = rn8Var.k;
                    if (ir0Var2 == null) {
                        tt3.N0("stream");
                        throw null;
                    }
                    strA = tn8.a(ir0Var2.a);
                } else {
                    strA = "";
                }
                List list2 = list;
                sb.append(rp8.j0(strA, 12, ' '));
                int i7 = rn8Var.a;
                String str6 = rn8Var.d;
                ArrayList arrayList5 = arrayList2;
                sb.append(rp8.j0("Output-" + i7, 12, ' '));
                String string = rn8Var.b.toString();
                string.getClass();
                sb.append(rp8.j0(string, 12, ' '));
                sb.append(rp8.j0(w22.H(rn8Var.c), 16, ' '));
                s36 s36Var = rn8Var.e;
                if (s36Var != null) {
                    i = size;
                    sb.append(" [" + s36.a(s36Var.a) + "]");
                } else {
                    i = size;
                }
                w36 w36Var = rn8Var.f;
                if (w36Var != null) {
                    sb.append(" [" + w36.a(w36Var.a) + "]");
                }
                r36 r36Var = rn8Var.g;
                int i8 = i3;
                if (r36Var != null) {
                    sb.append(" [" + r36.a(r36Var.a) + "]");
                }
                u36 u36Var = rn8Var.h;
                ArrayList arrayList6 = arrayList3;
                if (u36Var != null) {
                    sb.append(" [" + fo0.p(u36Var.a, "StreamUseCase(value=", ")") + "]");
                }
                v36 v36Var = rn8Var.j;
                if (v36Var != null) {
                    sb.append(" [" + fo0.p(v36Var.a, "StreamUseHint(value=", ")") + "]");
                }
                if (!tt3.o0(str6, str)) {
                    sb.append(" [");
                    sb.append(new vo0(str6));
                    sb.append("]");
                }
                sb.append("\n");
                arrayList2 = arrayList5;
                size = i;
                i3 = i8;
                arrayList3 = arrayList6;
                arrayList = arrayList4;
                i4 = i6;
                list = list2;
            }
            sn8Var2 = sn8Var;
        }
        ArrayList arrayList7 = arrayList;
        List<pn8> list3 = list;
        if (!list3.isEmpty()) {
            sb.append("Inputs:\n");
            for (pn8 pn8Var : list3) {
                sb.append(" ");
                sb.append(rp8.j0("Input-" + pn8Var.a, 12, ' '));
                sb.append(rp8.j0(nn8.a(pn8Var.b), 12, ' '));
                sb.append(rp8.j0(String.valueOf(1), 12, ' '));
                sb.append("\n");
            }
        }
        sb.append("Session Template: " + tf7.a(jo0Var.f) + "\n");
        tt3.n0(sb, "Session Parameters", jo0Var.g);
        sb.append("Default Template: " + tf7.a(1) + "\n");
        tt3.n0(sb, "Default Parameters", jo0Var.i);
        tt3.n0(sb, "Required Parameters", jo0Var.l);
        Log.i("CXCP", sb.toString());
        if (i2 == 1) {
            if (this.Z.m0.isEmpty()) {
                qi0.n("Cannot create a HIGH_SPEED CameraGraph without outputs.");
                throw null;
            }
            int size3 = this.Z.m0.size();
            sn8 sn8Var3 = this.Z;
            if (size3 > 2) {
                w57.o("Cannot create a HIGH_SPEED CameraGraph with more than two outputs. Configured outputs are ", sn8Var3.m0);
                throw null;
            }
            ArrayList arrayList8 = sn8Var3.m0;
            if (arrayList8 == null || !arrayList8.isEmpty()) {
                int size4 = arrayList8.size();
                int i9 = 0;
                while (i9 < size4) {
                    Object obj3 = arrayList8.get(i9);
                    i9++;
                    if (!((rn8) obj3).a()) {
                        w57.o("HIGH_SPEED CameraGraph must only contain Preview and/or Video streams. Configured outputs are ", this.Z.m0);
                        throw null;
                    }
                }
            }
        }
        if (arrayList7 != null) {
            if (arrayList7.isEmpty()) {
                qi0.n("At least one InputConfiguration is required for reprocessing");
                throw null;
            }
            if (Build.VERSION.SDK_INT < 31 && arrayList7.size() > 1) {
                qi0.n("Multi resolution reprocessing not supported under Android S");
                throw null;
            }
        }
        if (this.Z.j0.isEmpty()) {
            return;
        }
        this.h0.d();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ek1 ek1Var;
        if (this.s0.a()) {
            Trace.beginSection(this + "#close");
            StringBuilder sb = new StringBuilder("Closing ");
            sb.append(this);
            Log.i("CXCP", sb.toString());
            this.X.b.close();
            nk0 nk0Var = this.i0;
            synchronized (nk0Var.r) {
                try {
                    ek1Var = null;
                    if (!nk0Var.c()) {
                        nk0Var.t = tn0.M;
                        Log.d("CXCP", "Closed " + nk0Var);
                        uv9 uv9Var = nk0Var.z;
                        nu0 nu0Var = nk0Var.A;
                        nk0Var.z = null;
                        nk0Var.A = null;
                        yi8 yi8Var = nk0Var.x;
                        if (yi8Var != null) {
                            yi8Var.j(null);
                        }
                        yi8 yi8Var2 = nk0Var.C;
                        if (yi8Var2 != null) {
                            yi8Var2.j(null);
                        }
                        nk0Var.C = null;
                        yi8 yi8Var3 = nk0Var.D;
                        if (yi8Var3 != null) {
                            yi8Var3.j(null);
                        }
                        nk0Var.D = null;
                        yi8 yi8Var4 = nk0Var.E;
                        if (yi8Var4 != null) {
                            yi8Var4.j(null);
                        }
                        nk0Var.E = null;
                        wl1.y(nk0Var.j);
                        nk0Var.b(nu0Var, uv9Var);
                        jo0 jo0Var = nk0Var.b;
                        if (jo0Var.n.e || nk0Var.g.a(jo0Var.a)) {
                            Log.d("CXCP", "Quirk: Closing " + vo0.b(nk0Var.b.a) + " during " + nk0Var + "#close");
                            nk0Var.h.a(nk0Var.b.a);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.j0.close();
            this.k0.close();
            this.h0.close();
            this.Z.close();
            f00 f00Var = this.l0;
            f00Var.getClass();
            synchronized (f00Var.c) {
                g00 g00VarA = f00Var.a();
                f00Var.d.remove(this);
                g00 g00VarA2 = f00Var.a();
                if (g00VarA2 != null && !g00VarA2.equals(g00VarA)) {
                    n85 n85Var = f00Var.b;
                    ck1 ck1Var = f00Var.a;
                    c7 c7Var = new c7((Object) f00Var, (Object) g00VarA2, ek1Var, (byte) 4);
                    n85Var.getClass();
                    ck1Var.getClass();
                    rr5.Y(ck1Var, null, lm1.h0, new o50((Object) n85Var, (Object) c7Var, ek1Var, (byte) 9), 1);
                }
            }
            r55.B(this.q0, null);
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fk1 fk1Var) {
        po0 po0Var;
        if (fk1Var instanceof po0) {
            po0Var = (po0) fk1Var;
            int i = po0Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                po0Var.j0 = i - Integer.MIN_VALUE;
            } else {
                po0Var = new po0(this, fk1Var);
            }
        }
        Object objA = po0Var.h0;
        int i2 = po0Var.j0;
        if (i2 == 0) {
            x32.R(objA);
            po0Var.j0 = 1;
            objA = this.p0.a(po0Var);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA);
        }
        return new to0((pr5) objA, this.X, this.r0, this.n0, this.o0);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(int i, Surface surface) throws Exception {
        String strConcat;
        AutoCloseable autoCloseable;
        boolean zIsTerminated;
        Trace.beginSection(tn8.a(i).concat("#setSurface"));
        if (surface != null && !surface.isValid()) {
            Log.w("CXCP", this + "#setSurface: " + surface + " is invalid");
        }
        bt8 bt8Var = this.h0;
        if (bt8Var.h0.keySet().contains(new tn8(i))) {
            qi0.o("Cannot configure surface for ", tn8.a(i), ", it is permanently assigned to ", bt8Var.h0.get(new tn8(i)));
            return;
        }
        synchronized (bt8Var.i0) {
            if (!bt8Var.m0) {
                if (surface != null) {
                    strConcat = "Configured " + tn8.a(i) + " with " + surface;
                } else {
                    strConcat = "Removed surface for ".concat(tn8.a(i));
                }
                Log.i("CXCP", strConcat);
                LinkedHashMap linkedHashMap = bt8Var.j0;
                if (surface == null) {
                    Surface surface2 = (Surface) linkedHashMap.remove(new tn8(i));
                    autoCloseable = (!bt8Var.l0 || surface2 == null) ? null : (AutoCloseable) bt8Var.k0.remove(surface2);
                    bt8Var.d();
                    if (autoCloseable != null) {
                        if (autoCloseable instanceof AutoCloseable) {
                            autoCloseable.close();
                        } else if (autoCloseable instanceof ExecutorService) {
                            ExecutorService executorService = (ExecutorService) autoCloseable;
                            if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                                executorService.shutdown();
                                boolean z = false;
                                while (!zIsTerminated) {
                                    try {
                                        zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                    } catch (InterruptedException unused) {
                                        if (!z) {
                                            executorService.shutdownNow();
                                            z = true;
                                        }
                                    }
                                }
                                if (z) {
                                    Thread.currentThread().interrupt();
                                }
                            }
                        } else if (autoCloseable instanceof TypedArray) {
                            ((TypedArray) autoCloseable).recycle();
                        } else if (autoCloseable instanceof MediaMetadataRetriever) {
                            ((MediaMetadataRetriever) autoCloseable).release();
                        } else {
                            if (!(autoCloseable instanceof MediaDrm)) {
                                w57.a();
                                return;
                            }
                            ((MediaDrm) autoCloseable).release();
                        }
                    }
                } else {
                    Surface surface3 = (Surface) linkedHashMap.get(new tn8(i));
                    bt8Var.j0.put(new tn8(i), surface);
                    if (bt8Var.l0 && !tt3.o0(surface3, surface)) {
                        if (bt8Var.k0.containsKey(surface)) {
                            throw new IllegalStateException(("Surface (" + surface + ") is already in use!").toString());
                        }
                        autoCloseable = (AutoCloseable) eh9.T(bt8Var.k0).remove(surface3);
                        bt8Var.k0.put(surface, bt8Var.Z.a(surface));
                    }
                    bt8Var.d();
                    if (autoCloseable != null) {
                    }
                }
            } else if (surface != null) {
                Log.w("CXCP", "Refusing to configure " + tn8.a(i) + " with " + surface + " after close!");
            }
        }
        Trace.endSection();
    }

    public final String toString() {
        return this.m0.a;
    }
}
