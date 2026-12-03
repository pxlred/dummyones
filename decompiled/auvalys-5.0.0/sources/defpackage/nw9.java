package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nw9 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ AtomicBoolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ nw9(Object obj, AtomicBoolean atomicBoolean, boolean z, boolean z2, byte b) {
        this.X = b;
        this.i0 = obj;
        this.Y = atomicBoolean;
        this.Z = z;
        this.h0 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        boolean z = this.h0;
        boolean z2 = this.Z;
        AtomicBoolean atomicBoolean = this.Y;
        yz4 yz4Var = (yz4) this.i0;
        switch (b) {
            case 0:
                atomicBoolean.set(false);
                ((ka4) yz4Var.d).l0(z2, z);
                break;
            default:
                atomicBoolean.set(false);
                ((ya4) yz4Var.d).T(z2, z);
                break;
        }
    }
}
