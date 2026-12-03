package com.metrolist.music.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.metrolist.music.MainActivity;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.playback.DownloadUtil$getDownload$$inlined$map$1;
import com.valentinilk.shimmer.ShimmerModifierKt$shimmer$1$1;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import dev.chrisbanes.haze.HazeSourceNode;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class PlaylistWidgetManager {
    public final CoroutineScope applicationScope;
    public volatile Bitmap cachedAlbumArt;
    public volatile String cachedArtworkUri;
    public volatile Bitmap cachedRoundedAlbumArt;
    public volatile Bitmap cachedRoundedSource;
    public final List cardSlots;
    public final Context context;
    public final MusicDatabase database;
    public final ConcurrentHashMap fallbackArtworkCache;
    public volatile WidgetState lastWidgetState;
    public final ConcurrentHashMap roundedAppIconCache;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class CardSlot {
        public final int artworkId;
        public final int containerId;
        public final int playContainerId;
        public final int playIconId;
        public final int titleId;

        public CardSlot(int i, int i2, int i3, int i4, int i5) {
            this.containerId = i;
            this.artworkId = i2;
            this.playContainerId = i3;
            this.playIconId = i4;
            this.titleId = i5;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CardSlot)) {
                return false;
            }
            CardSlot cardSlot = (CardSlot) obj;
            return this.containerId == cardSlot.containerId && this.artworkId == cardSlot.artworkId && this.playContainerId == cardSlot.playContainerId && this.playIconId == cardSlot.playIconId && this.titleId == cardSlot.titleId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.titleId) + IntIntPair$$ExternalSyntheticOutline0.m(this.playIconId, IntIntPair$$ExternalSyntheticOutline0.m(this.playContainerId, IntIntPair$$ExternalSyntheticOutline0.m(this.artworkId, Integer.hashCode(this.containerId) * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sbM3m = IntIntPair$$ExternalSyntheticOutline0.m3m(this.containerId, "CardSlot(containerId=", ", artworkId=", this.artworkId, ", playContainerId=");
            sbM3m.append(this.playContainerId);
            sbM3m.append(", playIconId=");
            sbM3m.append(this.playIconId);
            sbM3m.append(", titleId=");
            return Fragment$5$$ExternalSyntheticOutline0.m(sbM3m, this.titleId, ")");
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class FallbackArtworkKey {
        public final int cornerRadius;
        public final int fallbackIconRes;
        public final String targetType;

        public FallbackArtworkKey(String str, int i, int i2) {
            this.targetType = str;
            this.fallbackIconRes = i;
            this.cornerRadius = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FallbackArtworkKey)) {
                return false;
            }
            FallbackArtworkKey fallbackArtworkKey = (FallbackArtworkKey) obj;
            return this.targetType.equals(fallbackArtworkKey.targetType) && this.fallbackIconRes == fallbackArtworkKey.fallbackIconRes && this.cornerRadius == fallbackArtworkKey.cornerRadius;
        }

        public final int hashCode() {
            return Integer.hashCode(this.cornerRadius) + IntIntPair$$ExternalSyntheticOutline0.m(this.fallbackIconRes, this.targetType.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FallbackArtworkKey(targetType=");
            sb.append(this.targetType);
            sb.append(", fallbackIconRes=");
            sb.append(this.fallbackIconRes);
            sb.append(", cornerRadius=");
            return Fragment$5$$ExternalSyntheticOutline0.m(sb, this.cornerRadius, ")");
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class PlaylistSnapshot {
        public final String browseId;
        public final String id;
        public final boolean isLocal;
        public final String name;
        public final String thumbnailUrl;

        public PlaylistSnapshot(String str, String str2, String str3, String str4, boolean z) {
            str.getClass();
            str3.getClass();
            this.id = str;
            this.browseId = str2;
            this.name = str3;
            this.thumbnailUrl = str4;
            this.isLocal = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlaylistSnapshot)) {
                return false;
            }
            PlaylistSnapshot playlistSnapshot = (PlaylistSnapshot) obj;
            return Intrinsics.areEqual(this.id, playlistSnapshot.id) && Intrinsics.areEqual(this.browseId, playlistSnapshot.browseId) && Intrinsics.areEqual(this.name, playlistSnapshot.name) && Intrinsics.areEqual(this.thumbnailUrl, playlistSnapshot.thumbnailUrl) && this.isLocal == playlistSnapshot.isLocal;
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.browseId;
            int iM = Fragment$5$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.name);
            String str2 = this.thumbnailUrl;
            return Boolean.hashCode(this.isLocal) + ((iM + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public final String toString() {
            StringBuilder sbM = IntIntPair$$ExternalSyntheticOutline0.m("PlaylistSnapshot(id=", this.id, ", browseId=", this.browseId, ", name=");
            IntIntPair$$ExternalSyntheticOutline0.m6m(sbM, this.name, ", thumbnailUrl=", this.thumbnailUrl, ", isLocal=");
            return IntIntPair$$ExternalSyntheticOutline0.m(sbM, this.isLocal, ")");
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class QuickPick {
        public final int fallbackIconRes;
        public final String key;
        public final String targetId;
        public final String targetType;
        public final String thumbnailUrl;
        public final String title;

        public QuickPick(int i, String str, String str2, String str3, String str4, String str5) {
            str3.getClass();
            str4.getClass();
            this.key = str;
            this.targetType = str2;
            this.targetId = str3;
            this.title = str4;
            this.thumbnailUrl = str5;
            this.fallbackIconRes = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof QuickPick)) {
                return false;
            }
            QuickPick quickPick = (QuickPick) obj;
            return this.key.equals(quickPick.key) && this.targetType.equals(quickPick.targetType) && Intrinsics.areEqual(this.targetId, quickPick.targetId) && Intrinsics.areEqual(this.title, quickPick.title) && Intrinsics.areEqual(this.thumbnailUrl, quickPick.thumbnailUrl) && this.fallbackIconRes == quickPick.fallbackIconRes;
        }

        public final int hashCode() {
            int iM = Fragment$5$$ExternalSyntheticOutline0.m(Fragment$5$$ExternalSyntheticOutline0.m(Fragment$5$$ExternalSyntheticOutline0.m(this.key.hashCode() * 31, 31, this.targetType), 31, this.targetId), 31, this.title);
            String str = this.thumbnailUrl;
            return Integer.hashCode(this.fallbackIconRes) + ((iM + (str == null ? 0 : str.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sbM = IntIntPair$$ExternalSyntheticOutline0.m("QuickPick(key=", this.key, ", targetType=", this.targetType, ", targetId=");
            IntIntPair$$ExternalSyntheticOutline0.m6m(sbM, this.targetId, ", title=", this.title, ", thumbnailUrl=");
            sbM.append(this.thumbnailUrl);
            sbM.append(", fallbackIconRes=");
            sbM.append(this.fallbackIconRes);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class QuickPickSnapshot {
        public final List downloadedSongs;
        public final List likedSongs;
        public final List playlists;
        public final List speedDial;
        public final List topSongs;

        public QuickPickSnapshot(List list, List list2, List list3, List list4, List list5) {
            list.getClass();
            list2.getClass();
            list3.getClass();
            list4.getClass();
            list5.getClass();
            this.speedDial = list;
            this.playlists = list2;
            this.likedSongs = list3;
            this.downloadedSongs = list4;
            this.topSongs = list5;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof QuickPickSnapshot)) {
                return false;
            }
            QuickPickSnapshot quickPickSnapshot = (QuickPickSnapshot) obj;
            return Intrinsics.areEqual(this.speedDial, quickPickSnapshot.speedDial) && Intrinsics.areEqual(this.playlists, quickPickSnapshot.playlists) && Intrinsics.areEqual(this.likedSongs, quickPickSnapshot.likedSongs) && Intrinsics.areEqual(this.downloadedSongs, quickPickSnapshot.downloadedSongs) && Intrinsics.areEqual(this.topSongs, quickPickSnapshot.topSongs);
        }

        public final int hashCode() {
            return this.topSongs.hashCode() + Fragment$5$$ExternalSyntheticOutline0.m(Fragment$5$$ExternalSyntheticOutline0.m(Fragment$5$$ExternalSyntheticOutline0.m(this.speedDial.hashCode() * 31, 31, this.playlists), 31, this.likedSongs), 31, this.downloadedSongs);
        }

        public final String toString() {
            return "QuickPickSnapshot(speedDial=" + this.speedDial + ", playlists=" + this.playlists + ", likedSongs=" + this.likedSongs + ", downloadedSongs=" + this.downloadedSongs + ", topSongs=" + this.topSongs + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class SongSnapshot {
        public final String id;
        public final String thumbnailUrl;

        public SongSnapshot(String str, String str2) {
            str.getClass();
            this.id = str;
            this.thumbnailUrl = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SongSnapshot)) {
                return false;
            }
            SongSnapshot songSnapshot = (SongSnapshot) obj;
            return Intrinsics.areEqual(this.id, songSnapshot.id) && Intrinsics.areEqual(this.thumbnailUrl, songSnapshot.thumbnailUrl);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.thumbnailUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            return Fragment$5$$ExternalSyntheticOutline0.m("SongSnapshot(id=", this.id, ", thumbnailUrl=", this.thumbnailUrl, ")");
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class SpeedDialSnapshot {
        public final String id;
        public final String thumbnailUrl;
        public final String title;
        public final String type;

        public SpeedDialSnapshot(String str, String str2, String str3, String str4) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            this.type = str;
            this.id = str2;
            this.title = str3;
            this.thumbnailUrl = str4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpeedDialSnapshot)) {
                return false;
            }
            SpeedDialSnapshot speedDialSnapshot = (SpeedDialSnapshot) obj;
            return Intrinsics.areEqual(this.type, speedDialSnapshot.type) && Intrinsics.areEqual(this.id, speedDialSnapshot.id) && Intrinsics.areEqual(this.title, speedDialSnapshot.title) && Intrinsics.areEqual(this.thumbnailUrl, speedDialSnapshot.thumbnailUrl);
        }

        public final int hashCode() {
            int iM = Fragment$5$$ExternalSyntheticOutline0.m(Fragment$5$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.id), 31, this.title);
            String str = this.thumbnailUrl;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            return IntIntPair$$ExternalSyntheticOutline0.m(IntIntPair$$ExternalSyntheticOutline0.m("SpeedDialSnapshot(type=", this.type, ", id=", this.id, ", title="), this.title, ", thumbnailUrl=", this.thumbnailUrl, ")");
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class WidgetState {
        public final String artist;
        public final String artworkUri;
        public final long currentPosition;
        public final long duration;
        public final boolean isLiked;
        public final boolean isPlaying;
        public final String title;

        public WidgetState(String str, String str2, String str3, boolean z, boolean z2, long j, long j2) {
            str.getClass();
            str2.getClass();
            this.title = str;
            this.artist = str2;
            this.artworkUri = str3;
            this.isPlaying = z;
            this.isLiked = z2;
            this.duration = j;
            this.currentPosition = j2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WidgetState)) {
                return false;
            }
            WidgetState widgetState = (WidgetState) obj;
            return Intrinsics.areEqual(this.title, widgetState.title) && Intrinsics.areEqual(this.artist, widgetState.artist) && Intrinsics.areEqual(this.artworkUri, widgetState.artworkUri) && this.isPlaying == widgetState.isPlaying && this.isLiked == widgetState.isLiked && this.duration == widgetState.duration && this.currentPosition == widgetState.currentPosition;
        }

        public final int hashCode() {
            int iM = Fragment$5$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.artist);
            String str = this.artworkUri;
            return Long.hashCode(this.currentPosition) + IntIntPair$$ExternalSyntheticOutline0.m(IntIntPair$$ExternalSyntheticOutline0.m(IntIntPair$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, this.isPlaying, 31), this.isLiked, 31), 31, this.duration);
        }

        public final String toString() {
            StringBuilder sbM = IntIntPair$$ExternalSyntheticOutline0.m("WidgetState(title=", this.title, ", artist=", this.artist, ", artworkUri=");
            sbM.append(this.artworkUri);
            sbM.append(", isPlaying=");
            sbM.append(this.isPlaying);
            sbM.append(", isLiked=");
            sbM.append(this.isLiked);
            sbM.append(", duration=");
            sbM.append(this.duration);
            sbM.append(", currentPosition=");
            sbM.append(this.currentPosition);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.widget.PlaylistWidgetManager$bindQuickPicks$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public int I$2;
        public int I$4;
        public RemoteViews L$0;
        public CardSlot L$10;
        public RemoteViews L$12;
        public Iterator L$7;
        public QuickPick L$9;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaylistWidgetManager.this.bindQuickPicks(null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.widget.PlaylistWidgetManager$createRemoteViews$1, reason: invalid class name and case insensitive filesystem */
    public final class C02201 extends ContinuationImpl {
        public RemoteViews L$5;
        public int label;
        public /* synthetic */ Object result;

        public C02201(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaylistWidgetManager.this.createRemoteViews(null, null, null, null, false, false, 0L, 0L, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.widget.PlaylistWidgetManager$getCachedAlbumArt$1, reason: invalid class name and case insensitive filesystem */
    public final class C02211 extends ContinuationImpl {
        public String L$0;
        public int label;
        public /* synthetic */ Object result;

        public C02211(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaylistWidgetManager.this.getCachedAlbumArt(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.widget.PlaylistWidgetManager$updateIdleWidget$1, reason: invalid class name and case insensitive filesystem */
    public final class C02221 extends ContinuationImpl {
        public int I$0;
        public Bundle L$0;
        public AppWidgetManager L$1;
        public WidgetState L$2;
        public Bitmap L$3;
        public int label;
        public /* synthetic */ Object result;

        public C02221(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaylistWidgetManager.this.updateIdleWidget(0, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.widget.PlaylistWidgetManager$updateWidgets$1, reason: invalid class name and case insensitive filesystem */
    public final class C02231 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public int I$3;
        public long J$0;
        public long J$1;
        public String L$0;
        public String L$1;
        public AppWidgetManager L$3;
        public int[] L$5;
        public Bitmap L$6;
        public List L$7;
        public int[] L$8;
        public boolean Z$0;
        public boolean Z$1;
        public int label;
        public /* synthetic */ Object result;

        public C02231(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaylistWidgetManager.this.updateWidgets(null, null, null, false, false, 0L, 0L, this);
        }
    }

    public PlaylistWidgetManager(Context context, MusicDatabase musicDatabase, CoroutineScope coroutineScope) {
        musicDatabase.getClass();
        coroutineScope.getClass();
        this.context = context;
        this.database = musicDatabase;
        this.applicationScope = coroutineScope;
        this.fallbackArtworkCache = new ConcurrentHashMap();
        this.roundedAppIconCache = new ConcurrentHashMap();
        String string = context.getString(R.string.not_playing);
        string.getClass();
        String string2 = context.getString(R.string.choose_something_below);
        string2.getClass();
        this.lastWidgetState = new WidgetState(string, string2, null, false, false, 0L, 0L);
        SafeFlow safeFlow = new SafeFlow((byte) 2, musicDatabase.delegate.getSpeedDialDao().getAll());
        FlowKt__LimitKt$take$$inlined$unsafeFlow$1 flowKt__LimitKt$take$$inlined$unsafeFlow$1 = new FlowKt__LimitKt$take$$inlined$unsafeFlow$1(musicDatabase.$$delegate_0.playlistsByCreateDateAsc(), (byte) 1);
        FlowKt__LimitKt$take$$inlined$unsafeFlow$1 flowKt__LimitKt$take$$inlined$unsafeFlow$12 = new FlowKt__LimitKt$take$$inlined$unsafeFlow$1(musicDatabase.$$delegate_0.likedSongsByCreateDateAsc(), (byte) 2);
        FlowKt__LimitKt$take$$inlined$unsafeFlow$1 flowKt__LimitKt$take$$inlined$unsafeFlow$13 = new FlowKt__LimitKt$take$$inlined$unsafeFlow$1(musicDatabase.$$delegate_0.downloadedSongsByCreateDateAsc(), (byte) 3);
        LocalDateTime localDateTimeOf = LocalDateTime.of(1970, 1, 1, 0, 0);
        localDateTimeOf.getClass();
        Continuation continuation = null;
        byte b = 8;
        AwaitKt.launch$default(coroutineScope, null, null, new HazeSourceNode.AnonymousClass1(new DownloadUtil$getDownload$$inlined$map$1(StateFlowKt.debounce(StateFlowKt.distinctUntilChanged(new DownloadUtil$getDownload$$inlined$map$1(new Flow[]{safeFlow, flowKt__LimitKt$take$$inlined$unsafeFlow$1, flowKt__LimitKt$take$$inlined$unsafeFlow$12, flowKt__LimitKt$take$$inlined$unsafeFlow$13, new FlowKt__LimitKt$take$$inlined$unsafeFlow$1(musicDatabase.$$delegate_0.mostPlayedSongs(localDateTimeOf, 50, 0, LocalDateTime.now()), (byte) 4)}, new PlaylistWidgetManager$observeQuickPickChanges$6(null), (byte) 11)), 500L), new PlaylistWidgetManager$observeQuickPickChanges$7(this, continuation, (byte) 0), b), continuation, b), 3);
        this.cardSlots = CollectionsKt__IterablesKt.listOf((Object[]) new CardSlot[]{new CardSlot(R.id.widget_playlist_card_1, R.id.widget_playlist_card_1_art, R.id.widget_playlist_card_1_play_container, R.id.widget_playlist_card_1_play, R.id.widget_playlist_card_1_title), new CardSlot(R.id.widget_playlist_card_2, R.id.widget_playlist_card_2_art, R.id.widget_playlist_card_2_play_container, R.id.widget_playlist_card_2_play, R.id.widget_playlist_card_2_title), new CardSlot(R.id.widget_playlist_card_3, R.id.widget_playlist_card_3_art, R.id.widget_playlist_card_3_play_container, R.id.widget_playlist_card_3_play, R.id.widget_playlist_card_3_title), new CardSlot(R.id.widget_playlist_card_4, R.id.widget_playlist_card_4_art, R.id.widget_playlist_card_4_play_container, R.id.widget_playlist_card_4_play, R.id.widget_playlist_card_4_title), new CardSlot(R.id.widget_playlist_card_5, R.id.widget_playlist_card_5_art, R.id.widget_playlist_card_5_play_container, R.id.widget_playlist_card_5_play, R.id.widget_playlist_card_5_title), new CardSlot(R.id.widget_playlist_card_6, R.id.widget_playlist_card_6_art, R.id.widget_playlist_card_6_play_container, R.id.widget_playlist_card_6_play, R.id.widget_playlist_card_6_title), new CardSlot(R.id.widget_playlist_card_7, R.id.widget_playlist_card_7_art, R.id.widget_playlist_card_7_play_container, R.id.widget_playlist_card_7_play, R.id.widget_playlist_card_7_title), new CardSlot(R.id.widget_playlist_card_8, R.id.widget_playlist_card_8_art, R.id.widget_playlist_card_8_play_container, R.id.widget_playlist_card_8_play, R.id.widget_playlist_card_8_title)});
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap, float f) {
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin);
        bitmapCreateBitmap.getClass();
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap2.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        float f2 = iMin;
        canvas.drawRoundRect(new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f2, f2), f, f, paint);
        if (!bitmapCreateBitmap.equals(bitmap)) {
            bitmapCreateBitmap.recycle();
        }
        return bitmapCreateBitmap2;
    }

    public static QuickPick toQuickPick(Playlist playlist) {
        PlaylistEntity playlistEntity = playlist.playlist;
        String str = playlistEntity.browseId;
        boolean z = (str == null || playlistEntity.isLocal) ? false : true;
        String strM = z ? Fragment$5$$ExternalSyntheticOutline0.m("online:", str) : Fragment$5$$ExternalSyntheticOutline0.m("local:", playlistEntity.id);
        String str2 = z ? "online" : "local";
        if (str == null) {
            str = playlistEntity.id;
        }
        return new QuickPick(R.drawable.playlist_play, strM, str2, str, playlistEntity.name, (String) CollectionsKt.firstOrNull(playlist.getThumbnails()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:89:0x020b, B:82:0x01f1], limit reached: 117 */
    /* JADX WARN: Path cross not found for [B:92:0x021c, B:80:0x01ec], limit reached: 117 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0251  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v7, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0177 -> B:70:0x017e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bindQuickPicks(RemoteViews remoteViews, Bundle bundle, List list, ContinuationImpl continuationImpl) throws Throwable {
        AnonymousClass1 anonymousClass1;
        List list2;
        int i;
        Iterator it;
        int i2;
        int i3;
        RemoteViews remoteViews2;
        Drawable drawable;
        Bitmap bitmap;
        int iRgb;
        Drawable drawableMutate;
        PlaylistWidgetManager playlistWidgetManager = this;
        RemoteViews remoteViews3 = remoteViews;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = playlistWidgetManager.new AnonymousClass1(continuationImpl);
            }
        }
        Object obj = anonymousClass1.result;
        int i5 = anonymousClass1.label;
        List list3 = playlistWidgetManager.cardSlots;
        Context context = playlistWidgetManager.context;
        int i6 = 1;
        ?? r10 = 0;
        Drawable drawable2 = null;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            int i7 = bundle.getInt("appWidgetMinWidth");
            int i8 = i7 < 210 ? 0 : (bundle.getInt("appWidgetMinHeight") >= 330 && i7 >= 360) ? 8 : 4;
            int iMin = Math.min(list.size(), Math.min(i8, 8));
            if (iMin >= 8) {
                list2 = list;
                iMin = 8;
            } else if (iMin >= 4) {
                list2 = list;
                iMin = 4;
            } else {
                list2 = list;
            }
            List listTake = CollectionsKt.take(list2, iMin);
            Set set = CollectionsKt.toSet(UuidKt.until(0, iMin));
            Set of = iMin != 1 ? iMin != 2 ? iMin != 3 ? EmptySet.INSTANCE : CharsKt.setOf(3) : ArraysKt.toSet(new Integer[]{2, 3}) : ArraysKt.toSet(new Integer[]{1, 2, 3});
            remoteViews3.setViewVisibility(R.id.widget_playlist_quick_picks_section, iMin > 0 ? 0 : 8);
            remoteViews3.setViewVisibility(R.id.widget_playlist_row_2, iMin > 4 ? 0 : 8);
            int i9 = 0;
            for (Object obj2 : list3) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt__IterablesKt.throwIndexOverflow();
                    throw null;
                }
                remoteViews3.setViewVisibility(((CardSlot) obj2).containerId, set.contains(new Integer(i9)) ? 0 : of.contains(new Integer(i9)) ? 4 : 8);
                i9 = i10;
            }
            i = i8;
            it = listTake.iterator();
            i2 = 0;
            i3 = iMin;
            if (!it.hasNext()) {
            }
        } else {
            if (i5 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i11 = anonymousClass1.I$4;
            int i12 = anonymousClass1.I$2;
            i3 = anonymousClass1.I$1;
            i = anonymousClass1.I$0;
            RemoteViews remoteViews4 = anonymousClass1.L$12;
            CardSlot cardSlot = anonymousClass1.L$10;
            QuickPick quickPick = anonymousClass1.L$9;
            it = anonymousClass1.L$7;
            RemoteViews remoteViews5 = anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap2 = (Bitmap) obj;
            if (bitmap2 == null) {
                Bitmap bitmapCreateBitmap = getRoundedCornerBitmap(bitmap2, 30.0f);
                Drawable drawable3 = drawable2;
                remoteViews4.setImageViewBitmap(i11, bitmapCreateBitmap);
                int i13 = cardSlot.containerId;
                Intent intent = new Intent(context, (Class<?>) MainActivity.class);
                intent.setAction("com.metrolist.music.action.OPEN_WIDGET_TARGET");
                String str = quickPick.targetType;
                String str2 = quickPick.key;
                String str3 = quickPick.targetId;
                intent.putExtra("widget_target_type", str);
                intent.putExtra("widget_target_id", str3);
                PendingIntent activity = PendingIntent.getActivity(context, str2.hashCode(), intent, 201326592);
                activity.getClass();
                remoteViews5.setOnClickPendingIntent(i13, activity);
                int i14 = cardSlot.playContainerId;
                Intent intent2 = new Intent(context, (Class<?>) PlaylistWidgetReceiver.class);
                intent2.setAction("com.metrolist.music.widget.playlists.PLAY_TARGET");
                intent2.putExtra("playlist_widget_target_type", quickPick.targetType);
                intent2.putExtra("playlist_widget_target_id", str3);
                intent2.putExtra("playlist_widget_target_title", quickPick.title);
                PendingIntent broadcast = PendingIntent.getBroadcast(context, str2.hashCode() ^ 13602, intent2, 201326592);
                broadcast.getClass();
                remoteViews5.setOnClickPendingIntent(i14, broadcast);
                playlistWidgetManager = this;
                i2 = i12;
                remoteViews3 = remoteViews5;
                r10 = drawable3;
                i6 = 1;
                if (!it.hasNext()) {
                    Object next = it.next();
                    int i15 = i2 + 1;
                    if (i2 < 0) {
                        Throwable th = r10;
                        CollectionsKt__IterablesKt.throwIndexOverflow();
                        throw th;
                    }
                    quickPick = (QuickPick) next;
                    cardSlot = (CardSlot) list3.get(i2);
                    remoteViews3.setTextViewText(cardSlot.titleId, quickPick.title);
                    remoteViews3.setImageViewResource(cardSlot.playIconId, R.drawable.ic_widget_play_low);
                    int i16 = cardSlot.artworkId;
                    String str4 = quickPick.thumbnailUrl;
                    if (str4 != null) {
                        anonymousClass1.L$0 = remoteViews3;
                        anonymousClass1.L$7 = it;
                        anonymousClass1.L$9 = quickPick;
                        anonymousClass1.L$10 = cardSlot;
                        anonymousClass1.L$12 = remoteViews3;
                        anonymousClass1.I$0 = i;
                        anonymousClass1.I$1 = i3;
                        anonymousClass1.I$2 = i15;
                        anonymousClass1.I$4 = i16;
                        anonymousClass1.label = i6;
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        RemoteViews remoteViews6 = remoteViews3;
                        Object objWithContext = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new PlaylistWidgetManager$loadBitmap$2(playlistWidgetManager, str4, 180, r10), anonymousClass1);
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objWithContext == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        obj = objWithContext;
                        i11 = i16;
                        i12 = i15;
                        remoteViews5 = remoteViews6;
                        remoteViews4 = remoteViews5;
                        drawable2 = r10;
                        Bitmap bitmap22 = (Bitmap) obj;
                        if (bitmap22 == null) {
                            i15 = i12;
                            remoteViews2 = remoteViews5;
                            i16 = i11;
                            remoteViews3 = remoteViews4;
                            drawable = drawable2;
                            String str5 = quickPick.targetType;
                            int i17 = quickPick.fallbackIconRes;
                            drawable3 = drawable;
                            FallbackArtworkKey fallbackArtworkKey = new FallbackArtworkKey(str5, i17, 30);
                            ConcurrentHashMap concurrentHashMap = playlistWidgetManager.fallbackArtworkCache;
                            bitmap = (Bitmap) concurrentHashMap.get(fallbackArtworkKey);
                            if (bitmap == null) {
                                bitmapCreateBitmap = bitmap;
                                remoteViews4 = remoteViews3;
                                i11 = i16;
                                i12 = i15;
                                remoteViews5 = remoteViews2;
                                anonymousClass1 = anonymousClass1;
                                i3 = i3;
                            } else {
                                bitmapCreateBitmap = Bitmap.createBitmap(300, 300, Bitmap.Config.ARGB_8888);
                                bitmapCreateBitmap.getClass();
                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                RemoteViews remoteViews7 = remoteViews3;
                                Paint paint = new Paint();
                                int i18 = i16;
                                paint.setAntiAlias(true);
                                String str6 = quickPick.targetType;
                                int i19 = i15;
                                int iHashCode = str6.hashCode();
                                AnonymousClass1 anonymousClass12 = anonymousClass1;
                                int i20 = i3;
                                if (iHashCode == 115029) {
                                    iRgb = !str6.equals("top") ? Color.rgb(66, 72, 86) : Color.rgb(122, 86, 178);
                                    paint.setColor(iRgb);
                                    canvas.drawRoundRect(new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 300.0f, 300.0f), 30.0f, 30.0f, paint);
                                    Drawable drawable4 = context.getDrawable(i17);
                                    drawableMutate = drawable4 != null ? drawable4.mutate() : drawable3;
                                    if (drawableMutate != null) {
                                        drawableMutate.setTint(-1);
                                    }
                                    if (drawableMutate != null) {
                                        drawableMutate.setBounds(86, 86, 214, 214);
                                    }
                                    if (drawableMutate != null) {
                                        drawableMutate.draw(canvas);
                                    }
                                    concurrentHashMap.put(fallbackArtworkKey, bitmapCreateBitmap);
                                    remoteViews4 = remoteViews7;
                                    i11 = i18;
                                    i12 = i19;
                                    remoteViews5 = remoteViews2;
                                    anonymousClass1 = anonymousClass12;
                                    i3 = i20;
                                } else if (iHashCode == 102974381) {
                                    if (str6.equals("liked")) {
                                        iRgb = Color.rgb(198, 40, 86);
                                    }
                                    paint.setColor(iRgb);
                                    canvas.drawRoundRect(new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 300.0f, 300.0f), 30.0f, 30.0f, paint);
                                    Drawable drawable42 = context.getDrawable(i17);
                                    if (drawable42 != null) {
                                    }
                                    if (drawableMutate != null) {
                                    }
                                    if (drawableMutate != null) {
                                    }
                                    if (drawableMutate != null) {
                                    }
                                    concurrentHashMap.put(fallbackArtworkKey, bitmapCreateBitmap);
                                    remoteViews4 = remoteViews7;
                                    i11 = i18;
                                    i12 = i19;
                                    remoteViews5 = remoteViews2;
                                    anonymousClass1 = anonymousClass12;
                                    i3 = i20;
                                } else {
                                    if (iHashCode == 2039141159 && str6.equals("downloaded")) {
                                        iRgb = Color.rgb(38, 128, 118);
                                    }
                                    paint.setColor(iRgb);
                                    canvas.drawRoundRect(new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 300.0f, 300.0f), 30.0f, 30.0f, paint);
                                    Drawable drawable422 = context.getDrawable(i17);
                                    if (drawable422 != null) {
                                    }
                                    if (drawableMutate != null) {
                                    }
                                    if (drawableMutate != null) {
                                    }
                                    if (drawableMutate != null) {
                                    }
                                    concurrentHashMap.put(fallbackArtworkKey, bitmapCreateBitmap);
                                    remoteViews4 = remoteViews7;
                                    i11 = i18;
                                    i12 = i19;
                                    remoteViews5 = remoteViews2;
                                    anonymousClass1 = anonymousClass12;
                                    i3 = i20;
                                }
                            }
                            remoteViews4.setImageViewBitmap(i11, bitmapCreateBitmap);
                            int i132 = cardSlot.containerId;
                            Intent intent3 = new Intent(context, (Class<?>) MainActivity.class);
                            intent3.setAction("com.metrolist.music.action.OPEN_WIDGET_TARGET");
                            String str7 = quickPick.targetType;
                            String str22 = quickPick.key;
                            String str32 = quickPick.targetId;
                            intent3.putExtra("widget_target_type", str7);
                            intent3.putExtra("widget_target_id", str32);
                            PendingIntent activity2 = PendingIntent.getActivity(context, str22.hashCode(), intent3, 201326592);
                            activity2.getClass();
                            remoteViews5.setOnClickPendingIntent(i132, activity2);
                            int i142 = cardSlot.playContainerId;
                            Intent intent22 = new Intent(context, (Class<?>) PlaylistWidgetReceiver.class);
                            intent22.setAction("com.metrolist.music.widget.playlists.PLAY_TARGET");
                            intent22.putExtra("playlist_widget_target_type", quickPick.targetType);
                            intent22.putExtra("playlist_widget_target_id", str32);
                            intent22.putExtra("playlist_widget_target_title", quickPick.title);
                            PendingIntent broadcast2 = PendingIntent.getBroadcast(context, str22.hashCode() ^ 13602, intent22, 201326592);
                            broadcast2.getClass();
                            remoteViews5.setOnClickPendingIntent(i142, broadcast2);
                            playlistWidgetManager = this;
                            i2 = i12;
                            remoteViews3 = remoteViews5;
                            r10 = drawable3;
                            i6 = 1;
                            if (!it.hasNext()) {
                                return Unit.INSTANCE;
                            }
                        }
                    } else {
                        remoteViews2 = remoteViews3;
                        drawable = r10;
                        String str52 = quickPick.targetType;
                        int i172 = quickPick.fallbackIconRes;
                        drawable3 = drawable;
                        FallbackArtworkKey fallbackArtworkKey2 = new FallbackArtworkKey(str52, i172, 30);
                        ConcurrentHashMap concurrentHashMap2 = playlistWidgetManager.fallbackArtworkCache;
                        bitmap = (Bitmap) concurrentHashMap2.get(fallbackArtworkKey2);
                        if (bitmap == null) {
                        }
                        remoteViews4.setImageViewBitmap(i11, bitmapCreateBitmap);
                        int i1322 = cardSlot.containerId;
                        Intent intent32 = new Intent(context, (Class<?>) MainActivity.class);
                        intent32.setAction("com.metrolist.music.action.OPEN_WIDGET_TARGET");
                        String str72 = quickPick.targetType;
                        String str222 = quickPick.key;
                        String str322 = quickPick.targetId;
                        intent32.putExtra("widget_target_type", str72);
                        intent32.putExtra("widget_target_id", str322);
                        PendingIntent activity22 = PendingIntent.getActivity(context, str222.hashCode(), intent32, 201326592);
                        activity22.getClass();
                        remoteViews5.setOnClickPendingIntent(i1322, activity22);
                        int i1422 = cardSlot.playContainerId;
                        Intent intent222 = new Intent(context, (Class<?>) PlaylistWidgetReceiver.class);
                        intent222.setAction("com.metrolist.music.widget.playlists.PLAY_TARGET");
                        intent222.putExtra("playlist_widget_target_type", quickPick.targetType);
                        intent222.putExtra("playlist_widget_target_id", str322);
                        intent222.putExtra("playlist_widget_target_title", quickPick.title);
                        PendingIntent broadcast22 = PendingIntent.getBroadcast(context, str222.hashCode() ^ 13602, intent222, 201326592);
                        broadcast22.getClass();
                        remoteViews5.setOnClickPendingIntent(i1422, broadcast22);
                        playlistWidgetManager = this;
                        i2 = i12;
                        remoteViews3 = remoteViews5;
                        r10 = drawable3;
                        i6 = 1;
                        if (!it.hasNext()) {
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createRemoteViews(Bundle bundle, String str, String str2, Bitmap bitmap, boolean z, boolean z2, long j, long j2, List list, ContinuationImpl continuationImpl) throws PackageManager.NameNotFoundException {
        C02201 c02201;
        if (continuationImpl instanceof C02201) {
            c02201 = (C02201) continuationImpl;
            int i = c02201.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02201.label = i - Integer.MIN_VALUE;
            } else {
                c02201 = new C02201(continuationImpl);
            }
        }
        Object obj = c02201.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = c02201.label;
        if (i2 != 0) {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            RemoteViews remoteViews = c02201.L$5;
            ResultKt.throwOnFailure(obj);
            return remoteViews;
        }
        ResultKt.throwOnFailure(obj);
        RemoteViews remoteViews2 = new RemoteViews(this.context.getPackageName(), R.layout.widget_playlist);
        remoteViews2.setTextViewText(R.id.widget_playlist_song_title, str);
        remoteViews2.setTextViewText(R.id.widget_playlist_artist_name, str2);
        if (bitmap != null) {
            Bitmap roundedCornerBitmap = this.cachedRoundedAlbumArt;
            if (roundedCornerBitmap == null || this.cachedRoundedSource != bitmap) {
                roundedCornerBitmap = getRoundedCornerBitmap(bitmap, 36.0f);
                this.cachedRoundedSource = bitmap;
                this.cachedRoundedAlbumArt = roundedCornerBitmap;
            }
            remoteViews2.setImageViewBitmap(R.id.widget_playlist_album_art, roundedCornerBitmap);
        } else {
            Context context = this.context;
            ConcurrentHashMap concurrentHashMap = this.roundedAppIconCache;
            Bitmap roundedCornerBitmap2 = (Bitmap) concurrentHashMap.get(36);
            if (roundedCornerBitmap2 == null) {
                Drawable applicationIcon = context.getPackageManager().getApplicationIcon(context.getPackageName());
                applicationIcon.getClass();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(300, 300, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                applicationIcon.setBounds(0, 0, 300, 300);
                applicationIcon.draw(canvas);
                roundedCornerBitmap2 = getRoundedCornerBitmap(bitmapCreateBitmap, 36.0f);
                concurrentHashMap.put(36, roundedCornerBitmap2);
            }
            remoteViews2.setImageViewBitmap(R.id.widget_playlist_album_art, roundedCornerBitmap2);
        }
        remoteViews2.setImageViewResource(R.id.widget_playlist_play_pause, z ? R.drawable.ic_widget_pause : R.drawable.ic_widget_play);
        remoteViews2.setImageViewResource(R.id.widget_playlist_like_button, z2 ? R.drawable.ic_widget_heart_nav : R.drawable.ic_widget_heart_outline_nav);
        remoteViews2.setInt(R.id.widget_playlist_progress_fill, "setImageLevel", j > 0 ? UuidKt.coerceIn((int) ((j2 / j) * 10000.0d), 0, 10000) : 0);
        Context context2 = this.context;
        PendingIntent activity = PendingIntent.getActivity(context2, CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION, new Intent(context2, (Class<?>) MainActivity.class), 201326592);
        activity.getClass();
        remoteViews2.setOnClickPendingIntent(R.id.widget_playlist_album_art, activity);
        remoteViews2.setOnClickPendingIntent(R.id.widget_playlist_prev_container, getMusicWidgetIntent(501, "com.metrolist.music.widget.PREVIOUS"));
        remoteViews2.setOnClickPendingIntent(R.id.widget_playlist_play_pause_container, getMusicWidgetIntent(502, "com.metrolist.music.widget.PLAY_PAUSE"));
        remoteViews2.setOnClickPendingIntent(R.id.widget_playlist_next_container, getMusicWidgetIntent(503, "com.metrolist.music.widget.NEXT"));
        remoteViews2.setOnClickPendingIntent(R.id.widget_playlist_like_button, getMusicWidgetIntent(504, "com.metrolist.music.widget.LIKE"));
        c02201.L$5 = remoteViews2;
        c02201.label = 1;
        return bindQuickPicks(remoteViews2, bundle, list, c02201) == obj2 ? obj2 : remoteViews2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getCachedAlbumArt(String str, ContinuationImpl continuationImpl) throws Throwable {
        C02211 c02211;
        if (continuationImpl instanceof C02211) {
            c02211 = (C02211) continuationImpl;
            int i = c02211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02211.label = i - Integer.MIN_VALUE;
            } else {
                c02211 = new C02211(continuationImpl);
            }
        }
        Object objWithContext = c02211.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = c02211.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (str == null) {
                this.cachedArtworkUri = null;
                this.cachedAlbumArt = null;
                this.cachedRoundedAlbumArt = null;
                this.cachedRoundedSource = null;
                return null;
            }
            if (!str.equals(this.cachedArtworkUri)) {
                c02211.L$0 = str;
                c02211.label = 1;
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                objWithContext = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new PlaylistWidgetManager$loadBitmap$2(this, str, 240, null), c02211);
                if (objWithContext == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return this.cachedAlbumArt;
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = c02211.L$0;
        ResultKt.throwOnFailure(objWithContext);
        Bitmap bitmap = (Bitmap) objWithContext;
        this.cachedAlbumArt = bitmap;
        this.cachedRoundedAlbumArt = null;
        this.cachedRoundedSource = null;
        this.cachedArtworkUri = bitmap != null ? str : null;
        return this.cachedAlbumArt;
    }

    public final PendingIntent getMusicWidgetIntent(int i, String str) {
        Context context = this.context;
        Intent intent = new Intent(context, (Class<?>) MusicWidgetReceiver.class);
        intent.setAction(str);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i, intent, 201326592);
        broadcast.getClass();
        return broadcast;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateIdleWidget(int i, Bundle bundle, ContinuationImpl continuationImpl) throws Throwable {
        C02221 c02221;
        AppWidgetManager appWidgetManager;
        Bundle bundle2;
        WidgetState widgetState;
        int i2;
        Bitmap bitmap;
        int i3;
        AppWidgetManager appWidgetManager2;
        if (continuationImpl instanceof C02221) {
            c02221 = (C02221) continuationImpl;
            int i4 = c02221.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c02221.label = i4 - Integer.MIN_VALUE;
            } else {
                c02221 = new C02221(continuationImpl);
            }
        }
        C02221 c022212 = c02221;
        Object objCreateRemoteViews = c022212.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = c022212.label;
        Continuation continuation = null;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objCreateRemoteViews);
            appWidgetManager = AppWidgetManager.getInstance(this.context);
            WidgetState widgetState2 = this.lastWidgetState;
            String str = widgetState2.artworkUri;
            bundle2 = bundle;
            c022212.L$0 = bundle2;
            c022212.L$1 = appWidgetManager;
            c022212.L$2 = widgetState2;
            c022212.I$0 = i;
            c022212.label = 1;
            Object cachedAlbumArt = getCachedAlbumArt(str, c022212);
            if (cachedAlbumArt != obj) {
                widgetState = widgetState2;
                objCreateRemoteViews = cachedAlbumArt;
                i2 = i;
            }
            return obj;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = c022212.I$0;
                appWidgetManager2 = c022212.L$1;
                ResultKt.throwOnFailure(objCreateRemoteViews);
                appWidgetManager2.updateAppWidget(i3, (RemoteViews) objCreateRemoteViews);
                return Unit.INSTANCE;
            }
            i2 = c022212.I$0;
            bitmap = c022212.L$3;
            widgetState = c022212.L$2;
            appWidgetManager = c022212.L$1;
            bundle2 = c022212.L$0;
            ResultKt.throwOnFailure(objCreateRemoteViews);
            int i6 = i2;
            AppWidgetManager appWidgetManager3 = appWidgetManager;
            List list = (List) objCreateRemoteViews;
            String str2 = widgetState.title;
            String str3 = widgetState.artist;
            boolean z = widgetState.isPlaying;
            boolean z2 = widgetState.isLiked;
            long j = widgetState.duration;
            long j2 = widgetState.currentPosition;
            c022212.L$0 = null;
            c022212.L$1 = appWidgetManager3;
            c022212.L$2 = null;
            c022212.L$3 = null;
            c022212.I$0 = i6;
            c022212.label = 3;
            objCreateRemoteViews = createRemoteViews(bundle2, str2, str3, bitmap, z, z2, j, j2, list, c022212);
            if (objCreateRemoteViews != obj) {
                i3 = i6;
                appWidgetManager2 = appWidgetManager3;
                appWidgetManager2.updateAppWidget(i3, (RemoteViews) objCreateRemoteViews);
                return Unit.INSTANCE;
            }
            return obj;
        }
        i2 = c022212.I$0;
        widgetState = c022212.L$2;
        appWidgetManager = c022212.L$1;
        bundle2 = c022212.L$0;
        ResultKt.throwOnFailure(objCreateRemoteViews);
        Bitmap bitmap2 = (Bitmap) objCreateRemoteViews;
        c022212.L$0 = bundle2;
        c022212.L$1 = appWidgetManager;
        c022212.L$2 = widgetState;
        c022212.L$3 = bitmap2;
        c022212.I$0 = i2;
        c022212.label = 2;
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        Object objWithContext = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new PlaylistWidgetManager$buildQuickPicks$2(this, continuation, (byte) 0), c022212);
        if (objWithContext != obj) {
            bitmap = bitmap2;
            objCreateRemoteViews = objWithContext;
            int i62 = i2;
            AppWidgetManager appWidgetManager32 = appWidgetManager;
            List list2 = (List) objCreateRemoteViews;
            String str22 = widgetState.title;
            String str32 = widgetState.artist;
            boolean z3 = widgetState.isPlaying;
            boolean z22 = widgetState.isLiked;
            long j3 = widgetState.duration;
            long j22 = widgetState.currentPosition;
            c022212.L$0 = null;
            c022212.L$1 = appWidgetManager32;
            c022212.L$2 = null;
            c022212.L$3 = null;
            c022212.I$0 = i62;
            c022212.label = 3;
            objCreateRemoteViews = createRemoteViews(bundle2, str22, str32, bitmap, z3, z22, j3, j22, list2, c022212);
            if (objCreateRemoteViews != obj) {
            }
        }
        return obj;
    }

    public final Object updateIdleWidgets(ShimmerModifierKt$shimmer$1$1 shimmerModifierKt$shimmer$1$1) throws Throwable {
        Context context = this.context;
        String string = context.getString(R.string.not_playing);
        string.getClass();
        String string2 = context.getString(R.string.choose_something_below);
        string2.getClass();
        Object objUpdateWidgets = updateWidgets(string, string2, null, false, false, 0L, 0L, shimmerModifierKt$shimmer$1$1);
        return objUpdateWidgets == CoroutineSingletons.COROUTINE_SUSPENDED ? objUpdateWidgets : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x01d3 -> B:36:0x01e6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateWidgets(String str, String str2, String str3, boolean z, boolean z2, long j, long j2, ContinuationImpl continuationImpl) throws Throwable {
        C02231 c02231;
        Continuation continuation;
        int[] appWidgetIds;
        String str4;
        String str5;
        boolean z3;
        boolean z4;
        long j3;
        long j4;
        AppWidgetManager appWidgetManager;
        Object obj;
        Object objWithContext;
        Bitmap bitmap;
        String str6;
        String str7;
        int[] iArr;
        long j5;
        Unit unit;
        String str8;
        String str9;
        AppWidgetManager appWidgetManager2;
        C02231 c022312;
        int length;
        long j6;
        List list;
        int i;
        boolean z5;
        boolean z6;
        long j7;
        Unit unit2 = Unit.INSTANCE;
        if (continuationImpl instanceof C02231) {
            c02231 = (C02231) continuationImpl;
            int i2 = c02231.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02231.label = i2 - Integer.MIN_VALUE;
            } else {
                c02231 = new C02231(continuationImpl);
            }
        }
        Object obj2 = c02231.result;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = c02231.label;
        if (i3 == 0) {
            continuation = null;
            ResultKt.throwOnFailure(obj2);
            this.lastWidgetState = new WidgetState(str, str2, str3, z, z2, j, j2);
            AppWidgetManager appWidgetManager3 = AppWidgetManager.getInstance(this.context);
            appWidgetIds = appWidgetManager3.getAppWidgetIds(new ComponentName(this.context, (Class<?>) PlaylistWidgetReceiver.class));
            appWidgetIds.getClass();
            if (appWidgetIds.length == 0) {
                return unit2;
            }
            str4 = str;
            c02231.L$0 = str4;
            str5 = str2;
            c02231.L$1 = str5;
            c02231.L$3 = appWidgetManager3;
            c02231.L$5 = appWidgetIds;
            z3 = z;
            c02231.Z$0 = z3;
            z4 = z2;
            c02231.Z$1 = z4;
            j3 = j;
            c02231.J$0 = j3;
            j4 = j2;
            c02231.J$1 = j4;
            c02231.label = 1;
            Object cachedAlbumArt = getCachedAlbumArt(str3, c02231);
            if (cachedAlbumArt != obj3) {
                appWidgetManager = appWidgetManager3;
                obj = cachedAlbumArt;
            }
            return obj3;
        }
        if (i3 == 1) {
            continuation = null;
            long j8 = c02231.J$1;
            long j9 = c02231.J$0;
            boolean z7 = c02231.Z$1;
            boolean z8 = c02231.Z$0;
            int[] iArr2 = c02231.L$5;
            AppWidgetManager appWidgetManager4 = c02231.L$3;
            String str10 = c02231.L$1;
            String str11 = c02231.L$0;
            ResultKt.throwOnFailure(obj2);
            j4 = j8;
            str5 = str10;
            str4 = str11;
            appWidgetManager = appWidgetManager4;
            z4 = z7;
            z3 = z8;
            appWidgetIds = iArr2;
            obj = obj2;
            j3 = j9;
        } else if (i3 == 2) {
            j5 = c02231.J$1;
            long j10 = c02231.J$0;
            boolean z9 = c02231.Z$1;
            boolean z10 = c02231.Z$0;
            Bitmap bitmap2 = c02231.L$6;
            int[] iArr3 = c02231.L$5;
            AppWidgetManager appWidgetManager5 = c02231.L$3;
            String str12 = c02231.L$1;
            String str13 = c02231.L$0;
            ResultKt.throwOnFailure(obj2);
            bitmap = bitmap2;
            z4 = z9;
            objWithContext = obj2;
            str6 = str13;
            str7 = str12;
            appWidgetManager = appWidgetManager5;
            z3 = z10;
            iArr = iArr3;
            j3 = j10;
            iArr.getClass();
            String str14 = str6;
            unit = unit2;
            str8 = str14;
            str9 = str7;
            appWidgetManager2 = appWidgetManager;
            c022312 = c02231;
            length = iArr.length;
            j6 = j3;
            list = (List) objWithContext;
            i = 0;
            long j11 = j5;
            z5 = z3;
            z6 = z4;
            j7 = j11;
            int[] iArr4 = iArr;
            long j12 = j6;
            if (i >= length) {
            }
        } else {
            if (i3 != 3) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = c02231.I$3;
            int i5 = c02231.I$1;
            int i6 = c02231.I$0;
            long j13 = c02231.J$1;
            long j14 = c02231.J$0;
            boolean z11 = c02231.Z$1;
            boolean z12 = c02231.Z$0;
            iArr = c02231.L$8;
            List list2 = c02231.L$7;
            Bitmap bitmap3 = c02231.L$6;
            AppWidgetManager appWidgetManager6 = c02231.L$3;
            String str15 = c02231.L$1;
            String str16 = c02231.L$0;
            ResultKt.throwOnFailure(obj2);
            List list3 = list2;
            z6 = z11;
            String str17 = str16;
            Object obj4 = obj3;
            Object objCreateRemoteViews = obj2;
            C02231 c022313 = c02231;
            int i7 = i4;
            length = i5;
            unit = unit2;
            bitmap = bitmap3;
            AppWidgetManager appWidgetManager7 = appWidgetManager6;
            String str18 = str15;
            appWidgetManager7.updateAppWidget(i7, (RemoteViews) objCreateRemoteViews);
            i = i6 + 1;
            obj3 = obj4;
            str9 = str18;
            z5 = z12;
            appWidgetManager2 = appWidgetManager7;
            str8 = str17;
            j6 = j14;
            list = list3;
            j7 = j13;
            c022312 = c022313;
            int[] iArr42 = iArr;
            long j122 = j6;
            if (i >= length) {
                Object obj5 = obj3;
                i7 = iArr42[i];
                Bundle appWidgetOptions = appWidgetManager2.getAppWidgetOptions(i7);
                appWidgetOptions.getClass();
                c022312.L$0 = str8;
                c022312.L$1 = str9;
                c022312.L$3 = appWidgetManager2;
                c022312.L$5 = null;
                c022312.L$6 = bitmap;
                c022312.L$7 = list;
                c022312.L$8 = iArr42;
                c022312.Z$0 = z5;
                c022312.Z$1 = z6;
                c022312.J$0 = j122;
                c022312.J$1 = j7;
                c022312.I$0 = i;
                c022312.I$1 = length;
                c022312.I$3 = i7;
                String str19 = str8;
                c022312.label = 3;
                int i8 = length;
                int i9 = i;
                str18 = str9;
                objCreateRemoteViews = createRemoteViews(appWidgetOptions, str19, str18, bitmap, z5, z6, j122, j7, list, c022312);
                obj4 = obj5;
                if (objCreateRemoteViews == obj4) {
                    return obj4;
                }
                str17 = str19;
                length = i8;
                appWidgetManager7 = appWidgetManager2;
                z12 = z5;
                i6 = i9;
                c022313 = c022312;
                list3 = list;
                iArr = iArr42;
                j13 = j7;
                j14 = j122;
                appWidgetManager7.updateAppWidget(i7, (RemoteViews) objCreateRemoteViews);
                i = i6 + 1;
                obj3 = obj4;
                str9 = str18;
                z5 = z12;
                appWidgetManager2 = appWidgetManager7;
                str8 = str17;
                j6 = j14;
                list = list3;
                j7 = j13;
                c022312 = c022313;
                int[] iArr422 = iArr;
                long j1222 = j6;
                if (i >= length) {
                    return unit;
                }
            }
        }
        Bitmap bitmap4 = (Bitmap) obj;
        c02231.L$0 = str4;
        c02231.L$1 = str5;
        c02231.L$3 = appWidgetManager;
        c02231.L$5 = appWidgetIds;
        c02231.L$6 = bitmap4;
        c02231.Z$0 = z3;
        c02231.Z$1 = z4;
        c02231.J$0 = j3;
        c02231.J$1 = j4;
        c02231.label = 2;
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        int[] iArr5 = appWidgetIds;
        long j15 = j4;
        objWithContext = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new PlaylistWidgetManager$buildQuickPicks$2(this, continuation, (byte) 0), c02231);
        if (objWithContext != obj3) {
            bitmap = bitmap4;
            str6 = str4;
            str7 = str5;
            iArr = iArr5;
            j5 = j15;
            iArr.getClass();
            String str142 = str6;
            unit = unit2;
            str8 = str142;
            str9 = str7;
            appWidgetManager2 = appWidgetManager;
            c022312 = c02231;
            length = iArr.length;
            j6 = j3;
            list = (List) objWithContext;
            i = 0;
            long j112 = j5;
            z5 = z3;
            z6 = z4;
            j7 = j112;
            int[] iArr4222 = iArr;
            long j12222 = j6;
            if (i >= length) {
            }
        }
        return obj3;
    }
}
