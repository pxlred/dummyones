package coil3.compose;

import android.os.Trace;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.RepeatableSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.MarqueeModifierNode;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.TrackpadScrollingLogicImpl;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$3;
import androidx.compose.material3.SliderState;
import androidx.compose.material3.TooltipStateImpl;
import androidx.compose.material3.internal.BasicTooltipKt$anchorSemantics$1$1$1;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ProduceStateScopeImpl;
import androidx.compose.runtime.Recomposer$join$2;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.Stack;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.datastore.core.Data;
import androidx.datastore.core.DataStoreImpl;
import androidx.datastore.core.DataStoreImpl$data$1$5;
import androidx.datastore.core.DataStoreImpl$readState$2;
import androidx.datastore.core.Final;
import androidx.datastore.core.NoValueDataState;
import androidx.datastore.core.ReadException;
import androidx.datastore.core.UnInitialized;
import androidx.navigation.NavHostController;
import androidx.room.ObservedTableStates;
import androidx.room.RoomDatabase$$ExternalSyntheticLambda2;
import androidx.room.Transactor;
import androidx.room.TriggerBasedInvalidationTracker;
import androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1;
import coil3.Image;
import coil3.RealImageLoader;
import coil3.UriKt;
import coil3.compose.internal.DeferredDispatchCoroutineContext;
import coil3.compose.internal.DeferredDispatchCoroutineDispatcher;
import coil3.compose.internal.UtilsKt;
import coil3.request.ErrorResult;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_androidKt;
import coil3.request.ImageResult;
import coil3.request.SuccessResult;
import coil3.size.Precision;
import coil3.size.Scale;
import coil3.size.SizeResolver;
import coil3.transition.CrossfadeTransition;
import coil3.transition.Transition;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.google.common.base.Splitter;
import com.google.common.math.IntMath;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.ArtistItem;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.pages.AlbumPage;
import com.metrolist.innertubex.cipher.QuickJsEngine;
import com.metrolist.music.MainActivity;
import com.metrolist.music.MainActivity$handleDeepLinkIntent$6$1$1;
import com.metrolist.music.db.InternalDatabase;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.daos.SpeedDialDao_Impl;
import com.metrolist.music.db.entities.Album;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.Artist;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.db.entities.PodcastEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.db.entities.SpeedDialItem;
import com.metrolist.music.eq.EqualizerService;
import com.metrolist.music.eq.data.EQProfileRepository;
import com.metrolist.music.eq.data.EQProfileRepository$deleteProfile$2;
import com.metrolist.music.eq.data.SavedEQProfile;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.DownloadUtil;
import com.metrolist.music.playback.DownloadUtil$getDownload$$inlined$map$1;
import com.metrolist.music.playback.MusicService;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda13;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda42;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda16;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda75;
import com.metrolist.music.ui.menu.SongMenuKt$SongMenu$podcastEntity$2$1$1;
import com.metrolist.music.ui.screens.equalizer.EQState;
import com.metrolist.music.ui.screens.equalizer.EQViewModel;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.SyncUtils$executeSyncPlaylist$2;
import com.metrolist.music.viewmodels.AlbumViewModel;
import com.metrolist.music.viewmodels.AlbumViewModel$1$$ExternalSyntheticLambda0;
import com.metrolist.music.viewmodels.ArtistViewModel;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor$Key;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlin.time.InstantKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.Path;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class AsyncImagePainter extends Painter implements RememberObserver {
    public static final RoomDatabase$$ExternalSyntheticLambda2 DefaultTransform = new RoomDatabase$$ExternalSyntheticLambda2((byte) 21);
    public Input _input;
    public BlendModeColorFilter colorFilter;
    public final StateFlowImpl inputFlow;
    public boolean isRemembered;
    public Function1 onState;
    public AsyncImagePreviewHandler$Companion$Default$1 previewHandler;
    public Job rememberJob;
    public CoroutineScope scope;
    public final ReadonlyStateFlow state;
    public final StateFlowImpl stateFlow;
    public final ParcelableSnapshotMutableState painter$delegate = Stack.mutableStateOf$default(null);
    public float alpha = 1.0f;
    public long drawSize = 9205357640488583168L;
    public Function1 transform = DefaultTransform;
    public ContentScale contentScale = ContentScale.Companion.Fit;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Input {
        public final RealImageLoader imageLoader;
        public final AsyncImageModelEqualityDelegate$Companion$Default$1 modelEqualityDelegate;
        public final ImageRequest request;

        public Input(RealImageLoader realImageLoader, ImageRequest imageRequest, AsyncImageModelEqualityDelegate$Companion$Default$1 asyncImageModelEqualityDelegate$Companion$Default$1) {
            this.imageLoader = realImageLoader;
            this.request = imageRequest;
            this.modelEqualityDelegate = asyncImageModelEqualityDelegate$Companion$Default$1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Input)) {
                return false;
            }
            Input input = (Input) obj;
            if (this.imageLoader != input.imageLoader) {
                return false;
            }
            AsyncImageModelEqualityDelegate$Companion$Default$1 asyncImageModelEqualityDelegate$Companion$Default$1 = input.modelEqualityDelegate;
            AsyncImageModelEqualityDelegate$Companion$Default$1 asyncImageModelEqualityDelegate$Companion$Default$12 = this.modelEqualityDelegate;
            return Intrinsics.areEqual(asyncImageModelEqualityDelegate$Companion$Default$12, asyncImageModelEqualityDelegate$Companion$Default$1) && asyncImageModelEqualityDelegate$Companion$Default$12.equals(this.request, input.request);
        }

        public final int hashCode() {
            int iHashCode = this.imageLoader.hashCode() * 31;
            AsyncImageModelEqualityDelegate$Companion$Default$1 asyncImageModelEqualityDelegate$Companion$Default$1 = this.modelEqualityDelegate;
            return asyncImageModelEqualityDelegate$Companion$Default$1.hashCode(this.request) + ((asyncImageModelEqualityDelegate$Companion$Default$1.hashCode() + iHashCode) * 31);
        }

        public final String toString() {
            return "Input(imageLoader=" + this.imageLoader + ", request=" + this.request + ", modelEqualityDelegate=" + this.modelEqualityDelegate + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public interface State {

        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
        public final class Empty implements State {
            public static final Empty INSTANCE = new Empty();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Empty);
            }

            @Override // coil3.compose.AsyncImagePainter.State
            public final Painter getPainter() {
                return null;
            }

            public final int hashCode() {
                return -1625786264;
            }

            public final String toString() {
                return "Empty";
            }
        }

        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
        public final class Error implements State {
            public final Painter painter;
            public final ErrorResult result;

            public Error(Painter painter, ErrorResult errorResult) {
                this.painter = painter;
                this.result = errorResult;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Error)) {
                    return false;
                }
                Error error = (Error) obj;
                return Intrinsics.areEqual(this.painter, error.painter) && this.result.equals(error.result);
            }

            @Override // coil3.compose.AsyncImagePainter.State
            public final Painter getPainter() {
                return this.painter;
            }

            public final int hashCode() {
                Painter painter = this.painter;
                return this.result.hashCode() + ((painter == null ? 0 : painter.hashCode()) * 31);
            }

            public final String toString() {
                return "Error(painter=" + this.painter + ", result=" + this.result + ")";
            }
        }

        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
        public final class Loading implements State {
            public final Painter painter;

            public Loading(Painter painter) {
                this.painter = painter;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Loading) && Intrinsics.areEqual(this.painter, ((Loading) obj).painter);
            }

            @Override // coil3.compose.AsyncImagePainter.State
            public final Painter getPainter() {
                return this.painter;
            }

            public final int hashCode() {
                Painter painter = this.painter;
                if (painter == null) {
                    return 0;
                }
                return painter.hashCode();
            }

            public final String toString() {
                return "Loading(painter=" + this.painter + ")";
            }
        }

        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
        public final class Success implements State {
            public final Painter painter;
            public final SuccessResult result;

            public Success(Painter painter, SuccessResult successResult) {
                this.painter = painter;
                this.result = successResult;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Success)) {
                    return false;
                }
                Success success = (Success) obj;
                return this.painter.equals(success.painter) && this.result.equals(success.result);
            }

            @Override // coil3.compose.AsyncImagePainter.State
            public final Painter getPainter() {
                return this.painter;
            }

            public final int hashCode() {
                return this.result.hashCode() + (this.painter.hashCode() * 31);
            }

            public final String toString() {
                return "Success(painter=" + this.painter + ", result=" + this.result + ")";
            }
        }

        Painter getPainter();
    }

    public AsyncImagePainter(Input input) {
        this._input = input;
        this.inputFlow = StateFlowKt.MutableStateFlow(input);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(State.Empty.INSTANCE);
        this.stateFlow = stateFlowImplMutableStateFlow;
        this.state = StateFlowKt.asStateFlow(stateFlowImplMutableStateFlow);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyAlpha(float f) {
        this.alpha = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyColorFilter(BlendModeColorFilter blendModeColorFilter) {
        this.colorFilter = blendModeColorFilter;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public final long mo573getIntrinsicSizeNHjbRc() {
        Painter painter = getPainter();
        if (painter != null) {
            return painter.mo573getIntrinsicSizeNHjbRc();
        }
        return 9205357640488583168L;
    }

    public final Painter getPainter() {
        return (Painter) this.painter$delegate.getValue();
    }

    public final void launchJob() {
        Input input = this._input;
        if (input == null) {
            return;
        }
        CoroutineScope coroutineScope = this.scope;
        Continuation continuation = null;
        if (coroutineScope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scope");
            throw null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this, input, continuation, (byte) 0);
        CoroutineContext coroutineContext = coroutineScope.getCoroutineContext();
        int i = UtilsKt.$r8$clinit;
        CoroutineContext.Element element = coroutineContext.get(ContinuationInterceptor$Key.$$INSTANCE);
        CoroutineDispatcher coroutineDispatcher = element instanceof CoroutineDispatcher ? (CoroutineDispatcher) element : null;
        CoroutineStart coroutineStart = CoroutineStart.UNDISPATCHED;
        StandaloneCoroutine standaloneCoroutineLaunch = (coroutineDispatcher == null || coroutineDispatcher.equals(Dispatchers.Unconfined)) ? AwaitKt.launch(coroutineScope, Dispatchers.Unconfined, coroutineStart, anonymousClass1) : AwaitKt.launch(AwaitKt.CoroutineScope(new DeferredDispatchCoroutineContext(coroutineScope.getCoroutineContext())), new DeferredDispatchCoroutineDispatcher(coroutineDispatcher), coroutineStart, anonymousClass1);
        Job job = this.rememberJob;
        if (job != null) {
            job.cancel(null);
        }
        this.rememberJob = standaloneCoroutineLaunch;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onAbandoned() {
        Job job = this.rememberJob;
        if (job != null) {
            job.cancel(null);
        }
        this.rememberJob = null;
        Object painter = getPainter();
        RememberObserver rememberObserver = painter instanceof RememberObserver ? (RememberObserver) painter : null;
        if (rememberObserver != null) {
            rememberObserver.onAbandoned();
        }
        this.isRemembered = false;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void onDraw(LayoutNodeDrawScope layoutNodeDrawScope) {
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        long jMo556getSizeNHjbRc = canvasDrawScope.mo556getSizeNHjbRc();
        if (!Size.m447equalsimpl0(this.drawSize, jMo556getSizeNHjbRc)) {
            this.drawSize = jMo556getSizeNHjbRc;
        }
        Painter painter = getPainter();
        if (painter != null) {
            painter.m575drawx_KDEd0(layoutNodeDrawScope, canvasDrawScope.mo556getSizeNHjbRc(), this.alpha, this.colorFilter);
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onForgotten() {
        Job job = this.rememberJob;
        if (job != null) {
            job.cancel(null);
        }
        this.rememberJob = null;
        Object painter = getPainter();
        RememberObserver rememberObserver = painter instanceof RememberObserver ? (RememberObserver) painter : null;
        if (rememberObserver != null) {
            rememberObserver.onForgotten();
        }
        this.isRemembered = false;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onRemembered() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            Object painter = getPainter();
            RememberObserver rememberObserver = painter instanceof RememberObserver ? (RememberObserver) painter : null;
            if (rememberObserver != null) {
                rememberObserver.onRemembered();
            }
            launchJob();
            this.isRemembered = true;
        } finally {
            Trace.endSection();
        }
    }

    public final void set_input$io_coil_kt_coil3_coil_compose_core(Input input) {
        if (Intrinsics.areEqual(this._input, input)) {
            return;
        }
        this._input = input;
        if (input == null) {
            Job job = this.rememberJob;
            if (job != null) {
                job.cancel(null);
            }
            this.rememberJob = null;
        } else if (this.isRemembered) {
            launchJob();
        }
        if (input != null) {
            this.inputFlow.updateState(null, input);
        }
    }

    public final ImageRequest updateRequest(ImageRequest imageRequest, boolean z) {
        ImageRequest.Builder builderNewBuilder$default = ImageRequest.newBuilder$default(imageRequest);
        builderNewBuilder$default.target = new Splitter(imageRequest, this, (byte) 7);
        ImageRequest.Defined defined = imageRequest.defined;
        if (defined.sizeResolver == null) {
            builderNewBuilder$default.sizeResolver = SizeResolver.ORIGINAL;
        }
        if (defined.scale == null) {
            ContentScale contentScale = this.contentScale;
            int i = UtilsKt.$r8$clinit;
            builderNewBuilder$default.scale = (Intrinsics.areEqual(contentScale, ContentScale.Companion.Fit) || Intrinsics.areEqual(contentScale, ContentScale.Companion.Inside)) ? Scale.FIT : Scale.FILL;
        }
        if (defined.precision == null) {
            builderNewBuilder$default.precision = Precision.INEXACT;
        }
        if (z) {
            EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
            builderNewBuilder$default.interceptorCoroutineContext = emptyCoroutineContext;
            builderNewBuilder$default.fetcherCoroutineContext = emptyCoroutineContext;
            builderNewBuilder$default.decoderCoroutineContext = emptyCoroutineContext;
        }
        return builderNewBuilder$default.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateState(State state) {
        ImageResult imageResult;
        Painter painter;
        Function1 function1;
        StateFlowImpl stateFlowImpl = this.stateFlow;
        State state2 = (State) stateFlowImpl.getValue();
        State state3 = (State) this.transform.invoke(state);
        stateFlowImpl.setValue(state3);
        ContentScale contentScale = this.contentScale;
        if (!(state3 instanceof State.Success)) {
            if (state3 instanceof State.Error) {
                imageResult = ((State.Error) state3).result;
            }
            painter = null;
            if (painter == null) {
                painter = state3.getPainter();
            }
            this.painter$delegate.setValue(painter);
            if (state2.getPainter() != state3.getPainter()) {
                Object painter2 = state2.getPainter();
                RememberObserver rememberObserver = painter2 instanceof RememberObserver ? (RememberObserver) painter2 : null;
                if (rememberObserver != null) {
                    rememberObserver.onForgotten();
                }
                Object painter3 = state3.getPainter();
                RememberObserver rememberObserver2 = painter3 instanceof RememberObserver ? (RememberObserver) painter3 : null;
                if (rememberObserver2 != null) {
                    rememberObserver2.onRemembered();
                }
            }
            function1 = this.onState;
            if (function1 == null) {
                function1.invoke(state3);
                return;
            }
            return;
        }
        imageResult = ((State.Success) state3).result;
        Transition transitionCreate = ((Transition.Factory) UriKt.getExtra(imageResult.getRequest(), ImageRequests_androidKt.transitionFactoryKey)).create(AsyncImageKt.FakeTransitionTarget, imageResult);
        if (transitionCreate instanceof CrossfadeTransition) {
            Painter painter4 = state2.getPainter();
            if (!(state2 instanceof State.Loading)) {
                painter4 = null;
            }
            Painter painter5 = state3.getPainter();
            Path.Companion companion = Duration.Companion;
            painter = new CrossfadePainter(painter4, painter5, contentScale, InstantKt.toDuration(((CrossfadeTransition) transitionCreate).durationMillis, DurationUnit.MILLISECONDS), ((imageResult instanceof SuccessResult) && ((SuccessResult) imageResult).isPlaceholderCached) ? false : true, ((Boolean) UriKt.getExtra(imageResult.getRequest(), AsyncImageKt.preferEndFirstIntrinsicSizeKey)).booleanValue());
        } else {
            painter = null;
        }
        if (painter == null) {
        }
        this.painter$delegate.setValue(painter);
        if (state2.getPainter() != state3.getPainter()) {
        }
        function1 = this.onState;
        if (function1 == null) {
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: coil3.compose.AsyncImagePainter$launchJob$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Object $input;
        public final /* synthetic */ byte $r8$classId;
        public Object L$2;
        public byte label;
        public Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.L$2 = obj;
            this.this$0 = obj2;
            this.$input = obj3;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
        
            if (r2.delete(r1, r19) == r6) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
        
            if (r2.insert(r7, r19) == r6) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0076, code lost:
        
            return r6;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final Object invokeSuspend$com$metrolist$music$ui$menu$PlaylistMenuKt$PlaylistMenu$12$1$3$1$4$1$1(Object obj) {
            Playlist playlist = (Playlist) this.this$0;
            byte b = this.label;
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) ((androidx.compose.runtime.State) this.$input).getValue()).booleanValue();
                InternalDatabase internalDatabase = ((MusicDatabase) this.L$2).delegate;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (zBooleanValue) {
                    SpeedDialDao_Impl speedDialDao = internalDatabase.getSpeedDialDao();
                    String str = playlist.playlist.id;
                    this.label = (byte) 1;
                } else {
                    SpeedDialDao_Impl speedDialDao2 = internalDatabase.getSpeedDialDao();
                    PlaylistEntity playlistEntity = playlist.playlist;
                    SpeedDialItem speedDialItem = new SpeedDialItem(playlistEntity.id, (String) null, playlistEntity.name, (String) null, (String) null, (String) CollectionsKt.firstOrNull(playlist.getThumbnails()), "LOCAL_PLAYLIST", false, (String) null, (String) null, 1922);
                    this.label = (byte) 2;
                }
            } else {
                if (b != 1 && b != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
        
            if (r1.delete(r2, r21) == r8) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x00a3, code lost:
        
            if (r3.insert(r9, r21) == r8) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
        
            return r8;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final Object invokeSuspend$com$metrolist$music$ui$menu$SongMenuKt$SongMenu$14$1$3$1$3$1$1(Object obj) throws IOException {
            Song song = (Song) this.this$0;
            SongEntity songEntity = song.song;
            byte b = this.label;
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) ((androidx.compose.runtime.State) this.$input).getValue()).booleanValue();
                InternalDatabase internalDatabase = ((MusicDatabase) this.L$2).delegate;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (zBooleanValue) {
                    SpeedDialDao_Impl speedDialDao = internalDatabase.getSpeedDialDao();
                    String str = songEntity.id;
                    this.label = (byte) 1;
                } else {
                    SpeedDialDao_Impl speedDialDao2 = internalDatabase.getSpeedDialDao();
                    String str2 = songEntity.id;
                    String str3 = songEntity.title;
                    String strJoinToString$default = CollectionsKt.joinToString$default(song.artists, ", ", null, null, new SongMenuKt$$ExternalSyntheticLambda16((byte) 14), 30);
                    String strJoinToString$default2 = CollectionsKt.joinToString$default(song.artists, ", ", null, null, new SongMenuKt$$ExternalSyntheticLambda16((byte) 15), 30);
                    String str4 = songEntity.thumbnailUrl;
                    boolean z = songEntity.explicit;
                    AlbumEntity albumEntity = song.album;
                    SpeedDialItem speedDialItem = new SpeedDialItem(str2, (String) null, str3, strJoinToString$default, strJoinToString$default2, str4, "SONG", z, albumEntity != null ? albumEntity.id : null, albumEntity != null ? albumEntity.title : null, 258);
                    this.label = (byte) 2;
                }
            } else {
                if (b != 1 && b != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
        
            if (r6.delete(r0, r5) == r4) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
        
            if (r6.insert(r0, r5) == r4) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
        
            return r4;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final Object invokeSuspend$com$metrolist$music$ui$menu$YouTubeArtistMenuKt$YouTubeArtistMenu$1$1$1$1$3$1$1(Object obj) throws IOException {
            ArtistItem artistItem = (ArtistItem) this.this$0;
            byte b = this.label;
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) ((androidx.compose.runtime.State) this.$input).getValue()).booleanValue();
                InternalDatabase internalDatabase = ((MusicDatabase) this.L$2).delegate;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (zBooleanValue) {
                    SpeedDialDao_Impl speedDialDao = internalDatabase.getSpeedDialDao();
                    String str = artistItem.id;
                    this.label = (byte) 1;
                } else {
                    SpeedDialDao_Impl speedDialDao2 = internalDatabase.getSpeedDialDao();
                    SpeedDialItem speedDialItemFromYTItem = UuidKt.fromYTItem(artistItem);
                    this.label = (byte) 2;
                }
            } else {
                if (b != 1 && b != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
        
            if (r6.delete(r0, r5) == r4) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
        
            if (r6.insert(r0, r5) == r4) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
        
            return r4;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final Object invokeSuspend$com$metrolist$music$ui$menu$YouTubePlaylistMenuKt$YouTubePlaylistMenu$14$1$2$6$1$1(Object obj) throws IOException {
            PlaylistItem playlistItem = (PlaylistItem) this.this$0;
            byte b = this.label;
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) ((androidx.compose.runtime.State) this.$input).getValue()).booleanValue();
                InternalDatabase internalDatabase = ((MusicDatabase) this.L$2).delegate;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (zBooleanValue) {
                    SpeedDialDao_Impl speedDialDao = internalDatabase.getSpeedDialDao();
                    String str = playlistItem.id;
                    this.label = (byte) 1;
                } else {
                    SpeedDialDao_Impl speedDialDao2 = internalDatabase.getSpeedDialDao();
                    SpeedDialItem speedDialItemFromYTItem = UuidKt.fromYTItem(playlistItem);
                    this.label = (byte) 2;
                }
            } else {
                if (b != 1 && b != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:
        
            if (kotlinx.coroutines.AwaitKt.delay(500, r6) == r5) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final Object invokeSuspend$com$metrolist$music$ui$menu$YouTubeSongMenuKt$YouTubeSongMenu$11$1$3$1$3$1$1(Object obj) {
            Object objM1006feedbackgIAlus;
            SongItem songItem = (SongItem) this.L$2;
            byte b = this.label;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                ConnectionPool connectionPool = Timber.Forest;
                String str = songItem.id;
                connectionPool.getClass();
                ConnectionPool.d(new Object[0]);
                YouTube youTube = YouTube.INSTANCE;
                String str2 = songItem.historyRemoveToken;
                str2.getClass();
                List listListOf = CollectionsKt__IterablesKt.listOf(str2);
                this.label = (byte) 1;
                objM1006feedbackgIAlus = youTube.m1006feedbackgIAlus(listListOf, this);
                if (objM1006feedbackgIAlus != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (b != 1) {
                if (b != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                ((Function0) this.this$0).invoke();
                ((Function0) this.$input).invoke();
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            objM1006feedbackgIAlus = ((Result) obj).value;
            if (!(objM1006feedbackgIAlus instanceof Result.Failure)) {
                ((Boolean) objM1006feedbackgIAlus).getClass();
                Timber.Forest.getClass();
                ConnectionPool.d(new Object[0]);
            }
            if (Result.m1866exceptionOrNullimpl(objM1006feedbackgIAlus) != null) {
                Timber.Forest.getClass();
                ConnectionPool.e$1(new Object[0]);
            }
            this.label = (byte) 2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
        
            if (r6.delete(r0, r5) == r4) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
        
            if (r6.insert(r0, r5) == r4) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
        
            return r4;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final Object invokeSuspend$com$metrolist$music$ui$menu$YouTubeSongMenuKt$YouTubeSongMenu$11$1$3$1$6$1$1(Object obj) throws IOException {
            SongItem songItem = (SongItem) this.this$0;
            byte b = this.label;
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) ((androidx.compose.runtime.State) this.$input).getValue()).booleanValue();
                InternalDatabase internalDatabase = ((MusicDatabase) this.L$2).delegate;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (zBooleanValue) {
                    SpeedDialDao_Impl speedDialDao = internalDatabase.getSpeedDialDao();
                    String str = songItem.id;
                    this.label = (byte) 1;
                } else {
                    SpeedDialDao_Impl speedDialDao2 = internalDatabase.getSpeedDialDao();
                    SpeedDialItem speedDialItemFromYTItem = UuidKt.fromYTItem(songItem);
                    this.label = (byte) 2;
                }
            } else {
                if (b != 1 && b != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final Object invokeSuspend$com$metrolist$music$ui$screens$equalizer$EQViewModel$selectProfile$1(Object obj) throws Throwable {
            Object next;
            Object objM1068applyProfileIoAF18A;
            Object obj2;
            Object value;
            EQState eQState;
            String message;
            String str = (String) this.this$0;
            EQViewModel eQViewModel = (EQViewModel) this.$input;
            StateFlowImpl stateFlowImpl = eQViewModel._state;
            EQProfileRepository eQProfileRepository = eQViewModel.eqProfileRepository;
            EqualizerService equalizerService = eQViewModel.equalizerService;
            byte b = this.label;
            Unit unit = Unit.INSTANCE;
            byte b2 = 1;
            String str2 = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (str == null) {
                    equalizerService.disable();
                    this.label = (byte) 1;
                    eQProfileRepository.getClass();
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    Object objWithContext = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new EQProfileRepository$deleteProfile$2(eQProfileRepository, str2, objArr2 == true ? 1 : 0, b2), this);
                    if (objWithContext != coroutineSingletons) {
                        objWithContext = unit;
                    }
                    return objWithContext == coroutineSingletons ? coroutineSingletons : unit;
                }
                Iterator it = ((EQState) stateFlowImpl.getValue()).profiles.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((SavedEQProfile) next).id, str)) {
                        break;
                    }
                }
                SavedEQProfile savedEQProfile = (SavedEQProfile) next;
                if (savedEQProfile != null) {
                    objM1068applyProfileIoAF18A = equalizerService.m1068applyProfileIoAF18A(savedEQProfile);
                    if (!(objM1068applyProfileIoAF18A instanceof Result.Failure)) {
                        this.L$2 = objM1068applyProfileIoAF18A;
                        this.label = (byte) 2;
                        eQProfileRepository.getClass();
                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                        Object objWithContext2 = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new EQProfileRepository$deleteProfile$2(eQProfileRepository, str, objArr == true ? 1 : 0, b2), this);
                        if (objWithContext2 != coroutineSingletons) {
                            objWithContext2 = unit;
                        }
                        if (objWithContext2 != coroutineSingletons) {
                            obj2 = objM1068applyProfileIoAF18A;
                            objM1068applyProfileIoAF18A = obj2;
                        }
                    }
                }
            }
            if (b == 1) {
                ResultKt.throwOnFailure(obj);
            }
            if (b != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.L$2;
            ResultKt.throwOnFailure(obj);
            objM1068applyProfileIoAF18A = obj2;
            Throwable thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM1068applyProfileIoAF18A);
            if (thM1866exceptionOrNullimpl != null) {
                do {
                    value = stateFlowImpl.getValue();
                    eQState = (EQState) value;
                    message = thM1866exceptionOrNullimpl.getMessage();
                    if (message == null) {
                        message = "Unknown error";
                    }
                } while (!stateFlowImpl.compareAndSet(value, EQState.copy$default(eQState, null, null, null, message, 7)));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
        
            if (r2.delete(r1, r19) == r6) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
        
            if (r2.insert(r7, r19) == r6) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x006c, code lost:
        
            return r6;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final Object invokeSuspend$com$metrolist$music$ui$screens$library$LibraryPodcastsScreenKt$PodcastEpisodePlaylistMenu$5$1$1(Object obj) {
            PodcastEntity podcastEntity = (PodcastEntity) this.this$0;
            byte b = this.label;
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) ((androidx.compose.runtime.State) this.$input).getValue()).booleanValue();
                MusicDatabase musicDatabase = (MusicDatabase) this.L$2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (zBooleanValue) {
                    SpeedDialDao_Impl speedDialDao = musicDatabase.delegate.getSpeedDialDao();
                    String str = podcastEntity.id;
                    this.label = (byte) 1;
                } else {
                    SpeedDialDao_Impl speedDialDao2 = musicDatabase.delegate.getSpeedDialDao();
                    SpeedDialItem speedDialItem = new SpeedDialItem(podcastEntity.id, (String) null, podcastEntity.title, podcastEntity.author, (String) null, podcastEntity.thumbnailUrl, "PLAYLIST", false, (String) null, (String) null, 1938);
                    this.label = (byte) 2;
                }
            } else {
                if (b != 1 && b != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj2 = this.$input;
            switch (b) {
                case 0:
                    return new AnonymousClass1((AsyncImagePainter) this.this$0, (Input) obj2, continuation, (byte) 0);
                case 1:
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1((MarqueeModifierNode) obj2, continuation, (byte) 1);
                    anonymousClass1.this$0 = obj;
                    return anonymousClass1;
                case 2:
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1((Job) this.this$0, (Function2) obj2, continuation, (byte) 2);
                    anonymousClass12.L$2 = obj;
                    return anonymousClass12;
                case 3:
                    AnonymousClass1 anonymousClass13 = new AnonymousClass1((TrackpadScrollingLogicImpl) obj2, continuation, (byte) 3);
                    anonymousClass13.this$0 = obj;
                    return anonymousClass13;
                case 4:
                    return new AnonymousClass1((TextContextMenuToolbarHandlerNode) this.this$0, (TextContextMenuProvider) obj2, continuation, (byte) 4);
                case 5:
                    AnonymousClass1 anonymousClass14 = new AnonymousClass1((Function0) this.this$0, (Animatable) obj2, continuation, (byte) 5);
                    anonymousClass14.L$2 = obj;
                    return anonymousClass14;
                case 6:
                    return new AnonymousClass1((MutableStateFlow) this.this$0, (TooltipStateImpl) obj2, continuation, (byte) 6);
                case 7:
                    AnonymousClass1 anonymousClass15 = new AnonymousClass1((CoroutineContext) this.this$0, (Flow) obj2, continuation, (byte) 7);
                    anonymousClass15.L$2 = obj;
                    return anonymousClass15;
                case 8:
                    AnonymousClass1 anonymousClass16 = new AnonymousClass1((DataStoreImpl) obj2, continuation, (byte) 8);
                    anonymousClass16.this$0 = obj;
                    return anonymousClass16;
                case 9:
                    AnonymousClass1 anonymousClass17 = new AnonymousClass1((TriggerBasedInvalidationTracker) obj2, continuation, (byte) 9);
                    anonymousClass17.this$0 = obj;
                    return anonymousClass17;
                case 10:
                    return new AnonymousClass1((QuickJsEngine) obj2, continuation, (byte) 10);
                case 11:
                    return new AnonymousClass1((String) this.this$0, (NavHostController) obj2, continuation, (byte) 11);
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    return new AnonymousClass1((String) this.this$0, (MainActivity) obj2, continuation, (byte) 12);
                case 13:
                    return new AnonymousClass1((MusicService) obj2, continuation, (byte) 13);
                case 14:
                    return new AnonymousClass1((MusicDatabase) this.L$2, (Album) this.this$0, (androidx.compose.runtime.State) obj2, continuation, (byte) 14);
                case 15:
                    return new AnonymousClass1((MusicDatabase) this.L$2, (Artist) this.this$0, (androidx.compose.runtime.State) obj2, continuation, (byte) 15);
                case 16:
                    return new AnonymousClass1((MusicDatabase) this.L$2, (MediaMetadata) this.this$0, (androidx.compose.runtime.State) obj2, continuation, (byte) 16);
                case 17:
                    return new AnonymousClass1((MusicDatabase) this.L$2, (Playlist) this.this$0, (androidx.compose.runtime.State) obj2, continuation, (byte) 17);
                case 18:
                    return new AnonymousClass1((MusicDatabase) this.L$2, (Song) this.this$0, (androidx.compose.runtime.State) obj2, continuation, (byte) 18);
                case 19:
                    return new AnonymousClass1((MusicDatabase) this.L$2, (AlbumItem) this.this$0, (androidx.compose.runtime.State) obj2, continuation, (byte) 19);
                case 20:
                    return new AnonymousClass1((MusicDatabase) this.L$2, (ArtistItem) this.this$0, (androidx.compose.runtime.State) obj2, continuation, (byte) 20);
                case 21:
                    return new AnonymousClass1((MusicDatabase) this.L$2, (PlaylistItem) this.this$0, (androidx.compose.runtime.State) obj2, continuation, (byte) 21);
                case 22:
                    return new AnonymousClass1((SongItem) this.L$2, (Function0) this.this$0, (Function0) obj2, continuation, (byte) 22);
                case 23:
                    return new AnonymousClass1((MusicDatabase) this.L$2, (SongItem) this.this$0, (androidx.compose.runtime.State) obj2, continuation, (byte) 23);
                case 24:
                    return new AnonymousClass1((String) this.this$0, (EQViewModel) obj2, continuation, (byte) 24);
                case 25:
                    return new AnonymousClass1((MusicDatabase) this.L$2, (PodcastEntity) this.this$0, (androidx.compose.runtime.State) obj2, continuation, (byte) 25);
                default:
                    return new AnonymousClass1((MusicDatabase) this.this$0, (AlbumViewModel) obj2, continuation, (byte) 26);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
            }
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
        }

        /* JADX WARN: Code restructure failed: missing block: B:100:0x0229, code lost:
        
            if (r2.delete(r0, r31) == r1) goto L104;
         */
        /* JADX WARN: Code restructure failed: missing block: B:103:0x024c, code lost:
        
            if (r2.insert(r6, r31) == r1) goto L104;
         */
        /* JADX WARN: Code restructure failed: missing block: B:117:0x0292, code lost:
        
            if (r0.delete(r1, r31) == r2) goto L121;
         */
        /* JADX WARN: Code restructure failed: missing block: B:120:0x02da, code lost:
        
            if (r3.insert(r6, r31) == r2) goto L121;
         */
        /* JADX WARN: Code restructure failed: missing block: B:142:0x033c, code lost:
        
            if (r6.m1006feedbackgIAlus(r3, r31) == r1) goto L143;
         */
        /* JADX WARN: Code restructure failed: missing block: B:321:0x0634, code lost:
        
            if (kotlinx.coroutines.flow.StateFlowKt.emitAll(r6, r2, r31) != r4) goto L307;
         */
        /* JADX WARN: Code restructure failed: missing block: B:350:0x0695, code lost:
        
            if (r0.collect(r1, r31) == r2) goto L354;
         */
        /* JADX WARN: Code restructure failed: missing block: B:353:0x06a6, code lost:
        
            if (kotlinx.coroutines.AwaitKt.withContext(r1, r4, r31) == r2) goto L354;
         */
        /* JADX WARN: Code restructure failed: missing block: B:378:0x0708, code lost:
        
            if (kotlinx.coroutines.flow.StateFlowKt.collectLatest(r1, r0, r31) == r4) goto L385;
         */
        /* JADX WARN: Code restructure failed: missing block: B:405:0x0777, code lost:
        
            if (androidx.compose.animation.core.Animatable.animateTo$default(r0, r1, null, null, null, r31, 14) != r8) goto L407;
         */
        /* JADX WARN: Code restructure failed: missing block: B:437:0x07d7, code lost:
        
            if (r1 == r4) goto L444;
         */
        /* JADX WARN: Code restructure failed: missing block: B:490:0x0898, code lost:
        
            if (r2.invoke(r1, r31) == r0) goto L491;
         */
        /* JADX WARN: Code restructure failed: missing block: B:527:0x0970, code lost:
        
            if (r12.snapTo(r0, r31) != r13) goto L505;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0101, code lost:
        
            if (r2.delete(r0, r31) == r1) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:546:0x09c7, code lost:
        
            if (r0 == r2) goto L551;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x0112, code lost:
        
            if (r2.insert(r0, r31) == r1) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:596:?, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:598:?, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:600:?, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:602:?, code lost:
        
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:619:?, code lost:
        
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0161, code lost:
        
            if (r2.delete(r0, r31) == r1) goto L87;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x01e4, code lost:
        
            if (r2.insert(r0, r31) == r1) goto L87;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:166:0x03b8  */
        /* JADX WARN: Removed duplicated region for block: B:194:0x0428  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:253:0x0508  */
        /* JADX WARN: Removed duplicated region for block: B:436:0x07d2  */
        /* JADX WARN: Removed duplicated region for block: B:472:0x084e  */
        /* JADX WARN: Removed duplicated region for block: B:524:0x0962  */
        /* JADX WARN: Removed duplicated region for block: B:525:0x0963 A[Catch: all -> 0x08d2, PHI: r0
          0x0963: PHI (r0v24 java.lang.Object) = (r0v23 java.lang.Object), (r0v28 java.lang.Object) binds: [B:523:0x0960, B:507:0x08ce] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #9 {all -> 0x08d2, blocks: (B:506:0x08cb, B:525:0x0963, B:522:0x094f), top: B:583:0x08ab }] */
        /* JADX WARN: Removed duplicated region for block: B:555:0x09ed  */
        /* JADX WARN: Removed duplicated region for block: B:557:0x0a00  */
        /* JADX WARN: Removed duplicated region for block: B:574:0x0546 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r10v3, types: [androidx.compose.ui.graphics.painter.Painter] */
        /* JADX WARN: Type inference failed for: r10v47 */
        /* JADX WARN: Type inference failed for: r2v61, types: [byte] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:472:0x084e -> B:463:0x0821). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objExecute;
            AsyncImagePainter asyncImagePainter;
            Object objHandle;
            State state;
            ImageResult imageResult;
            State error;
            Float f;
            AnimationSpec animationSpecM19infiniteRepeatable9IiC70o$default;
            Object objAnimateTo$default;
            CoroutineScope coroutineScope;
            CoroutineScope coroutineScope2;
            CoroutineScope coroutineScope3;
            Object objReceive;
            TrackpadScrollingLogicImpl trackpadScrollingLogicImpl;
            TextFieldSelectionManager$contextMenuAreaModifier$3 textFieldSelectionManager$contextMenuAreaModifier$3;
            byte b;
            FlowCollector flowCollector;
            Object objWithContext;
            FlowCollector flowCollector2;
            androidx.datastore.core.State state2;
            Transactor transactor;
            Object objInTransaction;
            ObservedTableStates observedTableStates;
            ReentrantLock reentrantLock;
            ObservedTableStates.ObserveOp[] observeOpArr;
            ObservedTableStates.ObserveOp observeOp;
            ObservedTableStates observedTableStates2;
            ReentrantLock reentrantLock2;
            Mutex mutex;
            QuickJsEngine quickJsEngine;
            QuickJsEngine.Runtime runtime;
            Mutex mutex2;
            Object objM997albumSongs0E7RQCE;
            SongItem songItem;
            com.metrolist.innertube.models.Album album;
            String str;
            Object obj2;
            Throwable thM1866exceptionOrNullimpl;
            Object objM1029queue0E7RQCE;
            Object obj3;
            Throwable thM1866exceptionOrNullimpl2;
            Object objFirst;
            Song song;
            Object objFirst2;
            Object obj4;
            Album album2;
            Throwable thM1866exceptionOrNullimpl3;
            byte b2 = 7;
            byte b3 = 4;
            boolean z = false;
            boolean z2 = false;
            byte b4 = 2;
            byte b5 = 1;
            switch (this.$r8$classId) {
                case 0:
                    Input input = (Input) this.$input;
                    AsyncImagePainter asyncImagePainter2 = (AsyncImagePainter) this.this$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b6 = this.label;
                    if (b6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        AsyncImagePreviewHandler$Companion$Default$1 asyncImagePreviewHandler$Companion$Default$1 = asyncImagePainter2.previewHandler;
                        if (asyncImagePreviewHandler$Companion$Default$1 != null) {
                            ImageRequest imageRequestUpdateRequest = asyncImagePainter2.updateRequest(input.request, true);
                            RealImageLoader realImageLoader = input.imageLoader;
                            this.label = (byte) 1;
                            objHandle = asyncImagePreviewHandler$Companion$Default$1.handle(realImageLoader, imageRequestUpdateRequest, this);
                            break;
                        } else {
                            ImageRequest imageRequestUpdateRequest2 = asyncImagePainter2.updateRequest(input.request, false);
                            RealImageLoader realImageLoader2 = input.imageLoader;
                            this.L$2 = asyncImagePainter2;
                            this.label = (byte) 2;
                            objExecute = realImageLoader2.execute(imageRequestUpdateRequest2, this);
                            if (objExecute != coroutineSingletons) {
                                asyncImagePainter = asyncImagePainter2;
                                imageResult = (ImageResult) objExecute;
                                asyncImagePainter.getClass();
                                if (!(imageResult instanceof SuccessResult)) {
                                }
                                state = error;
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (b6 == 1) {
                        ResultKt.throwOnFailure(obj);
                        objHandle = obj;
                        state = (State) objHandle;
                    } else {
                        if (b6 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AsyncImagePainter asyncImagePainter3 = (AsyncImagePainter) this.L$2;
                        ResultKt.throwOnFailure(obj);
                        asyncImagePainter = asyncImagePainter3;
                        objExecute = obj;
                        imageResult = (ImageResult) objExecute;
                        asyncImagePainter.getClass();
                        if (!(imageResult instanceof SuccessResult)) {
                            SuccessResult successResult = (SuccessResult) imageResult;
                            error = new State.Success(AsyncImageKt.m852asPainter55t9rM(successResult.image, successResult.request.context), successResult);
                        } else {
                            if (!(imageResult instanceof ErrorResult)) {
                                PathKt$$ExternalSyntheticBUOutline0.m$1();
                                return null;
                            }
                            ErrorResult errorResult = (ErrorResult) imageResult;
                            Image image = errorResult.image;
                            error = new State.Error(image != null ? AsyncImageKt.m852asPainter55t9rM(image, errorResult.request.context) : 0, errorResult);
                        }
                        state = error;
                    }
                    asyncImagePainter2.updateState(state);
                    return Unit.INSTANCE;
                case 1:
                    Unit unit = Unit.INSTANCE;
                    MarqueeModifierNode marqueeModifierNode = (MarqueeModifierNode) this.$input;
                    Animatable animatable = marqueeModifierNode.offset;
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b7 = this.label;
                    try {
                    } catch (Throwable th) {
                        Float f2 = new Float(CropImageView.DEFAULT_ASPECT_RATIO);
                        this.this$0 = th;
                        this.L$2 = null;
                        this.label = (byte) 4;
                        if (animatable.snapTo(f2, this) != coroutineSingletons2) {
                            throw th;
                        }
                    }
                    if (b7 == 0) {
                        ResultKt.throwOnFailure(obj);
                        f = (Float) this.this$0;
                        if (f != null) {
                            int i = marqueeModifierNode.iterations;
                            float fFloatValue = f.floatValue();
                            int i2 = marqueeModifierNode.initialDelayMillis;
                            short s = marqueeModifierNode.delayMillis;
                            TweenSpec tweenSpec = new TweenSpec((int) Math.ceil(fFloatValue / (Math.abs(HitTestResultKt.requireLayoutNode(marqueeModifierNode).density.mo81toPx0680j_4(marqueeModifierNode.velocity)) / 1000.0f)), s, EasingKt.LinearEasing);
                            long j = ((-s) + i2) * (-1);
                            animationSpecM19infiniteRepeatable9IiC70o$default = i == Integer.MAX_VALUE ? ArcSplineKt.m19infiniteRepeatable9IiC70o$default(tweenSpec, null, j, 2) : new RepeatableSpec(i, tweenSpec, RepeatMode.Restart, j);
                            Float f3 = new Float(CropImageView.DEFAULT_ASPECT_RATIO);
                            this.this$0 = f;
                            this.L$2 = animationSpecM19infiniteRepeatable9IiC70o$default;
                            this.label = (byte) 1;
                            if (animatable.snapTo(f3, this) != coroutineSingletons2) {
                                Float f4 = f;
                                AnimationSpec animationSpec = animationSpecM19infiniteRepeatable9IiC70o$default;
                                Animatable animatable2 = marqueeModifierNode.offset;
                                this.this$0 = null;
                                this.L$2 = null;
                                this.label = (byte) 2;
                                objAnimateTo$default = Animatable.animateTo$default(animatable2, f4, animationSpec, null, null, this, 12);
                                if (objAnimateTo$default == coroutineSingletons2) {
                                }
                            }
                            return coroutineSingletons2;
                        }
                        return unit;
                    }
                    if (b7 == 1) {
                        animationSpecM19infiniteRepeatable9IiC70o$default = (AnimationSpec) this.L$2;
                        f = (Float) this.this$0;
                        ResultKt.throwOnFailure(obj);
                        Float f42 = f;
                        AnimationSpec animationSpec2 = animationSpecM19infiniteRepeatable9IiC70o$default;
                        Animatable animatable22 = marqueeModifierNode.offset;
                        this.this$0 = null;
                        this.L$2 = null;
                        this.label = (byte) 2;
                        objAnimateTo$default = Animatable.animateTo$default(animatable22, f42, animationSpec2, null, null, this, 12);
                        if (objAnimateTo$default == coroutineSingletons2) {
                            Float f5 = new Float(CropImageView.DEFAULT_ASPECT_RATIO);
                            this.label = (byte) 3;
                        }
                        return coroutineSingletons2;
                    }
                    if (b7 != 2) {
                        if (b7 == 3) {
                            ResultKt.throwOnFailure(obj);
                            return unit;
                        }
                        if (b7 != 4) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th2 = (Throwable) this.this$0;
                        ResultKt.throwOnFailure(obj);
                        throw th2;
                    }
                    ResultKt.throwOnFailure(obj);
                    objAnimateTo$default = obj;
                    Float f52 = new Float(CropImageView.DEFAULT_ASPECT_RATIO);
                    this.label = (byte) 3;
                    break;
                case 2:
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b8 = this.label;
                    if (b8 == 0) {
                        ResultKt.throwOnFailure(obj);
                        coroutineScope = (CoroutineScope) this.L$2;
                        Job job = (Job) this.this$0;
                        this.L$2 = coroutineScope;
                        this.label = (byte) 1;
                        if (job.join(this) != coroutineSingletons3) {
                        }
                        return coroutineSingletons3;
                    }
                    if (b8 != 1) {
                        if (b8 == 2) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    coroutineScope = (CoroutineScope) this.L$2;
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = (Function2) this.$input;
                    this.L$2 = null;
                    this.label = (byte) 2;
                    break;
                case 3:
                    TrackpadScrollingLogicImpl trackpadScrollingLogicImpl2 = (TrackpadScrollingLogicImpl) this.$input;
                    CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b9 = this.label;
                    try {
                        if (b9 == 0) {
                            ResultKt.throwOnFailure(obj);
                            coroutineScope2 = (CoroutineScope) this.this$0;
                        } else {
                            if (b9 == 1) {
                                trackpadScrollingLogicImpl = (TrackpadScrollingLogicImpl) this.L$2;
                                CoroutineScope coroutineScope4 = (CoroutineScope) this.this$0;
                                ResultKt.throwOnFailure(obj);
                                coroutineScope3 = coroutineScope4;
                                objReceive = obj;
                                this.this$0 = coroutineScope3;
                                this.L$2 = null;
                                this.label = (byte) 2;
                                if (trackpadScrollingLogicImpl.dispatchTrackpadScroll((TrackpadScrollingLogicImpl.TrackpadScrollDelta) objReceive, this) != coroutineSingletons4) {
                                    coroutineScope2 = coroutineScope3;
                                }
                                return coroutineSingletons4;
                            }
                            if (b9 != 2) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            coroutineScope2 = (CoroutineScope) this.this$0;
                            ResultKt.throwOnFailure(obj);
                        }
                        if (!AwaitKt.isActive(coroutineScope2.getCoroutineContext())) {
                            trackpadScrollingLogicImpl2.receivingPanEventsJob = null;
                            return Unit.INSTANCE;
                        }
                        BufferedChannel bufferedChannel = trackpadScrollingLogicImpl2.channel;
                        this.this$0 = coroutineScope2;
                        this.L$2 = trackpadScrollingLogicImpl2;
                        this.label = (byte) 1;
                        objReceive = bufferedChannel.receive(this);
                        if (objReceive == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                        coroutineScope3 = coroutineScope2;
                        trackpadScrollingLogicImpl = trackpadScrollingLogicImpl2;
                        this.this$0 = coroutineScope3;
                        this.L$2 = null;
                        this.label = (byte) 2;
                        if (trackpadScrollingLogicImpl.dispatchTrackpadScroll((TrackpadScrollingLogicImpl.TrackpadScrollDelta) objReceive, this) != coroutineSingletons4) {
                        }
                        return coroutineSingletons4;
                    } catch (Throwable th3) {
                        trackpadScrollingLogicImpl2.receivingPanEventsJob = null;
                        throw th3;
                    }
                case 4:
                    Unit unit2 = Unit.INSTANCE;
                    TextContextMenuToolbarHandlerNode textContextMenuToolbarHandlerNode = (TextContextMenuToolbarHandlerNode) this.this$0;
                    CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b10 = this.label;
                    try {
                    } catch (Throwable th4) {
                        TextFieldSelectionManager$contextMenuAreaModifier$3 textFieldSelectionManager$contextMenuAreaModifier$32 = textContextMenuToolbarHandlerNode.onHide;
                        if (textFieldSelectionManager$contextMenuAreaModifier$32 == null) {
                            throw th4;
                        }
                        this.L$2 = th4;
                        this.label = (byte) 4;
                        textFieldSelectionManager$contextMenuAreaModifier$32.invoke(this);
                        if (unit2 != coroutineSingletons5) {
                            throw th4;
                        }
                    }
                    if (b10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        SyncUtils$executeSyncPlaylist$2.AnonymousClass1 anonymousClass1 = textContextMenuToolbarHandlerNode.onShow;
                        if (anonymousClass1 != null) {
                            this.label = (byte) 1;
                            if (anonymousClass1.invoke(this) == coroutineSingletons5) {
                            }
                            return coroutineSingletons5;
                        }
                    } else {
                        if (b10 != 1) {
                            if (b10 == 2) {
                                ResultKt.throwOnFailure(obj);
                                textFieldSelectionManager$contextMenuAreaModifier$3 = textContextMenuToolbarHandlerNode.onHide;
                                if (textFieldSelectionManager$contextMenuAreaModifier$3 != null) {
                                    this.label = (byte) 3;
                                    textFieldSelectionManager$contextMenuAreaModifier$3.invoke(this);
                                    break;
                                }
                                return unit2;
                            }
                            if (b10 == 3) {
                                ResultKt.throwOnFailure(obj);
                                return unit2;
                            }
                            if (b10 != 4) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Throwable th5 = (Throwable) this.L$2;
                            ResultKt.throwOnFailure(obj);
                            throw th5;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    TextContextMenuProvider textContextMenuProvider = (TextContextMenuProvider) this.$input;
                    this.label = (byte) 2;
                    if (textContextMenuProvider.showTextContextMenu(textContextMenuToolbarHandlerNode, this) != coroutineSingletons5) {
                        textFieldSelectionManager$contextMenuAreaModifier$3 = textContextMenuToolbarHandlerNode.onHide;
                        if (textFieldSelectionManager$contextMenuAreaModifier$3 != null) {
                        }
                        return unit2;
                    }
                    return coroutineSingletons5;
                case 5:
                    CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b11 = this.label;
                    try {
                    } catch (CancellationException unused) {
                        Animatable animatable3 = (Animatable) this.$input;
                        Float f6 = new Float(CropImageView.DEFAULT_ASPECT_RATIO);
                        this.label = (byte) 2;
                        break;
                    }
                    if (b11 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = (Flow) this.L$2;
                        ArtistViewModel.AnonymousClass1.AnonymousClass2 anonymousClass2 = new ArtistViewModel.AnonymousClass1.AnonymousClass2((byte) 2, (Animatable) this.$input);
                        this.label = (byte) 1;
                        if (flow.collect(anonymousClass2, this) == coroutineSingletons6) {
                            return coroutineSingletons6;
                        }
                    } else {
                        if (b11 != 1) {
                            if (b11 == 2) {
                                ResultKt.throwOnFailure(obj);
                                return Unit.INSTANCE;
                            }
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    ((Function0) this.this$0).invoke();
                    return Unit.INSTANCE;
                case 6:
                    MutableStateFlow mutableStateFlow = (MutableStateFlow) this.this$0;
                    TooltipStateImpl tooltipStateImpl = (TooltipStateImpl) this.$input;
                    CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b12 = this.label;
                    try {
                    } catch (Throwable th6) {
                        if (!tooltipStateImpl.isVisible()) {
                            throw th6;
                        }
                        BasicTooltipKt$anchorSemantics$1$1$1 basicTooltipKt$anchorSemantics$1$1$1 = new BasicTooltipKt$anchorSemantics$1$1$1(tooltipStateImpl, null, (byte) 1);
                        this.L$2 = th6;
                        this.label = (byte) 3;
                        if (StateFlowKt.collectLatest(mutableStateFlow, basicTooltipKt$anchorSemantics$1$1$1, this) != coroutineSingletons7) {
                            throw th6;
                        }
                    }
                    if (b12 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Boolean bool = Boolean.TRUE;
                        StateFlowImpl stateFlowImpl = (StateFlowImpl) mutableStateFlow;
                        stateFlowImpl.getClass();
                        stateFlowImpl.updateState(null, bool);
                        MutatePriority mutatePriority = MutatePriority.PreventUserInput;
                        b = 1;
                        this.label = (byte) 1;
                        if (tooltipStateImpl.show(mutatePriority, this) != coroutineSingletons7) {
                        }
                        return coroutineSingletons7;
                    }
                    if (b12 != 1) {
                        if (b12 == 2) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        if (b12 != 3) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th7 = (Throwable) this.L$2;
                        ResultKt.throwOnFailure(obj);
                        throw th7;
                    }
                    ResultKt.throwOnFailure(obj);
                    b = 1;
                    if (tooltipStateImpl.isVisible()) {
                        BasicTooltipKt$anchorSemantics$1$1$1 basicTooltipKt$anchorSemantics$1$1$12 = new BasicTooltipKt$anchorSemantics$1$1$1(tooltipStateImpl, null, b);
                        this.label = (byte) 2;
                        break;
                    }
                    return Unit.INSTANCE;
                case 7:
                    Flow flow2 = (Flow) this.$input;
                    CoroutineContext coroutineContext = (CoroutineContext) this.this$0;
                    CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b13 = this.label;
                    if (b13 == 0) {
                        ResultKt.throwOnFailure(obj);
                        ProduceStateScopeImpl produceStateScopeImpl = (ProduceStateScopeImpl) this.L$2;
                        if (Intrinsics.areEqual(coroutineContext, EmptyCoroutineContext.INSTANCE)) {
                            SongMenuKt$SongMenu$podcastEntity$2$1$1 songMenuKt$SongMenu$podcastEntity$2$1$1 = new SongMenuKt$SongMenu$podcastEntity$2$1$1(produceStateScopeImpl, (byte) 1);
                            this.label = (byte) 1;
                            break;
                        } else {
                            SliderState.AnonymousClass2 anonymousClass22 = new SliderState.AnonymousClass2(flow2, produceStateScopeImpl, , (byte) 24);
                            this.label = (byte) 2;
                            break;
                        }
                    } else {
                        if (b13 != 1 && b13 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 8:
                    Unit unit3 = Unit.INSTANCE;
                    DataStoreImpl dataStoreImpl = (DataStoreImpl) this.$input;
                    CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b14 = this.label;
                    if (b14 == 0) {
                        ResultKt.throwOnFailure(obj);
                        flowCollector = (FlowCollector) this.this$0;
                        this.this$0 = flowCollector;
                        this.label = (byte) 1;
                        objWithContext = AwaitKt.withContext(dataStoreImpl.scope.getCoroutineContext(), new DataStoreImpl$readState$2(dataStoreImpl, , (byte) 0), this);
                        if (objWithContext != coroutineSingletons9) {
                        }
                        return coroutineSingletons9;
                    }
                    if (b14 == 1) {
                        flowCollector = (FlowCollector) this.this$0;
                        ResultKt.throwOnFailure(obj);
                        objWithContext = obj;
                    } else {
                        if (b14 != 2) {
                            if (b14 == 3) {
                                ResultKt.throwOnFailure(obj);
                                return unit3;
                            }
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        state2 = (Data) this.L$2;
                        flowCollector2 = (FlowCollector) this.this$0;
                        ResultKt.throwOnFailure(obj);
                        DownloadUtil$getDownload$$inlined$map$1 downloadUtil$getDownload$$inlined$map$1 = new DownloadUtil$getDownload$$inlined$map$1(new SafeFlow((byte) 1, new FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1(new DownloadUtil$getDownload$$inlined$map$1(new FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1(new SyncUtils.AnonymousClass2(dataStoreImpl, , (byte) 15), dataStoreImpl.inMemoryCache.versions), new Recomposer$join$2(2, , (byte) 1), (byte) 7), new DownloadUtil.AnonymousClass2(state2, (Continuation) , b3))), new DataStoreImpl$data$1$5(dataStoreImpl, null), (byte) 5);
                        this.this$0 = null;
                        this.L$2 = null;
                        this.label = (byte) 3;
                        break;
                    }
                    androidx.datastore.core.State state3 = (androidx.datastore.core.State) objWithContext;
                    if (!(state3 instanceof Data)) {
                        if (state3 instanceof UnInitialized) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            return null;
                        }
                        if (state3 instanceof ReadException) {
                            throw ((ReadException) state3).readException;
                        }
                        if (!(state3 instanceof Final)) {
                            if (state3 instanceof NoValueDataState) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                                return null;
                            }
                            PathKt$$ExternalSyntheticBUOutline0.m$1();
                            return null;
                        }
                        return unit3;
                    }
                    Data data = (Data) state3;
                    Object obj5 = data.value;
                    this.this$0 = flowCollector;
                    this.L$2 = data;
                    this.label = (byte) 2;
                    if (flowCollector.emit(obj5, this) != coroutineSingletons9) {
                        flowCollector2 = flowCollector;
                        state2 = state3;
                        DownloadUtil$getDownload$$inlined$map$1 downloadUtil$getDownload$$inlined$map$12 = new DownloadUtil$getDownload$$inlined$map$1(new SafeFlow((byte) 1, new FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1(new DownloadUtil$getDownload$$inlined$map$1(new FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1(new SyncUtils.AnonymousClass2(dataStoreImpl, , (byte) 15), dataStoreImpl.inMemoryCache.versions), new Recomposer$join$2(2, , (byte) 1), (byte) 7), new DownloadUtil.AnonymousClass2(state2, (Continuation) , b3))), new DataStoreImpl$data$1$5(dataStoreImpl, null), (byte) 5);
                        this.this$0 = null;
                        this.L$2 = null;
                        this.label = (byte) 3;
                    }
                    return coroutineSingletons9;
                case 9:
                    Unit unit4 = Unit.INSTANCE;
                    CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b15 = this.label;
                    if (b15 == 0) {
                        ResultKt.throwOnFailure(obj);
                        transactor = (Transactor) this.this$0;
                        this.this$0 = transactor;
                        this.label = (byte) 1;
                        objInTransaction = transactor.inTransaction(this);
                        if (objInTransaction != coroutineSingletons10) {
                        }
                        return coroutineSingletons10;
                    }
                    if (b15 != 1) {
                        if (b15 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        reentrantLock2 = (ReentrantLock) this.L$2;
                        observedTableStates2 = (ObservedTableStates) this.this$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            reentrantLock = reentrantLock2;
                            observedTableStates = observedTableStates2;
                            observedTableStates.inProgressSync = false;
                            reentrantLock.unlock();
                            return unit4;
                        } catch (Throwable th8) {
                            th = th8;
                            try {
                                observedTableStates2.inProgressSync = z2;
                                throw th;
                            } catch (Throwable th9) {
                                th = th9;
                                reentrantLock = reentrantLock2;
                                reentrantLock.unlock();
                                throw th;
                            }
                        }
                    }
                    transactor = (Transactor) this.this$0;
                    ResultKt.throwOnFailure(obj);
                    objInTransaction = obj;
                    if (!((Boolean) objInTransaction).booleanValue()) {
                        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = (TriggerBasedInvalidationTracker) this.$input;
                        observedTableStates = triggerBasedInvalidationTracker.observedTableStates;
                        reentrantLock = observedTableStates.onSyncLock;
                        reentrantLock.lock();
                        try {
                            observedTableStates.inProgressSync = true;
                            ReentrantLock reentrantLock3 = observedTableStates.lock;
                            reentrantLock3.lock();
                            try {
                                if (observedTableStates.needsSync) {
                                    observedTableStates.needsSync = false;
                                    int length = observedTableStates.tableObserversCount.length;
                                    observeOpArr = new ObservedTableStates.ObserveOp[length];
                                    int i3 = 0;
                                    boolean z3 = false;
                                    while (i3 < length) {
                                        boolean z4 = observedTableStates.tableObserversCount[i3] > 0 ? true : z;
                                        boolean[] zArr = observedTableStates.tableObservedState;
                                        if (z4 != zArr[i3]) {
                                            zArr[i3] = z4;
                                            observeOp = z4 ? ObservedTableStates.ObserveOp.ADD : ObservedTableStates.ObserveOp.REMOVE;
                                            z3 = true;
                                        } else {
                                            observeOp = ObservedTableStates.ObserveOp.NO_OP;
                                        }
                                        observeOpArr[i3] = observeOp;
                                        i3++;
                                        z = false;
                                    }
                                    if (!z3) {
                                    }
                                    if (observeOpArr != null) {
                                    }
                                    observedTableStates.inProgressSync = false;
                                    reentrantLock.unlock();
                                } else {
                                    observeOpArr = null;
                                    if (observeOpArr != null) {
                                        try {
                                            if (observeOpArr.length != 0) {
                                                Transactor.SQLiteTransactionType sQLiteTransactionType = Transactor.SQLiteTransactionType.IMMEDIATE;
                                                TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1 triggerBasedInvalidationTracker$syncTriggers$2$1$1$1 = new TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1(observeOpArr, triggerBasedInvalidationTracker, transactor, null);
                                                this.this$0 = observedTableStates;
                                                this.L$2 = reentrantLock;
                                                this.label = (byte) 2;
                                                if (transactor.withTransaction(sQLiteTransactionType, triggerBasedInvalidationTracker$syncTriggers$2$1$1$1, this) != coroutineSingletons10) {
                                                    observedTableStates2 = observedTableStates;
                                                    reentrantLock2 = reentrantLock;
                                                    reentrantLock = reentrantLock2;
                                                    observedTableStates = observedTableStates2;
                                                }
                                                return coroutineSingletons10;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            observedTableStates2 = observedTableStates;
                                            reentrantLock2 = reentrantLock;
                                            z2 = false;
                                            observedTableStates2.inProgressSync = z2;
                                            throw th;
                                        }
                                    }
                                    observedTableStates.inProgressSync = false;
                                    reentrantLock.unlock();
                                }
                            } finally {
                                reentrantLock3.unlock();
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            reentrantLock.unlock();
                            throw th;
                        }
                    }
                    return unit4;
                case 10:
                    CoroutineSingletons coroutineSingletons11 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ?? r2 = this.label;
                    try {
                        try {
                            if (r2 == 0) {
                                ResultKt.throwOnFailure(obj);
                                quickJsEngine = (QuickJsEngine) this.$input;
                                mutex = quickJsEngine.mutex;
                                this.L$2 = mutex;
                                this.this$0 = quickJsEngine;
                                this.label = (byte) 1;
                                if (mutex.lock(this) != coroutineSingletons11) {
                                }
                                return coroutineSingletons11;
                            }
                            if (r2 != 1) {
                                if (r2 != 2) {
                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                runtime = (QuickJsEngine.Runtime) this.this$0;
                                mutex2 = (Mutex) this.L$2;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    runtime.thread.close();
                                    mutex = mutex2;
                                    mutex.unlock(null);
                                    return Unit.INSTANCE;
                                } catch (Throwable th12) {
                                    th = th12;
                                    runtime.thread.close();
                                    throw th;
                                }
                            }
                            quickJsEngine = (QuickJsEngine) this.this$0;
                            mutex = (Mutex) this.L$2;
                            ResultKt.throwOnFailure(obj);
                            QuickJsEngine.Runtime runtime2 = quickJsEngine.runtime;
                            if (runtime2 == null) {
                                mutex.unlock(null);
                                return Unit.INSTANCE;
                            }
                            quickJsEngine.runtime = null;
                            try {
                                ExecutorCoroutineDispatcher executorCoroutineDispatcher = runtime2.thread;
                                SyncUtils.AnonymousClass3 anonymousClass3 = new SyncUtils.AnonymousClass3(runtime2, , b2);
                                this.L$2 = mutex;
                                this.this$0 = runtime2;
                                this.label = (byte) 2;
                                if (AwaitKt.withContext(executorCoroutineDispatcher, anonymousClass3, this) != coroutineSingletons11) {
                                    mutex2 = mutex;
                                    runtime = runtime2;
                                    runtime.thread.close();
                                    mutex = mutex2;
                                    mutex.unlock(null);
                                    return Unit.INSTANCE;
                                }
                                return coroutineSingletons11;
                            } catch (Throwable th13) {
                                th = th13;
                                runtime = runtime2;
                                runtime.thread.close();
                                throw th;
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            mutex.unlock(null);
                            throw th;
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        mutex = r2;
                    }
                case 11:
                    CoroutineSingletons coroutineSingletons12 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b16 = this.label;
                    if (b16 == 0) {
                        ResultKt.throwOnFailure(obj);
                        YouTube youTube = YouTube.INSTANCE;
                        String str2 = (String) this.this$0;
                        this.label = (byte) 1;
                        objM997albumSongs0E7RQCE = youTube.m997albumSongs0E7RQCE(str2, null, this);
                        if (objM997albumSongs0E7RQCE != coroutineSingletons12) {
                        }
                        return coroutineSingletons12;
                    }
                    if (b16 != 1) {
                        if (b16 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.L$2;
                        ResultKt.throwOnFailure(obj);
                        objM997albumSongs0E7RQCE = obj2;
                        thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM997albumSongs0E7RQCE);
                        if (thM1866exceptionOrNullimpl != null) {
                            thM1866exceptionOrNullimpl.printStackTrace();
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    objM997albumSongs0E7RQCE = ((Result) obj).value;
                    NavHostController navHostController = (NavHostController) this.$input;
                    if (!(objM997albumSongs0E7RQCE instanceof Result.Failure) && (songItem = (SongItem) CollectionsKt.firstOrNull((List) objM997albumSongs0E7RQCE)) != null && (album = songItem.album) != null && (str = album.id) != null) {
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
                        DownloadUtil.AnonymousClass2 anonymousClass23 = new DownloadUtil.AnonymousClass2(navHostController, str, , (byte) 9);
                        this.L$2 = objM997albumSongs0E7RQCE;
                        this.label = (byte) 2;
                        if (AwaitKt.withContext(handlerContext, anonymousClass23, this) != coroutineSingletons12) {
                            obj2 = objM997albumSongs0E7RQCE;
                            objM997albumSongs0E7RQCE = obj2;
                        }
                        return coroutineSingletons12;
                    }
                    thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM997albumSongs0E7RQCE);
                    if (thM1866exceptionOrNullimpl != null) {
                    }
                    return Unit.INSTANCE;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    String str3 = (String) this.this$0;
                    CoroutineSingletons coroutineSingletons13 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b17 = this.label;
                    if (b17 == 0) {
                        ResultKt.throwOnFailure(obj);
                        YouTube youTube2 = YouTube.INSTANCE;
                        this.label = (byte) 1;
                        objM1029queue0E7RQCE = youTube2.m1029queue0E7RQCE(null, str3, this);
                        if (objM1029queue0E7RQCE != coroutineSingletons13) {
                        }
                        return coroutineSingletons13;
                    }
                    if (b17 != 1) {
                        if (b17 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj3 = this.L$2;
                        ResultKt.throwOnFailure(obj);
                        objM1029queue0E7RQCE = obj3;
                        thM1866exceptionOrNullimpl2 = Result.m1866exceptionOrNullimpl(objM1029queue0E7RQCE);
                        if (thM1866exceptionOrNullimpl2 != null) {
                            thM1866exceptionOrNullimpl2.printStackTrace();
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    objM1029queue0E7RQCE = ((Result) obj).value;
                    MainActivity mainActivity = (MainActivity) this.$input;
                    if (!(objM1029queue0E7RQCE instanceof Result.Failure)) {
                        SongItem songItem2 = (SongItem) CollectionsKt.firstOrNull((List) objM1029queue0E7RQCE);
                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                        HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher;
                        MainActivity$handleDeepLinkIntent$6$1$1 mainActivity$handleDeepLinkIntent$6$1$1 = new MainActivity$handleDeepLinkIntent$6$1$1(mainActivity, songItem2, str3, null);
                        this.L$2 = objM1029queue0E7RQCE;
                        this.label = (byte) 2;
                        if (AwaitKt.withContext(handlerContext2, mainActivity$handleDeepLinkIntent$6$1$1, this) != coroutineSingletons13) {
                            obj3 = objM1029queue0E7RQCE;
                            objM1029queue0E7RQCE = obj3;
                        }
                        return coroutineSingletons13;
                    }
                    thM1866exceptionOrNullimpl2 = Result.m1866exceptionOrNullimpl(objM1029queue0E7RQCE);
                    if (thM1866exceptionOrNullimpl2 != null) {
                    }
                    return Unit.INSTANCE;
                case 13:
                    MusicService musicService = (MusicService) this.$input;
                    CoroutineSingletons coroutineSingletons14 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b18 = this.label;
                    if (b18 == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = musicService.currentSong;
                        this.label = (byte) 1;
                        objFirst = StateFlowKt.first(readonlyStateFlow, this);
                        if (objFirst != coroutineSingletons14) {
                        }
                        return coroutineSingletons14;
                    }
                    if (b18 != 1) {
                        if (b18 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Song song2 = (Song) this.this$0;
                        MusicService musicService2 = (MusicService) this.L$2;
                        ResultKt.throwOnFailure(obj);
                        Object obj6 = ((Result) obj).value;
                        song = song2;
                        musicService = musicService2;
                        musicService.getDatabase().query(new SongMenuKt$$ExternalSyntheticLambda75(song, b4));
                        musicService.currentMediaMetadata.setValue(IntMath.getCurrentMetadata(musicService.player));
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    objFirst = obj;
                    song = (Song) objFirst;
                    if (song != null) {
                        SongEntity songEntity = song.song;
                        String str4 = songEntity.inLibrary != null ? songEntity.libraryRemoveToken : songEntity.libraryAddToken;
                        if (str4 != null) {
                            YouTube youTube3 = YouTube.INSTANCE;
                            List listListOf = CollectionsKt__IterablesKt.listOf(str4);
                            this.L$2 = musicService;
                            this.this$0 = song;
                            this.label = (byte) 2;
                            break;
                        }
                        musicService.getDatabase().query(new SongMenuKt$$ExternalSyntheticLambda75(song, b4));
                        musicService.currentMediaMetadata.setValue(IntMath.getCurrentMetadata(musicService.player));
                    }
                    return Unit.INSTANCE;
                case 14:
                    Album album3 = (Album) this.this$0;
                    AlbumEntity albumEntity = album3.album;
                    CoroutineSingletons coroutineSingletons15 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b19 = this.label;
                    if (b19 == 0) {
                        ResultKt.throwOnFailure(obj);
                        boolean zBooleanValue = ((Boolean) ((androidx.compose.runtime.State) this.$input).getValue()).booleanValue();
                        InternalDatabase internalDatabase = ((MusicDatabase) this.L$2).delegate;
                        if (zBooleanValue) {
                            SpeedDialDao_Impl speedDialDao = internalDatabase.getSpeedDialDao();
                            String str5 = albumEntity.id;
                            this.label = (byte) 1;
                            break;
                        } else {
                            SpeedDialDao_Impl speedDialDao2 = internalDatabase.getSpeedDialDao();
                            SpeedDialItem speedDialItem = new SpeedDialItem(albumEntity.id, albumEntity.playlistId, albumEntity.title, CollectionsKt.joinToString$default(album3.artists, ", ", null, null, new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 26), 30), CollectionsKt.joinToString$default(album3.artists, ", ", null, null, new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 27), 30), albumEntity.thumbnailUrl, "ALBUM", albumEntity.explicit, (String) null, (String) null, 1792);
                            this.label = (byte) 2;
                            break;
                        }
                    } else {
                        if (b19 != 1 && b19 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 15:
                    ArtistEntity artistEntity = ((Artist) this.this$0).artist;
                    CoroutineSingletons coroutineSingletons16 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b20 = this.label;
                    if (b20 == 0) {
                        ResultKt.throwOnFailure(obj);
                        boolean zBooleanValue2 = ((Boolean) ((androidx.compose.runtime.State) this.$input).getValue()).booleanValue();
                        InternalDatabase internalDatabase2 = ((MusicDatabase) this.L$2).delegate;
                        if (zBooleanValue2) {
                            SpeedDialDao_Impl speedDialDao3 = internalDatabase2.getSpeedDialDao();
                            String str6 = artistEntity.id;
                            this.label = (byte) 1;
                            break;
                        } else {
                            SpeedDialDao_Impl speedDialDao4 = internalDatabase2.getSpeedDialDao();
                            SpeedDialItem speedDialItem2 = new SpeedDialItem(artistEntity.id, (String) null, artistEntity.name, (String) null, (String) null, artistEntity.thumbnailUrl, "ARTIST", false, (String) null, (String) null, 1938);
                            this.label = (byte) 2;
                            break;
                        }
                    } else {
                        if (b20 != 1 && b20 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 16:
                    MediaMetadata mediaMetadata = (MediaMetadata) this.this$0;
                    CoroutineSingletons coroutineSingletons17 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b21 = this.label;
                    if (b21 == 0) {
                        ResultKt.throwOnFailure(obj);
                        boolean zBooleanValue3 = ((Boolean) ((androidx.compose.runtime.State) this.$input).getValue()).booleanValue();
                        InternalDatabase internalDatabase3 = ((MusicDatabase) this.L$2).delegate;
                        if (zBooleanValue3) {
                            SpeedDialDao_Impl speedDialDao5 = internalDatabase3.getSpeedDialDao();
                            String str7 = mediaMetadata.id;
                            this.label = (byte) 1;
                            break;
                        } else {
                            SpeedDialDao_Impl speedDialDao6 = internalDatabase3.getSpeedDialDao();
                            String str8 = mediaMetadata.id;
                            String str9 = mediaMetadata.title;
                            List<MediaMetadata.Artist> list = mediaMetadata.artists;
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            for (MediaMetadata.Artist artist : list) {
                                arrayList.add(new com.metrolist.innertube.models.Artist(artist.name, artist.id));
                            }
                            MediaMetadata.Album album4 = mediaMetadata.album;
                            com.metrolist.innertube.models.Album album5 = album4 != null ? new com.metrolist.innertube.models.Album(album4.title, album4.id) : null;
                            Integer numValueOf = Integer.valueOf(mediaMetadata.duration);
                            String str10 = mediaMetadata.musicVideoType;
                            String str11 = mediaMetadata.thumbnailUrl;
                            if (str11 == null) {
                                str11 = "";
                            }
                            SpeedDialItem speedDialItemFromYTItem = UuidKt.fromYTItem(new SongItem(str8, str9, arrayList, album5, numValueOf, str10, null, null, str11, mediaMetadata.explicit, null, mediaMetadata.setVideoId, null, null, null, mediaMetadata.isEpisode, mediaMetadata.uploadEntityId, 29888));
                            this.label = (byte) 2;
                            break;
                        }
                    } else {
                        if (b21 != 1 && b21 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 17:
                    return invokeSuspend$com$metrolist$music$ui$menu$PlaylistMenuKt$PlaylistMenu$12$1$3$1$4$1$1(obj);
                case 18:
                    return invokeSuspend$com$metrolist$music$ui$menu$SongMenuKt$SongMenu$14$1$3$1$3$1$1(obj);
                case 19:
                    AlbumItem albumItem = (AlbumItem) this.this$0;
                    CoroutineSingletons coroutineSingletons18 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b22 = this.label;
                    if (b22 == 0) {
                        ResultKt.throwOnFailure(obj);
                        boolean zBooleanValue4 = ((Boolean) ((androidx.compose.runtime.State) this.$input).getValue()).booleanValue();
                        InternalDatabase internalDatabase4 = ((MusicDatabase) this.L$2).delegate;
                        if (zBooleanValue4) {
                            SpeedDialDao_Impl speedDialDao7 = internalDatabase4.getSpeedDialDao();
                            String str12 = albumItem.id;
                            this.label = (byte) 1;
                            break;
                        } else {
                            SpeedDialDao_Impl speedDialDao8 = internalDatabase4.getSpeedDialDao();
                            SpeedDialItem speedDialItemFromYTItem2 = UuidKt.fromYTItem(albumItem);
                            this.label = (byte) 2;
                            break;
                        }
                    } else {
                        if (b22 != 1 && b22 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 20:
                    return invokeSuspend$com$metrolist$music$ui$menu$YouTubeArtistMenuKt$YouTubeArtistMenu$1$1$1$1$3$1$1(obj);
                case 21:
                    return invokeSuspend$com$metrolist$music$ui$menu$YouTubePlaylistMenuKt$YouTubePlaylistMenu$14$1$2$6$1$1(obj);
                case 22:
                    return invokeSuspend$com$metrolist$music$ui$menu$YouTubeSongMenuKt$YouTubeSongMenu$11$1$3$1$3$1$1(obj);
                case 23:
                    return invokeSuspend$com$metrolist$music$ui$menu$YouTubeSongMenuKt$YouTubeSongMenu$11$1$3$1$6$1$1(obj);
                case 24:
                    return invokeSuspend$com$metrolist$music$ui$screens$equalizer$EQViewModel$selectProfile$1(obj);
                case 25:
                    return invokeSuspend$com$metrolist$music$ui$screens$library$LibraryPodcastsScreenKt$PodcastEpisodePlaylistMenu$5$1$1(obj);
                default:
                    AlbumViewModel albumViewModel = (AlbumViewModel) this.$input;
                    String str13 = albumViewModel.albumId;
                    MusicDatabase musicDatabase = (MusicDatabase) this.this$0;
                    CoroutineSingletons coroutineSingletons19 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b23 = this.label;
                    if (b23 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowAlbum = musicDatabase.album(str13);
                        this.label = (byte) 1;
                        objFirst2 = StateFlowKt.first(flowAlbum, this);
                        if (objFirst2 != coroutineSingletons19) {
                        }
                        return coroutineSingletons19;
                    }
                    if (b23 != 1) {
                        if (b23 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        album2 = (Album) this.L$2;
                        ResultKt.throwOnFailure(obj);
                        obj4 = ((Result) obj).value;
                        if (!(obj4 instanceof Result.Failure)) {
                            AlbumPage albumPage = (AlbumPage) obj4;
                            albumViewModel.playlistId.setValue(albumPage.album.playlistId);
                            StateFlowImpl stateFlowImpl2 = albumViewModel.otherVersions;
                            List list2 = albumPage.otherVersions;
                            stateFlowImpl2.getClass();
                            stateFlowImpl2.updateState(null, list2);
                            musicDatabase.transaction(new AlbumViewModel$1$$ExternalSyntheticLambda0(album2, albumPage, z ? (byte) 1 : (byte) 0));
                        }
                        thM1866exceptionOrNullimpl3 = Result.m1866exceptionOrNullimpl(obj4);
                        if (thM1866exceptionOrNullimpl3 != null) {
                            thM1866exceptionOrNullimpl3.printStackTrace();
                            String message = thM1866exceptionOrNullimpl3.getMessage();
                            if (message != null && StringsKt.contains(message, "NOT_FOUND", false)) {
                                musicDatabase.query(new AlbumMenuKt$$ExternalSyntheticLambda42(album2, b5));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    objFirst2 = obj;
                    Album album6 = (Album) objFirst2;
                    YouTube youTube4 = YouTube.INSTANCE;
                    this.L$2 = album6;
                    this.label = (byte) 2;
                    Object objM996album0E7RQCE = YouTube.INSTANCE.m996album0E7RQCE(str13, true, this);
                    if (objM996album0E7RQCE != coroutineSingletons19) {
                        obj4 = objM996album0E7RQCE;
                        album2 = album6;
                        if (!(obj4 instanceof Result.Failure)) {
                        }
                        thM1866exceptionOrNullimpl3 = Result.m1866exceptionOrNullimpl(obj4);
                        if (thM1866exceptionOrNullimpl3 != null) {
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutineSingletons19;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, Object obj2, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = obj;
            this.$input = obj2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$input = obj;
        }
    }
}
