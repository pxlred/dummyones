package defpackage;

import android.content.Context;
import android.net.Uri;
import com.auvalys.music.playback.PlaybackService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i71 implements kc0 {
    public final Context X;
    public final ck1 Y;

    public i71(PlaybackService playbackService) {
        this.X = playbackService.getApplicationContext();
        tr8 tr8VarA = ur8.a();
        px1 px1Var = w32.a;
        this.Y = r55.h(bi1.I(tr8VarA, mw1.Z));
    }

    @Override // defpackage.kc0
    public final tk4 H(byte[] bArr) {
        bArr.getClass();
        lz7 lz7Var = new lz7();
        rr5.Y(this.Y, null, null, new h71(bArr, this, lz7Var, null, (byte) 0), 3);
        return lz7Var;
    }

    @Override // defpackage.kc0
    public final tk4 v(Uri uri) {
        uri.getClass();
        lz7 lz7Var = new lz7();
        rr5.Y(this.Y, null, null, new m0((Object) this, (Object) uri, (Object) lz7Var, (ek1) null, (byte) 17), 3);
        return lz7Var;
    }

    @Override // defpackage.kc0
    public final boolean z(String str) {
        return zp8.N(str, "image/", false);
    }
}
