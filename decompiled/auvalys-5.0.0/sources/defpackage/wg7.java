package defpackage;

import android.hardware.camera2.CaptureResult;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wg7 implements a63 {
    public final h13 X;
    public final Integer Y;
    public final Long Z;
    public final ed1 h0;
    public final ed1 i0;
    public volatile ny2 j0;
    public volatile ny2 k0;
    public volatile Long l0;
    public rf7 m0;

    public wg7(h13 h13Var, Integer num, Long l) {
        h13Var.getClass();
        this.X = h13Var;
        this.Y = num;
        this.Z = l;
        this.h0 = new ed1();
        this.i0 = new ed1();
    }

    @Override // defpackage.a63
    public final void a() {
        ed1 ed1Var = this.i0;
        ed1Var.j(null);
        this.h0.X(new vg7(3, ed1Var, 2));
    }

    @Override // defpackage.a63
    public final void b() {
        ed1 ed1Var = this.i0;
        ed1Var.j(null);
        this.h0.X(new vg7(3, ed1Var, 2));
    }

    @Override // defpackage.a63
    public final void c() {
        ed1 ed1Var = this.i0;
        ed1Var.j(null);
        this.h0.X(new vg7(3, ed1Var, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(long j, li liVar) {
        boolean z;
        Integer num;
        synchronized (this) {
            rf7 rf7Var = this.m0;
            if (rf7Var != null) {
                z = j >= rf7Var.a;
            }
        }
        if (!z) {
            return false;
        }
        CaptureResult.Key key = CaptureResult.SENSOR_TIMESTAMP;
        key.getClass();
        liVar.getClass();
        Long l = (Long) liVar.X.get(key);
        long frameNumber = liVar.X.getFrameNumber();
        if (l != null && this.l0 == null) {
            this.l0 = l;
        }
        Long l2 = this.l0;
        if (this.Z == null || l2 == null || l == null || l.longValue() - l2.longValue() <= this.Z.longValue()) {
            if (this.k0 == null) {
                this.k0 = new ny2(frameNumber);
            }
            ny2 ny2Var = this.k0;
            if (ny2Var == null || (num = this.Y) == null || frameNumber - ny2Var.a <= num.intValue()) {
                if (!((Boolean) this.X.b(liVar)).booleanValue()) {
                    return false;
                }
                this.j0 = new ny2(liVar.X.getFrameNumber());
                this.h0.X(new vg7(0, liVar, this.i0));
                return true;
            }
            this.j0 = new ny2(frameNumber);
            this.h0.X(new vg7(1, liVar, this.i0));
        } else {
            this.j0 = new ny2(frameNumber);
            this.h0.X(new vg7(2, liVar, this.i0));
        }
        return true;
    }
}
