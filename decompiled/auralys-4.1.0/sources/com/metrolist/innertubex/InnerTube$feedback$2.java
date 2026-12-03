package com.metrolist.innertubex;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.view.ScrollCaptureSession;
import android.widget.Toast;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1;
import androidx.compose.foundation.gestures.DraggableNode;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1;
import androidx.compose.foundation.gestures.TrackpadScrollingLogicImpl;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter;
import androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode;
import androidx.compose.material3.SliderState;
import androidx.compose.material3.SliderState$dragScope$1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.platform.AndroidPlatformTextInputSession;
import androidx.compose.ui.platform.MotionDurationScaleImpl;
import androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2;
import androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.Velocity;
import androidx.core.provider.CallbackWrapper;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.room.RoomDatabase;
import androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1;
import androidx.room.TransactionElement;
import coil3.ImageLoader$Builder;
import coil3.RealImageLoader$execute$result$1;
import coil3.compose.internal.UtilsKt$$ExternalSyntheticLambda0;
import coil3.size.SizeKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.dokar.quickjs.QuickJs;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.PodcastItem;
import com.metrolist.innertubex.InnerTube;
import com.metrolist.innertubex.cipher.QuickJsEngine$execute$2$invokeSuspend$$inlined$evaluate$default$1;
import com.metrolist.innertubex.models.YouTubeClient;
import com.metrolist.innertubex.models.body.FeedbackBody;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.PodcastEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.discord.DiscordRpcManager;
import com.metrolist.music.lyrics.LyricsPlusProvider$$ExternalSyntheticLambda6;
import com.metrolist.music.lyrics.LyricsProvider;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.recognition.MusicRecognitionService;
import com.metrolist.music.ui.component.TimeTransferKt$$ExternalSyntheticLambda3;
import com.metrolist.music.ui.screens.recognition.RecognitionScreenKt;
import com.metrolist.music.utils.DataStoreKt$get$1;
import com.metrolist.music.utils.SongShareCard$create$2;
import com.metrolist.music.viewmodels.OnlinePodcastViewModel;
import com.metrolist.music.viewmodels.StatsViewModel;
import com.metrolist.music.viewmodels.StatsViewModel$syncMostPlaylistsIfNeeded$1;
import com.metrolist.shazamkit.models.RecognitionStatus;
import com.yalantis.ucrop.R;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor$Key;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeReference;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingCommand;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.CombineKt;
import kotlinx.coroutines.internal.ThreadLocalElement;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.http2.Http2Connection$ReaderRunnable$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class InnerTube$feedback$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $client;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object $tokens;
    public /* synthetic */ Object L$0;
    public boolean label;
    public Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerTube$feedback$2(PodcastEntity podcastEntity, OnlinePodcastViewModel onlinePodcastViewModel, PodcastItem podcastItem, String str, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 18;
        this.L$0 = podcastEntity;
        this.this$0 = onlinePodcastViewModel;
        this.$client = podcastItem;
        this.$tokens = str;
        this.label = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$tokens;
        Object obj3 = this.$client;
        switch (b) {
            case 0:
                InnerTube$feedback$2 innerTube$feedback$2 = new InnerTube$feedback$2(this.this$0, obj3, obj2, continuation, (byte) 0);
                innerTube$feedback$2.L$0 = obj;
                return innerTube$feedback$2;
            case 1:
                InnerTube$feedback$2 innerTube$feedback$22 = new InnerTube$feedback$2((Ref$ObjectRef) obj3, (DragGestureNode) obj2, continuation, (byte) 1);
                innerTube$feedback$22.L$0 = obj;
                return innerTube$feedback$22;
            case 2:
                InnerTube$feedback$2 innerTube$feedback$23 = new InnerTube$feedback$2(this.this$0, obj3, obj2, continuation, (byte) 2);
                innerTube$feedback$23.L$0 = obj;
                return innerTube$feedback$23;
            case 3:
                InnerTube$feedback$2 innerTube$feedback$24 = new InnerTube$feedback$2(this.this$0, obj3, obj2, continuation, (byte) 3);
                innerTube$feedback$24.L$0 = obj;
                return innerTube$feedback$24;
            case 4:
                InnerTube$feedback$2 innerTube$feedback$25 = new InnerTube$feedback$2((TrackpadScrollingLogicImpl) obj3, (Ref$ObjectRef) obj2, continuation, (byte) 4);
                innerTube$feedback$25.L$0 = obj;
                return innerTube$feedback$25;
            case 5:
                InnerTube$feedback$2 innerTube$feedback$26 = new InnerTube$feedback$2(this.this$0, obj3, obj2, continuation, (byte) 5);
                innerTube$feedback$26.L$0 = obj;
                return innerTube$feedback$26;
            case 6:
                return new InnerTube$feedback$2(this.L$0, this.this$0, obj3, obj2, continuation, (byte) 6);
            case 7:
                return new InnerTube$feedback$2(this.L$0, this.this$0, obj3, obj2, continuation, (byte) 7);
            case 8:
                InnerTube$feedback$2 innerTube$feedback$27 = new InnerTube$feedback$2(this.this$0, obj3, obj2, continuation, (byte) 8);
                innerTube$feedback$27.L$0 = obj;
                return innerTube$feedback$27;
            case 9:
                InnerTube$feedback$2 innerTube$feedback$28 = new InnerTube$feedback$2(this.this$0, obj3, obj2, continuation, (byte) 9);
                innerTube$feedback$28.L$0 = obj;
                return innerTube$feedback$28;
            case 10:
                InnerTube$feedback$2 innerTube$feedback$29 = new InnerTube$feedback$2((String) obj3, (String) obj2, continuation, (byte) 10);
                innerTube$feedback$29.L$0 = obj;
                return innerTube$feedback$29;
            case 11:
                return new InnerTube$feedback$2(this.L$0, this.this$0, obj3, obj2, continuation, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new InnerTube$feedback$2(this.L$0, this.this$0, obj3, obj2, continuation, (byte) 12);
            case 13:
                return new InnerTube$feedback$2(this.L$0, this.this$0, obj3, obj2, continuation, (byte) 13);
            case 14:
                InnerTube$feedback$2 innerTube$feedback$210 = new InnerTube$feedback$2((Song) this.this$0, (String) obj3, this.label, (List) obj2, continuation);
                innerTube$feedback$210.L$0 = obj;
                return innerTube$feedback$210;
            case 15:
                return new InnerTube$feedback$2(this.label, (CoroutineScope) this.L$0, (ManagedActivityResultLauncher) this.this$0, (MutableState) obj3, (Context) obj2, continuation);
            case 16:
                InnerTube$feedback$2 innerTube$feedback$211 = new InnerTube$feedback$2(this.this$0, obj3, obj2, continuation, (byte) 16);
                innerTube$feedback$211.L$0 = obj;
                return innerTube$feedback$211;
            case 17:
                InnerTube$feedback$2 innerTube$feedback$212 = new InnerTube$feedback$2((List) obj2, (List) obj3, continuation);
                innerTube$feedback$212.L$0 = obj;
                return innerTube$feedback$212;
            case 18:
                return new InnerTube$feedback$2((PodcastEntity) this.L$0, (OnlinePodcastViewModel) this.this$0, (PodcastItem) obj3, (String) obj2, this.label, continuation);
            case 19:
                return new InnerTube$feedback$2(this.L$0, this.this$0, obj3, obj2, continuation, (byte) 19);
            case 20:
                InnerTube$feedback$2 innerTube$feedback$213 = new InnerTube$feedback$2((Ref$ObjectRef) obj3, (FlowCollector) obj2, continuation, (byte) 20);
                innerTube$feedback$213.L$0 = ((ChannelResult) obj).holder;
                return innerTube$feedback$213;
            default:
                InnerTube$feedback$2 innerTube$feedback$214 = new InnerTube$feedback$2(this.this$0, obj3, this.$tokens, continuation, (byte) 21);
                innerTube$feedback$214.L$0 = obj;
                return innerTube$feedback$214;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case 0:
                return ((InnerTube$feedback$2) create((InnerTube.SessionSnapshot) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 1:
                return ((InnerTube$feedback$2) create((Function1) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 2:
                return ((InnerTube$feedback$2) create((SliderState$dragScope$1) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 3:
                return ((InnerTube$feedback$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 4:
                return ((InnerTube$feedback$2) create((ScrollingLogic$nestedScrollScope$1) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 5:
                ((InnerTube$feedback$2) create((AndroidPlatformTextInputSession) obj, (Continuation) obj2)).invokeSuspend(unit);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            case 6:
                return ((InnerTube$feedback$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 7:
                return ((InnerTube$feedback$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 8:
                return ((InnerTube$feedback$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 9:
                return ((InnerTube$feedback$2) create((InnerTube.SessionSnapshot) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 10:
                return ((InnerTube$feedback$2) create((QuickJs) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 11:
                return ((InnerTube$feedback$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((InnerTube$feedback$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 13:
                return ((InnerTube$feedback$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 14:
                ((InnerTube$feedback$2) create((MusicDatabase) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            case 15:
                ((InnerTube$feedback$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            case 16:
                return ((InnerTube$feedback$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 17:
                return ((InnerTube$feedback$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 18:
                ((InnerTube$feedback$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            case 19:
                return ((InnerTube$feedback$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 20:
                Object obj3 = ((ChannelResult) obj).holder;
                InnerTube$feedback$2 innerTube$feedback$2 = new InnerTube$feedback$2((Ref$ObjectRef) this.$client, (FlowCollector) this.$tokens, (Continuation) obj2, (byte) 20);
                innerTube$feedback$2.L$0 = obj3;
                return innerTube$feedback$2.invokeSuspend(unit);
            default:
                return ((InnerTube$feedback$2) create((SharingCommand) obj, (Continuation) obj2)).invokeSuspend(unit);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:269:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x080d  */
    /* JADX WARN: Removed duplicated region for block: B:380:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:404:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:412:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f8  */
    /* JADX WARN: Type inference failed for: r0v95, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r1v80, types: [kotlin.ranges.IntProgression] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x0202 -> B:102:0x0206). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:272:0x06d5 -> B:273:0x06d7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:326:0x0835 -> B:327:0x0837). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:328:0x083b -> B:329:0x083e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        TypeReference typeReferenceTypeOf;
        Function1 function1;
        Object obj2;
        ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1;
        Object objOnScrollCaptureImageRequest;
        CancellableContinuationImpl cancellableContinuationImpl;
        Object objWithContext;
        Object objEvaluateInternal;
        Object objMo1450getLyricsbMdYcbs;
        Context context;
        Object objWithContext2;
        Iterator it;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        byte b = this.$r8$classId;
        byte b2 = 5;
        int i = 2;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z = true;
        ?? r10 = 1;
        ?? r102 = 1;
        Object obj3 = this.$tokens;
        Object obj4 = this.$client;
        Continuation continuation = null;
        switch (b) {
            case 0:
                InnerTube.SessionSnapshot sessionSnapshot = (InnerTube.SessionSnapshot) this.L$0;
                boolean z2 = this.label;
                if (z2) {
                    if (z2) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                InnerTube innerTube = (InnerTube) this.this$0;
                HttpClient httpClient = innerTube.httpClient;
                YouTubeClient youTubeClient = (YouTubeClient) obj4;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpRequestKt.url(httpRequestBuilder, "feedback");
                InnerTube.ytClient$default(innerTube, httpRequestBuilder, youTubeClient, sessionSnapshot, true, null, false, 24);
                httpRequestBuilder.setBody(new FeedbackBody(youTubeClient.toContext(sessionSnapshot.locale, sessionSnapshot.visitorData, sessionSnapshot.dataSyncId), (List) obj3));
                ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(FeedbackBody.class);
                try {
                    typeReferenceTypeOf = Reflection.typeOf(FeedbackBody.class);
                } catch (Throwable unused) {
                    typeReferenceTypeOf = null;
                }
                Format$$ExternalSyntheticOutline0.m(orCreateKotlinClass, false, typeReferenceTypeOf, httpRequestBuilder);
                HttpStatement httpStatementM = Format$$ExternalSyntheticOutline0.m(httpRequestBuilder, HttpMethod.Post, httpRequestBuilder, httpClient);
                this.L$0 = null;
                this.label = true;
                Object objExecute = httpStatementM.execute(this);
                return objExecute == coroutineSingletons ? coroutineSingletons : objExecute;
            case 1:
                Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) obj4;
                boolean z3 = this.label;
                if (!z3) {
                    ResultKt.throwOnFailure(obj);
                    function1 = (Function1) this.L$0;
                    obj2 = ref$ObjectRef3.element;
                    if (obj2 instanceof DragEvent.DragStopped) {
                    }
                } else {
                    if (!z3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Ref$ObjectRef ref$ObjectRef4 = (Ref$ObjectRef) this.this$0;
                    Function1 function12 = (Function1) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    Function1 function13 = function12;
                    Ref$ObjectRef ref$ObjectRef5 = ref$ObjectRef4;
                    Object objReceive = obj;
                    DragEvent dragEvent = (DragEvent) objReceive;
                    ref$ObjectRef5.element = dragEvent;
                    function1 = function13;
                    obj2 = ref$ObjectRef3.element;
                    if ((obj2 instanceof DragEvent.DragStopped) && !(obj2 instanceof DragEvent.DragCancelled)) {
                        DragEvent.DragDelta dragDelta = obj2 instanceof DragEvent.DragDelta ? (DragEvent.DragDelta) obj2 : null;
                        if (dragDelta != null) {
                            function1.invoke(dragDelta);
                        }
                        BufferedChannel bufferedChannel = ((DragGestureNode) obj3).channel;
                        if (bufferedChannel != null) {
                            this.L$0 = function1;
                            this.this$0 = ref$ObjectRef3;
                            this.label = true;
                            objReceive = bufferedChannel.receive(this);
                            if (objReceive == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            function13 = function1;
                            ref$ObjectRef5 = ref$ObjectRef3;
                            DragEvent dragEvent2 = (DragEvent) objReceive;
                            ref$ObjectRef5.element = dragEvent2;
                            function1 = function13;
                            obj2 = ref$ObjectRef3.element;
                            return obj2 instanceof DragEvent.DragStopped ? unit : unit;
                        }
                        function13 = function1;
                        ref$ObjectRef5 = ref$ObjectRef3;
                        dragEvent2 = null;
                        ref$ObjectRef5.element = dragEvent2;
                        function1 = function13;
                        obj2 = ref$ObjectRef3.element;
                        if (obj2 instanceof DragEvent.DragStopped) {
                        }
                    }
                }
            case 2:
                boolean z4 = this.label;
                if (z4) {
                    if (z4) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                SliderState$dragScope$1 sliderState$dragScope$1 = (SliderState$dragScope$1) this.L$0;
                InnerTube$feedback$2 innerTube$feedback$2 = (InnerTube$feedback$2) this.this$0;
                UtilsKt$$ExternalSyntheticLambda0 utilsKt$$ExternalSyntheticLambda0 = new UtilsKt$$ExternalSyntheticLambda0(sliderState$dragScope$1, (DraggableNode) obj4, (Orientation) obj3, b2);
                this.label = true;
                return innerTube$feedback$2.invoke(utilsKt$$ExternalSyntheticLambda0, this) == coroutineSingletons ? coroutineSingletons : unit;
            case 3:
                boolean z5 = this.label;
                if (z5) {
                    if (z5) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                DraggableNode draggableNode = (DraggableNode) this.this$0;
                Function3 function3 = draggableNode.onDragStopped;
                long jM823timesadjELrA = Velocity.m823timesadjELrA(((DragEvent.DragStopped) obj4).velocity, draggableNode.reverseDirection ? -1.0f : 1.0f);
                Orientation orientation = (Orientation) obj3;
                DraggableKt$NoOpOnDragStarted$1 draggableKt$NoOpOnDragStarted$1 = DraggableKt.NoOpOnDragStarted;
                Float f = new Float(orientation == Orientation.Vertical ? Velocity.m820getYimpl(jM823timesadjELrA) : Velocity.m819getXimpl(jM823timesadjELrA));
                this.label = true;
                return function3.invoke(coroutineScope, f, this) == coroutineSingletons ? coroutineSingletons : unit;
            case 4:
                Continuation continuation2 = null;
                Ref$ObjectRef ref$ObjectRef6 = (Ref$ObjectRef) obj3;
                TrackpadScrollingLogicImpl trackpadScrollingLogicImpl = (TrackpadScrollingLogicImpl) obj4;
                boolean z6 = this.label;
                if (!z6) {
                    ResultKt.throwOnFailure(obj);
                    ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$12 = (ScrollingLogic$nestedScrollScope$1) this.L$0;
                    long jM637toScrollValueYk_gXsc = trackpadScrollingLogicImpl.$$delegate_0.m637toScrollValueYk_gXsc(((TrackpadScrollingLogicImpl.TrackpadScrollDelta) ref$ObjectRef6.element).value);
                    ProvidableModifierLocal providableModifierLocal = trackpadScrollingLogicImpl.$$delegate_0;
                    providableModifierLocal.m637toScrollValueYk_gXsc(scrollingLogic$nestedScrollScope$12.m107scrollByWithOverscrollOzD1aCk(1, providableModifierLocal.m636toOffsetGbI52rc(jM637toScrollValueYk_gXsc)));
                    scrollingLogic$nestedScrollScope$1 = scrollingLogic$nestedScrollScope$12;
                    if (!((TrackpadScrollingLogicImpl.TrackpadScrollDelta) ref$ObjectRef6.element).isEnd) {
                    }
                } else {
                    if (!z6) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Ref$ObjectRef ref$ObjectRef7 = (Ref$ObjectRef) this.this$0;
                    ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$13 = (ScrollingLogic$nestedScrollScope$1) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$14 = scrollingLogic$nestedScrollScope$13;
                    Ref$ObjectRef ref$ObjectRef8 = ref$ObjectRef7;
                    Object objCoroutineScope = obj;
                    ref$ObjectRef8.element = objCoroutineScope;
                    TrackpadScrollingLogicImpl.TrackpadScrollDelta trackpadScrollDelta = (TrackpadScrollingLogicImpl.TrackpadScrollDelta) ref$ObjectRef6.element;
                    CallbackWrapper callbackWrapper = (CallbackWrapper) trackpadScrollingLogicImpl.callbackHandler;
                    ProvidableModifierLocal providableModifierLocal2 = trackpadScrollingLogicImpl.$$delegate_0;
                    long j = trackpadScrollDelta.timeMillis;
                    long j2 = trackpadScrollDelta.value;
                    ((VelocityTracker1D) callbackWrapper.mCallback).addDataPoint(j, Float.intBitsToFloat((int) (j2 >> 32)));
                    ((VelocityTracker1D) callbackWrapper.mExecutor).addDataPoint(j, Float.intBitsToFloat((int) (j2 & 4294967295L)));
                    TrackpadScrollingLogicImpl.TrackpadScrollDelta trackpadScrollDeltaSumOrNull = TrackpadScrollingLogicImpl.sumOrNull(trackpadScrollingLogicImpl.channel);
                    if (trackpadScrollDeltaSumOrNull != null) {
                        CallbackWrapper callbackWrapper2 = (CallbackWrapper) trackpadScrollingLogicImpl.callbackHandler;
                        long j3 = trackpadScrollDeltaSumOrNull.timeMillis;
                        long j4 = trackpadScrollDeltaSumOrNull.value;
                        ((VelocityTracker1D) callbackWrapper2.mCallback).addDataPoint(j3, Float.intBitsToFloat((int) (j4 >> 32)));
                        ((VelocityTracker1D) callbackWrapper2.mExecutor).addDataPoint(j3, Float.intBitsToFloat((int) (j4 & 4294967295L)));
                        ref$ObjectRef6 = ref$ObjectRef6;
                        ref$ObjectRef6.element = ((TrackpadScrollingLogicImpl.TrackpadScrollDelta) ref$ObjectRef6.element).plus(trackpadScrollDeltaSumOrNull);
                    }
                    providableModifierLocal2.m637toScrollValueYk_gXsc(scrollingLogic$nestedScrollScope$14.m107scrollByWithOverscrollOzD1aCk(1, providableModifierLocal2.m636toOffsetGbI52rc(providableModifierLocal2.m637toScrollValueYk_gXsc(((TrackpadScrollingLogicImpl.TrackpadScrollDelta) ref$ObjectRef6.element).value))));
                    scrollingLogic$nestedScrollScope$1 = scrollingLogic$nestedScrollScope$14;
                    z = true;
                    continuation2 = null;
                    if (!((TrackpadScrollingLogicImpl.TrackpadScrollDelta) ref$ObjectRef6.element).isEnd) {
                        BufferedChannel bufferedChannel2 = trackpadScrollingLogicImpl.channel;
                        this.L$0 = scrollingLogic$nestedScrollScope$1;
                        this.this$0 = ref$ObjectRef6;
                        this.label = z;
                        objCoroutineScope = AwaitKt.coroutineScope(new SliderState.AnonymousClass2(bufferedChannel2, continuation2, (byte) 6), this);
                        if (objCoroutineScope == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        scrollingLogic$nestedScrollScope$14 = scrollingLogic$nestedScrollScope$1;
                        ref$ObjectRef8 = ref$ObjectRef6;
                        ref$ObjectRef8.element = objCoroutineScope;
                        TrackpadScrollingLogicImpl.TrackpadScrollDelta trackpadScrollDelta2 = (TrackpadScrollingLogicImpl.TrackpadScrollDelta) ref$ObjectRef6.element;
                        CallbackWrapper callbackWrapper3 = (CallbackWrapper) trackpadScrollingLogicImpl.callbackHandler;
                        ProvidableModifierLocal providableModifierLocal22 = trackpadScrollingLogicImpl.$$delegate_0;
                        long j5 = trackpadScrollDelta2.timeMillis;
                        long j22 = trackpadScrollDelta2.value;
                        ((VelocityTracker1D) callbackWrapper3.mCallback).addDataPoint(j5, Float.intBitsToFloat((int) (j22 >> 32)));
                        ((VelocityTracker1D) callbackWrapper3.mExecutor).addDataPoint(j5, Float.intBitsToFloat((int) (j22 & 4294967295L)));
                        TrackpadScrollingLogicImpl.TrackpadScrollDelta trackpadScrollDeltaSumOrNull2 = TrackpadScrollingLogicImpl.sumOrNull(trackpadScrollingLogicImpl.channel);
                        if (trackpadScrollDeltaSumOrNull2 != null) {
                        }
                        providableModifierLocal22.m637toScrollValueYk_gXsc(scrollingLogic$nestedScrollScope$14.m107scrollByWithOverscrollOzD1aCk(1, providableModifierLocal22.m636toOffsetGbI52rc(providableModifierLocal22.m637toScrollValueYk_gXsc(((TrackpadScrollingLogicImpl.TrackpadScrollDelta) ref$ObjectRef6.element).value))));
                        scrollingLogic$nestedScrollScope$1 = scrollingLogic$nestedScrollScope$14;
                        z = true;
                        continuation2 = null;
                        if (!((TrackpadScrollingLogicImpl.TrackpadScrollDelta) ref$ObjectRef6.element).isEnd) {
                            return unit;
                        }
                    }
                }
            case 5:
                boolean z7 = this.label;
                if (!z7) {
                    ResultKt.throwOnFailure(obj);
                    RealImageLoader$execute$result$1 realImageLoader$execute$result$1 = new RealImageLoader$execute$result$1((AndroidPlatformTextInputSession) this.L$0, (Function1) this.this$0, (AndroidLegacyPlatformTextInputServiceAdapter) obj4, (LegacyAdaptingPlatformTextInputModifierNode) obj3, null, (byte) 5);
                    this.label = true;
                    if (AwaitKt.coroutineScope(realImageLoader$execute$result$1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (!z7) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2();
                return null;
            case 6:
                WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 = (WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2) obj3;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) obj4;
                Recomposer recomposer = (Recomposer) this.this$0;
                boolean z8 = this.label;
                try {
                    if (!z8) {
                        ResultKt.throwOnFailure(obj);
                        MotionDurationScaleImpl motionDurationScaleImpl = (MotionDurationScaleImpl) ((Ref$ObjectRef) this.L$0).element;
                        if (motionDurationScaleImpl != null) {
                            motionDurationScaleImpl.coroutineScope = AwaitKt.CoroutineScope(recomposer.effectCoroutineContext);
                        }
                        this.label = true;
                        Object objWithContext3 = AwaitKt.withContext(recomposer.broadcastFrameClock, new RealImageLoader$execute$result$1(recomposer, new Recomposer$runRecomposeAndApplyChanges$2(recomposer, null), Stack.getMonotonicFrameClock(getContext()), null), this);
                        if (objWithContext3 != coroutineSingletons) {
                            objWithContext3 = unit;
                        }
                        if (objWithContext3 != coroutineSingletons) {
                            objWithContext3 = unit;
                        }
                        if (objWithContext3 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (!z8) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return unit;
                } finally {
                    lifecycleOwner.getLifecycle().removeObserver(windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2);
                }
            case 7:
                boolean z9 = this.label;
                if (!z9) {
                    ResultKt.throwOnFailure(obj);
                    ComposeScrollCaptureCallback composeScrollCaptureCallback = (ComposeScrollCaptureCallback) this.L$0;
                    ScrollCaptureSession scrollCaptureSession = (ScrollCaptureSession) this.this$0;
                    Rect rect = (Rect) obj4;
                    IntRect intRect = new IntRect(rect.left, rect.top, rect.right, rect.bottom);
                    this.label = true;
                    objOnScrollCaptureImageRequest = composeScrollCaptureCallback.onScrollCaptureImageRequest(scrollCaptureSession, intRect, this);
                    if (objOnScrollCaptureImageRequest == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (!z9) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    objOnScrollCaptureImageRequest = obj;
                }
                ((Consumer) obj3).accept(ColorKt.toAndroidRect((IntRect) objOnScrollCaptureImageRequest));
                return unit;
            case 8:
                boolean z10 = this.label;
                if (!z10) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineContext.Element element = ((CoroutineScope) this.L$0).getCoroutineContext().get(ContinuationInterceptor$Key.$$INSTANCE);
                    element.getClass();
                    CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher) element;
                    RoomDatabase roomDatabase = (RoomDatabase) this.this$0;
                    CoroutineContext coroutineContextPlus = coroutineDispatcher.plus(new TransactionElement(coroutineDispatcher));
                    CoroutineContext coroutineContextPlus2 = coroutineContextPlus.plus(new ThreadLocalElement(coroutineContextPlus, roomDatabase.suspendingTransactionContext));
                    cancellableContinuationImpl = (CancellableContinuationImpl) obj4;
                    this.L$0 = cancellableContinuationImpl;
                    this.label = true;
                    objWithContext = AwaitKt.withContext(coroutineContextPlus2, (RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1) obj3, this);
                    if (objWithContext == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (!z10) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r0 = (Continuation) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    cancellableContinuationImpl = r0;
                    objWithContext = obj;
                }
                cancellableContinuationImpl.resumeWith(objWithContext);
                return unit;
            case 9:
                InnerTube.SessionSnapshot sessionSnapshot2 = (InnerTube.SessionSnapshot) this.L$0;
                boolean z11 = this.label;
                if (z11) {
                    if (z11) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                InnerTube innerTube2 = (InnerTube) this.this$0;
                HttpClient httpClient2 = innerTube2.httpClient;
                HttpRequestBuilder httpRequestBuilder2 = new HttpRequestBuilder();
                HttpMethod httpMethod = HttpMethod.Post;
                httpRequestBuilder2.setMethod(httpMethod);
                HttpRequestKt.url(httpRequestBuilder2, "https://music.youtube.com/playlist_image_upload/playlist_custom_thumbnail");
                InnerTube.ytClient$default(innerTube2, httpRequestBuilder2, (YouTubeClient) obj4, sessionSnapshot2, true, null, false, 24);
                UtilsKt.header(httpRequestBuilder2, "X-Goog-Upload-Command", "start");
                UtilsKt.header(httpRequestBuilder2, "X-Goog-Upload-Protocol", "resumable");
                UtilsKt.header(httpRequestBuilder2, "X-Goog-Upload-Header-Content-Length", String.valueOf(((byte[]) obj3).length));
                httpRequestBuilder2.setMethod(httpMethod);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder2, httpClient2);
                this.L$0 = null;
                this.label = true;
                Object objExecute2 = httpStatement.execute(this);
                return objExecute2 == coroutineSingletons ? coroutineSingletons : objExecute2;
            case 10:
                QuickJs quickJs = (QuickJs) this.L$0;
                boolean z12 = this.label;
                if (!z12) {
                    ResultKt.throwOnFailure(obj);
                    String strTrimIndent = StringsKt__IndentKt.trimIndent("\n                (function() {\n                  const value = " + ((String) obj4) + "(" + ((String) obj3) + ");\n                  if (value == null) return null;\n                  const text = String(value);\n                  return text.length <= 262144 ? text : null;\n                })()\n                ");
                    this.L$0 = null;
                    this.this$0 = quickJs;
                    this.label = true;
                    objEvaluateInternal = quickJs.evaluateInternal(strTrimIndent, "main.js", false, this);
                    if (objEvaluateInternal == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (!z12) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    quickJs = (QuickJs) this.this$0;
                    ResultKt.throwOnFailure(obj);
                    objEvaluateInternal = obj;
                }
                return SizeKt.castValueOr(objEvaluateInternal, Reflection.nullableTypeOf(String.class), new QuickJsEngine$execute$2$invokeSuspend$$inlined$evaluate$default$1(quickJs, r10 == true ? 1 : 0));
            case 11:
                MediaMetadata mediaMetadata = (MediaMetadata) obj4;
                boolean z13 = this.label;
                if (!z13) {
                    ResultKt.throwOnFailure(obj);
                    LyricsProvider lyricsProvider = (LyricsProvider) this.L$0;
                    Context context2 = (Context) ((ImageLoader$Builder) this.this$0).application;
                    String str = mediaMetadata.id;
                    String str2 = (String) obj3;
                    String strJoinToString$default = CollectionsKt.joinToString$default(mediaMetadata.artists, null, null, null, new LyricsPlusProvider$$ExternalSyntheticLambda6(b2), 31);
                    int i2 = mediaMetadata.duration;
                    MediaMetadata.Album album = mediaMetadata.album;
                    String str3 = album != null ? album.title : null;
                    this.label = true;
                    objMo1450getLyricsbMdYcbs = lyricsProvider.mo1450getLyricsbMdYcbs(context2, str, str2, strJoinToString$default, i2, str3, this);
                    if (objMo1450getLyricsbMdYcbs == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (!z13) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    objMo1450getLyricsbMdYcbs = ((Result) obj).value;
                }
                return new Result(objMo1450getLyricsbMdYcbs);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                MutableState mutableState = (MutableState) obj3;
                State state = (State) obj4;
                SnapshotStateMap snapshotStateMap = (SnapshotStateMap) this.L$0;
                MutableState mutableState2 = (MutableState) this.this$0;
                boolean z14 = this.label;
                if (!z14) {
                    ResultKt.throwOnFailure(obj);
                    if (((List) mutableState2.getValue()).isEmpty()) {
                        return unit;
                    }
                    PersistentHashMap persistentHashMap = snapshotStateMap.getReadable$runtime().map;
                    int iIntValue = ((Number) state.getValue()).intValue() - 3;
                    int i3 = iIntValue >= 0 ? iIntValue : 0;
                    int iIntValue2 = ((Number) state.getValue()).intValue() + 3;
                    int size = ((List) mutableState2.getValue()).size() - 1;
                    if (iIntValue2 > size) {
                        iIntValue2 = size;
                    }
                    ?? intRange = new IntRange(i3, iIntValue2, 1);
                    if ((intRange instanceof Collection) && ((Collection) intRange).isEmpty()) {
                        return unit;
                    }
                    Iterator it2 = intRange.iterator();
                    while (((IntProgressionIterator) it2).hasNext) {
                        if (!persistentHashMap.containsKey(new Integer(((IntIterator) it2).nextInt()))) {
                            mutableState.setValue(Boolean.TRUE);
                            SafeFlow safeFlowSnapshotFlow = Stack.snapshotFlow(new Http2Connection$ReaderRunnable$$ExternalSyntheticLambda0(snapshotStateMap, i3, iIntValue2, r102 == true ? 1 : 0));
                            DiscordRpcManager.C01441 c01441 = new DiscordRpcManager.C01441(i, continuation, (byte) 7);
                            this.label = true;
                            if (StateFlowKt.first(safeFlowSnapshotFlow, c01441, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    }
                    return unit;
                }
                if (!z14) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 13:
                Context context3 = (Context) this.L$0;
                boolean z15 = this.label;
                try {
                    if (!z15) {
                        ResultKt.throwOnFailure(obj);
                        context3.getClass();
                        this.label = true;
                        context = context3;
                        try {
                            objWithContext2 = AwaitKt.withContext(Dispatchers.Default, new SongShareCard$create$2((String) this.this$0, context3, (String) obj4, (String) obj3, null), this);
                            if (objWithContext2 == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } catch (Exception e) {
                            e = e;
                            String message = e.getMessage();
                            if (message == null) {
                                message = "Failed";
                            }
                            Toast.makeText(context, message, 0).show();
                            return unit;
                        }
                    } else {
                        if (!z15) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        objWithContext2 = obj;
                        context = context3;
                    }
                    context.getClass();
                    Uri uriSaveBitmapAsFile = com.metrolist.music.utils.UtilsKt.saveBitmapAsFile(context, (Bitmap) objWithContext2, "auralys_card_" + System.currentTimeMillis());
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/png");
                    intent.putExtra("android.intent.extra.STREAM", uriSaveBitmapAsFile);
                    intent.addFlags(1);
                    context.startActivity(Intent.createChooser(intent, context.getString(R.string.share_song_card)).addFlags(WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE));
                    return unit;
                } catch (Exception e2) {
                    e = e2;
                    context = context3;
                }
            case 14:
                MusicDatabase musicDatabase = (MusicDatabase) this.L$0;
                ResultKt.throwOnFailure(obj);
                Song song = (Song) this.this$0;
                SongEntity songEntityCopy$default = SongEntity.copy$default(song.song, (String) obj4, 0, null, null, null, false, null, null, null, null, null, 0, false, false, false, null, 134217725);
                musicDatabase.getClass();
                musicDatabase.$$delegate_0.update(songEntityCopy$default);
                if (this.label) {
                    List<String> list = (List) obj3;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (String str4 : list) {
                        ArtistEntity artistEntityArtistByName = musicDatabase.artistByName(str4);
                        if (artistEntityArtistByName == null) {
                            artistEntityArtistByName = new ArtistEntity(CollectionsKt__IterablesKt.generateLocalId("LA"), str4, null, null, null, false, null, 444);
                        }
                        arrayList.add(artistEntityArtistByName);
                    }
                    musicDatabase.replaceSongArtists(song.song.id, arrayList);
                }
                return unit;
            case 15:
                ResultKt.throwOnFailure(obj);
                if (this.label && (MusicRecognitionService.recognitionStatus.$$delegate_0.getValue() instanceof RecognitionStatus.Ready)) {
                    RecognitionScreenKt.RecognitionScreen$startRecognition((CoroutineScope) this.L$0, (ManagedActivityResultLauncher) this.this$0, (MutableState) obj4, (Context) obj3);
                }
                return unit;
            case 16:
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                boolean z16 = this.label;
                if (!z16) {
                    ResultKt.throwOnFailure(obj);
                    if (((Number) ((MutableState) obj4).getValue()).intValue() != 3) {
                        return unit;
                    }
                    if (AwaitKt.isActive(coroutineScope2)) {
                    }
                } else {
                    if (!z16) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    ((ParcelableSnapshotMutableLongState) obj3).setLongValue(((PlayerConnection) this.this$0).getPlayerSafe().getCurrentPosition());
                    if (AwaitKt.isActive(coroutineScope2)) {
                        this.L$0 = coroutineScope2;
                        this.label = true;
                        if (AwaitKt.delay(100L, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        ((ParcelableSnapshotMutableLongState) obj3).setLongValue(((PlayerConnection) this.this$0).getPlayerSafe().getCurrentPosition());
                        if (AwaitKt.isActive(coroutineScope2)) {
                            return unit;
                        }
                    }
                }
            case 17:
                CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                boolean z17 = this.label;
                if (!z17) {
                    ResultKt.throwOnFailure(obj);
                    List<PlaylistItem> list2 = (List) obj3;
                    List list3 = (List) obj4;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    for (PlaylistItem playlistItem : list2) {
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        arrayList2.add(AwaitKt.launch$default(coroutineScope3, DefaultIoScheduler.INSTANCE, null, new DataStoreKt$get$1((Object) playlistItem, (Object) list3, continuation, (byte) 25), 2));
                    }
                    it = arrayList2.iterator();
                } else {
                    if (!z17) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = (Iterator) this.this$0;
                    ResultKt.throwOnFailure(obj);
                }
                while (it.hasNext()) {
                    Job job = (Job) it.next();
                    this.L$0 = null;
                    this.this$0 = it;
                    this.label = true;
                    if (job.join(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return unit;
            case 18:
                boolean z18 = this.label;
                PodcastItem podcastItem = (PodcastItem) obj4;
                OnlinePodcastViewModel onlinePodcastViewModel = (OnlinePodcastViewModel) this.this$0;
                MusicDatabase musicDatabase2 = onlinePodcastViewModel.database;
                ResultKt.throwOnFailure(obj);
                Timber.Forest.getClass();
                ConnectionPool.d(new Object[0]);
                PodcastEntity podcastEntity = (PodcastEntity) this.L$0;
                if (podcastEntity != null) {
                    PodcastEntity podcastEntity2 = podcastEntity.toggleBookmark();
                    Objects.toString(podcastEntity2.bookmarkedAt);
                    ConnectionPool.d(new Object[0]);
                    musicDatabase2.getClass();
                    musicDatabase2.$$delegate_0.update(podcastEntity2);
                } else {
                    String str5 = podcastItem.id;
                    String str6 = podcastItem.title;
                    Artist artist = podcastItem.author;
                    PodcastEntity podcastEntity3 = new PodcastEntity(str5, str6, artist != null ? artist.name : null, podcastItem.thumbnail, (String) obj3, LocalDateTime.now(), 448);
                    ConnectionPool.d(new Object[0]);
                    musicDatabase2.getClass();
                    Boxing.boxLong(musicDatabase2.$$delegate_0.insert(podcastEntity3));
                }
                ConnectionPool.d(new Object[0]);
                onlinePodcastViewModel.syncUtils.savePodcast(podcastItem.id, z18);
                return unit;
            case 19:
                StatsViewModel statsViewModel = (StatsViewModel) this.L$0;
                boolean z19 = this.label;
                try {
                    if (!z19) {
                        ResultKt.throwOnFailure(obj);
                        MusicDatabase musicDatabase3 = statsViewModel.database;
                        this.label = true;
                        if (musicDatabase3.$$delegate_0.transferSongStats((String) this.this$0, (String) obj4, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (!z19) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(statsViewModel);
                    DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                    AwaitKt.launch$default(viewModelScope, DefaultIoScheduler.INSTANCE, null, new StatsViewModel$syncMostPlaylistsIfNeeded$1(statsViewModel, true, null), 2);
                    ((TimeTransferKt$$ExternalSyntheticLambda3) obj3).invoke();
                    return unit;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return unit;
                }
            case 20:
                Object obj5 = this.L$0;
                boolean z20 = this.label;
                if (!z20) {
                    ResultKt.throwOnFailure(obj);
                    ref$ObjectRef = (Ref$ObjectRef) obj4;
                    boolean z21 = obj5 instanceof ChannelResult.Failed;
                    if (!z21) {
                        ref$ObjectRef.element = obj5;
                    }
                    FlowCollector flowCollector = (FlowCollector) obj3;
                    if (!z21) {
                        return unit;
                    }
                    Throwable thM1902exceptionOrNullimpl = ChannelResult.m1902exceptionOrNullimpl(obj5);
                    if (thM1902exceptionOrNullimpl != null) {
                        throw thM1902exceptionOrNullimpl;
                    }
                    Object obj6 = ref$ObjectRef.element;
                    if (obj6 != null) {
                        if (obj6 == CombineKt.NULL) {
                            obj6 = null;
                        }
                        this.L$0 = null;
                        this.this$0 = ref$ObjectRef;
                        this.label = true;
                        if (flowCollector.emit(obj6, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        ref$ObjectRef2 = ref$ObjectRef;
                    }
                    ref$ObjectRef.element = CombineKt.DONE;
                    return unit;
                }
                if (!z20) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ref$ObjectRef2 = (Ref$ObjectRef) this.this$0;
                ResultKt.throwOnFailure(obj);
                ref$ObjectRef = ref$ObjectRef2;
                ref$ObjectRef.element = CombineKt.DONE;
                return unit;
            default:
                StateFlowImpl stateFlowImpl = (StateFlowImpl) obj4;
                SharingCommand sharingCommand = (SharingCommand) this.L$0;
                boolean z22 = this.label;
                if (!z22) {
                    ResultKt.throwOnFailure(obj);
                    int iOrdinal = sharingCommand.ordinal();
                    if (iOrdinal == 0) {
                        Flow flow = (Flow) this.this$0;
                        this.L$0 = null;
                        this.label = true;
                        return flow.collect(stateFlowImpl, this) == coroutineSingletons ? coroutineSingletons : unit;
                    }
                    if (iOrdinal == 1) {
                        return unit;
                    }
                    if (iOrdinal == 2) {
                        if (obj3 == StateFlowKt.NO_VALUE) {
                            throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
                        }
                        stateFlowImpl.setValue(obj3);
                        return unit;
                    }
                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                } else {
                    if (z22) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerTube$feedback$2(Song song, String str, boolean z, List list, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 14;
        this.this$0 = song;
        this.$client = str;
        this.label = z;
        this.$tokens = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ InnerTube$feedback$2(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.L$0 = obj;
        this.this$0 = obj2;
        this.$client = obj3;
        this.$tokens = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ InnerTube$feedback$2(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = obj;
        this.$client = obj2;
        this.$tokens = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ InnerTube$feedback$2(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$client = obj;
        this.$tokens = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerTube$feedback$2(List list, List list2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 17;
        this.$tokens = list;
        this.$client = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerTube$feedback$2(boolean z, CoroutineScope coroutineScope, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, Context context, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 15;
        this.label = z;
        this.L$0 = coroutineScope;
        this.this$0 = managedActivityResultLauncher;
        this.$client = mutableState;
        this.$tokens = context;
    }
}
