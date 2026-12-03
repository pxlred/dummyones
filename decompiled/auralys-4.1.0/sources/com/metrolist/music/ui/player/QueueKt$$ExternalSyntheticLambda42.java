package com.metrolist.music.ui.player;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.room.RoomDatabase$closeBarrier$1;
import com.metrolist.music.db.entities.EventWithSong;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.ui.component.MenuState;
import com.metrolist.music.ui.menu.YouTubeAlbumMenuKt;
import com.metrolist.music.ui.screens.HomeScreenKt$HomeScreen$8$1;
import com.metrolist.music.ui.screens.playlist.AutoPlaylistScreenKt$AutoPlaylistScreen$12$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.HexFormatKt;
import kotlin.uuid.UuidKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class QueueKt$$ExternalSyntheticLambda42 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MenuState f$0;
    public final /* synthetic */ List f$1;
    public final /* synthetic */ List f$2;
    public final /* synthetic */ Function0 f$3;

    public /* synthetic */ QueueKt$$ExternalSyntheticLambda42(MenuState menuState, List list, List list2, Function0 function0) {
        this.$r8$classId = (byte) 0;
        this.f$0 = menuState;
        this.f$1 = list;
        this.f$2 = list2;
        this.f$3 = function0;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object next;
        Object next2;
        byte b = this.$r8$classId;
        List list = this.f$2;
        List<String> list2 = this.f$1;
        Unit unit = Unit.INSTANCE;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        switch (b) {
            case 0:
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                GapComposer gapComposer = (GapComposer) composer;
                if (gapComposer.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                    MenuState menuState = this.f$0;
                    boolean zChanged = gapComposer.changed(menuState);
                    Object objRememberedValue = gapComposer.rememberedValue();
                    if (zChanged || objRememberedValue == neverEqualPolicy) {
                        RoomDatabase$closeBarrier$1 roomDatabase$closeBarrier$1 = new RoomDatabase$closeBarrier$1(0, menuState, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 25);
                        gapComposer.updateRememberedValue(roomDatabase$closeBarrier$1);
                        objRememberedValue = roomDatabase$closeBarrier$1;
                    }
                    YouTubeAlbumMenuKt.SelectionMediaMetadataMenu(this.f$1, this.f$2, (Function0) ((KFunction) objRememberedValue), this.f$3, gapComposer, 0);
                    break;
                } else {
                    gapComposer.skipToGroupEnd();
                    break;
                }
            case 1:
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                GapComposer gapComposer2 = (GapComposer) composer2;
                if (gapComposer2.shouldExecute(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ArrayList arrayList = new ArrayList();
                    for (String str : list2) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((Song) next).song.id, str)) {
                                }
                            } else {
                                next = null;
                            }
                        }
                        Song song = (Song) next;
                        if (song != null) {
                            arrayList.add(song);
                        }
                    }
                    MenuState menuState2 = this.f$0;
                    boolean zChanged2 = gapComposer2.changed(menuState2);
                    Object objRememberedValue2 = gapComposer2.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                        HomeScreenKt$HomeScreen$8$1 homeScreenKt$HomeScreen$8$1 = new HomeScreenKt$HomeScreen$8$1(0, menuState2, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 6);
                        gapComposer2.updateRememberedValue(homeScreenKt$HomeScreen$8$1);
                        objRememberedValue2 = homeScreenKt$HomeScreen$8$1;
                    }
                    YouTubeAlbumMenuKt.SelectionSongMenu(arrayList, (Function0) ((KFunction) objRememberedValue2), this.f$3, null, false, null, gapComposer2, 0, 56);
                    break;
                } else {
                    gapComposer2.skipToGroupEnd();
                    break;
                }
            case 2:
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                GapComposer gapComposer3 = (GapComposer) composer3;
                if (gapComposer3.shouldExecute(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        long jLongValue = ((Number) it2.next()).longValue();
                        Iterator it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next2 = it3.next();
                                if (((EventWithSong) next2).event.id == jLongValue) {
                                }
                            } else {
                                next2 = null;
                            }
                        }
                        EventWithSong eventWithSong = (EventWithSong) next2;
                        MediaMetadata metadata = eventWithSong != null ? UuidKt.getMetadata(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(eventWithSong.song))) : null;
                        if (metadata != null) {
                            arrayList2.add(metadata);
                        }
                    }
                    MenuState menuState3 = this.f$0;
                    boolean zChanged3 = gapComposer3.changed(menuState3);
                    Object objRememberedValue3 = gapComposer3.rememberedValue();
                    if (zChanged3 || objRememberedValue3 == neverEqualPolicy) {
                        objRememberedValue3 = new HomeScreenKt$HomeScreen$8$1(0, menuState3, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 17);
                        gapComposer3.updateRememberedValue(objRememberedValue3);
                    }
                    YouTubeAlbumMenuKt.SelectionMediaMetadataMenu(arrayList2, EmptyList.INSTANCE, (Function0) ((KFunction) objRememberedValue3), this.f$3, gapComposer3, 48);
                    break;
                } else {
                    gapComposer3.skipToGroupEnd();
                    break;
                }
            default:
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                GapComposer gapComposer4 = (GapComposer) composer4;
                if (gapComposer4.shouldExecute(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : list2) {
                        if (list.contains(((Song) obj4).song.id)) {
                            arrayList3.add(obj4);
                        }
                    }
                    MenuState menuState4 = this.f$0;
                    boolean zChanged4 = gapComposer4.changed(menuState4);
                    Object objRememberedValue4 = gapComposer4.rememberedValue();
                    if (zChanged4 || objRememberedValue4 == neverEqualPolicy) {
                        AutoPlaylistScreenKt$AutoPlaylistScreen$12$1 autoPlaylistScreenKt$AutoPlaylistScreen$12$1 = new AutoPlaylistScreenKt$AutoPlaylistScreen$12$1(0, menuState4, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 22);
                        gapComposer4.updateRememberedValue(autoPlaylistScreenKt$AutoPlaylistScreen$12$1);
                        objRememberedValue4 = autoPlaylistScreenKt$AutoPlaylistScreen$12$1;
                    }
                    YouTubeAlbumMenuKt.SelectionSongMenu(arrayList3, (Function0) ((KFunction) objRememberedValue4), this.f$3, null, false, null, gapComposer4, 0, 56);
                    break;
                } else {
                    gapComposer4.skipToGroupEnd();
                    break;
                }
        }
        return unit;
    }

    public /* synthetic */ QueueKt$$ExternalSyntheticLambda42(byte b, MenuState menuState, List list, List list2, Function0 function0) {
        this.$r8$classId = b;
        this.f$1 = list;
        this.f$0 = menuState;
        this.f$3 = function0;
        this.f$2 = list2;
    }
}
