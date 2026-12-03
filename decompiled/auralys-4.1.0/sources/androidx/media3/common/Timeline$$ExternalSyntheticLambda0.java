package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.StreamVolumeManager$StreamVolumeState;
import com.google.common.base.Function;
import java.util.ArrayList;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class Timeline$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ int f$0;

    public /* synthetic */ Timeline$$ExternalSyntheticLambda0(byte b, int i) {
        this.$r8$classId = b;
        this.f$0 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0148  */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        AdPlaybackState adPlaybackState;
        AdPlaybackState.AdGroup[] adGroupArr;
        int i;
        MediaItem[] mediaItemArr;
        MediaItem mediaItemBuild;
        AdPlaybackState.SkipInfo[] skipInfoArr;
        byte b = this.$r8$classId;
        int i2 = this.f$0;
        switch (b) {
            case 0:
                Bundle bundle = (Bundle) obj;
                Bundle bundle2 = bundle.getBundle(Timeline.Window.FIELD_MEDIA_ITEM);
                MediaItem mediaItemFromBundle = bundle2 != null ? MediaItem.fromBundle(i2, bundle2) : MediaItem.EMPTY;
                long j = bundle.getLong(Timeline.Window.FIELD_PRESENTATION_START_TIME_MS, -9223372036854775807L);
                long j2 = bundle.getLong(Timeline.Window.FIELD_WINDOW_START_TIME_MS, -9223372036854775807L);
                long j3 = bundle.getLong(Timeline.Window.FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS, -9223372036854775807L);
                boolean z = bundle.getBoolean(Timeline.Window.FIELD_IS_SEEKABLE, false);
                boolean z2 = bundle.getBoolean(Timeline.Window.FIELD_IS_DYNAMIC, false);
                Bundle bundle3 = bundle.getBundle(Timeline.Window.FIELD_LIVE_CONFIGURATION);
                MediaItem.LiveConfiguration liveConfigurationFromBundle = bundle3 != null ? MediaItem.LiveConfiguration.fromBundle(bundle3) : null;
                boolean z3 = bundle.getBoolean(Timeline.Window.FIELD_IS_PLACEHOLDER, false);
                long j4 = bundle.getLong(Timeline.Window.FIELD_DEFAULT_POSITION_US, 0L);
                long j5 = bundle.getLong(Timeline.Window.FIELD_DURATION_US, -9223372036854775807L);
                int i3 = bundle.getInt(Timeline.Window.FIELD_FIRST_PERIOD_INDEX, 0);
                int i4 = bundle.getInt(Timeline.Window.FIELD_LAST_PERIOD_INDEX, 0);
                long j6 = bundle.getLong(Timeline.Window.FIELD_POSITION_IN_FIRST_PERIOD_US, 0L);
                Timeline.Window window = new Timeline.Window();
                window.set(Timeline.Window.FAKE_WINDOW_UID, mediaItemFromBundle, j, j2, j3, z, z2, liveConfigurationFromBundle, j4, j5, i3, i4, j6);
                window.isPlaceholder = z3;
                return window;
            case 1:
                Bundle bundle4 = (Bundle) obj;
                int i5 = bundle4.getInt(Timeline.Period.FIELD_WINDOW_INDEX, 0);
                long j7 = bundle4.getLong(Timeline.Period.FIELD_DURATION_US, -9223372036854775807L);
                long j8 = bundle4.getLong(Timeline.Period.FIELD_POSITION_IN_WINDOW_US, 0L);
                boolean z4 = bundle4.getBoolean(Timeline.Period.FIELD_PLACEHOLDER, false);
                Bundle bundle5 = bundle4.getBundle(Timeline.Period.FIELD_AD_PLAYBACK_STATE);
                if (bundle5 != null) {
                    ArrayList parcelableArrayList = bundle5.getParcelableArrayList(AdPlaybackState.FIELD_AD_GROUPS);
                    if (parcelableArrayList == null) {
                        adGroupArr = new AdPlaybackState.AdGroup[0];
                    } else {
                        AdPlaybackState.AdGroup[] adGroupArr2 = new AdPlaybackState.AdGroup[parcelableArrayList.size()];
                        for (int i6 = 0; i6 < parcelableArrayList.size(); i6++) {
                            Bundle bundle6 = (Bundle) parcelableArrayList.get(i6);
                            long j9 = bundle6.getLong(AdPlaybackState.AdGroup.FIELD_TIME_US);
                            int i7 = bundle6.getInt(AdPlaybackState.AdGroup.FIELD_COUNT);
                            int i8 = bundle6.getInt(AdPlaybackState.AdGroup.FIELD_ORIGINAL_COUNT);
                            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(AdPlaybackState.AdGroup.FIELD_URIS);
                            ArrayList parcelableArrayList3 = bundle6.getParcelableArrayList(AdPlaybackState.AdGroup.FIELD_MEDIA_ITEMS);
                            int[] intArray = bundle6.getIntArray(AdPlaybackState.AdGroup.FIELD_STATES);
                            long[] longArray = bundle6.getLongArray(AdPlaybackState.AdGroup.FIELD_DURATIONS_US);
                            long j10 = bundle6.getLong(AdPlaybackState.AdGroup.FIELD_CONTENT_RESUME_OFFSET_US);
                            boolean z5 = bundle6.getBoolean(AdPlaybackState.AdGroup.FIELD_IS_SERVER_SIDE_INSERTED);
                            ArrayList<String> stringArrayList = bundle6.getStringArrayList(AdPlaybackState.AdGroup.FIELD_IDS);
                            ArrayList parcelableArrayList4 = bundle6.getParcelableArrayList(AdPlaybackState.AdGroup.FIELD_SKIP_INFOS);
                            boolean z6 = bundle6.getBoolean(AdPlaybackState.AdGroup.FIELD_IS_PLACEHOLDER);
                            if (intArray == null) {
                                intArray = new int[0];
                            }
                            int[] iArr = intArray;
                            if (parcelableArrayList3 != null) {
                                MediaItem[] mediaItemArr2 = new MediaItem[parcelableArrayList3.size()];
                                for (int i9 = 0; i9 < parcelableArrayList3.size(); i9++) {
                                    Bundle bundle7 = (Bundle) parcelableArrayList3.get(i9);
                                    mediaItemArr2[i9] = bundle7 == null ? null : MediaItem.fromBundle(i2, bundle7);
                                }
                                mediaItemArr = mediaItemArr2;
                            } else if (parcelableArrayList2 != null) {
                                MediaItem[] mediaItemArr3 = new MediaItem[parcelableArrayList2.size()];
                                for (int i10 = 0; i10 < parcelableArrayList2.size(); i10++) {
                                    Uri uri = (Uri) parcelableArrayList2.get(i10);
                                    if (uri == null) {
                                        mediaItemBuild = null;
                                    } else {
                                        MediaItem mediaItem = MediaItem.EMPTY;
                                        MediaItem.Builder builder = new MediaItem.Builder();
                                        builder.uri = uri;
                                        mediaItemBuild = builder.build();
                                    }
                                    mediaItemArr3[i10] = mediaItemBuild;
                                }
                                mediaItemArr = mediaItemArr3;
                            } else {
                                i = 0;
                                mediaItemArr = new MediaItem[0];
                                long[] jArr = longArray != null ? new long[i] : longArray;
                                String[] strArr = new String[i];
                                if (stringArrayList != null) {
                                    strArr = (String[]) stringArrayList.toArray(strArr);
                                }
                                String[] strArr2 = strArr;
                                if (parcelableArrayList4 != null) {
                                    skipInfoArr = new AdPlaybackState.SkipInfo[i];
                                } else {
                                    skipInfoArr = new AdPlaybackState.SkipInfo[parcelableArrayList4.size()];
                                    for (int i11 = 0; i11 < parcelableArrayList4.size(); i11++) {
                                        Bundle bundle8 = (Bundle) parcelableArrayList4.get(i11);
                                        skipInfoArr[i11] = bundle8 == null ? null : new AdPlaybackState.SkipInfo(bundle8.getLong(AdPlaybackState.SkipInfo.FIELD_SKIP_OFFSET_US), bundle8.getLong(AdPlaybackState.SkipInfo.FIELD_SKIP_DURATION_US), bundle8.getString(AdPlaybackState.SkipInfo.FIELD_LABEL_ID));
                                    }
                                }
                                adGroupArr2[i6] = new AdPlaybackState.AdGroup(j9, i7, i8, iArr, mediaItemArr, jArr, j10, z5, strArr2, skipInfoArr, z6);
                            }
                            i = 0;
                            if (longArray != null) {
                            }
                            String[] strArr3 = new String[i];
                            if (stringArrayList != null) {
                            }
                            String[] strArr22 = strArr3;
                            if (parcelableArrayList4 != null) {
                            }
                            adGroupArr2[i6] = new AdPlaybackState.AdGroup(j9, i7, i8, iArr, mediaItemArr, jArr, j10, z5, strArr22, skipInfoArr, z6);
                        }
                        adGroupArr = adGroupArr2;
                    }
                    adPlaybackState = new AdPlaybackState(adGroupArr, bundle5.getLong(AdPlaybackState.FIELD_AD_RESUME_POSITION_US, 0L), bundle5.getLong(AdPlaybackState.FIELD_CONTENT_DURATION_US, -9223372036854775807L), bundle5.getInt(AdPlaybackState.FIELD_REMOVED_AD_GROUP_COUNT, 0));
                } else {
                    adPlaybackState = AdPlaybackState.NONE;
                }
                AdPlaybackState adPlaybackState2 = adPlaybackState;
                Timeline.Period period = new Timeline.Period();
                period.set(null, null, i5, j7, j8, adPlaybackState2, z4);
                return period;
            case 2:
                return Integer.valueOf(i2);
            default:
                StreamVolumeManager$StreamVolumeState streamVolumeManager$StreamVolumeState = (StreamVolumeManager$StreamVolumeState) obj;
                int i12 = streamVolumeManager$StreamVolumeState.streamType;
                int i13 = streamVolumeManager$StreamVolumeState.minVolume;
                return new StreamVolumeManager$StreamVolumeState(i2 == 0, i12, (i2 < i13 || i2 > streamVolumeManager$StreamVolumeState.maxVolume) ? streamVolumeManager$StreamVolumeState.volume : i2, i13, streamVolumeManager$StreamVolumeState.maxVolume);
        }
    }
}
