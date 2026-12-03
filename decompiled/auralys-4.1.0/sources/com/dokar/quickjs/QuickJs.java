package com.dokar.quickjs;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.gestures.AnchoredDraggableState$$ExternalSyntheticLambda1;
import androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDragScope$1;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.TopAppBarState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDeepLinkRequest;
import androidx.navigation.NavDestination;
import androidx.navigation.NavHostController;
import androidx.room.Transactor;
import androidx.room.coroutines.PassthroughConnection;
import coil3.RealImageLoader;
import coil3.disk.DiskLruCache$$ExternalSyntheticLambda0;
import com.dokar.quickjs.binding.AsyncFunctionBinding;
import com.dokar.quickjs.binding.FunctionBinding;
import com.dokar.quickjs.binding.JsFunction;
import com.dokar.quickjs.binding.JsProperty;
import com.dokar.quickjs.binding.ObjectBinding;
import com.dokar.quickjs.converter.TypeConverter;
import com.dokar.quickjs.converter.TypeConverters;
import com.dokar.quickjs.internal.BindingCallbackContext_jniKt;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.ArtistItem;
import com.metrolist.innertube.pages.LibraryPage;
import com.metrolist.music.MainActivity;
import com.metrolist.music.db.DatabaseDao;
import com.metrolist.music.db.DatabaseDao$$ExternalSyntheticLambda0;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.ui.component.BottomSheetState;
import com.metrolist.music.ui.menu.PlaylistMenuKt$$ExternalSyntheticLambda21;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda4;
import com.metrolist.music.ui.player.QueueKt$Queue$5$1$1;
import com.metrolist.music.ui.screens.Screens;
import com.metrolist.music.ui.utils.AppBarKt;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.SyncUtils$executeSaveEpisode$2$3;
import com.metrolist.music.utils.SyncUtils$executeSyncLikedSongs$2$1;
import com.metrolist.music.utils.UtilsKt;
import dagger.hilt.EntryPoints;
import io.ktor.client.plugins.ClientRequestException;
import io.ktor.http.ContentDisposition;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByteArray;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.ReversedList;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000¬\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 \u0085\u00022\u00020\u0001:\b\u0086\u0002\u0087\u0002\u0088\u0002\u0085\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00000\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0017\u001a\u00020\b2\"\u0010\u0016\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00150\u0014\"\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0015¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010!\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J)\u0010!\u001a\u00020\b\"\u0004\b\u0000\u0010\"2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000#¢\u0006\u0004\b!\u0010$J)\u0010!\u001a\u00020\b\"\u0004\b\u0000\u0010\"2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000%¢\u0006\u0004\b!\u0010&J\u001d\u0010(\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u0019¢\u0006\u0004\b(\u0010)J\u0015\u0010(\u001a\u00020\b2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b(\u0010,J)\u00100\u001a\u00020*2\u0006\u0010'\u001a\u00020\u00192\b\b\u0002\u0010-\u001a\u00020\u00192\b\b\u0002\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u001b\u00104\u001a\b\u0012\u0004\u0012\u00020\u0019032\u0006\u00102\u001a\u00020*¢\u0006\u0004\b4\u00105J \u00106\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u000b\u0018\u00012\u0006\u0010+\u001a\u00020*H\u0086H¢\u0006\u0004\b6\u00107J4\u00106\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u000b\u0018\u00012\u0006\u0010'\u001a\u00020\u00192\b\b\u0002\u0010-\u001a\u00020\u00192\b\b\u0002\u0010/\u001a\u00020.H\u0086H¢\u0006\u0004\b6\u00108J\u001a\u00109\u001a\u0004\u0018\u00010\u001d2\u0006\u0010+\u001a\u00020*H\u0081@¢\u0006\u0004\b9\u00107J*\u00109\u001a\u0004\u0018\u00010\u001d2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.H\u0081@¢\u0006\u0004\b9\u00108J\r\u0010:\u001a\u00020\b¢\u0006\u0004\b:\u0010\nJ\u000f\u0010;\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010\nJM\u0010A\u001a\u00020\b2\u000e\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00142,\u0010\u000e\u001a(\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0014\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0>\u0012\u0006\u0012\u0004\u0018\u00010\u001d0=H\u0000¢\u0006\u0004\b?\u0010@J0\u0010D\u001a\u0004\u0018\u00010\u001d2\u001c\u0010C\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0>\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\fH\u0082@¢\u0006\u0004\bD\u0010EJ@\u0010I\u001a\u0004\u0018\u00010\u001d2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020.2\u001c\u0010C\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0>\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\fH\u0082@¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\bH\u0002¢\u0006\u0004\bK\u0010\nJ\u0017\u0010M\u001a\u00020\b2\u0006\u0010L\u001a\u00020BH\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020.H\u0002¢\u0006\u0004\bO\u0010PJ$\u0010R\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000QH\u0082\b¢\u0006\u0004\bR\u0010SJ(\u0010V\u001a\u00020\b2\u0006\u0010G\u001a\u00020F2\u0006\u0010U\u001a\u00020T2\u0006\u0010H\u001a\u00020.H\u0082@¢\u0006\u0004\bV\u0010WJ'\u0010X\u001a\u00020\b2\u0006\u0010G\u001a\u00020F2\u0006\u0010U\u001a\u00020T2\u0006\u0010H\u001a\u00020.H\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020.H\u0002¢\u0006\u0004\bZ\u0010PJ\u001f\u0010]\u001a\u00020\u00192\u0006\u0010[\u001a\u00020\u00192\u0006\u0010\\\u001a\u00020\u0019H\u0002¢\u0006\u0004\b]\u0010^J\u0019\u0010_\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b_\u0010`J\u0019\u0010b\u001a\u0004\u0018\u00010\u00192\u0006\u0010a\u001a\u00020\u001dH\u0002¢\u0006\u0004\bb\u0010cJ\u0019\u0010d\u001a\u0004\u0018\u00010*2\u0006\u0010a\u001a\u00020\u001dH\u0002¢\u0006\u0004\bd\u0010eJ\u001f\u0010f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\bh\u0010iJ\u0018\u0010j\u001a\u00020\b2\u0006\u0010G\u001a\u00020FH\u0082@¢\u0006\u0004\bj\u0010kJ+\u0010m\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020B0l2\u000e\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0014H\u0002¢\u0006\u0004\bm\u0010nJ!\u0010p\u001a\u0004\u0018\u00010\u001d2\u0006\u0010o\u001a\u00020B2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\bp\u0010qJ)\u0010s\u001a\u00020\b2\u0006\u0010o\u001a\u00020B2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010r\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\bs\u0010tJ1\u0010u\u001a\u0004\u0018\u00010\u001d2\u0006\u0010o\u001a\u00020B2\u0006\u0010\u001a\u001a\u00020\u00192\u000e\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0014H\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010y\u001a\u00020\b2\u0006\u0010x\u001a\u00020wH\u0002¢\u0006\u0004\by\u0010zJ!\u0010}\u001a\u00020\b2\u0006\u0010{\u001a\u00020B2\b\u0010|\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b}\u0010~J\u0017\u0010\u007f\u001a\u00020\b2\u0006\u0010{\u001a\u00020BH\u0002¢\u0006\u0004\b\u007f\u0010NJ7\u0010\u0080\u0001\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010G\u001a\u00020F2\u0006\u0010U\u001a\u00020T2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000QH\u0082\b¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J/\u0010\u0082\u0001\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010G\u001a\u00020F2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000QH\u0082\b¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0084\u0001\u0010\nJ\u0011\u0010\u0085\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0085\u0001\u0010\nJ\u0013\u0010\u0086\u0001\u001a\u00020BH\u0082 ¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001c\u0010\u0089\u0001\u001a\u00020B2\u0007\u0010\u0088\u0001\u001a\u00020BH\u0082 ¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J9\u0010\u008e\u0001\u001a\u00020B2\u0007\u0010\u0088\u0001\u001a\u00020B2\u0012\u0010\u008c\u0001\u001a\r\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u008b\u00010\u00142\u0007\u0010\u008d\u0001\u001a\u00020.H\u0082 ¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J%\u0010\u0092\u0001\u001a\u00020\b2\u0007\u0010\u0090\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020BH\u0082 ¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001b\u0010\u0094\u0001\u001a\u00020\b2\u0007\u0010\u0088\u0001\u001a\u00020BH\u0082 ¢\u0006\u0005\b\u0094\u0001\u0010NJ\u001b\u0010\u0095\u0001\u001a\u00020\b2\u0007\u0010\u0090\u0001\u001a\u00020BH\u0082 ¢\u0006\u0005\b\u0095\u0001\u0010NJU\u0010\u009a\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020B2\u0007\u0010\u0090\u0001\u001a\u00020B2\u0006\u0010\u001e\u001a\u00020B2\u0006\u0010\u001a\u001a\u00020\u00192\u000e\u0010\u0097\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u00010\u00142\u000e\u0010\u0099\u0001\u001a\t\u0012\u0005\u0012\u00030\u0098\u00010\u0014H\u0082 ¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J6\u0010\u009d\u0001\u001a\u00020\b2\u0007\u0010\u0091\u0001\u001a\u00020B2\u0007\u0010\u0090\u0001\u001a\u00020B2\u0006\u0010\u001a\u001a\u00020\u00192\u0007\u0010\u009c\u0001\u001a\u00020.H\u0082 ¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J#\u0010:\u001a\u00020\b2\u0007\u0010\u0088\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020BH\u0082 ¢\u0006\u0005\b:\u0010\u0093\u0001J\u0013\u0010\u009f\u0001\u001a\u00020\u0019H\u0082 ¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J.\u0010¢\u0001\u001a\u00020\b2\u0007\u0010\u0088\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020B2\u0007\u0010¡\u0001\u001a\u00020BH\u0082 ¢\u0006\u0006\b¢\u0001\u0010£\u0001J.\u0010¤\u0001\u001a\u00020\b2\u0007\u0010\u0088\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020B2\u0007\u0010¡\u0001\u001a\u00020BH\u0082 ¢\u0006\u0006\b¤\u0001\u0010£\u0001J\u001c\u0010¥\u0001\u001a\u00020B2\u0007\u0010\u0088\u0001\u001a\u00020BH\u0082 ¢\u0006\u0006\b¥\u0001\u0010\u008a\u0001J%\u0010§\u0001\u001a\u00020\b2\u0007\u0010\u0088\u0001\u001a\u00020B2\u0007\u0010¦\u0001\u001a\u00020BH\u0082 ¢\u0006\u0006\b§\u0001\u0010\u0093\u0001J\u001b\u0010¨\u0001\u001a\u00020\b2\u0007\u0010¦\u0001\u001a\u00020BH\u0082 ¢\u0006\u0005\b¨\u0001\u0010NJ\u001b\u0010©\u0001\u001a\u00020\b2\u0007\u0010\u0088\u0001\u001a\u00020BH\u0082 ¢\u0006\u0005\b©\u0001\u0010NJ$\u0010ª\u0001\u001a\u00020\b2\u0007\u0010¦\u0001\u001a\u00020B2\u0006\u0010L\u001a\u00020BH\u0082 ¢\u0006\u0006\bª\u0001\u0010\u0093\u0001J\u001a\u0010O\u001a\u00020.2\u0007\u0010¦\u0001\u001a\u00020BH\u0082 ¢\u0006\u0005\bO\u0010«\u0001J&\u0010\u00ad\u0001\u001a\u00030¬\u00012\u0007\u0010\u0088\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020BH\u0082 ¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J;\u00100\u001a\u00020*2\u0007\u0010\u0090\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020B2\u0006\u0010-\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.H\u0082 ¢\u0006\u0005\b0\u0010¯\u0001J-\u0010°\u0001\u001a\u00020\u00192\u0007\u0010\u0088\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020B2\u0006\u0010+\u001a\u00020*H\u0082 ¢\u0006\u0006\b°\u0001\u0010±\u0001J;\u00106\u001a\u00020B2\u0007\u0010\u0090\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020B2\u0006\u0010-\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.H\u0082 ¢\u0006\u0005\b6\u0010²\u0001J.\u0010´\u0001\u001a\u00020B2\u0007\u0010\u0090\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020B2\u0007\u0010³\u0001\u001a\u00020*H\u0082 ¢\u0006\u0006\b´\u0001\u0010µ\u0001J?\u0010¶\u0001\u001a\u00020\b2\u0007\u0010\u0090\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020B2\u0006\u0010o\u001a\u00020B2\u0010\u0010<\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u0014H\u0082 ¢\u0006\u0006\b¶\u0001\u0010·\u0001J%\u0010¸\u0001\u001a\u00020.2\u0007\u0010\u0090\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020BH\u0082 ¢\u0006\u0006\b¸\u0001\u0010¹\u0001J/\u0010º\u0001\u001a\u0004\u0018\u00010\u001d2\u0007\u0010\u0090\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020B2\u0006\u0010o\u001a\u00020BH\u0082 ¢\u0006\u0006\bº\u0001\u0010»\u0001J-\u0010¼\u0001\u001a\u00020.2\u0007\u0010\u0090\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020B2\u0006\u0010o\u001a\u00020BH\u0082 ¢\u0006\u0006\b¼\u0001\u0010½\u0001J-\u0010¾\u0001\u001a\u00020B2\u0007\u0010\u0090\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020B2\u0006\u0010o\u001a\u00020BH\u0082 ¢\u0006\u0006\b¾\u0001\u0010¿\u0001J-\u0010À\u0001\u001a\u00020\b2\u0007\u0010\u0090\u0001\u001a\u00020B2\u0007\u0010\u0091\u0001\u001a\u00020B2\u0006\u0010o\u001a\u00020BH\u0082 ¢\u0006\u0006\bÀ\u0001\u0010£\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010Á\u0001R\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010Â\u0001R\u001a\u0010Ä\u0001\u001a\u0005\u0018\u00010Ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0019\u0010\u0091\u0001\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010Æ\u0001R\u0019\u0010\u0088\u0001\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010Æ\u0001R\u0019\u0010\u0090\u0001\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010Æ\u0001R\u0019\u0010Ç\u0001\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010Æ\u0001R$\u0010É\u0001\u001a\u000f\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u001b0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R$\u0010Ë\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001d0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ê\u0001R*\u0010Í\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\f0Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u001e\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020*0Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Î\u0001R/\u0010Ò\u0001\u001a\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010Ð\u0001j\u000b\u0012\u0004\u0012\u00020\u0019\u0018\u0001`Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001b\u0010Ô\u0001\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u001b\u0010Ö\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001b\u0010Ø\u0001\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u0018\u0010Û\u0001\u001a\u00030Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u0018\u0010Þ\u0001\u001a\u00030Ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u0018\u0010á\u0001\u001a\u00030à\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u0018\u0010ã\u0001\u001a\u00030à\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010â\u0001R\u0018\u0010ä\u0001\u001a\u00030à\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010â\u0001R\u001e\u0010æ\u0001\u001a\t\u0012\u0004\u0012\u00020B0å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u0018\u0010è\u0001\u001a\u00030à\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010â\u0001R\u001f\u0010ê\u0001\u001a\n\u0012\u0005\u0012\u00030é\u00010Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010Î\u0001R\u001e\u0010ì\u0001\u001a\t\u0012\u0004\u0012\u00020B0ë\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R'\u0010ï\u0001\u001a\u00030î\u00018\u0000X\u0081\u0004¢\u0006\u0017\n\u0006\bï\u0001\u0010ð\u0001\u0012\u0005\bó\u0001\u0010\n\u001a\u0006\bñ\u0001\u0010ò\u0001R\u0018\u0010õ\u0001\u001a\u00030ô\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R0\u0010÷\u0001\u001a\u00020B2\u0006\u0010r\u001a\u00020B8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\b÷\u0001\u0010Æ\u0001\u001a\u0006\bø\u0001\u0010\u0087\u0001\"\u0005\b¢\u0001\u0010NR0\u0010ù\u0001\u001a\u00020B2\u0006\u0010r\u001a\u00020B8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\bù\u0001\u0010Æ\u0001\u001a\u0006\bú\u0001\u0010\u0087\u0001\"\u0005\b¤\u0001\u0010NR(\u0010û\u0001\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bû\u0001\u0010Æ\u0001\u001a\u0006\bü\u0001\u0010\u0087\u0001\"\u0005\bý\u0001\u0010NR(\u0010þ\u0001\u001a\u00020.2\u0006\u0010r\u001a\u00020.8F@BX\u0086\u000e¢\u0006\u000f\u001a\u0005\bþ\u0001\u0010P\"\u0006\bÿ\u0001\u0010\u0080\u0002R\u0014\u0010\u0082\u0002\u001a\u00020\u00198F¢\u0006\b\u001a\u0006\b\u0081\u0002\u0010 \u0001R\u0015\u0010\u0084\u0002\u001a\u00030¬\u00018F¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010\u0083\u0002¨\u0006\u0089\u0002"}, d2 = {"Lcom/dokar/quickjs/QuickJs;", "Ljava/io/Closeable;", "Lkotlinx/coroutines/CoroutineDispatcher;", "jobDispatcher", "Lcom/dokar/quickjs/ModuleLoader;", "moduleLoader", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;Lcom/dokar/quickjs/ModuleLoader;)V", "", "interruptEvaluation", "()V", "T", "Lkotlin/Function1;", "Lcom/dokar/quickjs/NativeLibraryLoader;", "block", "withNativeContext", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "cleanup", "onNativeClose", "(Lkotlin/jvm/functions/Function1;)V", "", "Lcom/dokar/quickjs/converter/TypeConverter;", "converters", "addTypeConverters", "([Lcom/dokar/quickjs/converter/TypeConverter;)V", "", ContentDisposition.Parameters.Name, "Lcom/dokar/quickjs/binding/ObjectBinding;", "binding", "", "parent", "defineBinding-NW8rdx8", "(Ljava/lang/String;Lcom/dokar/quickjs/binding/ObjectBinding;J)J", "defineBinding", "R", "Lcom/dokar/quickjs/binding/FunctionBinding;", "(Ljava/lang/String;Lcom/dokar/quickjs/binding/FunctionBinding;)V", "Lcom/dokar/quickjs/binding/AsyncFunctionBinding;", "(Ljava/lang/String;Lcom/dokar/quickjs/binding/AsyncFunctionBinding;)V", "code", "addModule", "(Ljava/lang/String;Ljava/lang/String;)V", "", "bytecode", "([B)V", ContentDisposition.Parameters.FileName, "", "asModule", "compile", "(Ljava/lang/String;Ljava/lang/String;Z)[B", "entryBytecode", "", "resolveModuleGraph", "([B)Ljava/util/Set;", "evaluate", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluateInternal", "gc", "close", "args", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "invokeAsyncFunction$quickjs_kt_quickjs_release", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "invokeAsyncFunction", "", "evalBlock", "evalAndAwait", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/dokar/quickjs/QuickJs$EvaluationSession;", "session", "isRoot", "evalInSession", "(Lcom/dokar/quickjs/QuickJs$EvaluationSession;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestInterruptIfOpen", "timeoutMillis", "resetInterruptState", "(J)V", "wasInterrupted", "()Z", "Lkotlin/Function0;", "withJsLockSync", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lcom/dokar/quickjs/QuickJs$EvaluationState;", "evaluation", "awaitEvaluateResult", "(Lcom/dokar/quickjs/QuickJs$EvaluationSession;Lcom/dokar/quickjs/QuickJs$EvaluationState;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleException", "(Lcom/dokar/quickjs/QuickJs$EvaluationSession;Lcom/dokar/quickjs/QuickJs$EvaluationState;Z)V", "hasModuleNormalizer", "baseName", "requestedName", "normalizeModule", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "loadModule", "(Ljava/lang/String;)Ljava/lang/Object;", "content", "getModuleSource", "(Ljava/lang/Object;)Ljava/lang/String;", "getModuleBytecode", "(Ljava/lang/Object;)[B", "onModuleCompiled", "(Ljava/lang/String;[B)V", "onModuleLoadFailed", "(Ljava/lang/String;)V", "loadModules", "(Lcom/dokar/quickjs/QuickJs$EvaluationSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Pair;", "promiseHandlesFromArgs", "([Ljava/lang/Object;)Lkotlin/Pair;", "handle", "onCallGetter", "(JLjava/lang/String;)Ljava/lang/Object;", "value", "onCallSetter", "(JLjava/lang/String;Ljava/lang/Object;)V", "onCallFunction", "(JLjava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", "", "exception", "setEvalException", "(Ljava/lang/Throwable;)V", "promiseId", "reason", "setUnhandledPromiseRejection", "(JLjava/lang/Object;)V", "clearHandledPromiseRejection", "withEvaluation", "(Lcom/dokar/quickjs/QuickJs$EvaluationSession;Lcom/dokar/quickjs/QuickJs$EvaluationState;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "withEvaluationSession", "(Lcom/dokar/quickjs/QuickJs$EvaluationSession;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "signalRuntimeProgress", "ensureNotClosed", "newRuntime", "()J", "runtime", "newContext", "(J)J", "Ljava/lang/Class;", "classes", "enableModuleLoader", "initGlobals", "(J[Ljava/lang/Class;Z)J", "context", "globals", "releaseGlobals", "(JJ)V", "releaseRuntime", "releaseContext", "Lcom/dokar/quickjs/binding/JsProperty;", "properties", "Lcom/dokar/quickjs/binding/JsFunction;", "functions", "defineObject", "(JJJLjava/lang/String;[Lcom/dokar/quickjs/binding/JsProperty;[Lcom/dokar/quickjs/binding/JsFunction;)J", "isAsync", "defineFunction", "(JJLjava/lang/String;Z)V", "nativeGetVersion", "()Ljava/lang/String;", "byteCount", "setMemoryLimit", "(JJJ)V", "setMaxStackSize", "installInterrupt", "state", "freeInterrupt", "requestInterrupt", "updateStackTop", "resetInterrupt", "(J)Z", "Lcom/dokar/quickjs/MemoryUsage;", "getMemoryUsage", "(JJ)Lcom/dokar/quickjs/MemoryUsage;", "(JJLjava/lang/String;Ljava/lang/String;Z)[B", "resolveModuleGraphBytecode", "(JJ[B)Ljava/lang/String;", "(JJLjava/lang/String;Ljava/lang/String;Z)J", "buffer", "evaluateBytecode", "(JJ[B)J", "invokeJsFunction", "(JJJ[Ljava/lang/Object;)V", "executePendingJob", "(JJ)Z", "getEvaluateResult", "(JJJ)Ljava/lang/Object;", "isEvaluateResultPending", "(JJJ)Z", "getEvaluateResultPromiseId", "(JJJ)J", "releaseEvaluateResult", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lcom/dokar/quickjs/ModuleLoader;", "Lcom/dokar/quickjs/ModuleNormalizer;", "moduleNormalizer", "Lcom/dokar/quickjs/ModuleNormalizer;", "J", "interruptState", "", "objectBindings", "Ljava/util/Map;", "globalFunctions", "", "nativeCloseHandlers", "Ljava/util/List;", "modules", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "resolvingModuleNames", "Ljava/util/LinkedHashSet;", "evalException", "Ljava/lang/Throwable;", "currentEvaluationSession", "Lcom/dokar/quickjs/QuickJs$EvaluationSession;", "currentEvaluation", "Lcom/dokar/quickjs/QuickJs$EvaluationState;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/sync/Mutex;", "jsMutex", "Lkotlinx/coroutines/sync/Mutex;", "interruptMutex", "rootEvaluationMutex", "Lkotlinx/coroutines/flow/MutableStateFlow;", "runtimeProgress", "Lkotlinx/coroutines/flow/MutableStateFlow;", "jobsMutex", "Lcom/dokar/quickjs/QuickJs$AsyncJob;", "asyncJobs", "", "activeEvaluateResults", "Ljava/util/Set;", "Lcom/dokar/quickjs/converter/TypeConverters;", "typeConverters", "Lcom/dokar/quickjs/converter/TypeConverters;", "getTypeConverters", "()Lcom/dokar/quickjs/converter/TypeConverters;", "getTypeConverters$annotations", "Lkotlin/concurrent/atomics/AtomicBoolean;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "memoryLimit", "getMemoryLimit", "maxStackSize", "getMaxStackSize", "evaluationTimeoutMillis", "getEvaluationTimeoutMillis", "setEvaluationTimeoutMillis", "isClosed", "setClosed", "(Z)V", "getVersion", "version", "()Lcom/dokar/quickjs/MemoryUsage;", "memoryUsage", "Companion", "AsyncJob", "EvaluationState", "EvaluationSession", "quickjs-kt:quickjs_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: classes.dex */
public final class QuickJs implements Closeable {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private final Set<Long> activeEvaluateResults;
    private final List<AsyncJob> asyncJobs;
    private final AtomicBoolean closed;
    private long context;
    private final CoroutineScope coroutineScope;
    private EvaluationState currentEvaluation;
    private EvaluationSession currentEvaluationSession;
    private Throwable evalException;
    private long evaluationTimeoutMillis;
    private final CoroutineExceptionHandler exceptionHandler;
    private final Map<String, Object> globalFunctions;
    private long globals;
    private final Mutex interruptMutex;
    private long interruptState;
    private final CoroutineDispatcher jobDispatcher;
    private final Mutex jobsMutex;
    private final Mutex jsMutex;
    private long maxStackSize;
    private long memoryLimit;
    private final ModuleLoader moduleLoader;
    private final ModuleNormalizer moduleNormalizer;
    private final List<byte[]> modules;
    private final List<Function1> nativeCloseHandlers;
    private final Map<Long, ObjectBinding> objectBindings;
    private LinkedHashSet<String> resolvingModuleNames;
    private final Mutex rootEvaluationMutex;
    private long runtime;
    private final MutableStateFlow runtimeProgress;
    private final TypeConverters typeConverters;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class AsyncJob {
        public final StandaloneCoroutine job;
        public final EvaluationSession session;

        public AsyncJob(StandaloneCoroutine standaloneCoroutine, EvaluationSession evaluationSession) {
            evaluationSession.getClass();
            this.job = standaloneCoroutine;
            this.session = evaluationSession;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AsyncJob)) {
                return false;
            }
            AsyncJob asyncJob = (AsyncJob) obj;
            return this.job.equals(asyncJob.job) && Intrinsics.areEqual(this.session, asyncJob.session);
        }

        public final int hashCode() {
            return this.session.hashCode() + (this.job.hashCode() * 31);
        }

        public final String toString() {
            return "AsyncJob(job=" + this.job + ", session=" + this.session + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Companion {
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class EvaluationSession extends AbstractCoroutineContextElement {
        public static final NativeLibraryLoader Key = new NativeLibraryLoader();
        public final LinkedHashMap evaluations;
        public final LinkedHashMap unhandledRejections;

        public EvaluationSession() {
            super(Key);
            this.evaluations = new LinkedHashMap();
            this.unhandledRejections = new LinkedHashMap();
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class EvaluationState {
        public Throwable exception;
        public long handle;
        public long promiseId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EvaluationState)) {
                return false;
            }
            EvaluationState evaluationState = (EvaluationState) obj;
            return this.handle == evaluationState.handle && this.promiseId == evaluationState.promiseId && Intrinsics.areEqual(this.exception, evaluationState.exception);
        }

        public final int hashCode() {
            int iM = IntIntPair$$ExternalSyntheticOutline0.m(Long.hashCode(this.handle) * 31, 31, this.promiseId);
            Throwable th = this.exception;
            return iM + (th == null ? 0 : th.hashCode());
        }

        public final String toString() {
            long j = this.handle;
            long j2 = this.promiseId;
            Throwable th = this.exception;
            StringBuilder sbM = Fragment$5$$ExternalSyntheticOutline0.m(j, "EvaluationState(handle=", ", promiseId=");
            sbM.append(j2);
            sbM.append(", exception=");
            sbM.append(th);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.dokar.quickjs.QuickJs$awaitEvaluateResult$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public long J$0;
        public EvaluationSession L$0;
        public EvaluationState L$1;
        public Object L$2;
        public Mutex L$3;
        public boolean Z$0;
        public boolean Z$1;
        public boolean Z$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QuickJs.this.awaitEvaluateResult(null, null, false, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.dokar.quickjs.QuickJs$awaitEvaluateResult$4, reason: invalid class name */
    public final class AnonymousClass4 extends SuspendLambda implements Function2 {
        public final /* synthetic */ long $observedProgress;
        public /* synthetic */ long J$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(long j, Continuation continuation) {
            super(2, continuation);
            this.$observedProgress = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$observedProgress, continuation);
            anonymousClass4.J$0 = ((Number) obj).longValue();
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create(Long.valueOf(((Number) obj).longValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long j = this.J$0;
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(j != this.$observedProgress);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.dokar.quickjs.QuickJs$evalAndAwait$1, reason: invalid class name and case insensitive filesystem */
    public final class C00571 extends ContinuationImpl {
        public Function1 L$0;
        public Mutex L$2;
        public JobImpl L$3;
        public int label;
        public /* synthetic */ Object result;

        public C00571(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QuickJs.this.evalAndAwait(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.dokar.quickjs.QuickJs$evalInSession$1, reason: invalid class name and case insensitive filesystem */
    public final class C00581 extends ContinuationImpl {
        public long J$0;
        public EvaluationSession L$0;
        public Function1 L$1;
        public EvaluationSession L$11;
        public Ref$ObjectRef L$12;
        public Ref$ObjectRef L$2;
        public EvaluationState L$3;
        public Object L$4;
        public Object L$5;
        public Ref$ObjectRef L$7;
        public EvaluationState L$8;
        public QuickJs L$9;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C00581(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QuickJs.this.evalInSession(null, false, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.dokar.quickjs.QuickJs$evaluateInternal$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function1 {
        public final /* synthetic */ Object $bytecode;
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Object obj, Object obj2, Continuation continuation, byte b) {
            super(1, continuation);
            this.$r8$classId = b;
            this.this$0 = obj;
            this.$bytecode = obj2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj = this.$bytecode;
            Object obj2 = this.this$0;
            switch (b) {
                case 0:
                    return new AnonymousClass2((QuickJs) obj2, (byte[]) obj, continuation, (byte) 0);
                case 1:
                    return new AnonymousClass2((Animatable) obj2, obj, continuation, (byte) 1);
                default:
                    return new AnonymousClass2((List) obj2, (MusicDatabase) obj, continuation, (byte) 2);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            Continuation continuation = (Continuation) obj;
            switch (b) {
                case 0:
                    return ((AnonymousClass2) create(continuation)).invokeSuspend(unit);
                case 1:
                    ((AnonymousClass2) create(continuation)).invokeSuspend(unit);
                    return unit;
                default:
                    return ((AnonymousClass2) create(continuation)).invokeSuspend(unit);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            Object obj2 = this.$bytecode;
            Object obj3 = this.this$0;
            switch (b) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    QuickJs quickJs = (QuickJs) obj3;
                    return new Long(quickJs.evaluateBytecode(quickJs.context, quickJs.globals, (byte[]) obj2));
                case 1:
                    ResultKt.throwOnFailure(obj);
                    Animatable animatable = (Animatable) obj3;
                    animatable.endAnimation();
                    Object objClampToBounds = animatable.clampToBounds(obj2);
                    animatable.internalState.value$delegate.setValue(objClampToBounds);
                    animatable.targetValue$delegate.setValue(objClampToBounds);
                    return Unit.INSTANCE;
                default:
                    ResultKt.throwOnFailure(obj);
                    List<MediaMetadata> list = (List) obj3;
                    MusicDatabase musicDatabase = (MusicDatabase) obj2;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (MediaMetadata mediaMetadata : list) {
                        musicDatabase.insert(mediaMetadata, new DatabaseDao$$ExternalSyntheticLambda0((byte) 0));
                        arrayList.add(mediaMetadata.id);
                    }
                    return arrayList;
            }
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.dokar.quickjs.QuickJs$loadModules$1, reason: invalid class name and case insensitive filesystem */
    public final class C00601 extends ContinuationImpl {
        public EvaluationSession L$0;
        public Mutex L$1;
        public int label;
        public /* synthetic */ Object result;

        public C00601(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QuickJs.this.loadModules(null, this);
        }
    }

    static {
        synchronized (NativeLibraryLoader.INSTANCE) {
            String property = System.getProperty("com.dokar.quickjs.library.path");
            String property2 = System.getProperty("com.dokar.quickjs.library.name");
            if (property == null || property2 == null) {
                System.loadLibrary("quickjs");
                return;
            }
            File file = new File(property, property2);
            if (file.exists()) {
                System.load(file.getAbsolutePath());
                return;
            }
            throw new IllegalStateException(("Cannot find a suitable QuickJS binary at the configured path (com.dokar.quickjs.library.path = " + property + "). File " + file + " does not exist.").toString());
        }
    }

    private QuickJs(CoroutineDispatcher coroutineDispatcher, ModuleLoader moduleLoader) throws QuickJsException {
        this.jobDispatcher = coroutineDispatcher;
        this.objectBindings = new LinkedHashMap();
        this.globalFunctions = new LinkedHashMap();
        this.nativeCloseHandlers = new ArrayList();
        this.modules = new ArrayList();
        QuickJs$special$$inlined$CoroutineExceptionHandler$1 quickJs$special$$inlined$CoroutineExceptionHandler$1 = new QuickJs$special$$inlined$CoroutineExceptionHandler$1(this);
        this.exceptionHandler = quickJs$special$$inlined$CoroutineExceptionHandler$1;
        this.coroutineScope = AwaitKt.CoroutineScope(coroutineDispatcher.plus(quickJs$special$$inlined$CoroutineExceptionHandler$1));
        this.jsMutex = new MutexImpl();
        this.interruptMutex = new MutexImpl();
        this.rootEvaluationMutex = new MutexImpl();
        this.runtimeProgress = StateFlowKt.MutableStateFlow(0L);
        this.jobsMutex = new MutexImpl();
        this.asyncJobs = new ArrayList();
        this.activeEvaluateResults = new LinkedHashSet();
        this.typeConverters = new TypeConverters();
        this.closed = new AtomicBoolean(false);
        this.memoryLimit = -1L;
        this.maxStackSize = 262144L;
        this.evaluationTimeoutMillis = -1L;
        try {
            long jNewRuntime = newRuntime();
            this.runtime = jNewRuntime;
            this.interruptState = installInterrupt(jNewRuntime);
            this.context = newContext(this.runtime);
            try {
                this.globals = initGlobals(this.runtime, new Class[]{Unit.class, UByteArray.class}, false);
            } finally {
                close();
            }
        } catch (QuickJsException e) {
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:50:0x0121, B:56:0x012f], limit reached: 131 */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0226 A[Catch: all -> 0x020c, TryCatch #4 {all -> 0x020c, blocks: (B:23:0x00b5, B:25:0x00bd, B:41:0x00e9, B:112:0x0223, B:113:0x0225, B:114:0x0226, B:115:0x022d), top: B:126:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bd A[Catch: all -> 0x020c, TRY_LEAVE, TryCatch #4 {all -> 0x020c, blocks: (B:23:0x00b5, B:25:0x00bd, B:41:0x00e9, B:112:0x0223, B:113:0x0225, B:114:0x0226, B:115:0x022d), top: B:126:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0143 A[Catch: all -> 0x012c, TryCatch #3 {all -> 0x012c, blocks: (B:48:0x011d, B:50:0x0121, B:57:0x0130, B:58:0x013d, B:60:0x0143, B:62:0x0150, B:64:0x0158, B:66:0x015f, B:68:0x0173), top: B:124:0x011d }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0173 A[Catch: all -> 0x012c, LOOP:2: B:67:0x0171->B:68:0x0173, LOOP_END, TRY_LEAVE, TryCatch #3 {all -> 0x012c, blocks: (B:48:0x011d, B:50:0x0121, B:57:0x0130, B:58:0x013d, B:60:0x0143, B:62:0x0150, B:64:0x0158, B:66:0x015f, B:68:0x0173), top: B:124:0x011d }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b2  */
    /* JADX WARN: Type inference failed for: r3v6, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x01de -> B:95:0x01e1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x0208 -> B:100:0x020a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object awaitEvaluateResult(EvaluationSession evaluationSession, EvaluationState evaluationState, boolean z, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        EvaluationSession evaluationSession2;
        boolean z2;
        AnonymousClass1 anonymousClass12;
        EvaluationState evaluationState2;
        long j;
        EvaluationState evaluationState3;
        boolean z3;
        EvaluationSession evaluationSession3;
        AnonymousClass1 anonymousClass13;
        boolean zIsEvaluateResultPending;
        Ref$BooleanRef ref$BooleanRef;
        ArrayList arrayList;
        EvaluationState evaluationState4;
        boolean z4;
        Mutex mutex;
        boolean z5;
        Ref$BooleanRef ref$BooleanRef2;
        int size;
        int i;
        boolean z6;
        Mutex mutex2;
        EvaluationState evaluationState5;
        EvaluationSession evaluationSession4;
        AnonymousClass1 anonymousClass14;
        EvaluationSession evaluationSession5;
        EvaluationSession evaluationSession6;
        boolean z7;
        ?? r9;
        EvaluationSession evaluationSession7;
        Mutex mutex3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        int i3 = anonymousClass1.label;
        int i4 = 1;
        Mutex mutex4 = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            evaluationSession2 = evaluationSession;
            z2 = z;
            anonymousClass12 = anonymousClass1;
            evaluationState2 = evaluationState;
            long jLongValue = ((Number) ((StateFlowImpl) this.runtimeProgress).getValue()).longValue();
            mutex3 = this.jsMutex;
            anonymousClass12.L$0 = evaluationSession2;
            anonymousClass12.L$1 = evaluationState2;
            anonymousClass12.L$2 = mutex3;
            anonymousClass12.L$3 = mutex4;
            anonymousClass12.Z$0 = z2;
            anonymousClass12.J$0 = jLongValue;
            anonymousClass12.label = i4;
            if (mutex3.lock(anonymousClass12) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                z5 = anonymousClass1.Z$2;
                zIsEvaluateResultPending = anonymousClass1.Z$1;
                long j2 = anonymousClass1.J$0;
                z4 = anonymousClass1.Z$0;
                Mutex mutex5 = anonymousClass1.L$3;
                Ref$BooleanRef ref$BooleanRef3 = (Ref$BooleanRef) anonymousClass1.L$2;
                evaluationState4 = anonymousClass1.L$1;
                evaluationSession3 = anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                ref$BooleanRef2 = ref$BooleanRef3;
                mutex = mutex5;
                j = j2;
                ref$BooleanRef2.element = evaluationState4.exception == null || !evaluationSession3.unhandledRejections.isEmpty();
                List<AsyncJob> list = this.asyncJobs;
                ArrayList arrayList2 = new ArrayList();
                while (r9.hasNext()) {
                }
                Ref$BooleanRef ref$BooleanRef4 = ref$BooleanRef2;
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                }
                mutex.unlock(null);
                anonymousClass13 = anonymousClass1;
                z3 = z5;
                z2 = z4;
                evaluationState3 = evaluationState4;
                ref$BooleanRef = ref$BooleanRef4;
                if (ref$BooleanRef.element) {
                }
                return Unit.INSTANCE;
            }
            if (i3 != 3) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = anonymousClass1.Z$0;
            EvaluationState evaluationState6 = anonymousClass1.L$1;
            EvaluationSession evaluationSession8 = anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            evaluationSession2 = evaluationSession8;
            anonymousClass13 = anonymousClass1;
            evaluationState2 = evaluationState6;
            anonymousClass12 = anonymousClass13;
            i4 = 1;
            mutex4 = null;
            long jLongValue2 = ((Number) ((StateFlowImpl) this.runtimeProgress).getValue()).longValue();
            mutex3 = this.jsMutex;
            anonymousClass12.L$0 = evaluationSession2;
            anonymousClass12.L$1 = evaluationState2;
            anonymousClass12.L$2 = mutex3;
            anonymousClass12.L$3 = mutex4;
            anonymousClass12.Z$0 = z2;
            anonymousClass12.J$0 = jLongValue2;
            anonymousClass12.label = i4;
            if (mutex3.lock(anonymousClass12) != coroutineSingletons) {
                z6 = z2;
                j = jLongValue2;
                mutex2 = mutex3;
                evaluationState5 = evaluationState2;
                evaluationSession4 = evaluationSession2;
                anonymousClass14 = anonymousClass12;
                try {
                    if (!this.closed.get()) {
                        throw new CancellationException("Already closed.");
                    }
                    try {
                        try {
                            try {
                                evaluationSession5 = this.currentEvaluationSession;
                                this.currentEvaluationSession = evaluationSession4;
                                boolean z8 = false;
                                while (true) {
                                    try {
                                        z7 = z6;
                                        boolean zExecutePendingJob = executePendingJob(this.context, this.globals);
                                        r9 = (z8 || zExecutePendingJob) ? i4 : 0;
                                        if (!zExecutePendingJob) {
                                            break;
                                        }
                                        z6 = z7;
                                        z8 = r9 == true ? 1 : 0;
                                        i4 = 1;
                                    } catch (Throwable th) {
                                        th = th;
                                        evaluationSession6 = evaluationSession5;
                                    }
                                }
                                zIsEvaluateResultPending = isEvaluateResultPending(this.context, this.globals, evaluationState5.handle);
                                this.currentEvaluationSession = evaluationSession6;
                                mutex2.unlock(null);
                                ref$BooleanRef = new Ref$BooleanRef();
                                if (!z7) {
                                    anonymousClass13 = anonymousClass14;
                                    arrayList = EmptyList.INSTANCE;
                                    z2 = z7;
                                    evaluationSession3 = evaluationSession7;
                                    z3 = r9;
                                    if (ref$BooleanRef.element) {
                                    }
                                    return Unit.INSTANCE;
                                }
                                Mutex mutex6 = this.jobsMutex;
                                anonymousClass14.L$0 = evaluationSession7;
                                anonymousClass14.L$1 = evaluationState3;
                                anonymousClass14.L$2 = ref$BooleanRef;
                                anonymousClass14.L$3 = mutex6;
                                anonymousClass14.Z$0 = z7;
                                anonymousClass14.J$0 = j;
                                anonymousClass14.Z$1 = zIsEvaluateResultPending;
                                anonymousClass14.Z$2 = r9;
                                anonymousClass14.label = 2;
                                if (mutex6.lock(anonymousClass14) != coroutineSingletons) {
                                    anonymousClass1 = anonymousClass14;
                                    ref$BooleanRef2 = ref$BooleanRef;
                                    z4 = z7;
                                    evaluationSession3 = evaluationSession7;
                                    evaluationState4 = evaluationState3;
                                    mutex = mutex6;
                                    z5 = r9 == true ? 1 : 0;
                                    try {
                                        ref$BooleanRef2.element = evaluationState4.exception == null || !evaluationSession3.unhandledRejections.isEmpty();
                                        List<AsyncJob> list2 = this.asyncJobs;
                                        ArrayList arrayList22 = new ArrayList();
                                        for (Object obj2 : list2) {
                                            AsyncJob asyncJob = (AsyncJob) obj2;
                                            Ref$BooleanRef ref$BooleanRef5 = ref$BooleanRef2;
                                            if (asyncJob.session == evaluationSession3 && asyncJob.job.isActive()) {
                                                arrayList22.add(obj2);
                                            }
                                            ref$BooleanRef2 = ref$BooleanRef5;
                                        }
                                        Ref$BooleanRef ref$BooleanRef42 = ref$BooleanRef2;
                                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList22, 10));
                                        size = arrayList22.size();
                                        i = 0;
                                        while (i < size) {
                                            Object obj3 = arrayList22.get(i);
                                            i++;
                                            arrayList.add(((AsyncJob) obj3).job);
                                        }
                                        mutex.unlock(null);
                                        anonymousClass13 = anonymousClass1;
                                        z3 = z5;
                                        z2 = z4;
                                        evaluationState3 = evaluationState4;
                                        ref$BooleanRef = ref$BooleanRef42;
                                        if (ref$BooleanRef.element) {
                                            Iterator it = arrayList.iterator();
                                            while (it.hasNext()) {
                                                ((Job) it.next()).cancel(null);
                                            }
                                        } else {
                                            boolean zIsEmpty = arrayList.isEmpty();
                                            boolean z9 = ((Number) ((StateFlowImpl) this.runtimeProgress).getValue()).longValue() == j;
                                            if (z3) {
                                                signalRuntimeProgress();
                                            }
                                            if (zIsEvaluateResultPending || !zIsEmpty || !z9) {
                                                if (zIsEvaluateResultPending || !zIsEmpty) {
                                                    MutableStateFlow mutableStateFlow = this.runtimeProgress;
                                                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(j, null);
                                                    anonymousClass13.L$0 = evaluationSession3;
                                                    anonymousClass13.L$1 = evaluationState3;
                                                    anonymousClass13.L$2 = null;
                                                    anonymousClass13.L$3 = null;
                                                    anonymousClass13.Z$0 = z2;
                                                    anonymousClass13.J$0 = j;
                                                    anonymousClass13.Z$1 = zIsEvaluateResultPending;
                                                    anonymousClass13.Z$2 = z3;
                                                    anonymousClass13.label = 3;
                                                    if (StateFlowKt.first(mutableStateFlow, anonymousClass4, anonymousClass13) != coroutineSingletons) {
                                                        evaluationSession2 = evaluationSession3;
                                                        evaluationState2 = evaluationState3;
                                                        anonymousClass12 = anonymousClass13;
                                                        i4 = 1;
                                                        mutex4 = null;
                                                        long jLongValue22 = ((Number) ((StateFlowImpl) this.runtimeProgress).getValue()).longValue();
                                                        mutex3 = this.jsMutex;
                                                        anonymousClass12.L$0 = evaluationSession2;
                                                        anonymousClass12.L$1 = evaluationState2;
                                                        anonymousClass12.L$2 = mutex3;
                                                        anonymousClass12.L$3 = mutex4;
                                                        anonymousClass12.Z$0 = z2;
                                                        anonymousClass12.J$0 = jLongValue22;
                                                        anonymousClass12.label = i4;
                                                        if (mutex3.lock(anonymousClass12) != coroutineSingletons) {
                                                        }
                                                    }
                                                } else {
                                                    anonymousClass12 = anonymousClass13;
                                                    evaluationSession2 = evaluationSession3;
                                                    evaluationState2 = evaluationState3;
                                                    i4 = 1;
                                                    mutex4 = null;
                                                    long jLongValue222 = ((Number) ((StateFlowImpl) this.runtimeProgress).getValue()).longValue();
                                                    mutex3 = this.jsMutex;
                                                    anonymousClass12.L$0 = evaluationSession2;
                                                    anonymousClass12.L$1 = evaluationState2;
                                                    anonymousClass12.L$2 = mutex3;
                                                    anonymousClass12.L$3 = mutex4;
                                                    anonymousClass12.Z$0 = z2;
                                                    anonymousClass12.J$0 = jLongValue222;
                                                    anonymousClass12.label = i4;
                                                    if (mutex3.lock(anonymousClass12) != coroutineSingletons) {
                                                    }
                                                }
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th2) {
                                        mutex.unlock(null);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                evaluationSession6 = evaluationSession5;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            evaluationSession6 = evaluationSession5;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        this.currentEvaluationSession = evaluationSession6;
                        throw th;
                    }
                    evaluationState3 = evaluationState5;
                    evaluationSession6 = evaluationSession5;
                    evaluationSession7 = evaluationSession4;
                } catch (Throwable th6) {
                    mutex2.unlock(null);
                    throw th6;
                }
            }
            return coroutineSingletons;
        }
        long j3 = anonymousClass1.J$0;
        boolean z10 = anonymousClass1.Z$0;
        Mutex mutex7 = (Mutex) anonymousClass1.L$2;
        EvaluationState evaluationState7 = anonymousClass1.L$1;
        EvaluationSession evaluationSession9 = anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        anonymousClass14 = anonymousClass1;
        j = j3;
        z6 = z10;
        evaluationState5 = evaluationState7;
        evaluationSession4 = evaluationSession9;
        mutex2 = mutex7;
        if (!this.closed.get()) {
        }
    }

    private final void clearHandledPromiseRejection(long promiseId) {
        if (this.closed.get()) {
            return;
        }
        EvaluationSession evaluationSession = this.currentEvaluationSession;
        Mutex mutex = this.jobsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        if (evaluationSession == null) {
            this.evalException = null;
        } else {
            EvaluationState evaluationState = (EvaluationState) evaluationSession.evaluations.get(Long.valueOf(promiseId));
            if (evaluationState != null) {
                evaluationState.exception = null;
            }
            evaluationSession.unhandledRejections.remove(Long.valueOf(promiseId));
        }
        mutex.unlock(null);
    }

    private final native byte[] compile(long context, long globals, String filename, String code, boolean asModule);

    public static /* synthetic */ byte[] compile$default(QuickJs quickJs, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "main.js";
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return quickJs.compile(str, str2, z);
    }

    /* renamed from: defineBinding-NW8rdx8$default, reason: not valid java name */
    public static long m893defineBindingNW8rdx8$default(QuickJs quickJs, String str, ObjectBinding objectBinding, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = -1;
        }
        return quickJs.m894defineBindingNW8rdx8(str, objectBinding, j);
    }

    private final native void defineFunction(long globals, long context, String name, boolean isAsync);

    private final native long defineObject(long globals, long context, long parent, String name, JsProperty[] properties, JsFunction[] functions);

    private final void ensureNotClosed() throws QuickJsException {
        if (this.closed.get() || this.runtime == 0 || this.context == 0 || this.globals == 0) {
            throw new QuickJsException("Already closed.", null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:14:0x0030, B:49:0x00c5, B:51:0x00d4, B:53:0x00da, B:54:0x00e3, B:55:0x00e4, B:56:0x00e5, B:57:0x00ec), top: B:62:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e5 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:14:0x0030, B:49:0x00c5, B:51:0x00d4, B:53:0x00da, B:54:0x00e3, B:55:0x00e4, B:56:0x00e5, B:57:0x00ec), top: B:62:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.dokar.quickjs.QuickJs, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r13v1, types: [kotlinx.coroutines.JobImpl] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object evalAndAwait(Function1 function1, Continuation continuation) throws Throwable {
        C00571 c00571;
        Mutex mutex;
        Function1 function12;
        JobImpl jobImpl;
        JobImpl jobImpl2;
        if (continuation instanceof C00571) {
            c00571 = (C00571) continuation;
            int i = c00571.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00571.label = i - Integer.MIN_VALUE;
            } else {
                c00571 = new C00571(continuation);
            }
        }
        Object objEvalInSession = c00571.result;
        ?? r1 = c00571.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(objEvalInSession);
                    ensureNotClosed();
                    EvaluationSession evaluationSession = (EvaluationSession) c00571.getContext().get(EvaluationSession.Key);
                    if (evaluationSession != null) {
                        c00571.L$0 = null;
                        c00571.label = 1;
                        Object objEvalInSession2 = evalInSession(evaluationSession, false, function1, c00571);
                        if (objEvalInSession2 != coroutineSingletons) {
                            return objEvalInSession2;
                        }
                    } else {
                        Mutex mutex2 = this.rootEvaluationMutex;
                        c00571.L$0 = function1;
                        c00571.L$2 = mutex2;
                        c00571.label = 2;
                        if (mutex2.lock(c00571) != coroutineSingletons) {
                            mutex = mutex2;
                            function12 = function1;
                        }
                    }
                    return coroutineSingletons;
                }
                if (r1 == 1) {
                    ResultKt.throwOnFailure(objEvalInSession);
                    return objEvalInSession;
                }
                if (r1 != 2) {
                    if (r1 != 3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jobImpl2 = c00571.L$3;
                    mutex = c00571.L$2;
                    try {
                        ResultKt.throwOnFailure(objEvalInSession);
                        jobImpl2.complete$1();
                        resetInterruptState(0L);
                        mutex.unlock(null);
                        return objEvalInSession;
                    } catch (QuickJsException e) {
                        e = e;
                        AwaitKt.ensureActive(c00571.getContext());
                        if (!this.closed.get()) {
                            throw new CancellationException("Already closed.");
                        }
                        if (wasInterrupted()) {
                            throw new QuickJsInterruptedException(e.getMessage(), null, 2, null);
                        }
                        throw e;
                    }
                }
                Mutex mutex3 = c00571.L$2;
                Function1 function13 = c00571.L$0;
                ResultKt.throwOnFailure(objEvalInSession);
                mutex = mutex3;
                function12 = function13;
                EvaluationSession evaluationSession2 = new EvaluationSession();
                c00571.L$0 = null;
                c00571.L$2 = mutex;
                c00571.L$3 = jobImpl;
                c00571.label = 3;
                objEvalInSession = evalInSession(evaluationSession2, true, function12, c00571);
                if (objEvalInSession != coroutineSingletons) {
                    jobImpl2 = jobImpl;
                    jobImpl2.complete$1();
                    resetInterruptState(0L);
                    mutex.unlock(null);
                    return objEvalInSession;
                }
                return coroutineSingletons;
            } catch (QuickJsException e2) {
                e = e2;
                AwaitKt.ensureActive(c00571.getContext());
                if (!this.closed.get()) {
                }
            } catch (Throwable th2) {
                th = th2;
                function1 = jobImpl;
                function1.complete$1();
                resetInterruptState(0L);
                throw th;
            }
            this.evalException = null;
            resetInterruptState(this.evaluationTimeoutMillis);
            jobImpl = new JobImpl(AwaitKt.getJob(c00571.getContext()));
            jobImpl.invokeOnCompletion(new DiskLruCache$$ExternalSyntheticLambda0((byte) 18, this));
        } catch (Throwable th3) {
            r1.unlock(null);
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit evalAndAwait$lambda$0$0(QuickJs quickJs, Throwable th) {
        if (th instanceof CancellationException) {
            quickJs.requestInterruptIfOpen();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x030a A[Catch: all -> 0x0304, TryCatch #22 {all -> 0x0304, blocks: (B:137:0x0301, B:138:0x0303, B:143:0x030a, B:144:0x0315), top: B:259:0x0283 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0285 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0201 A[Catch: all -> 0x0219, TryCatch #33 {all -> 0x0219, blocks: (B:77:0x01f9, B:79:0x0201, B:81:0x0216, B:85:0x021f), top: B:280:0x01f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x027a  */
    /* JADX WARN: Type inference failed for: r10v11, types: [com.dokar.quickjs.QuickJs$EvaluationState] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.dokar.quickjs.QuickJs, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v54, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.dokar.quickjs.QuickJs$EvaluationState] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [com.dokar.quickjs.QuickJs$EvaluationState, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [com.dokar.quickjs.QuickJs$EvaluationState] */
    /* JADX WARN: Type inference failed for: r4v32, types: [com.dokar.quickjs.QuickJs$EvaluationState] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v38, types: [com.dokar.quickjs.QuickJs$EvaluationState] */
    /* JADX WARN: Type inference failed for: r4v39, types: [int] */
    /* JADX WARN: Type inference failed for: r4v40, types: [int] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object evalInSession(EvaluationSession evaluationSession, boolean z, Function1 function1, Continuation continuation) throws Throwable {
        C00581 c00581;
        EvaluationState evaluationState;
        ?? r12;
        EvaluationState evaluationState2;
        EvaluationSession evaluationSession2;
        ?? r5;
        CoroutineSingletons coroutineSingletons;
        Throwable th;
        Ref$ObjectRef ref$ObjectRef;
        ?? r3;
        EvaluationSession evaluationSession3;
        Long l;
        Throwable th2;
        Ref$ObjectRef ref$ObjectRefM5m;
        EvaluationState evaluationState3;
        boolean z2;
        Function1 function12;
        Mutex mutex;
        Function1 function13;
        EvaluationSession evaluationSession4;
        boolean z3;
        EvaluationState evaluationState4;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Mutex mutex2;
        Mutex mutex3;
        ?? r4;
        Ref$ObjectRef ref$ObjectRef4;
        EvaluationSession evaluationSession5;
        EvaluationState evaluationState5;
        QuickJs quickJs;
        Mutex mutex4;
        EvaluationSession evaluationSession6;
        EvaluationSession evaluationSession7;
        QuickJs quickJs2;
        Ref$ObjectRef ref$ObjectRef5;
        EvaluationSession evaluationSession8;
        EvaluationState evaluationState6;
        Ref$ObjectRef ref$ObjectRef6;
        Mutex mutex5;
        Ref$ObjectRef ref$ObjectRef7;
        Ref$ObjectRef ref$ObjectRef8;
        Ref$ObjectRef ref$ObjectRef9;
        EvaluationSession evaluationSession9;
        long j;
        Mutex mutex6;
        CoroutineSingletons coroutineSingletons2;
        Mutex mutex7;
        Ref$ObjectRef ref$ObjectRef10;
        Ref$ObjectRef ref$ObjectRef11;
        Ref$ObjectRef ref$ObjectRef12;
        Object obj;
        CoroutineSingletons coroutineSingletons3;
        String str;
        CoroutineSingletons coroutineSingletons4;
        EvaluationSession evaluationSession10;
        CoroutineSingletons coroutineSingletons5;
        CoroutineSingletons coroutineSingletons6;
        ?? Lock;
        Mutex mutex8;
        Ref$ObjectRef ref$ObjectRef13;
        CoroutineSingletons coroutineSingletons7;
        EvaluationSession evaluationSession11;
        CoroutineSingletons coroutineSingletons8;
        EvaluationSession evaluationSession12;
        ?? r6;
        EvaluationSession evaluationSession13 = evaluationSession;
        if (continuation instanceof C00581) {
            c00581 = (C00581) continuation;
            ?? r42 = c00581.label;
            r5 = -2147483648;
            r6 = r42 & (-2147483648);
            if (r6 != 0) {
                ?? r43 = r42 - Integer.MIN_VALUE;
                c00581.label = r43;
                evaluationState = r43;
            } else {
                c00581 = new C00581(continuation);
                evaluationState = r42;
            }
        }
        C00581 c005812 = c00581;
        Object objInvoke = c005812.result;
        int i = c005812.label;
        CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
        } catch (Throwable th3) {
            th = th3;
            r12 = evaluationSession13;
            evaluationState2 = evaluationState;
            evaluationSession2 = r6;
        }
        switch (i) {
            case 0:
                ref$ObjectRefM5m = IntIntPair$$ExternalSyntheticOutline0.m5m(objInvoke);
                evaluationState3 = new EvaluationState();
                evaluationState3.handle = -1L;
                evaluationState3.promiseId = 0L;
                evaluationState3.exception = null;
                try {
                    c005812.L$0 = evaluationSession13;
                    function12 = function1;
                    c005812.L$1 = function12;
                    c005812.L$2 = ref$ObjectRefM5m;
                    c005812.L$3 = evaluationState3;
                    z2 = z;
                    try {
                        c005812.Z$0 = z2;
                        c005812.label = 1;
                        Object objLoadModules = loadModules(evaluationSession13, c005812);
                        evaluationSession13 = evaluationSession13;
                        ref$ObjectRefM5m = ref$ObjectRefM5m;
                        if (objLoadModules != coroutineSingletons9) {
                            mutex = this.jsMutex;
                            c005812.L$0 = evaluationSession13;
                            c005812.L$1 = function12;
                            c005812.L$2 = ref$ObjectRefM5m;
                            c005812.L$3 = evaluationState3;
                            c005812.L$4 = mutex;
                            c005812.L$5 = ref$ObjectRefM5m;
                            c005812.Z$0 = z2;
                            c005812.label = 2;
                            if (mutex.lock(c005812) != coroutineSingletons9) {
                                function13 = function12;
                                evaluationSession4 = evaluationSession13;
                                z3 = z2;
                                evaluationState4 = evaluationState3;
                                ref$ObjectRef2 = ref$ObjectRefM5m;
                                ref$ObjectRef3 = ref$ObjectRef2;
                                mutex2 = mutex;
                                try {
                                    ensureNotClosed();
                                    evaluationState5 = this.currentEvaluation;
                                    this.currentEvaluation = evaluationState4;
                                    try {
                                        evaluationSession6 = this.currentEvaluationSession;
                                        this.currentEvaluationSession = evaluationSession4;
                                        try {
                                            c005812.L$0 = evaluationSession4;
                                            c005812.L$1 = null;
                                            c005812.L$2 = ref$ObjectRef3;
                                            c005812.L$3 = evaluationState4;
                                            c005812.L$4 = mutex2;
                                            c005812.L$5 = this;
                                            c005812.L$7 = null;
                                            c005812.L$8 = evaluationState5;
                                            c005812.L$9 = this;
                                            c005812.L$11 = evaluationSession6;
                                            c005812.L$12 = ref$ObjectRef2;
                                            c005812.Z$0 = z3;
                                            c005812.label = 3;
                                            objInvoke = function13.invoke(c005812);
                                            if (objInvoke != coroutineSingletons9) {
                                                EvaluationState evaluationState7 = evaluationState4;
                                                ref$ObjectRef5 = ref$ObjectRef2;
                                                evaluationSession8 = evaluationSession4;
                                                evaluationState6 = evaluationState7;
                                                quickJs = this;
                                                r12 = z3;
                                                ref$ObjectRef6 = ref$ObjectRef3;
                                                mutex5 = mutex2;
                                                evaluationSession7 = evaluationSession6;
                                                quickJs2 = quickJs;
                                                try {
                                                    try {
                                                        long jLongValue = ((Number) objInvoke).longValue();
                                                        try {
                                                            quickJs2.currentEvaluationSession = evaluationSession7;
                                                            try {
                                                                quickJs.currentEvaluation = evaluationState5;
                                                                ref$ObjectRef6.element = new Long(jLongValue);
                                                                evaluationState6.handle = jLongValue;
                                                                ref$ObjectRef9 = ref$ObjectRef6;
                                                                evaluationSession9 = evaluationSession8;
                                                                try {
                                                                    try {
                                                                        ref$ObjectRef8 = ref$ObjectRef9;
                                                                        evaluationSession5 = evaluationSession9;
                                                                        j = jLongValue;
                                                                        try {
                                                                            evaluationState6.promiseId = getEvaluateResultPromiseId(this.context, this.globals, j);
                                                                            mutex6 = this.jobsMutex;
                                                                            c005812.L$0 = evaluationSession5;
                                                                            c005812.L$1 = null;
                                                                            c005812.L$2 = ref$ObjectRef8;
                                                                            c005812.L$3 = evaluationState6;
                                                                            c005812.L$4 = mutex5;
                                                                            c005812.L$5 = mutex6;
                                                                            c005812.L$7 = ref$ObjectRef5;
                                                                            c005812.L$8 = null;
                                                                            c005812.L$9 = null;
                                                                            c005812.L$11 = null;
                                                                            c005812.L$12 = null;
                                                                            c005812.Z$0 = r12;
                                                                            c005812.J$0 = j;
                                                                            c005812.label = 4;
                                                                            coroutineSingletons2 = coroutineSingletons9;
                                                                            coroutineSingletons5 = coroutineSingletons2;
                                                                            if (mutex6.lock(c005812) != coroutineSingletons2) {
                                                                                mutex7 = mutex6;
                                                                                ref$ObjectRef10 = ref$ObjectRef5;
                                                                                r4 = evaluationState6;
                                                                                ref$ObjectRef11 = ref$ObjectRef8;
                                                                                coroutineSingletons3 = coroutineSingletons2;
                                                                                try {
                                                                                    if (!this.closed.get()) {
                                                                                        coroutineSingletons = coroutineSingletons3;
                                                                                        try {
                                                                                            throw new CancellationException("Already closed.");
                                                                                        } catch (Throwable th4) {
                                                                                            th = th4;
                                                                                            try {
                                                                                                mutex7.unlock(null);
                                                                                                throw th;
                                                                                            } catch (Throwable th5) {
                                                                                                th = th5;
                                                                                                ref$ObjectRef4 = ref$ObjectRef11;
                                                                                                mutex3 = mutex5;
                                                                                                obj = null;
                                                                                                ref$ObjectRef12 = ref$ObjectRef4;
                                                                                                mutex3.unlock(obj);
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str = "Already closed.";
                                                                                    Throwable th6 = (Throwable) evaluationSession5.unhandledRejections.remove(new Long(r4.promiseId));
                                                                                    if (r4.exception == null) {
                                                                                        r4.exception = th6;
                                                                                    }
                                                                                    evaluationSession5.evaluations.put(new Long(r4.promiseId), r4);
                                                                                    this.activeEvaluateResults.add(new Long(j));
                                                                                    try {
                                                                                        mutex7.unlock(null);
                                                                                        Long l2 = new Long(j);
                                                                                        try {
                                                                                            mutex5.unlock(null);
                                                                                            ref$ObjectRef10.element = l2;
                                                                                            c005812.L$0 = evaluationSession5;
                                                                                            c005812.L$1 = null;
                                                                                            c005812.L$2 = ref$ObjectRef11;
                                                                                            c005812.L$3 = r4;
                                                                                            c005812.L$4 = null;
                                                                                            c005812.L$5 = null;
                                                                                            c005812.L$7 = null;
                                                                                            c005812.Z$0 = r12;
                                                                                            c005812.label = 5;
                                                                                            coroutineSingletons5 = coroutineSingletons3;
                                                                                            if (awaitEvaluateResult(evaluationSession5, r4, r12, c005812) != coroutineSingletons3) {
                                                                                                ref$ObjectRef12 = ref$ObjectRef11;
                                                                                                coroutineSingletons6 = coroutineSingletons3;
                                                                                                try {
                                                                                                    Mutex mutex9 = this.jsMutex;
                                                                                                    c005812.L$0 = evaluationSession5;
                                                                                                    c005812.L$1 = null;
                                                                                                    c005812.L$2 = ref$ObjectRef12;
                                                                                                    c005812.L$3 = r4;
                                                                                                    c005812.L$4 = mutex9;
                                                                                                    c005812.Z$0 = r12;
                                                                                                    c005812.label = 6;
                                                                                                    Lock = mutex9.lock(c005812);
                                                                                                    coroutineSingletons5 = coroutineSingletons6;
                                                                                                    if (Lock != coroutineSingletons6) {
                                                                                                        mutex8 = mutex9;
                                                                                                        evaluationSession11 = Lock;
                                                                                                        coroutineSingletons7 = coroutineSingletons6;
                                                                                                        ref$ObjectRef13 = ref$ObjectRef12;
                                                                                                        ?? r10 = r4;
                                                                                                        ref$ObjectRef11 = ref$ObjectRef13;
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (!this.closed.get()) {
                                                                                                                    throw new CancellationException(str);
                                                                                                                }
                                                                                                                try {
                                                                                                                    EvaluationState evaluationState8 = this.currentEvaluation;
                                                                                                                    this.currentEvaluation = r10;
                                                                                                                    try {
                                                                                                                        EvaluationSession evaluationSession14 = this.currentEvaluationSession;
                                                                                                                        this.currentEvaluationSession = evaluationSession5;
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                coroutineSingletons = coroutineSingletons7;
                                                                                                                                try {
                                                                                                                                    Object evaluateResult = getEvaluateResult(this.context, this.globals, ((Number) ref$ObjectRef11.element).longValue());
                                                                                                                                    try {
                                                                                                                                        this.currentEvaluationSession = evaluationSession14;
                                                                                                                                        try {
                                                                                                                                            this.currentEvaluation = evaluationState8;
                                                                                                                                            try {
                                                                                                                                                mutex8.unlock(null);
                                                                                                                                                handleException(evaluationSession5, r10, r12);
                                                                                                                                                Long l3 = (Long) ref$ObjectRef11.element;
                                                                                                                                                if (l3 != null) {
                                                                                                                                                    NonCancellable nonCancellable = NonCancellable.INSTANCE;
                                                                                                                                                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(this, evaluationSession5, r10, l3, null);
                                                                                                                                                    c005812.L$0 = null;
                                                                                                                                                    c005812.L$1 = null;
                                                                                                                                                    c005812.L$2 = null;
                                                                                                                                                    c005812.L$3 = null;
                                                                                                                                                    c005812.L$4 = null;
                                                                                                                                                    c005812.L$5 = evaluateResult;
                                                                                                                                                    c005812.Z$0 = r12;
                                                                                                                                                    c005812.label = 7;
                                                                                                                                                    if (AwaitKt.withContext(nonCancellable, anonymousClass3, c005812) == coroutineSingletons) {
                                                                                                                                                        return coroutineSingletons;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                return evaluateResult;
                                                                                                                                            } catch (Throwable th7) {
                                                                                                                                                th = th7;
                                                                                                                                                coroutineSingletons8 = r10;
                                                                                                                                                evaluationSession12 = evaluationSession5;
                                                                                                                                                th = th;
                                                                                                                                                evaluationSession10 = evaluationSession12;
                                                                                                                                                coroutineSingletons4 = coroutineSingletons8;
                                                                                                                                                ref$ObjectRef = ref$ObjectRef11;
                                                                                                                                                evaluationSession3 = evaluationSession10;
                                                                                                                                                r3 = coroutineSingletons4;
                                                                                                                                                l = (Long) ref$ObjectRef.element;
                                                                                                                                                if (l == null) {
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th8) {
                                                                                                                                            th = th8;
                                                                                                                                            coroutineSingletons8 = r10;
                                                                                                                                            evaluationSession12 = evaluationSession5;
                                                                                                                                            try {
                                                                                                                                                mutex8.unlock(null);
                                                                                                                                                throw th;
                                                                                                                                            } catch (Throwable th9) {
                                                                                                                                                th = th9;
                                                                                                                                                th = th;
                                                                                                                                                evaluationSession10 = evaluationSession12;
                                                                                                                                                coroutineSingletons4 = coroutineSingletons8;
                                                                                                                                                ref$ObjectRef = ref$ObjectRef11;
                                                                                                                                                evaluationSession3 = evaluationSession10;
                                                                                                                                                r3 = coroutineSingletons4;
                                                                                                                                                l = (Long) ref$ObjectRef.element;
                                                                                                                                                if (l == null) {
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th10) {
                                                                                                                                        th = th10;
                                                                                                                                        this.currentEvaluation = evaluationState8;
                                                                                                                                        throw th;
                                                                                                                                    }
                                                                                                                                } catch (Throwable th11) {
                                                                                                                                    th = th11;
                                                                                                                                    try {
                                                                                                                                        this.currentEvaluationSession = evaluationSession14;
                                                                                                                                        throw th;
                                                                                                                                    } catch (Throwable th12) {
                                                                                                                                        th = th12;
                                                                                                                                        this.currentEvaluation = evaluationState8;
                                                                                                                                        throw th;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } catch (Throwable th13) {
                                                                                                                                th = th13;
                                                                                                                            }
                                                                                                                        } catch (Throwable th14) {
                                                                                                                            th = th14;
                                                                                                                        }
                                                                                                                    } catch (Throwable th15) {
                                                                                                                        th = th15;
                                                                                                                    }
                                                                                                                } catch (Throwable th16) {
                                                                                                                    th = th16;
                                                                                                                    coroutineSingletons = coroutineSingletons7;
                                                                                                                }
                                                                                                            } catch (Throwable th17) {
                                                                                                                th = th17;
                                                                                                                evaluationSession12 = evaluationSession11;
                                                                                                                coroutineSingletons8 = coroutineSingletons7;
                                                                                                                mutex8.unlock(null);
                                                                                                                throw th;
                                                                                                            }
                                                                                                        } catch (Throwable th18) {
                                                                                                            th = th18;
                                                                                                            coroutineSingletons = coroutineSingletons7;
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Throwable th19) {
                                                                                                    th = th19;
                                                                                                    coroutineSingletons = coroutineSingletons6;
                                                                                                    th = th;
                                                                                                    r3 = r4;
                                                                                                    evaluationSession3 = evaluationSession5;
                                                                                                    ref$ObjectRef = ref$ObjectRef12;
                                                                                                    l = (Long) ref$ObjectRef.element;
                                                                                                    if (l == null) {
                                                                                                        throw th;
                                                                                                    }
                                                                                                    NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
                                                                                                    CoroutineSingletons coroutineSingletons10 = coroutineSingletons;
                                                                                                    AnonymousClass3 anonymousClass32 = new AnonymousClass3(this, evaluationSession3, r3, l, null);
                                                                                                    c005812.L$0 = null;
                                                                                                    c005812.L$1 = null;
                                                                                                    c005812.L$2 = null;
                                                                                                    c005812.L$3 = null;
                                                                                                    c005812.L$4 = th;
                                                                                                    c005812.L$5 = null;
                                                                                                    c005812.L$7 = null;
                                                                                                    c005812.L$8 = null;
                                                                                                    c005812.L$9 = null;
                                                                                                    c005812.L$11 = null;
                                                                                                    c005812.L$12 = null;
                                                                                                    c005812.Z$0 = r12;
                                                                                                    c005812.label = 8;
                                                                                                    if (AwaitKt.withContext(nonCancellable2, anonymousClass32, c005812) == coroutineSingletons10) {
                                                                                                        return coroutineSingletons10;
                                                                                                    }
                                                                                                    th2 = th;
                                                                                                    throw th2;
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th20) {
                                                                                            coroutineSingletons = coroutineSingletons3;
                                                                                            th = th20;
                                                                                            coroutineSingletons4 = r4;
                                                                                            evaluationSession10 = evaluationSession5;
                                                                                            ref$ObjectRef = ref$ObjectRef11;
                                                                                            evaluationSession3 = evaluationSession10;
                                                                                            r3 = coroutineSingletons4;
                                                                                            l = (Long) ref$ObjectRef.element;
                                                                                            if (l == null) {
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th21) {
                                                                                        th = th21;
                                                                                        coroutineSingletons = coroutineSingletons3;
                                                                                        ref$ObjectRef4 = ref$ObjectRef11;
                                                                                        mutex3 = mutex5;
                                                                                        obj = null;
                                                                                        ref$ObjectRef12 = ref$ObjectRef4;
                                                                                        try {
                                                                                            mutex3.unlock(obj);
                                                                                            throw th;
                                                                                        } catch (Throwable th22) {
                                                                                            th = th22;
                                                                                            th = th;
                                                                                            r3 = r4;
                                                                                            evaluationSession3 = evaluationSession5;
                                                                                            ref$ObjectRef = ref$ObjectRef12;
                                                                                            l = (Long) ref$ObjectRef.element;
                                                                                            if (l == null) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th23) {
                                                                                    th = th23;
                                                                                    coroutineSingletons = coroutineSingletons3;
                                                                                }
                                                                            }
                                                                            return coroutineSingletons5;
                                                                        } catch (Throwable th24) {
                                                                            th = th24;
                                                                            coroutineSingletons = coroutineSingletons9;
                                                                            ref$ObjectRef4 = ref$ObjectRef8;
                                                                            mutex3 = mutex5;
                                                                            r4 = evaluationState6;
                                                                            obj = null;
                                                                            ref$ObjectRef12 = ref$ObjectRef4;
                                                                            mutex3.unlock(obj);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th25) {
                                                                        th = th25;
                                                                        coroutineSingletons = coroutineSingletons9;
                                                                        ref$ObjectRef8 = ref$ObjectRef9;
                                                                        evaluationSession5 = evaluationSession9;
                                                                    }
                                                                } catch (Throwable th26) {
                                                                    th = th26;
                                                                    coroutineSingletons = coroutineSingletons9;
                                                                    ref$ObjectRef8 = ref$ObjectRef9;
                                                                    evaluationSession5 = evaluationSession9;
                                                                }
                                                            } catch (Throwable th27) {
                                                                th = th27;
                                                                coroutineSingletons = coroutineSingletons9;
                                                                ref$ObjectRef8 = ref$ObjectRef6;
                                                                evaluationSession5 = evaluationSession8;
                                                            }
                                                        } catch (Throwable th28) {
                                                            th = th28;
                                                            coroutineSingletons = coroutineSingletons9;
                                                            Ref$ObjectRef ref$ObjectRef14 = ref$ObjectRef6;
                                                            z3 = r12;
                                                            mutex4 = mutex5;
                                                            evaluationState4 = evaluationState6;
                                                            ref$ObjectRef3 = ref$ObjectRef14;
                                                            evaluationSession4 = evaluationSession8;
                                                            try {
                                                                quickJs.currentEvaluation = evaluationState5;
                                                                throw th;
                                                            } catch (Throwable th29) {
                                                                th = th29;
                                                                mutex3 = mutex4;
                                                                r4 = evaluationState4;
                                                                ref$ObjectRef4 = ref$ObjectRef3;
                                                                evaluationSession5 = evaluationSession4;
                                                                r12 = z3;
                                                                obj = null;
                                                                ref$ObjectRef12 = ref$ObjectRef4;
                                                                mutex3.unlock(obj);
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th30) {
                                                        th = th30;
                                                        coroutineSingletons = coroutineSingletons9;
                                                        ref$ObjectRef7 = ref$ObjectRef6;
                                                        z3 = r12;
                                                        mutex4 = mutex5;
                                                        evaluationState4 = evaluationState6;
                                                        ref$ObjectRef3 = ref$ObjectRef7;
                                                        evaluationSession4 = evaluationSession8;
                                                        try {
                                                            quickJs2.currentEvaluationSession = evaluationSession7;
                                                            throw th;
                                                        } catch (Throwable th31) {
                                                            th = th31;
                                                            quickJs.currentEvaluation = evaluationState5;
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th32) {
                                                    th = th32;
                                                    ref$ObjectRef7 = ref$ObjectRef6;
                                                    coroutineSingletons = coroutineSingletons9;
                                                }
                                            }
                                        } catch (Throwable th33) {
                                            th = th33;
                                            coroutineSingletons = coroutineSingletons9;
                                            quickJs = this;
                                            mutex4 = mutex2;
                                            evaluationSession7 = evaluationSession6;
                                            quickJs2 = quickJs;
                                            quickJs2.currentEvaluationSession = evaluationSession7;
                                            throw th;
                                        }
                                    } catch (Throwable th34) {
                                        th = th34;
                                        coroutineSingletons = coroutineSingletons9;
                                        quickJs = this;
                                        mutex4 = mutex2;
                                        quickJs.currentEvaluation = evaluationState5;
                                        throw th;
                                    }
                                } catch (Throwable th35) {
                                    th = th35;
                                    coroutineSingletons = coroutineSingletons9;
                                    r12 = z3;
                                    mutex3 = mutex2;
                                    r4 = evaluationState4;
                                    ref$ObjectRef4 = ref$ObjectRef3;
                                    evaluationSession5 = evaluationSession4;
                                    obj = null;
                                    ref$ObjectRef12 = ref$ObjectRef4;
                                    mutex3.unlock(obj);
                                    throw th;
                                }
                            }
                        }
                        return coroutineSingletons9;
                    } catch (Throwable th36) {
                        th = th36;
                        coroutineSingletons = coroutineSingletons9;
                        th = th;
                        r12 = z2;
                        r3 = evaluationState3;
                        evaluationSession3 = evaluationSession13;
                        ref$ObjectRef = ref$ObjectRefM5m;
                        l = (Long) ref$ObjectRef.element;
                        if (l == null) {
                        }
                    }
                } catch (Throwable th37) {
                    th = th37;
                    z2 = z;
                    coroutineSingletons = coroutineSingletons9;
                    th = th;
                    r12 = z2;
                    r3 = evaluationState3;
                    evaluationSession3 = evaluationSession13;
                    ref$ObjectRef = ref$ObjectRefM5m;
                    l = (Long) ref$ObjectRef.element;
                    if (l == null) {
                    }
                }
            case 1:
                boolean z4 = c005812.Z$0;
                evaluationState3 = c005812.L$3;
                Ref$ObjectRef ref$ObjectRef15 = c005812.L$2;
                Function1 function14 = c005812.L$1;
                EvaluationSession evaluationSession15 = c005812.L$0;
                ResultKt.throwOnFailure(objInvoke);
                function12 = function14;
                z2 = z4;
                evaluationSession13 = evaluationSession15;
                ref$ObjectRefM5m = ref$ObjectRef15;
                mutex = this.jsMutex;
                c005812.L$0 = evaluationSession13;
                c005812.L$1 = function12;
                c005812.L$2 = ref$ObjectRefM5m;
                c005812.L$3 = evaluationState3;
                c005812.L$4 = mutex;
                c005812.L$5 = ref$ObjectRefM5m;
                c005812.Z$0 = z2;
                c005812.label = 2;
                if (mutex.lock(c005812) != coroutineSingletons9) {
                }
                return coroutineSingletons9;
            case 2:
                z3 = c005812.Z$0;
                ref$ObjectRef2 = (Ref$ObjectRef) c005812.L$5;
                mutex2 = (Mutex) c005812.L$4;
                EvaluationState evaluationState9 = c005812.L$3;
                Ref$ObjectRef ref$ObjectRef16 = c005812.L$2;
                function13 = c005812.L$1;
                EvaluationSession evaluationSession16 = c005812.L$0;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    evaluationState4 = evaluationState9;
                    ref$ObjectRef3 = ref$ObjectRef16;
                    evaluationSession4 = evaluationSession16;
                    ensureNotClosed();
                    evaluationState5 = this.currentEvaluation;
                    this.currentEvaluation = evaluationState4;
                    evaluationSession6 = this.currentEvaluationSession;
                    this.currentEvaluationSession = evaluationSession4;
                    c005812.L$0 = evaluationSession4;
                    c005812.L$1 = null;
                    c005812.L$2 = ref$ObjectRef3;
                    c005812.L$3 = evaluationState4;
                    c005812.L$4 = mutex2;
                    c005812.L$5 = this;
                    c005812.L$7 = null;
                    c005812.L$8 = evaluationState5;
                    c005812.L$9 = this;
                    c005812.L$11 = evaluationSession6;
                    c005812.L$12 = ref$ObjectRef2;
                    c005812.Z$0 = z3;
                    c005812.label = 3;
                    objInvoke = function13.invoke(c005812);
                    if (objInvoke != coroutineSingletons9) {
                    }
                    return coroutineSingletons9;
                } catch (Throwable th38) {
                    th = th38;
                    r12 = z3;
                    evaluationSession2 = evaluationSession16;
                    evaluationState2 = evaluationState9;
                    r5 = ref$ObjectRef16;
                    coroutineSingletons = coroutineSingletons9;
                    th = th;
                    evaluationSession3 = evaluationSession2;
                    r3 = evaluationState2;
                    ref$ObjectRef = r5;
                    l = (Long) ref$ObjectRef.element;
                    if (l == null) {
                    }
                }
                break;
            case 3:
                z3 = c005812.Z$0;
                Ref$ObjectRef ref$ObjectRef17 = c005812.L$12;
                evaluationSession7 = c005812.L$11;
                quickJs2 = c005812.L$9;
                evaluationState5 = c005812.L$8;
                quickJs = (QuickJs) c005812.L$5;
                mutex4 = (Mutex) c005812.L$4;
                evaluationState4 = c005812.L$3;
                ref$ObjectRef3 = c005812.L$2;
                evaluationSession4 = c005812.L$0;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    r12 = z3;
                    ref$ObjectRef6 = ref$ObjectRef3;
                    mutex5 = mutex4;
                    ref$ObjectRef5 = ref$ObjectRef17;
                    evaluationSession8 = evaluationSession4;
                    evaluationState6 = evaluationState4;
                    long jLongValue2 = ((Number) objInvoke).longValue();
                    quickJs2.currentEvaluationSession = evaluationSession7;
                    quickJs.currentEvaluation = evaluationState5;
                    ref$ObjectRef6.element = new Long(jLongValue2);
                    evaluationState6.handle = jLongValue2;
                    ref$ObjectRef9 = ref$ObjectRef6;
                    evaluationSession9 = evaluationSession8;
                    ref$ObjectRef8 = ref$ObjectRef9;
                    evaluationSession5 = evaluationSession9;
                    j = jLongValue2;
                    evaluationState6.promiseId = getEvaluateResultPromiseId(this.context, this.globals, j);
                    mutex6 = this.jobsMutex;
                    c005812.L$0 = evaluationSession5;
                    c005812.L$1 = null;
                    c005812.L$2 = ref$ObjectRef8;
                    c005812.L$3 = evaluationState6;
                    c005812.L$4 = mutex5;
                    c005812.L$5 = mutex6;
                    c005812.L$7 = ref$ObjectRef5;
                    c005812.L$8 = null;
                    c005812.L$9 = null;
                    c005812.L$11 = null;
                    c005812.L$12 = null;
                    c005812.Z$0 = r12;
                    c005812.J$0 = j;
                    c005812.label = 4;
                    coroutineSingletons2 = coroutineSingletons9;
                    coroutineSingletons5 = coroutineSingletons2;
                    if (mutex6.lock(c005812) != coroutineSingletons2) {
                    }
                    return coroutineSingletons5;
                } catch (Throwable th39) {
                    th = th39;
                    coroutineSingletons = coroutineSingletons9;
                    quickJs2.currentEvaluationSession = evaluationSession7;
                    throw th;
                }
            case 4:
                long j2 = c005812.J$0;
                boolean z5 = c005812.Z$0;
                ref$ObjectRef10 = c005812.L$7;
                Mutex mutex10 = (Mutex) c005812.L$5;
                mutex3 = (Mutex) c005812.L$4;
                EvaluationState evaluationState10 = c005812.L$3;
                ref$ObjectRef11 = c005812.L$2;
                EvaluationSession evaluationSession17 = c005812.L$0;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    r12 = z5;
                    r4 = evaluationState10;
                    mutex7 = mutex10;
                    coroutineSingletons3 = coroutineSingletons9;
                    evaluationSession5 = evaluationSession17;
                    mutex5 = mutex3;
                    j = j2;
                    if (!this.closed.get()) {
                    }
                } catch (Throwable th40) {
                    th = th40;
                    r12 = z5;
                    r4 = evaluationState10;
                    obj = null;
                    coroutineSingletons = coroutineSingletons9;
                    ref$ObjectRef12 = ref$ObjectRef11;
                    evaluationSession5 = evaluationSession17;
                    mutex3.unlock(obj);
                    throw th;
                }
                break;
            case 5:
                boolean z6 = c005812.Z$0;
                r4 = c005812.L$3;
                Ref$ObjectRef ref$ObjectRef18 = c005812.L$2;
                EvaluationSession evaluationSession18 = c005812.L$0;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    evaluationSession5 = evaluationSession18;
                    coroutineSingletons6 = coroutineSingletons9;
                    r12 = z6;
                    str = "Already closed.";
                    ref$ObjectRef12 = ref$ObjectRef18;
                    Mutex mutex92 = this.jsMutex;
                    c005812.L$0 = evaluationSession5;
                    c005812.L$1 = null;
                    c005812.L$2 = ref$ObjectRef12;
                    c005812.L$3 = r4;
                    c005812.L$4 = mutex92;
                    c005812.Z$0 = r12;
                    c005812.label = 6;
                    Lock = mutex92.lock(c005812);
                    coroutineSingletons5 = coroutineSingletons6;
                    if (Lock != coroutineSingletons6) {
                    }
                    return coroutineSingletons5;
                } catch (Throwable th41) {
                    th = th41;
                    r12 = z6;
                    evaluationSession3 = evaluationSession18;
                    r3 = r4;
                    coroutineSingletons = coroutineSingletons9;
                    ref$ObjectRef = ref$ObjectRef18;
                    l = (Long) ref$ObjectRef.element;
                    if (l == null) {
                    }
                }
                break;
            case 6:
                ?? r2 = c005812.Z$0;
                Mutex mutex11 = (Mutex) c005812.L$4;
                r4 = c005812.L$3;
                Ref$ObjectRef ref$ObjectRef19 = c005812.L$2;
                EvaluationSession evaluationSession19 = c005812.L$0;
                ResultKt.throwOnFailure(objInvoke);
                r12 = r2;
                str = "Already closed.";
                mutex8 = mutex11;
                coroutineSingletons7 = coroutineSingletons9;
                evaluationSession5 = evaluationSession19;
                evaluationSession11 = r2;
                ref$ObjectRef13 = ref$ObjectRef19;
                ?? r102 = r4;
                ref$ObjectRef11 = ref$ObjectRef13;
                if (!this.closed.get()) {
                }
                break;
            case 7:
                Object obj2 = c005812.L$5;
                ResultKt.throwOnFailure(objInvoke);
                return obj2;
            case 8:
                th2 = (Throwable) c005812.L$4;
                ResultKt.throwOnFailure(objInvoke);
                throw th2;
            default:
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long evaluate(long context, long globals, String filename, String code, boolean asModule);

    public static Object evaluate$default(QuickJs quickJs, String str, String str2, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "main.js";
        }
        if ((i & 4) != 0) {
            z = false;
        }
        quickJs.evaluateInternal(str, str2, z, continuation);
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long evaluateBytecode(long context, long globals, byte[] buffer);

    private final native boolean executePendingJob(long context, long globals);

    private final native void freeInterrupt(long runtime, long state);

    private final native void gc(long runtime, long globals);

    private final native Object getEvaluateResult(long context, long globals, long handle);

    private final native long getEvaluateResultPromiseId(long context, long globals, long handle);

    private final native MemoryUsage getMemoryUsage(long runtime, long globals);

    private final byte[] getModuleBytecode(Object content) {
        return null;
    }

    private final String getModuleSource(Object content) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void handleException(EvaluationSession session, EvaluationState evaluation, boolean isRoot) throws Throwable {
        Mutex mutex = this.jobsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        Throwable th2 = evaluation.exception;
        evaluation.exception = null;
        if (th2 == null) {
            if (isRoot) {
                Set setEntrySet = session.unhandledRejections.entrySet();
                setEntrySet.getClass();
                Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet);
                th2 = entry != null ? (Throwable) session.unhandledRejections.remove(entry.getKey()) : null;
                if (th2 == null) {
                    th2 = this.evalException;
                    this.evalException = null;
                }
            }
        }
        mutex.unlock(null);
        if (th2 != null) {
            throw th2;
        }
    }

    private final boolean hasModuleNormalizer() {
        return false;
    }

    private final native long initGlobals(long runtime, Class<?>[] classes, boolean enableModuleLoader);

    private final native long installInterrupt(long runtime);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeAsyncFunction$lambda$1(QuickJs quickJs, Job job, Throwable th) {
        Mutex mutex = quickJs.jobsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th2) {
                mutex.unlock(null);
                throw th2;
            }
        }
        CollectionsKt__MutableCollectionsKt.removeAll(quickJs.asyncJobs, new DiskLruCache$$ExternalSyntheticLambda0((byte) 19, job));
        mutex.unlock(null);
        quickJs.signalRuntimeProgress();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeAsyncFunction$lambda$1$0$0(Job job, AsyncJob asyncJob) {
        asyncJob.getClass();
        return asyncJob.job.equals(job);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void invokeJsFunction(long context, long globals, long handle, Object[] args);

    private final native boolean isEvaluateResultPending(long context, long globals, long handle);

    private final Object loadModule(String name) {
        LinkedHashSet<String> linkedHashSet = this.resolvingModuleNames;
        if (linkedHashSet == null) {
            return null;
        }
        linkedHashSet.add(name);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadModules(EvaluationSession evaluationSession, Continuation continuation) {
        C00601 c00601;
        Mutex mutex;
        EvaluationSession evaluationSession2;
        if (continuation instanceof C00601) {
            c00601 = (C00601) continuation;
            int i = c00601.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00601.label = i - Integer.MIN_VALUE;
            } else {
                c00601 = new C00601(continuation);
            }
        }
        Object obj = c00601.result;
        int i2 = c00601.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.jsMutex;
            c00601.L$0 = evaluationSession;
            c00601.L$1 = mutex;
            c00601.label = 1;
            Object objLock = mutex.lock(c00601);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objLock == coroutineSingletons) {
                return coroutineSingletons;
            }
            evaluationSession2 = evaluationSession;
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex = c00601.L$1;
            EvaluationSession evaluationSession3 = c00601.L$0;
            ResultKt.throwOnFailure(obj);
            evaluationSession2 = evaluationSession3;
        }
        Mutex mutex2 = mutex;
        try {
            ensureNotClosed();
            EvaluationSession evaluationSession4 = this.currentEvaluationSession;
            this.currentEvaluationSession = evaluationSession2;
            try {
                Iterator<byte[]> it = this.modules.iterator();
                while (it.hasNext()) {
                    releaseEvaluateResult(this.context, this.globals, evaluateBytecode(this.context, this.globals, it.next()));
                }
                this.modules.clear();
                this.currentEvaluationSession = evaluationSession4;
                return Unit.INSTANCE;
            } catch (Throwable th) {
                this.currentEvaluationSession = evaluationSession4;
                throw th;
            }
        } finally {
            mutex2.unlock(null);
        }
    }

    private final native String nativeGetVersion();

    private final native long newContext(long runtime);

    private final native long newRuntime();

    private final String normalizeModule(String baseName, String requestedName) {
        throw new IllegalArgumentException("A module normalizer is not configured.");
    }

    private final Object onCallFunction(long handle, String name, Object[] args) {
        ThreadLocal threadLocal = BindingCallbackContext_jniKt.bindingCallbackStack;
        ArrayDeque arrayDeque = (ArrayDeque) threadLocal.get();
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            threadLocal.set(arrayDeque);
        }
        arrayDeque.addLast(this);
        try {
            onCallFunction$lambda$0(this, handle, name, args);
            throw null;
        } catch (Throwable th) {
            arrayDeque.removeLast();
            if (arrayDeque.isEmpty()) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    private static final Object onCallFunction$lambda$0(QuickJs quickJs, long j, String str, Object[] objArr) throws QuickJsException {
        quickJs.ensureNotClosed();
        if (j == -1) {
            if (quickJs.globalFunctions.get(str) == null) {
                throw new QuickJsException(IntIntPair$$ExternalSyntheticOutline0.m("'", str, "()' does not found in global functions."), null, 2, null);
            }
            throw new ClassCastException();
        }
        if (quickJs.objectBindings.get(Long.valueOf(j)) == null) {
            throw new QuickJsException(IntIntPair$$ExternalSyntheticOutline0.m("JavaScript called function '", str, "' on an unknown binding"), null, 2, null);
        }
        throw new ClassCastException();
    }

    private final Object onCallGetter(long handle, String name) {
        ThreadLocal threadLocal = BindingCallbackContext_jniKt.bindingCallbackStack;
        ArrayDeque arrayDeque = (ArrayDeque) threadLocal.get();
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            threadLocal.set(arrayDeque);
        }
        arrayDeque.addLast(this);
        try {
            onCallGetter$lambda$0(this, handle, name);
            throw null;
        } catch (Throwable th) {
            arrayDeque.removeLast();
            if (arrayDeque.isEmpty()) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    private static final Object onCallGetter$lambda$0(QuickJs quickJs, long j, String str) throws QuickJsException {
        quickJs.ensureNotClosed();
        if (quickJs.objectBindings.get(Long.valueOf(j)) == null) {
            throw new QuickJsException(IntIntPair$$ExternalSyntheticOutline0.m("JavaScript called getter of '", str, "' on an unknown binding"), null, 2, null);
        }
        throw new ClassCastException();
    }

    private final void onCallSetter(long handle, String name, Object value) {
        ThreadLocal threadLocal = BindingCallbackContext_jniKt.bindingCallbackStack;
        ArrayDeque arrayDeque = (ArrayDeque) threadLocal.get();
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            threadLocal.set(arrayDeque);
        }
        arrayDeque.addLast(this);
        try {
            onCallSetter$lambda$0(this, handle, name, value);
            throw null;
        } catch (Throwable th) {
            arrayDeque.removeLast();
            if (arrayDeque.isEmpty()) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    private static final Unit onCallSetter$lambda$0(QuickJs quickJs, long j, String str, Object obj) throws QuickJsException {
        quickJs.ensureNotClosed();
        if (quickJs.objectBindings.get(Long.valueOf(j)) == null) {
            throw new QuickJsException(IntIntPair$$ExternalSyntheticOutline0.m("JavaScript called setter of '", str, "' on an unknown binding"), null, 2, null);
        }
        throw new ClassCastException();
    }

    private final Pair promiseHandlesFromArgs(Object[] args) {
        if (args.length < 2) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Invoking async functions requires resolve and reject handles.");
            return null;
        }
        Object obj = args[0];
        if (!(obj instanceof Long)) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1((Object) IntIntPair$$ExternalSyntheticOutline0.m("Unexpected resolve handle type ", obj != null ? Reflection.getOrCreateKotlinClass(obj.getClass()).getQualifiedName() : null, ", expected: Long"));
            return null;
        }
        Object obj2 = args[1];
        if (obj2 instanceof Long) {
            return new Pair(obj, obj2);
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1((Object) IntIntPair$$ExternalSyntheticOutline0.m("Unexpected reject handle type ", obj2 != null ? Reflection.getOrCreateKotlinClass(obj2.getClass()).getQualifiedName() : null, ", expected: Long"));
        return null;
    }

    private final native void releaseContext(long context);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void releaseEvaluateResult(long context, long globals, long handle);

    private final native void releaseGlobals(long context, long globals);

    private final native void releaseRuntime(long runtime);

    private final native void requestInterrupt(long state);

    private final void requestInterruptIfOpen() {
        Mutex mutex = this.interruptMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        long j = this.interruptState;
        if (j != 0) {
            requestInterrupt(j);
        }
        mutex.unlock(null);
    }

    private final native void resetInterrupt(long state, long timeoutMillis);

    private final void resetInterruptState(long timeoutMillis) {
        Mutex mutex = this.interruptMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        long j = this.interruptState;
        if (j != 0) {
            resetInterrupt(j, timeoutMillis);
        }
        mutex.unlock(null);
    }

    private final native String resolveModuleGraphBytecode(long runtime, long globals, byte[] bytecode);

    private final void setClosed(boolean z) {
        this.closed.set(z);
    }

    private final void setEvalException(Throwable exception) throws QuickJsException {
        ensureNotClosed();
        Mutex mutex = this.jobsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        EvaluationState evaluationState = this.currentEvaluation;
        if (evaluationState != null) {
            if (evaluationState.exception == null) {
                evaluationState.exception = exception;
            }
        } else if (this.evalException == null) {
            this.evalException = exception;
        }
        mutex.unlock(null);
    }

    private final native void setMaxStackSize(long runtime, long globals, long byteCount);

    private final native void setMemoryLimit(long runtime, long globals, long byteCount);

    private final void setUnhandledPromiseRejection(long promiseId, Object reason) {
        if (this.closed.get()) {
            return;
        }
        Throwable quickJsException = reason instanceof Throwable ? (Throwable) reason : null;
        if (quickJsException == null) {
            quickJsException = new QuickJsException(String.valueOf(reason), null, 2, null);
        }
        EvaluationSession evaluationSession = this.currentEvaluationSession;
        Mutex mutex = this.jobsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        if (evaluationSession != null) {
            EvaluationState evaluationState = (EvaluationState) evaluationSession.evaluations.get(Long.valueOf(promiseId));
            if (evaluationState == null) {
                evaluationSession.unhandledRejections.putIfAbsent(Long.valueOf(promiseId), quickJsException);
            } else if (evaluationState.exception == null) {
                evaluationState.exception = quickJsException;
            }
        } else if (this.evalException == null) {
            this.evalException = quickJsException;
        }
        mutex.unlock(null);
        signalRuntimeProgress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void signalRuntimeProgress() {
        StateFlowImpl stateFlowImpl;
        Object value;
        MutableStateFlow mutableStateFlow = this.runtimeProgress;
        do {
            stateFlowImpl = (StateFlowImpl) mutableStateFlow;
            value = stateFlowImpl.getValue();
        } while (!stateFlowImpl.compareAndSet(value, Long.valueOf(((Number) value).longValue() + 1)));
    }

    private final native void updateStackTop(long runtime);

    /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean wasInterrupted() {
        boolean z;
        Mutex mutex = this.interruptMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        long j = this.interruptState;
        if (j != 0) {
            z = wasInterrupted(j);
        }
        mutex.unlock(null);
        return z;
    }

    private final native boolean wasInterrupted(long state);

    private final <T> T withEvaluation(EvaluationSession session, EvaluationState evaluation, Function0 block) {
        EvaluationState evaluationState = this.currentEvaluation;
        this.currentEvaluation = evaluation;
        try {
            EvaluationSession evaluationSession = this.currentEvaluationSession;
            this.currentEvaluationSession = session;
            try {
                return (T) block.invoke();
            } finally {
                this.currentEvaluationSession = evaluationSession;
            }
        } finally {
            this.currentEvaluation = evaluationState;
        }
    }

    private final <T> T withEvaluationSession(EvaluationSession session, Function0 block) {
        EvaluationSession evaluationSession = this.currentEvaluationSession;
        this.currentEvaluationSession = session;
        try {
            return (T) block.invoke();
        } finally {
            this.currentEvaluationSession = evaluationSession;
        }
    }

    private final <T> T withJsLockSync(Function0 block) {
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            return (T) block.invoke();
        }
        Mutex mutex = this.jsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        T t = (T) block.invoke();
        mutex.unlock(null);
        return t;
    }

    public final void addModule(String name, String code) throws QuickJsException {
        name.getClass();
        code.getClass();
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            ensureNotClosed();
            this.modules.add(compile(this.context, this.globals, name, code, true));
            return;
        }
        Mutex mutex = this.jsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        ensureNotClosed();
        this.modules.add(compile(this.context, this.globals, name, code, true));
        mutex.unlock(null);
    }

    public final void addTypeConverters(TypeConverter... converters) {
        converters.getClass();
        TypeConverters typeConverters = this.typeConverters;
        TypeConverter[] typeConverterArr = (TypeConverter[]) Arrays.copyOf(converters, converters.length);
        typeConverters.getClass();
        ArrayList arrayList = typeConverters.converters;
        List listAsList = Arrays.asList(typeConverterArr);
        listAsList.getClass();
        arrayList.addAll(listAsList);
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            PathKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        Throwable th;
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            throw new QuickJsException("Cannot close QuickJs from within a binding callback.", null, 2, null);
        }
        if (this.closed.compareAndSet(false, true)) {
            requestInterruptIfOpen();
            signalRuntimeProgress();
            Mutex mutex = this.jobsMutex;
            while (!mutex.tryLock()) {
                try {
                    Thread.yield();
                } finally {
                    mutex.unlock(null);
                }
            }
            Iterator<T> it = this.asyncJobs.iterator();
            while (it.hasNext()) {
                ((AsyncJob) it.next()).job.cancel(null);
            }
            this.asyncJobs.clear();
            this.activeEvaluateResults.clear();
            mutex.unlock(null);
            Mutex mutex2 = this.jsMutex;
            while (!mutex2.tryLock()) {
                try {
                    Thread.yield();
                } finally {
                    mutex2.unlock(null);
                }
            }
            if (this.context != 0) {
                long j = this.runtime;
                if (j != 0) {
                    updateStackTop(j);
                    List<Function1> list = this.nativeCloseHandlers;
                    list.getClass();
                    Iterator it2 = new ReversedList(list).iterator();
                    th = null;
                    while (((ListIterator) ((ReversedList.AnonymousClass1) it2).delegateIterator).hasPrevious()) {
                        try {
                            ((Function1) ((ListIterator) ((ReversedList.AnonymousClass1) it2).delegateIterator).previous()).invoke(new NativeLibraryLoader());
                        } catch (Throwable th2) {
                            if (th == null) {
                                th = th2;
                            }
                        }
                    }
                    this.nativeCloseHandlers.clear();
                } else {
                    th = null;
                }
            }
            this.objectBindings.clear();
            this.globalFunctions.clear();
            this.modules.clear();
            long j2 = this.globals;
            if (j2 != 0) {
                releaseGlobals(this.context, j2);
                this.globals = 0L;
            }
            long j3 = this.context;
            if (j3 != 0) {
                releaseContext(j3);
                this.context = 0L;
            }
            if (this.runtime != 0) {
                Mutex mutex3 = this.interruptMutex;
                while (!mutex3.tryLock()) {
                    try {
                        Thread.yield();
                    } finally {
                        mutex3.unlock(null);
                    }
                }
                long j4 = this.interruptState;
                if (j4 != 0) {
                    freeInterrupt(this.runtime, j4);
                    this.interruptState = 0L;
                }
                mutex3.unlock(null);
                releaseRuntime(this.runtime);
                this.runtime = 0L;
            }
            mutex2.unlock(null);
            if (th != null) {
                throw th;
            }
        }
    }

    public final byte[] compile(String code, String filename, boolean asModule) throws QuickJsException {
        code.getClass();
        filename.getClass();
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            ensureNotClosed();
            return compile(this.context, this.globals, filename, code, asModule);
        }
        Mutex mutex = this.jsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        ensureNotClosed();
        byte[] bArrCompile = compile(this.context, this.globals, filename, code, asModule);
        mutex.unlock(null);
        return bArrCompile;
    }

    public final <R> void defineBinding(String name, FunctionBinding binding) throws QuickJsException {
        name.getClass();
        binding.getClass();
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            ensureNotClosed();
            defineFunction(this.globals, this.context, name, false);
            this.globalFunctions.put(name, binding);
            return;
        }
        Mutex mutex = this.jsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        ensureNotClosed();
        defineFunction(this.globals, this.context, name, false);
        this.globalFunctions.put(name, binding);
        mutex.unlock(null);
    }

    /* renamed from: defineBinding-NW8rdx8, reason: not valid java name */
    public final long m894defineBindingNW8rdx8(String name, ObjectBinding binding, long parent) throws QuickJsException {
        name.getClass();
        binding.getClass();
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            ensureNotClosed();
            long jDefineObject = defineObject(this.globals, this.context, parent, name, (JsProperty[]) binding.getProperties().toArray(new JsProperty[0]), (JsFunction[]) binding.getFunctions().toArray(new JsFunction[0]));
            if (jDefineObject < 0) {
                throw new QuickJsException(IntIntPair$$ExternalSyntheticOutline0.m("Failed to define object '", name, "'."), null, 2, null);
            }
            this.objectBindings.put(Long.valueOf(jDefineObject), binding);
            return jDefineObject;
        }
        Mutex mutex = this.jsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        ensureNotClosed();
        long jDefineObject2 = defineObject(this.globals, this.context, parent, name, (JsProperty[]) binding.getProperties().toArray(new JsProperty[0]), (JsFunction[]) binding.getFunctions().toArray(new JsFunction[0]));
        if (jDefineObject2 >= 0) {
            this.objectBindings.put(Long.valueOf(jDefineObject2), binding);
            mutex.unlock(null);
            return jDefineObject2;
        }
        throw new QuickJsException("Failed to define object '" + name + "'.", null, 2, null);
    }

    public final <T> Object evaluate(byte[] bArr, Continuation continuation) {
        evaluateInternal(bArr, continuation);
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    public final Object evaluateInternal(String str, String str2, boolean z, Continuation continuation) {
        return evalAndAwait(new C00594(this, str2, str, z, (Continuation) null), continuation);
    }

    public final void gc() throws QuickJsException {
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            ensureNotClosed();
            gc(this.runtime, this.globals);
            return;
        }
        Mutex mutex = this.jsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        ensureNotClosed();
        gc(this.runtime, this.globals);
        mutex.unlock(null);
    }

    public final long getEvaluationTimeoutMillis() {
        return this.evaluationTimeoutMillis;
    }

    public final long getMaxStackSize() {
        return this.maxStackSize;
    }

    public final long getMemoryLimit() {
        return this.memoryLimit;
    }

    public final MemoryUsage getMemoryUsage() throws QuickJsException {
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            ensureNotClosed();
            getMemoryUsage(this.runtime, this.globals);
            return null;
        }
        Mutex mutex = this.jsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        ensureNotClosed();
        getMemoryUsage(this.runtime, this.globals);
        mutex.unlock(null);
        return null;
    }

    public final TypeConverters getTypeConverters() {
        return this.typeConverters;
    }

    public final String getVersion() {
        return nativeGetVersion();
    }

    public final void interruptEvaluation() {
        Mutex mutex = this.interruptMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        ensureNotClosed();
        requestInterrupt(this.interruptState);
        mutex.unlock(null);
    }

    public final void invokeAsyncFunction$quickjs_kt_quickjs_release(Object[] args, Function2 block) throws QuickJsException {
        args.getClass();
        block.getClass();
        if (this.closed.get()) {
            return;
        }
        EvaluationSession evaluationSession = this.currentEvaluationSession;
        if (evaluationSession == null) {
            throw new QuickJsException("Async function was invoked outside an evaluation.", null, 2, null);
        }
        Pair pairPromiseHandlesFromArgs = promiseHandlesFromArgs(args);
        long jLongValue = ((Number) pairPromiseHandlesFromArgs.first).longValue();
        long jLongValue2 = ((Number) pairPromiseHandlesFromArgs.second).longValue();
        StandaloneCoroutine standaloneCoroutineLaunch = AwaitKt.launch(this.coroutineScope, evaluationSession, CoroutineStart.LAZY, new QuickJs$invokeAsyncFunction$job$1(block, args, this, evaluationSession, jLongValue, jLongValue2, null));
        Mutex mutex = this.jobsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        this.asyncJobs.add(new AsyncJob(standaloneCoroutineLaunch, evaluationSession));
        mutex.unlock(null);
        standaloneCoroutineLaunch.invokeOnCompletion(new QuickJs$$ExternalSyntheticLambda1(this, standaloneCoroutineLaunch, (byte) 0));
        standaloneCoroutineLaunch.start();
    }

    public final boolean isClosed() {
        return this.closed.get();
    }

    public final void onNativeClose(Function1 cleanup) throws QuickJsException {
        cleanup.getClass();
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            ensureNotClosed();
            this.nativeCloseHandlers.add(cleanup);
            return;
        }
        Mutex mutex = this.jsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        ensureNotClosed();
        this.nativeCloseHandlers.add(cleanup);
        mutex.unlock(null);
    }

    public final Set<String> resolveModuleGraph(byte[] entryBytecode) throws Throwable {
        QuickJs quickJs;
        entryBytecode.getClass();
        if (!BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            Mutex mutex = this.jsMutex;
            while (!mutex.tryLock()) {
                try {
                    Thread.yield();
                } catch (Throwable th) {
                    mutex.unlock(null);
                    throw th;
                }
            }
            ensureNotClosed();
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
            this.resolvingModuleNames = linkedHashSet;
            try {
                linkedHashSet.add(resolveModuleGraphBytecode(this.runtime, this.globals, entryBytecode));
                this.resolvingModuleNames = null;
                mutex.unlock(null);
                return linkedHashSet;
            } catch (Throwable th2) {
                this.resolvingModuleNames = null;
                throw th2;
            }
        }
        ensureNotClosed();
        LinkedHashSet<String> linkedHashSet2 = new LinkedHashSet<>();
        this.resolvingModuleNames = linkedHashSet2;
        try {
            quickJs = this;
            try {
                linkedHashSet2.add(quickJs.resolveModuleGraphBytecode(this.runtime, this.globals, entryBytecode));
                quickJs.resolvingModuleNames = null;
                return linkedHashSet2;
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                quickJs.resolvingModuleNames = null;
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
            quickJs = this;
        }
    }

    public final void setEvaluationTimeoutMillis(long j) {
        this.evaluationTimeoutMillis = j;
    }

    public final void setMaxStackSize(long j) {
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            ensureNotClosed();
            this.maxStackSize = j;
            setMaxStackSize(this.runtime, this.globals, j);
            return;
        }
        Mutex mutex = this.jsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        ensureNotClosed();
        this.maxStackSize = j;
        setMaxStackSize(this.runtime, this.globals, j);
        mutex.unlock(null);
    }

    public final void setMemoryLimit(long j) {
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            ensureNotClosed();
            this.memoryLimit = j;
            setMemoryLimit(this.runtime, this.globals, j);
            return;
        }
        Mutex mutex = this.jsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        ensureNotClosed();
        this.memoryLimit = j;
        setMemoryLimit(this.runtime, this.globals, j);
        mutex.unlock(null);
    }

    public final <T> T withNativeContext(Function1 block) throws QuickJsException {
        block.getClass();
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            ensureNotClosed();
            updateStackTop(this.runtime);
            return (T) block.invoke(new NativeLibraryLoader());
        }
        Mutex mutex = this.jsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        ensureNotClosed();
        updateStackTop(this.runtime);
        T t = (T) block.invoke(new NativeLibraryLoader());
        mutex.unlock(null);
        return t;
    }

    public final <T> Object evaluate(String str, String str2, boolean z, Continuation continuation) {
        evaluateInternal(str, str2, z, continuation);
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.dokar.quickjs.QuickJs$evaluateInternal$4, reason: invalid class name and case insensitive filesystem */
    public final class C00594 extends SuspendLambda implements Function1 {
        public boolean $asModule;
        public final /* synthetic */ Object $code;
        public final /* synthetic */ Object $filename;
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00594(QuickJs quickJs, String str, String str2, boolean z, Continuation continuation) {
            super(1, continuation);
            this.$r8$classId = (byte) 0;
            this.this$0 = quickJs;
            this.$filename = str;
            this.$code = str2;
            this.$asModule = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj = this.$filename;
            Object obj2 = this.$code;
            Object obj3 = this.this$0;
            switch (b) {
                case 0:
                    return new C00594((QuickJs) obj3, (String) obj, (String) obj2, this.$asModule, continuation);
                case 1:
                    return new C00594(obj3, this.$filename, obj2, continuation, (byte) 1);
                case 2:
                    return new C00594(obj3, obj, obj2, continuation, (byte) 2);
                case 3:
                    return new C00594(obj3, obj, obj2, continuation, (byte) 3);
                default:
                    return new C00594(obj3, obj, obj2, continuation, (byte) 4);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            Continuation continuation = (Continuation) obj;
            switch (b) {
            }
            return ((C00594) create(continuation)).invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            Object obj2 = this.$code;
            Object obj3 = this.$filename;
            Object obj4 = this.this$0;
            Continuation continuation = null;
            switch (b) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    QuickJs quickJs = (QuickJs) obj4;
                    break;
                case 1:
                    NodeChain nodeChain = (NodeChain) obj4;
                    boolean z = this.$asModule;
                    if (!z) {
                        ResultKt.throwOnFailure(obj);
                        ((ParcelableSnapshotMutableState) nodeChain.buffers).setValue(obj3);
                        AnchoredDraggableState$$ExternalSyntheticLambda1 anchoredDraggableState$$ExternalSyntheticLambda1 = new AnchoredDraggableState$$ExternalSyntheticLambda1(nodeChain, (byte) 2);
                        RealImageLoader.AnonymousClass2 anonymousClass2 = new RealImageLoader.AnonymousClass2((Function4) obj2, nodeChain, continuation, (byte) 9);
                        this.$asModule = true;
                        if (ScrollableKt.restartable(anchoredDraggableState$$ExternalSyntheticLambda1, anonymousClass2, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                    }
                    if (((Boolean) ((Function1) nodeChain.layoutNode).invoke(obj3)).booleanValue()) {
                        ((AnchoredDraggableState$anchoredDragScope$1) nodeChain.cachedDiffer).dragTo(nodeChain.getAnchors().positionOf(obj3), ((ParcelableSnapshotMutableFloatState) nodeChain.current).getFloatValue());
                        ((ParcelableSnapshotMutableState) nodeChain.outerCoordinator).setValue(obj3);
                        ((ParcelableSnapshotMutableState) nodeChain.innerCoordinator).setValue(obj3);
                        break;
                    }
                    break;
                case 2:
                    boolean z2 = this.$asModule;
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        this.$asModule = true;
                        Object objTransaction = ((PassthroughConnection) obj4).transaction((Transactor.SQLiteTransactionType) obj3, (Function2) obj2, this);
                        if (objTransaction == coroutineSingletons) {
                            break;
                        }
                    } else if (!z2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 3:
                    boolean z3 = this.$asModule;
                    if (!z3) {
                        ResultKt.throwOnFailure(obj);
                        this.$asModule = true;
                        if (DatabaseDao.transferSongStats$suspendImpl((DatabaseDao_Impl) obj4, (String) obj3, (String) obj2, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                default:
                    boolean z4 = this.$asModule;
                    if (!z4) {
                        ResultKt.throwOnFailure(obj);
                        this.$asModule = true;
                        int i = SyncUtils.$r8$clinit;
                        if (((SyncUtils) obj4).m1521executeSyncPlaylist0E7RQCE((String) obj3, (String) obj2, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        Object obj5 = ((Result) obj).value;
                        break;
                    }
                    break;
            }
            return coroutineSingletons;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C00594(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
            super(1, continuation);
            this.$r8$classId = b;
            this.this$0 = obj;
            this.$filename = obj2;
            this.$code = obj3;
        }
    }

    public final Object evaluateInternal(byte[] bArr, Continuation continuation) {
        return evalAndAwait(new AnonymousClass2(this, bArr, null, (byte) 0), continuation);
    }

    public static /* synthetic */ void getTypeConverters$annotations() {
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.dokar.quickjs.QuickJs$evalInSession$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Object $evaluation;
        public Object $handle;
        public final /* synthetic */ byte $r8$classId;
        public Object $session;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public byte label;
        public Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, List list, NavDeepLinkRequest navDeepLinkRequest, BottomSheetState bottomSheetState, NavHostController navHostController, State state, MutableState mutableState, String str, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 2;
            this.L$0 = function1;
            this.L$1 = list;
            this.L$2 = navDeepLinkRequest;
            this.L$3 = bottomSheetState;
            this.this$0 = navHostController;
            this.L$4 = state;
            this.$handle = mutableState;
            this.$session = str;
            this.$evaluation = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj2 = this.$evaluation;
            switch (b) {
                case 0:
                    return new AnonymousClass3((QuickJs) this.this$0, (EvaluationSession) this.$session, (EvaluationState) obj2, (Long) this.$handle, continuation);
                case 1:
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3((MutatePriority) this.L$4, (MutatorMutex) this.$handle, (Function2) this.$session, this.$evaluation, continuation, (byte) 1);
                    anonymousClass3.this$0 = obj;
                    return anonymousClass3;
                case 2:
                    return new AnonymousClass3((Function1) this.L$0, (List) this.L$1, (NavDeepLinkRequest) this.L$2, (BottomSheetState) this.L$3, (NavHostController) this.this$0, (State) this.L$4, (MutableState) this.$handle, (String) this.$session, (Function1) obj2, continuation);
                case 3:
                    return new AnonymousClass3((Playlist) this.L$2, (MutableState) this.L$3, (Uri) this.this$0, (Ref$BooleanRef) this.L$4, (MusicDatabase) this.$handle, (Context) this.$session, (SnackbarHostState) obj2, continuation);
                case 4:
                    return new AnonymousClass3((SyncUtils) obj2, continuation);
                default:
                    return new AnonymousClass3((List) this.L$4, (SyncUtils) this.$handle, (String) this.$session, (String) obj2, continuation, (byte) 5);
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
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(unit);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(14:124|(13:126|(0)(1:129)|130|131|354|132|133|360|134|135|350|136|(1:138)(1:139))|128|130|131|354|132|133|360|134|135|350|136|(0)(0)) */
        /* JADX WARN: Code restructure failed: missing block: B:140:0x0346, code lost:
        
            if (kotlinx.coroutines.AwaitKt.delay(50, r30) != r10) goto L145;
         */
        /* JADX WARN: Code restructure failed: missing block: B:142:0x034a, code lost:
        
            r1 = r16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:143:0x034c, code lost:
        
            r8 = r18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:250:0x059c, code lost:
        
            if (com.metrolist.music.ui.utils.AppBarKt.resetHeightOffset(r8, r30) == r10) goto L251;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00a9, code lost:
        
            if (r6.backfillAddedSetVideoIds(r0, r2, r14, r30) == r10) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:329:0x073f, code lost:
        
            if (r2 == r10) goto L330;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:126:0x02f6, B:128:0x0301], limit reached: 415 */
        /* JADX WARN: Path cross not found for [B:128:0x0301, B:126:0x02f6], limit reached: 415 */
        /* JADX WARN: Removed duplicated region for block: B:120:0x02c9 A[Catch: Exception -> 0x035e, TRY_LEAVE, TryCatch #13 {Exception -> 0x035e, blocks: (B:118:0x02c3, B:120:0x02c9, B:144:0x034e, B:147:0x0361), top: B:371:0x02c3 }] */
        /* JADX WARN: Removed duplicated region for block: B:126:0x02f6 A[Catch: Exception -> 0x00ea, TryCatch #7 {Exception -> 0x00ea, blocks: (B:41:0x00e4, B:121:0x02cf, B:124:0x02ef, B:126:0x02f6, B:130:0x0306, B:45:0x0107, B:48:0x0127), top: B:362:0x00c1 }] */
        /* JADX WARN: Removed duplicated region for block: B:138:0x032e  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x032f A[Catch: Exception -> 0x034e, PHI: r0 r1 r2 r3 r4 r7 r8
          0x032f: PHI (r0v63 java.util.List) = (r0v96 java.util.List), (r0v97 java.util.List) binds: [B:137:0x032c, B:46:0x010a] A[DONT_GENERATE, DONT_INLINE]
          0x032f: PHI (r1v81 com.metrolist.innertube.models.ArtistItem) = (r1v149 com.metrolist.innertube.models.ArtistItem), (r1v150 com.metrolist.innertube.models.ArtistItem) binds: [B:137:0x032c, B:46:0x010a] A[DONT_GENERATE, DONT_INLINE]
          0x032f: PHI (r2v27 java.util.Iterator) = (r2v58 java.util.Iterator), (r2v59 java.util.Iterator) binds: [B:137:0x032c, B:46:0x010a] A[DONT_GENERATE, DONT_INLINE]
          0x032f: PHI (r3v31 java.lang.Object) = (r3v66 java.lang.Object), (r3v67 java.lang.Object) binds: [B:137:0x032c, B:46:0x010a] A[DONT_GENERATE, DONT_INLINE]
          0x032f: PHI (r4v44 com.metrolist.music.utils.SyncUtils) = (r4v74 com.metrolist.music.utils.SyncUtils), (r4v75 com.metrolist.music.utils.SyncUtils) binds: [B:137:0x032c, B:46:0x010a] A[DONT_GENERATE, DONT_INLINE]
          0x032f: PHI (r7v13 java.lang.Object) = (r7v36 java.lang.Object), (r7v37 java.lang.Object) binds: [B:137:0x032c, B:46:0x010a] A[DONT_GENERATE, DONT_INLINE]
          0x032f: PHI (r8v9 kotlin.coroutines.Continuation) = (r8v11 kotlin.coroutines.Continuation), (r8v29 kotlin.coroutines.Continuation) binds: [B:137:0x032c, B:46:0x010a] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x034e, blocks: (B:136:0x0315, B:139:0x032f), top: B:350:0x0315 }] */
        /* JADX WARN: Removed duplicated region for block: B:147:0x0361 A[Catch: Exception -> 0x035e, TRY_LEAVE, TryCatch #13 {Exception -> 0x035e, blocks: (B:118:0x02c3, B:120:0x02c9, B:144:0x034e, B:147:0x0361), top: B:371:0x02c3 }] */
        /* JADX WARN: Removed duplicated region for block: B:153:0x0386  */
        /* JADX WARN: Removed duplicated region for block: B:154:0x0391  */
        /* JADX WARN: Removed duplicated region for block: B:157:0x0398  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0067 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #10 {all -> 0x002b, blocks: (B:8:0x0026, B:14:0x0048, B:26:0x0087, B:20:0x0061, B:22:0x0067, B:23:0x006d, B:30:0x0097, B:29:0x0096, B:28:0x008b, B:19:0x0051), top: B:367:0x0020, inners: #23 }] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0097 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #10 {all -> 0x002b, blocks: (B:8:0x0026, B:14:0x0048, B:26:0x0087, B:20:0x0061, B:22:0x0067, B:23:0x006d, B:30:0x0097, B:29:0x0096, B:28:0x008b, B:19:0x0051), top: B:367:0x0020, inners: #23 }] */
        /* JADX WARN: Removed duplicated region for block: B:378:0x0256 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:419:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:64:0x018e  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x019a  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x01b3  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0234 A[Catch: Exception -> 0x0373, TryCatch #11 {Exception -> 0x0373, blocks: (B:54:0x015f, B:86:0x0223, B:87:0x022e, B:89:0x0234, B:91:0x0243, B:93:0x0248, B:73:0x01bf, B:74:0x01ca, B:76:0x01d0, B:78:0x01d8, B:79:0x01dc, B:81:0x01ee, B:82:0x01fe), top: B:362:0x00c1 }] */
        /* JADX WARN: Type inference failed for: r0v55, types: [com.metrolist.music.utils.SyncUtils, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v56 */
        /* JADX WARN: Type inference failed for: r0v62 */
        /* JADX WARN: Type inference failed for: r0v64, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v65, types: [java.lang.Object, java.util.List] */
        /* JADX WARN: Type inference failed for: r0v92 */
        /* JADX WARN: Type inference failed for: r0v93 */
        /* JADX WARN: Type inference failed for: r0v94 */
        /* JADX WARN: Type inference failed for: r0v95 */
        /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v147 */
        /* JADX WARN: Type inference failed for: r1v148 */
        /* JADX WARN: Type inference failed for: r1v74 */
        /* JADX WARN: Type inference failed for: r1v78, types: [com.metrolist.innertube.models.ArtistItem] */
        /* JADX WARN: Type inference failed for: r1v83, types: [com.metrolist.innertube.models.ArtistItem, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v84 */
        /* JADX WARN: Type inference failed for: r1v85 */
        /* JADX WARN: Type inference failed for: r1v89, types: [com.metrolist.innertube.models.ArtistItem, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r2v21, types: [byte] */
        /* JADX WARN: Type inference failed for: r2v22 */
        /* JADX WARN: Type inference failed for: r2v23 */
        /* JADX WARN: Type inference failed for: r2v24 */
        /* JADX WARN: Type inference failed for: r2v26 */
        /* JADX WARN: Type inference failed for: r2v28, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v29, types: [java.lang.Object, java.util.Iterator] */
        /* JADX WARN: Type inference failed for: r2v30 */
        /* JADX WARN: Type inference failed for: r2v36 */
        /* JADX WARN: Type inference failed for: r2v41 */
        /* JADX WARN: Type inference failed for: r2v42 */
        /* JADX WARN: Type inference failed for: r2v55 */
        /* JADX WARN: Type inference failed for: r2v56 */
        /* JADX WARN: Type inference failed for: r2v57 */
        /* JADX WARN: Type inference failed for: r2v62 */
        /* JADX WARN: Type inference failed for: r2v63 */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v29 */
        /* JADX WARN: Type inference failed for: r3v30 */
        /* JADX WARN: Type inference failed for: r3v32, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v33, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v62 */
        /* JADX WARN: Type inference failed for: r3v63 */
        /* JADX WARN: Type inference failed for: r3v64 */
        /* JADX WARN: Type inference failed for: r3v65 */
        /* JADX WARN: Type inference failed for: r4v0, types: [byte, int] */
        /* JADX WARN: Type inference failed for: r4v38 */
        /* JADX WARN: Type inference failed for: r4v39 */
        /* JADX WARN: Type inference failed for: r4v40 */
        /* JADX WARN: Type inference failed for: r4v43 */
        /* JADX WARN: Type inference failed for: r4v45, types: [com.metrolist.music.utils.SyncUtils, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v46, types: [com.metrolist.music.utils.SyncUtils, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v47 */
        /* JADX WARN: Type inference failed for: r4v52 */
        /* JADX WARN: Type inference failed for: r4v57 */
        /* JADX WARN: Type inference failed for: r4v66 */
        /* JADX WARN: Type inference failed for: r4v70 */
        /* JADX WARN: Type inference failed for: r4v71 */
        /* JADX WARN: Type inference failed for: r4v72 */
        /* JADX WARN: Type inference failed for: r4v73 */
        /* JADX WARN: Type inference failed for: r4v83 */
        /* JADX WARN: Type inference failed for: r4v84 */
        /* JADX WARN: Type inference failed for: r7v0 */
        /* JADX WARN: Type inference failed for: r7v11 */
        /* JADX WARN: Type inference failed for: r7v12 */
        /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v17 */
        /* JADX WARN: Type inference failed for: r7v33 */
        /* JADX WARN: Type inference failed for: r7v34 */
        /* JADX WARN: Type inference failed for: r7v35 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x02ab -> B:95:0x0250). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:0x0346 -> B:145:0x035b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:144:0x034e -> B:145:0x035b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0084 -> B:26:0x0087). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws IOException {
            EvaluationSession evaluationSession;
            EvaluationState evaluationState;
            Long l;
            QuickJs quickJs;
            Mutex mutex;
            Mutex mutex2;
            MutatorMutex.Mutator mutator;
            Mutex mutex3;
            Function2 function2;
            Object obj2;
            MutatorMutex mutatorMutex;
            MutatorMutex.Mutator mutator2;
            Object objInvoke;
            Mutex mutex4;
            AtomicReference atomicReference;
            AtomicReference atomicReference2;
            NavDestination navDestination;
            NavDestination navDestination2;
            Bundle arguments$navigation_common_release;
            NavDestination navDestination3;
            String str;
            NavDestination navDestination4;
            byte[] bytes;
            Object objM1046uploadCustomThumbnailLink0E7RQCE;
            InputStream inputStreamOpenInputStream;
            Throwable thM1866exceptionOrNullimpl;
            Throwable th;
            Continuation continuation;
            int i;
            Object obj3;
            Object obj4;
            Object obj5;
            Object obj6;
            SyncUtils syncUtils;
            Object obj7;
            Iterator it;
            ArtistItem artistItem;
            List list;
            Object objArtistEntity;
            String str2;
            Object obj8;
            MusicDatabase musicDatabase;
            QueueKt$Queue$5$1$1 queueKt$Queue$5$1$1;
            Object obj9;
            SyncUtils syncUtils2;
            Object obj10;
            Iterator it2;
            List list2;
            Object objIsLoggedIn;
            Object objM1522withRetryBWLJW6A;
            Object obj11;
            Set set;
            Object objBookmarkedArtistEntitiesByNameAsc;
            SyncUtils syncUtils3;
            ArrayList arrayList;
            Object obj12;
            SyncUtils syncUtils4;
            Object obj13;
            Iterator it3;
            ArtistEntity artistEntity;
            List list3;
            ArtistEntity artistEntity2;
            Iterator it4;
            String str3;
            List list4;
            SyncUtils syncUtils5;
            byte b = this.$r8$classId;
            ?? r7 = 4;
            Unit unit = Unit.INSTANCE;
            ?? r1 = "call to 'resume' before 'invoke' with coroutine";
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r2 = this.$evaluation;
            ?? r3 = 2;
            ?? r4 = 1;
            ?? r42 = 1;
            Continuation continuation2 = null;
            continuation2 = null;
            switch (b) {
                case 0:
                    Long l2 = (Long) this.$handle;
                    QuickJs quickJs2 = (QuickJs) this.this$0;
                    byte b2 = this.label;
                    try {
                        if (b2 == 0) {
                            ResultKt.throwOnFailure(obj);
                            Mutex mutex5 = quickJs2.jobsMutex;
                            evaluationSession = (EvaluationSession) this.$session;
                            evaluationState = (EvaluationState) r2;
                            this.L$0 = mutex5;
                            this.L$1 = evaluationSession;
                            this.L$2 = evaluationState;
                            this.L$3 = quickJs2;
                            this.L$4 = l2;
                            this.label = (byte) 1;
                            if (mutex5.lock(this) != coroutineSingletons) {
                                l = l2;
                                quickJs = quickJs2;
                                mutex = mutex5;
                            }
                            return coroutineSingletons;
                        }
                        if (b2 != 1) {
                            if (b2 != 2) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            l2 = (Long) this.L$2;
                            quickJs2 = (QuickJs) this.L$1;
                            Mutex mutex6 = (Mutex) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            mutex2 = mutex6;
                            QuickJs quickJs3 = quickJs2;
                            try {
                                if (!quickJs3.isClosed()) {
                                    quickJs3.releaseEvaluateResult(quickJs3.context, quickJs3.globals, l2.longValue());
                                }
                                return unit;
                            } finally {
                            }
                        }
                        l = (Long) this.L$4;
                        quickJs = (QuickJs) this.L$3;
                        evaluationState = (EvaluationState) this.L$2;
                        evaluationSession = (EvaluationSession) this.L$1;
                        Mutex mutex7 = (Mutex) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        mutex = mutex7;
                        evaluationSession.evaluations.remove(new Long(evaluationState.promiseId));
                        quickJs.activeEvaluateResults.remove(l);
                        mutex.unlock(null);
                        Mutex mutex8 = quickJs2.jsMutex;
                        this.L$0 = mutex8;
                        this.L$1 = quickJs2;
                        this.L$2 = l2;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = (byte) 2;
                        Object objLock = mutex8.lock(this);
                        mutex2 = mutex8;
                        break;
                    } finally {
                    }
                case 1:
                    MutatorMutex mutatorMutex2 = (MutatorMutex) this.$handle;
                    byte b3 = this.label;
                    try {
                        try {
                            if (b3 == 0) {
                                ResultKt.throwOnFailure(obj);
                                CoroutineScope coroutineScope = (CoroutineScope) this.this$0;
                                MutatePriority mutatePriority = (MutatePriority) this.L$4;
                                CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.Key.$$INSTANCE);
                                element.getClass();
                                MutatorMutex.Mutator mutator3 = new MutatorMutex.Mutator(mutatePriority, (Job) element);
                                mutatorMutex2.tryMutateOrCancel(mutator3);
                                MutexImpl mutexImpl = mutatorMutex2.mutex;
                                Function2 function22 = (Function2) this.$session;
                                this.this$0 = mutator3;
                                this.L$0 = mutexImpl;
                                this.L$1 = function22;
                                this.L$2 = r2;
                                this.L$3 = mutatorMutex2;
                                this.label = (byte) 1;
                                if (mutexImpl.lock(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                mutator = mutator3;
                                mutex3 = mutexImpl;
                                obj2 = r2;
                                function2 = function22;
                            } else {
                                if (b3 != 1) {
                                    if (b3 != 2) {
                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    mutatorMutex = (MutatorMutex) this.L$1;
                                    mutex4 = (Mutex) this.L$0;
                                    mutator2 = (MutatorMutex.Mutator) this.this$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        objInvoke = obj;
                                        atomicReference2 = mutatorMutex.currentMutator;
                                        while (!atomicReference2.compareAndSet(mutator2, null) && atomicReference2.get() == mutator2) {
                                        }
                                        mutex4.unlock(null);
                                        return objInvoke;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        atomicReference = mutatorMutex.currentMutator;
                                        while (!atomicReference.compareAndSet(mutator2, null) && atomicReference.get() == mutator2) {
                                        }
                                        throw th;
                                    }
                                }
                                mutatorMutex2 = (MutatorMutex) this.L$3;
                                Object obj14 = this.L$2;
                                Function2 function23 = (Function2) this.L$1;
                                mutex3 = (Mutex) this.L$0;
                                MutatorMutex.Mutator mutator4 = (MutatorMutex.Mutator) this.this$0;
                                ResultKt.throwOnFailure(obj);
                                mutator = mutator4;
                                function2 = function23;
                                obj2 = obj14;
                            }
                            this.this$0 = mutator;
                            this.L$0 = mutex3;
                            this.L$1 = mutatorMutex;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = (byte) 2;
                            objInvoke = function2.invoke(obj2, this);
                            if (objInvoke == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            mutex4 = mutex3;
                            mutator2 = mutator;
                            atomicReference2 = mutatorMutex.currentMutator;
                            while (!atomicReference2.compareAndSet(mutator2, null)) {
                            }
                            mutex4.unlock(null);
                            return objInvoke;
                        } catch (Throwable th3) {
                            th = th3;
                            mutator2 = mutator;
                            atomicReference = mutatorMutex.currentMutator;
                            while (!atomicReference.compareAndSet(mutator2, null)) {
                            }
                            throw th;
                        }
                        mutatorMutex = mutatorMutex2;
                    } catch (Throwable th4) {
                        r2.unlock(null);
                        throw th4;
                    }
                case 2:
                    BottomSheetState bottomSheetState = (BottomSheetState) this.L$3;
                    TopAppBarState topAppBarState = (TopAppBarState) ((NavDeepLinkRequest) this.L$2).uri;
                    Function1 function1 = (Function1) this.L$0;
                    List list5 = (List) this.L$1;
                    MutableState mutableState = (MutableState) this.$handle;
                    byte b4 = this.label;
                    if (b4 == 0) {
                        ResultKt.throwOnFailure(obj);
                        State state = (State) this.L$4;
                        int i2 = MainActivity.$r8$clinit;
                        if (((Boolean) state.getValue()).booleanValue()) {
                            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) mutableState.getValue();
                            String string = (navBackStackEntry == null || (arguments$navigation_common_release = navBackStackEntry.impl.getArguments$navigation_common_release()) == null) ? null : arguments$navigation_common_release.getString("query");
                            if (string == null) {
                                string = "";
                            }
                            String strRemovePrefix = StringsKt.removePrefix(string, "__metrolist_search_query__");
                            int length = strRemovePrefix.length();
                            function1.invoke(new TextFieldValue(4, TextRangeKt.TextRange(length, length), strRemovePrefix));
                        } else {
                            int size = list5.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size) {
                                    String str4 = ((Screens) list5.get(i3)).route;
                                    NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) mutableState.getValue();
                                    if (str4.equals((navBackStackEntry2 == null || (navDestination = navBackStackEntry2.destination) == null) ? null : (String) navDestination.impl.layoutNodes)) {
                                        function1.invoke(new TextFieldValue(7, 0L, (String) null));
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                        int size2 = list5.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size2) {
                                String str5 = ((Screens) list5.get(i4)).route;
                                NavBackStackEntry navBackStackEntry3 = (NavBackStackEntry) mutableState.getValue();
                                if (str5.equals((navBackStackEntry3 == null || (navDestination2 = navBackStackEntry3.destination) == null) ? null : (String) navDestination2.impl.layoutNodes)) {
                                    String str6 = (String) this.$session;
                                    int size3 = list5.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < size3) {
                                            if (((Screens) list5.get(i5)).route.equals(str6)) {
                                                this.label = (byte) 1;
                                                if (AppBarKt.resetHeightOffset(topAppBarState, this) != coroutineSingletons) {
                                                }
                                            } else {
                                                i5++;
                                            }
                                        }
                                    }
                                } else {
                                    i4++;
                                }
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (b4 != 1) {
                        if (b4 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        int i6 = MainActivity.$r8$clinit;
                        NavBackStackEntry navBackStackEntry4 = (NavBackStackEntry) mutableState.getValue();
                        if (navBackStackEntry4 != null && (navDestination4 = navBackStackEntry4.destination) != null) {
                            continuation2 = (String) navDestination4.impl.layoutNodes;
                        }
                        if (Intrinsics.areEqual(continuation2, "equalizer") && bottomSheetState.isExpanded()) {
                            bottomSheetState.collapseSoft();
                        }
                        NavBackStackEntry currentBackStackEntry$navigation_runtime_release = ((NavHostController) this.this$0).impl.getCurrentBackStackEntry$navigation_runtime_release();
                        if (currentBackStackEntry$navigation_runtime_release == null || (navDestination3 = currentBackStackEntry$navigation_runtime_release.destination) == null || (str = (String) navDestination3.impl.layoutNodes) == null) {
                            return unit;
                        }
                        ((Function1) r2).invoke(str);
                        return unit;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.label = (byte) 2;
                    break;
                case 3:
                    MusicDatabase musicDatabase2 = (MusicDatabase) this.$handle;
                    Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.L$4;
                    MutableState mutableState2 = (MutableState) this.L$3;
                    Uri uri = (Uri) this.this$0;
                    Playlist playlist = (Playlist) this.L$2;
                    PlaylistEntity playlistEntity = playlist.playlist;
                    byte b5 = this.label;
                    if (b5 == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (playlistEntity.browseId == null) {
                            mutableState2.setValue(uri.toString());
                            ref$BooleanRef.element = true;
                            musicDatabase2.query(new SongMenuKt$$ExternalSyntheticLambda4((Object) playlist, (Object) uri, (byte) 20));
                            return unit;
                        }
                        Context context = (Context) this.$session;
                        context.getClass();
                        try {
                            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        } catch (SecurityException unused) {
                        }
                        if (inputStreamOpenInputStream != null) {
                            try {
                                bytes = EntryPoints.readBytes(inputStreamOpenInputStream);
                                inputStreamOpenInputStream.close();
                            } finally {
                            }
                        } else {
                            bytes = null;
                        }
                        YouTube youTube = YouTube.INSTANCE;
                        String str7 = playlistEntity.browseId;
                        bytes.getClass();
                        this.label = (byte) 1;
                        objM1046uploadCustomThumbnailLink0E7RQCE = youTube.m1046uploadCustomThumbnailLink0E7RQCE(str7, bytes, this);
                        if (objM1046uploadCustomThumbnailLink0E7RQCE != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (b5 != 1) {
                        if (b5 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = (Throwable) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        thM1866exceptionOrNullimpl = th;
                        UtilsKt.reportException(thM1866exceptionOrNullimpl);
                        return unit;
                    }
                    ResultKt.throwOnFailure(obj);
                    objM1046uploadCustomThumbnailLink0E7RQCE = ((Result) obj).value;
                    if (!(objM1046uploadCustomThumbnailLink0E7RQCE instanceof Result.Failure)) {
                        String str8 = (String) objM1046uploadCustomThumbnailLink0E7RQCE;
                        mutableState2.setValue(str8);
                        ref$BooleanRef.element = true;
                        musicDatabase2.query(new PlaylistMenuKt$$ExternalSyntheticLambda21(playlist, str8, r4));
                    }
                    SnackbarHostState snackbarHostState = (SnackbarHostState) r2;
                    thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM1046uploadCustomThumbnailLink0E7RQCE);
                    if (thM1866exceptionOrNullimpl == null) {
                        return unit;
                    }
                    if (thM1866exceptionOrNullimpl instanceof ClientRequestException) {
                        ClientRequestException clientRequestException = (ClientRequestException) thM1866exceptionOrNullimpl;
                        String str9 = clientRequestException.getResponse().getStatus().getValue() + ServerSentEventKt.SPACE + clientRequestException.getResponse().getStatus().getDescription();
                        this.L$1 = objM1046uploadCustomThumbnailLink0E7RQCE;
                        this.L$0 = thM1866exceptionOrNullimpl;
                        this.label = (byte) 2;
                        if (SnackbarHostState.showSnackbar$default(snackbarHostState, str9, null, this, 14) != coroutineSingletons) {
                            th = thM1866exceptionOrNullimpl;
                            thM1866exceptionOrNullimpl = th;
                        }
                        return coroutineSingletons;
                    }
                    UtilsKt.reportException(thM1866exceptionOrNullimpl);
                    return unit;
                case 4:
                    ?? r0 = (SyncUtils) r2;
                    ?? it5 = this.label;
                    Continuation continuation3 = null;
                    try {
                        try {
                        } catch (Exception unused2) {
                            continuation = continuation3;
                            ConnectionPool connectionPool = Timber.Forest;
                            String str10 = r1.id;
                            connectionPool.getClass();
                            ConnectionPool.e$1(new Object[0]);
                            list2 = r0;
                            it2 = it5;
                            obj10 = r3;
                            syncUtils2 = r4;
                            obj9 = r7;
                            continuation3 = continuation;
                            r0 = list2;
                            it5 = it2;
                            r3 = obj10;
                            r4 = syncUtils2;
                            r7 = obj9;
                            try {
                                if (!it5.hasNext()) {
                                }
                            } catch (Exception unused3) {
                                it5 = r3;
                                r42 = r7;
                                i = 0;
                                Timber.Forest.getClass();
                                ConnectionPool.e$1(new Object[0]);
                                obj5 = it5;
                                obj4 = r42;
                                obj3 = obj4;
                                if (Result.m1866exceptionOrNullimpl(obj5) != null) {
                                }
                                if (Result.m1866exceptionOrNullimpl(obj3) == null) {
                                }
                            }
                        }
                    } catch (Exception unused4) {
                    }
                    switch (it5) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            this.label = (byte) 1;
                            int i7 = SyncUtils.$r8$clinit;
                            objIsLoggedIn = r0.isLoggedIn(this);
                            if (objIsLoggedIn != coroutineSingletons) {
                                if (((Boolean) objIsLoggedIn).booleanValue()) {
                                    Timber.Forest.getClass();
                                    ConnectionPool.w(new Object[0]);
                                    return unit;
                                }
                                SyncUtils$executeSyncLikedSongs$2$1 syncUtils$executeSyncLikedSongs$2$1 = new SyncUtils$executeSyncLikedSongs$2$1(r4, continuation3, r4);
                                this.label = (byte) 2;
                                int i8 = SyncUtils.$r8$clinit;
                                objM1522withRetryBWLJW6A = r0.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSyncLikedSongs$2$1, this);
                                if (objM1522withRetryBWLJW6A != coroutineSingletons) {
                                    obj11 = objM1522withRetryBWLJW6A;
                                    if (obj11 instanceof Result.Failure) {
                                        Object obj15 = ((Result) obj11).value;
                                        if (obj15 instanceof Result.Failure) {
                                            i = 0;
                                            obj5 = obj15;
                                            obj4 = obj11;
                                            obj3 = obj4;
                                            if (Result.m1866exceptionOrNullimpl(obj5) != null) {
                                            }
                                            if (Result.m1866exceptionOrNullimpl(obj3) == null) {
                                            }
                                        } else {
                                            List list6 = ((LibraryPage) obj15).items;
                                            ArrayList arrayList2 = new ArrayList();
                                            for (Object obj16 : list6) {
                                                if (obj16 instanceof ArtistItem) {
                                                    arrayList2.add(obj16);
                                                }
                                            }
                                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                                            int size4 = arrayList2.size();
                                            int i9 = 0;
                                            while (i9 < size4) {
                                                Object obj17 = arrayList2.get(i9);
                                                i9++;
                                                arrayList3.add(((ArtistItem) obj17).id);
                                            }
                                            set = CollectionsKt.toSet(arrayList3);
                                            MusicDatabase musicDatabase3 = r0.database;
                                            this.L$1 = obj11;
                                            this.L$0 = r0;
                                            this.L$2 = obj15;
                                            this.L$3 = set;
                                            this.this$0 = arrayList2;
                                            this.label = (byte) 3;
                                            objBookmarkedArtistEntitiesByNameAsc = musicDatabase3.$$delegate_0.bookmarkedArtistEntitiesByNameAsc(this);
                                            if (objBookmarkedArtistEntitiesByNameAsc != coroutineSingletons) {
                                                syncUtils3 = r0;
                                                arrayList = arrayList2;
                                                it5 = obj15;
                                                r42 = obj11;
                                                ArrayList arrayList4 = new ArrayList();
                                                for (Object obj18 : (List) objBookmarkedArtistEntitiesByNameAsc) {
                                                    if (!set.contains(((ArtistEntity) obj18).id)) {
                                                        arrayList4.add(obj18);
                                                    }
                                                }
                                                Iterator it6 = arrayList4.iterator();
                                                obj12 = r42;
                                                syncUtils4 = syncUtils3;
                                                obj13 = it5;
                                                it3 = it6;
                                                list3 = arrayList;
                                                while (it3.hasNext()) {
                                                    try {
                                                        artistEntity = (ArtistEntity) it3.next();
                                                        MusicDatabase musicDatabase4 = syncUtils4.database;
                                                        try {
                                                        } catch (Exception unused5) {
                                                            artistEntity2 = artistEntity;
                                                        }
                                                        try {
                                                        } catch (Exception unused6) {
                                                            artistEntity2 = artistEntity;
                                                        }
                                                        ArtistEntity artistEntityCopy$default = ArtistEntity.copy$default(artistEntity, null, null, null, null, artistEntity.bookmarkedAt != null ? null : LocalDateTime.now(), false, null, 479);
                                                        artistEntity2 = artistEntity;
                                                        try {
                                                        } catch (Exception unused7) {
                                                            artistEntity = artistEntity2;
                                                            ConnectionPool connectionPool2 = Timber.Forest;
                                                            String str11 = artistEntity.id;
                                                            connectionPool2.getClass();
                                                            ConnectionPool.e$1(new Object[0]);
                                                            list3 = list3;
                                                            obj13 = obj13;
                                                            syncUtils4 = syncUtils4;
                                                            while (it3.hasNext()) {
                                                            }
                                                            it5 = list3.iterator();
                                                            r7 = obj12;
                                                            r0 = list3;
                                                            r3 = obj13;
                                                            r4 = syncUtils4;
                                                            if (!it5.hasNext()) {
                                                            }
                                                        }
                                                        musicDatabase4.getClass();
                                                        musicDatabase4.$$delegate_0.update(artistEntityCopy$default);
                                                        this.L$1 = obj12;
                                                        this.L$0 = syncUtils4;
                                                        this.L$2 = obj13;
                                                        this.L$3 = null;
                                                        this.this$0 = null;
                                                        this.L$4 = it3;
                                                        this.$handle = artistEntity2;
                                                        this.$session = list3;
                                                        this.label = (byte) 4;
                                                        if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                                                        }
                                                    } catch (Exception unused8) {
                                                        it5 = obj13;
                                                        r42 = obj12;
                                                        i = 0;
                                                        Timber.Forest.getClass();
                                                        ConnectionPool.e$1(new Object[0]);
                                                        obj5 = it5;
                                                        obj4 = r42;
                                                        obj3 = obj4;
                                                        if (Result.m1866exceptionOrNullimpl(obj5) != null) {
                                                        }
                                                        if (Result.m1866exceptionOrNullimpl(obj3) == null) {
                                                        }
                                                    }
                                                }
                                                it5 = list3.iterator();
                                                r7 = obj12;
                                                r0 = list3;
                                                r3 = obj13;
                                                r4 = syncUtils4;
                                                if (!it5.hasNext()) {
                                                    ConnectionPool connectionPool3 = Timber.Forest;
                                                    r0.size();
                                                    connectionPool3.getClass();
                                                    ConnectionPool.d(new Object[0]);
                                                    obj5 = r3;
                                                    obj4 = r7;
                                                    i = 0;
                                                    obj3 = obj4;
                                                    if (Result.m1866exceptionOrNullimpl(obj5) != null) {
                                                        Timber.Forest.getClass();
                                                        ConnectionPool.e$1(new Object[i]);
                                                        obj3 = obj4;
                                                    }
                                                    if (Result.m1866exceptionOrNullimpl(obj3) == null) {
                                                        return unit;
                                                    }
                                                    Timber.Forest.getClass();
                                                    ConnectionPool.e$1(new Object[i]);
                                                    return unit;
                                                }
                                                r1 = (ArtistItem) it5.next();
                                                MusicDatabase musicDatabase5 = r4.database;
                                                String str12 = r1.id;
                                                this.L$1 = r7;
                                                this.L$0 = r4;
                                                this.L$2 = r3;
                                                this.L$3 = continuation3;
                                                this.this$0 = continuation3;
                                                this.L$4 = it5;
                                                this.$handle = r1;
                                                this.$session = r0;
                                                this.label = (byte) 5;
                                                objArtistEntity = musicDatabase5.$$delegate_0.artistEntity(str12, this);
                                                r0 = r0;
                                                r1 = r1;
                                                it5 = it5;
                                                r3 = r3;
                                                r4 = r4;
                                                r7 = r7;
                                                if (objArtistEntity != coroutineSingletons) {
                                                    ArtistEntity artistEntity3 = (ArtistEntity) objArtistEntity;
                                                    str2 = r1.channelId;
                                                    String str13 = str2;
                                                    if (str2 == null) {
                                                        String str14 = r1.id;
                                                        boolean zStartsWith = StringsKt__StringsJVMKt.startsWith(str14, "UC", false);
                                                        str13 = str14;
                                                        if (!zStartsWith) {
                                                            obj8 = continuation3;
                                                        }
                                                        musicDatabase = r4.database;
                                                        Continuation continuation4 = continuation3;
                                                        ArtistItem artistItem2 = r1;
                                                        queueKt$Queue$5$1$1 = new QueueKt$Queue$5$1$1((Object) artistEntity3, (Object) artistItem2, obj8, continuation4, (byte) 10);
                                                        continuation = continuation4;
                                                        this.L$1 = r7;
                                                        this.L$0 = r4;
                                                        this.L$2 = r3;
                                                        this.L$3 = continuation;
                                                        this.this$0 = continuation;
                                                        this.L$4 = it5;
                                                        this.$handle = r1;
                                                        this.$session = r0;
                                                        this.label = (byte) 6;
                                                        list = r0;
                                                        artistItem = r1;
                                                        it = it5;
                                                        obj7 = r3;
                                                        syncUtils = r4;
                                                        obj6 = r7;
                                                        if (musicDatabase.withTransaction(queueKt$Queue$5$1$1, this) != coroutineSingletons) {
                                                            this.L$1 = obj6;
                                                            this.L$0 = syncUtils;
                                                            this.L$2 = obj7;
                                                            this.L$3 = continuation;
                                                            this.this$0 = continuation;
                                                            this.L$4 = it;
                                                            this.$handle = artistItem;
                                                            this.$session = list;
                                                            this.label = (byte) 7;
                                                            list2 = list;
                                                            it2 = it;
                                                            obj10 = obj7;
                                                            syncUtils2 = syncUtils;
                                                            obj9 = obj6;
                                                            break;
                                                        }
                                                    }
                                                    obj8 = str13;
                                                    musicDatabase = r4.database;
                                                    Continuation continuation42 = continuation3;
                                                    ArtistItem artistItem22 = r1;
                                                    queueKt$Queue$5$1$1 = new QueueKt$Queue$5$1$1((Object) artistEntity3, (Object) artistItem22, obj8, continuation42, (byte) 10);
                                                    continuation = continuation42;
                                                    this.L$1 = r7;
                                                    this.L$0 = r4;
                                                    this.L$2 = r3;
                                                    this.L$3 = continuation;
                                                    this.this$0 = continuation;
                                                    this.L$4 = it5;
                                                    this.$handle = r1;
                                                    this.$session = r0;
                                                    this.label = (byte) 6;
                                                    list = r0;
                                                    artistItem = r1;
                                                    it = it5;
                                                    obj7 = r3;
                                                    syncUtils = r4;
                                                    obj6 = r7;
                                                    if (musicDatabase.withTransaction(queueKt$Queue$5$1$1, this) != coroutineSingletons) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        i = 0;
                                        obj3 = obj11;
                                        if (Result.m1866exceptionOrNullimpl(obj3) == null) {
                                        }
                                    }
                                }
                            }
                            return coroutineSingletons;
                        case 1:
                            ResultKt.throwOnFailure(obj);
                            objIsLoggedIn = obj;
                            if (((Boolean) objIsLoggedIn).booleanValue()) {
                            }
                            break;
                        case 2:
                            ResultKt.throwOnFailure(obj);
                            objM1522withRetryBWLJW6A = ((Result) obj).value;
                            obj11 = objM1522withRetryBWLJW6A;
                            if (obj11 instanceof Result.Failure) {
                            }
                            break;
                        case 3:
                            ArrayList arrayList5 = (ArrayList) this.this$0;
                            set = (Set) this.L$3;
                            Object obj19 = this.L$2;
                            syncUtils3 = (SyncUtils) this.L$0;
                            Object obj20 = this.L$1;
                            ResultKt.throwOnFailure(obj);
                            objBookmarkedArtistEntitiesByNameAsc = obj;
                            arrayList = arrayList5;
                            it5 = obj19;
                            r42 = obj20;
                            ArrayList arrayList42 = new ArrayList();
                            while (r6.hasNext()) {
                            }
                            Iterator it62 = arrayList42.iterator();
                            obj12 = r42;
                            syncUtils4 = syncUtils3;
                            obj13 = it5;
                            it3 = it62;
                            list3 = arrayList;
                            while (it3.hasNext()) {
                            }
                            it5 = list3.iterator();
                            r7 = obj12;
                            r0 = list3;
                            r3 = obj13;
                            r4 = syncUtils4;
                            if (!it5.hasNext()) {
                            }
                            break;
                        case 4:
                            list3 = (List) this.$session;
                            artistEntity = (ArtistEntity) this.$handle;
                            it3 = (Iterator) this.L$4;
                            obj13 = this.L$2;
                            syncUtils4 = (SyncUtils) this.L$0;
                            obj12 = this.L$1;
                            try {
                                ResultKt.throwOnFailure(obj);
                                list3 = list3;
                                obj13 = obj13;
                                syncUtils4 = syncUtils4;
                            } catch (Exception unused9) {
                                ConnectionPool connectionPool22 = Timber.Forest;
                                String str112 = artistEntity.id;
                                connectionPool22.getClass();
                                ConnectionPool.e$1(new Object[0]);
                                list3 = list3;
                                obj13 = obj13;
                                syncUtils4 = syncUtils4;
                                while (it3.hasNext()) {
                                }
                                it5 = list3.iterator();
                                r7 = obj12;
                                r0 = list3;
                                r3 = obj13;
                                r4 = syncUtils4;
                                if (!it5.hasNext()) {
                                }
                            }
                            while (it3.hasNext()) {
                            }
                            it5 = list3.iterator();
                            r7 = obj12;
                            r0 = list3;
                            r3 = obj13;
                            r4 = syncUtils4;
                            if (!it5.hasNext()) {
                            }
                            break;
                        case 5:
                            List list7 = (List) this.$session;
                            ArtistItem artistItem3 = (ArtistItem) this.$handle;
                            Iterator it7 = (Iterator) this.L$4;
                            Object obj21 = this.L$2;
                            SyncUtils syncUtils6 = (SyncUtils) this.L$0;
                            Object obj22 = this.L$1;
                            ResultKt.throwOnFailure(obj);
                            objArtistEntity = obj;
                            r0 = list7;
                            r1 = artistItem3;
                            it5 = it7;
                            r3 = obj21;
                            r4 = syncUtils6;
                            r7 = obj22;
                            ArtistEntity artistEntity32 = (ArtistEntity) objArtistEntity;
                            str2 = r1.channelId;
                            String str132 = str2;
                            if (str2 == null) {
                            }
                            obj8 = str132;
                            musicDatabase = r4.database;
                            Continuation continuation422 = continuation3;
                            ArtistItem artistItem222 = r1;
                            queueKt$Queue$5$1$1 = new QueueKt$Queue$5$1$1((Object) artistEntity32, (Object) artistItem222, obj8, continuation422, (byte) 10);
                            continuation = continuation422;
                            this.L$1 = r7;
                            this.L$0 = r4;
                            this.L$2 = r3;
                            this.L$3 = continuation;
                            this.this$0 = continuation;
                            this.L$4 = it5;
                            this.$handle = r1;
                            this.$session = r0;
                            this.label = (byte) 6;
                            list = r0;
                            artistItem = r1;
                            it = it5;
                            obj7 = r3;
                            syncUtils = r4;
                            obj6 = r7;
                            if (musicDatabase.withTransaction(queueKt$Queue$5$1$1, this) != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        case 6:
                            List list8 = (List) this.$session;
                            ArtistItem artistItem4 = (ArtistItem) this.$handle;
                            Iterator it8 = (Iterator) this.L$4;
                            Object obj23 = this.L$2;
                            SyncUtils syncUtils7 = (SyncUtils) this.L$0;
                            Object obj24 = this.L$1;
                            ResultKt.throwOnFailure(obj);
                            continuation = null;
                            list = list8;
                            artistItem = artistItem4;
                            it = it8;
                            obj7 = obj23;
                            syncUtils = syncUtils7;
                            obj6 = obj24;
                            this.L$1 = obj6;
                            this.L$0 = syncUtils;
                            this.L$2 = obj7;
                            this.L$3 = continuation;
                            this.this$0 = continuation;
                            this.L$4 = it;
                            this.$handle = artistItem;
                            this.$session = list;
                            this.label = (byte) 7;
                            list2 = list;
                            it2 = it;
                            obj10 = obj7;
                            syncUtils2 = syncUtils;
                            obj9 = obj6;
                            break;
                        case 7:
                            List list9 = (List) this.$session;
                            Iterator it9 = (Iterator) this.L$4;
                            Object obj25 = this.L$2;
                            SyncUtils syncUtils8 = (SyncUtils) this.L$0;
                            Object obj26 = this.L$1;
                            ResultKt.throwOnFailure(obj);
                            continuation = null;
                            list2 = list9;
                            it2 = it9;
                            obj10 = obj25;
                            syncUtils2 = syncUtils8;
                            obj9 = obj26;
                            continuation3 = continuation;
                            r0 = list2;
                            it5 = it2;
                            r3 = obj10;
                            r4 = syncUtils2;
                            r7 = obj9;
                            if (!it5.hasNext()) {
                            }
                            break;
                        default:
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                default:
                    String str15 = (String) this.$session;
                    String str16 = (String) r2;
                    SyncUtils syncUtils9 = (SyncUtils) this.$handle;
                    byte b6 = this.label;
                    try {
                        if (b6 == 0) {
                            ResultKt.throwOnFailure(obj);
                            ArrayList arrayList6 = new ArrayList();
                            it4 = ((List) this.L$4).iterator();
                            str3 = str15;
                            list4 = arrayList6;
                            syncUtils5 = syncUtils9;
                            if (it4.hasNext()) {
                            }
                            return coroutineSingletons;
                        }
                        if (b6 != 1) {
                            if (b6 == 2) {
                                ResultKt.throwOnFailure(obj);
                                return unit;
                            }
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        String str17 = (String) this.this$0;
                        it4 = (Iterator) this.L$3;
                        str3 = (String) this.L$2;
                        syncUtils5 = (SyncUtils) this.L$1;
                        list4 = (List) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (CancellationException e) {
                            throw e;
                        } catch (Exception unused10) {
                            Timber.Forest.getClass();
                            ConnectionPool.e$1(new Object[0]);
                        }
                        list4.add(str17);
                        if (it4.hasNext()) {
                            str17 = (String) it4.next();
                            SyncUtils$executeSaveEpisode$2$3 syncUtils$executeSaveEpisode$2$3 = new SyncUtils$executeSaveEpisode$2$3(str3, str17, continuation2, r4);
                            this.L$0 = list4;
                            this.L$1 = syncUtils5;
                            this.L$2 = str3;
                            this.L$3 = it4;
                            this.this$0 = str17;
                            this.label = (byte) 1;
                            int i10 = SyncUtils.$r8$clinit;
                            if (syncUtils5.runQueuedPlaylistEdit(syncUtils$executeSaveEpisode$2$3, this) == coroutineSingletons) {
                            }
                            list4.add(str17);
                            if (it4.hasNext()) {
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.this$0 = null;
                                this.label = (byte) 2;
                                int i11 = SyncUtils.$r8$clinit;
                                break;
                            }
                        }
                        return coroutineSingletons;
                    } finally {
                        int i12 = SyncUtils.$r8$clinit;
                        syncUtils9.unmarkPlaylistModifying(str16);
                    }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Playlist playlist, MutableState mutableState, Uri uri, Ref$BooleanRef ref$BooleanRef, MusicDatabase musicDatabase, Context context, SnackbarHostState snackbarHostState, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 3;
            this.L$2 = playlist;
            this.L$3 = mutableState;
            this.this$0 = uri;
            this.L$4 = ref$BooleanRef;
            this.$handle = musicDatabase;
            this.$session = context;
            this.$evaluation = snackbarHostState;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(SyncUtils syncUtils, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 4;
            this.$evaluation = syncUtils;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass3(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.L$4 = obj;
            this.$handle = obj2;
            this.$session = obj3;
            this.$evaluation = obj4;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(QuickJs quickJs, EvaluationSession evaluationSession, EvaluationState evaluationState, Long l, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 0;
            this.this$0 = quickJs;
            this.$session = evaluationSession;
            this.$evaluation = evaluationState;
            this.$handle = l;
        }
    }

    private final void onModuleLoadFailed(String name) {
    }

    private final void onModuleCompiled(String name, byte[] bytecode) {
    }

    public final <R> void defineBinding(String name, AsyncFunctionBinding binding) throws QuickJsException {
        name.getClass();
        binding.getClass();
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            ensureNotClosed();
            defineFunction(this.globals, this.context, name, true);
            this.globalFunctions.put(name, binding);
            return;
        }
        Mutex mutex = this.jsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        ensureNotClosed();
        defineFunction(this.globals, this.context, name, true);
        this.globalFunctions.put(name, binding);
        mutex.unlock(null);
    }

    public final void addModule(byte[] bytecode) throws QuickJsException {
        bytecode.getClass();
        if (BindingCallbackContext_jniKt.isInBindingCallback(this)) {
            ensureNotClosed();
            this.modules.add(bytecode);
            return;
        }
        Mutex mutex = this.jsMutex;
        while (!mutex.tryLock()) {
            try {
                Thread.yield();
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        ensureNotClosed();
        this.modules.add(bytecode);
        mutex.unlock(null);
    }

    public /* synthetic */ QuickJs(CoroutineDispatcher coroutineDispatcher, ModuleLoader moduleLoader, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineDispatcher, moduleLoader);
    }
}
