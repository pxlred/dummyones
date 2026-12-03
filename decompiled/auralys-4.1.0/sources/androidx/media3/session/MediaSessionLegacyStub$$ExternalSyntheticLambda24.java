package androidx.media3.session;

import android.graphics.Point;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.session.MediaSessionLegacyStub;
import androidx.room.TransactionExecutor$$ExternalSyntheticLambda0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ImmediateFuture;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionLegacyStub$$ExternalSyntheticLambda24 implements DefaultTrackSelector.TrackInfo.Factory, MediaSessionLegacyStub.SessionTask {
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Cloneable f$2;
    public final /* synthetic */ Parcelable f$3;

    public /* synthetic */ MediaSessionLegacyStub$$ExternalSyntheticLambda24(Object obj, Object obj2, Cloneable cloneable, Parcelable parcelable) {
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = cloneable;
        this.f$3 = parcelable;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RegularImmutableList create(int i, TrackGroup trackGroup, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        Point point;
        int i6;
        TrackGroup trackGroup2 = trackGroup;
        DefaultTrackSelector.Parameters parameters = (DefaultTrackSelector.Parameters) this.f$0;
        String str = (String) this.f$1;
        int[] iArr2 = (int[]) this.f$2;
        Point point2 = (Point) this.f$3;
        int i7 = iArr2[i];
        int i8 = point2 != null ? point2.x : parameters.viewportWidth;
        int i9 = point2 != null ? point2.y : parameters.viewportHeight;
        boolean z = parameters.viewportOrientationMayChange;
        if (i8 == Integer.MAX_VALUE || i9 == Integer.MAX_VALUE) {
            i2 = Integer.MAX_VALUE;
        } else {
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < trackGroup2.length; i11++) {
                Format format = trackGroup2.formats[i11];
                int i12 = format.width;
                int i13 = format.height;
                if (i12 > 0 && i13 > 0) {
                    if (z) {
                        if ((i12 > i13) != (i8 > i9)) {
                            i5 = i9;
                            i4 = i8;
                        }
                        int i14 = i12 * i4;
                        int i15 = i13 * i5;
                        if (i14 < i15) {
                        }
                        i6 = format.width;
                        int i16 = i6 * i13;
                        if (i6 < ((int) (point.x * 0.98f))) {
                        }
                    } else {
                        i4 = i9;
                        i5 = i8;
                        int i142 = i12 * i4;
                        int i152 = i13 * i5;
                        point = i142 < i152 ? new Point(i5, Util.ceilDivide(i152, i12)) : new Point(Util.ceilDivide(i142, i13), i4);
                        i6 = format.width;
                        int i162 = i6 * i13;
                        if (i6 < ((int) (point.x * 0.98f)) && i13 >= ((int) (point.y * 0.98f)) && i162 < i10) {
                            i10 = i162;
                        }
                    }
                }
            }
            i2 = i10;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        int i17 = 0;
        while (i17 < trackGroup2.length) {
            Format format2 = trackGroup2.formats[i17];
            int i18 = format2.width;
            int i19 = (i18 == -1 || (i3 = format2.height) == -1) ? -1 : i18 * i3;
            builder.add((Object) new DefaultTrackSelector.VideoTrackInfo(i, trackGroup2, i17, parameters, iArr[i17], str, i7, i2 == Integer.MAX_VALUE || (i19 != -1 && i19 <= i2)));
            i17++;
            trackGroup2 = trackGroup;
        }
        return builder.build();
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public void run(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.f$0;
        SessionCommand sessionCommand = (SessionCommand) this.f$1;
        Bundle bundle = (Bundle) this.f$2;
        ResultReceiver resultReceiver = (ResultReceiver) this.f$3;
        MediaLibrarySessionImpl mediaLibrarySessionImpl = mediaSessionLegacyStub.sessionImpl;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        ImmediateFuture immediateFutureOnCustomCommandOnHandler = mediaLibrarySessionImpl.onCustomCommandOnHandler(mediaSession$ControllerInfo, sessionCommand, bundle);
        if (resultReceiver != null) {
            immediateFutureOnCustomCommandOnHandler.addListener(new TransactionExecutor$$ExternalSyntheticLambda0(immediateFutureOnCustomCommandOnHandler, resultReceiver, (byte) 12), DirectExecutor.INSTANCE);
        }
    }
}
