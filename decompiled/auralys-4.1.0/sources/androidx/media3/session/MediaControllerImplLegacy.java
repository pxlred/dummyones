package androidx.media3.session;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.SurfaceHolder;
import androidx.collection.ArrayMap;
import androidx.compose.foundation.text.TextLinkScope$$ExternalSyntheticLambda10;
import androidx.compose.ui.text.input.GapBuffer;
import androidx.core.provider.CallbackWrapper;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.BitmapLoader;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.ListenerSet$$ExternalSyntheticLambda0;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.drm.DefaultDrmSession;
import androidx.media3.session.CommandButton;
import androidx.media3.session.LegacyConversions;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerImplLegacy;
import androidx.media3.session.QueueTimeline;
import androidx.media3.session.SessionCommand;
import androidx.media3.session.legacy.MediaBrowserCompat;
import androidx.media3.session.legacy.MediaControllerCompat$Callback$CallbackStub;
import androidx.media3.session.legacy.MediaControllerCompat$Callback$MediaControllerCallback;
import androidx.media3.session.legacy.MediaControllerCompat$MediaControllerImplApi23;
import androidx.media3.session.legacy.MediaControllerCompat$PlaybackInfo;
import androidx.media3.session.legacy.MediaDescriptionCompat;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.MediaSessionCompat$QueueItem;
import androidx.media3.session.legacy.PlaybackStateCompat;
import androidx.room.TransactionExecutor$$ExternalSyntheticLambda0;
import coil3.util.UtilsKt;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.materialkolor.quantize.QuantizerWu;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MediaControllerImplLegacy implements MediaController.MediaControllerImpl {
    public final BitmapLoader bitmapLoader;
    public MediaBrowserCompat browserCompat;
    public boolean connected;
    public final Bundle connectionHints;
    public final Context context;
    public CallbackWrapper controllerCompat;
    public final ControllerCompatCallback controllerCompatCallback;
    public boolean hasInitializedLegacyPlaylist;
    public boolean hasPendingExtrasChange;
    public final MediaController instance;
    public final ListenerSet listeners;
    public boolean released;
    public final SessionToken token;
    public LegacyPlayerInfo legacyPlayerInfo = new LegacyPlayerInfo();
    public LegacyPlayerInfo pendingLegacyPlayerInfo = new LegacyPlayerInfo();
    public QuantizerWu controllerInfo = new QuantizerWu((byte) 5);
    public final byte platformSessionCallbackAggregationTimeoutMs = 100;
    public long currentPositionMs = -9223372036854775807L;
    public long lastSetPlayWhenReadyCalledTimeMs = -9223372036854775807L;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class ControllerCompatCallback implements IBinder.DeathRecipient {
        public final MediaControllerCompat$Callback$MediaControllerCallback callbackFwk = new MediaController.Callback(this) { // from class: androidx.media3.session.legacy.MediaControllerCompat$Callback$MediaControllerCallback
            public final WeakReference callback;

            {
                this.callback = new WeakReference(this);
            }

            @Override // android.media.session.MediaController.Callback
            public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) this.callback.get();
                if (controllerCompatCallback == null || playbackInfo == null) {
                    return;
                }
                int playbackType = playbackInfo.getPlaybackType();
                String volumeControlId = Build.VERSION.SDK_INT >= 30 ? playbackInfo.getVolumeControlId() : null;
                boolean z = true;
                if (playbackType == 1 && volumeControlId != null) {
                    z = false;
                }
                UtilsKt.checkArgument(z);
                MediaControllerCompat$PlaybackInfo mediaControllerCompat$PlaybackInfo = new MediaControllerCompat$PlaybackInfo(playbackType, AudioAttributes.fromPlatformAudioAttributes(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume(), volumeControlId);
                MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                MediaControllerImplLegacy.LegacyPlayerInfo legacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo;
                mediaControllerImplLegacy.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo(mediaControllerCompat$PlaybackInfo, legacyPlayerInfo.playbackStateCompat, legacyPlayerInfo.mediaMetadataCompat, legacyPlayerInfo.queue, legacyPlayerInfo.queueTitle, legacyPlayerInfo.repeatMode, legacyPlayerInfo.shuffleMode, legacyPlayerInfo.sessionExtras);
                controllerCompatCallback.startWaitingForPendingChanges();
            }

            @Override // android.media.session.MediaController.Callback
            public final void onExtrasChanged(Bundle bundle) {
                Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(bundle);
                MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) this.callback.get();
                if (controllerCompatCallback != null) {
                    MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                    if (bundleConvertToNullIfInvalid == null) {
                        bundleConvertToNullIfInvalid = new Bundle();
                    }
                    Bundle bundle2 = bundleConvertToNullIfInvalid;
                    MediaControllerImplLegacy.LegacyPlayerInfo legacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo;
                    mediaControllerImplLegacy.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo(legacyPlayerInfo.playbackInfoCompat, legacyPlayerInfo.playbackStateCompat, legacyPlayerInfo.mediaMetadataCompat, legacyPlayerInfo.queue, legacyPlayerInfo.queueTitle, legacyPlayerInfo.repeatMode, legacyPlayerInfo.shuffleMode, bundle2);
                    mediaControllerImplLegacy.hasPendingExtrasChange = true;
                    controllerCompatCallback.startWaitingForPendingChanges();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(MediaMetadata mediaMetadata) {
                MediaMetadataCompat mediaMetadataCompatCreateFromParcel;
                MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) this.callback.get();
                if (controllerCompatCallback != null) {
                    ArrayMap arrayMap = MediaMetadataCompat.METADATA_KEYS_TYPE;
                    if (mediaMetadata != null) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaMetadata.writeToParcel(parcelObtain, 0);
                        parcelObtain.setDataPosition(0);
                        mediaMetadataCompatCreateFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain);
                        parcelObtain.recycle();
                        mediaMetadataCompatCreateFromParcel.metadataFwk = mediaMetadata;
                    } else {
                        mediaMetadataCompatCreateFromParcel = null;
                    }
                    MediaMetadataCompat mediaMetadataCompat = mediaMetadataCompatCreateFromParcel;
                    MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                    MediaControllerImplLegacy.LegacyPlayerInfo legacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo;
                    mediaControllerImplLegacy.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo(legacyPlayerInfo.playbackInfoCompat, legacyPlayerInfo.playbackStateCompat, mediaMetadataCompat, legacyPlayerInfo.queue, legacyPlayerInfo.queueTitle, legacyPlayerInfo.repeatMode, legacyPlayerInfo.shuffleMode, legacyPlayerInfo.sessionExtras);
                    controllerCompatCallback.startWaitingForPendingChanges();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(PlaybackState playbackState) {
                MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) this.callback.get();
                if (controllerCompatCallback == null || controllerCompatCallback.iControllerCallback != null) {
                    return;
                }
                controllerCompatCallback.onPlaybackStateChanged(PlaybackStateCompat.fromPlaybackState(playbackState));
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueChanged(List list) {
                MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) this.callback.get();
                if (controllerCompatCallback != null) {
                    ArrayList arrayListFromQueueItemList = MediaSessionCompat$QueueItem.fromQueueItemList(list);
                    MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                    MediaControllerImplLegacy.LegacyPlayerInfo legacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo;
                    mediaControllerImplLegacy.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo(legacyPlayerInfo.playbackInfoCompat, legacyPlayerInfo.playbackStateCompat, legacyPlayerInfo.mediaMetadataCompat, MediaControllerImplLegacy.convertToNonNullQueueItemList(arrayListFromQueueItemList), legacyPlayerInfo.queueTitle, legacyPlayerInfo.repeatMode, legacyPlayerInfo.shuffleMode, legacyPlayerInfo.sessionExtras);
                    controllerCompatCallback.startWaitingForPendingChanges();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueTitleChanged(CharSequence charSequence) {
                MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) this.callback.get();
                if (controllerCompatCallback != null) {
                    MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                    MediaControllerImplLegacy.LegacyPlayerInfo legacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo;
                    mediaControllerImplLegacy.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo(legacyPlayerInfo.playbackInfoCompat, legacyPlayerInfo.playbackStateCompat, legacyPlayerInfo.mediaMetadataCompat, legacyPlayerInfo.queue, charSequence, legacyPlayerInfo.repeatMode, legacyPlayerInfo.shuffleMode, legacyPlayerInfo.sessionExtras);
                    controllerCompatCallback.startWaitingForPendingChanges();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionDestroyed() {
                MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) this.callback.get();
                if (controllerCompatCallback != null) {
                    MediaControllerImplLegacy.this.instance.release();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionEvent(String str, Bundle bundle) {
                Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(bundle);
                MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) this.callback.get();
                if (controllerCompatCallback != null) {
                    MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                    if (str == null) {
                        return;
                    }
                    if (bundleConvertToNullIfInvalid == null) {
                        bundleConvertToNullIfInvalid = Bundle.EMPTY;
                    }
                    androidx.media3.session.MediaController mediaController = mediaControllerImplLegacy.instance;
                    mediaController.getClass();
                    UtilsKt.checkState(Looper.myLooper() == mediaController.applicationHandler.getLooper());
                    mediaController.listener.onCustomCommand(new SessionCommand(str, bundleConvertToNullIfInvalid));
                }
            }
        };
        public DefaultDrmSession.RequestHandler handler;
        public MediaControllerCompat$Callback$CallbackStub iControllerCallback;
        public final Handler pendingChangesHandler;

        /* JADX WARN: Type inference failed for: r3v1, types: [androidx.media3.session.legacy.MediaControllerCompat$Callback$MediaControllerCallback] */
        public ControllerCompatCallback(Looper looper) {
            this.pendingChangesHandler = new Handler(looper, new ListenerSet$$ExternalSyntheticLambda0((byte) 4, this));
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            postToHandler(8, null);
        }

        public final void onCaptioningEnabledChanged(boolean z) {
            MediaController mediaController = MediaControllerImplLegacy.this.instance;
            mediaController.getClass();
            UtilsKt.checkState(Looper.myLooper() == mediaController.applicationHandler.getLooper());
            MediaController.Listener listener = mediaController.listener;
            new Bundle().putBoolean("androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED", z);
            listener.onCustomCommand(new SessionCommand("androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED", Bundle.EMPTY));
        }

        public final void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
            MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
            LegacyPlayerInfo legacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo;
            mediaControllerImplLegacy.pendingLegacyPlayerInfo = new LegacyPlayerInfo(legacyPlayerInfo.playbackInfoCompat, MediaControllerImplLegacy.convertToSafePlaybackStateCompat(playbackStateCompat), legacyPlayerInfo.mediaMetadataCompat, legacyPlayerInfo.queue, legacyPlayerInfo.queueTitle, legacyPlayerInfo.repeatMode, legacyPlayerInfo.shuffleMode, legacyPlayerInfo.sessionExtras);
            startWaitingForPendingChanges();
        }

        public final void postToHandler(int i, Object obj) {
            DefaultDrmSession.RequestHandler requestHandler = this.handler;
            if (requestHandler != null) {
                requestHandler.obtainMessage(i, obj).sendToTarget();
            }
        }

        public final void setHandler(Handler handler) {
            if (handler != null) {
                DefaultDrmSession.RequestHandler requestHandler = new DefaultDrmSession.RequestHandler(this, handler.getLooper());
                this.handler = requestHandler;
                requestHandler.isReleased = true;
            } else {
                DefaultDrmSession.RequestHandler requestHandler2 = this.handler;
                if (requestHandler2 != null) {
                    requestHandler2.isReleased = false;
                    requestHandler2.removeCallbacksAndMessages(null);
                    this.handler = null;
                }
            }
        }

        public final void startWaitingForPendingChanges() {
            Handler handler = this.pendingChangesHandler;
            if (handler.hasMessages(1)) {
                return;
            }
            handler.sendEmptyMessageDelayed(1, MediaControllerImplLegacy.this.platformSessionCallbackAggregationTimeoutMs);
        }
    }

    public MediaControllerImplLegacy(Context context, MediaController mediaController, SessionToken sessionToken, Bundle bundle, Looper looper, BitmapLoader bitmapLoader) {
        this.listeners = new ListenerSet(looper, new MediaControllerImplLegacy$$ExternalSyntheticLambda2(this));
        this.context = context;
        this.instance = mediaController;
        this.controllerCompatCallback = new ControllerCompatCallback(looper);
        this.token = sessionToken;
        this.connectionHints = bundle;
        this.bitmapLoader = bitmapLoader;
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
    }

    public static boolean canInitializeLegacyPlaylist(QuantizerWu quantizerWu) {
        PlayerInfo playerInfo = (PlayerInfo) quantizerWu.weights;
        if (playerInfo.playbackState == 1 || playerInfo.timeline.isEmpty()) {
            return false;
        }
        return ((Player.Commands) quantizerWu.momentsG).contains(2) || ((PlayerInfo) quantizerWu.weights).playWhenReady;
    }

    public static List convertToNonNullQueueItemList(ArrayList arrayList) {
        if (arrayList == null) {
            return Collections.EMPTY_LIST;
        }
        Splitter splitter = MediaUtils.defaultBrowserRoot;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj != null) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static PlaybackStateCompat convertToSafePlaybackStateCompat(PlaybackStateCompat playbackStateCompat) {
        if (playbackStateCompat == null) {
            return null;
        }
        if (playbackStateCompat.speed > CropImageView.DEFAULT_ASPECT_RATIO) {
            return playbackStateCompat;
        }
        Log.w("MCImplLegacy", "Adjusting playback speed to 1.0f because negative playback speed isn't supported.");
        ArrayList arrayList = new ArrayList();
        long j = playbackStateCompat.bufferedPosition;
        long j2 = playbackStateCompat.actions;
        int i = playbackStateCompat.errorCode;
        CharSequence charSequence = playbackStateCompat.errorMessage;
        List list = playbackStateCompat.customActions;
        if (list != null) {
            arrayList.addAll(list);
        }
        return new PlaybackStateCompat(playbackStateCompat.state, playbackStateCompat.position, j, 1.0f, j2, i, charSequence, playbackStateCompat.updateTime, arrayList, playbackStateCompat.activeItemId, playbackStateCompat.extras);
    }

    public static Player.PositionInfo createPositionInfo(int i, MediaItem mediaItem, long j, boolean z) {
        return new Player.PositionInfo(null, i, mediaItem, null, i, j, j, z ? 0 : -1, z ? 0 : -1);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void addListener(Player.Listener listener) {
        this.listeners.add(listener);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void addMediaItems(int i, List list) {
        UtilsKt.checkArgument(i >= 0);
        if (list.isEmpty()) {
            return;
        }
        QueueTimeline queueTimeline = (QueueTimeline) ((PlayerInfo) this.controllerInfo.weights).timeline;
        if (queueTimeline.isEmpty()) {
            setMediaItems(list, 0, -9223372036854775807L);
            return;
        }
        int iMin = Math.min(i, getCurrentTimeline().getWindowCount());
        QueueTimeline queueTimelineCopyWithNewMediaItems = queueTimeline.copyWithNewMediaItems(iMin, list);
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        int size = list.size();
        if (currentMediaItemIndex >= iMin) {
            currentMediaItemIndex += size;
        }
        PlayerInfo playerInfoCopyWithTimelineAndMediaItemIndex = ((PlayerInfo) this.controllerInfo.weights).copyWithTimelineAndMediaItemIndex(queueTimelineCopyWithNewMediaItems, currentMediaItemIndex);
        QuantizerWu quantizerWu = this.controllerInfo;
        updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithTimelineAndMediaItemIndex, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        if (this.hasInitializedLegacyPlaylist) {
            addQueueItems(iMin, list);
        }
    }

    public final void addQueueItems(int i, List list) {
        ArrayList arrayList = new ArrayList();
        MediaControllerImplLegacy$$ExternalSyntheticLambda3 mediaControllerImplLegacy$$ExternalSyntheticLambda3 = new MediaControllerImplLegacy$$ExternalSyntheticLambda3(this, new AtomicInteger(0), list, arrayList, i, (byte) 0);
        for (int i2 = 0; i2 < list.size(); i2++) {
            byte[] bArr = ((MediaItem) list.get(i2)).mediaMetadata.artworkData;
            if (bArr == null) {
                arrayList.add(null);
                mediaControllerImplLegacy$$ExternalSyntheticLambda3.run();
            } else {
                ListenableFuture listenableFutureDecodeBitmap = this.bitmapLoader.decodeBitmap(bArr);
                arrayList.add(listenableFutureDecodeBitmap);
                Handler handler = this.instance.applicationHandler;
                Objects.requireNonNull(handler);
                listenableFutureDecodeBitmap.addListener(mediaControllerImplLegacy$$ExternalSyntheticLambda3, new DefaultMediaNotificationProvider$$ExternalSyntheticLambda1(handler, (byte) 0));
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void clearMediaItems() {
        removeMediaItems(0, Integer.MAX_VALUE);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void connect() {
        SessionToken sessionToken = this.token;
        int type = sessionToken.impl.getType();
        MediaController mediaController = this.instance;
        if (type != 0) {
            mediaController.runOnApplicationLooper(new MediaControllerImplLegacy$$ExternalSyntheticLambda1(this, (byte) 1));
            return;
        }
        Object binder = sessionToken.impl.getBinder();
        binder.getClass();
        mediaController.runOnApplicationLooper(new TransactionExecutor$$ExternalSyntheticLambda0((Object) this, binder, (byte) 4));
        mediaController.applicationHandler.postDelayed(new MediaControllerImplLegacy$$ExternalSyntheticLambda1(this, (byte) 0), 500L);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void decreaseDeviceVolume(int i) {
        int deviceVolume = getDeviceVolume() - 1;
        if (deviceVolume >= getDeviceInfo().minVolume) {
            PlayerInfo playerInfoCopyWithDeviceVolume = ((PlayerInfo) this.controllerInfo.weights).copyWithDeviceVolume(deviceVolume, isDeviceMuted());
            QuantizerWu quantizerWu = this.controllerInfo;
            updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithDeviceVolume, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        }
        ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).controllerFwk.adjustVolume(-1, i);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final AudioAttributes getAudioAttributes() {
        return ((PlayerInfo) this.controllerInfo.weights).audioAttributes;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final Player.Commands getAvailableCommands() {
        return (Player.Commands) this.controllerInfo.momentsG;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final SessionCommands getAvailableSessionCommands() {
        return (SessionCommands) this.controllerInfo.momentsR;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final int getBufferedPercentage() {
        return ((PlayerInfo) this.controllerInfo.weights).sessionPositionInfo.bufferedPercentage;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final long getBufferedPosition() {
        return ((PlayerInfo) this.controllerInfo.weights).sessionPositionInfo.bufferedPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final Bundle getConnectionHints() {
        return this.connectionHints;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final long getContentBufferedPosition() {
        return getBufferedPosition();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final long getContentDuration() {
        return getDuration();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final long getContentPosition() {
        return getCurrentPosition();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final int getCurrentAdGroupIndex() {
        return -1;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final int getCurrentAdIndexInAdGroup() {
        return -1;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final CueGroup getCurrentCues() {
        Log.w("MCImplLegacy", "Session doesn't support getting Cue");
        return CueGroup.EMPTY_TIME_ZERO;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final long getCurrentLiveOffset() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final int getCurrentMediaItemIndex() {
        return ((PlayerInfo) this.controllerInfo.weights).sessionPositionInfo.positionInfo.mediaItemIndex;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final int getCurrentPeriodIndex() {
        return getCurrentMediaItemIndex();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final long getCurrentPosition() {
        long updatedCurrentPositionMs = MediaUtils.getUpdatedCurrentPositionMs((PlayerInfo) this.controllerInfo.weights, this.currentPositionMs, this.lastSetPlayWhenReadyCalledTimeMs, this.instance.timeDiffMs);
        this.currentPositionMs = updatedCurrentPositionMs;
        return updatedCurrentPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final Timeline getCurrentTimeline() {
        return ((PlayerInfo) this.controllerInfo.weights).timeline;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final Tracks getCurrentTracks() {
        return Tracks.EMPTY;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final DeviceInfo getDeviceInfo() {
        return ((PlayerInfo) this.controllerInfo.weights).deviceInfo;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final int getDeviceVolume() {
        PlayerInfo playerInfo = (PlayerInfo) this.controllerInfo.weights;
        if (playerInfo.deviceInfo.playbackType == 1) {
            return playerInfo.deviceVolume;
        }
        CallbackWrapper callbackWrapper = this.controllerCompat;
        if (callbackWrapper == null) {
            return 0;
        }
        MediaControllerCompat$PlaybackInfo playbackInfo = ((MediaControllerCompat$MediaControllerImplApi23) callbackWrapper.mCallback).getPlaybackInfo();
        ImmutableSet immutableSet = LegacyConversions.KNOWN_METADATA_COMPAT_KEYS;
        if (playbackInfo == null) {
            return 0;
        }
        return playbackInfo.currentVolume;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final long getDuration() {
        return ((PlayerInfo) this.controllerInfo.weights).sessionPositionInfo.durationMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final long getMaxSeekToPreviousPosition() {
        return ((PlayerInfo) this.controllerInfo.weights).maxSeekToPreviousPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final ImmutableList getMediaButtonPreferences() {
        return (ImmutableList) this.controllerInfo.momentsB;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final androidx.media3.common.MediaMetadata getMediaMetadata() {
        MediaItem currentMediaItem = ((PlayerInfo) this.controllerInfo.weights).getCurrentMediaItem();
        return currentMediaItem == null ? androidx.media3.common.MediaMetadata.EMPTY : currentMediaItem.mediaMetadata;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final boolean getPlayWhenReady() {
        return ((PlayerInfo) this.controllerInfo.weights).playWhenReady;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final PlaybackParameters getPlaybackParameters() {
        return ((PlayerInfo) this.controllerInfo.weights).playbackParameters;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final int getPlaybackState() {
        return ((PlayerInfo) this.controllerInfo.weights).playbackState;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final int getPlaybackSuppressionReason() {
        return 0;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final PlaybackException getPlayerError() {
        return ((PlayerInfo) this.controllerInfo.weights).playerError;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final androidx.media3.common.MediaMetadata getPlaylistMetadata() {
        return ((PlayerInfo) this.controllerInfo.weights).playlistMetadata;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final int getRepeatMode() {
        return ((PlayerInfo) this.controllerInfo.weights).repeatMode;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final long getSeekBackIncrement() {
        return ((PlayerInfo) this.controllerInfo.weights).seekBackIncrementMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final long getSeekForwardIncrement() {
        return ((PlayerInfo) this.controllerInfo.weights).seekForwardIncrementMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final boolean getShuffleModeEnabled() {
        return ((PlayerInfo) this.controllerInfo.weights).shuffleModeEnabled;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final long getTotalBufferedDuration() {
        return ((PlayerInfo) this.controllerInfo.weights).sessionPositionInfo.totalBufferedDurationMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final TrackSelectionParameters getTrackSelectionParameters() {
        return TrackSelectionParameters.DEFAULT;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final VideoSize getVideoSize() {
        Log.w("MCImplLegacy", "Session doesn't support getting VideoSize");
        return VideoSize.UNKNOWN;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final float getVolume() {
        return 1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x025b A[PHI: r4
      0x025b: PHI (r4v18 androidx.media3.session.QueueTimeline) = (r4v13 androidx.media3.session.QueueTimeline), (r4v21 androidx.media3.session.QueueTimeline) binds: [B:135:0x0261, B:132:0x0255] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0261 A[PHI: r13
      0x0261: PHI (r13v6 int) = (r13v5 int), (r13v9 int) binds: [B:123:0x021e, B:134:0x0260] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0492 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04af A[LOOP:4: B:254:0x04ab->B:256:0x04af, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x06ab A[PHI: r31
      0x06ab: PHI (r31v6 androidx.media3.common.PlaybackException) = (r31v5 androidx.media3.common.PlaybackException), (r31v7 androidx.media3.common.PlaybackException) binds: [B:360:0x06af, B:357:0x06a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x07d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x081e  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x066c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:457:0x081b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:472:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleNewLegacyParameters(boolean z, LegacyPlayerInfo legacyPlayerInfo) throws LegacyConversions.ConversionException {
        boolean z2;
        String str;
        MediaController mediaController;
        long j;
        MediaControllerCompat$PlaybackInfo mediaControllerCompat$PlaybackInfo;
        boolean z3;
        String str2;
        QueueTimeline queueTimeline;
        long j2;
        long j3;
        int windowCount;
        androidx.media3.common.MediaMetadata mediaMetadata;
        androidx.media3.common.MediaMetadata mediaMetadata2;
        MediaControllerCompat$PlaybackInfo mediaControllerCompat$PlaybackInfo2;
        int i;
        long j4;
        long j5;
        QueueTimeline queueTimeline2;
        MediaControllerCompat$PlaybackInfo mediaControllerCompat$PlaybackInfo3;
        boolean z4;
        long j6;
        Bundle bundle;
        CharSequence charSequence;
        CharSequence charSequence2;
        androidx.media3.common.MediaMetadata mediaMetadata3;
        RegularImmutableList regularImmutableList;
        int i2;
        int i3;
        boolean z5;
        SessionCommands sessionCommands;
        ImmutableList mediaButtonPreferencesFromCustomLayout;
        boolean z6;
        Iterator it;
        int i4;
        SessionCommands sessionCommands2;
        Player.Commands commands;
        SessionError sessionError;
        PlaybackException playbackException;
        long j7;
        MediaControllerCompat$PlaybackInfo mediaControllerCompat$PlaybackInfo4;
        AudioAttributes audioAttributes;
        boolean z7;
        PlaybackException playbackException2;
        int i5;
        DeviceInfo deviceInfoBuild;
        QueueTimeline queueTimeline3;
        MediaItem mediaItem;
        QuantizerWu quantizerWu;
        boolean zIsEmpty;
        QueueTimeline.QueuedMediaItem queuedMediaItem;
        int i6;
        ImmutableList immutableList;
        boolean z8;
        boolean z9;
        Integer num;
        Integer num2;
        Integer num3;
        int i7;
        MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem;
        Bitmap bitmap;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap mostRelevantArtworkBitmap;
        if (this.released || !this.connected) {
            return;
        }
        LegacyPlayerInfo legacyPlayerInfo2 = this.legacyPlayerInfo;
        QuantizerWu quantizerWu2 = this.controllerInfo;
        String packageName = ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).controllerFwk.getPackageName();
        long flags = ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).controllerFwk.getFlags();
        boolean z10 = ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).sessionToken.getExtraBinder() != null;
        int ratingType = ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).controllerFwk.getRatingType();
        MediaController mediaController2 = this.instance;
        long j8 = mediaController2.timeDiffMs;
        boolean z11 = this.hasPendingExtrasChange;
        MediaMetadataCompat mediaMetadataCompat2 = legacyPlayerInfo2.mediaMetadataCompat;
        PlaybackStateCompat playbackStateCompat = legacyPlayerInfo2.playbackStateCompat;
        List list = legacyPlayerInfo2.queue;
        if (mediaMetadataCompat2 == null || (mediaMetadataCompat = legacyPlayerInfo.mediaMetadataCompat) == null || mediaMetadataCompat2.compressedArtworkData == null || (mostRelevantArtworkBitmap = mediaMetadataCompat.getMostRelevantArtworkBitmap()) == null) {
            z2 = z10;
        } else {
            z2 = z10;
            Bitmap mostRelevantArtworkBitmap2 = mediaMetadataCompat2.getMostRelevantArtworkBitmap();
            if (mostRelevantArtworkBitmap2 != null && mostRelevantArtworkBitmap.sameAs(mostRelevantArtworkBitmap2)) {
                mediaMetadataCompat.compressedArtworkData = mediaMetadataCompat2.compressedArtworkData;
            }
        }
        List list2 = legacyPlayerInfo.queue;
        Bundle bundle2 = legacyPlayerInfo.sessionExtras;
        PlaybackStateCompat playbackStateCompat2 = legacyPlayerInfo.playbackStateCompat;
        MediaMetadataCompat mediaMetadataCompat3 = legacyPlayerInfo.mediaMetadataCompat;
        MediaControllerCompat$PlaybackInfo mediaControllerCompat$PlaybackInfo5 = legacyPlayerInfo.playbackInfoCompat;
        if (list != list2) {
            mediaController = mediaController2;
            HashMap map = new HashMap();
            str = packageName;
            j = j8;
            int i8 = 0;
            while (i8 < list.size()) {
                MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem2 = (MediaSessionCompat$QueueItem) list.get(i8);
                MediaControllerCompat$PlaybackInfo mediaControllerCompat$PlaybackInfo6 = mediaControllerCompat$PlaybackInfo5;
                if (mediaSessionCompat$QueueItem2.description.icon != null) {
                    map.put(Long.valueOf(mediaSessionCompat$QueueItem2.id), mediaSessionCompat$QueueItem2);
                }
                i8++;
                mediaControllerCompat$PlaybackInfo5 = mediaControllerCompat$PlaybackInfo6;
            }
            mediaControllerCompat$PlaybackInfo = mediaControllerCompat$PlaybackInfo5;
            int i9 = 0;
            while (i9 < list2.size()) {
                MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem3 = (MediaSessionCompat$QueueItem) list2.get(i9);
                if (mediaSessionCompat$QueueItem3.description.icon == null || (mediaSessionCompat$QueueItem = (MediaSessionCompat$QueueItem) map.get(Long.valueOf(mediaSessionCompat$QueueItem3.id))) == null) {
                    i7 = i9;
                } else {
                    MediaDescriptionCompat mediaDescriptionCompat = mediaSessionCompat$QueueItem3.description;
                    MediaDescriptionCompat mediaDescriptionCompat2 = mediaSessionCompat$QueueItem.description;
                    mediaDescriptionCompat.getClass();
                    if (mediaDescriptionCompat2.compressedIcon != null && (bitmap = mediaDescriptionCompat.icon) != null) {
                        i7 = i9;
                        Bitmap bitmap2 = mediaDescriptionCompat2.icon;
                        if (bitmap2 != null && bitmap.sameAs(bitmap2)) {
                            mediaDescriptionCompat.compressedIcon = mediaDescriptionCompat2.compressedIcon;
                        }
                    }
                }
                i9 = i7 + 1;
            }
        } else {
            str = packageName;
            mediaController = mediaController2;
            j = j8;
            mediaControllerCompat$PlaybackInfo = mediaControllerCompat$PlaybackInfo5;
        }
        boolean z12 = list != list2;
        String str3 = "initialCapacity";
        if (z12) {
            QueueTimeline queueTimeline4 = QueueTimeline.DEFAULT;
            Maps.checkNonnegative(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i10 = 0;
            int i11 = 0;
            while (i11 < list2.size()) {
                MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem4 = (MediaSessionCompat$QueueItem) list2.get(i11);
                ImmutableSet immutableSet = LegacyConversions.KNOWN_METADATA_COMPAT_KEYS;
                boolean z13 = z12;
                String str4 = str3;
                QueueTimeline.QueuedMediaItem queuedMediaItem2 = new QueueTimeline.QueuedMediaItem(LegacyConversions.convertToMediaItem(mediaSessionCompat$QueueItem4.description), mediaSessionCompat$QueueItem4.id, -9223372036854775807L);
                int i12 = i10 + 1;
                int iExpandedCapacity = ImmutableCollection.Builder.expandedCapacity(objArrCopyOf.length, i12);
                if (iExpandedCapacity > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iExpandedCapacity);
                }
                objArrCopyOf[i10] = queuedMediaItem2;
                i11++;
                i10 = i12;
                z12 = z13;
                str3 = str4;
            }
            z3 = z12;
            str2 = str3;
            queueTimeline = new QueueTimeline(ImmutableList.asImmutableList(i10, objArrCopyOf), null);
        } else {
            z3 = z12;
            str2 = "initialCapacity";
            QueueTimeline queueTimeline5 = (QueueTimeline) ((PlayerInfo) quantizerWu2.weights).timeline;
            queueTimeline = new QueueTimeline(queueTimeline5.queuedMediaItems, queueTimeline5.fakeQueuedMediaItem);
        }
        boolean z14 = legacyPlayerInfo2.mediaMetadataCompat != mediaMetadataCompat3 || z;
        long j9 = playbackStateCompat == null ? -1L : playbackStateCompat.activeItemId;
        if (playbackStateCompat2 == null) {
            j3 = -1;
            j2 = -1;
        } else {
            j2 = -1;
            j3 = playbackStateCompat2.activeItemId;
        }
        boolean z15 = j9 != j3 || z;
        long jConvertToDurationMs = LegacyConversions.convertToDurationMs(mediaMetadataCompat3);
        if (z14 || z15 || z3) {
            boolean z16 = z14;
            if (list2 == null || j3 == j2) {
                windowCount = -1;
                boolean z17 = mediaMetadataCompat3 == null;
                androidx.media3.common.MediaMetadata mediaMetadataConvertToMediaMetadata = (z17 || !z16) ? (z17 && z15) ? windowCount == -1 ? androidx.media3.common.MediaMetadata.EMPTY : LegacyConversions.convertToMediaMetadata(((MediaSessionCompat$QueueItem) list2.get(windowCount)).description, ratingType) : ((PlayerInfo) quantizerWu2.weights).mediaMetadata : LegacyConversions.convertToMediaMetadata(mediaMetadataCompat3, ratingType);
                ImmutableList immutableList2 = queueTimeline.queuedMediaItems;
                int i13 = -1;
                if (windowCount != -1) {
                    if (windowCount == i13) {
                        queueTimeline = new QueueTimeline(immutableList2, null);
                        if (z17) {
                            MediaItem mediaItem2 = windowCount >= queueTimeline.getWindowCount() ? null : queueTimeline.getQueuedMediaItem(windowCount).mediaItem;
                            mediaItem2.getClass();
                            MediaItem mediaItemConvertToMediaItem = LegacyConversions.convertToMediaItem(mediaItem2.mediaId, mediaMetadataCompat3, ratingType);
                            ImmutableList immutableList3 = queueTimeline.queuedMediaItems;
                            int size = immutableList3.size();
                            QueueTimeline.QueuedMediaItem queuedMediaItem3 = queueTimeline.fakeQueuedMediaItem;
                            UtilsKt.checkArgument(windowCount < size || (windowCount == immutableList3.size() && queuedMediaItem3 != null));
                            if (windowCount == immutableList3.size()) {
                                queueTimeline = new QueueTimeline(immutableList3, new QueueTimeline.QueuedMediaItem(mediaItemConvertToMediaItem, -1L, jConvertToDurationMs));
                                mediaMetadata = mediaMetadataConvertToMediaMetadata;
                            } else {
                                long j10 = ((QueueTimeline.QueuedMediaItem) immutableList3.get(windowCount)).queueId;
                                mediaMetadata = mediaMetadataConvertToMediaMetadata;
                                ImmutableList.Builder builder = new ImmutableList.Builder(4);
                                builder.addAll(immutableList3.subList(0, windowCount));
                                builder.add((Object) new QueueTimeline.QueuedMediaItem(mediaItemConvertToMediaItem, j10, jConvertToDurationMs));
                                builder.addAll(immutableList3.subList(windowCount + 1, immutableList3.size()));
                                queueTimeline = new QueueTimeline(builder.build(), queuedMediaItem3);
                            }
                        } else {
                            mediaMetadata = mediaMetadataConvertToMediaMetadata;
                        }
                    } else {
                        mediaMetadata = mediaMetadataConvertToMediaMetadata;
                        windowCount = 0;
                    }
                    mediaMetadata2 = mediaMetadata;
                } else if (!z16) {
                    i13 = -1;
                    if (windowCount == i13) {
                    }
                    mediaMetadata2 = mediaMetadata;
                } else if (z17) {
                    Log.w("MCImplLegacy", "Adding a fake MediaItem at the end of the list because there's no QueueItem with the active queue id and current Timeline should have currently playing MediaItem.");
                    CharSequence charSequence3 = mediaMetadataCompat3.bundle.getCharSequence("android.media.metadata.MEDIA_ID");
                    queueTimeline = new QueueTimeline(immutableList2, new QueueTimeline.QueuedMediaItem(LegacyConversions.convertToMediaItem(charSequence3 != null ? charSequence3.toString() : null, mediaMetadataCompat3, ratingType), -1L, jConvertToDurationMs));
                    windowCount = queueTimeline.getWindowCount() - 1;
                    mediaMetadata = mediaMetadataConvertToMediaMetadata;
                    mediaMetadata2 = mediaMetadata;
                } else {
                    queueTimeline = new QueueTimeline(immutableList2, null);
                    mediaMetadata = mediaMetadataConvertToMediaMetadata;
                    windowCount = 0;
                    mediaMetadata2 = mediaMetadata;
                }
            } else {
                long j11 = j3;
                windowCount = 0;
                while (windowCount < list2.size()) {
                    if (((MediaSessionCompat$QueueItem) list2.get(windowCount)).id == j11) {
                        break;
                    } else {
                        windowCount++;
                    }
                }
                windowCount = -1;
                if (mediaMetadataCompat3 == null) {
                }
                if (z17) {
                    if (z17) {
                        ImmutableList immutableList22 = queueTimeline.queuedMediaItems;
                        int i132 = -1;
                        if (windowCount != -1) {
                        }
                    }
                }
            }
        } else {
            PlayerInfo playerInfo = (PlayerInfo) quantizerWu2.weights;
            windowCount = playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex;
            mediaMetadata2 = playerInfo.mediaMetadata;
        }
        if (mediaControllerCompat$PlaybackInfo != null) {
            mediaControllerCompat$PlaybackInfo2 = mediaControllerCompat$PlaybackInfo;
            i = mediaControllerCompat$PlaybackInfo2.volumeControl;
        } else {
            mediaControllerCompat$PlaybackInfo2 = mediaControllerCompat$PlaybackInfo;
            i = 0;
        }
        FlagSet.Builder builder2 = new FlagSet.Builder((byte) 0);
        if (playbackStateCompat2 == null) {
            j5 = 0;
            j4 = 0;
        } else {
            j4 = 0;
            j5 = playbackStateCompat2.actions;
        }
        if (playbackStateCompat2 == null) {
            queueTimeline2 = queueTimeline;
        } else {
            queueTimeline2 = queueTimeline;
            switch (playbackStateCompat2.state) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 9:
                case 10:
                case 11:
                    mediaControllerCompat$PlaybackInfo3 = mediaControllerCompat$PlaybackInfo2;
                    z4 = true;
                    break;
            }
            if (LegacyConversions.hasAction(j5, 4L) || z4) {
                j6 = 4;
                if ((LegacyConversions.hasAction(j5, 2L) && z4) || LegacyConversions.hasAction(j5, 512L)) {
                }
                if (LegacyConversions.hasAction(j5, 1024L) || LegacyConversions.hasAction(j5, 2048L) || LegacyConversions.hasAction(j5, 8192L)) {
                    builder2.add(31);
                }
                if (LegacyConversions.hasAction(j5, 16384L)) {
                    bundle = bundle2;
                } else {
                    bundle = bundle2;
                    if (LegacyConversions.hasAction(j5, 32768L) || LegacyConversions.hasAction(j5, 65536L) || LegacyConversions.hasAction(j5, 131072L)) {
                    }
                    if (LegacyConversions.hasAction(j5, 8L)) {
                        builder2.add(11);
                    }
                    if (LegacyConversions.hasAction(j5, 64L)) {
                        builder2.add(12);
                    }
                    Bundle bundle3 = bundle;
                    if (LegacyConversions.hasAction(j5, 256L)) {
                        builder2.addAll(5, 4);
                    }
                    if (LegacyConversions.hasAction(j5, 32L)) {
                        builder2.addAll(9, 8);
                    }
                    if (LegacyConversions.hasAction(j5, 16L)) {
                        builder2.addAll(7, 6);
                    }
                    if (LegacyConversions.hasAction(j5, 4194304L)) {
                        builder2.add(13);
                    }
                    if (LegacyConversions.hasAction(j5, 1L)) {
                        builder2.add(3);
                    }
                    if (i != 1) {
                        builder2.addAll(26, 34);
                    } else if (i == 2) {
                        builder2.addAll(26, 34, 25, 33);
                    }
                    builder2.addAll(23, 17, 18, 16, 21, 32);
                    if ((flags & j6) != j4) {
                        builder2.add(20);
                    }
                    if (LegacyConversions.hasAction(j5, 4096L)) {
                        builder2.add(10);
                    }
                    if (z2) {
                        if (LegacyConversions.hasAction(j5, 262144L)) {
                            builder2.add(15);
                        }
                        if (LegacyConversions.hasAction(j5, 2097152L)) {
                            builder2.add(14);
                        }
                    }
                    Player.Commands commands2 = new Player.Commands(builder2.build());
                    charSequence = legacyPlayerInfo2.queueTitle;
                    charSequence2 = legacyPlayerInfo.queueTitle;
                    if (charSequence != charSequence2) {
                        mediaMetadata3 = ((PlayerInfo) quantizerWu2.weights).playlistMetadata;
                    } else if (charSequence2 == null) {
                        mediaMetadata3 = androidx.media3.common.MediaMetadata.EMPTY;
                    } else {
                        MediaMetadata.Builder builder3 = new MediaMetadata.Builder();
                        builder3.title = charSequence2;
                        mediaMetadata3 = new androidx.media3.common.MediaMetadata(builder3);
                    }
                    androidx.media3.common.MediaMetadata mediaMetadata4 = mediaMetadata3;
                    int iConvertToRepeatMode = LegacyConversions.convertToRepeatMode(legacyPlayerInfo.repeatMode);
                    boolean zConvertToShuffleModeEnabled = LegacyConversions.convertToShuffleModeEnabled(legacyPlayerInfo.shuffleMode);
                    if (playbackStateCompat == playbackStateCompat2 || z11) {
                        HashSet hashSet = new HashSet();
                        regularImmutableList = SessionCommand.SESSION_COMMANDS;
                        for (i2 = 0; i2 < regularImmutableList.size; i2++) {
                            hashSet.add(new SessionCommand(((Integer) regularImmutableList.get(i2)).intValue()));
                        }
                        if (!z2) {
                            Iterator it2 = hashSet.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    SessionCommand sessionCommand = (SessionCommand) it2.next();
                                    if (sessionCommand.commandCode == 40010) {
                                        hashSet.remove(sessionCommand);
                                    }
                                }
                            }
                        }
                        if (playbackStateCompat2 != null) {
                            for (PlaybackStateCompat.CustomAction customAction : playbackStateCompat2.customActions) {
                                String str5 = customAction.action;
                                Bundle bundle4 = customAction.extras;
                                if (bundle4 == null) {
                                    bundle4 = Bundle.EMPTY;
                                }
                                hashSet.add(new SessionCommand(str5, bundle4));
                            }
                        }
                        SessionCommands sessionCommands3 = new SessionCommands(hashSet);
                        if (playbackStateCompat2 != null) {
                            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
                            i3 = iConvertToRepeatMode;
                            z5 = zConvertToShuffleModeEnabled;
                            sessionCommands = sessionCommands3;
                            mediaButtonPreferencesFromCustomLayout = RegularImmutableList.EMPTY;
                        } else {
                            List list3 = playbackStateCompat2.customActions;
                            Maps.checkNonnegative(4, str2);
                            Object[] objArrCopyOf2 = new Object[4];
                            Iterator it3 = list3.iterator();
                            int i14 = 0;
                            while (it3.hasNext()) {
                                PlaybackStateCompat.CustomAction customAction2 = (PlaybackStateCompat.CustomAction) it3.next();
                                String str6 = customAction2.action;
                                int i15 = iConvertToRepeatMode;
                                Bundle bundle5 = customAction2.extras;
                                if (bundle5 != null) {
                                    z6 = zConvertToShuffleModeEnabled;
                                    it = it3;
                                    i4 = bundle5.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0);
                                } else {
                                    z6 = zConvertToShuffleModeEnabled;
                                    it = it3;
                                    i4 = 0;
                                }
                                SessionCommands sessionCommands4 = sessionCommands3;
                                CommandButton.Builder builder4 = new CommandButton.Builder(i4, customAction2.icon);
                                builder4.setSessionCommand(new SessionCommand(str6, bundle5 == null ? Bundle.EMPTY : bundle5));
                                builder4.displayName = customAction2.name;
                                builder4.enabled = true;
                                if (bundle5 != null) {
                                    builder4.extras = new Bundle(bundle5);
                                }
                                String string = bundle5 != null ? bundle5.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT") : null;
                                if (string != null) {
                                    Uri uri = Uri.parse(string);
                                    String scheme = uri.getScheme();
                                    if (Objects.equals(scheme, "content") || Objects.equals(scheme, "android.resource")) {
                                        builder4.setIconUri(uri);
                                    }
                                }
                                CommandButton commandButtonBuild = builder4.build();
                                int i16 = i14 + 1;
                                int iExpandedCapacity2 = ImmutableCollection.Builder.expandedCapacity(objArrCopyOf2.length, i16);
                                if (iExpandedCapacity2 > objArrCopyOf2.length) {
                                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iExpandedCapacity2);
                                }
                                objArrCopyOf2[i14] = commandButtonBuild;
                                i14 = i16;
                                iConvertToRepeatMode = i15;
                                zConvertToShuffleModeEnabled = z6;
                                it3 = it;
                                sessionCommands3 = sessionCommands4;
                            }
                            i3 = iConvertToRepeatMode;
                            z5 = zConvertToShuffleModeEnabled;
                            sessionCommands = sessionCommands3;
                            mediaButtonPreferencesFromCustomLayout = CommandButton.getMediaButtonPreferencesFromCustomLayout(ImmutableList.asImmutableList(i14, objArrCopyOf2), commands2, bundle3);
                        }
                        sessionCommands2 = sessionCommands;
                    } else {
                        sessionCommands2 = (SessionCommands) quantizerWu2.momentsR;
                        mediaButtonPreferencesFromCustomLayout = (ImmutableList) quantizerWu2.momentsB;
                        i3 = iConvertToRepeatMode;
                        z5 = zConvertToShuffleModeEnabled;
                    }
                    Context context = this.context;
                    PlaybackException playbackExceptionConvertToPlaybackException = LegacyConversions.convertToPlaybackException(playbackStateCompat2, context);
                    if (playbackStateCompat2 != null) {
                        commands = commands2;
                    } else {
                        int i17 = playbackStateCompat2.state;
                        int i18 = playbackStateCompat2.errorCode;
                        CharSequence charSequence4 = playbackStateCompat2.errorMessage;
                        Bundle bundle6 = playbackStateCompat2.extras;
                        commands = commands2;
                        if (i17 != 7 && i18 != 0) {
                            int iConvertToSessionErrorCode = LegacyConversions.convertToSessionErrorCode(i18);
                            String string2 = charSequence4 != null ? charSequence4.toString() : LegacyConversions.getSessionErrorMessage(context, iConvertToSessionErrorCode);
                            if (bundle6 == null) {
                                bundle6 = Bundle.EMPTY;
                            }
                            sessionError = new SessionError(string2, iConvertToSessionErrorCode, bundle6);
                            playbackException = playbackExceptionConvertToPlaybackException;
                            j7 = j;
                        }
                        long jConvertToCurrentPositionMs = LegacyConversions.convertToCurrentPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
                        long jConvertToBufferedPositionMs = LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
                        SessionCommands sessionCommands5 = sessionCommands2;
                        ImmutableList immutableList4 = mediaButtonPreferencesFromCustomLayout;
                        SessionError sessionError2 = sessionError;
                        int iCalculateBufferedPercentage = MediaUtils.calculateBufferedPercentage(LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7), LegacyConversions.convertToDurationMs(mediaMetadataCompat3));
                        long jConvertToBufferedPositionMs2 = LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7) - LegacyConversions.convertToCurrentPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
                        boolean z18 = (mediaMetadataCompat3 == null || mediaMetadataCompat3.getLong("android.media.metadata.ADVERTISEMENT") == j4) ? false : true;
                        PlaybackParameters playbackParameters = playbackStateCompat2 == null ? PlaybackParameters.DEFAULT : new PlaybackParameters(playbackStateCompat2.speed);
                        if (mediaControllerCompat$PlaybackInfo3 == null) {
                            audioAttributes = AudioAttributes.DEFAULT;
                            mediaControllerCompat$PlaybackInfo4 = mediaControllerCompat$PlaybackInfo3;
                        } else {
                            mediaControllerCompat$PlaybackInfo4 = mediaControllerCompat$PlaybackInfo3;
                            audioAttributes = mediaControllerCompat$PlaybackInfo4.audioAttributes;
                        }
                        if (playbackStateCompat2 != null) {
                            switch (playbackStateCompat2.state) {
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 9:
                                case 10:
                                case 11:
                                    z7 = true;
                                    break;
                            }
                        } else {
                            z7 = false;
                        }
                        if (playbackStateCompat2 == null) {
                            playbackException2 = playbackException;
                            i5 = 1;
                        } else {
                            try {
                                int i19 = playbackStateCompat2.state;
                                long jConvertToDurationMs2 = LegacyConversions.convertToDurationMs(mediaMetadataCompat3);
                                boolean z19 = jConvertToDurationMs2 != -9223372036854775807L && LegacyConversions.convertToCurrentPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7) >= jConvertToDurationMs2;
                                switch (i19) {
                                    case 0:
                                    case 7:
                                    case 8:
                                        break;
                                    case 1:
                                        playbackException2 = playbackException;
                                        if (z19) {
                                            i5 = 4;
                                            break;
                                        } else {
                                            i5 = 1;
                                            break;
                                        }
                                    case 2:
                                        playbackException2 = playbackException;
                                        if (!z19) {
                                            i5 = 3;
                                            break;
                                        }
                                        break;
                                    case 3:
                                        playbackException2 = playbackException;
                                        i5 = 3;
                                        break;
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 9:
                                    case 10:
                                    case 11:
                                        playbackException2 = playbackException;
                                        i5 = 2;
                                        break;
                                    default:
                                        playbackException2 = playbackException;
                                        try {
                                            throw new LegacyConversions.ConversionException("Invalid state of PlaybackStateCompat: " + i19);
                                        } catch (LegacyConversions.ConversionException unused) {
                                            Log.e("MCImplLegacy", "Received invalid playback state " + playbackStateCompat2.state + " from package " + str + ". Keeping the previous state.");
                                            i5 = ((PlayerInfo) quantizerWu2.weights).playbackState;
                                            int i20 = i5;
                                            if (playbackStateCompat2 == null) {
                                            }
                                            if (mediaControllerCompat$PlaybackInfo4 != null) {
                                            }
                                            DeviceInfo deviceInfo = deviceInfoBuild;
                                            if (mediaControllerCompat$PlaybackInfo4 != null) {
                                            }
                                            if (mediaControllerCompat$PlaybackInfo4 == null) {
                                            }
                                            PlayerInfo playerInfo2 = (PlayerInfo) quantizerWu2.weights;
                                            long j12 = playerInfo2.seekBackIncrementMs;
                                            long j13 = playerInfo2.seekForwardIncrementMs;
                                            long j14 = playerInfo2.maxSeekToPreviousPositionMs;
                                            Bundle bundle7 = legacyPlayerInfo.sessionExtras;
                                            if (windowCount < queueTimeline2.getWindowCount()) {
                                            }
                                            SessionPositionInfo sessionPositionInfo = new SessionPositionInfo(createPositionInfo(windowCount, mediaItem, jConvertToCurrentPositionMs, z18), z18, SystemClock.elapsedRealtime(), jConvertToDurationMs, jConvertToBufferedPositionMs, iCalculateBufferedPercentage, jConvertToBufferedPositionMs2, -9223372036854775807L, jConvertToDurationMs, jConvertToBufferedPositionMs);
                                            Player.PositionInfo positionInfo = SessionPositionInfo.DEFAULT_POSITION_INFO;
                                            int i21 = i3;
                                            PlayerInfo playerInfo3 = new PlayerInfo(playbackException2, 0, sessionPositionInfo, positionInfo, positionInfo, 0, playbackParameters, i21, z5, VideoSize.UNKNOWN, queueTimeline3, 0, mediaMetadata4, 1.0f, 1.0f, audioAttributes, 0, CueGroup.EMPTY_TIME_ZERO, deviceInfo, i, z, z7, 1, 0, i20, z, false, mediaMetadata2, j12, j13, j14, Tracks.EMPTY, TrackSelectionParameters.DEFAULT);
                                            QuantizerWu quantizerWu3 = new QuantizerWu(playerInfo3, sessionCommands5, commands, immutableList4, bundle7, sessionError2);
                                            LegacyPlayerInfo legacyPlayerInfo3 = this.legacyPlayerInfo;
                                            quantizerWu = this.controllerInfo;
                                            MediaController mediaController3 = mediaController;
                                            long j15 = mediaController3.timeDiffMs;
                                            zIsEmpty = ((PlayerInfo) quantizerWu.weights).timeline.isEmpty();
                                            boolean zIsEmpty2 = queueTimeline3.isEmpty();
                                            if (!zIsEmpty) {
                                            }
                                            Pair pairCreate = Pair.create(num2, num);
                                            updateControllerInfo(z, legacyPlayerInfo, true, quantizerWu3, (Integer) pairCreate.first, (Integer) pairCreate.second);
                                            if (this.hasPendingExtrasChange) {
                                            }
                                        }
                                        break;
                                }
                            } catch (LegacyConversions.ConversionException unused2) {
                                playbackException2 = playbackException;
                            }
                        }
                        int i202 = i5;
                        boolean z20 = playbackStateCompat2 == null && playbackStateCompat2.state == 3;
                        if (mediaControllerCompat$PlaybackInfo4 != null) {
                            deviceInfoBuild = DeviceInfo.UNKNOWN;
                        } else {
                            int i22 = mediaControllerCompat$PlaybackInfo4.playbackType == 2 ? 1 : 0;
                            GapBuffer gapBuffer = new GapBuffer(i22);
                            gapBuffer.gapEnd = mediaControllerCompat$PlaybackInfo4.maxVolume;
                            String str7 = mediaControllerCompat$PlaybackInfo4.volumeControlId;
                            UtilsKt.checkArgument(i22 != 0 || str7 == null);
                            gapBuffer.buffer = str7;
                            deviceInfoBuild = gapBuffer.build();
                        }
                        DeviceInfo deviceInfo2 = deviceInfoBuild;
                        int i23 = mediaControllerCompat$PlaybackInfo4 != null ? 0 : mediaControllerCompat$PlaybackInfo4.currentVolume;
                        boolean z21 = mediaControllerCompat$PlaybackInfo4 == null && mediaControllerCompat$PlaybackInfo4.currentVolume == 0;
                        PlayerInfo playerInfo22 = (PlayerInfo) quantizerWu2.weights;
                        long j122 = playerInfo22.seekBackIncrementMs;
                        long j132 = playerInfo22.seekForwardIncrementMs;
                        long j142 = playerInfo22.maxSeekToPreviousPositionMs;
                        Bundle bundle72 = legacyPlayerInfo.sessionExtras;
                        if (windowCount < queueTimeline2.getWindowCount()) {
                            queueTimeline3 = queueTimeline2;
                            mediaItem = null;
                        } else {
                            queueTimeline3 = queueTimeline2;
                            mediaItem = queueTimeline3.getQueuedMediaItem(windowCount).mediaItem;
                        }
                        SessionPositionInfo sessionPositionInfo2 = new SessionPositionInfo(createPositionInfo(windowCount, mediaItem, jConvertToCurrentPositionMs, z18), z18, SystemClock.elapsedRealtime(), jConvertToDurationMs, jConvertToBufferedPositionMs, iCalculateBufferedPercentage, jConvertToBufferedPositionMs2, -9223372036854775807L, jConvertToDurationMs, jConvertToBufferedPositionMs);
                        Player.PositionInfo positionInfo2 = SessionPositionInfo.DEFAULT_POSITION_INFO;
                        int i212 = i3;
                        PlayerInfo playerInfo32 = new PlayerInfo(playbackException2, 0, sessionPositionInfo2, positionInfo2, positionInfo2, 0, playbackParameters, i212, z5, VideoSize.UNKNOWN, queueTimeline3, 0, mediaMetadata4, 1.0f, 1.0f, audioAttributes, 0, CueGroup.EMPTY_TIME_ZERO, deviceInfo2, i23, z21, z7, 1, 0, i202, z20, false, mediaMetadata2, j122, j132, j142, Tracks.EMPTY, TrackSelectionParameters.DEFAULT);
                        QuantizerWu quantizerWu32 = new QuantizerWu(playerInfo32, sessionCommands5, commands, immutableList4, bundle72, sessionError2);
                        LegacyPlayerInfo legacyPlayerInfo32 = this.legacyPlayerInfo;
                        quantizerWu = this.controllerInfo;
                        MediaController mediaController32 = mediaController;
                        long j152 = mediaController32.timeDiffMs;
                        zIsEmpty = ((PlayerInfo) quantizerWu.weights).timeline.isEmpty();
                        boolean zIsEmpty22 = queueTimeline3.isEmpty();
                        if (!zIsEmpty && zIsEmpty22) {
                            num = null;
                            num2 = null;
                        } else {
                            if (zIsEmpty || zIsEmpty22) {
                                MediaItem currentMediaItem = ((PlayerInfo) quantizerWu.weights).getCurrentMediaItem();
                                currentMediaItem.getClass();
                                queuedMediaItem = queueTimeline3.fakeQueuedMediaItem;
                                if (queuedMediaItem == null && currentMediaItem.equals(queuedMediaItem.mediaItem)) {
                                    z8 = true;
                                    if (!z8) {
                                    }
                                } else {
                                    i6 = 0;
                                    while (true) {
                                        immutableList = queueTimeline3.queuedMediaItems;
                                        if (i6 < immutableList.size()) {
                                            z8 = false;
                                        } else if (!currentMediaItem.equals(((QueueTimeline.QueuedMediaItem) immutableList.get(i6)).mediaItem)) {
                                            i6++;
                                        }
                                    }
                                    z8 = true;
                                    if (!z8) {
                                        num2 = 4;
                                        num = 3;
                                    } else if (currentMediaItem.equals(playerInfo32.getCurrentMediaItem())) {
                                        long jConvertToCurrentPositionMs2 = LegacyConversions.convertToCurrentPositionMs(legacyPlayerInfo32.playbackStateCompat, legacyPlayerInfo32.mediaMetadataCompat, j152);
                                        long jConvertToCurrentPositionMs3 = LegacyConversions.convertToCurrentPositionMs(playbackStateCompat2, mediaMetadataCompat3, j152);
                                        if (jConvertToCurrentPositionMs3 == j4 && i212 == 1) {
                                            num2 = 0;
                                            num3 = null;
                                        } else {
                                            num2 = Math.abs(jConvertToCurrentPositionMs2 - jConvertToCurrentPositionMs3) > 100 ? 5 : null;
                                            num3 = null;
                                        }
                                        num = num3;
                                    } else {
                                        z9 = true;
                                        num = 1;
                                        num2 = 0;
                                    }
                                }
                                Pair pairCreate2 = Pair.create(num2, num);
                                updateControllerInfo(z, legacyPlayerInfo, true, quantizerWu32, (Integer) pairCreate2.first, (Integer) pairCreate2.second);
                                if (this.hasPendingExtrasChange) {
                                    this.hasPendingExtrasChange = false;
                                    if (Looper.myLooper() != mediaController32.applicationHandler.getLooper()) {
                                        z9 = false;
                                    }
                                    UtilsKt.checkState(z9);
                                    mediaController32.listener.getClass();
                                    return;
                                }
                                return;
                            }
                            num = 3;
                            num2 = 0;
                        }
                        z9 = true;
                        Pair pairCreate22 = Pair.create(num2, num);
                        updateControllerInfo(z, legacyPlayerInfo, true, quantizerWu32, (Integer) pairCreate22.first, (Integer) pairCreate22.second);
                        if (this.hasPendingExtrasChange) {
                        }
                    }
                    playbackException = playbackExceptionConvertToPlaybackException;
                    j7 = j;
                    sessionError = null;
                    long jConvertToCurrentPositionMs4 = LegacyConversions.convertToCurrentPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
                    long jConvertToBufferedPositionMs3 = LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
                    SessionCommands sessionCommands52 = sessionCommands2;
                    ImmutableList immutableList42 = mediaButtonPreferencesFromCustomLayout;
                    SessionError sessionError22 = sessionError;
                    int iCalculateBufferedPercentage2 = MediaUtils.calculateBufferedPercentage(LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7), LegacyConversions.convertToDurationMs(mediaMetadataCompat3));
                    long jConvertToBufferedPositionMs22 = LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7) - LegacyConversions.convertToCurrentPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
                    if (mediaMetadataCompat3 == null) {
                    }
                    if (playbackStateCompat2 == null) {
                    }
                    if (mediaControllerCompat$PlaybackInfo3 == null) {
                    }
                    if (playbackStateCompat2 != null) {
                    }
                    if (playbackStateCompat2 == null) {
                    }
                    int i2022 = i5;
                    if (playbackStateCompat2 == null) {
                    }
                    if (mediaControllerCompat$PlaybackInfo4 != null) {
                    }
                    DeviceInfo deviceInfo22 = deviceInfoBuild;
                    if (mediaControllerCompat$PlaybackInfo4 != null) {
                    }
                    if (mediaControllerCompat$PlaybackInfo4 == null) {
                    }
                    PlayerInfo playerInfo222 = (PlayerInfo) quantizerWu2.weights;
                    long j1222 = playerInfo222.seekBackIncrementMs;
                    long j1322 = playerInfo222.seekForwardIncrementMs;
                    long j1422 = playerInfo222.maxSeekToPreviousPositionMs;
                    Bundle bundle722 = legacyPlayerInfo.sessionExtras;
                    if (windowCount < queueTimeline2.getWindowCount()) {
                    }
                    SessionPositionInfo sessionPositionInfo22 = new SessionPositionInfo(createPositionInfo(windowCount, mediaItem, jConvertToCurrentPositionMs4, z18), z18, SystemClock.elapsedRealtime(), jConvertToDurationMs, jConvertToBufferedPositionMs3, iCalculateBufferedPercentage2, jConvertToBufferedPositionMs22, -9223372036854775807L, jConvertToDurationMs, jConvertToBufferedPositionMs3);
                    Player.PositionInfo positionInfo22 = SessionPositionInfo.DEFAULT_POSITION_INFO;
                    int i2122 = i3;
                    PlayerInfo playerInfo322 = new PlayerInfo(playbackException2, 0, sessionPositionInfo22, positionInfo22, positionInfo22, 0, playbackParameters, i2122, z5, VideoSize.UNKNOWN, queueTimeline3, 0, mediaMetadata4, 1.0f, 1.0f, audioAttributes, 0, CueGroup.EMPTY_TIME_ZERO, deviceInfo22, i23, z21, z7, 1, 0, i2022, z20, false, mediaMetadata2, j1222, j1322, j1422, Tracks.EMPTY, TrackSelectionParameters.DEFAULT);
                    QuantizerWu quantizerWu322 = new QuantizerWu(playerInfo322, sessionCommands52, commands, immutableList42, bundle722, sessionError22);
                    LegacyPlayerInfo legacyPlayerInfo322 = this.legacyPlayerInfo;
                    quantizerWu = this.controllerInfo;
                    MediaController mediaController322 = mediaController;
                    long j1522 = mediaController322.timeDiffMs;
                    zIsEmpty = ((PlayerInfo) quantizerWu.weights).timeline.isEmpty();
                    boolean zIsEmpty222 = queueTimeline3.isEmpty();
                    if (!zIsEmpty) {
                        if (zIsEmpty) {
                            MediaItem currentMediaItem2 = ((PlayerInfo) quantizerWu.weights).getCurrentMediaItem();
                            currentMediaItem2.getClass();
                            queuedMediaItem = queueTimeline3.fakeQueuedMediaItem;
                            if (queuedMediaItem == null) {
                                i6 = 0;
                                while (true) {
                                    immutableList = queueTimeline3.queuedMediaItems;
                                    if (i6 < immutableList.size()) {
                                    }
                                    i6++;
                                }
                                z8 = true;
                                if (!z8) {
                                }
                                z9 = true;
                            }
                        }
                    }
                    Pair pairCreate222 = Pair.create(num2, num);
                    updateControllerInfo(z, legacyPlayerInfo, true, quantizerWu322, (Integer) pairCreate222.first, (Integer) pairCreate222.second);
                    if (this.hasPendingExtrasChange) {
                    }
                }
                builder2.add(2);
                if (LegacyConversions.hasAction(j5, 8L)) {
                }
                if (LegacyConversions.hasAction(j5, 64L)) {
                }
                Bundle bundle32 = bundle;
                if (LegacyConversions.hasAction(j5, 256L)) {
                }
                if (LegacyConversions.hasAction(j5, 32L)) {
                }
                if (LegacyConversions.hasAction(j5, 16L)) {
                }
                if (LegacyConversions.hasAction(j5, 4194304L)) {
                }
                if (LegacyConversions.hasAction(j5, 1L)) {
                }
                if (i != 1) {
                }
                builder2.addAll(23, 17, 18, 16, 21, 32);
                if ((flags & j6) != j4) {
                }
                if (LegacyConversions.hasAction(j5, 4096L)) {
                }
                if (z2) {
                }
                Player.Commands commands22 = new Player.Commands(builder2.build());
                charSequence = legacyPlayerInfo2.queueTitle;
                charSequence2 = legacyPlayerInfo.queueTitle;
                if (charSequence != charSequence2) {
                }
                androidx.media3.common.MediaMetadata mediaMetadata42 = mediaMetadata3;
                int iConvertToRepeatMode2 = LegacyConversions.convertToRepeatMode(legacyPlayerInfo.repeatMode);
                boolean zConvertToShuffleModeEnabled2 = LegacyConversions.convertToShuffleModeEnabled(legacyPlayerInfo.shuffleMode);
                if (playbackStateCompat == playbackStateCompat2) {
                    HashSet hashSet2 = new HashSet();
                    regularImmutableList = SessionCommand.SESSION_COMMANDS;
                    while (i2 < regularImmutableList.size) {
                    }
                    if (!z2) {
                    }
                    if (playbackStateCompat2 != null) {
                    }
                    SessionCommands sessionCommands32 = new SessionCommands(hashSet2);
                    if (playbackStateCompat2 != null) {
                    }
                    sessionCommands2 = sessionCommands;
                }
                Context context2 = this.context;
                PlaybackException playbackExceptionConvertToPlaybackException2 = LegacyConversions.convertToPlaybackException(playbackStateCompat2, context2);
                if (playbackStateCompat2 != null) {
                }
                playbackException = playbackExceptionConvertToPlaybackException2;
                j7 = j;
                sessionError = null;
                long jConvertToCurrentPositionMs42 = LegacyConversions.convertToCurrentPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
                long jConvertToBufferedPositionMs32 = LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
                SessionCommands sessionCommands522 = sessionCommands2;
                ImmutableList immutableList422 = mediaButtonPreferencesFromCustomLayout;
                SessionError sessionError222 = sessionError;
                int iCalculateBufferedPercentage22 = MediaUtils.calculateBufferedPercentage(LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7), LegacyConversions.convertToDurationMs(mediaMetadataCompat3));
                long jConvertToBufferedPositionMs222 = LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7) - LegacyConversions.convertToCurrentPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
                if (mediaMetadataCompat3 == null) {
                }
                if (playbackStateCompat2 == null) {
                }
                if (mediaControllerCompat$PlaybackInfo3 == null) {
                }
                if (playbackStateCompat2 != null) {
                }
                if (playbackStateCompat2 == null) {
                }
                int i20222 = i5;
                if (playbackStateCompat2 == null) {
                }
                if (mediaControllerCompat$PlaybackInfo4 != null) {
                }
                DeviceInfo deviceInfo222 = deviceInfoBuild;
                if (mediaControllerCompat$PlaybackInfo4 != null) {
                }
                if (mediaControllerCompat$PlaybackInfo4 == null) {
                }
                PlayerInfo playerInfo2222 = (PlayerInfo) quantizerWu2.weights;
                long j12222 = playerInfo2222.seekBackIncrementMs;
                long j13222 = playerInfo2222.seekForwardIncrementMs;
                long j14222 = playerInfo2222.maxSeekToPreviousPositionMs;
                Bundle bundle7222 = legacyPlayerInfo.sessionExtras;
                if (windowCount < queueTimeline2.getWindowCount()) {
                }
                SessionPositionInfo sessionPositionInfo222 = new SessionPositionInfo(createPositionInfo(windowCount, mediaItem, jConvertToCurrentPositionMs42, z18), z18, SystemClock.elapsedRealtime(), jConvertToDurationMs, jConvertToBufferedPositionMs32, iCalculateBufferedPercentage22, jConvertToBufferedPositionMs222, -9223372036854775807L, jConvertToDurationMs, jConvertToBufferedPositionMs32);
                Player.PositionInfo positionInfo222 = SessionPositionInfo.DEFAULT_POSITION_INFO;
                int i21222 = i3;
                PlayerInfo playerInfo3222 = new PlayerInfo(playbackException2, 0, sessionPositionInfo222, positionInfo222, positionInfo222, 0, playbackParameters, i21222, z5, VideoSize.UNKNOWN, queueTimeline3, 0, mediaMetadata42, 1.0f, 1.0f, audioAttributes, 0, CueGroup.EMPTY_TIME_ZERO, deviceInfo222, i23, z21, z7, 1, 0, i20222, z20, false, mediaMetadata2, j12222, j13222, j14222, Tracks.EMPTY, TrackSelectionParameters.DEFAULT);
                QuantizerWu quantizerWu3222 = new QuantizerWu(playerInfo3222, sessionCommands522, commands, immutableList422, bundle7222, sessionError222);
                LegacyPlayerInfo legacyPlayerInfo3222 = this.legacyPlayerInfo;
                quantizerWu = this.controllerInfo;
                MediaController mediaController3222 = mediaController;
                long j15222 = mediaController3222.timeDiffMs;
                zIsEmpty = ((PlayerInfo) quantizerWu.weights).timeline.isEmpty();
                boolean zIsEmpty2222 = queueTimeline3.isEmpty();
                if (!zIsEmpty) {
                }
                Pair pairCreate2222 = Pair.create(num2, num);
                updateControllerInfo(z, legacyPlayerInfo, true, quantizerWu3222, (Integer) pairCreate2222.first, (Integer) pairCreate2222.second);
                if (this.hasPendingExtrasChange) {
                }
            } else {
                j6 = 4;
            }
            builder2.add(1);
            if (LegacyConversions.hasAction(j5, 1024L)) {
                builder2.add(31);
            }
            if (LegacyConversions.hasAction(j5, 16384L)) {
            }
            builder2.add(2);
            if (LegacyConversions.hasAction(j5, 8L)) {
            }
            if (LegacyConversions.hasAction(j5, 64L)) {
            }
            Bundle bundle322 = bundle;
            if (LegacyConversions.hasAction(j5, 256L)) {
            }
            if (LegacyConversions.hasAction(j5, 32L)) {
            }
            if (LegacyConversions.hasAction(j5, 16L)) {
            }
            if (LegacyConversions.hasAction(j5, 4194304L)) {
            }
            if (LegacyConversions.hasAction(j5, 1L)) {
            }
            if (i != 1) {
            }
            builder2.addAll(23, 17, 18, 16, 21, 32);
            if ((flags & j6) != j4) {
            }
            if (LegacyConversions.hasAction(j5, 4096L)) {
            }
            if (z2) {
            }
            Player.Commands commands222 = new Player.Commands(builder2.build());
            charSequence = legacyPlayerInfo2.queueTitle;
            charSequence2 = legacyPlayerInfo.queueTitle;
            if (charSequence != charSequence2) {
            }
            androidx.media3.common.MediaMetadata mediaMetadata422 = mediaMetadata3;
            int iConvertToRepeatMode22 = LegacyConversions.convertToRepeatMode(legacyPlayerInfo.repeatMode);
            boolean zConvertToShuffleModeEnabled22 = LegacyConversions.convertToShuffleModeEnabled(legacyPlayerInfo.shuffleMode);
            if (playbackStateCompat == playbackStateCompat2) {
            }
            Context context22 = this.context;
            PlaybackException playbackExceptionConvertToPlaybackException22 = LegacyConversions.convertToPlaybackException(playbackStateCompat2, context22);
            if (playbackStateCompat2 != null) {
            }
            playbackException = playbackExceptionConvertToPlaybackException22;
            j7 = j;
            sessionError = null;
            long jConvertToCurrentPositionMs422 = LegacyConversions.convertToCurrentPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
            long jConvertToBufferedPositionMs322 = LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
            SessionCommands sessionCommands5222 = sessionCommands2;
            ImmutableList immutableList4222 = mediaButtonPreferencesFromCustomLayout;
            SessionError sessionError2222 = sessionError;
            int iCalculateBufferedPercentage222 = MediaUtils.calculateBufferedPercentage(LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7), LegacyConversions.convertToDurationMs(mediaMetadataCompat3));
            long jConvertToBufferedPositionMs2222 = LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7) - LegacyConversions.convertToCurrentPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
            if (mediaMetadataCompat3 == null) {
            }
            if (playbackStateCompat2 == null) {
            }
            if (mediaControllerCompat$PlaybackInfo3 == null) {
            }
            if (playbackStateCompat2 != null) {
            }
            if (playbackStateCompat2 == null) {
            }
            int i202222 = i5;
            if (playbackStateCompat2 == null) {
            }
            if (mediaControllerCompat$PlaybackInfo4 != null) {
            }
            DeviceInfo deviceInfo2222 = deviceInfoBuild;
            if (mediaControllerCompat$PlaybackInfo4 != null) {
            }
            if (mediaControllerCompat$PlaybackInfo4 == null) {
            }
            PlayerInfo playerInfo22222 = (PlayerInfo) quantizerWu2.weights;
            long j122222 = playerInfo22222.seekBackIncrementMs;
            long j132222 = playerInfo22222.seekForwardIncrementMs;
            long j142222 = playerInfo22222.maxSeekToPreviousPositionMs;
            Bundle bundle72222 = legacyPlayerInfo.sessionExtras;
            if (windowCount < queueTimeline2.getWindowCount()) {
            }
            SessionPositionInfo sessionPositionInfo2222 = new SessionPositionInfo(createPositionInfo(windowCount, mediaItem, jConvertToCurrentPositionMs422, z18), z18, SystemClock.elapsedRealtime(), jConvertToDurationMs, jConvertToBufferedPositionMs322, iCalculateBufferedPercentage222, jConvertToBufferedPositionMs2222, -9223372036854775807L, jConvertToDurationMs, jConvertToBufferedPositionMs322);
            Player.PositionInfo positionInfo2222 = SessionPositionInfo.DEFAULT_POSITION_INFO;
            int i212222 = i3;
            PlayerInfo playerInfo32222 = new PlayerInfo(playbackException2, 0, sessionPositionInfo2222, positionInfo2222, positionInfo2222, 0, playbackParameters, i212222, z5, VideoSize.UNKNOWN, queueTimeline3, 0, mediaMetadata422, 1.0f, 1.0f, audioAttributes, 0, CueGroup.EMPTY_TIME_ZERO, deviceInfo2222, i23, z21, z7, 1, 0, i202222, z20, false, mediaMetadata2, j122222, j132222, j142222, Tracks.EMPTY, TrackSelectionParameters.DEFAULT);
            QuantizerWu quantizerWu32222 = new QuantizerWu(playerInfo32222, sessionCommands5222, commands, immutableList4222, bundle72222, sessionError2222);
            LegacyPlayerInfo legacyPlayerInfo32222 = this.legacyPlayerInfo;
            quantizerWu = this.controllerInfo;
            MediaController mediaController32222 = mediaController;
            long j152222 = mediaController32222.timeDiffMs;
            zIsEmpty = ((PlayerInfo) quantizerWu.weights).timeline.isEmpty();
            boolean zIsEmpty22222 = queueTimeline3.isEmpty();
            if (!zIsEmpty) {
            }
            Pair pairCreate22222 = Pair.create(num2, num);
            updateControllerInfo(z, legacyPlayerInfo, true, quantizerWu32222, (Integer) pairCreate22222.first, (Integer) pairCreate22222.second);
            if (this.hasPendingExtrasChange) {
            }
        }
        mediaControllerCompat$PlaybackInfo3 = mediaControllerCompat$PlaybackInfo2;
        z4 = false;
        if (LegacyConversions.hasAction(j5, 4L)) {
            j6 = 4;
            if (LegacyConversions.hasAction(j5, 2L)) {
                builder2.add(1);
            } else {
                builder2.add(1);
            }
        }
        if (LegacyConversions.hasAction(j5, 1024L)) {
        }
        if (LegacyConversions.hasAction(j5, 16384L)) {
        }
        builder2.add(2);
        if (LegacyConversions.hasAction(j5, 8L)) {
        }
        if (LegacyConversions.hasAction(j5, 64L)) {
        }
        Bundle bundle3222 = bundle;
        if (LegacyConversions.hasAction(j5, 256L)) {
        }
        if (LegacyConversions.hasAction(j5, 32L)) {
        }
        if (LegacyConversions.hasAction(j5, 16L)) {
        }
        if (LegacyConversions.hasAction(j5, 4194304L)) {
        }
        if (LegacyConversions.hasAction(j5, 1L)) {
        }
        if (i != 1) {
        }
        builder2.addAll(23, 17, 18, 16, 21, 32);
        if ((flags & j6) != j4) {
        }
        if (LegacyConversions.hasAction(j5, 4096L)) {
        }
        if (z2) {
        }
        Player.Commands commands2222 = new Player.Commands(builder2.build());
        charSequence = legacyPlayerInfo2.queueTitle;
        charSequence2 = legacyPlayerInfo.queueTitle;
        if (charSequence != charSequence2) {
        }
        androidx.media3.common.MediaMetadata mediaMetadata4222 = mediaMetadata3;
        int iConvertToRepeatMode222 = LegacyConversions.convertToRepeatMode(legacyPlayerInfo.repeatMode);
        boolean zConvertToShuffleModeEnabled222 = LegacyConversions.convertToShuffleModeEnabled(legacyPlayerInfo.shuffleMode);
        if (playbackStateCompat == playbackStateCompat2) {
        }
        Context context222 = this.context;
        PlaybackException playbackExceptionConvertToPlaybackException222 = LegacyConversions.convertToPlaybackException(playbackStateCompat2, context222);
        if (playbackStateCompat2 != null) {
        }
        playbackException = playbackExceptionConvertToPlaybackException222;
        j7 = j;
        sessionError = null;
        long jConvertToCurrentPositionMs4222 = LegacyConversions.convertToCurrentPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
        long jConvertToBufferedPositionMs3222 = LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
        SessionCommands sessionCommands52222 = sessionCommands2;
        ImmutableList immutableList42222 = mediaButtonPreferencesFromCustomLayout;
        SessionError sessionError22222 = sessionError;
        int iCalculateBufferedPercentage2222 = MediaUtils.calculateBufferedPercentage(LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7), LegacyConversions.convertToDurationMs(mediaMetadataCompat3));
        long jConvertToBufferedPositionMs22222 = LegacyConversions.convertToBufferedPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7) - LegacyConversions.convertToCurrentPositionMs(playbackStateCompat2, mediaMetadataCompat3, j7);
        if (mediaMetadataCompat3 == null) {
        }
        if (playbackStateCompat2 == null) {
        }
        if (mediaControllerCompat$PlaybackInfo3 == null) {
        }
        if (playbackStateCompat2 != null) {
        }
        if (playbackStateCompat2 == null) {
        }
        int i2022222 = i5;
        if (playbackStateCompat2 == null) {
        }
        if (mediaControllerCompat$PlaybackInfo4 != null) {
        }
        DeviceInfo deviceInfo22222 = deviceInfoBuild;
        if (mediaControllerCompat$PlaybackInfo4 != null) {
        }
        if (mediaControllerCompat$PlaybackInfo4 == null) {
        }
        PlayerInfo playerInfo222222 = (PlayerInfo) quantizerWu2.weights;
        long j1222222 = playerInfo222222.seekBackIncrementMs;
        long j1322222 = playerInfo222222.seekForwardIncrementMs;
        long j1422222 = playerInfo222222.maxSeekToPreviousPositionMs;
        Bundle bundle722222 = legacyPlayerInfo.sessionExtras;
        if (windowCount < queueTimeline2.getWindowCount()) {
        }
        SessionPositionInfo sessionPositionInfo22222 = new SessionPositionInfo(createPositionInfo(windowCount, mediaItem, jConvertToCurrentPositionMs4222, z18), z18, SystemClock.elapsedRealtime(), jConvertToDurationMs, jConvertToBufferedPositionMs3222, iCalculateBufferedPercentage2222, jConvertToBufferedPositionMs22222, -9223372036854775807L, jConvertToDurationMs, jConvertToBufferedPositionMs3222);
        Player.PositionInfo positionInfo22222 = SessionPositionInfo.DEFAULT_POSITION_INFO;
        int i2122222 = i3;
        PlayerInfo playerInfo322222 = new PlayerInfo(playbackException2, 0, sessionPositionInfo22222, positionInfo22222, positionInfo22222, 0, playbackParameters, i2122222, z5, VideoSize.UNKNOWN, queueTimeline3, 0, mediaMetadata4222, 1.0f, 1.0f, audioAttributes, 0, CueGroup.EMPTY_TIME_ZERO, deviceInfo22222, i23, z21, z7, 1, 0, i2022222, z20, false, mediaMetadata2, j1222222, j1322222, j1422222, Tracks.EMPTY, TrackSelectionParameters.DEFAULT);
        QuantizerWu quantizerWu322222 = new QuantizerWu(playerInfo322222, sessionCommands52222, commands, immutableList42222, bundle722222, sessionError22222);
        LegacyPlayerInfo legacyPlayerInfo322222 = this.legacyPlayerInfo;
        quantizerWu = this.controllerInfo;
        MediaController mediaController322222 = mediaController;
        long j1522222 = mediaController322222.timeDiffMs;
        zIsEmpty = ((PlayerInfo) quantizerWu.weights).timeline.isEmpty();
        boolean zIsEmpty222222 = queueTimeline3.isEmpty();
        if (!zIsEmpty) {
        }
        Pair pairCreate222222 = Pair.create(num2, num);
        updateControllerInfo(z, legacyPlayerInfo, true, quantizerWu322222, (Integer) pairCreate222222.first, (Integer) pairCreate222222.second);
        if (this.hasPendingExtrasChange) {
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void increaseDeviceVolume(int i) {
        int deviceVolume = getDeviceVolume();
        int i2 = getDeviceInfo().maxVolume;
        if (i2 == 0 || deviceVolume + 1 <= i2) {
            PlayerInfo playerInfoCopyWithDeviceVolume = ((PlayerInfo) this.controllerInfo.weights).copyWithDeviceVolume(deviceVolume + 1, isDeviceMuted());
            QuantizerWu quantizerWu = this.controllerInfo;
            updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithDeviceVolume, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        }
        ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).controllerFwk.adjustVolume(1, i);
    }

    public final void initializeLegacyPlaylist() {
        this.hasInitializedLegacyPlaylist = true;
        Timeline.Window window = new Timeline.Window();
        PlayerInfo playerInfo = (PlayerInfo) this.controllerInfo.weights;
        QueueTimeline queueTimeline = (QueueTimeline) playerInfo.timeline;
        int i = playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex;
        queueTimeline.getWindow(i, window, 0L);
        MediaItem mediaItem = window.mediaItem;
        if (queueTimeline.getQueueId(i) != -1) {
            boolean z = ((PlayerInfo) this.controllerInfo.weights).playWhenReady;
            CallbackWrapper callbackWrapper = this.controllerCompat;
            if (z) {
                ((MediaController.TransportControls) callbackWrapper.getTransportControls().impl).play();
            } else {
                ((MediaController.TransportControls) callbackWrapper.getTransportControls().impl).prepare();
            }
        } else {
            MediaItem.RequestMetadata requestMetadata = mediaItem.requestMetadata;
            String str = mediaItem.mediaId;
            if (requestMetadata.mediaUri != null) {
                boolean z2 = ((PlayerInfo) this.controllerInfo.weights).playWhenReady;
                CallbackWrapper callbackWrapper2 = this.controllerCompat;
                if (z2) {
                    MediaBrowserCompat transportControls = callbackWrapper2.getTransportControls();
                    Uri uri = requestMetadata.mediaUri;
                    Bundle bundle = requestMetadata.extras;
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    ((MediaController.TransportControls) transportControls.impl).playFromUri(uri, bundle);
                } else {
                    MediaBrowserCompat transportControls2 = callbackWrapper2.getTransportControls();
                    Uri uri2 = requestMetadata.mediaUri;
                    Bundle bundle2 = requestMetadata.extras;
                    if (bundle2 == null) {
                        bundle2 = Bundle.EMPTY;
                    }
                    ((MediaController.TransportControls) transportControls2.impl).prepareFromUri(uri2, bundle2);
                }
            } else {
                String str2 = requestMetadata.searchQuery;
                QuantizerWu quantizerWu = this.controllerInfo;
                if (str2 != null) {
                    boolean z3 = ((PlayerInfo) quantizerWu.weights).playWhenReady;
                    CallbackWrapper callbackWrapper3 = this.controllerCompat;
                    if (z3) {
                        MediaBrowserCompat transportControls3 = callbackWrapper3.getTransportControls();
                        String str3 = requestMetadata.searchQuery;
                        Bundle bundle3 = requestMetadata.extras;
                        if (bundle3 == null) {
                            bundle3 = Bundle.EMPTY;
                        }
                        ((MediaController.TransportControls) transportControls3.impl).playFromSearch(str3, bundle3);
                    } else {
                        MediaBrowserCompat transportControls4 = callbackWrapper3.getTransportControls();
                        String str4 = requestMetadata.searchQuery;
                        Bundle bundle4 = requestMetadata.extras;
                        if (bundle4 == null) {
                            bundle4 = Bundle.EMPTY;
                        }
                        ((MediaController.TransportControls) transportControls4.impl).prepareFromSearch(str4, bundle4);
                    }
                } else {
                    boolean z4 = ((PlayerInfo) quantizerWu.weights).playWhenReady;
                    CallbackWrapper callbackWrapper4 = this.controllerCompat;
                    if (z4) {
                        MediaBrowserCompat transportControls5 = callbackWrapper4.getTransportControls();
                        Bundle bundle5 = requestMetadata.extras;
                        if (bundle5 == null) {
                            bundle5 = Bundle.EMPTY;
                        }
                        ((MediaController.TransportControls) transportControls5.impl).playFromMediaId(str, bundle5);
                    } else {
                        MediaBrowserCompat transportControls6 = callbackWrapper4.getTransportControls();
                        Bundle bundle6 = requestMetadata.extras;
                        if (bundle6 == null) {
                            bundle6 = Bundle.EMPTY;
                        }
                        ((MediaController.TransportControls) transportControls6.impl).prepareFromMediaId(str, bundle6);
                    }
                }
            }
        }
        if (((PlayerInfo) this.controllerInfo.weights).sessionPositionInfo.positionInfo.positionMs != 0) {
            ((MediaController.TransportControls) this.controllerCompat.getTransportControls().impl).seekTo(((PlayerInfo) this.controllerInfo.weights).sessionPositionInfo.positionInfo.positionMs);
        }
        if (((Player.Commands) this.controllerInfo.momentsG).contains(20)) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < queueTimeline.getWindowCount(); i2++) {
                if (i2 != i && queueTimeline.getQueueId(i2) == -1) {
                    queueTimeline.getWindow(i2, window, 0L);
                    arrayList.add(window.mediaItem);
                }
            }
            addQueueItems(0, arrayList);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final boolean isConnected() {
        return this.connected;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final boolean isDeviceMuted() {
        PlayerInfo playerInfo = (PlayerInfo) this.controllerInfo.weights;
        if (playerInfo.deviceInfo.playbackType == 1) {
            return playerInfo.deviceMuted;
        }
        CallbackWrapper callbackWrapper = this.controllerCompat;
        if (callbackWrapper == null) {
            return false;
        }
        MediaControllerCompat$PlaybackInfo playbackInfo = ((MediaControllerCompat$MediaControllerImplApi23) callbackWrapper.mCallback).getPlaybackInfo();
        ImmutableSet immutableSet = LegacyConversions.KNOWN_METADATA_COMPAT_KEYS;
        return playbackInfo != null && playbackInfo.currentVolume == 0;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final boolean isLoading() {
        return false;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final boolean isPlaying() {
        return ((PlayerInfo) this.controllerInfo.weights).isPlaying;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final boolean isPlayingAd() {
        return ((PlayerInfo) this.controllerInfo.weights).sessionPositionInfo.isPlayingAd;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void moveMediaItem(int i, int i2) {
        moveMediaItems(i, i + 1, i2);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void moveMediaItems(int i, int i2, int i3) {
        UtilsKt.checkArgument(i >= 0 && i <= i2 && i3 >= 0);
        QueueTimeline queueTimeline = (QueueTimeline) ((PlayerInfo) this.controllerInfo.weights).timeline;
        int windowCount = queueTimeline.getWindowCount();
        int iMin = Math.min(i2, windowCount);
        int i4 = iMin - i;
        int i5 = windowCount - i4;
        int i6 = i5 - 1;
        int iMin2 = Math.min(i3, i5);
        if (i >= windowCount || i == iMin || i == iMin2) {
            return;
        }
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        if (currentMediaItemIndex >= i) {
            currentMediaItemIndex = currentMediaItemIndex < iMin ? -1 : currentMediaItemIndex - i4;
        }
        if (currentMediaItemIndex == -1) {
            currentMediaItemIndex = Util.constrainValue(i, 0, i6);
            Log.w("MCImplLegacy", "Currently playing item will be removed and added back to mimic move. Assumes item at " + currentMediaItemIndex + " would be the new current item");
        }
        if (currentMediaItemIndex >= iMin2) {
            currentMediaItemIndex += i4;
        }
        ArrayList arrayList = new ArrayList(queueTimeline.queuedMediaItems);
        Util.moveItems(arrayList, i, iMin, iMin2);
        PlayerInfo playerInfoCopyWithTimelineAndMediaItemIndex = ((PlayerInfo) this.controllerInfo.weights).copyWithTimelineAndMediaItemIndex(new QueueTimeline(ImmutableList.copyOf((Collection) arrayList), queueTimeline.fakeQueuedMediaItem), currentMediaItemIndex);
        QuantizerWu quantizerWu = this.controllerInfo;
        updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithTimelineAndMediaItemIndex, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        if (this.hasInitializedLegacyPlaylist) {
            ArrayList arrayList2 = new ArrayList();
            for (int i7 = 0; i7 < i4; i7++) {
                arrayList2.add((MediaSessionCompat$QueueItem) this.legacyPlayerInfo.queue.get(i));
                this.controllerCompat.removeQueueItem(((MediaSessionCompat$QueueItem) this.legacyPlayerInfo.queue.get(i)).description);
            }
            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                this.controllerCompat.addQueueItem(((MediaSessionCompat$QueueItem) arrayList2.get(i8)).description, i8 + iMin2);
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void mute() {
        Log.w("MCImplLegacy", "Session doesn't support muting the player");
    }

    public final void onConnected() throws LegacyConversions.ConversionException {
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel;
        int i;
        int shuffleMode;
        if (this.released || this.connected) {
            return;
        }
        this.connected = true;
        MediaControllerCompat$PlaybackInfo playbackInfo = ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).getPlaybackInfo();
        PlaybackStateCompat playbackStateCompatConvertToSafePlaybackStateCompat = convertToSafePlaybackStateCompat(this.controllerCompat.getPlaybackState());
        android.media.MediaMetadata metadata = ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).controllerFwk.getMetadata();
        if (metadata != null) {
            ArrayMap arrayMap = MediaMetadataCompat.METADATA_KEYS_TYPE;
            Parcel parcelObtain = Parcel.obtain();
            metadata.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            mediaMetadataCompatCreateFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
            mediaMetadataCompatCreateFromParcel.metadataFwk = metadata;
        } else {
            mediaMetadataCompatCreateFromParcel = null;
        }
        List<MediaSession.QueueItem> queue = ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).controllerFwk.getQueue();
        List listConvertToNonNullQueueItemList = convertToNonNullQueueItemList(queue != null ? MediaSessionCompat$QueueItem.fromQueueItemList(queue) : null);
        CharSequence queueTitle = ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).controllerFwk.getQueueTitle();
        androidx.media3.session.legacy.IMediaSession extraBinder = ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).sessionToken.getExtraBinder();
        int repeatMode = -1;
        if (extraBinder != null) {
            try {
                i = -1;
                repeatMode = extraBinder.getRepeatMode();
            } catch (RemoteException | SecurityException e) {
                Log.e("MediaControllerCompat", "Dead object in getRepeatMode.", e);
            }
        } else {
            i = -1;
        }
        androidx.media3.session.legacy.IMediaSession extraBinder2 = ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).sessionToken.getExtraBinder();
        if (extraBinder2 != null) {
            try {
                shuffleMode = extraBinder2.getShuffleMode();
            } catch (RemoteException | SecurityException e2) {
                Log.e("MediaControllerCompat", "Dead object in getShuffleMode.", e2);
            }
        } else {
            shuffleMode = i;
        }
        handleNewLegacyParameters(true, new LegacyPlayerInfo(playbackInfo, playbackStateCompatConvertToSafePlaybackStateCompat, mediaMetadataCompatCreateFromParcel, listConvertToNonNullQueueItemList, queueTitle, repeatMode, shuffleMode, Util.convertToNullIfInvalid(((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).controllerFwk.getExtras())));
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void pause() {
        setPlayWhenReady(false);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void play() {
        setPlayWhenReady(true);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void prepare() {
        PlayerInfo playerInfo = (PlayerInfo) this.controllerInfo.weights;
        if (playerInfo.playbackState != 1) {
            return;
        }
        PlayerInfo playerInfoCopyWithPlaybackState = playerInfo.copyWithPlaybackState(playerInfo.timeline.isEmpty() ? 4 : 2, null);
        QuantizerWu quantizerWu = this.controllerInfo;
        updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithPlaybackState, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        if (canInitializeLegacyPlaylist(this.controllerInfo)) {
            initializeLegacyPlaylist();
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void release() {
        Messenger messenger;
        if (this.released) {
            return;
        }
        this.released = true;
        MediaBrowserCompat mediaBrowserCompat = this.browserCompat;
        if (mediaBrowserCompat != null) {
            MediaBrowserCompat.MediaBrowserImplApi26 mediaBrowserImplApi26 = (MediaBrowserCompat.MediaBrowserImplApi26) mediaBrowserCompat.impl;
            CallbackWrapper callbackWrapper = mediaBrowserImplApi26.serviceBinderWrapper;
            if (callbackWrapper != null && (messenger = mediaBrowserImplApi26.callbacksMessenger) != null) {
                try {
                    callbackWrapper.sendRequest(7, null, messenger);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            mediaBrowserImplApi26.browserFwk.disconnect();
            this.browserCompat = null;
        }
        CallbackWrapper callbackWrapper2 = this.controllerCompat;
        if (callbackWrapper2 != null) {
            Set set = (Set) callbackWrapper2.mExecutor;
            ControllerCompatCallback controllerCompatCallback = this.controllerCompatCallback;
            if (set.remove(controllerCompatCallback)) {
                try {
                    ((MediaControllerCompat$MediaControllerImplApi23) callbackWrapper2.mCallback).unregisterCallback(controllerCompatCallback);
                } finally {
                    controllerCompatCallback.setHandler(null);
                }
            } else {
                Log.w("MediaControllerCompat", "the callback has never been registered");
            }
            controllerCompatCallback.pendingChangesHandler.removeCallbacksAndMessages(null);
            this.controllerCompat = null;
        }
        this.connected = false;
        this.listeners.release();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void removeListener(Player.Listener listener) {
        this.listeners.remove(listener);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void removeMediaItem(int i) {
        removeMediaItems(i, i + 1);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void removeMediaItems(int i, int i2) {
        UtilsKt.checkArgument(i >= 0 && i2 >= i);
        int windowCount = getCurrentTimeline().getWindowCount();
        int iMin = Math.min(i2, windowCount);
        if (i >= windowCount || i == iMin) {
            return;
        }
        QueueTimeline queueTimeline = (QueueTimeline) ((PlayerInfo) this.controllerInfo.weights).timeline;
        queueTimeline.getClass();
        ImmutableList.Builder builder = new ImmutableList.Builder(4);
        ImmutableList immutableList = queueTimeline.queuedMediaItems;
        builder.addAll(immutableList.subList(0, i));
        builder.addAll(immutableList.subList(iMin, immutableList.size()));
        QueueTimeline queueTimeline2 = new QueueTimeline(builder.build(), queueTimeline.fakeQueuedMediaItem);
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        int i3 = iMin - i;
        if (currentMediaItemIndex >= i) {
            currentMediaItemIndex = currentMediaItemIndex < iMin ? -1 : currentMediaItemIndex - i3;
        }
        if (currentMediaItemIndex == -1) {
            currentMediaItemIndex = Util.constrainValue(i, 0, queueTimeline2.getWindowCount() - 1);
            Log.w("MCImplLegacy", "Currently playing item is removed. Assumes item at " + currentMediaItemIndex + " is the new current item");
        }
        PlayerInfo playerInfoCopyWithTimelineAndMediaItemIndex = ((PlayerInfo) this.controllerInfo.weights).copyWithTimelineAndMediaItemIndex(queueTimeline2, currentMediaItemIndex);
        QuantizerWu quantizerWu = this.controllerInfo;
        updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithTimelineAndMediaItemIndex, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        if (this.hasInitializedLegacyPlaylist) {
            while (i < iMin && i < this.legacyPlayerInfo.queue.size()) {
                this.controllerCompat.removeQueueItem(((MediaSessionCompat$QueueItem) this.legacyPlayerInfo.queue.get(i)).description);
                i++;
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void replaceMediaItem(int i, MediaItem mediaItem) {
        replaceMediaItems(i, i + 1, ImmutableList.of((Object) mediaItem));
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void replaceMediaItems(int i, int i2, List list) {
        UtilsKt.checkArgument(i >= 0 && i <= i2);
        int windowCount = ((QueueTimeline) ((PlayerInfo) this.controllerInfo.weights).timeline).getWindowCount();
        if (i > windowCount) {
            return;
        }
        int iMin = Math.min(i2, windowCount);
        addMediaItems(iMin, list);
        removeMediaItems(i, iMin);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekBack() {
        ((MediaController.TransportControls) this.controllerCompat.getTransportControls().impl).rewind();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekForward() {
        ((MediaController.TransportControls) this.controllerCompat.getTransportControls().impl).fastForward();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekTo(long j) {
        seekToInternal$1(getCurrentMediaItemIndex(), j);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToDefaultPosition() {
        seekToInternal$1(getCurrentMediaItemIndex(), 0L);
    }

    public final void seekToInternal$1(int i, long j) {
        Integer num;
        Integer num2;
        int i2;
        long j2;
        long j3;
        long j4;
        int i3 = i;
        long j5 = j;
        UtilsKt.checkArgument(i3 >= 0);
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        Timeline timeline = ((PlayerInfo) this.controllerInfo.weights).timeline;
        if ((timeline.isEmpty() || i3 < timeline.getWindowCount()) && !isPlayingAd()) {
            if (i3 != currentMediaItemIndex) {
                long queueId = ((QueueTimeline) ((PlayerInfo) this.controllerInfo.weights).timeline).getQueueId(i3);
                if (queueId != -1) {
                    ((MediaController.TransportControls) this.controllerCompat.getTransportControls().impl).skipToQueueItem(queueId);
                    num = 2;
                } else {
                    Format$$ExternalSyntheticOutline0.m(i3, "Cannot seek to new media item due to the missing queue Id at media item, mediaItemIndex=", "MCImplLegacy");
                    i3 = currentMediaItemIndex;
                    num = null;
                }
            } else {
                i3 = currentMediaItemIndex;
                num = null;
            }
            long currentPosition = getCurrentPosition();
            if (j5 == -9223372036854775807L) {
                j5 = currentPosition;
                num2 = null;
            } else {
                ((MediaController.TransportControls) this.controllerCompat.getTransportControls().impl).seekTo(j5);
                num2 = 1;
            }
            if (num == null) {
                long bufferedPosition = getBufferedPosition();
                long duration = getDuration();
                long jMax = j5 < currentPosition ? j5 : Math.max(j5, bufferedPosition);
                j2 = jMax;
                i2 = duration == -9223372036854775807L ? 0 : (int) ((100 * jMax) / duration);
                j3 = jMax - j5;
                j4 = duration;
            } else {
                i2 = 0;
                j2 = 0;
                j3 = 0;
                j4 = -9223372036854775807L;
            }
            PlayerInfo playerInfoCopyWithSessionPositionInfo = ((PlayerInfo) this.controllerInfo.weights).copyWithSessionPositionInfo(new SessionPositionInfo(createPositionInfo(i3, !timeline.isEmpty() ? timeline.getWindow(i3, new Timeline.Window(), 0L).mediaItem : null, j5, false), false, SystemClock.elapsedRealtime(), j4, j2, i2, j3, -9223372036854775807L, j4, j2));
            if (playerInfoCopyWithSessionPositionInfo.playbackState != 1) {
                playerInfoCopyWithSessionPositionInfo = playerInfoCopyWithSessionPositionInfo.copyWithPlaybackState(2, null);
            }
            PlayerInfo playerInfo = playerInfoCopyWithSessionPositionInfo;
            QuantizerWu quantizerWu = this.controllerInfo;
            updateStateMaskedControllerInfo(new QuantizerWu(playerInfo, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), num2, num);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToNext() {
        ((MediaController.TransportControls) this.controllerCompat.getTransportControls().impl).skipToNext();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToNextMediaItem() {
        ((MediaController.TransportControls) this.controllerCompat.getTransportControls().impl).skipToNext();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToPrevious() {
        ((MediaController.TransportControls) this.controllerCompat.getTransportControls().impl).skipToPrevious();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToPreviousMediaItem() {
        ((MediaController.TransportControls) this.controllerCompat.getTransportControls().impl).skipToPrevious();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final ListenableFuture sendCustomCommand(SessionCommand sessionCommand, Bundle bundle) {
        Bundle bundle2 = sessionCommand.customExtras;
        if (this.controllerCompat == null) {
            return new ImmediateFuture(new SessionResult(-100));
        }
        if (bundle.isEmpty()) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        this.controllerCompat.getTransportControls().sendCustomAction(sessionCommand.customAction, bundle);
        return new ImmediateFuture(new SessionResult(0));
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setAudioAttributes(AudioAttributes audioAttributes, boolean z) {
        Log.w("MCImplLegacy", "Legacy session doesn't support setting audio attributes remotely");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setDeviceMuted(int i, boolean z) {
        if (z != isDeviceMuted()) {
            PlayerInfo playerInfoCopyWithDeviceVolume = ((PlayerInfo) this.controllerInfo.weights).copyWithDeviceVolume(getDeviceVolume(), z);
            QuantizerWu quantizerWu = this.controllerInfo;
            updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithDeviceVolume, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        }
        ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).controllerFwk.adjustVolume(z ? -100 : 100, i);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setDeviceVolume(int i, int i2) {
        DeviceInfo deviceInfo = getDeviceInfo();
        int i3 = deviceInfo.minVolume;
        int i4 = deviceInfo.maxVolume;
        if (i3 <= i && (i4 == 0 || i <= i4)) {
            PlayerInfo playerInfoCopyWithDeviceVolume = ((PlayerInfo) this.controllerInfo.weights).copyWithDeviceVolume(i, isDeviceMuted());
            QuantizerWu quantizerWu = this.controllerInfo;
            updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithDeviceVolume, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        }
        ((MediaControllerCompat$MediaControllerImplApi23) this.controllerCompat.mCallback).controllerFwk.setVolumeTo(i, i2);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setMediaItem(MediaItem mediaItem) {
        setMediaItem(mediaItem, -9223372036854775807L);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setMediaItem$1(MediaItem mediaItem) {
        setMediaItem(mediaItem);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setMediaItems(List list, int i, long j) {
        if (list.isEmpty()) {
            clearMediaItems();
            return;
        }
        PlayerInfo playerInfoCopyWithTimelineAndSessionPositionInfo = ((PlayerInfo) this.controllerInfo.weights).copyWithTimelineAndSessionPositionInfo(QueueTimeline.DEFAULT.copyWithNewMediaItems(0, list), new SessionPositionInfo(createPositionInfo(i, (MediaItem) list.get(i), j == -9223372036854775807L ? 0L : j, false), false, SystemClock.elapsedRealtime(), -9223372036854775807L, 0L, 0, 0L, -9223372036854775807L, -9223372036854775807L, 0L), 0);
        QuantizerWu quantizerWu = this.controllerInfo;
        updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithTimelineAndSessionPositionInfo, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        if (canInitializeLegacyPlaylist(this.controllerInfo)) {
            initializeLegacyPlaylist();
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setPlayWhenReady(boolean z) {
        PlayerInfo playerInfo = (PlayerInfo) this.controllerInfo.weights;
        if (playerInfo.playWhenReady == z) {
            return;
        }
        this.currentPositionMs = MediaUtils.getUpdatedCurrentPositionMs(playerInfo, this.currentPositionMs, this.lastSetPlayWhenReadyCalledTimeMs, this.instance.timeDiffMs);
        this.lastSetPlayWhenReadyCalledTimeMs = SystemClock.elapsedRealtime();
        PlayerInfo playerInfoCopyWithPlayWhenReady = ((PlayerInfo) this.controllerInfo.weights).copyWithPlayWhenReady(1, z, 0);
        QuantizerWu quantizerWu = this.controllerInfo;
        updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithPlayWhenReady, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        if (!this.hasInitializedLegacyPlaylist) {
            if (canInitializeLegacyPlaylist(this.controllerInfo)) {
                initializeLegacyPlaylist();
            }
        } else {
            CallbackWrapper callbackWrapper = this.controllerCompat;
            if (z) {
                ((MediaController.TransportControls) callbackWrapper.getTransportControls().impl).play();
            } else {
                ((MediaController.TransportControls) callbackWrapper.getTransportControls().impl).pause();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        if (!playbackParameters.equals(getPlaybackParameters())) {
            PlayerInfo playerInfoCopyWithPlaybackParameters = ((PlayerInfo) this.controllerInfo.weights).copyWithPlaybackParameters(playbackParameters);
            QuantizerWu quantizerWu = this.controllerInfo;
            updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithPlaybackParameters, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        }
        this.controllerCompat.getTransportControls().setPlaybackSpeed(playbackParameters.speed);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setPlaybackSpeed(float f) {
        if (f != getPlaybackParameters().speed) {
            PlayerInfo playerInfoCopyWithPlaybackParameters = ((PlayerInfo) this.controllerInfo.weights).copyWithPlaybackParameters(new PlaybackParameters(f));
            QuantizerWu quantizerWu = this.controllerInfo;
            updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithPlaybackParameters, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        }
        this.controllerCompat.getTransportControls().setPlaybackSpeed(f);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setPlaylistMetadata(androidx.media3.common.MediaMetadata mediaMetadata) {
        Log.w("MCImplLegacy", "Session doesn't support setting playlist metadata");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setRepeatMode(int i) {
        if (i != getRepeatMode()) {
            PlayerInfo playerInfoCopyWithRepeatMode = ((PlayerInfo) this.controllerInfo.weights).copyWithRepeatMode(i);
            QuantizerWu quantizerWu = this.controllerInfo;
            updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithRepeatMode, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        }
        MediaBrowserCompat transportControls = this.controllerCompat.getTransportControls();
        int iConvertToPlaybackStateCompatRepeatMode = LegacyConversions.convertToPlaybackStateCompatRepeatMode(i);
        Bundle bundle = new Bundle();
        bundle.putInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE", iConvertToPlaybackStateCompatRepeatMode);
        transportControls.sendCustomAction("android.support.v4.media.session.action.SET_REPEAT_MODE", bundle);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setShuffleModeEnabled(boolean z) {
        if (z != getShuffleModeEnabled()) {
            PlayerInfo playerInfoCopyWithShuffleModeEnabled = ((PlayerInfo) this.controllerInfo.weights).copyWithShuffleModeEnabled(z);
            QuantizerWu quantizerWu = this.controllerInfo;
            updateStateMaskedControllerInfo(new QuantizerWu(playerInfoCopyWithShuffleModeEnabled, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        }
        MediaBrowserCompat transportControls = this.controllerCompat.getTransportControls();
        ImmutableSet immutableSet = LegacyConversions.KNOWN_METADATA_COMPAT_KEYS;
        Bundle bundle = new Bundle();
        bundle.putInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE", z ? 1 : 0);
        transportControls.sendCustomAction("android.support.v4.media.session.action.SET_SHUFFLE_MODE", bundle);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
        Log.w("MCImplLegacy", "Session doesn't support setting SurfaceHolder");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setVolume(float f) {
        Log.w("MCImplLegacy", "Session doesn't support setting player volume");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void stop() {
        PlayerInfo playerInfo = (PlayerInfo) this.controllerInfo.weights;
        if (playerInfo.playbackState == 1) {
            return;
        }
        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
        Player.PositionInfo positionInfo = sessionPositionInfo.positionInfo;
        boolean z = sessionPositionInfo.isPlayingAd;
        long j = sessionPositionInfo.durationMs;
        long j2 = positionInfo.positionMs;
        PlayerInfo playerInfoCopyWithSessionPositionInfo = playerInfo.copyWithSessionPositionInfo(new SessionPositionInfo(positionInfo, z, SystemClock.elapsedRealtime(), j, j2, MediaUtils.calculateBufferedPercentage(j2, j), 0L, -9223372036854775807L, j, j2));
        PlayerInfo playerInfo2 = (PlayerInfo) this.controllerInfo.weights;
        if (playerInfo2.playbackState != 1) {
            playerInfoCopyWithSessionPositionInfo = playerInfoCopyWithSessionPositionInfo.copyWithPlaybackState(1, playerInfo2.playerError);
        }
        PlayerInfo playerInfo3 = playerInfoCopyWithSessionPositionInfo;
        QuantizerWu quantizerWu = this.controllerInfo;
        updateStateMaskedControllerInfo(new QuantizerWu(playerInfo3, (SessionCommands) quantizerWu.momentsR, (Player.Commands) quantizerWu.momentsG, (ImmutableList) quantizerWu.momentsB, (Bundle) quantizerWu.moments, (SessionError) null), null, null);
        this.hasInitializedLegacyPlaylist = false;
        ((MediaController.TransportControls) this.controllerCompat.getTransportControls().impl).stop();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void unmute() {
        Log.w("MCImplLegacy", "Session doesn't support unmuting the player");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce  */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [byte] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateControllerInfo(boolean z, LegacyPlayerInfo legacyPlayerInfo, boolean z2, final QuantizerWu quantizerWu, Integer num, Integer num2) {
        boolean z3;
        final ?? r4;
        SessionCommands sessionCommands = (SessionCommands) quantizerWu.momentsR;
        ImmutableList immutableList = (ImmutableList) quantizerWu.momentsB;
        LegacyPlayerInfo legacyPlayerInfo2 = this.legacyPlayerInfo;
        QuantizerWu quantizerWu2 = this.controllerInfo;
        if (z2) {
            this.legacyPlayerInfo = legacyPlayerInfo;
            this.pendingLegacyPlayerInfo = legacyPlayerInfo;
            if (canInitializeLegacyPlaylist(quantizerWu)) {
                this.hasInitializedLegacyPlaylist = true;
            }
        }
        this.controllerInfo = quantizerWu;
        MediaController mediaController = this.instance;
        if (z) {
            mediaController.notifyAccepted();
            if (((ImmutableList) quantizerWu2.momentsB).equals(immutableList)) {
                return;
            }
            mediaController.applicationHandler.post(new MediaControllerImplLegacy$$ExternalSyntheticLambda1(this, quantizerWu));
            return;
        }
        PlayerInfo playerInfo = (PlayerInfo) quantizerWu2.weights;
        Timeline timeline = playerInfo.timeline;
        PlayerInfo playerInfo2 = (PlayerInfo) quantizerWu.weights;
        SessionError sessionError = (SessionError) quantizerWu.cubes;
        boolean zEquals = timeline.equals(playerInfo2.timeline);
        final byte b = 5;
        ListenerSet listenerSet = this.listeners;
        if (!zEquals) {
            listenerSet.queueEvent(0, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    byte b2 = b;
                    QuantizerWu quantizerWu3 = quantizerWu;
                    Player.Listener listener = (Player.Listener) obj;
                    switch (b2) {
                        case 0:
                            listener.onIsPlayingChanged(((PlayerInfo) quantizerWu3.weights).isPlaying);
                            break;
                        case 1:
                            listener.onAudioSessionIdChanged(((PlayerInfo) quantizerWu3.weights).audioSessionId);
                            break;
                        case 2:
                            listener.onDeviceInfoChanged(((PlayerInfo) quantizerWu3.weights).deviceInfo);
                            break;
                        case 3:
                            PlayerInfo playerInfo3 = (PlayerInfo) quantizerWu3.weights;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 4:
                            listener.onAvailableCommandsChanged((Player.Commands) quantizerWu3.momentsG);
                            break;
                        case 5:
                            PlayerInfo playerInfo4 = (PlayerInfo) quantizerWu3.weights;
                            listener.onTimelineChanged(playerInfo4.timeline, playerInfo4.timelineChangeReason);
                            break;
                        case 6:
                            listener.onPlaylistMetadataChanged(((PlayerInfo) quantizerWu3.weights).playlistMetadata);
                            break;
                        case 7:
                            listener.onPlaybackStateChanged(((PlayerInfo) quantizerWu3.weights).playbackState);
                            break;
                        case 8:
                            listener.onPlayWhenReadyChanged(4, ((PlayerInfo) quantizerWu3.weights).playWhenReady);
                            break;
                        case 9:
                            listener.onPlaybackParametersChanged(((PlayerInfo) quantizerWu3.weights).playbackParameters);
                            break;
                        case 10:
                            listener.onRepeatModeChanged(((PlayerInfo) quantizerWu3.weights).repeatMode);
                            break;
                        case 11:
                            listener.onShuffleModeEnabledChanged(((PlayerInfo) quantizerWu3.weights).shuffleModeEnabled);
                            break;
                        default:
                            listener.onAudioAttributesChanged(((PlayerInfo) quantizerWu3.weights).audioAttributes);
                            break;
                    }
                }
            });
        }
        CharSequence charSequence = legacyPlayerInfo2.queueTitle;
        CharSequence charSequence2 = legacyPlayerInfo.queueTitle;
        PlaybackStateCompat playbackStateCompat = legacyPlayerInfo.playbackStateCompat;
        if (!TextUtils.equals(charSequence, charSequence2)) {
            final byte b2 = 6;
            listenerSet.queueEvent(15, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    byte b22 = b2;
                    QuantizerWu quantizerWu3 = quantizerWu;
                    Player.Listener listener = (Player.Listener) obj;
                    switch (b22) {
                        case 0:
                            listener.onIsPlayingChanged(((PlayerInfo) quantizerWu3.weights).isPlaying);
                            break;
                        case 1:
                            listener.onAudioSessionIdChanged(((PlayerInfo) quantizerWu3.weights).audioSessionId);
                            break;
                        case 2:
                            listener.onDeviceInfoChanged(((PlayerInfo) quantizerWu3.weights).deviceInfo);
                            break;
                        case 3:
                            PlayerInfo playerInfo3 = (PlayerInfo) quantizerWu3.weights;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 4:
                            listener.onAvailableCommandsChanged((Player.Commands) quantizerWu3.momentsG);
                            break;
                        case 5:
                            PlayerInfo playerInfo4 = (PlayerInfo) quantizerWu3.weights;
                            listener.onTimelineChanged(playerInfo4.timeline, playerInfo4.timelineChangeReason);
                            break;
                        case 6:
                            listener.onPlaylistMetadataChanged(((PlayerInfo) quantizerWu3.weights).playlistMetadata);
                            break;
                        case 7:
                            listener.onPlaybackStateChanged(((PlayerInfo) quantizerWu3.weights).playbackState);
                            break;
                        case 8:
                            listener.onPlayWhenReadyChanged(4, ((PlayerInfo) quantizerWu3.weights).playWhenReady);
                            break;
                        case 9:
                            listener.onPlaybackParametersChanged(((PlayerInfo) quantizerWu3.weights).playbackParameters);
                            break;
                        case 10:
                            listener.onRepeatModeChanged(((PlayerInfo) quantizerWu3.weights).repeatMode);
                            break;
                        case 11:
                            listener.onShuffleModeEnabledChanged(((PlayerInfo) quantizerWu3.weights).shuffleModeEnabled);
                            break;
                        default:
                            listener.onAudioAttributesChanged(((PlayerInfo) quantizerWu3.weights).audioAttributes);
                            break;
                    }
                }
            });
        }
        byte b3 = 2;
        if (num != null) {
            listenerSet.queueEvent(11, new MediaSessionStub$$ExternalSyntheticLambda81(quantizerWu2, quantizerWu, num, b3));
        }
        byte b4 = 13;
        if (num2 != null) {
            listenerSet.queueEvent(1, new TextLinkScope$$ExternalSyntheticLambda10(quantizerWu, num2, b4));
        }
        PlaybackStateCompat playbackStateCompat2 = legacyPlayerInfo2.playbackStateCompat;
        Splitter splitter = MediaUtils.defaultBrowserRoot;
        boolean z4 = playbackStateCompat2 != null && playbackStateCompat2.state == 7;
        boolean z5 = playbackStateCompat != null && playbackStateCompat.state == 7;
        final byte b5 = 3;
        final byte b6 = 10;
        if (z4 && z5) {
            String str = Util.DEVICE_DEBUG_INFO;
            if (playbackStateCompat2.errorCode != playbackStateCompat.errorCode || !TextUtils.equals(playbackStateCompat2.errorMessage, playbackStateCompat.errorMessage)) {
            }
        } else if (z4 != z5) {
            PlaybackException playbackExceptionConvertToPlaybackException = LegacyConversions.convertToPlaybackException(playbackStateCompat, this.context);
            listenerSet.queueEvent(10, new MediaControllerImplBase$$ExternalSyntheticLambda41(playbackExceptionConvertToPlaybackException, b5));
            if (playbackExceptionConvertToPlaybackException != null) {
                listenerSet.queueEvent(10, new MediaControllerImplBase$$ExternalSyntheticLambda41(playbackExceptionConvertToPlaybackException, (byte) 4));
            }
        }
        if (legacyPlayerInfo2.mediaMetadataCompat != legacyPlayerInfo.mediaMetadataCompat) {
            listenerSet.queueEvent(14, new MediaControllerImplLegacy$$ExternalSyntheticLambda2(this));
        }
        if (playerInfo.playbackState != playerInfo2.playbackState) {
            final byte b7 = 7;
            listenerSet.queueEvent(4, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    byte b22 = b7;
                    QuantizerWu quantizerWu3 = quantizerWu;
                    Player.Listener listener = (Player.Listener) obj;
                    switch (b22) {
                        case 0:
                            listener.onIsPlayingChanged(((PlayerInfo) quantizerWu3.weights).isPlaying);
                            break;
                        case 1:
                            listener.onAudioSessionIdChanged(((PlayerInfo) quantizerWu3.weights).audioSessionId);
                            break;
                        case 2:
                            listener.onDeviceInfoChanged(((PlayerInfo) quantizerWu3.weights).deviceInfo);
                            break;
                        case 3:
                            PlayerInfo playerInfo3 = (PlayerInfo) quantizerWu3.weights;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 4:
                            listener.onAvailableCommandsChanged((Player.Commands) quantizerWu3.momentsG);
                            break;
                        case 5:
                            PlayerInfo playerInfo4 = (PlayerInfo) quantizerWu3.weights;
                            listener.onTimelineChanged(playerInfo4.timeline, playerInfo4.timelineChangeReason);
                            break;
                        case 6:
                            listener.onPlaylistMetadataChanged(((PlayerInfo) quantizerWu3.weights).playlistMetadata);
                            break;
                        case 7:
                            listener.onPlaybackStateChanged(((PlayerInfo) quantizerWu3.weights).playbackState);
                            break;
                        case 8:
                            listener.onPlayWhenReadyChanged(4, ((PlayerInfo) quantizerWu3.weights).playWhenReady);
                            break;
                        case 9:
                            listener.onPlaybackParametersChanged(((PlayerInfo) quantizerWu3.weights).playbackParameters);
                            break;
                        case 10:
                            listener.onRepeatModeChanged(((PlayerInfo) quantizerWu3.weights).repeatMode);
                            break;
                        case 11:
                            listener.onShuffleModeEnabledChanged(((PlayerInfo) quantizerWu3.weights).shuffleModeEnabled);
                            break;
                        default:
                            listener.onAudioAttributesChanged(((PlayerInfo) quantizerWu3.weights).audioAttributes);
                            break;
                    }
                }
            });
        }
        final byte b8 = 8;
        if (playerInfo.playWhenReady != playerInfo2.playWhenReady) {
            listenerSet.queueEvent(5, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    byte b22 = b8;
                    QuantizerWu quantizerWu3 = quantizerWu;
                    Player.Listener listener = (Player.Listener) obj;
                    switch (b22) {
                        case 0:
                            listener.onIsPlayingChanged(((PlayerInfo) quantizerWu3.weights).isPlaying);
                            break;
                        case 1:
                            listener.onAudioSessionIdChanged(((PlayerInfo) quantizerWu3.weights).audioSessionId);
                            break;
                        case 2:
                            listener.onDeviceInfoChanged(((PlayerInfo) quantizerWu3.weights).deviceInfo);
                            break;
                        case 3:
                            PlayerInfo playerInfo3 = (PlayerInfo) quantizerWu3.weights;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 4:
                            listener.onAvailableCommandsChanged((Player.Commands) quantizerWu3.momentsG);
                            break;
                        case 5:
                            PlayerInfo playerInfo4 = (PlayerInfo) quantizerWu3.weights;
                            listener.onTimelineChanged(playerInfo4.timeline, playerInfo4.timelineChangeReason);
                            break;
                        case 6:
                            listener.onPlaylistMetadataChanged(((PlayerInfo) quantizerWu3.weights).playlistMetadata);
                            break;
                        case 7:
                            listener.onPlaybackStateChanged(((PlayerInfo) quantizerWu3.weights).playbackState);
                            break;
                        case 8:
                            listener.onPlayWhenReadyChanged(4, ((PlayerInfo) quantizerWu3.weights).playWhenReady);
                            break;
                        case 9:
                            listener.onPlaybackParametersChanged(((PlayerInfo) quantizerWu3.weights).playbackParameters);
                            break;
                        case 10:
                            listener.onRepeatModeChanged(((PlayerInfo) quantizerWu3.weights).repeatMode);
                            break;
                        case 11:
                            listener.onShuffleModeEnabledChanged(((PlayerInfo) quantizerWu3.weights).shuffleModeEnabled);
                            break;
                        default:
                            listener.onAudioAttributesChanged(((PlayerInfo) quantizerWu3.weights).audioAttributes);
                            break;
                    }
                }
            });
        }
        if (playerInfo.isPlaying != playerInfo2.isPlaying) {
            z3 = false;
            final ?? r1 = 0 == true ? 1 : 0;
            listenerSet.queueEvent(7, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    byte b22 = r1;
                    QuantizerWu quantizerWu3 = quantizerWu;
                    Player.Listener listener = (Player.Listener) obj;
                    switch (b22) {
                        case 0:
                            listener.onIsPlayingChanged(((PlayerInfo) quantizerWu3.weights).isPlaying);
                            break;
                        case 1:
                            listener.onAudioSessionIdChanged(((PlayerInfo) quantizerWu3.weights).audioSessionId);
                            break;
                        case 2:
                            listener.onDeviceInfoChanged(((PlayerInfo) quantizerWu3.weights).deviceInfo);
                            break;
                        case 3:
                            PlayerInfo playerInfo3 = (PlayerInfo) quantizerWu3.weights;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 4:
                            listener.onAvailableCommandsChanged((Player.Commands) quantizerWu3.momentsG);
                            break;
                        case 5:
                            PlayerInfo playerInfo4 = (PlayerInfo) quantizerWu3.weights;
                            listener.onTimelineChanged(playerInfo4.timeline, playerInfo4.timelineChangeReason);
                            break;
                        case 6:
                            listener.onPlaylistMetadataChanged(((PlayerInfo) quantizerWu3.weights).playlistMetadata);
                            break;
                        case 7:
                            listener.onPlaybackStateChanged(((PlayerInfo) quantizerWu3.weights).playbackState);
                            break;
                        case 8:
                            listener.onPlayWhenReadyChanged(4, ((PlayerInfo) quantizerWu3.weights).playWhenReady);
                            break;
                        case 9:
                            listener.onPlaybackParametersChanged(((PlayerInfo) quantizerWu3.weights).playbackParameters);
                            break;
                        case 10:
                            listener.onRepeatModeChanged(((PlayerInfo) quantizerWu3.weights).repeatMode);
                            break;
                        case 11:
                            listener.onShuffleModeEnabledChanged(((PlayerInfo) quantizerWu3.weights).shuffleModeEnabled);
                            break;
                        default:
                            listener.onAudioAttributesChanged(((PlayerInfo) quantizerWu3.weights).audioAttributes);
                            break;
                    }
                }
            });
        } else {
            z3 = false;
        }
        final byte b9 = 9;
        final byte b10 = 12;
        if (!playerInfo.playbackParameters.equals(playerInfo2.playbackParameters)) {
            listenerSet.queueEvent(12, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    byte b22 = b9;
                    QuantizerWu quantizerWu3 = quantizerWu;
                    Player.Listener listener = (Player.Listener) obj;
                    switch (b22) {
                        case 0:
                            listener.onIsPlayingChanged(((PlayerInfo) quantizerWu3.weights).isPlaying);
                            break;
                        case 1:
                            listener.onAudioSessionIdChanged(((PlayerInfo) quantizerWu3.weights).audioSessionId);
                            break;
                        case 2:
                            listener.onDeviceInfoChanged(((PlayerInfo) quantizerWu3.weights).deviceInfo);
                            break;
                        case 3:
                            PlayerInfo playerInfo3 = (PlayerInfo) quantizerWu3.weights;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 4:
                            listener.onAvailableCommandsChanged((Player.Commands) quantizerWu3.momentsG);
                            break;
                        case 5:
                            PlayerInfo playerInfo4 = (PlayerInfo) quantizerWu3.weights;
                            listener.onTimelineChanged(playerInfo4.timeline, playerInfo4.timelineChangeReason);
                            break;
                        case 6:
                            listener.onPlaylistMetadataChanged(((PlayerInfo) quantizerWu3.weights).playlistMetadata);
                            break;
                        case 7:
                            listener.onPlaybackStateChanged(((PlayerInfo) quantizerWu3.weights).playbackState);
                            break;
                        case 8:
                            listener.onPlayWhenReadyChanged(4, ((PlayerInfo) quantizerWu3.weights).playWhenReady);
                            break;
                        case 9:
                            listener.onPlaybackParametersChanged(((PlayerInfo) quantizerWu3.weights).playbackParameters);
                            break;
                        case 10:
                            listener.onRepeatModeChanged(((PlayerInfo) quantizerWu3.weights).repeatMode);
                            break;
                        case 11:
                            listener.onShuffleModeEnabledChanged(((PlayerInfo) quantizerWu3.weights).shuffleModeEnabled);
                            break;
                        default:
                            listener.onAudioAttributesChanged(((PlayerInfo) quantizerWu3.weights).audioAttributes);
                            break;
                    }
                }
            });
        }
        if (playerInfo.repeatMode != playerInfo2.repeatMode) {
            listenerSet.queueEvent(8, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    byte b22 = b6;
                    QuantizerWu quantizerWu3 = quantizerWu;
                    Player.Listener listener = (Player.Listener) obj;
                    switch (b22) {
                        case 0:
                            listener.onIsPlayingChanged(((PlayerInfo) quantizerWu3.weights).isPlaying);
                            break;
                        case 1:
                            listener.onAudioSessionIdChanged(((PlayerInfo) quantizerWu3.weights).audioSessionId);
                            break;
                        case 2:
                            listener.onDeviceInfoChanged(((PlayerInfo) quantizerWu3.weights).deviceInfo);
                            break;
                        case 3:
                            PlayerInfo playerInfo3 = (PlayerInfo) quantizerWu3.weights;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 4:
                            listener.onAvailableCommandsChanged((Player.Commands) quantizerWu3.momentsG);
                            break;
                        case 5:
                            PlayerInfo playerInfo4 = (PlayerInfo) quantizerWu3.weights;
                            listener.onTimelineChanged(playerInfo4.timeline, playerInfo4.timelineChangeReason);
                            break;
                        case 6:
                            listener.onPlaylistMetadataChanged(((PlayerInfo) quantizerWu3.weights).playlistMetadata);
                            break;
                        case 7:
                            listener.onPlaybackStateChanged(((PlayerInfo) quantizerWu3.weights).playbackState);
                            break;
                        case 8:
                            listener.onPlayWhenReadyChanged(4, ((PlayerInfo) quantizerWu3.weights).playWhenReady);
                            break;
                        case 9:
                            listener.onPlaybackParametersChanged(((PlayerInfo) quantizerWu3.weights).playbackParameters);
                            break;
                        case 10:
                            listener.onRepeatModeChanged(((PlayerInfo) quantizerWu3.weights).repeatMode);
                            break;
                        case 11:
                            listener.onShuffleModeEnabledChanged(((PlayerInfo) quantizerWu3.weights).shuffleModeEnabled);
                            break;
                        default:
                            listener.onAudioAttributesChanged(((PlayerInfo) quantizerWu3.weights).audioAttributes);
                            break;
                    }
                }
            });
        }
        if (playerInfo.shuffleModeEnabled != playerInfo2.shuffleModeEnabled) {
            final byte b11 = 11;
            listenerSet.queueEvent(9, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    byte b22 = b11;
                    QuantizerWu quantizerWu3 = quantizerWu;
                    Player.Listener listener = (Player.Listener) obj;
                    switch (b22) {
                        case 0:
                            listener.onIsPlayingChanged(((PlayerInfo) quantizerWu3.weights).isPlaying);
                            break;
                        case 1:
                            listener.onAudioSessionIdChanged(((PlayerInfo) quantizerWu3.weights).audioSessionId);
                            break;
                        case 2:
                            listener.onDeviceInfoChanged(((PlayerInfo) quantizerWu3.weights).deviceInfo);
                            break;
                        case 3:
                            PlayerInfo playerInfo3 = (PlayerInfo) quantizerWu3.weights;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 4:
                            listener.onAvailableCommandsChanged((Player.Commands) quantizerWu3.momentsG);
                            break;
                        case 5:
                            PlayerInfo playerInfo4 = (PlayerInfo) quantizerWu3.weights;
                            listener.onTimelineChanged(playerInfo4.timeline, playerInfo4.timelineChangeReason);
                            break;
                        case 6:
                            listener.onPlaylistMetadataChanged(((PlayerInfo) quantizerWu3.weights).playlistMetadata);
                            break;
                        case 7:
                            listener.onPlaybackStateChanged(((PlayerInfo) quantizerWu3.weights).playbackState);
                            break;
                        case 8:
                            listener.onPlayWhenReadyChanged(4, ((PlayerInfo) quantizerWu3.weights).playWhenReady);
                            break;
                        case 9:
                            listener.onPlaybackParametersChanged(((PlayerInfo) quantizerWu3.weights).playbackParameters);
                            break;
                        case 10:
                            listener.onRepeatModeChanged(((PlayerInfo) quantizerWu3.weights).repeatMode);
                            break;
                        case 11:
                            listener.onShuffleModeEnabledChanged(((PlayerInfo) quantizerWu3.weights).shuffleModeEnabled);
                            break;
                        default:
                            listener.onAudioAttributesChanged(((PlayerInfo) quantizerWu3.weights).audioAttributes);
                            break;
                    }
                }
            });
        }
        if (!playerInfo.audioAttributes.equals(playerInfo2.audioAttributes)) {
            listenerSet.queueEvent(20, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    byte b22 = b10;
                    QuantizerWu quantizerWu3 = quantizerWu;
                    Player.Listener listener = (Player.Listener) obj;
                    switch (b22) {
                        case 0:
                            listener.onIsPlayingChanged(((PlayerInfo) quantizerWu3.weights).isPlaying);
                            break;
                        case 1:
                            listener.onAudioSessionIdChanged(((PlayerInfo) quantizerWu3.weights).audioSessionId);
                            break;
                        case 2:
                            listener.onDeviceInfoChanged(((PlayerInfo) quantizerWu3.weights).deviceInfo);
                            break;
                        case 3:
                            PlayerInfo playerInfo3 = (PlayerInfo) quantizerWu3.weights;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 4:
                            listener.onAvailableCommandsChanged((Player.Commands) quantizerWu3.momentsG);
                            break;
                        case 5:
                            PlayerInfo playerInfo4 = (PlayerInfo) quantizerWu3.weights;
                            listener.onTimelineChanged(playerInfo4.timeline, playerInfo4.timelineChangeReason);
                            break;
                        case 6:
                            listener.onPlaylistMetadataChanged(((PlayerInfo) quantizerWu3.weights).playlistMetadata);
                            break;
                        case 7:
                            listener.onPlaybackStateChanged(((PlayerInfo) quantizerWu3.weights).playbackState);
                            break;
                        case 8:
                            listener.onPlayWhenReadyChanged(4, ((PlayerInfo) quantizerWu3.weights).playWhenReady);
                            break;
                        case 9:
                            listener.onPlaybackParametersChanged(((PlayerInfo) quantizerWu3.weights).playbackParameters);
                            break;
                        case 10:
                            listener.onRepeatModeChanged(((PlayerInfo) quantizerWu3.weights).repeatMode);
                            break;
                        case 11:
                            listener.onShuffleModeEnabledChanged(((PlayerInfo) quantizerWu3.weights).shuffleModeEnabled);
                            break;
                        default:
                            listener.onAudioAttributesChanged(((PlayerInfo) quantizerWu3.weights).audioAttributes);
                            break;
                    }
                }
            });
        }
        if (playerInfo.audioSessionId != playerInfo2.audioSessionId) {
            r4 = 1;
            listenerSet.queueEvent(21, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    byte b22 = r4;
                    QuantizerWu quantizerWu3 = quantizerWu;
                    Player.Listener listener = (Player.Listener) obj;
                    switch (b22) {
                        case 0:
                            listener.onIsPlayingChanged(((PlayerInfo) quantizerWu3.weights).isPlaying);
                            break;
                        case 1:
                            listener.onAudioSessionIdChanged(((PlayerInfo) quantizerWu3.weights).audioSessionId);
                            break;
                        case 2:
                            listener.onDeviceInfoChanged(((PlayerInfo) quantizerWu3.weights).deviceInfo);
                            break;
                        case 3:
                            PlayerInfo playerInfo3 = (PlayerInfo) quantizerWu3.weights;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 4:
                            listener.onAvailableCommandsChanged((Player.Commands) quantizerWu3.momentsG);
                            break;
                        case 5:
                            PlayerInfo playerInfo4 = (PlayerInfo) quantizerWu3.weights;
                            listener.onTimelineChanged(playerInfo4.timeline, playerInfo4.timelineChangeReason);
                            break;
                        case 6:
                            listener.onPlaylistMetadataChanged(((PlayerInfo) quantizerWu3.weights).playlistMetadata);
                            break;
                        case 7:
                            listener.onPlaybackStateChanged(((PlayerInfo) quantizerWu3.weights).playbackState);
                            break;
                        case 8:
                            listener.onPlayWhenReadyChanged(4, ((PlayerInfo) quantizerWu3.weights).playWhenReady);
                            break;
                        case 9:
                            listener.onPlaybackParametersChanged(((PlayerInfo) quantizerWu3.weights).playbackParameters);
                            break;
                        case 10:
                            listener.onRepeatModeChanged(((PlayerInfo) quantizerWu3.weights).repeatMode);
                            break;
                        case 11:
                            listener.onShuffleModeEnabledChanged(((PlayerInfo) quantizerWu3.weights).shuffleModeEnabled);
                            break;
                        default:
                            listener.onAudioAttributesChanged(((PlayerInfo) quantizerWu3.weights).audioAttributes);
                            break;
                    }
                }
            });
        } else {
            r4 = 1;
        }
        if (!playerInfo.deviceInfo.equals(playerInfo2.deviceInfo)) {
            final byte b12 = 2;
            listenerSet.queueEvent(29, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    byte b22 = b12;
                    QuantizerWu quantizerWu3 = quantizerWu;
                    Player.Listener listener = (Player.Listener) obj;
                    switch (b22) {
                        case 0:
                            listener.onIsPlayingChanged(((PlayerInfo) quantizerWu3.weights).isPlaying);
                            break;
                        case 1:
                            listener.onAudioSessionIdChanged(((PlayerInfo) quantizerWu3.weights).audioSessionId);
                            break;
                        case 2:
                            listener.onDeviceInfoChanged(((PlayerInfo) quantizerWu3.weights).deviceInfo);
                            break;
                        case 3:
                            PlayerInfo playerInfo3 = (PlayerInfo) quantizerWu3.weights;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 4:
                            listener.onAvailableCommandsChanged((Player.Commands) quantizerWu3.momentsG);
                            break;
                        case 5:
                            PlayerInfo playerInfo4 = (PlayerInfo) quantizerWu3.weights;
                            listener.onTimelineChanged(playerInfo4.timeline, playerInfo4.timelineChangeReason);
                            break;
                        case 6:
                            listener.onPlaylistMetadataChanged(((PlayerInfo) quantizerWu3.weights).playlistMetadata);
                            break;
                        case 7:
                            listener.onPlaybackStateChanged(((PlayerInfo) quantizerWu3.weights).playbackState);
                            break;
                        case 8:
                            listener.onPlayWhenReadyChanged(4, ((PlayerInfo) quantizerWu3.weights).playWhenReady);
                            break;
                        case 9:
                            listener.onPlaybackParametersChanged(((PlayerInfo) quantizerWu3.weights).playbackParameters);
                            break;
                        case 10:
                            listener.onRepeatModeChanged(((PlayerInfo) quantizerWu3.weights).repeatMode);
                            break;
                        case 11:
                            listener.onShuffleModeEnabledChanged(((PlayerInfo) quantizerWu3.weights).shuffleModeEnabled);
                            break;
                        default:
                            listener.onAudioAttributesChanged(((PlayerInfo) quantizerWu3.weights).audioAttributes);
                            break;
                    }
                }
            });
        }
        if (playerInfo.deviceVolume != playerInfo2.deviceVolume || playerInfo.deviceMuted != playerInfo2.deviceMuted) {
            listenerSet.queueEvent(30, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    byte b22 = b5;
                    QuantizerWu quantizerWu3 = quantizerWu;
                    Player.Listener listener = (Player.Listener) obj;
                    switch (b22) {
                        case 0:
                            listener.onIsPlayingChanged(((PlayerInfo) quantizerWu3.weights).isPlaying);
                            break;
                        case 1:
                            listener.onAudioSessionIdChanged(((PlayerInfo) quantizerWu3.weights).audioSessionId);
                            break;
                        case 2:
                            listener.onDeviceInfoChanged(((PlayerInfo) quantizerWu3.weights).deviceInfo);
                            break;
                        case 3:
                            PlayerInfo playerInfo3 = (PlayerInfo) quantizerWu3.weights;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 4:
                            listener.onAvailableCommandsChanged((Player.Commands) quantizerWu3.momentsG);
                            break;
                        case 5:
                            PlayerInfo playerInfo4 = (PlayerInfo) quantizerWu3.weights;
                            listener.onTimelineChanged(playerInfo4.timeline, playerInfo4.timelineChangeReason);
                            break;
                        case 6:
                            listener.onPlaylistMetadataChanged(((PlayerInfo) quantizerWu3.weights).playlistMetadata);
                            break;
                        case 7:
                            listener.onPlaybackStateChanged(((PlayerInfo) quantizerWu3.weights).playbackState);
                            break;
                        case 8:
                            listener.onPlayWhenReadyChanged(4, ((PlayerInfo) quantizerWu3.weights).playWhenReady);
                            break;
                        case 9:
                            listener.onPlaybackParametersChanged(((PlayerInfo) quantizerWu3.weights).playbackParameters);
                            break;
                        case 10:
                            listener.onRepeatModeChanged(((PlayerInfo) quantizerWu3.weights).repeatMode);
                            break;
                        case 11:
                            listener.onShuffleModeEnabledChanged(((PlayerInfo) quantizerWu3.weights).shuffleModeEnabled);
                            break;
                        default:
                            listener.onAudioAttributesChanged(((PlayerInfo) quantizerWu3.weights).audioAttributes);
                            break;
                    }
                }
            });
        }
        if (!((Player.Commands) quantizerWu2.momentsG).equals((Player.Commands) quantizerWu.momentsG)) {
            final byte b13 = 4;
            listenerSet.queueEvent(13, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    byte b22 = b13;
                    QuantizerWu quantizerWu3 = quantizerWu;
                    Player.Listener listener = (Player.Listener) obj;
                    switch (b22) {
                        case 0:
                            listener.onIsPlayingChanged(((PlayerInfo) quantizerWu3.weights).isPlaying);
                            break;
                        case 1:
                            listener.onAudioSessionIdChanged(((PlayerInfo) quantizerWu3.weights).audioSessionId);
                            break;
                        case 2:
                            listener.onDeviceInfoChanged(((PlayerInfo) quantizerWu3.weights).deviceInfo);
                            break;
                        case 3:
                            PlayerInfo playerInfo3 = (PlayerInfo) quantizerWu3.weights;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 4:
                            listener.onAvailableCommandsChanged((Player.Commands) quantizerWu3.momentsG);
                            break;
                        case 5:
                            PlayerInfo playerInfo4 = (PlayerInfo) quantizerWu3.weights;
                            listener.onTimelineChanged(playerInfo4.timeline, playerInfo4.timelineChangeReason);
                            break;
                        case 6:
                            listener.onPlaylistMetadataChanged(((PlayerInfo) quantizerWu3.weights).playlistMetadata);
                            break;
                        case 7:
                            listener.onPlaybackStateChanged(((PlayerInfo) quantizerWu3.weights).playbackState);
                            break;
                        case 8:
                            listener.onPlayWhenReadyChanged(4, ((PlayerInfo) quantizerWu3.weights).playWhenReady);
                            break;
                        case 9:
                            listener.onPlaybackParametersChanged(((PlayerInfo) quantizerWu3.weights).playbackParameters);
                            break;
                        case 10:
                            listener.onRepeatModeChanged(((PlayerInfo) quantizerWu3.weights).repeatMode);
                            break;
                        case 11:
                            listener.onShuffleModeEnabledChanged(((PlayerInfo) quantizerWu3.weights).shuffleModeEnabled);
                            break;
                        default:
                            listener.onAudioAttributesChanged(((PlayerInfo) quantizerWu3.weights).audioAttributes);
                            break;
                    }
                }
            });
        }
        if (!((SessionCommands) quantizerWu2.momentsR).equals(sessionCommands)) {
            mediaController.getClass();
            UtilsKt.checkState(Looper.myLooper() == mediaController.applicationHandler.getLooper() ? r4 : z3);
            mediaController.listener.onAvailableSessionCommandsChanged();
        }
        if (!((ImmutableList) quantizerWu2.momentsB).equals(immutableList)) {
            mediaController.getClass();
            UtilsKt.checkState(Looper.myLooper() == mediaController.applicationHandler.getLooper() ? r4 : z3);
            MediaController.Listener listener = mediaController.listener;
            listener.getClass();
            MediaController.Listener.onSetCustomLayout();
            listener.onMediaButtonPreferencesChanged();
        }
        if (sessionError != null) {
            mediaController.getClass();
            if (Looper.myLooper() == mediaController.applicationHandler.getLooper()) {
                z3 = r4;
            }
            UtilsKt.checkState(z3);
            mediaController.listener.getClass();
        }
        listenerSet.flushEvents();
    }

    public final void updateStateMaskedControllerInfo(QuantizerWu quantizerWu, Integer num, Integer num2) {
        updateControllerInfo(false, this.legacyPlayerInfo, false, quantizerWu, num, num2);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekTo(int i, long j) {
        seekToInternal$1(i, j);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setMediaItem(MediaItem mediaItem, long j) {
        setMediaItems(ImmutableList.of((Object) mediaItem), 0, j);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToDefaultPosition(int i) {
        seekToInternal$1(i, 0L);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class LegacyPlayerInfo {
        public final MediaMetadataCompat mediaMetadataCompat;
        public final MediaControllerCompat$PlaybackInfo playbackInfoCompat;
        public final PlaybackStateCompat playbackStateCompat;
        public final List queue;
        public final CharSequence queueTitle;
        public final int repeatMode;
        public final Bundle sessionExtras;
        public final int shuffleMode;

        public LegacyPlayerInfo(MediaControllerCompat$PlaybackInfo mediaControllerCompat$PlaybackInfo, PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat, List list, CharSequence charSequence, int i, int i2, Bundle bundle) {
            this.playbackInfoCompat = mediaControllerCompat$PlaybackInfo;
            this.playbackStateCompat = playbackStateCompat;
            this.mediaMetadataCompat = mediaMetadataCompat;
            list.getClass();
            this.queue = list;
            this.queueTitle = charSequence;
            this.repeatMode = i;
            this.shuffleMode = i2;
            this.sessionExtras = bundle == null ? Bundle.EMPTY : bundle;
        }

        public LegacyPlayerInfo() {
            this.playbackInfoCompat = null;
            this.playbackStateCompat = null;
            this.mediaMetadataCompat = null;
            this.queue = Collections.EMPTY_LIST;
            this.queueTitle = null;
            this.repeatMode = 0;
            this.shuffleMode = 0;
            this.sessionExtras = Bundle.EMPTY;
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setDeviceMuted(boolean z) {
        setDeviceMuted(1, z);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setDeviceVolume(int i) {
        setDeviceVolume(i, 1);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void decreaseDeviceVolume() {
        decreaseDeviceVolume(1);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void increaseDeviceVolume() {
        increaseDeviceVolume(1);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void addMediaItems(List list) {
        addMediaItems(Integer.MAX_VALUE, list);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void setMediaItems(List list) {
        setMediaItems(list, 0, -9223372036854775807L);
    }
}
