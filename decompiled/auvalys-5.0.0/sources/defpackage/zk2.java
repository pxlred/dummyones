package defpackage;

import android.media.MediaFormat;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zk2 implements uq9, mi6 {
    public uq9 X;
    public zk2 Y;

    @Override // defpackage.mi6
    public final void a(int i, Object obj) {
        if (i == 7) {
            this.X = (uq9) obj;
            return;
        }
        if (i == 8) {
            this.Y = (zk2) obj;
        } else if (i == 10000 && obj != null) {
            df5.b();
        }
    }

    @Override // defpackage.uq9
    public final void b(long j, long j2, jx2 jx2Var, MediaFormat mediaFormat) {
        uq9 uq9Var = this.X;
        if (uq9Var != null) {
            uq9Var.b(j, j2, jx2Var, mediaFormat);
        }
    }

    public final void c() {
        zk2 zk2Var = this.Y;
        if (zk2Var != null) {
            zk2Var.c();
        }
    }

    public final void d() {
        zk2 zk2Var = this.Y;
        if (zk2Var != null) {
            zk2Var.d();
        }
    }
}
