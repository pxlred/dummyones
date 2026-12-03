package com.metrolist.music.lyrics;

import android.content.Context;
import android.net.Uri;
import android.util.LruCache;
import coil3.ImageLoader$Builder;
import com.metrolist.music.utils.UtilsKt;
import com.metrolist.music.viewmodels.BackupRestoreViewModel;
import io.ktor.http.MimesKt$$ExternalSyntheticLambda0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class LyricsHelper$getAllLyrics$3 extends SuspendLambda implements Function2 {
    public Serializable $album;
    public final /* synthetic */ Object $allResult;
    public Object $cacheKey;
    public final /* synthetic */ Object $callback;
    public int $duration;
    public Object $mediaId;
    public final /* synthetic */ byte $r8$classId = 1;
    public Object $songArtists;
    public String $songTitle;
    public /* synthetic */ Object L$0;
    public String L$1;
    public Object L$5;
    public Object L$6;
    public Object L$9;
    public byte label;
    public final /* synthetic */ Object this$0;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.lyrics.LyricsHelper$getAllLyrics$3$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ String $album;
        public final /* synthetic */ ArrayList $allResult;
        public final /* synthetic */ MimesKt$$ExternalSyntheticLambda0 $callback;
        public final /* synthetic */ Object $callbackMutex;
        public final /* synthetic */ String $cleanedTitle;
        public final /* synthetic */ int $duration;
        public final /* synthetic */ LyricsProvider $lyricsPlusProvider;
        public final /* synthetic */ String $mediaId;
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ String $songArtists;
        public boolean label;
        public final /* synthetic */ ImageLoader$Builder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(LyricsProvider lyricsProvider, ImageLoader$Builder imageLoader$Builder, String str, String str2, String str3, int i, String str4, Object obj, ArrayList arrayList, MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda0, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$lyricsPlusProvider = lyricsProvider;
            this.this$0 = imageLoader$Builder;
            this.$mediaId = str;
            this.$cleanedTitle = str2;
            this.$songArtists = str3;
            this.$duration = i;
            this.$album = str4;
            this.$callbackMutex = obj;
            this.$allResult = arrayList;
            this.$callback = mimesKt$$ExternalSyntheticLambda0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    return new AnonymousClass2(this.$lyricsPlusProvider, this.this$0, this.$mediaId, this.$cleanedTitle, this.$songArtists, this.$duration, this.$album, this.$callbackMutex, this.$allResult, this.$callback, continuation, (byte) 0);
                default:
                    return new AnonymousClass2(this.$lyricsPlusProvider, this.this$0, this.$mediaId, this.$cleanedTitle, this.$songArtists, this.$duration, this.$album, this.$callbackMutex, this.$allResult, this.$callback, continuation, (byte) 1);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
            }
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            Object obj2 = Unit.INSTANCE;
            ImageLoader$Builder imageLoader$Builder = this.this$0;
            Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
            switch (b) {
                case 0:
                    boolean z = this.label;
                    try {
                        if (!z) {
                            ResultKt.throwOnFailure(obj);
                            final LyricsProvider lyricsProvider = this.$lyricsPlusProvider;
                            Context context = (Context) imageLoader$Builder.application;
                            String str = this.$mediaId;
                            String str2 = this.$cleanedTitle;
                            String str3 = this.$songArtists;
                            int i = this.$duration;
                            String str4 = this.$album;
                            final Object obj4 = this.$callbackMutex;
                            final ArrayList arrayList = this.$allResult;
                            final MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda0 = this.$callback;
                            final byte b2 = 0;
                            Function1 function1 = new Function1() { // from class: com.metrolist.music.lyrics.LyricsHelper$getAllLyrics$3$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    switch (b2) {
                                        case 0:
                                            LyricsProvider lyricsProvider2 = lyricsProvider;
                                            Object obj6 = obj4;
                                            ArrayList arrayList2 = arrayList;
                                            MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda02 = mimesKt$$ExternalSyntheticLambda0;
                                            LyricsUtils lyricsUtils = LyricsUtils.INSTANCE;
                                            LyricsResult lyricsResult = new LyricsResult(lyricsProvider2.getName(), LyricsUtils.filterLyricsCreditLines((String) obj5));
                                            synchronized (obj6) {
                                                arrayList2.add(lyricsResult);
                                                mimesKt$$ExternalSyntheticLambda02.invoke(lyricsResult);
                                            }
                                            return Unit.INSTANCE;
                                        default:
                                            LyricsProvider lyricsProvider3 = lyricsProvider;
                                            Object obj7 = obj4;
                                            ArrayList arrayList3 = arrayList;
                                            MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda03 = mimesKt$$ExternalSyntheticLambda0;
                                            LyricsUtils lyricsUtils2 = LyricsUtils.INSTANCE;
                                            LyricsResult lyricsResult2 = new LyricsResult(lyricsProvider3.getName(), LyricsUtils.filterLyricsCreditLines((String) obj5));
                                            synchronized (obj7) {
                                                arrayList3.add(lyricsResult2);
                                                mimesKt$$ExternalSyntheticLambda03.invoke(lyricsResult2);
                                            }
                                            return Unit.INSTANCE;
                                    }
                                }
                            };
                            this.label = true;
                            if (lyricsProvider.getAllLyrics(context, str, str2, str3, i, str4, function1, this) == obj3) {
                                obj2 = obj3;
                            }
                        } else {
                            if (!z) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        return obj2;
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return obj2;
                    }
                default:
                    boolean z2 = this.label;
                    try {
                        if (!z2) {
                            ResultKt.throwOnFailure(obj);
                            final LyricsProvider lyricsProvider2 = this.$lyricsPlusProvider;
                            Context context2 = (Context) imageLoader$Builder.application;
                            String str5 = this.$mediaId;
                            String str6 = this.$cleanedTitle;
                            String str7 = this.$songArtists;
                            int i2 = this.$duration;
                            String str8 = this.$album;
                            final Object obj5 = this.$callbackMutex;
                            final ArrayList arrayList2 = this.$allResult;
                            final MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda02 = this.$callback;
                            final byte b3 = 1;
                            Function1 function12 = new Function1() { // from class: com.metrolist.music.lyrics.LyricsHelper$getAllLyrics$3$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj52) {
                                    switch (b3) {
                                        case 0:
                                            LyricsProvider lyricsProvider22 = lyricsProvider2;
                                            Object obj6 = obj5;
                                            ArrayList arrayList22 = arrayList2;
                                            MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda022 = mimesKt$$ExternalSyntheticLambda02;
                                            LyricsUtils lyricsUtils = LyricsUtils.INSTANCE;
                                            LyricsResult lyricsResult = new LyricsResult(lyricsProvider22.getName(), LyricsUtils.filterLyricsCreditLines((String) obj52));
                                            synchronized (obj6) {
                                                arrayList22.add(lyricsResult);
                                                mimesKt$$ExternalSyntheticLambda022.invoke(lyricsResult);
                                            }
                                            return Unit.INSTANCE;
                                        default:
                                            LyricsProvider lyricsProvider3 = lyricsProvider2;
                                            Object obj7 = obj5;
                                            ArrayList arrayList3 = arrayList2;
                                            MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda03 = mimesKt$$ExternalSyntheticLambda02;
                                            LyricsUtils lyricsUtils2 = LyricsUtils.INSTANCE;
                                            LyricsResult lyricsResult2 = new LyricsResult(lyricsProvider3.getName(), LyricsUtils.filterLyricsCreditLines((String) obj52));
                                            synchronized (obj7) {
                                                arrayList3.add(lyricsResult2);
                                                mimesKt$$ExternalSyntheticLambda03.invoke(lyricsResult2);
                                            }
                                            return Unit.INSTANCE;
                                    }
                                }
                            };
                            this.label = true;
                            if (lyricsProvider2.getAllLyrics(context2, str5, str6, str7, i2, str8, function12, this) == obj3) {
                                obj2 = obj3;
                            }
                        } else {
                            if (!z2) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        return obj2;
                    } catch (CancellationException e3) {
                        throw e3;
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        return obj2;
                    }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LyricsHelper$getAllLyrics$3(String str, ImageLoader$Builder imageLoader$Builder, ArrayList arrayList, String str2, String str3, String str4, int i, String str5, MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda0, Continuation continuation) {
        super(2, continuation);
        this.$songTitle = str;
        this.this$0 = imageLoader$Builder;
        this.$allResult = arrayList;
        this.$cacheKey = str2;
        this.$mediaId = str3;
        this.$songArtists = str4;
        this.$duration = i;
        this.$album = str5;
        this.$callback = mimesKt$$ExternalSyntheticLambda0;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a9  */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.Object, java.lang.String, java.lang.Throwable, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x01a2 -> B:43:0x01a6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object invokeSuspend$com$metrolist$music$lyrics$LyricsHelper$getAllLyrics$3(Object obj) {
        String strCleanTitleForSearch;
        Object objFirst;
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        String str2;
        CoroutineSingletons coroutineSingletons;
        ImageLoader$Builder imageLoader$Builder;
        CoroutineScope coroutineScope;
        byte b;
        ?? r15;
        Iterator it;
        LyricsProvider lyricsProvider;
        LyricsHelper$getAllLyrics$3 lyricsHelper$getAllLyrics$3;
        MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda0 = (MimesKt$$ExternalSyntheticLambda0) this.$callback;
        ArrayList arrayList = (ArrayList) this.$allResult;
        Object obj5 = this.this$0;
        ImageLoader$Builder imageLoader$Builder2 = (ImageLoader$Builder) obj5;
        CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
        byte b2 = this.label;
        String str3 = "LyricsPlus";
        int i = 0;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (b2 == 0) {
            ResultKt.throwOnFailure(obj);
            LyricsUtils lyricsUtils = LyricsUtils.INSTANCE;
            strCleanTitleForSearch = LyricsUtils.cleanTitleForSearch(this.$songTitle);
            LyricsHelper$special$$inlined$map$1 lyricsHelper$special$$inlined$map$1 = new LyricsHelper$special$$inlined$map$1(UtilsKt.getDataStore((Context) imageLoader$Builder2.application).getData(), imageLoader$Builder2, (byte) 1);
            this.L$0 = coroutineScope2;
            this.L$1 = strCleanTitleForSearch;
            this.label = (byte) 1;
            objFirst = StateFlowKt.first(lyricsHelper$special$$inlined$map$1, this);
            if (objFirst == coroutineSingletons2) {
                return coroutineSingletons2;
            }
        } else if (b2 == 1) {
            strCleanTitleForSearch = this.L$1;
            ResultKt.throwOnFailure(obj);
            objFirst = obj;
        } else {
            if (b2 != 2) {
                if (b2 != 3) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                lyricsHelper$getAllLyrics$3 = this;
                imageLoader$Builder = imageLoader$Builder2;
                ((LruCache) imageLoader$Builder.diskCacheLazy).put((String) lyricsHelper$getAllLyrics$3.$cacheKey, arrayList);
                return Unit.INSTANCE;
            }
            it = (Iterator) this.L$9;
            Object obj6 = this.L$6;
            LyricsProvider lyricsProvider2 = (LyricsProvider) this.L$5;
            String str4 = this.L$1;
            ResultKt.throwOnFailure(obj);
            obj4 = obj5;
            coroutineScope = coroutineScope2;
            str2 = "LyricsPlus";
            lyricsProvider = lyricsProvider2;
            imageLoader$Builder = imageLoader$Builder2;
            b = 3;
            obj3 = obj6;
            Object obj7 = null;
            CoroutineSingletons coroutineSingletons3 = coroutineSingletons2;
            str = str4;
            coroutineSingletons = coroutineSingletons3;
            r15 = obj7;
            if (it.hasNext()) {
                Job job = (Job) it.next();
                this.L$0 = coroutineScope;
                this.L$1 = str;
                this.L$5 = lyricsProvider;
                this.L$6 = obj3;
                this.L$9 = it;
                this.label = (byte) 2;
                coroutineSingletons3 = coroutineSingletons;
                obj7 = r15;
                if (job.join(this) == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                coroutineSingletons = coroutineSingletons3;
                r15 = obj7;
                if (it.hasNext()) {
                    lyricsHelper$getAllLyrics$3 = this;
                    CoroutineSingletons coroutineSingletons4 = coroutineSingletons;
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj8 = arrayList.get(i2);
                            i2++;
                            String str5 = str2;
                            if (!Intrinsics.areEqual(((LyricsResult) obj8).providerName, str5) && (i = i + 1) < 0) {
                                CollectionsKt__IterablesKt.throwCountOverflow();
                                throw r15;
                            }
                            str2 = str5;
                        }
                    }
                    int i3 = i;
                    if (lyricsProvider != null && i3 <= 2) {
                        StandaloneCoroutine standaloneCoroutineLaunch$default = AwaitKt.launch$default(coroutineScope, r15, r15, new AnonymousClass2(lyricsProvider, (ImageLoader$Builder) obj4, (String) lyricsHelper$getAllLyrics$3.$mediaId, str, (String) lyricsHelper$getAllLyrics$3.$songArtists, lyricsHelper$getAllLyrics$3.$duration, (String) lyricsHelper$getAllLyrics$3.$album, obj3, arrayList, mimesKt$$ExternalSyntheticLambda0, null, (byte) 0), b);
                        lyricsHelper$getAllLyrics$3 = this;
                        lyricsHelper$getAllLyrics$3.L$0 = r15;
                        lyricsHelper$getAllLyrics$3.L$1 = r15;
                        lyricsHelper$getAllLyrics$3.L$5 = r15;
                        lyricsHelper$getAllLyrics$3.L$6 = r15;
                        lyricsHelper$getAllLyrics$3.L$9 = r15;
                        lyricsHelper$getAllLyrics$3.label = b;
                        if (standaloneCoroutineLaunch$default.join(lyricsHelper$getAllLyrics$3) == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                    }
                    ((LruCache) imageLoader$Builder.diskCacheLazy).put((String) lyricsHelper$getAllLyrics$3.$cacheKey, arrayList);
                    return Unit.INSTANCE;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj9 : (List) objFirst) {
            if (((LyricsProvider) obj9).isEnabled((Context) imageLoader$Builder2.application)) {
                arrayList2.add(obj9);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj10 = arrayList2.get(i4);
            i4++;
            if (!((LyricsProvider) obj10).getName().equals("LyricsPlus")) {
                arrayList3.add(obj10);
            }
        }
        int size3 = arrayList2.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                obj2 = null;
                break;
            }
            obj2 = arrayList2.get(i5);
            i5++;
            if (((LyricsProvider) obj2).getName().equals("LyricsPlus")) {
                break;
            }
        }
        LyricsProvider lyricsProvider3 = (LyricsProvider) obj2;
        obj3 = new Object();
        ImageLoader$Builder imageLoader$Builder3 = (ImageLoader$Builder) obj5;
        String str6 = (String) this.$mediaId;
        String str7 = (String) this.$songArtists;
        int i6 = this.$duration;
        String str8 = (String) this.$album;
        obj4 = obj5;
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        int size4 = arrayList3.size();
        int i7 = 0;
        while (i7 < size4) {
            ArrayList arrayList5 = arrayList4;
            CoroutineSingletons coroutineSingletons5 = coroutineSingletons2;
            String str9 = str8;
            ArrayList arrayList6 = arrayList3;
            String str10 = str3;
            ImageLoader$Builder imageLoader$Builder4 = imageLoader$Builder3;
            String str11 = str6;
            String str12 = strCleanTitleForSearch;
            arrayList5.add(AwaitKt.launch$default(coroutineScope2, null, null, new AnonymousClass2((LyricsProvider) arrayList3.get(i7), imageLoader$Builder4, str11, str12, str7, i6, str9, obj3, arrayList, mimesKt$$ExternalSyntheticLambda0, null, (byte) 1), 3));
            arrayList4 = arrayList5;
            str6 = str11;
            strCleanTitleForSearch = str12;
            str8 = str9;
            imageLoader$Builder2 = imageLoader$Builder2;
            i7++;
            size4 = size4;
            str3 = str10;
            coroutineSingletons2 = coroutineSingletons5;
            imageLoader$Builder3 = imageLoader$Builder4;
            arrayList3 = arrayList6;
        }
        str = strCleanTitleForSearch;
        str2 = str3;
        coroutineSingletons = coroutineSingletons2;
        imageLoader$Builder = imageLoader$Builder2;
        coroutineScope = coroutineScope2;
        b = 3;
        r15 = 0;
        it = arrayList4.iterator();
        lyricsProvider = lyricsProvider3;
        if (it.hasNext()) {
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$callback;
        Object obj3 = this.$allResult;
        Object obj4 = this.this$0;
        switch (b) {
            case 0:
                LyricsHelper$getAllLyrics$3 lyricsHelper$getAllLyrics$3 = new LyricsHelper$getAllLyrics$3(this.$songTitle, (ImageLoader$Builder) obj4, (ArrayList) obj3, (String) this.$cacheKey, (String) this.$mediaId, (String) this.$songArtists, this.$duration, (String) this.$album, (MimesKt$$ExternalSyntheticLambda0) obj2, continuation);
                lyricsHelper$getAllLyrics$3.L$0 = obj;
                return lyricsHelper$getAllLyrics$3;
            default:
                LyricsHelper$getAllLyrics$3 lyricsHelper$getAllLyrics$32 = new LyricsHelper$getAllLyrics$3((Context) obj4, (Uri) obj3, (BackupRestoreViewModel) obj2, continuation);
                lyricsHelper$getAllLyrics$32.L$0 = obj;
                return lyricsHelper$getAllLyrics$32;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
        }
        return ((LyricsHelper$getAllLyrics$3) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 1804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.metrolist.music.lyrics.LyricsHelper$getAllLyrics$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LyricsHelper$getAllLyrics$3(Context context, Uri uri, BackupRestoreViewModel backupRestoreViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = context;
        this.$allResult = uri;
        this.$callback = backupRestoreViewModel;
    }
}
