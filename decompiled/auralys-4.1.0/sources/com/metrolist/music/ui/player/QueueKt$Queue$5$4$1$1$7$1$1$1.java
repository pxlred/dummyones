package com.metrolist.music.ui.player;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.room.RoomDatabase$closeBarrier$1;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.YTItem;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongWithStats;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.ui.component.BottomSheetPageState;
import com.metrolist.music.ui.component.BottomSheetState;
import com.metrolist.music.ui.component.MenuState;
import com.metrolist.music.ui.menu.QueueMenuKt;
import com.metrolist.music.ui.screens.AccountScreenKt$AccountScreen$1$1$5$1$1$1;
import com.metrolist.music.ui.screens.AlbumScreenKt$AlbumScreen$3$1$4$3$1$1;
import com.metrolist.music.ui.screens.search.OnlineSearchScreenKt$OnlineSearchScreen$3$1$10$3;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.Http2Connection;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class QueueKt$Queue$5$4$1$1$7$1$1$1 implements Function0 {
    public final /* synthetic */ Object $bottomSheetPageState;
    public final /* synthetic */ Object $item;
    public final /* synthetic */ MenuState $menuState;
    public final /* synthetic */ Object $playerBottomSheetState;
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ QueueKt$Queue$5$4$1$1$7$1$1$1(HapticFeedback hapticFeedback, MenuState menuState, Object obj, Object obj2, byte b) {
        this.$r8$classId = b;
        this.$item = hapticFeedback;
        this.$menuState = menuState;
        this.$playerBottomSheetState = obj;
        this.$bottomSheetPageState = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object next;
        byte b = this.$r8$classId;
        MenuState menuState = this.$menuState;
        byte b2 = 0;
        Unit unit = Unit.INSTANCE;
        Object obj = this.$bottomSheetPageState;
        Object obj2 = this.$playerBottomSheetState;
        Object obj3 = this.$item;
        switch (b) {
            case 0:
                final MediaItem mediaItem = (MediaItem) obj3;
                final BottomSheetState bottomSheetState = (BottomSheetState) obj2;
                final BottomSheetPageState bottomSheetPageState = (BottomSheetPageState) obj;
                final byte b3 = 0;
                final MenuState menuState2 = this.$menuState;
                menuState2.show(new ComposableLambdaImpl(true, -1403822679, new Function3() { // from class: com.metrolist.music.ui.player.QueueKt$Queue$5$4$1$1$7$1$1$1.1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        byte b4 = b3;
                        Unit unit2 = Unit.INSTANCE;
                        Object obj7 = mediaItem;
                        BottomSheetPageState bottomSheetPageState2 = bottomSheetPageState;
                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                        switch (b4) {
                            case 0:
                                Composer composer = (Composer) obj5;
                                int iIntValue = ((Number) obj6).intValue();
                                MediaItem mediaItem2 = (MediaItem) obj7;
                                ((ColumnScopeInstance) obj4).getClass();
                                GapComposer gapComposer = (GapComposer) composer;
                                if (!gapComposer.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    gapComposer.skipToGroupEnd();
                                    break;
                                } else {
                                    MediaMetadata metadata = UuidKt.getMetadata(mediaItem2);
                                    metadata.getClass();
                                    boolean zChangedInstance = gapComposer.changedInstance(mediaItem2) | gapComposer.changed(bottomSheetPageState2);
                                    Object objRememberedValue = gapComposer.rememberedValue();
                                    if (zChangedInstance || objRememberedValue == neverEqualPolicy) {
                                        objRememberedValue = new Http2Connection.ReaderRunnable(mediaItem2, bottomSheetPageState2, (byte) 3);
                                        gapComposer.updateRememberedValue(objRememberedValue);
                                    }
                                    Function0 function0 = (Function0) objRememberedValue;
                                    MenuState menuState3 = menuState2;
                                    boolean zChanged = gapComposer.changed(menuState3);
                                    Object objRememberedValue2 = gapComposer.rememberedValue();
                                    if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                                        RoomDatabase$closeBarrier$1 roomDatabase$closeBarrier$1 = new RoomDatabase$closeBarrier$1(0, menuState3, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 24);
                                        gapComposer.updateRememberedValue(roomDatabase$closeBarrier$1);
                                        objRememberedValue2 = roomDatabase$closeBarrier$1;
                                    }
                                    QueueMenuKt.QueueMenu(metadata, bottomSheetState, function0, (Function0) ((KFunction) objRememberedValue2), gapComposer, 0);
                                    break;
                                }
                            default:
                                Composer composer2 = (Composer) obj5;
                                int iIntValue2 = ((Number) obj6).intValue();
                                Timeline.Window window = (Timeline.Window) obj7;
                                ((ColumnScopeInstance) obj4).getClass();
                                GapComposer gapComposer2 = (GapComposer) composer2;
                                if (!gapComposer2.shouldExecute(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    gapComposer2.skipToGroupEnd();
                                    break;
                                } else {
                                    MediaItem mediaItem3 = window.mediaItem;
                                    mediaItem3.getClass();
                                    MediaMetadata metadata2 = UuidKt.getMetadata(mediaItem3);
                                    metadata2.getClass();
                                    boolean zChangedInstance2 = gapComposer2.changedInstance(window) | gapComposer2.changed(bottomSheetPageState2);
                                    Object objRememberedValue3 = gapComposer2.rememberedValue();
                                    if (zChangedInstance2 || objRememberedValue3 == neverEqualPolicy) {
                                        objRememberedValue3 = new Http2Connection.ReaderRunnable(window, bottomSheetPageState2, (byte) 2);
                                        gapComposer2.updateRememberedValue(objRememberedValue3);
                                    }
                                    Function0 function02 = (Function0) objRememberedValue3;
                                    MenuState menuState4 = menuState2;
                                    boolean zChanged2 = gapComposer2.changed(menuState4);
                                    Object objRememberedValue4 = gapComposer2.rememberedValue();
                                    if (zChanged2 || objRememberedValue4 == neverEqualPolicy) {
                                        RoomDatabase$closeBarrier$1 roomDatabase$closeBarrier$12 = new RoomDatabase$closeBarrier$1(0, menuState4, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 23);
                                        gapComposer2.updateRememberedValue(roomDatabase$closeBarrier$12);
                                        objRememberedValue4 = roomDatabase$closeBarrier$12;
                                    }
                                    QueueMenuKt.QueueMenu(metadata2, bottomSheetState, function02, (Function0) ((KFunction) objRememberedValue4), gapComposer2, 0);
                                    break;
                                }
                        }
                        return unit2;
                    }
                }));
                break;
            case 1:
                final Timeline.Window window = (Timeline.Window) obj3;
                final BottomSheetState bottomSheetState2 = (BottomSheetState) obj2;
                final BottomSheetPageState bottomSheetPageState2 = (BottomSheetPageState) obj;
                final byte b4 = 1;
                final MenuState menuState3 = this.$menuState;
                menuState3.show(new ComposableLambdaImpl(true, 1984561867, new Function3() { // from class: com.metrolist.music.ui.player.QueueKt$Queue$5$4$1$1$7$1$1$1.1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        byte b42 = b4;
                        Unit unit2 = Unit.INSTANCE;
                        Object obj7 = window;
                        BottomSheetPageState bottomSheetPageState22 = bottomSheetPageState2;
                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                        switch (b42) {
                            case 0:
                                Composer composer = (Composer) obj5;
                                int iIntValue = ((Number) obj6).intValue();
                                MediaItem mediaItem2 = (MediaItem) obj7;
                                ((ColumnScopeInstance) obj4).getClass();
                                GapComposer gapComposer = (GapComposer) composer;
                                if (!gapComposer.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    gapComposer.skipToGroupEnd();
                                    break;
                                } else {
                                    MediaMetadata metadata = UuidKt.getMetadata(mediaItem2);
                                    metadata.getClass();
                                    boolean zChangedInstance = gapComposer.changedInstance(mediaItem2) | gapComposer.changed(bottomSheetPageState22);
                                    Object objRememberedValue = gapComposer.rememberedValue();
                                    if (zChangedInstance || objRememberedValue == neverEqualPolicy) {
                                        objRememberedValue = new Http2Connection.ReaderRunnable(mediaItem2, bottomSheetPageState22, (byte) 3);
                                        gapComposer.updateRememberedValue(objRememberedValue);
                                    }
                                    Function0 function0 = (Function0) objRememberedValue;
                                    MenuState menuState32 = menuState3;
                                    boolean zChanged = gapComposer.changed(menuState32);
                                    Object objRememberedValue2 = gapComposer.rememberedValue();
                                    if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                                        RoomDatabase$closeBarrier$1 roomDatabase$closeBarrier$1 = new RoomDatabase$closeBarrier$1(0, menuState32, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 24);
                                        gapComposer.updateRememberedValue(roomDatabase$closeBarrier$1);
                                        objRememberedValue2 = roomDatabase$closeBarrier$1;
                                    }
                                    QueueMenuKt.QueueMenu(metadata, bottomSheetState2, function0, (Function0) ((KFunction) objRememberedValue2), gapComposer, 0);
                                    break;
                                }
                            default:
                                Composer composer2 = (Composer) obj5;
                                int iIntValue2 = ((Number) obj6).intValue();
                                Timeline.Window window2 = (Timeline.Window) obj7;
                                ((ColumnScopeInstance) obj4).getClass();
                                GapComposer gapComposer2 = (GapComposer) composer2;
                                if (!gapComposer2.shouldExecute(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    gapComposer2.skipToGroupEnd();
                                    break;
                                } else {
                                    MediaItem mediaItem3 = window2.mediaItem;
                                    mediaItem3.getClass();
                                    MediaMetadata metadata2 = UuidKt.getMetadata(mediaItem3);
                                    metadata2.getClass();
                                    boolean zChangedInstance2 = gapComposer2.changedInstance(window2) | gapComposer2.changed(bottomSheetPageState22);
                                    Object objRememberedValue3 = gapComposer2.rememberedValue();
                                    if (zChangedInstance2 || objRememberedValue3 == neverEqualPolicy) {
                                        objRememberedValue3 = new Http2Connection.ReaderRunnable(window2, bottomSheetPageState22, (byte) 2);
                                        gapComposer2.updateRememberedValue(objRememberedValue3);
                                    }
                                    Function0 function02 = (Function0) objRememberedValue3;
                                    MenuState menuState4 = menuState3;
                                    boolean zChanged2 = gapComposer2.changed(menuState4);
                                    Object objRememberedValue4 = gapComposer2.rememberedValue();
                                    if (zChanged2 || objRememberedValue4 == neverEqualPolicy) {
                                        RoomDatabase$closeBarrier$1 roomDatabase$closeBarrier$12 = new RoomDatabase$closeBarrier$1(0, menuState4, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 23);
                                        gapComposer2.updateRememberedValue(roomDatabase$closeBarrier$12);
                                        objRememberedValue4 = roomDatabase$closeBarrier$12;
                                    }
                                    QueueMenuKt.QueueMenu(metadata2, bottomSheetState2, function02, (Function0) ((KFunction) objRememberedValue4), gapComposer2, 0);
                                    break;
                                }
                        }
                        return unit2;
                    }
                }));
                break;
            case 2:
                ((PlatformHapticFeedback) ((HapticFeedback) obj3)).m578performHapticFeedbackCdsT49E(0);
                menuState.show(new ComposableLambdaImpl(true, -1705193420, new AccountScreenKt$AccountScreen$1$1$5$1$1$1((PlaylistItem) obj2, (CoroutineScope) obj, menuState, b2)));
                break;
            case 3:
                SongWithStats songWithStats = (SongWithStats) obj;
                Iterator it = ((List) ((MutableState) obj2).getValue()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((Song) next).song.id, songWithStats.id)) {
                        }
                    } else {
                        next = null;
                    }
                }
                Song song = (Song) next;
                if (song != null) {
                    ((PlatformHapticFeedback) ((HapticFeedback) obj3)).m578performHapticFeedbackCdsT49E(0);
                    menuState.show(new ComposableLambdaImpl(true, 1238355531, new AlbumScreenKt$AlbumScreen$3$1$4$3$1$1.AnonymousClass1(song, menuState, (byte) 1)));
                    break;
                }
                break;
            case 4:
                ((PlatformHapticFeedback) ((HapticFeedback) obj3)).m578performHapticFeedbackCdsT49E(0);
                menuState.show(new ComposableLambdaImpl(true, -1476500092, new AccountScreenKt$AccountScreen$1$1$5$1$1$1(obj2, obj, (Object) menuState, (byte) 2)));
                break;
            default:
                MenuState menuState4 = this.$menuState;
                menuState4.show(new ComposableLambdaImpl(true, -1681479306, new OnlineSearchScreenKt$OnlineSearchScreen$3$1$10$3((YTItem) obj3, menuState4, (Function0) obj2, (CoroutineScope) obj, (byte) 2)));
                break;
        }
        return unit;
    }

    public /* synthetic */ QueueKt$Queue$5$4$1$1$7$1$1$1(MenuState menuState, Object obj, Object obj2, Object obj3, byte b) {
        this.$r8$classId = b;
        this.$menuState = menuState;
        this.$item = obj;
        this.$playerBottomSheetState = obj2;
        this.$bottomSheetPageState = obj3;
    }
}
