package com.metrolist.music.ui.screens.playlist;

import androidx.compose.runtime.MutableState;
import com.metrolist.music.db.entities.Song;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class TopPlaylistScreenKt$TopPlaylistScreen$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ List $filteredSongs;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ List $selection;
    public final /* synthetic */ MutableState $selectionAnchorSongId$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TopPlaylistScreenKt$TopPlaylistScreen$2$1(List list, List list2, MutableState mutableState, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$selection = list;
        this.$filteredSongs = list2;
        this.$selectionAnchorSongId$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new TopPlaylistScreenKt$TopPlaylistScreen$2$1(this.$selection, this.$filteredSongs, this.$selectionAnchorSongId$delegate, continuation, (byte) 0);
            case 1:
                return new TopPlaylistScreenKt$TopPlaylistScreen$2$1(this.$selection, this.$filteredSongs, this.$selectionAnchorSongId$delegate, continuation, (byte) 1);
            default:
                return new TopPlaylistScreenKt$TopPlaylistScreen$2$1(this.$selection, this.$filteredSongs, this.$selectionAnchorSongId$delegate, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case 0:
                ((TopPlaylistScreenKt$TopPlaylistScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
            case 1:
                ((TopPlaylistScreenKt$TopPlaylistScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
            default:
                ((TopPlaylistScreenKt$TopPlaylistScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
        }
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x012b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0130  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object next;
        Object next2;
        Iterator it2;
        Object next3;
        Object next4;
        Iterator it3;
        Object next5;
        Object next6;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        List list = this.$filteredSongs;
        List list2 = this.$selection;
        MutableState mutableState = this.$selectionAnchorSongId$delegate;
        switch (b) {
            case 0:
                ResultKt.throwOnFailure(obj);
                int size = list2.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i = size - 1;
                        String str = (String) list2.get(size);
                        Iterator it4 = list.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                next2 = it4.next();
                                if (Intrinsics.areEqual(((Song) next2).song.id, str)) {
                                }
                            } else {
                                next2 = null;
                            }
                        }
                        if (next2 == null) {
                            list2.remove(str);
                        }
                        if (i >= 0) {
                            size = i;
                        }
                    }
                }
                if (((String) mutableState.getValue()) != null) {
                    if (list == null || !list.isEmpty()) {
                        Iterator it5 = list.iterator();
                        while (it5.hasNext()) {
                            if (Intrinsics.areEqual(((Song) it5.next()).song.id, (String) mutableState.getValue())) {
                                break;
                            }
                        }
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = null;
                            } else {
                                next = it.next();
                                if (list2.contains(((Song) next).song.id)) {
                                }
                            }
                        }
                        Song song = (Song) next;
                        mutableState.setValue(song != null ? song.song.id : null);
                        break;
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                            }
                        }
                        Song song2 = (Song) next;
                        mutableState.setValue(song2 != null ? song2.song.id : null);
                    }
                }
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                int size2 = list2.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i2 = size2 - 1;
                        String str2 = (String) list2.get(size2);
                        Iterator it6 = list.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                next4 = it6.next();
                                if (Intrinsics.areEqual(((Song) next4).song.id, str2)) {
                                }
                            } else {
                                next4 = null;
                            }
                        }
                        if (next4 == null) {
                            list2.remove(str2);
                        }
                        if (i2 >= 0) {
                            size2 = i2;
                        }
                    }
                }
                if (((String) mutableState.getValue()) != null) {
                    if (list == null || !list.isEmpty()) {
                        Iterator it7 = list.iterator();
                        while (it7.hasNext()) {
                            if (Intrinsics.areEqual(((Song) it7.next()).song.id, (String) mutableState.getValue())) {
                                break;
                            }
                        }
                        it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next3 = null;
                            } else {
                                next3 = it2.next();
                                if (list2.contains(((Song) next3).song.id)) {
                                }
                            }
                        }
                        Song song3 = (Song) next3;
                        mutableState.setValue(song3 != null ? song3.song.id : null);
                        break;
                    } else {
                        it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                            }
                        }
                        Song song32 = (Song) next3;
                        mutableState.setValue(song32 != null ? song32.song.id : null);
                    }
                }
                break;
            default:
                ResultKt.throwOnFailure(obj);
                int size3 = list2.size() - 1;
                if (size3 >= 0) {
                    while (true) {
                        int i3 = size3 - 1;
                        String str3 = (String) list2.get(size3);
                        Iterator it8 = list.iterator();
                        while (true) {
                            if (it8.hasNext()) {
                                next6 = it8.next();
                                if (Intrinsics.areEqual(((Song) next6).song.id, str3)) {
                                }
                            } else {
                                next6 = null;
                            }
                        }
                        if (next6 == null) {
                            list2.remove(str3);
                        }
                        if (i3 >= 0) {
                            size3 = i3;
                        }
                    }
                }
                if (((String) mutableState.getValue()) != null) {
                    if (list == null || !list.isEmpty()) {
                        Iterator it9 = list.iterator();
                        while (it9.hasNext()) {
                            if (Intrinsics.areEqual(((Song) it9.next()).song.id, (String) mutableState.getValue())) {
                                break;
                            }
                        }
                        it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next5 = null;
                            } else {
                                next5 = it3.next();
                                if (list2.contains(((Song) next5).song.id)) {
                                }
                            }
                        }
                        Song song4 = (Song) next5;
                        mutableState.setValue(song4 != null ? song4.song.id : null);
                        break;
                    } else {
                        it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                            }
                        }
                        Song song42 = (Song) next5;
                        mutableState.setValue(song42 != null ? song42.song.id : null);
                    }
                }
                break;
        }
        return unit;
    }
}
