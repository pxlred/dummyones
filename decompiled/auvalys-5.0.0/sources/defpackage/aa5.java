package defpackage;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aa5 extends MediaController.Callback {
    public final WeakReference a;

    public aa5(ib5 ib5Var) {
        this.a = new WeakReference(ib5Var);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
        ib5 ib5Var = (ib5) this.a.get();
        if (ib5Var == null || playbackInfo == null) {
            return;
        }
        int playbackType = playbackInfo.getPlaybackType();
        String volumeControlId = Build.VERSION.SDK_INT >= 30 ? playbackInfo.getVolumeControlId() : null;
        boolean z = true;
        if (playbackType == 1 && volumeControlId != null) {
            z = false;
        }
        w02.A(z);
        l78 l78Var = new l78(playbackType, ty.b(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume(), volumeControlId);
        jb5 jb5Var = ib5Var.e;
        na6 na6Var = jb5Var.n;
        jb5Var.n = new na6(l78Var, (zg6) na6Var.d, (xc5) na6Var.e, (List) na6Var.f, (CharSequence) na6Var.g, na6Var.a, na6Var.b, (Bundle) na6Var.h);
        ib5Var.e();
    }

    @Override // android.media.session.MediaController.Callback
    public final void onExtrasChanged(Bundle bundle) {
        Bundle bundleK = ao9.k(bundle);
        ib5 ib5Var = (ib5) this.a.get();
        if (ib5Var != null) {
            jb5 jb5Var = ib5Var.e;
            if (bundleK == null) {
                bundleK = new Bundle();
            }
            Bundle bundle2 = bundleK;
            na6 na6Var = jb5Var.n;
            jb5Var.n = new na6((l78) na6Var.c, (zg6) na6Var.d, (xc5) na6Var.e, (List) na6Var.f, (CharSequence) na6Var.g, na6Var.a, na6Var.b, bundle2);
            jb5Var.o = true;
            ib5Var.e();
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        xc5 xc5VarCreateFromParcel;
        ib5 ib5Var = (ib5) this.a.get();
        if (ib5Var != null) {
            ot otVar = xc5.h0;
            if (mediaMetadata != null) {
                Parcel parcelObtain = Parcel.obtain();
                mediaMetadata.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                xc5VarCreateFromParcel = xc5.CREATOR.createFromParcel(parcelObtain);
                parcelObtain.recycle();
                xc5VarCreateFromParcel.Y = mediaMetadata;
            } else {
                xc5VarCreateFromParcel = null;
            }
            xc5 xc5Var = xc5VarCreateFromParcel;
            jb5 jb5Var = ib5Var.e;
            na6 na6Var = jb5Var.n;
            jb5Var.n = new na6((l78) na6Var.c, (zg6) na6Var.d, xc5Var, (List) na6Var.f, (CharSequence) na6Var.g, na6Var.a, na6Var.b, (Bundle) na6Var.h);
            ib5Var.e();
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        ib5 ib5Var = (ib5) this.a.get();
        if (ib5Var == null || ib5Var.c != null) {
            return;
        }
        ib5Var.b(zg6.a(playbackState));
    }

    @Override // android.media.session.MediaController.Callback
    public final void onQueueChanged(List list) {
        ib5 ib5Var = (ib5) this.a.get();
        if (ib5Var != null) {
            ArrayList arrayListA = vd5.a(list);
            jb5 jb5Var = ib5Var.e;
            na6 na6Var = jb5Var.n;
            jb5Var.n = new na6((l78) na6Var.c, (zg6) na6Var.d, (xc5) na6Var.e, jb5.W0(arrayListA), (CharSequence) na6Var.g, na6Var.a, na6Var.b, (Bundle) na6Var.h);
            ib5Var.e();
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onQueueTitleChanged(CharSequence charSequence) {
        ib5 ib5Var = (ib5) this.a.get();
        if (ib5Var != null) {
            jb5 jb5Var = ib5Var.e;
            na6 na6Var = jb5Var.n;
            jb5Var.n = new na6((l78) na6Var.c, (zg6) na6Var.d, (xc5) na6Var.e, (List) na6Var.f, charSequence, na6Var.a, na6Var.b, (Bundle) na6Var.h);
            ib5Var.e();
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionDestroyed() {
        ib5 ib5Var = (ib5) this.a.get();
        if (ib5Var != null) {
            ib5Var.e.b.V0();
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionEvent(String str, Bundle bundle) {
        Bundle bundleK = ao9.k(bundle);
        ib5 ib5Var = (ib5) this.a.get();
        if (ib5Var != null) {
            jb5 jb5Var = ib5Var.e;
            if (str == null) {
                return;
            }
            if (bundleK == null) {
                bundleK = Bundle.EMPTY;
            }
            y95 y95Var = jb5Var.b;
            y95Var.getClass();
            w02.L(Looper.myLooper() == y95Var.e.getLooper());
            y95Var.d.v(new ey7(str, bundleK));
        }
    }
}
