package com.metrolist.music.ui.screens;

import com.metrolist.music.db.entities.EventWithSong;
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
public final class AlbumScreenKt$AlbumScreen$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ List $filteredSongs;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ List $selection;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AlbumScreenKt$AlbumScreen$1$1(List list, List list2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$selection = list;
        this.$filteredSongs = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new AlbumScreenKt$AlbumScreen$1$1(this.$selection, this.$filteredSongs, continuation, (byte) 0);
            default:
                return new AlbumScreenKt$AlbumScreen$1$1(this.$selection, this.$filteredSongs, continuation, (byte) 1);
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
                ((AlbumScreenKt$AlbumScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
            default:
                ((AlbumScreenKt$AlbumScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
        }
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        Object next2;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        List list = this.$filteredSongs;
        List list2 = this.$selection;
        switch (b) {
            case 0:
                ResultKt.throwOnFailure(obj);
                int size = list2.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i = size - 1;
                        String str = (String) list2.get(size);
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
                        if (next == null) {
                            list2.remove(str);
                        }
                        if (i < 0) {
                            break;
                        } else {
                            size = i;
                        }
                    }
                }
                break;
            default:
                ResultKt.throwOnFailure(obj);
                int size2 = list2.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i2 = size2 - 1;
                        long jLongValue = ((Number) list2.get(size2)).longValue();
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                if (((EventWithSong) next2).event.id == jLongValue) {
                                }
                            } else {
                                next2 = null;
                            }
                        }
                        if (next2 == null) {
                            list2.remove(new Long(jLongValue));
                        }
                        if (i2 < 0) {
                            break;
                        } else {
                            size2 = i2;
                        }
                    }
                }
                break;
        }
        return unit;
    }
}
