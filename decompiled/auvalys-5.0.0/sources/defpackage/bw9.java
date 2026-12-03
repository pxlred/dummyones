package defpackage;

import android.media.VolumeProvider;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bw9 extends VolumeProvider {
    public final /* synthetic */ oe5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw9(oe5 oe5Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = oe5Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        oe5 oe5Var = this.a;
        ao9.P(oe5Var.f, new ne5(oe5Var.g, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        oe5 oe5Var = this.a;
        ao9.P(oe5Var.f, new ne5(oe5Var.g, i, (byte) 0));
    }
}
