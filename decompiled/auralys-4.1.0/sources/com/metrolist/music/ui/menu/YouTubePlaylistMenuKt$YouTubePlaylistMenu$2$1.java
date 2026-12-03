package com.metrolist.music.ui.menu;

import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.pages.PlaylistPage;
import com.metrolist.music.db.DatabaseDao$$ExternalSyntheticLambda0;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.models.MediaMetadata;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.HexFormatKt;
import kotlin.text.StringsKt__IndentKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class YouTubePlaylistMenuKt$YouTubePlaylistMenu$2$1 extends SuspendLambda implements Function1 {
    public final /* synthetic */ MusicDatabase $database;
    public final /* synthetic */ PlaylistItem $playlist;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ List $songs;
    public ArrayList L$0;
    public byte label;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.ui.menu.YouTubePlaylistMenuKt$YouTubePlaylistMenu$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ ArrayList $allSongs;
        public final /* synthetic */ byte $r8$classId;
        public /* synthetic */ Object L$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(ArrayList arrayList, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$allSongs = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            ArrayList arrayList = this.$allSongs;
            switch (b) {
                case 0:
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(arrayList, continuation, (byte) 0);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                default:
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1(arrayList, continuation, (byte) 1);
                    anonymousClass12.L$0 = obj;
                    return anonymousClass12;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            MusicDatabase musicDatabase = (MusicDatabase) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
                case 0:
                    ((AnonymousClass1) create(musicDatabase, continuation)).invokeSuspend(unit);
                    break;
                default:
                    ((AnonymousClass1) create(musicDatabase, continuation)).invokeSuspend(unit);
                    break;
            }
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            int i = 0;
            ArrayList arrayList = this.$allSongs;
            MusicDatabase musicDatabase = (MusicDatabase) this.L$0;
            switch (b) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        musicDatabase.insert((MediaMetadata) obj2, new DatabaseDao$$ExternalSyntheticLambda0((byte) 0));
                    }
                    break;
                default:
                    ResultKt.throwOnFailure(obj);
                    int size2 = arrayList.size();
                    while (i < size2) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        musicDatabase.insert((MediaMetadata) obj3, new DatabaseDao$$ExternalSyntheticLambda0((byte) 0));
                    }
                    break;
            }
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ YouTubePlaylistMenuKt$YouTubePlaylistMenu$2$1(List list, MusicDatabase musicDatabase, PlaylistItem playlistItem, Continuation continuation, byte b) {
        super(1, continuation);
        this.$r8$classId = b;
        this.$songs = list;
        this.$database = musicDatabase;
        this.$playlist = playlistItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new YouTubePlaylistMenuKt$YouTubePlaylistMenu$2$1(this.$songs, this.$database, this.$playlist, continuation, (byte) 0);
            default:
                return new YouTubePlaylistMenuKt$YouTubePlaylistMenu$2$1(this.$songs, this.$database, this.$playlist, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Continuation continuation = (Continuation) obj;
        switch (b) {
        }
        return ((YouTubePlaylistMenuKt$YouTubePlaylistMenu$2$1) create(continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0084 A[LOOP:1: B:33:0x007e->B:35:0x0084, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2 A[LOOP:0: B:41:0x00b0->B:42:0x00b2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012d A[LOOP:3: B:73:0x0127->B:75:0x012d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015b A[LOOP:2: B:81:0x0159->B:82:0x015b, LOOP_END] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM1025playlistgIAlus;
        Object objCompletedLibrary;
        Iterator it;
        AnonymousClass1 anonymousClass1;
        ArrayList arrayList;
        Collection collection;
        int size;
        Object objM1025playlistgIAlus2;
        Object objCompletedLibrary2;
        Iterator it2;
        AnonymousClass1 anonymousClass12;
        ArrayList arrayList2;
        Collection collection2;
        int size2;
        byte b = this.$r8$classId;
        MusicDatabase musicDatabase = this.$database;
        Collection collection3 = EmptyList.INSTANCE;
        PlaylistItem playlistItem = this.$playlist;
        Collection collection4 = this.$songs;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        byte b2 = 0;
        int i = 0;
        byte b3 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                byte b4 = this.label;
                if (b4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (collection4.isEmpty()) {
                        YouTube youTube = YouTube.INSTANCE;
                        String str = playlistItem.id;
                        this.label = (byte) 1;
                        objM1025playlistgIAlus = youTube.m1025playlistgIAlus(str, this);
                        if (objM1025playlistgIAlus == coroutineSingletons) {
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection4, 10));
                    it = collection4.iterator();
                    while (it.hasNext()) {
                    }
                    anonymousClass1 = new AnonymousClass1(arrayList3, continuation, b2);
                    this.L$0 = arrayList3;
                    this.label = (byte) 3;
                    if (musicDatabase.withTransaction(anonymousClass1, this) != coroutineSingletons) {
                    }
                } else if (b4 == 1) {
                    ResultKt.throwOnFailure(obj);
                    objM1025playlistgIAlus = ((Result) obj).value;
                } else if (b4 == 2) {
                    ResultKt.throwOnFailure(obj);
                    objCompletedLibrary = ((Result) obj).value;
                    if (objCompletedLibrary instanceof Result.Failure) {
                        objCompletedLibrary = null;
                    }
                    PlaylistPage playlistPage = (PlaylistPage) objCompletedLibrary;
                    collection = playlistPage == null ? playlistPage.songs : null;
                    if (collection != null) {
                        collection3 = collection;
                    }
                    collection4 = collection3;
                    ArrayList arrayList32 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection4, 10));
                    it = collection4.iterator();
                    while (it.hasNext()) {
                        arrayList32.add(HexFormatKt.toMediaMetadata((SongItem) it.next()));
                    }
                    anonymousClass1 = new AnonymousClass1(arrayList32, continuation, b2);
                    this.L$0 = arrayList32;
                    this.label = (byte) 3;
                    if (musicDatabase.withTransaction(anonymousClass1, this) != coroutineSingletons) {
                        arrayList = arrayList32;
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        size = arrayList.size();
                        while (b2 < size) {
                        }
                    }
                } else if (b4 != 3) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ArrayList arrayList5 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    arrayList = arrayList5;
                    ArrayList arrayList42 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    size = arrayList.size();
                    while (b2 < size) {
                        arrayList42.add(((MediaMetadata) arrayList.get(b2)).id);
                        b2++;
                    }
                    break;
                }
                this.label = (byte) 2;
                objCompletedLibrary = StringsKt__IndentKt.completedLibrary(objM1025playlistgIAlus, this);
                if (objCompletedLibrary == coroutineSingletons) {
                }
                if (objCompletedLibrary instanceof Result.Failure) {
                }
                PlaylistPage playlistPage2 = (PlaylistPage) objCompletedLibrary;
                if (playlistPage2 == null) {
                }
                if (collection != null) {
                }
                collection4 = collection3;
                ArrayList arrayList322 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection4, 10));
                it = collection4.iterator();
                while (it.hasNext()) {
                }
                anonymousClass1 = new AnonymousClass1(arrayList322, continuation, b2);
                this.L$0 = arrayList322;
                this.label = (byte) 3;
                if (musicDatabase.withTransaction(anonymousClass1, this) != coroutineSingletons) {
                }
                break;
            default:
                byte b5 = this.label;
                if (b5 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (collection4.isEmpty()) {
                        YouTube youTube2 = YouTube.INSTANCE;
                        String str2 = playlistItem.id;
                        this.label = (byte) 1;
                        objM1025playlistgIAlus2 = youTube2.m1025playlistgIAlus(str2, this);
                        if (objM1025playlistgIAlus2 == coroutineSingletons) {
                        }
                    }
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection4, 10));
                    it2 = collection4.iterator();
                    while (it2.hasNext()) {
                    }
                    anonymousClass12 = new AnonymousClass1(arrayList6, continuation, b3);
                    this.L$0 = arrayList6;
                    this.label = (byte) 3;
                    if (musicDatabase.withTransaction(anonymousClass12, this) != coroutineSingletons) {
                    }
                } else if (b5 == 1) {
                    ResultKt.throwOnFailure(obj);
                    objM1025playlistgIAlus2 = ((Result) obj).value;
                } else if (b5 == 2) {
                    ResultKt.throwOnFailure(obj);
                    objCompletedLibrary2 = ((Result) obj).value;
                    if (objCompletedLibrary2 instanceof Result.Failure) {
                        objCompletedLibrary2 = null;
                    }
                    PlaylistPage playlistPage3 = (PlaylistPage) objCompletedLibrary2;
                    collection2 = playlistPage3 == null ? playlistPage3.songs : null;
                    if (collection2 != null) {
                        collection3 = collection2;
                    }
                    collection4 = collection3;
                    ArrayList arrayList62 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection4, 10));
                    it2 = collection4.iterator();
                    while (it2.hasNext()) {
                        arrayList62.add(HexFormatKt.toMediaMetadata((SongItem) it2.next()));
                    }
                    anonymousClass12 = new AnonymousClass1(arrayList62, continuation, b3);
                    this.L$0 = arrayList62;
                    this.label = (byte) 3;
                    if (musicDatabase.withTransaction(anonymousClass12, this) != coroutineSingletons) {
                        arrayList2 = arrayList62;
                        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        size2 = arrayList2.size();
                        while (i < size2) {
                        }
                    }
                } else if (b5 != 3) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    arrayList2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList72 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        arrayList72.add(((MediaMetadata) obj2).id);
                    }
                    break;
                }
                this.label = (byte) 2;
                objCompletedLibrary2 = StringsKt__IndentKt.completedLibrary(objM1025playlistgIAlus2, this);
                if (objCompletedLibrary2 == coroutineSingletons) {
                }
                if (objCompletedLibrary2 instanceof Result.Failure) {
                }
                PlaylistPage playlistPage32 = (PlaylistPage) objCompletedLibrary2;
                if (playlistPage32 == null) {
                }
                if (collection2 != null) {
                }
                collection4 = collection3;
                ArrayList arrayList622 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection4, 10));
                it2 = collection4.iterator();
                while (it2.hasNext()) {
                }
                anonymousClass12 = new AnonymousClass1(arrayList622, continuation, b3);
                this.L$0 = arrayList622;
                this.label = (byte) 3;
                if (musicDatabase.withTransaction(anonymousClass12, this) != coroutineSingletons) {
                }
                break;
        }
        return null;
    }
}
