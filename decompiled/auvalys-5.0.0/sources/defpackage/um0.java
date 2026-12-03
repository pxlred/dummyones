package defpackage;

import android.hardware.camera2.CameraCaptureSession;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class um0 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ um0(Object obj, Object obj2, long j, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        long j = this.Y;
        Object obj = this.h0;
        Object obj2 = this.Z;
        switch (b) {
            case 0:
                ((rr0) obj2).a.onCaptureSequenceCompleted((CameraCaptureSession) obj, -1, j);
                break;
            case 1:
                ((gt1) obj2).g.a(vq9.a(j, (Exception) obj));
                break;
            case 2:
                ((xp2) obj2).j.a(vq9.a(j, (Exception) obj));
                break;
            default:
                yk2 yk2Var = (yk2) ((ya4) obj2).Y;
                String str = ao9.a;
                el2 el2Var = yk2Var.a;
                ku1 ku1Var = el2Var.s;
                ye yeVarZ = ku1Var.Z();
                ku1Var.a0(yeVarZ, 26, new vl1(yeVarZ, obj, j));
                if (el2Var.S == obj) {
                    el2Var.m.g(26, new ju1((byte) 16));
                    break;
                }
                break;
        }
    }
}
