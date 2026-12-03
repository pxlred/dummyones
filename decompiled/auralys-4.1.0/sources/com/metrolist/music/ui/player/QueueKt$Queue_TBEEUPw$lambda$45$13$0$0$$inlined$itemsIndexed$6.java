package com.metrolist.music.ui.player;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.material3.CardKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.media3.common.MediaItem;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.SearchHistory;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.MusicService;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.ui.component.BottomSheetPageState;
import com.metrolist.music.ui.component.BottomSheetState;
import com.metrolist.music.ui.component.MenuState;
import com.metrolist.music.ui.screens.AccountScreenKt$AccountScreen$1$1$11$1$1;
import com.metrolist.music.ui.screens.search.OnlineSearchScreenKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import okhttp3.internal.http2.Http2Connection;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class QueueKt$Queue_TBEEUPw$lambda$45$13$0$0$$inlined$itemsIndexed$6 implements Function4 {
    public final /* synthetic */ Object $bottomSheetPageState$inlined;
    public final /* synthetic */ boolean $isListenTogetherGuest$inlined;
    public final /* synthetic */ List $items;
    public final /* synthetic */ Object $menuState$inlined;
    public final /* synthetic */ Object $playerBottomSheetState$inlined;
    public final /* synthetic */ Object $playerConnection$inlined;
    public final /* synthetic */ byte $r8$classId = 0;

    public QueueKt$Queue_TBEEUPw$lambda$45$13$0$0$$inlined$itemsIndexed$6(List list, MenuState menuState, BottomSheetState bottomSheetState, BottomSheetPageState bottomSheetPageState, boolean z, PlayerConnection playerConnection) {
        this.$items = list;
        this.$menuState$inlined = menuState;
        this.$playerBottomSheetState$inlined = bottomSheetState;
        this.$bottomSheetPageState$inlined = bottomSheetPageState;
        this.$isListenTogetherGuest$inlined = z;
        this.$playerConnection$inlined = playerConnection;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        boolean z;
        int i2;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        List list = this.$items;
        Object obj5 = Composer.Companion.Empty;
        Object obj6 = this.$menuState$inlined;
        Object obj7 = this.$playerBottomSheetState$inlined;
        Object obj8 = this.$bottomSheetPageState$inlined;
        Object obj9 = this.$playerConnection$inlined;
        switch (b) {
            case 0:
                LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj;
                final int iIntValue = ((Number) obj2).intValue();
                Composer composer = (Composer) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                BottomSheetPageState bottomSheetPageState = (BottomSheetPageState) obj8;
                BottomSheetState bottomSheetState = (BottomSheetState) obj7;
                MenuState menuState = (MenuState) obj6;
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((GapComposer) composer).changed(lazyItemScopeImpl) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    z = true;
                    i |= ((GapComposer) composer).changed(iIntValue) ? 32 : 16;
                } else {
                    z = true;
                }
                GapComposer gapComposer = (GapComposer) composer;
                if (!gapComposer.shouldExecute(i & 1, (i & 147) != 146 ? z : false)) {
                    gapComposer.skipToGroupEnd();
                    break;
                } else {
                    final MediaItem mediaItem = (MediaItem) list.get(iIntValue);
                    gapComposer.startReplaceGroup(85205541);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Center, Alignment.Companion.Top, gapComposer, 6);
                    int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, companion);
                    ComposeUiNode.Companion.getClass();
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(LayoutNode.Constructor);
                    } else {
                        gapComposer.useNode();
                    }
                    Stack.m390setimpl(gapComposer, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Stack.m389reconcileimpl(gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    MediaMetadata metadata = UuidKt.getMetadata(mediaItem);
                    metadata.getClass();
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                    boolean zChanged = gapComposer.changed(menuState) | gapComposer.changedInstance(mediaItem) | gapComposer.changed(bottomSheetState) | gapComposer.changed(bottomSheetPageState);
                    Object objRememberedValue = gapComposer.rememberedValue();
                    if (zChanged || objRememberedValue == obj5) {
                        objRememberedValue = new QueueKt$Queue$5$4$1$1$7$1$1$1(menuState, mediaItem, bottomSheetState, bottomSheetPageState, (byte) 0);
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                    Function0 function0 = (Function0) objRememberedValue;
                    Object objRememberedValue2 = gapComposer.rememberedValue();
                    if (objRememberedValue2 == obj5) {
                        objRememberedValue2 = QueueKt$Queue$5$4$1$1$7$1$2$1.INSTANCE;
                        gapComposer.updateRememberedValue(objRememberedValue2);
                    }
                    Modifier modifierAnimateItem$default = LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth, false, function0, (Function0) objRememberedValue2, 239));
                    final boolean z2 = this.$isListenTogetherGuest$inlined;
                    final PlayerConnection playerConnection = (PlayerConnection) obj9;
                    QueueKt.QueueTrackRow(null, metadata, modifierAnimateItem$default, false, false, Expect_jvmKt.rememberComposableLambda(1941476701, new Function3() { // from class: com.metrolist.music.ui.player.QueueKt$Queue$5$4$1$1$7$1$3
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj10, Object obj11, Object obj12) {
                            Composer composer2 = (Composer) obj11;
                            int iIntValue3 = ((Number) obj12).intValue();
                            ((RowScope) obj10).getClass();
                            final byte b2 = 1;
                            final byte b3 = 0;
                            GapComposer gapComposer2 = (GapComposer) composer2;
                            if (!gapComposer2.shouldExecute(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                gapComposer2.skipToGroupEnd();
                            } else if (z2) {
                                gapComposer2.startReplaceGroup(-1790543899);
                                gapComposer2.end(false);
                            } else {
                                gapComposer2.startReplaceGroup(-1792061318);
                                final PlayerConnection playerConnection2 = playerConnection;
                                boolean zChangedInstance = gapComposer2.changedInstance(playerConnection2);
                                final MediaItem mediaItem2 = mediaItem;
                                boolean zChangedInstance2 = zChangedInstance | gapComposer2.changedInstance(mediaItem2);
                                final int i3 = iIntValue;
                                boolean zChanged2 = zChangedInstance2 | gapComposer2.changed(i3);
                                Object objRememberedValue3 = gapComposer2.rememberedValue();
                                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                if (zChanged2 || objRememberedValue3 == neverEqualPolicy) {
                                    objRememberedValue3 = new Function0() { // from class: com.metrolist.music.ui.player.QueueKt$Queue$5$4$1$1$7$1$3$1$1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            byte b4 = b3;
                                            Unit unit2 = Unit.INSTANCE;
                                            int i4 = i3;
                                            MediaItem mediaItem3 = mediaItem2;
                                            PlayerConnection playerConnection3 = playerConnection2;
                                            switch (b4) {
                                                case 0:
                                                    MusicService musicService = playerConnection3.service;
                                                    StateFlowImpl stateFlowImpl = musicService.automixItems;
                                                    ArrayList mutableList = CollectionsKt.toMutableList((Collection) stateFlowImpl.getValue());
                                                    mutableList.remove(i4);
                                                    stateFlowImpl.updateState(null, mutableList);
                                                    musicService.playNext(CollectionsKt__IterablesKt.listOf(mediaItem3));
                                                    break;
                                                default:
                                                    playerConnection3.service.addToQueueAutomix(i4, mediaItem3);
                                                    break;
                                            }
                                            return unit2;
                                        }
                                    };
                                    gapComposer2.updateRememberedValue(objRememberedValue3);
                                }
                                CardKt.IconButton((Function0) objRememberedValue3, null, false, null, null, QueueKt.lambda$142341508, gapComposer2, 1572864, 62);
                                boolean zChangedInstance3 = gapComposer2.changedInstance(playerConnection2) | gapComposer2.changedInstance(mediaItem2) | gapComposer2.changed(i3);
                                Object objRememberedValue4 = gapComposer2.rememberedValue();
                                if (zChangedInstance3 || objRememberedValue4 == neverEqualPolicy) {
                                    objRememberedValue4 = new Function0() { // from class: com.metrolist.music.ui.player.QueueKt$Queue$5$4$1$1$7$1$3$1$1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            byte b4 = b2;
                                            Unit unit2 = Unit.INSTANCE;
                                            int i4 = i3;
                                            MediaItem mediaItem3 = mediaItem2;
                                            PlayerConnection playerConnection3 = playerConnection2;
                                            switch (b4) {
                                                case 0:
                                                    MusicService musicService = playerConnection3.service;
                                                    StateFlowImpl stateFlowImpl = musicService.automixItems;
                                                    ArrayList mutableList = CollectionsKt.toMutableList((Collection) stateFlowImpl.getValue());
                                                    mutableList.remove(i4);
                                                    stateFlowImpl.updateState(null, mutableList);
                                                    musicService.playNext(CollectionsKt__IterablesKt.listOf(mediaItem3));
                                                    break;
                                                default:
                                                    playerConnection3.service.addToQueueAutomix(i4, mediaItem3);
                                                    break;
                                            }
                                            return unit2;
                                        }
                                    };
                                    gapComposer2.updateRememberedValue(objRememberedValue4);
                                }
                                CardKt.IconButton((Function0) objRememberedValue4, null, false, null, null, QueueKt.lambda$1600649581, gapComposer2, 1572864, 62);
                                gapComposer2.end(false);
                            }
                            return Unit.INSTANCE;
                        }
                    }, gapComposer), gapComposer, 196614, 24);
                    gapComposer.end(z);
                    gapComposer.end(false);
                    break;
                }
            default:
                LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                Composer composer2 = (Composer) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                Object obj10 = (Function1) obj9;
                Object obj11 = (MusicDatabase) obj8;
                Object obj12 = (Function0) obj7;
                Object obj13 = (Function1) obj6;
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((GapComposer) composer2).changed(lazyItemScopeImpl2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((GapComposer) composer2).changed(iIntValue3) ? 32 : 16;
                }
                GapComposer gapComposer2 = (GapComposer) composer2;
                if (!gapComposer2.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
                    gapComposer2.skipToGroupEnd();
                    break;
                } else {
                    SearchHistory searchHistory = (SearchHistory) list.get(iIntValue3);
                    gapComposer2.startReplaceGroup(-1071344862);
                    String str = searchHistory.query;
                    boolean zChanged2 = gapComposer2.changed(obj13) | gapComposer2.changedInstance(searchHistory) | gapComposer2.changed(obj12);
                    Object objRememberedValue3 = gapComposer2.rememberedValue();
                    if (zChanged2 || objRememberedValue3 == obj5) {
                        objRememberedValue3 = new AccountScreenKt$AccountScreen$1$1$11$1$1(obj13, searchHistory, obj12, (byte) 6);
                        gapComposer2.updateRememberedValue(objRememberedValue3);
                    }
                    Function0 function02 = (Function0) objRememberedValue3;
                    boolean zChangedInstance = gapComposer2.changedInstance(obj11) | gapComposer2.changedInstance(searchHistory);
                    Object objRememberedValue4 = gapComposer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue4 == obj5) {
                        objRememberedValue4 = new Http2Connection.ReaderRunnable(obj11, searchHistory, (byte) 19);
                        gapComposer2.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function03 = (Function0) objRememberedValue4;
                    boolean zChanged3 = gapComposer2.changed(obj10) | gapComposer2.changedInstance(searchHistory);
                    Object objRememberedValue5 = gapComposer2.rememberedValue();
                    if (zChanged3 || objRememberedValue5 == obj5) {
                        objRememberedValue5 = new Http2Connection.ReaderRunnable(obj10, searchHistory, (byte) 20);
                        gapComposer2.updateRememberedValue(objRememberedValue5);
                    }
                    OnlineSearchScreenKt.SuggestionItem(null, str, false, function02, function03, (Function0) objRememberedValue5, this.$isListenTogetherGuest$inlined, gapComposer2, 384, 1);
                    gapComposer2.end(false);
                    break;
                }
        }
        return unit;
    }

    public QueueKt$Queue_TBEEUPw$lambda$45$13$0$0$$inlined$itemsIndexed$6(List list, Function1 function1, Function0 function0, MusicDatabase musicDatabase, Function1 function12, boolean z) {
        this.$items = list;
        this.$menuState$inlined = function1;
        this.$playerBottomSheetState$inlined = function0;
        this.$bottomSheetPageState$inlined = musicDatabase;
        this.$playerConnection$inlined = function12;
        this.$isListenTogetherGuest$inlined = z;
    }
}
