package defpackage;

import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aw6 implements bi4 {
    public static final aw6 m0 = new aw6();
    public int X;
    public int Y;
    public Handler i0;
    public boolean Z = true;
    public boolean h0 = true;
    public final ei4 j0 = new ei4(this, true);
    public final zm2 k0 = new zm2((Object) this, (byte) 15);
    public final cj4 l0 = new cj4(this);

    public final void a() {
        int i = this.Y + 1;
        this.Y = i;
        if (i == 1) {
            if (this.Z) {
                this.j0.d(nh4.ON_RESUME);
                this.Z = false;
            } else {
                Handler handler = this.i0;
                handler.getClass();
                handler.removeCallbacks(this.k0);
            }
        }
    }

    @Override // defpackage.bi4
    public final ei4 g() {
        return this.j0;
    }
}
