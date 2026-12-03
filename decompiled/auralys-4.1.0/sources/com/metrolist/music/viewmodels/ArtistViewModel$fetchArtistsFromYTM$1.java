package com.metrolist.music.viewmodels;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.YouTube$resolveArtistIdMap$9;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.EpisodeItem;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.PodcastItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.YTItem;
import com.metrolist.innertube.pages.ArtistItemsPage;
import com.metrolist.innertube.pages.ArtistPage;
import com.metrolist.innertube.pages.ArtistSection;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.utils.DataStoreKt$get$2;
import com.metrolist.music.utils.UtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.HexFormatKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class ArtistViewModel$fetchArtistsFromYTM$1 extends SuspendLambda implements Function2 {
    public Object L$0;
    public ArtistViewModel L$1;
    public ArtistPage L$2;
    public ArrayList L$4;
    public Ref$ObjectRef L$5;
    public boolean Z$0;
    public boolean Z$1;
    public boolean Z$2;
    public byte label;
    public final /* synthetic */ ArtistViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtistViewModel$fetchArtistsFromYTM$1(ArtistViewModel artistViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = artistViewModel;
    }

    public static final Artist invokeSuspend$lambda$0$resolve(Artist artist, Map map) {
        String str;
        return (artist.id != null || (str = (String) map.get(artist.name)) == null) ? artist : Artist.copy$default(artist, str);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ArtistViewModel$fetchArtistsFromYTM$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ArtistViewModel$fetchArtistsFromYTM$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x033e, code lost:
    
        r5 = ((com.metrolist.innertube.pages.ArtistSection) kotlin.collections.CollectionsKt.first((java.util.List) r6)).moreEndpoint;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0346, code lost:
    
        if (r5 == null) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0348, code lost:
    
        r7 = kotlinx.coroutines.Dispatchers.Default;
        r7 = kotlinx.coroutines.scheduling.DefaultIoScheduler.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0350, code lost:
    
        r8 = new com.metrolist.music.playback.MusicService$startRadioSeamlessly$1$1$relatedPage$1(r5, null, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0353, code lost:
    
        r22.L$0 = r12;
        r22.L$1 = r2;
        r22.L$2 = r11;
        r22.L$4 = r6;
        r22.L$5 = r4;
        r22.Z$0 = r10;
        r22.Z$1 = r3;
        r22.Z$2 = r1;
        r22.label = 3;
        r0 = kotlinx.coroutines.AwaitKt.withContext(r7, r8, r22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x036a, code lost:
    
        r7 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x036c, code lost:
    
        if (r0 != r7) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x036f, code lost:
    
        r9 = r11;
        r11 = r2;
        r2 = r3;
        r3 = r10;
        r10 = r9;
        r9 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x045e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x045f, code lost:
    
        r13 = r1;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0461, code lost:
    
        r21 = r11;
        r11 = r2;
        r2 = r3;
        r3 = r10;
        r10 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0469, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x046a, code lost:
    
        r13 = r1;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04a3 A[LOOP:3: B:217:0x049d->B:219:0x04a3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0208  */
    /* JADX WARN: Type inference failed for: r13v25, types: [java.lang.Object, kotlin.coroutines.Continuation, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v41, types: [java.lang.Object, kotlinx.coroutines.flow.StateFlowImpl] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean zBooleanValue;
        Object objM998artistgIAlus;
        boolean z;
        boolean z2;
        Object obj2;
        ArtistPage artistPage;
        ArtistViewModel artistViewModel;
        boolean z3;
        boolean z4;
        boolean z5;
        ArtistPage artistPage2;
        ArtistViewModel artistViewModel2;
        Artist artist;
        EmptyMap emptyMap;
        ArrayList arrayList;
        Iterator it;
        Ref$ObjectRef ref$ObjectRef;
        boolean z6;
        Object obj3;
        Object obj4;
        ArtistViewModel artistViewModel3;
        Iterator it2;
        Iterator it3;
        CoroutineSingletons coroutineSingletons;
        ArrayList arrayList2;
        Object obj5;
        Throwable thM1866exceptionOrNullimpl;
        int size;
        int i;
        boolean z7;
        Object obj6;
        ArtistViewModel artistViewModel4 = this.this$0;
        Context context = artistViewModel4.context;
        byte b = this.label;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (b == 0) {
            ResultKt.throwOnFailure(obj);
            DataStore dataStore = UtilsKt.getDataStore(context);
            Preferences$Key preferences$Key = PreferenceKeysKt.HideExplicitKey;
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue2 = ((Boolean) UtilsKt.get(dataStore, preferences$Key, bool)).booleanValue();
            boolean zBooleanValue3 = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideVideoSongsKey, bool)).booleanValue();
            zBooleanValue = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideYoutubeShortsKey, bool)).booleanValue();
            YouTube youTube = YouTube.INSTANCE;
            String str = artistViewModel4.artistId;
            this.Z$0 = zBooleanValue2;
            this.Z$1 = zBooleanValue3;
            this.Z$2 = zBooleanValue;
            this.label = (byte) 1;
            objM998artistgIAlus = youTube.m998artistgIAlus(str, this);
            if (objM998artistgIAlus != coroutineSingletons2) {
                z = zBooleanValue2;
                z2 = zBooleanValue3;
            }
            return coroutineSingletons2;
        }
        if (b != 1) {
            if (b == 2) {
                z3 = this.Z$2;
                z4 = this.Z$1;
                z5 = this.Z$0;
                artistPage2 = this.L$2;
                ArtistViewModel artistViewModel5 = this.L$1;
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
                obj5 = obj;
                artistViewModel = artistViewModel5;
                artistPage = artistPage2;
                z = z5;
                z2 = z4;
                emptyMap = (Map) obj5;
                ArtistViewModel artistViewModel6 = artistViewModel;
                List list = artistPage.sections;
                int i2 = 10;
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    ArtistSection artistSection = (ArtistSection) it.next();
                    List list2 = artistSection.items;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, i2));
                    Iterator it4 = list2.iterator();
                    while (it4.hasNext()) {
                        Object objCopy$default = (YTItem) it4.next();
                        if (objCopy$default == null) {
                            it2 = it;
                            it3 = it4;
                            coroutineSingletons = coroutineSingletons2;
                        } else if (objCopy$default instanceof SongItem) {
                            SongItem songItem = (SongItem) objCopy$default;
                            List list3 = songItem.artists;
                            it2 = it;
                            it3 = it4;
                            coroutineSingletons = coroutineSingletons2;
                            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                            Iterator it5 = list3.iterator();
                            while (it5.hasNext()) {
                                arrayList4.add(invokeSuspend$lambda$0$resolve((Artist) it5.next(), emptyMap));
                            }
                            objCopy$default = SongItem.copy$default(songItem, arrayList4, null, null, 131067);
                        } else {
                            it2 = it;
                            it3 = it4;
                            coroutineSingletons = coroutineSingletons2;
                            if (objCopy$default instanceof AlbumItem) {
                                AlbumItem albumItem = (AlbumItem) objCopy$default;
                                List list4 = albumItem.artists;
                                if (list4 != null) {
                                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                                    Iterator it6 = list4.iterator();
                                    while (it6.hasNext()) {
                                        arrayList2.add(invokeSuspend$lambda$0$resolve((Artist) it6.next(), emptyMap));
                                    }
                                } else {
                                    arrayList2 = null;
                                }
                                objCopy$default = AlbumItem.copy$default(albumItem, arrayList2);
                            } else if (objCopy$default instanceof PlaylistItem) {
                                PlaylistItem playlistItem = (PlaylistItem) objCopy$default;
                                Artist artist2 = playlistItem.author;
                                objCopy$default = PlaylistItem.copy$default(playlistItem, artist2 != null ? invokeSuspend$lambda$0$resolve(artist2, emptyMap) : null, null, 4091);
                            } else if (objCopy$default instanceof EpisodeItem) {
                                EpisodeItem episodeItem = (EpisodeItem) objCopy$default;
                                Artist artist3 = episodeItem.author;
                                objCopy$default = EpisodeItem.copy$default(episodeItem, artist3 != null ? invokeSuspend$lambda$0$resolve(artist3, emptyMap) : null);
                            } else if (objCopy$default instanceof PodcastItem) {
                                PodcastItem podcastItem = (PodcastItem) objCopy$default;
                                Artist artist4 = podcastItem.author;
                                objCopy$default = PodcastItem.copy$default(podcastItem, artist4 != null ? invokeSuspend$lambda$0$resolve(artist4, emptyMap) : null);
                            }
                        }
                        arrayList3.add(objCopy$default);
                        it = it2;
                        it4 = it3;
                        coroutineSingletons2 = coroutineSingletons;
                    }
                    arrayList.add(ArtistSection.copy$default(artistSection, arrayList3));
                    it = it;
                    i2 = 10;
                }
                CoroutineSingletons coroutineSingletons3 = coroutineSingletons2;
                ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = arrayList;
                if (!arrayList.isEmpty()) {
                    List list5 = ((ArtistSection) CollectionsKt.first((List) arrayList)).items;
                    if (!list5.isEmpty()) {
                        Iterator it7 = list5.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                break;
                            }
                            YTItem yTItem = (YTItem) it7.next();
                            if ((yTItem instanceof SongItem) && ((SongItem) yTItem).duration == null) {
                                break;
                            }
                            coroutineSingletons3 = coroutineSingletons3;
                            z3 = z3;
                        }
                    }
                }
                z6 = z3;
                obj3 = null;
                obj4 = obj2;
                artistViewModel3 = artistViewModel6;
                ArtistPage artistPageCopy$default = ArtistPage.copy$default(artistPage, (List) ref$ObjectRef.element);
                List<ArtistSection> list6 = artistPageCopy$default.sections;
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
                while (r2.hasNext()) {
                }
                ArrayList arrayList6 = new ArrayList();
                size = arrayList5.size();
                i = 0;
                while (i < size) {
                }
                artistViewModel3.artistPage$delegate.setValue(ArtistPage.copy$default(artistPageCopy$default, arrayList6));
                CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(artistViewModel3);
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                ?? r13 = obj3;
                AwaitKt.launch$default(viewModelScope, DefaultIoScheduler.INSTANCE, r13, new DataStoreKt$get$2((byte) 24, (Object) artistPageCopy$default, (Object) artistViewModel3, (Continuation) r13, false), 2);
                ?? r1 = artistViewModel3._apiSubscribed;
                Boolean boolValueOf = Boolean.valueOf(artistPageCopy$default.isSubscribed);
                r1.getClass();
                r1.updateState(r13, boolValueOf);
                obj2 = obj4;
                thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(obj2);
                if (thM1866exceptionOrNullimpl != null) {
                }
                return Unit.INSTANCE;
            }
            if (b != 3) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z3 = this.Z$2;
            boolean z8 = this.Z$1;
            boolean z9 = this.Z$0;
            ref$ObjectRef = this.L$5;
            ArrayList arrayList7 = this.L$4;
            ArtistPage artistPage3 = this.L$2;
            ArtistViewModel artistViewModel7 = this.L$1;
            obj2 = this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                Object objWithContext = obj;
                try {
                    obj6 = ((Result) objWithContext).value;
                } catch (Exception e) {
                    e = e;
                    z7 = z3;
                    obj3 = null;
                }
            } catch (Exception e2) {
                e = e2;
                z6 = z3;
                obj3 = null;
                e.printStackTrace();
                obj4 = obj2;
                artistViewModel3 = artistViewModel7;
                artistPage = artistPage3;
                z = z9;
                z2 = z8;
                ArtistPage artistPageCopy$default2 = ArtistPage.copy$default(artistPage, (List) ref$ObjectRef.element);
                List<ArtistSection> list62 = artistPageCopy$default2.sections;
                ArrayList arrayList52 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list62, 10));
                while (r2.hasNext()) {
                }
                ArrayList arrayList62 = new ArrayList();
                size = arrayList52.size();
                i = 0;
                while (i < size) {
                }
                artistViewModel3.artistPage$delegate.setValue(ArtistPage.copy$default(artistPageCopy$default2, arrayList62));
                CloseableCoroutineScope viewModelScope2 = ViewModelKt.getViewModelScope(artistViewModel3);
                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                ?? r132 = obj3;
                AwaitKt.launch$default(viewModelScope2, DefaultIoScheduler.INSTANCE, r132, new DataStoreKt$get$2((byte) 24, (Object) artistPageCopy$default2, (Object) artistViewModel3, (Continuation) r132, false), 2);
                ?? r12 = artistViewModel3._apiSubscribed;
                Boolean boolValueOf2 = Boolean.valueOf(artistPageCopy$default2.isSubscribed);
                r12.getClass();
                r12.updateState(r132, boolValueOf2);
                obj2 = obj4;
                thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(obj2);
                if (thM1866exceptionOrNullimpl != null) {
                }
                return Unit.INSTANCE;
            }
            if (!(obj6 instanceof Result.Failure)) {
                List list7 = ((ArtistItemsPage) obj6).items;
                ArrayList arrayList8 = new ArrayList();
                for (Object obj7 : list7) {
                    if (obj7 instanceof SongItem) {
                        arrayList8.add(obj7);
                    }
                }
                int iMapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList8, 10));
                if (iMapCapacity < 16) {
                    iMapCapacity = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
                int size2 = arrayList8.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj8 = arrayList8.get(i3);
                    i3++;
                    SongItem songItem2 = (SongItem) obj8;
                    linkedHashMap.put(songItem2.id, songItem2.duration);
                }
                if (linkedHashMap.isEmpty()) {
                    z7 = z3;
                    obj3 = null;
                } else {
                    ArtistSection artistSection2 = (ArtistSection) CollectionsKt.first((List) arrayList7);
                    List<Object> list8 = ((ArtistSection) CollectionsKt.first((List) arrayList7)).items;
                    ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list8, 10));
                    for (Object objCopy$default2 : list8) {
                        if ((objCopy$default2 instanceof SongItem) && ((SongItem) objCopy$default2).duration == null) {
                            SongItem songItem3 = (SongItem) objCopy$default2;
                            Integer num = (Integer) linkedHashMap.get(((SongItem) objCopy$default2).id);
                            if (num == null) {
                                num = ((SongItem) objCopy$default2).duration;
                            }
                            z7 = z3;
                            obj3 = null;
                            try {
                                objCopy$default2 = SongItem.copy$default(songItem3, null, num, null, 131055);
                            } catch (Exception e3) {
                                e = e3;
                                z6 = z7;
                                e.printStackTrace();
                                obj4 = obj2;
                                artistViewModel3 = artistViewModel7;
                                artistPage = artistPage3;
                                z = z9;
                                z2 = z8;
                                ArtistPage artistPageCopy$default22 = ArtistPage.copy$default(artistPage, (List) ref$ObjectRef.element);
                                List<ArtistSection> list622 = artistPageCopy$default22.sections;
                                ArrayList arrayList522 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list622, 10));
                                while (r2.hasNext()) {
                                }
                                ArrayList arrayList622 = new ArrayList();
                                size = arrayList522.size();
                                i = 0;
                                while (i < size) {
                                }
                                artistViewModel3.artistPage$delegate.setValue(ArtistPage.copy$default(artistPageCopy$default22, arrayList622));
                                CloseableCoroutineScope viewModelScope22 = ViewModelKt.getViewModelScope(artistViewModel3);
                                DefaultScheduler defaultScheduler22 = Dispatchers.Default;
                                ?? r1322 = obj3;
                                AwaitKt.launch$default(viewModelScope22, DefaultIoScheduler.INSTANCE, r1322, new DataStoreKt$get$2((byte) 24, (Object) artistPageCopy$default22, (Object) artistViewModel3, (Continuation) r1322, false), 2);
                                ?? r122 = artistViewModel3._apiSubscribed;
                                Boolean boolValueOf22 = Boolean.valueOf(artistPageCopy$default22.isSubscribed);
                                r122.getClass();
                                r122.updateState(r1322, boolValueOf22);
                                obj2 = obj4;
                                thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(obj2);
                                if (thM1866exceptionOrNullimpl != null) {
                                }
                                return Unit.INSTANCE;
                            }
                        } else {
                            z7 = z3;
                        }
                        arrayList9.add(objCopy$default2);
                        z3 = z7;
                    }
                    z7 = z3;
                    obj3 = null;
                    ref$ObjectRef.element = CollectionsKt.plus((Iterable) CollectionsKt.drop(arrayList7, 1), (Collection) CollectionsKt__IterablesKt.listOf(ArtistSection.copy$default(artistSection2, arrayList9)));
                }
                Throwable thM1866exceptionOrNullimpl2 = Result.m1866exceptionOrNullimpl(obj6);
                if (thM1866exceptionOrNullimpl2 != null) {
                    thM1866exceptionOrNullimpl2.printStackTrace();
                }
                z6 = z7;
                obj4 = obj2;
                artistViewModel3 = artistViewModel7;
                artistPage = artistPage3;
                z = z9;
                z2 = z8;
                ArtistPage artistPageCopy$default222 = ArtistPage.copy$default(artistPage, (List) ref$ObjectRef.element);
                List<ArtistSection> list6222 = artistPageCopy$default222.sections;
                ArrayList arrayList5222 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6222, 10));
                for (ArtistSection artistSection3 : list6222) {
                    arrayList5222.add(ArtistSection.copy$default(artistSection3, HexFormatKt.filterYoutubeShorts(HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit(artistSection3.items, z), z2), z6)));
                }
                ArrayList arrayList6222 = new ArrayList();
                size = arrayList5222.size();
                i = 0;
                while (i < size) {
                    Object obj9 = arrayList5222.get(i);
                    i++;
                    if (!((ArtistSection) obj9).items.isEmpty()) {
                        arrayList6222.add(obj9);
                    }
                }
                artistViewModel3.artistPage$delegate.setValue(ArtistPage.copy$default(artistPageCopy$default222, arrayList6222));
                CloseableCoroutineScope viewModelScope222 = ViewModelKt.getViewModelScope(artistViewModel3);
                DefaultScheduler defaultScheduler222 = Dispatchers.Default;
                ?? r13222 = obj3;
                AwaitKt.launch$default(viewModelScope222, DefaultIoScheduler.INSTANCE, r13222, new DataStoreKt$get$2((byte) 24, (Object) artistPageCopy$default222, (Object) artistViewModel3, (Continuation) r13222, false), 2);
                ?? r1222 = artistViewModel3._apiSubscribed;
                Boolean boolValueOf222 = Boolean.valueOf(artistPageCopy$default222.isSubscribed);
                r1222.getClass();
                r1222.updateState(r13222, boolValueOf222);
                obj2 = obj4;
            }
            thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(obj2);
            if (thM1866exceptionOrNullimpl != null) {
                thM1866exceptionOrNullimpl.printStackTrace();
            }
            return Unit.INSTANCE;
        }
        zBooleanValue = this.Z$2;
        z2 = this.Z$1;
        z = this.Z$0;
        ResultKt.throwOnFailure(obj);
        objM998artistgIAlus = ((Result) obj).value;
        obj2 = objM998artistgIAlus;
        if (!(obj2 instanceof Result.Failure)) {
            artistPage = (ArtistPage) obj2;
            List list9 = artistPage.sections;
            ArrayList arrayList10 = new ArrayList();
            Iterator it8 = list9.iterator();
            while (it8.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(((ArtistSection) it8.next()).items, arrayList10);
            }
            boolean zIsEmpty = arrayList10.isEmpty();
            EmptyMap emptyMap2 = EmptyMap.INSTANCE;
            if (!zIsEmpty) {
                YouTube youTube2 = YouTube.INSTANCE;
                this.L$0 = obj2;
                this.L$1 = artistViewModel4;
                this.L$2 = artistPage;
                this.Z$0 = z;
                this.Z$1 = z2;
                this.Z$2 = zBooleanValue;
                this.label = (byte) 2;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size3 = arrayList10.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj10 = arrayList10.get(i4);
                    i4++;
                    YTItem yTItem2 = (YTItem) obj10;
                    if (yTItem2 == null) {
                        artistViewModel2 = artistViewModel4;
                    } else if (yTItem2 instanceof SongItem) {
                        List list10 = ((SongItem) yTItem2).artists;
                        ArrayList arrayList11 = new ArrayList();
                        for (Object obj11 : list10) {
                            ArtistViewModel artistViewModel8 = artistViewModel4;
                            if (((Artist) obj11).id == null) {
                                arrayList11.add(obj11);
                            }
                            artistViewModel4 = artistViewModel8;
                        }
                        artistViewModel2 = artistViewModel4;
                        int size4 = arrayList11.size();
                        int i5 = 0;
                        while (i5 < size4) {
                            Object obj12 = arrayList11.get(i5);
                            i5++;
                            linkedHashSet.add(((Artist) obj12).name);
                        }
                    } else {
                        artistViewModel2 = artistViewModel4;
                        if (yTItem2 instanceof AlbumItem) {
                            List list11 = ((AlbumItem) yTItem2).artists;
                            if (list11 != null) {
                                ArrayList arrayList12 = new ArrayList();
                                for (Object obj13 : list11) {
                                    if (((Artist) obj13).id == null) {
                                        arrayList12.add(obj13);
                                    }
                                }
                                int size5 = arrayList12.size();
                                int i6 = 0;
                                while (i6 < size5) {
                                    Object obj14 = arrayList12.get(i6);
                                    i6++;
                                    linkedHashSet.add(((Artist) obj14).name);
                                }
                            }
                        } else if (yTItem2 instanceof PlaylistItem) {
                            Artist artist5 = ((PlaylistItem) yTItem2).author;
                            if (artist5 != null && artist5.id == null) {
                                linkedHashSet.add(artist5.name);
                            }
                        } else if (yTItem2 instanceof EpisodeItem) {
                            Artist artist6 = ((EpisodeItem) yTItem2).author;
                            if (artist6 != null && artist6.id == null) {
                                linkedHashSet.add(artist6.name);
                            }
                        } else if ((yTItem2 instanceof PodcastItem) && (artist = ((PodcastItem) yTItem2).author) != null && artist.id == null) {
                            linkedHashSet.add(artist.name);
                        }
                    }
                    artistViewModel4 = artistViewModel2;
                }
                artistViewModel = artistViewModel4;
                Object objCoroutineScope = linkedHashSet.isEmpty() ? emptyMap2 : AwaitKt.coroutineScope(new YouTube$resolveArtistIdMap$9(linkedHashSet, null, (byte) 0), this);
                if (objCoroutineScope != coroutineSingletons2) {
                    z3 = zBooleanValue;
                    z4 = z2;
                    z5 = z;
                    artistPage2 = artistPage;
                    obj5 = objCoroutineScope;
                    artistPage = artistPage2;
                    z = z5;
                    z2 = z4;
                    emptyMap = (Map) obj5;
                    ArtistViewModel artistViewModel62 = artistViewModel;
                    List list12 = artistPage.sections;
                    int i22 = 10;
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list12, 10));
                    it = list12.iterator();
                    while (it.hasNext()) {
                    }
                    CoroutineSingletons coroutineSingletons32 = coroutineSingletons2;
                    ref$ObjectRef = new Ref$ObjectRef();
                    ref$ObjectRef.element = arrayList;
                    if (!arrayList.isEmpty()) {
                    }
                    z6 = z3;
                    obj3 = null;
                    obj4 = obj2;
                    artistViewModel3 = artistViewModel62;
                    ArtistPage artistPageCopy$default2222 = ArtistPage.copy$default(artistPage, (List) ref$ObjectRef.element);
                    List<ArtistSection> list62222 = artistPageCopy$default2222.sections;
                    ArrayList arrayList52222 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list62222, 10));
                    while (r2.hasNext()) {
                    }
                    ArrayList arrayList62222 = new ArrayList();
                    size = arrayList52222.size();
                    i = 0;
                    while (i < size) {
                    }
                    artistViewModel3.artistPage$delegate.setValue(ArtistPage.copy$default(artistPageCopy$default2222, arrayList62222));
                    CloseableCoroutineScope viewModelScope2222 = ViewModelKt.getViewModelScope(artistViewModel3);
                    DefaultScheduler defaultScheduler2222 = Dispatchers.Default;
                    ?? r132222 = obj3;
                    AwaitKt.launch$default(viewModelScope2222, DefaultIoScheduler.INSTANCE, r132222, new DataStoreKt$get$2((byte) 24, (Object) artistPageCopy$default2222, (Object) artistViewModel3, (Continuation) r132222, false), 2);
                    ?? r12222 = artistViewModel3._apiSubscribed;
                    Boolean boolValueOf2222 = Boolean.valueOf(artistPageCopy$default2222.isSubscribed);
                    r12222.getClass();
                    r12222.updateState(r132222, boolValueOf2222);
                    obj2 = obj4;
                }
                return coroutineSingletons2;
            }
            artistViewModel = artistViewModel4;
            z3 = zBooleanValue;
            emptyMap = emptyMap2;
            ArtistViewModel artistViewModel622 = artistViewModel;
            List list122 = artistPage.sections;
            int i222 = 10;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list122, 10));
            it = list122.iterator();
            while (it.hasNext()) {
            }
            CoroutineSingletons coroutineSingletons322 = coroutineSingletons2;
            ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = arrayList;
            if (!arrayList.isEmpty()) {
            }
            z6 = z3;
            obj3 = null;
            obj4 = obj2;
            artistViewModel3 = artistViewModel622;
            ArtistPage artistPageCopy$default22222 = ArtistPage.copy$default(artistPage, (List) ref$ObjectRef.element);
            List<ArtistSection> list622222 = artistPageCopy$default22222.sections;
            ArrayList arrayList522222 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list622222, 10));
            while (r2.hasNext()) {
            }
            ArrayList arrayList622222 = new ArrayList();
            size = arrayList522222.size();
            i = 0;
            while (i < size) {
            }
            artistViewModel3.artistPage$delegate.setValue(ArtistPage.copy$default(artistPageCopy$default22222, arrayList622222));
            CloseableCoroutineScope viewModelScope22222 = ViewModelKt.getViewModelScope(artistViewModel3);
            DefaultScheduler defaultScheduler22222 = Dispatchers.Default;
            ?? r1322222 = obj3;
            AwaitKt.launch$default(viewModelScope22222, DefaultIoScheduler.INSTANCE, r1322222, new DataStoreKt$get$2((byte) 24, (Object) artistPageCopy$default22222, (Object) artistViewModel3, (Continuation) r1322222, false), 2);
            ?? r122222 = artistViewModel3._apiSubscribed;
            Boolean boolValueOf22222 = Boolean.valueOf(artistPageCopy$default22222.isSubscribed);
            r122222.getClass();
            r122222.updateState(r1322222, boolValueOf22222);
            obj2 = obj4;
        }
        thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(obj2);
        if (thM1866exceptionOrNullimpl != null) {
        }
        return Unit.INSTANCE;
    }
}
