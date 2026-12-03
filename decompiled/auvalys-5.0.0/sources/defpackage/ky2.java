package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ky2 implements cf7 {
    public final sn8 X;
    public final ey2 Y;
    public final ng5 Z;
    public final bq0 h0;
    public final lp0 i0;
    public final a65 j0;
    public final CopyOnWriteArrayList k0;
    public final oy l0;
    public final my m0;
    public final my n0;
    public final int o0;

    public ky2(sn8 sn8Var, ey2 ey2Var, ng5 ng5Var, bq0 bq0Var, lp0 lp0Var) {
        sn8Var.getClass();
        ey2Var.getClass();
        ng5Var.getClass();
        bq0Var.getClass();
        lp0Var.getClass();
        this.X = sn8Var;
        this.Y = ey2Var;
        this.Z = ng5Var;
        this.h0 = bq0Var;
        this.i0 = lp0Var;
        a65 a65Var = new a65();
        ArrayList arrayList = sn8Var.l0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
        }
        this.j0 = a65Var.b();
        this.k0 = new CopyOnWriteArrayList();
        this.l0 = rw.v();
        this.m0 = rw.u(0);
        this.n0 = rw.u(0);
        lp0 lp0Var2 = this.i0;
        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_PIPELINE_MAX_DEPTH;
        key.getClass();
        Byte b = (Byte) ((uk0) lp0Var2).h(key);
        this.o0 = b != null ? v62.B(b.byteValue(), 2, 8) : 2;
    }

    @Override // defpackage.cf7
    public final void y(km0 km0Var, long j, long j2) {
        km0Var.getClass();
        this.h0.d.b(dj9.a);
    }
}
