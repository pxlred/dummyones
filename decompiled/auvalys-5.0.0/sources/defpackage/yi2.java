package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class yi2 extends bm1 {
    public static final /* synthetic */ int j0 = 0;
    public long Z;
    public boolean h0;
    public et i0;

    @Override // defpackage.bm1
    public final bm1 F0(int i) {
        w02.G(i);
        return this;
    }

    public final void G0(boolean z) {
        long j = this.Z - (z ? 4294967296L : 1L);
        this.Z = j;
        if (j <= 0 && this.h0) {
            shutdown();
        }
    }

    public final void H0(s32 s32Var) {
        et etVar = this.i0;
        if (etVar == null) {
            etVar = new et();
            this.i0 = etVar;
        }
        etVar.addLast(s32Var);
    }

    public final void I0(boolean z) {
        this.Z = (z ? 4294967296L : 1L) + this.Z;
        if (z) {
            return;
        }
        this.h0 = true;
    }

    public abstract long J0();

    public final boolean K0() {
        et etVar = this.i0;
        if (etVar == null) {
            return false;
        }
        s32 s32Var = (s32) (etVar.isEmpty() ? null : etVar.removeFirst());
        if (s32Var == null) {
            return false;
        }
        s32Var.run();
        return true;
    }

    public abstract void shutdown();
}
