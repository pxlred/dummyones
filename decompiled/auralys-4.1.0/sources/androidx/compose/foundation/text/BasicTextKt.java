package androidx.compose.foundation.text;

import android.content.Context;
import android.os.Build;
import android.text.Spanned;
import android.view.KeyEvent;
import androidx.collection.internal.Lock;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.ScrollKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.ScrollState$$ExternalSyntheticLambda0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.OffsetKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.relocation.BringIntoViewRequesterImpl;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt__BringIntoViewRequesterKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuModifierKt;
import androidx.compose.foundation.text.handwriting.StylusHandwritingKt;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter;
import androidx.compose.foundation.text.input.internal.CoreTextFieldSemanticsModifier;
import androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt;
import androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt;
import androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors_androidKt;
import androidx.compose.foundation.text.selection.SelectedTextType;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$3;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager$paste$1;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.ButtonKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.ButtonKt$$ExternalSyntheticLambda4;
import androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda17;
import androidx.compose.material3.ScrimKt$Scrim$dismissModifier$1$1;
import androidx.compose.material3.SegmentedButtonKt$$ExternalSyntheticLambda4;
import androidx.compose.material3.SliderKt$SliderImpl$3$1;
import androidx.compose.material3.SliderState$$ExternalSyntheticLambda0;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda5;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda6;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.ZIndexNode$$ExternalSyntheticLambda0;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.pointer.AndroidPointerIconType;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.Clipboard;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.LazyWindowInfo;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.StringAnnotation;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.PlatformTextInputService;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.provider.CallbackWrapper;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.EmojiProcessor;
import androidx.emoji2.text.TypefaceEmojiSpan;
import androidx.media3.common.util.LongArrayQueue;
import androidx.media3.session.MediaNotificationManager$$ExternalSyntheticLambda6;
import coil3.RealImageLoader$execute$result$1;
import coil3.compose.internal.UtilsKt$$ExternalSyntheticLambda0;
import coil3.network.NetworkFetcher;
import coil3.util.FileSystemsKt;
import com.google.common.math.IntMath;
import com.metrolist.innertubex.InnerTube$$ExternalSyntheticLambda2;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda29;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda59;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda9;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.metrolist.music.ui.component.AuralysBrandKt$$ExternalSyntheticLambda6;
import com.metrolist.music.ui.component.BottomSheetKt$BottomSheet$3$1;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda11;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda34;
import com.metrolist.music.ui.player.ThumbnailKt$$ExternalSyntheticLambda1;
import com.metrolist.music.ui.screens.LoginScreenKt$$ExternalSyntheticLambda17;
import com.metrolist.music.utils.SyncUtils$executeSyncPlaylist$2;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt__StringsKt$$ExternalSyntheticLambda1;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.http2.Huffman;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class BasicTextKt {
    public static final DrawResult defaultKeyMapping = new DrawResult((byte) 17, (Object) new KeyMappingKt$commonKeyMapping$1(0));
    public static final KeyMappingKt$commonKeyMapping$1 platformDefaultKeyMapping = new KeyMappingKt$commonKeyMapping$1(1);
    public static final AndroidPointerIconType handwritingPointerIcon = new AndroidPointerIconType(1022);

    /* JADX WARN: Removed duplicated region for block: B:100:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0113  */
    /* renamed from: BasicText-CL7eQgs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m186BasicTextCL7eQgs(final AnnotatedString annotatedString, final Modifier modifier, final TextStyle textStyle, final Function1 function1, final int i, final boolean z, final int i2, int i3, Map map, Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        TextStyle textStyle2;
        Function1 function12;
        int i8;
        int i9;
        int i10;
        int i11;
        GapComposer gapComposer;
        final Map map2;
        final int i12;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        boolean z2;
        int i13;
        boolean z3;
        FontFamily.Resolver resolver;
        boolean z4;
        Object objRememberedValue;
        MutableState mutableState;
        boolean zChanged;
        Object objRememberedValue2;
        Map map3;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1343466571);
        if ((i4 & 6) == 0) {
            i7 = (gapComposer2.changed(annotatedString) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= gapComposer2.changed(modifier) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            textStyle2 = textStyle;
            i7 |= gapComposer2.changed(textStyle2) ? 256 : 128;
        } else {
            textStyle2 = textStyle;
        }
        if ((i4 & 3072) == 0) {
            function12 = function1;
            i7 |= gapComposer2.changedInstance(function12) ? 2048 : 1024;
        } else {
            function12 = function1;
        }
        if ((i4 & 24576) == 0) {
            i7 |= gapComposer2.changed(i) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i7 |= gapComposer2.changed(z) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i7 |= gapComposer2.changed(i2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i14 = i6 & 128;
        if (i14 == 0) {
            if ((12582912 & i4) == 0) {
                i8 = i3;
                i7 |= gapComposer2.changed(i8) ? 8388608 : 4194304;
            }
            i9 = i6 & 256;
            if (i9 == 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                i7 |= gapComposer2.changedInstance(map) ? 67108864 : 33554432;
            }
            int i15 = i7 | 805306368;
            if ((i6 & 1024) == 0) {
                i11 = i5 | 6;
                i10 = i15;
            } else if ((i5 & 6) == 0) {
                i10 = i15;
                i11 = i5 | ((i5 & 8) == 0 ? gapComposer2.changed((Object) null) : gapComposer2.changedInstance(null) ? 4 : 2);
            } else {
                i10 = i15;
                i11 = i5;
            }
            boolean z5 = false;
            if (gapComposer2.shouldExecute(i10 & 1, (i10 & 306783379) == 306783378 || (i11 & 3) != 2)) {
                gapComposer = gapComposer2;
                gapComposer.skipToGroupEnd();
                map2 = map;
                i12 = i8;
            } else {
                int i16 = i14 != 0 ? 1 : i8;
                Map map4 = i9 != 0 ? EmptyMap.INSTANCE : map;
                validateMinMaxLines(i16, i2);
                if (gapComposer2.consume(SelectionRegistrarKt.LocalSelectionRegistrar) != null) {
                    PathKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                gapComposer2.startReplaceGroup(1588900273);
                gapComposer2.end(false);
                Pair pair = AnnotatedStringResolveInlineContentKt.EmptyInlineContent;
                int length = annotatedString.text.length();
                List list = annotatedString.annotations;
                if (list != null) {
                    int size = list.size();
                    int i17 = 0;
                    while (i17 < size) {
                        AnnotatedString.Range range = (AnnotatedString.Range) list.get(i17);
                        if ((range.item instanceof StringAnnotation) && "androidx.compose.foundation.text.inlineContent".equals(range.tag)) {
                            int i18 = range.start;
                            int i19 = range.end;
                            z2 = false;
                            if (AnnotatedStringKt.intersect(0, length, i18, i19)) {
                                i13 = i11;
                                z3 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                        }
                        i17++;
                        z5 = z2;
                    }
                    z2 = z5;
                    i13 = i11;
                    z3 = z2;
                    boolean zHasLinks = MathKt.hasLinks(annotatedString);
                    resolver = (FontFamily.Resolver) gapComposer2.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                    if (!z3 || zHasLinks) {
                        gapComposer = gapComposer2;
                        gapComposer.startReplaceGroup(1590195670);
                        z4 = (i10 & 14) != 4 ? true : z2;
                        objRememberedValue = gapComposer.rememberedValue();
                        Object obj = Composer.Companion.Empty;
                        if (!z4 || objRememberedValue == obj) {
                            objRememberedValue = Stack.mutableStateOf$default(annotatedString);
                            gapComposer.updateRememberedValue(objRememberedValue);
                        }
                        mutableState = (MutableState) objRememberedValue;
                        AnnotatedString annotatedString2 = (AnnotatedString) mutableState.getValue();
                        zChanged = gapComposer.changed(mutableState);
                        objRememberedValue2 = gapComposer.rememberedValue();
                        if (!zChanged || objRememberedValue2 == obj) {
                            objRememberedValue2 = new TooltipKt$$ExternalSyntheticLambda5(mutableState, (byte) 3);
                            gapComposer.updateRememberedValue(objRememberedValue2);
                        }
                        int i20 = i10 << 6;
                        int i21 = i16;
                        map3 = map4;
                        m190LayoutWithLinksAndInlineContent11Od_4g(modifier, annotatedString2, function1, z3, map3, textStyle, i, z, i2, i21, resolver, (Function1) objRememberedValue2, gapComposer, ((i10 >> 3) & 910) | ((i10 >> 12) & 57344) | ((i10 << 9) & 458752) | (3670016 & i20) | (29360128 & i20) | (234881024 & i20) | (i20 & 1879048192), ((i10 >> 21) & 896) | ((i13 << 12) & 57344));
                        i16 = i21;
                        gapComposer.end(z2);
                    } else {
                        gapComposer2.startReplaceGroup(1589148149);
                        BasicText_androidKt.BackgroundTextMeasurement(annotatedString, textStyle2, resolver, null, z, gapComposer2);
                        gapComposer = gapComposer2;
                        Modifier modifierM193textModifierCL7eQgs = m193textModifierCL7eQgs(modifier, annotatedString, textStyle, function12, i, z, i2, i16, resolver, null, null, null);
                        EmptyMeasurePolicy emptyMeasurePolicy = EmptyMeasurePolicy.INSTANCE;
                        int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                        Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM193textModifierCL7eQgs);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                        ComposeUiNode.Companion.getClass();
                        gapComposer.startReusableNode();
                        if (gapComposer.inserting) {
                            gapComposer.createNode(LayoutNode.Constructor);
                        } else {
                            gapComposer.useNode();
                        }
                        Stack.m390setimpl(gapComposer, emptyMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        Stack.m389reconcileimpl(gapComposer);
                        Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                        Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                        gapComposer.end(true);
                        gapComposer.end(false);
                        map3 = map4;
                    }
                    map2 = map3;
                    i12 = i16;
                } else {
                    z2 = z5;
                    i13 = i11;
                    z3 = z2;
                    boolean zHasLinks2 = MathKt.hasLinks(annotatedString);
                    resolver = (FontFamily.Resolver) gapComposer2.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                    if (z3) {
                        gapComposer = gapComposer2;
                        gapComposer.startReplaceGroup(1590195670);
                        if ((i10 & 14) != 4) {
                        }
                        objRememberedValue = gapComposer.rememberedValue();
                        Object obj2 = Composer.Companion.Empty;
                        if (!z4) {
                            objRememberedValue = Stack.mutableStateOf$default(annotatedString);
                            gapComposer.updateRememberedValue(objRememberedValue);
                            mutableState = (MutableState) objRememberedValue;
                            AnnotatedString annotatedString22 = (AnnotatedString) mutableState.getValue();
                            zChanged = gapComposer.changed(mutableState);
                            objRememberedValue2 = gapComposer.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue2 = new TooltipKt$$ExternalSyntheticLambda5(mutableState, (byte) 3);
                                gapComposer.updateRememberedValue(objRememberedValue2);
                                int i202 = i10 << 6;
                                int i212 = i16;
                                map3 = map4;
                                m190LayoutWithLinksAndInlineContent11Od_4g(modifier, annotatedString22, function1, z3, map3, textStyle, i, z, i2, i212, resolver, (Function1) objRememberedValue2, gapComposer, ((i10 >> 3) & 910) | ((i10 >> 12) & 57344) | ((i10 << 9) & 458752) | (3670016 & i202) | (29360128 & i202) | (234881024 & i202) | (i202 & 1879048192), ((i10 >> 21) & 896) | ((i13 << 12) & 57344));
                                i16 = i212;
                                gapComposer.end(z2);
                                map2 = map3;
                                i12 = i16;
                            }
                        }
                    }
                }
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.text.BasicTextKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        int iUpdateChangedFlags = Stack.updateChangedFlags(i4 | 1);
                        int iUpdateChangedFlags2 = Stack.updateChangedFlags(i5);
                        AnnotatedString annotatedString3 = annotatedString;
                        Modifier modifier2 = modifier;
                        TextStyle textStyle3 = textStyle;
                        Function1 function13 = function1;
                        int i22 = i;
                        boolean z6 = z;
                        int i23 = i2;
                        boolean z7 = i12;
                        Map map5 = map2;
                        BasicTextKt.m186BasicTextCL7eQgs(annotatedString3, modifier2, textStyle3, function13, i22, z6, i23, z7 ? 1 : 0, map5, (Composer) obj3, iUpdateChangedFlags, iUpdateChangedFlags2, i6);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i7 |= 12582912;
        i8 = i3;
        i9 = i6 & 256;
        if (i9 == 0) {
        }
        int i152 = i7 | 805306368;
        if ((i6 & 1024) == 0) {
        }
        boolean z52 = false;
        if (gapComposer2.shouldExecute(i10 & 1, (i10 & 306783379) == 306783378 || (i11 & 3) != 2)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fe  */
    /* renamed from: BasicText-RWo7tUw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m187BasicTextRWo7tUw(final String str, final Modifier modifier, final TextStyle textStyle, int i, boolean z, final int i2, int i3, Composer composer, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        boolean z2;
        int i9;
        int i10;
        final int i11;
        final int i12;
        final boolean z3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        boolean z4;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1040751001);
        if ((i4 & 6) == 0) {
            i6 = (gapComposer.changed(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= gapComposer.changed(modifier) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= gapComposer.changed(textStyle) ? 256 : 128;
        }
        if ((i5 & 8) != 0) {
            i6 |= 3072;
        } else if ((i4 & 3072) == 0) {
            i6 |= gapComposer.changedInstance(null) ? 2048 : 1024;
        }
        int i13 = i5 & 16;
        if (i13 != 0) {
            i6 |= 24576;
        } else {
            if ((i4 & 24576) == 0) {
                i7 = i;
                i6 |= gapComposer.changed(i7) ? 16384 : 8192;
            }
            i8 = i5 & 32;
            if (i8 == 0) {
                i6 |= 196608;
            } else {
                if ((196608 & i4) == 0) {
                    z2 = z;
                    i6 |= gapComposer.changed(z2) ? 131072 : 65536;
                }
                if ((1572864 & i4) == 0) {
                    i6 |= gapComposer.changed(i2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                }
                i9 = i5 & 128;
                if (i9 == 0) {
                    if ((12582912 & i4) == 0) {
                        i6 |= gapComposer.changed(i3) ? 8388608 : 4194304;
                    }
                    i10 = 100663296 | i6;
                    if ((i5 & 512) == 0) {
                        i10 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        i10 |= (1073741824 & i4) == 0 ? gapComposer.changed((Object) null) : gapComposer.changedInstance(null) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                    }
                    if (gapComposer.shouldExecute(i10 & 1, (306783379 & i10) == 306783378)) {
                        gapComposer.skipToGroupEnd();
                        i11 = i3;
                        i12 = i7;
                        z3 = z2;
                    } else {
                        int i14 = i13 != 0 ? 1 : i7;
                        boolean z5 = i8 != 0 ? true : z2;
                        int i15 = i9 != 0 ? 1 : i3;
                        validateMinMaxLines(i15, i2);
                        if (gapComposer.consume(SelectionRegistrarKt.LocalSelectionRegistrar) != null) {
                            PathKt$$ExternalSyntheticBUOutline0.m();
                            return;
                        }
                        gapComposer.startReplaceGroup(357055103);
                        gapComposer.end(false);
                        FontFamily.Resolver resolver = (FontFamily.Resolver) gapComposer.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                        Executor executor = (Executor) gapComposer.consume(BasicText_androidKt.LocalBackgroundTextMeasurementExecutor);
                        if (executor == null || !BasicText_androidKt.shouldPrefetch(str.length())) {
                            z4 = true;
                            gapComposer.startReplaceGroup(-1248455541);
                            gapComposer.end(false);
                        } else {
                            gapComposer.startReplaceGroup(-1250263182);
                            try {
                                z4 = true;
                                boolean z6 = z5;
                                try {
                                    try {
                                        executor.execute(new MediaNotificationManager$$ExternalSyntheticLambda6((byte) 1, textStyle, (LayoutDirection) gapComposer.consume(CompositionLocalsKt.LocalLayoutDirection), str, (Density) gapComposer.consume(CompositionLocalsKt.LocalDensity), resolver, z6));
                                    } catch (RejectedExecutionException unused) {
                                    }
                                } catch (RejectedExecutionException unused2) {
                                    z5 = z6;
                                }
                            } catch (RejectedExecutionException unused3) {
                                z4 = true;
                            }
                            gapComposer.end(false);
                        }
                        gapComposer.startReplaceGroup(358076243);
                        gapComposer.end(false);
                        boolean z7 = z4;
                        Modifier modifierThen = modifier.then(new TextStringSimpleElement(str, textStyle, resolver, i14, z5, i2, i15));
                        EmptyMeasurePolicy emptyMeasurePolicy = EmptyMeasurePolicy.INSTANCE;
                        int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                        Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                        ComposeUiNode.Companion.getClass();
                        gapComposer.startReusableNode();
                        if (gapComposer.inserting) {
                            gapComposer.createNode(LayoutNode.Constructor);
                        } else {
                            gapComposer.useNode();
                        }
                        Stack.m390setimpl(gapComposer, emptyMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        Stack.m389reconcileimpl(gapComposer);
                        Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                        Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                        gapComposer.end(z7);
                        i12 = i14;
                        z3 = z5;
                        i11 = i15;
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.text.BasicTextKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iUpdateChangedFlags = Stack.updateChangedFlags(i4 | 1);
                                String str2 = str;
                                Modifier modifier2 = modifier;
                                TextStyle textStyle2 = textStyle;
                                byte b = i12;
                                boolean z8 = z3;
                                int i16 = i2;
                                boolean z9 = i11;
                                BasicTextKt.m187BasicTextRWo7tUw(str2, modifier2, textStyle2, b, z8, i16, z9 ? 1 : 0, (Composer) obj, iUpdateChangedFlags, i5);
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                    return;
                }
                i6 |= 12582912;
                i10 = 100663296 | i6;
                if ((i5 & 512) == 0) {
                }
                if (gapComposer.shouldExecute(i10 & 1, (306783379 & i10) == 306783378)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            z2 = z;
            if ((1572864 & i4) == 0) {
            }
            i9 = i5 & 128;
            if (i9 == 0) {
            }
            i10 = 100663296 | i6;
            if ((i5 & 512) == 0) {
            }
            if (gapComposer.shouldExecute(i10 & 1, (306783379 & i10) == 306783378)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        i7 = i;
        i8 = i5 & 32;
        if (i8 == 0) {
        }
        z2 = z;
        if ((1572864 & i4) == 0) {
        }
        i9 = i5 & 128;
        if (i9 == 0) {
        }
        i10 = 100663296 | i6;
        if ((i5 & 512) == 0) {
        }
        if (gapComposer.shouldExecute(i10 & 1, (306783379 & i10) == 306783378)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BasicTextField(final TextFieldValue textFieldValue, final Function1 function1, final Modifier modifier, boolean z, final TextStyle textStyle, final KeyboardOptions keyboardOptions, final KeyboardActions keyboardActions, final boolean z2, int i, int i2, VisualTransformation visualTransformation, Function1 function12, MutableInteractionSourceImpl mutableInteractionSourceImpl, final SolidColor solidColor, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i3, final int i4) {
        boolean z3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        GapComposer gapComposer;
        final VisualTransformation visualTransformation2;
        final Function1 function13;
        final MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        final int i18;
        final int i19;
        final boolean z4;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        int i20;
        Function1 function14;
        int i21;
        VisualTransformation visualTransformation3;
        MutableInteractionSourceImpl mutableInteractionSourceImpl3;
        int i22;
        boolean z5;
        int i23;
        boolean z6;
        Object objRememberedValue;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-971111025);
        int i24 = i3 | (gapComposer2.changed(textFieldValue) ? 4 : 2) | (gapComposer2.changedInstance(function1) ? 32 : 16) | (gapComposer2.changed(modifier) ? 256 : 128);
        int i25 = i4 & 8;
        if (i25 != 0) {
            i5 = i24 | 3072;
            z3 = z;
        } else {
            z3 = z;
            i5 = i24 | (gapComposer2.changed(z3) ? 2048 : 1024);
        }
        if ((i4 & 16) != 0) {
            i6 = i5 | 24576;
        } else {
            i6 = i5 | (gapComposer2.changed(false) ? 16384 : 8192);
        }
        int i26 = i6 | (gapComposer2.changed(textStyle) ? 131072 : 65536);
        if ((i3 & 1572864) == 0) {
            i26 |= gapComposer2.changed(keyboardOptions) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i27 = i26 | (gapComposer2.changed(keyboardActions) ? 8388608 : 4194304);
        if ((i3 & 100663296) == 0) {
            i27 |= gapComposer2.changed(z2) ? 67108864 : 33554432;
        }
        if ((i4 & 512) == 0) {
            i7 = i;
            if (gapComposer2.changed(i7)) {
                i8 = 536870912;
            }
            int i28 = i27 | i8;
            i9 = i4 & 1024;
            if (i9 == 0) {
                i11 = 196614;
                i10 = i2;
            } else {
                i10 = i2;
                i11 = 196608 | (gapComposer2.changed(i10) ? 4 : 2);
            }
            i12 = i4 & 2048;
            if (i12 == 0) {
                i13 = i11 | 48;
            } else {
                i13 = i11 | (gapComposer2.changed(visualTransformation) ? 32 : 16);
            }
            i14 = i28;
            int i29 = i13;
            int i30 = i29 | 384;
            i15 = i4 & 8192;
            if (i15 == 0) {
                i16 = i29 | 3456;
            } else {
                i16 = i30 | (gapComposer2.changed(mutableInteractionSourceImpl) ? 2048 : 1024);
            }
            i17 = i16 | (gapComposer2.changed(solidColor) ? 16384 : 8192);
            if (gapComposer2.shouldExecute(i14 & 1, (i14 & 306783379) == 306783378 || (i17 & 74899) != 74898)) {
                gapComposer = gapComposer2;
                gapComposer.skipToGroupEnd();
                visualTransformation2 = visualTransformation;
                function13 = function12;
                mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                i18 = i7;
                i19 = i10;
                z4 = z3;
            } else {
                gapComposer2.startDefaults();
                int i31 = i3 & 1;
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                if (i31 == 0 || gapComposer2.getDefaultsInvalid()) {
                    if (i25 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 512) != 0) {
                        i20 = z2 ? 1 : Integer.MAX_VALUE;
                        i14 &= -1879048193;
                    } else {
                        i20 = i7;
                    }
                    if (i9 != 0) {
                        i10 = 1;
                    }
                    VisualTransformation visualTransformation4 = i12 != 0 ? VisualTransformation.Companion.None : visualTransformation;
                    Object objRememberedValue2 = gapComposer2.rememberedValue();
                    if (objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = new OffsetKt$$ExternalSyntheticLambda0((byte) 23);
                        gapComposer2.updateRememberedValue(objRememberedValue2);
                    }
                    function14 = (Function1) objRememberedValue2;
                    i21 = i20;
                    visualTransformation3 = visualTransformation4;
                    mutableInteractionSourceImpl3 = i15 != 0 ? null : mutableInteractionSourceImpl;
                } else {
                    gapComposer2.skipToGroupEnd();
                    if ((i4 & 512) != 0) {
                        visualTransformation3 = visualTransformation;
                        function14 = function12;
                        i21 = i7;
                        i22 = i10;
                        z5 = z3;
                        i23 = i14 & (-1879048193);
                        mutableInteractionSourceImpl3 = mutableInteractionSourceImpl;
                        gapComposer2.endDefaults();
                        Function1 function15 = function14;
                        ImeOptions imeOptions$foundation = keyboardOptions.toImeOptions$foundation(z2);
                        boolean z7 = !z2;
                        int i32 = !z2 ? 1 : i22;
                        int i33 = !z2 ? 1 : i21;
                        z6 = ((i23 & 14) != 4) | ((i23 & 112) != 32);
                        objRememberedValue = gapComposer2.rememberedValue();
                        if (!z6 || objRememberedValue == neverEqualPolicy) {
                            objRememberedValue = new ZIndexNode$$ExternalSyntheticLambda0((Object) textFieldValue, (Object) function1, (byte) 1);
                            gapComposer2.updateRememberedValue(objRememberedValue);
                        }
                        int i34 = i17 << 9;
                        gapComposer = gapComposer2;
                        CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier, textStyle, visualTransformation3, function15, mutableInteractionSourceImpl3, solidColor, z7, i33, i32, imeOptions$foundation, keyboardActions, z5, false, composableLambdaImpl, gapComposer, (i23 & 910) | ((i23 >> 6) & 7168) | (i34 & 57344) | 196608 | (i34 & 3670016) | (i34 & 29360128), ((i23 >> 15) & 896) | (i23 & 7168) | (i23 & 57344) | 196608);
                        visualTransformation2 = visualTransformation3;
                        function13 = function15;
                        z4 = z5;
                        i18 = i21;
                        i19 = i22;
                        mutableInteractionSourceImpl2 = mutableInteractionSourceImpl3;
                    } else {
                        visualTransformation3 = visualTransformation;
                        function14 = function12;
                        mutableInteractionSourceImpl3 = mutableInteractionSourceImpl;
                        i21 = i7;
                    }
                }
                i22 = i10;
                z5 = z3;
                i23 = i14;
                gapComposer2.endDefaults();
                Function1 function152 = function14;
                ImeOptions imeOptions$foundation2 = keyboardOptions.toImeOptions$foundation(z2);
                boolean z72 = !z2;
                if (!z2) {
                }
                if (!z2) {
                }
                z6 = ((i23 & 14) != 4) | ((i23 & 112) != 32);
                objRememberedValue = gapComposer2.rememberedValue();
                if (!z6) {
                    objRememberedValue = new ZIndexNode$$ExternalSyntheticLambda0((Object) textFieldValue, (Object) function1, (byte) 1);
                    gapComposer2.updateRememberedValue(objRememberedValue);
                    int i342 = i17 << 9;
                    gapComposer = gapComposer2;
                    CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier, textStyle, visualTransformation3, function152, mutableInteractionSourceImpl3, solidColor, z72, i33, i32, imeOptions$foundation2, keyboardActions, z5, false, composableLambdaImpl, gapComposer, (i23 & 910) | ((i23 >> 6) & 7168) | (i342 & 57344) | 196608 | (i342 & 3670016) | (i342 & 29360128), ((i23 >> 15) & 896) | (i23 & 7168) | (i23 & 57344) | 196608);
                    visualTransformation2 = visualTransformation3;
                    function13 = function152;
                    z4 = z5;
                    i18 = i21;
                    i19 = i22;
                    mutableInteractionSourceImpl2 = mutableInteractionSourceImpl3;
                }
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iUpdateChangedFlags = Stack.updateChangedFlags(i3 | 1);
                        TextFieldValue textFieldValue2 = textFieldValue;
                        Function1 function16 = function1;
                        Modifier modifier2 = modifier;
                        boolean z8 = z4;
                        TextStyle textStyle2 = textStyle;
                        KeyboardOptions keyboardOptions2 = keyboardOptions;
                        KeyboardActions keyboardActions2 = keyboardActions;
                        boolean z9 = z2;
                        int i35 = i18;
                        boolean z10 = i19;
                        VisualTransformation visualTransformation5 = visualTransformation2;
                        Function1 function17 = function13;
                        MutableInteractionSourceImpl mutableInteractionSourceImpl4 = mutableInteractionSourceImpl2;
                        SolidColor solidColor2 = solidColor;
                        ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                        short s = i4;
                        BasicTextKt.BasicTextField(textFieldValue2, function16, modifier2, z8, textStyle2, keyboardOptions2, keyboardActions2, z9, i35, z10 ? 1 : 0, visualTransformation5, function17, mutableInteractionSourceImpl4, solidColor2, composableLambdaImpl2, (Composer) obj, iUpdateChangedFlags, s);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i7 = i;
        i8 = WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        int i282 = i27 | i8;
        i9 = i4 & 1024;
        if (i9 == 0) {
        }
        i12 = i4 & 2048;
        if (i12 == 0) {
        }
        i14 = i282;
        int i292 = i13;
        int i302 = i292 | 384;
        i15 = i4 & 8192;
        if (i15 == 0) {
        }
        i17 = i16 | (gapComposer2.changed(solidColor) ? 16384 : 8192);
        if (gapComposer2.shouldExecute(i14 & 1, (i14 & 306783379) == 306783378 || (i17 & 74899) != 74898)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: ClickableText-4YKlhWE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m188ClickableText4YKlhWE(final AnnotatedString annotatedString, Modifier modifier, final TextStyle textStyle, boolean z, int i, int i2, Function1 function1, final Function1 function12, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        final int i7;
        int i8;
        int i9;
        Function1 function13;
        int i10;
        int i11;
        GapComposer gapComposer;
        final Modifier modifier2;
        final boolean z2;
        final int i12;
        final Function1 function14;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Function1 function15;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-246609449);
        int i13 = (gapComposer2.changed(annotatedString) ? 4 : 2) | i3 | 48 | (gapComposer2.changed(textStyle) ? 256 : 128);
        int i14 = i13 | 3072;
        int i15 = i4 & 16;
        if (i15 == 0) {
            if ((i3 & 24576) == 0) {
                i5 = i;
                i14 |= gapComposer2.changed(i5) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 == 0) {
                i8 = i14 | 196608;
                i7 = i2;
            } else {
                i7 = i2;
                i8 = i14 | (gapComposer2.changed(i7) ? 131072 : 65536);
            }
            i9 = i4 & 64;
            if (i9 == 0) {
                i10 = i8 | 1572864;
                function13 = function1;
            } else {
                function13 = function1;
                i10 = i8 | (gapComposer2.changedInstance(function13) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
            }
            i11 = i10 | (!gapComposer2.changedInstance(function12) ? 8388608 : 4194304);
            if (gapComposer2.shouldExecute(i11 & 1, (4793491 & i11) == 4793490)) {
                gapComposer = gapComposer2;
                gapComposer.skipToGroupEnd();
                modifier2 = modifier;
                z2 = z;
                i12 = i5;
                function14 = function13;
            } else {
                int i16 = i15 != 0 ? 1 : i5;
                int i17 = i6 != 0 ? Integer.MAX_VALUE : i7;
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                if (i9 != 0) {
                    Object objRememberedValue = gapComposer2.rememberedValue();
                    if (objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = new OffsetKt$$ExternalSyntheticLambda0((byte) 25);
                        gapComposer2.updateRememberedValue(objRememberedValue);
                    }
                    function15 = (Function1) objRememberedValue;
                } else {
                    function15 = function13;
                }
                Object objRememberedValue2 = gapComposer2.rememberedValue();
                if (objRememberedValue2 == neverEqualPolicy) {
                    objRememberedValue2 = Stack.mutableStateOf$default(null);
                    gapComposer2.updateRememberedValue(objRememberedValue2);
                }
                MutableState mutableState = (MutableState) objRememberedValue2;
                boolean z3 = (29360128 & i11) == 8388608;
                Object objRememberedValue3 = gapComposer2.rememberedValue();
                if (z3 || objRememberedValue3 == neverEqualPolicy) {
                    objRememberedValue3 = new BottomSheetKt$BottomSheet$3$1(mutableState, function12, b);
                    gapComposer2.updateRememberedValue(objRememberedValue3);
                }
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, function12, (PointerInputEventHandler) objRememberedValue3);
                b = (i11 & 3670016) != 1048576 ? (byte) 0 : (byte) 1;
                Object objRememberedValue4 = gapComposer2.rememberedValue();
                if (b != 0 || objRememberedValue4 == neverEqualPolicy) {
                    objRememberedValue4 = new ClickableTextKt$$ExternalSyntheticLambda1(mutableState, function15, (byte) 0);
                    gapComposer2.updateRememberedValue(objRememberedValue4);
                }
                gapComposer = gapComposer2;
                m186BasicTextCL7eQgs(annotatedString, modifierPointerInput, textStyle, (Function1) objRememberedValue4, i16, true, i17, 0, null, gapComposer, (58254 & i11) | 196608 | ((i11 << 3) & 3670016), 0, 1920);
                function14 = function15;
                modifier2 = companion;
                i12 = i16;
                z2 = true;
                i7 = i17;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.text.ClickableTextKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        BasicTextKt.m188ClickableText4YKlhWE(annotatedString, modifier2, textStyle, z2, i12, i7, function14, function12, (Composer) obj, Stack.updateChangedFlags(i3 | 1), i4);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i14 = i13 | 27648;
        i5 = i;
        i6 = i4 & 32;
        if (i6 == 0) {
        }
        i9 = i4 & 64;
        if (i9 == 0) {
        }
        i11 = i10 | (!gapComposer2.changedInstance(function12) ? 8388608 : 4194304);
        if (gapComposer2.shouldExecute(i11 & 1, (4793491 & i11) == 4793490)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static final void CommonContextMenuArea(TextFieldSelectionManager textFieldSelectionManager, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        int i2;
        Modifier modifierTextContextMenuToolbarHandler;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1533506138);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (gapComposer.changedInstance(textFieldSelectionManager) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        byte b2 = 1;
        byte b3 = 0;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            gapComposer.startReplaceGroup(-885604480);
            if (textFieldSelectionManager.getEnabled()) {
                Continuation continuation = null;
                modifierTextContextMenuToolbarHandler = TextContextMenuModifierKt.textContextMenuToolbarHandler(TextContextMenuModifierKt.showTextContextMenuOnSecondaryClick(new TextFieldSelectionManager$paste$1(textFieldSelectionManager, continuation, b2)), textFieldSelectionManager.toolbarRequester, new SyncUtils$executeSyncPlaylist$2.AnonymousClass1(textFieldSelectionManager, continuation, b2), new TextFieldSelectionManager$contextMenuAreaModifier$3(textFieldSelectionManager, continuation, b3), new CoreTextFieldKt$$ExternalSyntheticLambda7(textFieldSelectionManager, b));
            } else {
                modifierTextContextMenuToolbarHandler = Modifier.Companion.$$INSTANCE;
            }
            AndroidTextContextMenuToolbarProvider_androidKt.ProvideDefaultPlatformTextContextMenuProviders(modifierTextContextMenuToolbarHandler, composableLambdaImpl, gapComposer, i2 & 112);
            gapComposer.end(false);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ContextMenu_androidKt$$ExternalSyntheticLambda0(textFieldSelectionManager, composableLambdaImpl, i, b2);
        }
    }

    public static final void ContextMenuArea(TextFieldSelectionManager textFieldSelectionManager, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        int i2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(2080741862);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changedInstance(textFieldSelectionManager) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        byte b = 0;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            CommonContextMenuArea(textFieldSelectionManager, composableLambdaImpl, gapComposer, i2 & 126);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ContextMenu_androidKt$$ExternalSyntheticLambda0(textFieldSelectionManager, composableLambdaImpl, i, b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:218:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x045a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05ec A[PHI: r15 r19 r22
      0x05ec: PHI (r15v22 androidx.compose.ui.text.input.ImeOptions) = (r15v11 androidx.compose.ui.text.input.ImeOptions), (r15v23 androidx.compose.ui.text.input.ImeOptions) binds: [B:281:0x05ea, B:278:0x05db] A[DONT_GENERATE, DONT_INLINE]
      0x05ec: PHI (r19v12 boolean) = (r19v4 boolean), (r19v14 boolean) binds: [B:281:0x05ea, B:278:0x05db] A[DONT_GENERATE, DONT_INLINE]
      0x05ec: PHI (r22v9 androidx.compose.ui.text.input.TextInputService) = (r22v2 androidx.compose.ui.text.input.TextInputService), (r22v10 androidx.compose.ui.text.input.TextInputService) binds: [B:281:0x05ea, B:278:0x05db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x060b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x06a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x07d8  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x07db  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0819  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0835 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0856  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0859  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0974  */
    /* JADX WARN: Type inference failed for: r2v62, types: [androidx.compose.ui.Modifier] */
    /* JADX WARN: Type inference failed for: r3v34, types: [androidx.compose.ui.Modifier] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CoreTextField(final TextFieldValue textFieldValue, final Function1 function1, final Modifier modifier, final TextStyle textStyle, final VisualTransformation visualTransformation, final Function1 function12, final MutableInteractionSourceImpl mutableInteractionSourceImpl, final SolidColor solidColor, final boolean z, final int i, final int i2, final ImeOptions imeOptions, final KeyboardActions keyboardActions, final boolean z2, final boolean z3, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        GapComposer gapComposer;
        AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter;
        Orientation orientation;
        int i7;
        int i8;
        TextFieldScrollerPosition textFieldScrollerPosition;
        Object obj;
        int i9;
        TransformedText transformedText;
        OffsetMapping offsetMapping;
        FontFamily.Resolver resolver;
        FocusOwner focusOwner;
        WindowInfo windowInfo;
        boolean z4;
        Object legacyTextFieldState;
        AnnotatedString annotatedString;
        GapComposer gapComposer2;
        Density density;
        TextStyle textStyle2;
        boolean z5;
        boolean z6;
        FocusOwner focusOwner2;
        TextFieldValue textFieldValueM762copy3r_uNRQ$default;
        Object objRememberedValue;
        Object obj2;
        UndoManager undoManager;
        Object objRememberedValue2;
        Object objRememberedValue3;
        Object objRememberedValue4;
        FocusRequester focusRequester;
        PlatformSelectionBehaviors platformSelectionBehaviors;
        boolean z7;
        int i10;
        ImeOptions imeOptions2;
        boolean z8;
        TextInputService textInputService;
        boolean zChangedInstance;
        Object obj3;
        Object obj4;
        int i11;
        FocusOwner focusOwner3;
        UndoManager undoManager2;
        FocusRequester focusRequester2;
        OffsetMapping offsetMapping2;
        BringIntoViewRequesterImpl bringIntoViewRequesterImpl;
        CoroutineScope coroutineScope;
        TextFieldValue textFieldValue2;
        TextFieldSelectionManager textFieldSelectionManager;
        boolean z9;
        LegacyTextFieldState legacyTextFieldState2;
        TextInputService textInputService2;
        ImeOptions imeOptions3;
        TextInputService textInputService3;
        boolean z10;
        boolean z11;
        Object realImageLoader$execute$result$1;
        final LegacyTextFieldState legacyTextFieldState3;
        TextFieldSelectionManager textFieldSelectionManager2;
        FocusRequester focusRequester3;
        Modifier modifier2;
        Modifier.Companion companionThen;
        int i12;
        MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        MutableState mutableState;
        final TextFieldSelectionManager textFieldSelectionManager3;
        final OffsetMapping offsetMapping3;
        WindowInfo windowInfo2;
        boolean zChanged;
        Object objRememberedValue5;
        final WindowInfo windowInfo3;
        TextInputService textInputService4;
        final LegacyTextFieldState legacyTextFieldState4;
        Modifier.Companion companionThen2;
        boolean zChangedInstance2;
        Object objRememberedValue6;
        boolean zChangedInstance3;
        Object objRememberedValue7;
        ImeOptions imeOptions4;
        boolean z12;
        AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter2;
        boolean zChanged2;
        Object objRememberedValue8;
        Object solidColor2;
        long j;
        boolean zChangedInstance4;
        Object objRememberedValue9;
        byte b;
        final boolean z13;
        GapComposer gapComposer3 = (GapComposer) composer;
        gapComposer3.startRestartGroup(31062401);
        if ((i3 & 6) == 0) {
            i5 = i3 | (gapComposer3.changed(textFieldValue) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= gapComposer3.changedInstance(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= gapComposer3.changed(modifier) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= gapComposer3.changed(textStyle) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= gapComposer3.changed(visualTransformation) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= gapComposer3.changedInstance(function12) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= gapComposer3.changed(mutableInteractionSourceImpl) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= gapComposer3.changed(solidColor) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= gapComposer3.changed(z) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= gapComposer3.changed(i) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        }
        if ((i4 & 6) == 0) {
            i6 = i4 | (gapComposer3.changed(i2) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= gapComposer3.changed(imeOptions) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= gapComposer3.changed(keyboardActions) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= gapComposer3.changed(z2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= gapComposer3.changed(z3) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i6 |= gapComposer3.changedInstance(composableLambdaImpl) ? 131072 : 65536;
        }
        int i13 = i6 | 1572864;
        if (gapComposer3.shouldExecute(i5 & 1, ((i5 & 306783379) == 306783378 && (599187 & i13) == 599186) ? false : true)) {
            gapComposer3.startDefaults();
            if ((i3 & 1) != 0 && !gapComposer3.getDefaultsInvalid()) {
                gapComposer3.skipToGroupEnd();
            }
            gapComposer3.endDefaults();
            Object objRememberedValue10 = gapComposer3.rememberedValue();
            Object obj5 = Composer.Companion.Empty;
            if (objRememberedValue10 == obj5) {
                objRememberedValue10 = new FocusRequester();
                gapComposer3.updateRememberedValue(objRememberedValue10);
            }
            FocusRequester focusRequester4 = (FocusRequester) objRememberedValue10;
            Object objRememberedValue11 = gapComposer3.rememberedValue();
            if (objRememberedValue11 == obj5) {
                LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 legacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 = LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory;
                objRememberedValue11 = new AndroidLegacyPlatformTextInputServiceAdapter();
                gapComposer3.updateRememberedValue(objRememberedValue11);
            }
            AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter3 = (AndroidLegacyPlatformTextInputServiceAdapter) objRememberedValue11;
            Object objRememberedValue12 = gapComposer3.rememberedValue();
            if (objRememberedValue12 == obj5) {
                objRememberedValue12 = new TextInputService(androidLegacyPlatformTextInputServiceAdapter3);
                gapComposer3.updateRememberedValue(objRememberedValue12);
            }
            TextInputService textInputService5 = (TextInputService) objRememberedValue12;
            Density density2 = (Density) gapComposer3.consume(CompositionLocalsKt.LocalDensity);
            FontFamily.Resolver resolver2 = (FontFamily.Resolver) gapComposer3.consume(CompositionLocalsKt.LocalFontFamilyResolver);
            long j2 = ((TextSelectionColors) gapComposer3.consume(TextSelectionColorsKt.LocalTextSelectionColors)).backgroundColor;
            FocusOwner focusOwner4 = (FocusOwner) gapComposer3.consume(CompositionLocalsKt.LocalFocusManager);
            WindowInfo windowInfo4 = (WindowInfo) gapComposer3.consume(CompositionLocalsKt.LocalWindowInfo);
            SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) gapComposer3.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
            boolean z14 = i == 1 && !z && imeOptions.singleLine;
            Orientation orientation2 = Orientation.Vertical;
            Orientation orientation3 = z14 ? Orientation.Horizontal : orientation2;
            gapComposer3.startReplaceGroup(-213744626);
            Object[] objArr = {orientation3};
            CallbackWrapper callbackWrapper = TextFieldScrollerPosition.Saver;
            boolean zChanged3 = gapComposer3.changed(orientation3.ordinal());
            Object objRememberedValue13 = gapComposer3.rememberedValue();
            if (zChanged3 || objRememberedValue13 == obj5) {
                androidLegacyPlatformTextInputServiceAdapter = androidLegacyPlatformTextInputServiceAdapter3;
                orientation = orientation3;
                objRememberedValue13 = new SliderState$$ExternalSyntheticLambda0((byte) 14, orientation);
                gapComposer3.updateRememberedValue(objRememberedValue13);
            } else {
                androidLegacyPlatformTextInputServiceAdapter = androidLegacyPlatformTextInputServiceAdapter3;
                orientation = orientation3;
            }
            TextFieldScrollerPosition textFieldScrollerPosition2 = (TextFieldScrollerPosition) SaverKt.m393rememberSaveable(objArr, (Saver) callbackWrapper, (Function0) objRememberedValue13, (Composer) gapComposer3, 0);
            gapComposer3.end(false);
            if (((Orientation) textFieldScrollerPosition2.orientation$delegate.getValue()) != orientation) {
                throw new IllegalArgumentException("Mismatching scroller orientation; ".concat(orientation == orientation2 ? "only single-line, non-wrap text fields can scroll horizontally" : "single-line, non-wrap text fields can only scroll horizontally"));
            }
            int i14 = i5 & 14;
            boolean z15 = ((i5 & 57344) == 16384) | (i14 == 4);
            Object objRememberedValue14 = gapComposer3.rememberedValue();
            if (z15 || objRememberedValue14 == obj5) {
                TransformedText transformedTextFilterWithValidation = ValidatingOffsetMappingKt.filterWithValidation(visualTransformation, textFieldValue.annotatedString);
                OffsetMapping offsetMapping4 = transformedTextFilterWithValidation.offsetMapping;
                TextRange textRange = textFieldValue.composition;
                if (textRange != null) {
                    i7 = i14;
                    i8 = 57344;
                    long j3 = textRange.packedValue;
                    int i15 = TextRange.$r8$clinit;
                    int iOriginalToTransformed = offsetMapping4.originalToTransformed((int) (j3 >> 32));
                    int iOriginalToTransformed2 = offsetMapping4.originalToTransformed((int) (j3 & 4294967295L));
                    int iMin = Math.min(iOriginalToTransformed, iOriginalToTransformed2);
                    int iMax = Math.max(iOriginalToTransformed, iOriginalToTransformed2);
                    AnnotatedString.Builder builder = new AnnotatedString.Builder(transformedTextFilterWithValidation.text);
                    builder.annotations.add(new AnnotatedString.Builder.MutableRange(new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.Underline, (Shadow) null, 61439), iMin, iMax, null, 8));
                    objRememberedValue14 = new TransformedText(builder.toAnnotatedString(), offsetMapping4);
                } else {
                    i7 = i14;
                    i8 = 57344;
                    objRememberedValue14 = transformedTextFilterWithValidation;
                }
                gapComposer3.updateRememberedValue(objRememberedValue14);
            } else {
                i7 = i14;
                i8 = 57344;
            }
            TransformedText transformedText2 = (TransformedText) objRememberedValue14;
            AnnotatedString annotatedString2 = transformedText2.text;
            OffsetMapping offsetMapping5 = transformedText2.offsetMapping;
            RecomposeScopeImpl currentRecomposeScope$runtime = gapComposer3.getCurrentRecomposeScope$runtime();
            if (currentRecomposeScope$runtime == null) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("no recompose scope found");
                return;
            }
            currentRecomposeScope$runtime.setUsed();
            boolean zChanged4 = gapComposer3.changed(softwareKeyboardController);
            Object objRememberedValue15 = gapComposer3.rememberedValue();
            EmptyList emptyList = EmptyList.INSTANCE;
            if (zChanged4 || objRememberedValue15 == obj5) {
                textFieldScrollerPosition = textFieldScrollerPosition2;
                obj = obj5;
                i9 = i13;
                transformedText = transformedText2;
                offsetMapping = offsetMapping5;
                resolver = resolver2;
                focusOwner = focusOwner4;
                windowInfo = windowInfo4;
                z4 = z;
                annotatedString = annotatedString2;
                gapComposer2 = gapComposer3;
                density = density2;
                textStyle2 = textStyle;
                legacyTextFieldState = new LegacyTextFieldState(new TextDelegate(annotatedString, textStyle2, resolver, density, emptyList, z4), currentRecomposeScope$runtime, softwareKeyboardController);
                gapComposer2.updateRememberedValue(legacyTextFieldState);
            } else {
                z4 = z;
                obj = obj5;
                textFieldScrollerPosition = textFieldScrollerPosition2;
                i9 = i13;
                transformedText = transformedText2;
                offsetMapping = offsetMapping5;
                resolver = resolver2;
                focusOwner = focusOwner4;
                windowInfo = windowInfo4;
                legacyTextFieldState = objRememberedValue15;
                annotatedString = annotatedString2;
                gapComposer2 = gapComposer3;
                density = density2;
                textStyle2 = textStyle;
            }
            final LegacyTextFieldState legacyTextFieldState5 = (LegacyTextFieldState) legacyTextFieldState;
            AnnotatedString annotatedString3 = textFieldValue.annotatedString;
            long j4 = textFieldValue.selection;
            legacyTextFieldState5.onValueChangeOriginal = function1;
            legacyTextFieldState5.selectionBackgroundColor = j2;
            KeyboardActionRunner keyboardActionRunner = legacyTextFieldState5.keyboardActionRunner;
            keyboardActionRunner.keyboardActions = keyboardActions;
            keyboardActionRunner.focusManager = focusOwner;
            legacyTextFieldState5.untransformedText = annotatedString3;
            TextDelegate textDelegate = legacyTextFieldState5.textDelegate;
            TextDelegate textDelegate2 = (Intrinsics.areEqual((AnnotatedString) textDelegate.text, annotatedString) && Intrinsics.areEqual((TextStyle) textDelegate.style, textStyle2) && textDelegate.softWrap == z4 && Intrinsics.areEqual((Density) textDelegate.density, density) && Intrinsics.areEqual((List) textDelegate.placeholders, emptyList) && ((FontFamily.Resolver) textDelegate.fontFamilyResolver) == resolver) ? textDelegate : new TextDelegate(annotatedString, textStyle2, resolver, density, emptyList, z4);
            final Density density3 = density;
            if (legacyTextFieldState5.textDelegate != textDelegate2) {
                legacyTextFieldState5.isLayoutResultStale = true;
            }
            legacyTextFieldState5.textDelegate = textDelegate2;
            CallbackWrapper callbackWrapper2 = legacyTextFieldState5.processor;
            TextInputSession textInputSession = legacyTextFieldState5.inputSession;
            callbackWrapper2.getClass();
            TextRange textRange2 = textFieldValue.composition;
            boolean zAreEqual = Intrinsics.areEqual(textRange2, ((LongArrayQueue) callbackWrapper2.mExecutor).m836getCompositionMzsxiRA$ui_text());
            String str = ((TextFieldValue) callbackWrapper2.mCallback).annotatedString.text;
            AnnotatedString annotatedString4 = textFieldValue.annotatedString;
            if (!Intrinsics.areEqual(str, annotatedString4.text)) {
                callbackWrapper2.mExecutor = new LongArrayQueue(annotatedString4, j4);
                z5 = true;
            } else if (TextRange.m740equalsimpl0(((TextFieldValue) callbackWrapper2.mCallback).selection, j4)) {
                z5 = false;
            } else {
                ((LongArrayQueue) callbackWrapper2.mExecutor).setSelection$ui_text(TextRange.m744getMinimpl(j4), TextRange.m743getMaximpl(j4));
                z5 = false;
                z6 = true;
                if (textRange2 != null) {
                    LongArrayQueue longArrayQueue = (LongArrayQueue) callbackWrapper2.mExecutor;
                    longArrayQueue.size = -1;
                    longArrayQueue.wrapAroundMask = -1;
                } else {
                    long j5 = textRange2.packedValue;
                    if (!TextRange.m741getCollapsedimpl(j5)) {
                        focusOwner2 = focusOwner;
                        ((LongArrayQueue) callbackWrapper2.mExecutor).setComposition$ui_text(TextRange.m744getMinimpl(j5), TextRange.m743getMaximpl(j5));
                    }
                    if (z5 || !(z6 || zAreEqual)) {
                        LongArrayQueue longArrayQueue2 = (LongArrayQueue) callbackWrapper2.mExecutor;
                        longArrayQueue2.size = -1;
                        longArrayQueue2.wrapAroundMask = -1;
                        textFieldValueM762copy3r_uNRQ$default = TextFieldValue.m762copy3r_uNRQ$default(textFieldValue, null, 0L, 3);
                    } else {
                        textFieldValueM762copy3r_uNRQ$default = textFieldValue;
                    }
                    TextFieldValue textFieldValue3 = (TextFieldValue) callbackWrapper2.mCallback;
                    callbackWrapper2.mCallback = textFieldValueM762copy3r_uNRQ$default;
                    if (textInputSession != null) {
                        textInputSession.updateState(textFieldValue3, textFieldValueM762copy3r_uNRQ$default);
                    }
                    objRememberedValue = gapComposer2.rememberedValue();
                    obj2 = obj;
                    if (objRememberedValue == obj2) {
                        objRememberedValue = new UndoManager();
                        gapComposer2.updateRememberedValue(objRememberedValue);
                    }
                    undoManager = (UndoManager) objRememberedValue;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (undoManager.forceNextSnapshot) {
                        undoManager.lastSnapshot = Long.valueOf(jCurrentTimeMillis);
                        undoManager.makeSnapshot(textFieldValue);
                        objRememberedValue2 = gapComposer2.rememberedValue();
                        if (objRememberedValue2 == obj2) {
                            objRememberedValue2 = Stack.createCompositionCoroutineScope(gapComposer2);
                            gapComposer2.updateRememberedValue(objRememberedValue2);
                        }
                        final CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue2;
                        objRememberedValue3 = gapComposer2.rememberedValue();
                        if (objRememberedValue3 == obj2) {
                            objRememberedValue3 = new BringIntoViewRequesterImpl();
                            gapComposer2.updateRememberedValue(objRememberedValue3);
                        }
                        final BringIntoViewRequesterImpl bringIntoViewRequesterImpl2 = (BringIntoViewRequesterImpl) objRememberedValue3;
                        objRememberedValue4 = gapComposer2.rememberedValue();
                        if (objRememberedValue4 == obj2) {
                            objRememberedValue4 = new TextFieldSelectionManager(undoManager);
                            gapComposer2.updateRememberedValue(objRememberedValue4);
                        }
                        final TextFieldSelectionManager textFieldSelectionManager4 = (TextFieldSelectionManager) objRememberedValue4;
                        final OffsetMapping offsetMapping6 = offsetMapping;
                        textFieldSelectionManager4.offsetMapping = offsetMapping6;
                        textFieldSelectionManager4.visualTransformation = visualTransformation;
                        textFieldSelectionManager4.onValueChange = legacyTextFieldState5.onValueChange;
                        textFieldSelectionManager4.state = legacyTextFieldState5;
                        textFieldSelectionManager4.valueState.setValue(textFieldValue);
                        textFieldSelectionManager4.latestSelection = new TextRange(j4);
                        textFieldSelectionManager4.clipboard = (Clipboard) gapComposer2.consume(CompositionLocalsKt.LocalClipboard);
                        textFieldSelectionManager4.coroutineScope = coroutineScope2;
                        textFieldSelectionManager4.hapticFeedBack = (HapticFeedback) gapComposer2.consume(CompositionLocalsKt.LocalHapticFeedback);
                        textFieldSelectionManager4.focusRequester = focusRequester4;
                        final boolean z16 = !z3;
                        textFieldSelectionManager4.editable$delegate.setValue(Boolean.valueOf(z16));
                        textFieldSelectionManager4.enabled$delegate.setValue(Boolean.valueOf(z2));
                        gapComposer2.startReplaceGroup(1966756105);
                        LocaleList localeList = textStyle.spanStyle.localeList;
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal = PlatformSelectionBehaviors_androidKt.LocalTextClassifierCoroutineContext;
                        gapComposer2.startReplaceGroup(430530635);
                        if (Build.VERSION.SDK_INT >= 28) {
                            z7 = false;
                            gapComposer2.end(false);
                            focusRequester = focusRequester4;
                            platformSelectionBehaviors = null;
                        } else {
                            Context context = (Context) gapComposer2.consume(AndroidCompositionLocals_androidKt.LocalContext);
                            CoroutineContext coroutineContext = (CoroutineContext) gapComposer2.consume(PlatformSelectionBehaviors_androidKt.LocalTextClassifierCoroutineContext);
                            boolean zChanged5 = gapComposer2.changed(coroutineContext) | gapComposer2.changed(context) | gapComposer2.changed(localeList);
                            focusRequester = focusRequester4;
                            Object objRememberedValue16 = gapComposer2.rememberedValue();
                            if (zChanged5 || objRememberedValue16 == obj2) {
                                PlatformSelectionBehaviors_androidKt.PlatformSelectionBehaviorsFactory.getClass();
                                objRememberedValue16 = new PlatformSelectionBehaviorsImpl(coroutineContext, context, SelectedTextType.EditableText, localeList);
                                gapComposer2.updateRememberedValue(objRememberedValue16);
                            }
                            platformSelectionBehaviors = (PlatformSelectionBehaviors) objRememberedValue16;
                            z7 = false;
                            gapComposer2.end(false);
                        }
                        textFieldSelectionManager4.platformSelectionBehaviors = platformSelectionBehaviors;
                        gapComposer2.end(z7);
                        legacyTextFieldState5.getHasFocus();
                        int i16 = i9;
                        int i17 = i16 & 7168;
                        int i18 = i7;
                        boolean zChangedInstance5 = gapComposer2.changedInstance(legacyTextFieldState5) | (i17 != 2048) | ((i16 & i8) != 16384) | gapComposer2.changedInstance(textInputService5) | (i18 != 4);
                        i10 = (i16 & 112) ^ 48;
                        if (i10 <= 32) {
                            imeOptions2 = imeOptions;
                            if (gapComposer2.changed(imeOptions2)) {
                                z8 = zChangedInstance5;
                                textInputService = textInputService5;
                            }
                            zChangedInstance = z8 | z | gapComposer2.changedInstance(offsetMapping6) | gapComposer2.changedInstance(coroutineScope2) | gapComposer2.changedInstance(bringIntoViewRequesterImpl2) | gapComposer2.changedInstance(textFieldSelectionManager4);
                            Object objRememberedValue17 = gapComposer2.rememberedValue();
                            if (zChangedInstance || objRememberedValue17 == obj2) {
                                obj4 = obj2;
                                i11 = i18;
                                focusOwner3 = focusOwner2;
                                undoManager2 = undoManager;
                                final ImeOptions imeOptions5 = imeOptions2;
                                final TextInputService textInputService6 = textInputService;
                                focusRequester2 = focusRequester;
                                obj3 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj6) {
                                        TextLayoutResultProxy layoutResult;
                                        FocusStateImpl focusStateImpl = (FocusStateImpl) obj6;
                                        LegacyTextFieldState legacyTextFieldState6 = legacyTextFieldState5;
                                        boolean hasFocus = legacyTextFieldState6.getHasFocus();
                                        boolean zIsFocused = focusStateImpl.isFocused();
                                        Unit unit = Unit.INSTANCE;
                                        if (hasFocus != zIsFocused) {
                                            legacyTextFieldState6.hasFocus$delegate.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                                            boolean hasFocus2 = legacyTextFieldState6.getHasFocus();
                                            TextFieldValue textFieldValue4 = textFieldValue;
                                            OffsetMapping offsetMapping7 = offsetMapping6;
                                            if (hasFocus2 && z2 && !z3) {
                                                BasicTextKt.startInputSession(textInputService6, legacyTextFieldState6, textFieldValue4, imeOptions5, offsetMapping7);
                                            } else {
                                                BasicTextKt.endInputSession(legacyTextFieldState6);
                                            }
                                            if (focusStateImpl.isFocused() && (layoutResult = legacyTextFieldState6.getLayoutResult()) != null) {
                                                AwaitKt.launch$default(coroutineScope2, null, null, new RealImageLoader$execute$result$1((Object) bringIntoViewRequesterImpl2, (Object) textFieldValue4, (Object) legacyTextFieldState6, (Object) layoutResult, (Object) offsetMapping7, (Continuation) null, (byte) 4), 3);
                                            }
                                            if (!focusStateImpl.isFocused()) {
                                                textFieldSelectionManager4.m231deselect_kEHs6E$foundation(null);
                                            }
                                        }
                                        return unit;
                                    }
                                };
                                offsetMapping2 = offsetMapping6;
                                bringIntoViewRequesterImpl = bringIntoViewRequesterImpl2;
                                coroutineScope = coroutineScope2;
                                textFieldValue2 = textFieldValue;
                                textFieldSelectionManager = textFieldSelectionManager4;
                                z9 = z2;
                                legacyTextFieldState2 = legacyTextFieldState5;
                                textInputService2 = textInputService6;
                                imeOptions3 = imeOptions5;
                                gapComposer2.updateRememberedValue(obj3);
                            } else {
                                obj3 = objRememberedValue17;
                                obj4 = obj2;
                                i11 = i18;
                                textFieldSelectionManager = textFieldSelectionManager4;
                                bringIntoViewRequesterImpl = bringIntoViewRequesterImpl2;
                                legacyTextFieldState2 = legacyTextFieldState5;
                                textInputService2 = textInputService;
                                focusOwner3 = focusOwner2;
                                z9 = z2;
                                undoManager2 = undoManager;
                                offsetMapping2 = offsetMapping6;
                                coroutineScope = coroutineScope2;
                                imeOptions3 = imeOptions2;
                                focusRequester2 = focusRequester;
                                textFieldValue2 = textFieldValue;
                            }
                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                            Modifier modifierFocusable = ImageKt.focusable(FocusTraversalKt.onFocusChanged(FocusTraversalKt.focusRequester(companion, focusRequester2), (Function1) obj3), z9, mutableInteractionSourceImpl);
                            MutableState mutableStateRememberUpdatedState = Stack.rememberUpdatedState(Boolean.valueOf((z9 || z3) ? false : true), gapComposer2);
                            boolean zChanged6 = gapComposer2.changed(mutableStateRememberUpdatedState) | gapComposer2.changedInstance(legacyTextFieldState2) | gapComposer2.changedInstance(textInputService2) | gapComposer2.changedInstance(textFieldSelectionManager);
                            if (i10 > 32 || !gapComposer2.changed(imeOptions3)) {
                                textInputService3 = textInputService2;
                                if ((i16 & 48) != 32) {
                                    z10 = false;
                                }
                                z11 = zChanged6 | z10;
                                Object objRememberedValue18 = gapComposer2.rememberedValue();
                                if (z11 || objRememberedValue18 == obj4) {
                                    legacyTextFieldState3 = legacyTextFieldState2;
                                    TextFieldSelectionManager textFieldSelectionManager5 = textFieldSelectionManager;
                                    ImeOptions imeOptions6 = imeOptions3;
                                    textFieldSelectionManager2 = textFieldSelectionManager5;
                                    focusRequester3 = focusRequester2;
                                    modifier2 = modifierFocusable;
                                    companionThen = companion;
                                    i12 = i10;
                                    mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                                    realImageLoader$execute$result$1 = new RealImageLoader$execute$result$1((Object) legacyTextFieldState3, (Object) mutableStateRememberUpdatedState, (Object) textInputService3, (Object) textFieldSelectionManager2, (Object) imeOptions6, (Continuation) null, (byte) 3);
                                    mutableState = mutableStateRememberUpdatedState;
                                    gapComposer2.updateRememberedValue(realImageLoader$execute$result$1);
                                } else {
                                    realImageLoader$execute$result$1 = objRememberedValue18;
                                    legacyTextFieldState3 = legacyTextFieldState2;
                                    textFieldSelectionManager2 = textFieldSelectionManager;
                                    mutableState = mutableStateRememberUpdatedState;
                                    focusRequester3 = focusRequester2;
                                    modifier2 = modifierFocusable;
                                    companionThen = companion;
                                    i12 = i10;
                                    mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                                }
                                Stack.LaunchedEffect(gapComposer2, Unit.INSTANCE, (Function2) realImageLoader$execute$result$1);
                                byte b2 = 4;
                                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companionThen, 8675309, new ScrimKt$Scrim$dismissModifier$1$1((byte) 6, new CoreTextFieldKt$$ExternalSyntheticLambda1(legacyTextFieldState3, b2)));
                                textFieldSelectionManager3 = textFieldSelectionManager2;
                                final boolean z17 = z9;
                                offsetMapping3 = offsetMapping2;
                                final FocusRequester focusRequester5 = focusRequester3;
                                Modifier modifierThen = (!z2 ? modifierPointerInput.then(new ComposedModifier(new AlbumMenuKt$$ExternalSyntheticLambda11(new Function1() { // from class: androidx.compose.foundation.text.TextFieldPointerModifier_commonKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj6) {
                                        SoftwareKeyboardController softwareKeyboardController2;
                                        Offset offset = (Offset) obj6;
                                        LegacyTextFieldState legacyTextFieldState6 = legacyTextFieldState3;
                                        if (!legacyTextFieldState6.getHasFocus()) {
                                            FocusRequester.m415requestFocus3ESFkO8$default(focusRequester5);
                                        } else if (!z3 && (softwareKeyboardController2 = legacyTextFieldState6.keyboardController) != null) {
                                            ((DelegatingSoftwareKeyboardController) softwareKeyboardController2).show();
                                        }
                                        if (legacyTextFieldState6.getHasFocus() && z17) {
                                            if (legacyTextFieldState6.getHandleState() != HandleState.Selection) {
                                                TextLayoutResultProxy layoutResult = legacyTextFieldState6.getLayoutResult();
                                                if (layoutResult != null) {
                                                    long j6 = offset.packedValue;
                                                    CallbackWrapper callbackWrapper3 = legacyTextFieldState6.processor;
                                                    CoreTextFieldKt$$ExternalSyntheticLambda1 coreTextFieldKt$$ExternalSyntheticLambda1 = legacyTextFieldState6.onValueChange;
                                                    int iTransformedToOriginal = offsetMapping3.transformedToOriginal(layoutResult.m204getOffsetForPosition3MmeM6k(j6, true));
                                                    coreTextFieldKt$$ExternalSyntheticLambda1.invoke(TextFieldValue.m762copy3r_uNRQ$default((TextFieldValue) callbackWrapper3.mCallback, null, TextRangeKt.TextRange(iTransformedToOriginal, iTransformedToOriginal), 5));
                                                    if (((AnnotatedString) legacyTextFieldState6.textDelegate.text).text.length() > 0) {
                                                        legacyTextFieldState6.handleState$delegate.setValue(HandleState.Cursor);
                                                    }
                                                }
                                            } else {
                                                textFieldSelectionManager3.m231deselect_kEHs6E$foundation(offset);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, mutableInteractionSourceImpl2, b2))) : modifierPointerInput).then(new SuspendPointerInputElement(textFieldSelectionManager3.mouseSelectionObserver, textFieldSelectionManager3.touchSelectionObserver, new ScrimKt$Scrim$dismissModifier$1$1((byte) 3, textFieldSelectionManager3), 4));
                                PointerIcon.Companion.getClass();
                                Modifier modifierThen2 = modifierThen.then(new PointerHoverIconModifierElement(PointerIconKt.pointerIconText));
                                final Modifier modifierDrawBehind = ClipKt.drawBehind(companionThen, new UtilsKt$$ExternalSyntheticLambda0((Object) legacyTextFieldState3, (Object) textFieldValue2, (Object) offsetMapping3, (byte) 7));
                                boolean zChangedInstance6 = gapComposer2.changedInstance(legacyTextFieldState3) | (i17 != 2048);
                                windowInfo2 = windowInfo;
                                int i19 = i11;
                                zChanged = zChangedInstance6 | gapComposer2.changed(windowInfo2) | gapComposer2.changedInstance(textFieldSelectionManager3) | (i19 != 4) | gapComposer2.changedInstance(offsetMapping3);
                                objRememberedValue5 = gapComposer2.rememberedValue();
                                if (!zChanged || objRememberedValue5 == obj4) {
                                    LegacyTextFieldState legacyTextFieldState6 = legacyTextFieldState3;
                                    CoreTextFieldKt$$ExternalSyntheticLambda6 coreTextFieldKt$$ExternalSyntheticLambda6 = new CoreTextFieldKt$$ExternalSyntheticLambda6((byte) 0, legacyTextFieldState6, windowInfo2, textFieldSelectionManager3, textFieldValue2, offsetMapping3, z2);
                                    legacyTextFieldState3 = legacyTextFieldState6;
                                    windowInfo3 = windowInfo2;
                                    gapComposer2.updateRememberedValue(coreTextFieldKt$$ExternalSyntheticLambda6);
                                    objRememberedValue5 = coreTextFieldKt$$ExternalSyntheticLambda6;
                                } else {
                                    windowInfo3 = windowInfo2;
                                }
                                final Modifier modifierOnGloballyPositioned = RulerKt.onGloballyPositioned(companionThen, (Function1) objRememberedValue5);
                                LegacyTextFieldState legacyTextFieldState7 = legacyTextFieldState3;
                                final CoroutineScope coroutineScope3 = coroutineScope;
                                textInputService4 = textInputService3;
                                CoreTextFieldSemanticsModifier coreTextFieldSemanticsModifier = new CoreTextFieldSemanticsModifier(transformedText, textFieldValue, legacyTextFieldState7, z3, z2, visualTransformation instanceof PasswordVisualTransformation, offsetMapping3, textFieldSelectionManager3, imeOptions, focusRequester3);
                                legacyTextFieldState4 = legacyTextFieldState7;
                                if (!z2 && !z3 && ((LazyWindowInfo) windowInfo3).isWindowFocused() && TextRange.m741getCollapsedimpl(((TextRange) legacyTextFieldState4.selectionPreviewHighlightRange$delegate.getValue()).packedValue) && TextRange.m741getCollapsedimpl(((TextRange) legacyTextFieldState4.deletionPreviewHighlightRange$delegate.getValue()).packedValue)) {
                                    companionThen2 = companionThen;
                                } else {
                                    SongMenuKt$$ExternalSyntheticLambda34 songMenuKt$$ExternalSyntheticLambda34 = new SongMenuKt$$ExternalSyntheticLambda34(solidColor, legacyTextFieldState4, textFieldValue, offsetMapping3, (byte) 3);
                                    legacyTextFieldState4 = legacyTextFieldState4;
                                    companionThen2 = companionThen.then(new ComposedModifier(songMenuKt$$ExternalSyntheticLambda34));
                                }
                                zChangedInstance2 = gapComposer2.changedInstance(textFieldSelectionManager3);
                                objRememberedValue6 = gapComposer2.rememberedValue();
                                if (!zChangedInstance2 || objRememberedValue6 == obj4) {
                                    objRememberedValue6 = new CoreTextFieldKt$$ExternalSyntheticLambda7(textFieldSelectionManager3, (byte) 0);
                                    gapComposer2.updateRememberedValue(objRememberedValue6);
                                }
                                Stack.DisposableEffect(textFieldSelectionManager3, (Function1) objRememberedValue6, gapComposer2);
                                zChangedInstance3 = gapComposer2.changedInstance(legacyTextFieldState4) | gapComposer2.changedInstance(textInputService4) | (i19 != 4) | ((i12 <= 32 && gapComposer2.changed(imeOptions)) || (i16 & 48) == 32);
                                objRememberedValue7 = gapComposer2.rememberedValue();
                                if (zChangedInstance3 || objRememberedValue7 == obj4) {
                                    MainActivity$$ExternalSyntheticLambda59 mainActivity$$ExternalSyntheticLambda59 = new MainActivity$$ExternalSyntheticLambda59((Object) legacyTextFieldState4, (Object) textInputService4, (Object) textFieldValue, (Object) imeOptions, (byte) 6);
                                    imeOptions4 = imeOptions;
                                    gapComposer2.updateRememberedValue(mainActivity$$ExternalSyntheticLambda59);
                                    objRememberedValue7 = mainActivity$$ExternalSyntheticLambda59;
                                } else {
                                    imeOptions4 = imeOptions;
                                }
                                Stack.DisposableEffect(imeOptions4, (Function1) objRememberedValue7, gapComposer2);
                                final CoreTextFieldKt$$ExternalSyntheticLambda1 coreTextFieldKt$$ExternalSyntheticLambda1 = legacyTextFieldState4.onValueChange;
                                final boolean z18 = i != 1;
                                final int i20 = imeOptions4.imeAction;
                                final UndoManager undoManager3 = undoManager2;
                                Modifier modifierThen3 = companionThen.then(new ComposedModifier(new Function3() { // from class: androidx.compose.foundation.text.TextFieldKeyInputKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                        ((Integer) obj8).getClass();
                                        GapComposer gapComposer4 = (GapComposer) ((Composer) obj7);
                                        gapComposer4.startReplaceGroup(851809892);
                                        Object objRememberedValue19 = gapComposer4.rememberedValue();
                                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                        if (objRememberedValue19 == neverEqualPolicy) {
                                            objRememberedValue19 = new TextPreparedSelectionState();
                                            gapComposer4.updateRememberedValue(objRememberedValue19);
                                        }
                                        TextPreparedSelectionState textPreparedSelectionState = (TextPreparedSelectionState) objRememberedValue19;
                                        Object objRememberedValue20 = gapComposer4.rememberedValue();
                                        if (objRememberedValue20 == neverEqualPolicy) {
                                            objRememberedValue20 = new DeadKeyCombiner();
                                            gapComposer4.updateRememberedValue(objRememberedValue20);
                                        }
                                        TextFieldKeyInput textFieldKeyInput = new TextFieldKeyInput(legacyTextFieldState4, textFieldSelectionManager3, textFieldValue, z16, z18, textPreparedSelectionState, offsetMapping3, undoManager3, (DeadKeyCombiner) objRememberedValue20, coreTextFieldKt$$ExternalSyntheticLambda1, i20);
                                        boolean zChangedInstance7 = gapComposer4.changedInstance(textFieldKeyInput);
                                        Object objRememberedValue21 = gapComposer4.rememberedValue();
                                        if (zChangedInstance7 || objRememberedValue21 == neverEqualPolicy) {
                                            NetworkFetcher.AnonymousClass2 anonymousClass2 = new NetworkFetcher.AnonymousClass2(1, textFieldKeyInput, TextFieldKeyInput.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 2);
                                            gapComposer4.updateRememberedValue(anonymousClass2);
                                            objRememberedValue21 = anonymousClass2;
                                        }
                                        Modifier modifierOnKeyEvent = Key.onKeyEvent(Modifier.Companion.$$INSTANCE, (Function1) ((KFunction) objRememberedValue21));
                                        gapComposer4.end(false);
                                        return modifierOnKeyEvent;
                                    }
                                }));
                                int i21 = imeOptions4.keyboardType;
                                z12 = (i21 == 7 || i21 == 8) ? false : true;
                                boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                                androidLegacyPlatformTextInputServiceAdapter2 = androidLegacyPlatformTextInputServiceAdapter;
                                zChanged2 = gapComposer2.changed(z12) | gapComposer2.changedInstance(androidLegacyPlatformTextInputServiceAdapter2);
                                objRememberedValue8 = gapComposer2.rememberedValue();
                                if (!zChanged2 || objRememberedValue8 == obj4) {
                                    objRememberedValue8 = new ThumbnailKt$$ExternalSyntheticLambda1(z12, (Object) androidLegacyPlatformTextInputServiceAdapter2, (byte) 1);
                                    gapComposer2.updateRememberedValue(objRememberedValue8);
                                }
                                Modifier modifierStylusHandwriting = StylusHandwritingKt.stylusHandwriting(zBooleanValue, z12, (Function0) objRememberedValue8);
                                solidColor2 = (Brush) gapComposer2.consume(AutofillHighlightKt.LocalAutofillHighlightBrush);
                                j = ((Color) gapComposer2.consume(AutofillHighlightKt.LocalAutofillHighlightColor)).value;
                                if (!ULong.m1869equalsimpl0(j, 5620469498617266176L)) {
                                    solidColor2 = new SolidColor(j);
                                }
                                zChangedInstance4 = gapComposer2.changedInstance(legacyTextFieldState4) | gapComposer2.changed(solidColor2);
                                objRememberedValue9 = gapComposer2.rememberedValue();
                                if (!zChangedInstance4 || objRememberedValue9 == obj4) {
                                    b = 2;
                                    objRememberedValue9 = new ZIndexNode$$ExternalSyntheticLambda0(legacyTextFieldState4, solidColor2, b);
                                    gapComposer2.updateRememberedValue(objRememberedValue9);
                                } else {
                                    b = 2;
                                }
                                Modifier modifierOnPreviewKeyEvent = Key.onPreviewKeyEvent(HandwritingGesture_androidKt.legacyTextInputAdapter(modifier.then(ClipKt.drawWithContent(companionThen, (Function1) objRememberedValue9)), androidLegacyPlatformTextInputServiceAdapter2, legacyTextFieldState4, textFieldSelectionManager3).then(modifierStylusHandwriting).then(modifier2), new Latch$await$2$2(focusOwner3, legacyTextFieldState4, b));
                                byte b3 = 1;
                                final TextFieldScrollerPosition textFieldScrollerPosition3 = textFieldScrollerPosition;
                                Modifier modifierAddTextContextMenuComponentsWithContext = TextContextMenuModifierKt.addTextContextMenuComponentsWithContext(RulerKt.onGloballyPositioned(Key.onPreviewKeyEvent(modifierOnPreviewKeyEvent, new Latch$await$2$2(legacyTextFieldState4, textFieldSelectionManager3, b3)).then(modifierThen3).then(new ComposedModifier(new LoginScreenKt$$ExternalSyntheticLambda17(textFieldScrollerPosition3, z2, mutableInteractionSourceImpl, b3))).then(modifierThen2).then(coreTextFieldSemanticsModifier), new CoreTextFieldKt$$ExternalSyntheticLambda1(legacyTextFieldState4, (byte) 0)), new ButtonKt$$ExternalSyntheticLambda1(textFieldSelectionManager3, coroutineScope3, (byte) 16));
                                z13 = !z2 && legacyTextFieldState4.getHasFocus() && ((Boolean) legacyTextFieldState4.isInTouchMode$delegate.getValue()).booleanValue() && ((LazyWindowInfo) windowInfo3).isWindowFocused();
                                if (z13 && Magnifier_androidKt.isPlatformMagnifierSupported$default()) {
                                    companionThen = companionThen.then(new ComposedModifier(new ListItemKt$$ExternalSyntheticLambda17(b, textFieldSelectionManager3)));
                                }
                                final LegacyTextFieldState legacyTextFieldState8 = legacyTextFieldState4;
                                GapComposer gapComposer4 = gapComposer2;
                                final Modifier.Companion companion2 = companionThen;
                                final BringIntoViewRequesterImpl bringIntoViewRequesterImpl3 = bringIntoViewRequesterImpl;
                                final Modifier.Companion companion3 = companionThen2;
                                final boolean z19 = z14;
                                Function2 function2 = new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj6, Object obj7) {
                                        Composer composer2 = (Composer) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        GapComposer gapComposer5 = (GapComposer) composer2;
                                        if (gapComposer5.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                            composableLambdaImpl.invoke((Object) Expect_jvmKt.rememberComposableLambda(-44346382, new Function2(legacyTextFieldState8, i2 ? 1 : 0, i, z19, z, textFieldScrollerPosition3, textFieldValue, visualTransformation, companion3, modifierDrawBehind, modifierOnGloballyPositioned, companion2, bringIntoViewRequesterImpl3, textFieldSelectionManager3, z13, z3, windowInfo3, coroutineScope3, function12, offsetMapping3, density3) { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda11
                                                public final /* synthetic */ LegacyTextFieldState f$1;
                                                public final /* synthetic */ Modifier f$10;
                                                public final /* synthetic */ Modifier f$11;
                                                public final /* synthetic */ Modifier f$12;
                                                public final /* synthetic */ Modifier f$13;
                                                public final /* synthetic */ BringIntoViewRequesterImpl f$14;
                                                public final /* synthetic */ TextFieldSelectionManager f$15;
                                                public final /* synthetic */ boolean f$16;
                                                public final /* synthetic */ boolean f$17;
                                                public final /* synthetic */ WindowInfo f$18;
                                                public final /* synthetic */ CoroutineScope f$19;
                                                public final /* synthetic */ boolean f$2;
                                                public final /* synthetic */ Function1 f$20;
                                                public final /* synthetic */ OffsetMapping f$21;
                                                public final /* synthetic */ Density f$22;
                                                public final /* synthetic */ int f$3;
                                                public final /* synthetic */ boolean f$5;
                                                public final /* synthetic */ TextFieldScrollerPosition f$6;
                                                public final /* synthetic */ TextFieldValue f$7;
                                                public final /* synthetic */ VisualTransformation f$8;

                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    this.f$5 = z;
                                                    this.f$6 = textFieldScrollerPosition;
                                                    this.f$7 = textFieldValue;
                                                    this.f$8 = visualTransformation;
                                                    this.f$10 = modifier;
                                                    this.f$11 = modifier;
                                                    this.f$12 = modifier;
                                                    this.f$13 = modifier;
                                                    this.f$14 = bringIntoViewRequesterImpl;
                                                    this.f$15 = textFieldSelectionManager;
                                                    this.f$16 = z;
                                                    this.f$17 = z;
                                                    this.f$18 = windowInfo;
                                                    this.f$19 = coroutineScope;
                                                    this.f$20 = function1;
                                                    this.f$21 = offsetMapping;
                                                    this.f$22 = density;
                                                }

                                                /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
                                                @Override // kotlin.jvm.functions.Function2
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                */
                                                public final Object invoke(Object obj8, Object obj9) {
                                                    Modifier verticalScrollLayoutModifier;
                                                    Composer composer3 = (Composer) obj8;
                                                    int iIntValue2 = ((Integer) obj9).intValue();
                                                    GapComposer gapComposer6 = (GapComposer) composer3;
                                                    if (gapComposer6.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                        LegacyTextFieldState legacyTextFieldState9 = this.f$1;
                                                        float f = ((Dp) legacyTextFieldState9.heightForSingleLineField$delegate.getValue()).value;
                                                        Modifier modifierM146heightInVpY3zN4 = SizeKt.m146heightInVpY3zN4(Modifier.Companion.$$INSTANCE, f, Dp.m796equalsimpl0(f, CropImageView.DEFAULT_ASPECT_RATIO) ? Float.NaN : f);
                                                        boolean z20 = this.f$2;
                                                        int i22 = this.f$3;
                                                        BasicTextKt.validateMinMaxLines(z20 ? 1 : 0, i22);
                                                        TextStyle textStyle3 = this.f$0;
                                                        if ((!z20 || i22 != Integer.MAX_VALUE) && this.f$5) {
                                                            modifierM146heightInVpY3zN4 = modifierM146heightInVpY3zN4.then(new HeightInLinesElement(textStyle3, z20 ? 1 : 0, i22));
                                                        }
                                                        boolean zChangedInstance7 = gapComposer6.changedInstance(legacyTextFieldState9);
                                                        Object objRememberedValue19 = gapComposer6.rememberedValue();
                                                        if (!zChangedInstance7) {
                                                            Object obj10 = objRememberedValue19;
                                                            if (objRememberedValue19 == Composer.Companion.Empty) {
                                                                SliderState$$ExternalSyntheticLambda0 sliderState$$ExternalSyntheticLambda0 = new SliderState$$ExternalSyntheticLambda0((byte) 13, legacyTextFieldState9);
                                                                gapComposer6.updateRememberedValue(sliderState$$ExternalSyntheticLambda0);
                                                                obj10 = sliderState$$ExternalSyntheticLambda0;
                                                            }
                                                            Function0 function0 = (Function0) obj10;
                                                            TextFieldScrollerPosition textFieldScrollerPosition4 = this.f$6;
                                                            Orientation orientation4 = (Orientation) textFieldScrollerPosition4.orientation$delegate.getValue();
                                                            TextFieldValue textFieldValue4 = this.f$7;
                                                            long j6 = textFieldValue4.selection;
                                                            int i23 = TextRange.$r8$clinit;
                                                            int iM744getMinimpl = (int) (j6 >> 32);
                                                            long j7 = textFieldScrollerPosition4.previousSelection;
                                                            if (iM744getMinimpl == ((int) (j7 >> 32)) && (iM744getMinimpl = (int) (j6 & 4294967295L)) == ((int) (j7 & 4294967295L))) {
                                                                iM744getMinimpl = TextRange.m744getMinimpl(j6);
                                                            }
                                                            textFieldScrollerPosition4.previousSelection = textFieldValue4.selection;
                                                            TransformedText transformedTextFilterWithValidation2 = ValidatingOffsetMappingKt.filterWithValidation(this.f$8, textFieldValue4.annotatedString);
                                                            int iOrdinal = orientation4.ordinal();
                                                            if (iOrdinal == 0) {
                                                                verticalScrollLayoutModifier = new VerticalScrollLayoutModifier(textFieldScrollerPosition4, iM744getMinimpl, transformedTextFilterWithValidation2, function0);
                                                            } else {
                                                                if (iOrdinal != 1) {
                                                                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                                    return null;
                                                                }
                                                                verticalScrollLayoutModifier = new HorizontalScrollLayoutModifier(textFieldScrollerPosition4, iM744getMinimpl, transformedTextFilterWithValidation2, function0);
                                                            }
                                                            Modifier modifierThen4 = ClipKt.clipToBounds(OverscrollKt.overscroll(modifierM146heightInVpY3zN4)).then(verticalScrollLayoutModifier).then(this.f$10).then(this.f$11).then(new TextFieldSizeElement(textStyle3)).then(this.f$12).then(this.f$13);
                                                            BringIntoViewRequesterImpl bringIntoViewRequesterImpl4 = this.f$14;
                                                            IntMath.SimpleLayout(BringIntoViewRequesterKt__BringIntoViewRequesterKt.bringIntoViewRequester(modifierThen4, bringIntoViewRequesterImpl4), Expect_jvmKt.rememberComposableLambda(1412697320, new SegmentedButtonKt$$ExternalSyntheticLambda4(this.f$15, legacyTextFieldState9, this.f$16, this.f$17, this.f$18, this.f$19, this.f$20, textFieldValue4, this.f$21, this.f$22, bringIntoViewRequesterImpl4, i22), gapComposer6), gapComposer6, 48);
                                                        }
                                                    } else {
                                                        gapComposer6.skipToGroupEnd();
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }, gapComposer5), (Object) gapComposer5, (Object) 6);
                                        } else {
                                            gapComposer5.skipToGroupEnd();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                };
                                gapComposer = gapComposer4;
                                CoreTextFieldRootBox(modifierAddTextContextMenuComponentsWithContext, textFieldSelectionManager3, Expect_jvmKt.rememberComposableLambda(-814563849, function2, gapComposer), gapComposer, 384);
                            } else {
                                textInputService3 = textInputService2;
                            }
                            z10 = true;
                            z11 = zChanged6 | z10;
                            Object objRememberedValue182 = gapComposer2.rememberedValue();
                            if (z11) {
                                legacyTextFieldState3 = legacyTextFieldState2;
                                TextFieldSelectionManager textFieldSelectionManager52 = textFieldSelectionManager;
                                ImeOptions imeOptions62 = imeOptions3;
                                textFieldSelectionManager2 = textFieldSelectionManager52;
                                focusRequester3 = focusRequester2;
                                modifier2 = modifierFocusable;
                                companionThen = companion;
                                i12 = i10;
                                mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                                realImageLoader$execute$result$1 = new RealImageLoader$execute$result$1((Object) legacyTextFieldState3, (Object) mutableStateRememberUpdatedState, (Object) textInputService3, (Object) textFieldSelectionManager2, (Object) imeOptions62, (Continuation) null, (byte) 3);
                                mutableState = mutableStateRememberUpdatedState;
                                gapComposer2.updateRememberedValue(realImageLoader$execute$result$1);
                                Stack.LaunchedEffect(gapComposer2, Unit.INSTANCE, (Function2) realImageLoader$execute$result$1);
                                byte b22 = 4;
                                Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(companionThen, 8675309, new ScrimKt$Scrim$dismissModifier$1$1((byte) 6, new CoreTextFieldKt$$ExternalSyntheticLambda1(legacyTextFieldState3, b22)));
                                textFieldSelectionManager3 = textFieldSelectionManager2;
                                final boolean z172 = z9;
                                offsetMapping3 = offsetMapping2;
                                final FocusRequester focusRequester52 = focusRequester3;
                                Modifier modifierThen4 = (!z2 ? modifierPointerInput2.then(new ComposedModifier(new AlbumMenuKt$$ExternalSyntheticLambda11(new Function1() { // from class: androidx.compose.foundation.text.TextFieldPointerModifier_commonKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj6) {
                                        SoftwareKeyboardController softwareKeyboardController2;
                                        Offset offset = (Offset) obj6;
                                        LegacyTextFieldState legacyTextFieldState62 = legacyTextFieldState3;
                                        if (!legacyTextFieldState62.getHasFocus()) {
                                            FocusRequester.m415requestFocus3ESFkO8$default(focusRequester52);
                                        } else if (!z3 && (softwareKeyboardController2 = legacyTextFieldState62.keyboardController) != null) {
                                            ((DelegatingSoftwareKeyboardController) softwareKeyboardController2).show();
                                        }
                                        if (legacyTextFieldState62.getHasFocus() && z172) {
                                            if (legacyTextFieldState62.getHandleState() != HandleState.Selection) {
                                                TextLayoutResultProxy layoutResult = legacyTextFieldState62.getLayoutResult();
                                                if (layoutResult != null) {
                                                    long j6 = offset.packedValue;
                                                    CallbackWrapper callbackWrapper3 = legacyTextFieldState62.processor;
                                                    CoreTextFieldKt$$ExternalSyntheticLambda1 coreTextFieldKt$$ExternalSyntheticLambda12 = legacyTextFieldState62.onValueChange;
                                                    int iTransformedToOriginal = offsetMapping3.transformedToOriginal(layoutResult.m204getOffsetForPosition3MmeM6k(j6, true));
                                                    coreTextFieldKt$$ExternalSyntheticLambda12.invoke(TextFieldValue.m762copy3r_uNRQ$default((TextFieldValue) callbackWrapper3.mCallback, null, TextRangeKt.TextRange(iTransformedToOriginal, iTransformedToOriginal), 5));
                                                    if (((AnnotatedString) legacyTextFieldState62.textDelegate.text).text.length() > 0) {
                                                        legacyTextFieldState62.handleState$delegate.setValue(HandleState.Cursor);
                                                    }
                                                }
                                            } else {
                                                textFieldSelectionManager3.m231deselect_kEHs6E$foundation(offset);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, mutableInteractionSourceImpl2, b22))) : modifierPointerInput2).then(new SuspendPointerInputElement(textFieldSelectionManager3.mouseSelectionObserver, textFieldSelectionManager3.touchSelectionObserver, new ScrimKt$Scrim$dismissModifier$1$1((byte) 3, textFieldSelectionManager3), 4));
                                PointerIcon.Companion.getClass();
                                Modifier modifierThen22 = modifierThen4.then(new PointerHoverIconModifierElement(PointerIconKt.pointerIconText));
                                final Modifier modifierDrawBehind2 = ClipKt.drawBehind(companionThen, new UtilsKt$$ExternalSyntheticLambda0((Object) legacyTextFieldState3, (Object) textFieldValue2, (Object) offsetMapping3, (byte) 7));
                                boolean zChangedInstance62 = gapComposer2.changedInstance(legacyTextFieldState3) | (i17 != 2048);
                                windowInfo2 = windowInfo;
                                int i192 = i11;
                                zChanged = zChangedInstance62 | gapComposer2.changed(windowInfo2) | gapComposer2.changedInstance(textFieldSelectionManager3) | (i192 != 4) | gapComposer2.changedInstance(offsetMapping3);
                                objRememberedValue5 = gapComposer2.rememberedValue();
                                if (zChanged) {
                                    LegacyTextFieldState legacyTextFieldState62 = legacyTextFieldState3;
                                    CoreTextFieldKt$$ExternalSyntheticLambda6 coreTextFieldKt$$ExternalSyntheticLambda62 = new CoreTextFieldKt$$ExternalSyntheticLambda6((byte) 0, legacyTextFieldState62, windowInfo2, textFieldSelectionManager3, textFieldValue2, offsetMapping3, z2);
                                    legacyTextFieldState3 = legacyTextFieldState62;
                                    windowInfo3 = windowInfo2;
                                    gapComposer2.updateRememberedValue(coreTextFieldKt$$ExternalSyntheticLambda62);
                                    objRememberedValue5 = coreTextFieldKt$$ExternalSyntheticLambda62;
                                    final Modifier modifierOnGloballyPositioned2 = RulerKt.onGloballyPositioned(companionThen, (Function1) objRememberedValue5);
                                    LegacyTextFieldState legacyTextFieldState72 = legacyTextFieldState3;
                                    final CoroutineScope coroutineScope32 = coroutineScope;
                                    textInputService4 = textInputService3;
                                    CoreTextFieldSemanticsModifier coreTextFieldSemanticsModifier2 = new CoreTextFieldSemanticsModifier(transformedText, textFieldValue, legacyTextFieldState72, z3, z2, visualTransformation instanceof PasswordVisualTransformation, offsetMapping3, textFieldSelectionManager3, imeOptions, focusRequester3);
                                    legacyTextFieldState4 = legacyTextFieldState72;
                                    if (z2) {
                                        if (!z2 && !z3 && ((LazyWindowInfo) windowInfo3).isWindowFocused() && TextRange.m741getCollapsedimpl(((TextRange) legacyTextFieldState4.selectionPreviewHighlightRange$delegate.getValue()).packedValue) && TextRange.m741getCollapsedimpl(((TextRange) legacyTextFieldState4.deletionPreviewHighlightRange$delegate.getValue()).packedValue)) {
                                        }
                                        zChangedInstance2 = gapComposer2.changedInstance(textFieldSelectionManager3);
                                        objRememberedValue6 = gapComposer2.rememberedValue();
                                        if (!zChangedInstance2) {
                                            objRememberedValue6 = new CoreTextFieldKt$$ExternalSyntheticLambda7(textFieldSelectionManager3, (byte) 0);
                                            gapComposer2.updateRememberedValue(objRememberedValue6);
                                            Stack.DisposableEffect(textFieldSelectionManager3, (Function1) objRememberedValue6, gapComposer2);
                                            if (i12 <= 32) {
                                                zChangedInstance3 = gapComposer2.changedInstance(legacyTextFieldState4) | gapComposer2.changedInstance(textInputService4) | (i192 != 4) | ((i12 <= 32 && gapComposer2.changed(imeOptions)) || (i16 & 48) == 32);
                                                objRememberedValue7 = gapComposer2.rememberedValue();
                                                if (zChangedInstance3) {
                                                    MainActivity$$ExternalSyntheticLambda59 mainActivity$$ExternalSyntheticLambda592 = new MainActivity$$ExternalSyntheticLambda59((Object) legacyTextFieldState4, (Object) textInputService4, (Object) textFieldValue, (Object) imeOptions, (byte) 6);
                                                    imeOptions4 = imeOptions;
                                                    gapComposer2.updateRememberedValue(mainActivity$$ExternalSyntheticLambda592);
                                                    objRememberedValue7 = mainActivity$$ExternalSyntheticLambda592;
                                                    Stack.DisposableEffect(imeOptions4, (Function1) objRememberedValue7, gapComposer2);
                                                    final Function1 coreTextFieldKt$$ExternalSyntheticLambda12 = legacyTextFieldState4.onValueChange;
                                                    if (i != 1) {
                                                    }
                                                    final int i202 = imeOptions4.imeAction;
                                                    final UndoManager undoManager32 = undoManager2;
                                                    Modifier modifierThen32 = companionThen.then(new ComposedModifier(new Function3() { // from class: androidx.compose.foundation.text.TextFieldKeyInputKt$$ExternalSyntheticLambda0
                                                        @Override // kotlin.jvm.functions.Function3
                                                        public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                                            ((Integer) obj8).getClass();
                                                            GapComposer gapComposer42 = (GapComposer) ((Composer) obj7);
                                                            gapComposer42.startReplaceGroup(851809892);
                                                            Object objRememberedValue19 = gapComposer42.rememberedValue();
                                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                            if (objRememberedValue19 == neverEqualPolicy) {
                                                                objRememberedValue19 = new TextPreparedSelectionState();
                                                                gapComposer42.updateRememberedValue(objRememberedValue19);
                                                            }
                                                            TextPreparedSelectionState textPreparedSelectionState = (TextPreparedSelectionState) objRememberedValue19;
                                                            Object objRememberedValue20 = gapComposer42.rememberedValue();
                                                            if (objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new DeadKeyCombiner();
                                                                gapComposer42.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            TextFieldKeyInput textFieldKeyInput = new TextFieldKeyInput(legacyTextFieldState4, textFieldSelectionManager3, textFieldValue, z16, z18, textPreparedSelectionState, offsetMapping3, undoManager32, (DeadKeyCombiner) objRememberedValue20, coreTextFieldKt$$ExternalSyntheticLambda12, i202);
                                                            boolean zChangedInstance7 = gapComposer42.changedInstance(textFieldKeyInput);
                                                            Object objRememberedValue21 = gapComposer42.rememberedValue();
                                                            if (zChangedInstance7 || objRememberedValue21 == neverEqualPolicy) {
                                                                NetworkFetcher.AnonymousClass2 anonymousClass2 = new NetworkFetcher.AnonymousClass2(1, textFieldKeyInput, TextFieldKeyInput.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 2);
                                                                gapComposer42.updateRememberedValue(anonymousClass2);
                                                                objRememberedValue21 = anonymousClass2;
                                                            }
                                                            Modifier modifierOnKeyEvent = Key.onKeyEvent(Modifier.Companion.$$INSTANCE, (Function1) ((KFunction) objRememberedValue21));
                                                            gapComposer42.end(false);
                                                            return modifierOnKeyEvent;
                                                        }
                                                    }));
                                                    int i212 = imeOptions4.keyboardType;
                                                    if (i212 == 7) {
                                                        boolean zBooleanValue2 = ((Boolean) mutableState.getValue()).booleanValue();
                                                        androidLegacyPlatformTextInputServiceAdapter2 = androidLegacyPlatformTextInputServiceAdapter;
                                                        zChanged2 = gapComposer2.changed(z12) | gapComposer2.changedInstance(androidLegacyPlatformTextInputServiceAdapter2);
                                                        objRememberedValue8 = gapComposer2.rememberedValue();
                                                        if (!zChanged2) {
                                                            objRememberedValue8 = new ThumbnailKt$$ExternalSyntheticLambda1(z12, (Object) androidLegacyPlatformTextInputServiceAdapter2, (byte) 1);
                                                            gapComposer2.updateRememberedValue(objRememberedValue8);
                                                            Modifier modifierStylusHandwriting2 = StylusHandwritingKt.stylusHandwriting(zBooleanValue2, z12, (Function0) objRememberedValue8);
                                                            solidColor2 = (Brush) gapComposer2.consume(AutofillHighlightKt.LocalAutofillHighlightBrush);
                                                            j = ((Color) gapComposer2.consume(AutofillHighlightKt.LocalAutofillHighlightColor)).value;
                                                            if (!ULong.m1869equalsimpl0(j, 5620469498617266176L)) {
                                                            }
                                                            zChangedInstance4 = gapComposer2.changedInstance(legacyTextFieldState4) | gapComposer2.changed(solidColor2);
                                                            objRememberedValue9 = gapComposer2.rememberedValue();
                                                            if (zChangedInstance4) {
                                                                b = 2;
                                                                objRememberedValue9 = new ZIndexNode$$ExternalSyntheticLambda0(legacyTextFieldState4, solidColor2, b);
                                                                gapComposer2.updateRememberedValue(objRememberedValue9);
                                                                Modifier modifierOnPreviewKeyEvent2 = Key.onPreviewKeyEvent(HandwritingGesture_androidKt.legacyTextInputAdapter(modifier.then(ClipKt.drawWithContent(companionThen, (Function1) objRememberedValue9)), androidLegacyPlatformTextInputServiceAdapter2, legacyTextFieldState4, textFieldSelectionManager3).then(modifierStylusHandwriting2).then(modifier2), new Latch$await$2$2(focusOwner3, legacyTextFieldState4, b));
                                                                byte b32 = 1;
                                                                final TextFieldScrollerPosition textFieldScrollerPosition32 = textFieldScrollerPosition;
                                                                Modifier modifierAddTextContextMenuComponentsWithContext2 = TextContextMenuModifierKt.addTextContextMenuComponentsWithContext(RulerKt.onGloballyPositioned(Key.onPreviewKeyEvent(modifierOnPreviewKeyEvent2, new Latch$await$2$2(legacyTextFieldState4, textFieldSelectionManager3, b32)).then(modifierThen32).then(new ComposedModifier(new LoginScreenKt$$ExternalSyntheticLambda17(textFieldScrollerPosition32, z2, mutableInteractionSourceImpl, b32))).then(modifierThen22).then(coreTextFieldSemanticsModifier2), new CoreTextFieldKt$$ExternalSyntheticLambda1(legacyTextFieldState4, (byte) 0)), new ButtonKt$$ExternalSyntheticLambda1(textFieldSelectionManager3, coroutineScope32, (byte) 16));
                                                                if (z2) {
                                                                    if (z13) {
                                                                        companionThen = companionThen.then(new ComposedModifier(new ListItemKt$$ExternalSyntheticLambda17(b, textFieldSelectionManager3)));
                                                                    }
                                                                    final LegacyTextFieldState legacyTextFieldState82 = legacyTextFieldState4;
                                                                    GapComposer gapComposer42 = gapComposer2;
                                                                    final Modifier companion22 = companionThen;
                                                                    final BringIntoViewRequesterImpl bringIntoViewRequesterImpl32 = bringIntoViewRequesterImpl;
                                                                    final Modifier companion32 = companionThen2;
                                                                    final boolean z192 = z14;
                                                                    Function2 function22 = new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda2
                                                                        @Override // kotlin.jvm.functions.Function2
                                                                        public final Object invoke(Object obj6, Object obj7) {
                                                                            Composer composer2 = (Composer) obj6;
                                                                            int iIntValue = ((Integer) obj7).intValue();
                                                                            GapComposer gapComposer5 = (GapComposer) composer2;
                                                                            if (gapComposer5.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                                                composableLambdaImpl.invoke((Object) Expect_jvmKt.rememberComposableLambda(-44346382, new Function2(legacyTextFieldState82, i2 ? 1 : 0, i, z192, z, textFieldScrollerPosition32, textFieldValue, visualTransformation, companion32, modifierDrawBehind2, modifierOnGloballyPositioned2, companion22, bringIntoViewRequesterImpl32, textFieldSelectionManager3, z13, z3, windowInfo3, coroutineScope32, function12, offsetMapping3, density3) { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda11
                                                                                    public final /* synthetic */ LegacyTextFieldState f$1;
                                                                                    public final /* synthetic */ Modifier f$10;
                                                                                    public final /* synthetic */ Modifier f$11;
                                                                                    public final /* synthetic */ Modifier f$12;
                                                                                    public final /* synthetic */ Modifier f$13;
                                                                                    public final /* synthetic */ BringIntoViewRequesterImpl f$14;
                                                                                    public final /* synthetic */ TextFieldSelectionManager f$15;
                                                                                    public final /* synthetic */ boolean f$16;
                                                                                    public final /* synthetic */ boolean f$17;
                                                                                    public final /* synthetic */ WindowInfo f$18;
                                                                                    public final /* synthetic */ CoroutineScope f$19;
                                                                                    public final /* synthetic */ boolean f$2;
                                                                                    public final /* synthetic */ Function1 f$20;
                                                                                    public final /* synthetic */ OffsetMapping f$21;
                                                                                    public final /* synthetic */ Density f$22;
                                                                                    public final /* synthetic */ int f$3;
                                                                                    public final /* synthetic */ boolean f$5;
                                                                                    public final /* synthetic */ TextFieldScrollerPosition f$6;
                                                                                    public final /* synthetic */ TextFieldValue f$7;
                                                                                    public final /* synthetic */ VisualTransformation f$8;

                                                                                    /* JADX WARN: Multi-variable type inference failed */
                                                                                    {
                                                                                        this.f$5 = z;
                                                                                        this.f$6 = textFieldScrollerPosition;
                                                                                        this.f$7 = textFieldValue;
                                                                                        this.f$8 = visualTransformation;
                                                                                        this.f$10 = modifier;
                                                                                        this.f$11 = modifier;
                                                                                        this.f$12 = modifier;
                                                                                        this.f$13 = modifier;
                                                                                        this.f$14 = bringIntoViewRequesterImpl;
                                                                                        this.f$15 = textFieldSelectionManager;
                                                                                        this.f$16 = z;
                                                                                        this.f$17 = z;
                                                                                        this.f$18 = windowInfo;
                                                                                        this.f$19 = coroutineScope;
                                                                                        this.f$20 = function1;
                                                                                        this.f$21 = offsetMapping;
                                                                                        this.f$22 = density;
                                                                                    }

                                                                                    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
                                                                                    @Override // kotlin.jvm.functions.Function2
                                                                                    /*
                                                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                                                    */
                                                                                    public final Object invoke(Object obj8, Object obj9) {
                                                                                        Modifier verticalScrollLayoutModifier;
                                                                                        Composer composer3 = (Composer) obj8;
                                                                                        int iIntValue2 = ((Integer) obj9).intValue();
                                                                                        GapComposer gapComposer6 = (GapComposer) composer3;
                                                                                        if (gapComposer6.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                                                            LegacyTextFieldState legacyTextFieldState9 = this.f$1;
                                                                                            float f = ((Dp) legacyTextFieldState9.heightForSingleLineField$delegate.getValue()).value;
                                                                                            Modifier modifierM146heightInVpY3zN4 = SizeKt.m146heightInVpY3zN4(Modifier.Companion.$$INSTANCE, f, Dp.m796equalsimpl0(f, CropImageView.DEFAULT_ASPECT_RATIO) ? Float.NaN : f);
                                                                                            boolean z20 = this.f$2;
                                                                                            int i22 = this.f$3;
                                                                                            BasicTextKt.validateMinMaxLines(z20 ? 1 : 0, i22);
                                                                                            TextStyle textStyle3 = this.f$0;
                                                                                            if ((!z20 || i22 != Integer.MAX_VALUE) && this.f$5) {
                                                                                                modifierM146heightInVpY3zN4 = modifierM146heightInVpY3zN4.then(new HeightInLinesElement(textStyle3, z20 ? 1 : 0, i22));
                                                                                            }
                                                                                            boolean zChangedInstance7 = gapComposer6.changedInstance(legacyTextFieldState9);
                                                                                            Object objRememberedValue19 = gapComposer6.rememberedValue();
                                                                                            if (!zChangedInstance7) {
                                                                                                Object obj10 = objRememberedValue19;
                                                                                                if (objRememberedValue19 == Composer.Companion.Empty) {
                                                                                                    SliderState$$ExternalSyntheticLambda0 sliderState$$ExternalSyntheticLambda0 = new SliderState$$ExternalSyntheticLambda0((byte) 13, legacyTextFieldState9);
                                                                                                    gapComposer6.updateRememberedValue(sliderState$$ExternalSyntheticLambda0);
                                                                                                    obj10 = sliderState$$ExternalSyntheticLambda0;
                                                                                                }
                                                                                                Function0 function0 = (Function0) obj10;
                                                                                                TextFieldScrollerPosition textFieldScrollerPosition4 = this.f$6;
                                                                                                Orientation orientation4 = (Orientation) textFieldScrollerPosition4.orientation$delegate.getValue();
                                                                                                TextFieldValue textFieldValue4 = this.f$7;
                                                                                                long j6 = textFieldValue4.selection;
                                                                                                int i23 = TextRange.$r8$clinit;
                                                                                                int iM744getMinimpl = (int) (j6 >> 32);
                                                                                                long j7 = textFieldScrollerPosition4.previousSelection;
                                                                                                if (iM744getMinimpl == ((int) (j7 >> 32)) && (iM744getMinimpl = (int) (j6 & 4294967295L)) == ((int) (j7 & 4294967295L))) {
                                                                                                    iM744getMinimpl = TextRange.m744getMinimpl(j6);
                                                                                                }
                                                                                                textFieldScrollerPosition4.previousSelection = textFieldValue4.selection;
                                                                                                TransformedText transformedTextFilterWithValidation2 = ValidatingOffsetMappingKt.filterWithValidation(this.f$8, textFieldValue4.annotatedString);
                                                                                                int iOrdinal = orientation4.ordinal();
                                                                                                if (iOrdinal == 0) {
                                                                                                    verticalScrollLayoutModifier = new VerticalScrollLayoutModifier(textFieldScrollerPosition4, iM744getMinimpl, transformedTextFilterWithValidation2, function0);
                                                                                                } else {
                                                                                                    if (iOrdinal != 1) {
                                                                                                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                                                                        return null;
                                                                                                    }
                                                                                                    verticalScrollLayoutModifier = new HorizontalScrollLayoutModifier(textFieldScrollerPosition4, iM744getMinimpl, transformedTextFilterWithValidation2, function0);
                                                                                                }
                                                                                                Modifier modifierThen42 = ClipKt.clipToBounds(OverscrollKt.overscroll(modifierM146heightInVpY3zN4)).then(verticalScrollLayoutModifier).then(this.f$10).then(this.f$11).then(new TextFieldSizeElement(textStyle3)).then(this.f$12).then(this.f$13);
                                                                                                BringIntoViewRequesterImpl bringIntoViewRequesterImpl4 = this.f$14;
                                                                                                IntMath.SimpleLayout(BringIntoViewRequesterKt__BringIntoViewRequesterKt.bringIntoViewRequester(modifierThen42, bringIntoViewRequesterImpl4), Expect_jvmKt.rememberComposableLambda(1412697320, new SegmentedButtonKt$$ExternalSyntheticLambda4(this.f$15, legacyTextFieldState9, this.f$16, this.f$17, this.f$18, this.f$19, this.f$20, textFieldValue4, this.f$21, this.f$22, bringIntoViewRequesterImpl4, i22), gapComposer6), gapComposer6, 48);
                                                                                            }
                                                                                        } else {
                                                                                            gapComposer6.skipToGroupEnd();
                                                                                        }
                                                                                        return Unit.INSTANCE;
                                                                                    }
                                                                                }, gapComposer5), (Object) gapComposer5, (Object) 6);
                                                                            } else {
                                                                                gapComposer5.skipToGroupEnd();
                                                                            }
                                                                            return Unit.INSTANCE;
                                                                        }
                                                                    };
                                                                    gapComposer = gapComposer42;
                                                                    CoreTextFieldRootBox(modifierAddTextContextMenuComponentsWithContext2, textFieldSelectionManager3, Expect_jvmKt.rememberComposableLambda(-814563849, function22, gapComposer), gapComposer, 384);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                zChangedInstance3 = gapComposer2.changedInstance(legacyTextFieldState4) | gapComposer2.changedInstance(textInputService4) | (i192 != 4) | ((i12 <= 32 && gapComposer2.changed(imeOptions)) || (i16 & 48) == 32);
                                                objRememberedValue7 = gapComposer2.rememberedValue();
                                                if (zChangedInstance3) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            imeOptions2 = imeOptions;
                        }
                        z8 = zChangedInstance5;
                        textInputService = textInputService5;
                        boolean z20 = (i16 & 48) != 32;
                        zChangedInstance = z8 | z20 | gapComposer2.changedInstance(offsetMapping6) | gapComposer2.changedInstance(coroutineScope2) | gapComposer2.changedInstance(bringIntoViewRequesterImpl2) | gapComposer2.changedInstance(textFieldSelectionManager4);
                        Object objRememberedValue172 = gapComposer2.rememberedValue();
                        if (zChangedInstance) {
                            obj4 = obj2;
                            i11 = i18;
                            focusOwner3 = focusOwner2;
                            undoManager2 = undoManager;
                            final ImeOptions imeOptions52 = imeOptions2;
                            final TextInputService textInputService62 = textInputService;
                            focusRequester2 = focusRequester;
                            obj3 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    TextLayoutResultProxy layoutResult;
                                    FocusStateImpl focusStateImpl = (FocusStateImpl) obj6;
                                    LegacyTextFieldState legacyTextFieldState63 = legacyTextFieldState5;
                                    boolean hasFocus = legacyTextFieldState63.getHasFocus();
                                    boolean zIsFocused = focusStateImpl.isFocused();
                                    Unit unit = Unit.INSTANCE;
                                    if (hasFocus != zIsFocused) {
                                        legacyTextFieldState63.hasFocus$delegate.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                                        boolean hasFocus2 = legacyTextFieldState63.getHasFocus();
                                        TextFieldValue textFieldValue4 = textFieldValue;
                                        OffsetMapping offsetMapping7 = offsetMapping6;
                                        if (hasFocus2 && z2 && !z3) {
                                            BasicTextKt.startInputSession(textInputService62, legacyTextFieldState63, textFieldValue4, imeOptions52, offsetMapping7);
                                        } else {
                                            BasicTextKt.endInputSession(legacyTextFieldState63);
                                        }
                                        if (focusStateImpl.isFocused() && (layoutResult = legacyTextFieldState63.getLayoutResult()) != null) {
                                            AwaitKt.launch$default(coroutineScope2, null, null, new RealImageLoader$execute$result$1((Object) bringIntoViewRequesterImpl2, (Object) textFieldValue4, (Object) legacyTextFieldState63, (Object) layoutResult, (Object) offsetMapping7, (Continuation) null, (byte) 4), 3);
                                        }
                                        if (!focusStateImpl.isFocused()) {
                                            textFieldSelectionManager4.m231deselect_kEHs6E$foundation(null);
                                        }
                                    }
                                    return unit;
                                }
                            };
                            offsetMapping2 = offsetMapping6;
                            bringIntoViewRequesterImpl = bringIntoViewRequesterImpl2;
                            coroutineScope = coroutineScope2;
                            textFieldValue2 = textFieldValue;
                            textFieldSelectionManager = textFieldSelectionManager4;
                            z9 = z2;
                            legacyTextFieldState2 = legacyTextFieldState5;
                            textInputService2 = textInputService62;
                            imeOptions3 = imeOptions52;
                            gapComposer2.updateRememberedValue(obj3);
                            Modifier.Companion companion4 = Modifier.Companion.$$INSTANCE;
                            Modifier modifierFocusable2 = ImageKt.focusable(FocusTraversalKt.onFocusChanged(FocusTraversalKt.focusRequester(companion4, focusRequester2), (Function1) obj3), z9, mutableInteractionSourceImpl);
                            if (z9) {
                                MutableState mutableStateRememberUpdatedState2 = Stack.rememberUpdatedState(Boolean.valueOf((z9 || z3) ? false : true), gapComposer2);
                                boolean zChanged62 = gapComposer2.changed(mutableStateRememberUpdatedState2) | gapComposer2.changedInstance(legacyTextFieldState2) | gapComposer2.changedInstance(textInputService2) | gapComposer2.changedInstance(textFieldSelectionManager);
                                if (i10 > 32) {
                                    textInputService3 = textInputService2;
                                    if ((i16 & 48) != 32) {
                                        z10 = true;
                                    }
                                    z11 = zChanged62 | z10;
                                    Object objRememberedValue1822 = gapComposer2.rememberedValue();
                                    if (z11) {
                                    }
                                }
                            }
                        }
                    } else {
                        Long l = undoManager.lastSnapshot;
                        if (jCurrentTimeMillis > (l != null ? l.longValue() : 0L) + 5000) {
                        }
                        objRememberedValue2 = gapComposer2.rememberedValue();
                        if (objRememberedValue2 == obj2) {
                        }
                        final CoroutineScope coroutineScope22 = (CoroutineScope) objRememberedValue2;
                        objRememberedValue3 = gapComposer2.rememberedValue();
                        if (objRememberedValue3 == obj2) {
                        }
                        final BringIntoViewRequesterImpl bringIntoViewRequesterImpl22 = (BringIntoViewRequesterImpl) objRememberedValue3;
                        objRememberedValue4 = gapComposer2.rememberedValue();
                        if (objRememberedValue4 == obj2) {
                        }
                        final TextFieldSelectionManager textFieldSelectionManager42 = (TextFieldSelectionManager) objRememberedValue4;
                        final OffsetMapping offsetMapping62 = offsetMapping;
                        textFieldSelectionManager42.offsetMapping = offsetMapping62;
                        textFieldSelectionManager42.visualTransformation = visualTransformation;
                        textFieldSelectionManager42.onValueChange = legacyTextFieldState5.onValueChange;
                        textFieldSelectionManager42.state = legacyTextFieldState5;
                        textFieldSelectionManager42.valueState.setValue(textFieldValue);
                        textFieldSelectionManager42.latestSelection = new TextRange(j4);
                        textFieldSelectionManager42.clipboard = (Clipboard) gapComposer2.consume(CompositionLocalsKt.LocalClipboard);
                        textFieldSelectionManager42.coroutineScope = coroutineScope22;
                        textFieldSelectionManager42.hapticFeedBack = (HapticFeedback) gapComposer2.consume(CompositionLocalsKt.LocalHapticFeedback);
                        textFieldSelectionManager42.focusRequester = focusRequester4;
                        final boolean z162 = !z3;
                        textFieldSelectionManager42.editable$delegate.setValue(Boolean.valueOf(z162));
                        textFieldSelectionManager42.enabled$delegate.setValue(Boolean.valueOf(z2));
                        gapComposer2.startReplaceGroup(1966756105);
                        LocaleList localeList2 = textStyle.spanStyle.localeList;
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = PlatformSelectionBehaviors_androidKt.LocalTextClassifierCoroutineContext;
                        gapComposer2.startReplaceGroup(430530635);
                        if (Build.VERSION.SDK_INT >= 28) {
                        }
                        textFieldSelectionManager42.platformSelectionBehaviors = platformSelectionBehaviors;
                        gapComposer2.end(z7);
                        legacyTextFieldState5.getHasFocus();
                        int i162 = i9;
                        int i172 = i162 & 7168;
                        int i182 = i7;
                        boolean zChangedInstance52 = gapComposer2.changedInstance(legacyTextFieldState5) | (i172 != 2048) | ((i162 & i8) != 16384) | gapComposer2.changedInstance(textInputService5) | (i182 != 4);
                        i10 = (i162 & 112) ^ 48;
                        if (i10 <= 32) {
                        }
                        z8 = zChangedInstance52;
                        textInputService = textInputService5;
                        if ((i162 & 48) != 32) {
                        }
                        zChangedInstance = z8 | z20 | gapComposer2.changedInstance(offsetMapping62) | gapComposer2.changedInstance(coroutineScope22) | gapComposer2.changedInstance(bringIntoViewRequesterImpl22) | gapComposer2.changedInstance(textFieldSelectionManager42);
                        Object objRememberedValue1722 = gapComposer2.rememberedValue();
                        if (zChangedInstance) {
                        }
                    }
                }
                focusOwner2 = focusOwner;
                if (z5) {
                    LongArrayQueue longArrayQueue22 = (LongArrayQueue) callbackWrapper2.mExecutor;
                    longArrayQueue22.size = -1;
                    longArrayQueue22.wrapAroundMask = -1;
                    textFieldValueM762copy3r_uNRQ$default = TextFieldValue.m762copy3r_uNRQ$default(textFieldValue, null, 0L, 3);
                    TextFieldValue textFieldValue32 = (TextFieldValue) callbackWrapper2.mCallback;
                    callbackWrapper2.mCallback = textFieldValueM762copy3r_uNRQ$default;
                    if (textInputSession != null) {
                    }
                    objRememberedValue = gapComposer2.rememberedValue();
                    obj2 = obj;
                    if (objRememberedValue == obj2) {
                    }
                    undoManager = (UndoManager) objRememberedValue;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (undoManager.forceNextSnapshot) {
                    }
                }
            }
            z6 = false;
            if (textRange2 != null) {
            }
            focusOwner2 = focusOwner;
            if (z5) {
            }
        } else {
            gapComposer = gapComposer3;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(i3 | 1);
                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(i4);
                    TextFieldValue textFieldValue4 = textFieldValue;
                    Function1 function13 = function1;
                    Modifier modifier3 = modifier;
                    TextStyle textStyle3 = textStyle;
                    VisualTransformation visualTransformation2 = visualTransformation;
                    Function1 function14 = function12;
                    MutableInteractionSourceImpl mutableInteractionSourceImpl3 = mutableInteractionSourceImpl;
                    SolidColor solidColor3 = solidColor;
                    boolean z21 = z;
                    int i22 = i;
                    boolean z22 = i2;
                    ImeOptions imeOptions7 = imeOptions;
                    KeyboardActions keyboardActions2 = keyboardActions;
                    boolean z23 = z2;
                    boolean z24 = z3;
                    ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                    BasicTextKt.CoreTextField(textFieldValue4, function13, modifier3, textStyle3, visualTransformation2, function14, mutableInteractionSourceImpl3, solidColor3, z21, i22, z22 ? 1 : 0, imeOptions7, keyboardActions2, z23, z24, composableLambdaImpl2, (Composer) obj6, iUpdateChangedFlags, iUpdateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void CoreTextFieldRootBox(Modifier modifier, TextFieldSelectionManager textFieldSelectionManager, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(2036174316);
        int i2 = (gapComposer.changed(modifier) ? 4 : 2) | i | (gapComposer.changedInstance(textFieldSelectionManager) ? 32 : 16);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifier);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(LayoutNode.Constructor);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            ContextMenuArea(textFieldSelectionManager, composableLambdaImpl, gapComposer, (i2 >> 3) & 126);
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda9((byte) 2, i, modifier, textFieldSelectionManager, composableLambdaImpl);
        }
    }

    /* renamed from: CursorHandle-USBMPiE, reason: not valid java name */
    public static final void m189CursorHandleUSBMPiE(OffsetProvider offsetProvider, Modifier modifier, long j, Composer composer, int i) {
        int i2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1776202187);
        int i3 = (gapComposer.changed(offsetProvider) ? 4 : 2) | i | (gapComposer.changed(modifier) ? 32 : 16) | 128;
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 147) != 146)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                i2 = i3 & (-897);
                j = 9205357640488583168L;
            } else {
                gapComposer.skipToGroupEnd();
                i2 = i3 & (-897);
            }
            gapComposer.endDefaults();
            int i4 = i2 & 14;
            boolean z = i4 == 4;
            Object objRememberedValue = gapComposer.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new ScrollState$$ExternalSyntheticLambda0((byte) 21, offsetProvider);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            FileSystemsKt.HandlePopup(offsetProvider, Alignment.Companion.TopCenter, Expect_jvmKt.rememberComposableLambda(-1653527038, new AuralysBrandKt$$ExternalSyntheticLambda6(j, SemanticsModifierKt.semantics(modifier, false, (Function1) objRememberedValue)), gapComposer), gapComposer, i4 | 432);
        } else {
            gapComposer.skipToGroupEnd();
        }
        long j2 = j;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ButtonKt$$ExternalSyntheticLambda4(offsetProvider, modifier, j2, i, (byte) 1);
        }
    }

    public static final void DefaultCursorHandle(Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (gapComposer.changed(modifier) ? 4 : 2) | i;
        }
        byte b = 1;
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                modifier = Modifier.Companion.$$INSTANCE;
            }
            OffsetKt.Spacer(gapComposer, ClipKt.drawWithCache(SizeKt.m152sizeVpY3zN4(modifier, 20.710678f, 25.0f), new InnerTube$$ExternalSyntheticLambda2(((TextSelectionColors) gapComposer.consume(TextSelectionColorsKt.LocalTextSelectionColors)).handleColor, b)));
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new StringsKt__StringsKt$$ExternalSyntheticLambda1(modifier, i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0201  */
    /* renamed from: LayoutWithLinksAndInlineContent-11Od_4g, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m190LayoutWithLinksAndInlineContent11Od_4g(final Modifier modifier, AnnotatedString annotatedString, final Function1 function1, final boolean z, final Map map, final TextStyle textStyle, final int i, final boolean z2, final int i2, final int i3, final FontFamily.Resolver resolver, final Function1 function12, Composer composer, final int i4, final int i5) {
        int i6;
        int i7;
        TextLinkScope textLinkScope;
        Function0 function0;
        TextLinkScope textLinkScope2;
        Pair pair;
        MutableState mutableState;
        MutableState mutableState2;
        Function1 function13;
        Object textMeasurePolicy;
        boolean z3;
        boolean z4;
        Object obj;
        final AnnotatedString annotatedString2 = annotatedString;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-2118572703);
        if ((i4 & 6) == 0) {
            i6 = (gapComposer.changed(modifier) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= gapComposer.changed(annotatedString2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= gapComposer.changedInstance(function1) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= gapComposer.changed(z) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= gapComposer.changedInstance(map) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= gapComposer.changed(textStyle) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= gapComposer.changed(i) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= gapComposer.changed(z2) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= gapComposer.changed(i2) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= gapComposer.changed(i3) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | (gapComposer.changedInstance(resolver) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= gapComposer.changedInstance(null) ? 32 : 16;
        }
        int i8 = i6;
        if ((i5 & 384) == 0) {
            i7 |= gapComposer.changedInstance(null) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= gapComposer.changedInstance(function12) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= (32768 & i5) == 0 ? gapComposer.changed((Object) null) : gapComposer.changedInstance(null) ? 16384 : 8192;
        }
        if (gapComposer.shouldExecute(i8 & 1, ((i8 & 306783379) == 306783378 && (i7 & 9363) == 9362) ? false : true)) {
            boolean zHasLinks = MathKt.hasLinks(annotatedString2);
            Object obj2 = Composer.Companion.Empty;
            if (zHasLinks) {
                gapComposer.startReplaceGroup(145641571);
                boolean z5 = (i8 & 112) == 32;
                Object objRememberedValue = gapComposer.rememberedValue();
                Object obj3 = objRememberedValue;
                if (z5 || objRememberedValue == obj2) {
                    Object textLinkScope3 = new TextLinkScope(annotatedString2);
                    gapComposer.updateRememberedValue(textLinkScope3);
                    obj3 = textLinkScope3;
                }
                textLinkScope = (TextLinkScope) obj3;
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(145707228);
                gapComposer.end(false);
                textLinkScope = null;
            }
            if (MathKt.hasLinks(annotatedString2)) {
                gapComposer.startReplaceGroup(145905443);
                boolean zChanged = ((i8 & 112) == 32) | gapComposer.changed(textLinkScope);
                Object objRememberedValue2 = gapComposer.rememberedValue();
                Object obj4 = objRememberedValue2;
                if (zChanged || objRememberedValue2 == obj2) {
                    Object recomposer$$ExternalSyntheticLambda6 = new Recomposer$$ExternalSyntheticLambda6((Object) textLinkScope, (Object) annotatedString2, (byte) 10);
                    gapComposer.updateRememberedValue(recomposer$$ExternalSyntheticLambda6);
                    obj4 = recomposer$$ExternalSyntheticLambda6;
                }
                function0 = (Function0) obj4;
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(146002721);
                boolean z6 = (i8 & 112) == 32;
                Object objRememberedValue3 = gapComposer.rememberedValue();
                Object obj5 = objRememberedValue3;
                if (z6 || objRememberedValue3 == obj2) {
                    Object sliderState$$ExternalSyntheticLambda0 = new SliderState$$ExternalSyntheticLambda0((byte) 12, annotatedString2);
                    gapComposer.updateRememberedValue(sliderState$$ExternalSyntheticLambda0);
                    obj5 = sliderState$$ExternalSyntheticLambda0;
                }
                function0 = (Function0) obj5;
                gapComposer.end(false);
            }
            if (!z) {
                textLinkScope2 = textLinkScope;
                mutableState = null;
                pair = new Pair(null, null);
            } else if (map != null) {
                Pair pair2 = AnnotatedStringResolveInlineContentKt.EmptyInlineContent;
                if (map.isEmpty()) {
                    textLinkScope2 = textLinkScope;
                    pair = AnnotatedStringResolveInlineContentKt.EmptyInlineContent;
                } else {
                    textLinkScope2 = textLinkScope;
                    List stringAnnotations = annotatedString2.getStringAnnotations(0, annotatedString2.text.length(), "androidx.compose.foundation.text.inlineContent");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = stringAnnotations.size();
                    int i9 = 0;
                    while (i9 < size) {
                        List list = stringAnnotations;
                        if (map.get(((AnnotatedString.Range) stringAnnotations.get(i9)).item) != null) {
                            PathKt$$ExternalSyntheticBUOutline0.m();
                            return;
                        } else {
                            i9++;
                            stringAnnotations = list;
                        }
                    }
                    pair = new Pair(arrayList, arrayList2);
                }
                mutableState = null;
            }
            List list2 = (List) pair.first;
            List list3 = (List) pair.second;
            if (z) {
                gapComposer.startReplaceGroup(146318828);
                Object objRememberedValue4 = gapComposer.rememberedValue();
                Object obj6 = objRememberedValue4;
                if (objRememberedValue4 == obj2) {
                    Object objMutableStateOf$default = Stack.mutableStateOf$default(mutableState);
                    gapComposer.updateRememberedValue(objMutableStateOf$default);
                    obj6 = objMutableStateOf$default;
                }
                mutableState2 = (MutableState) obj6;
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(146406588);
                gapComposer.end(false);
                mutableState2 = mutableState;
            }
            if (z) {
                gapComposer.startReplaceGroup(146499837);
                boolean zChanged2 = gapComposer.changed(mutableState2);
                Object objRememberedValue5 = gapComposer.rememberedValue();
                Object obj7 = objRememberedValue5;
                if (zChanged2 || objRememberedValue5 == obj2) {
                    Object tooltipKt$$ExternalSyntheticLambda5 = new TooltipKt$$ExternalSyntheticLambda5(mutableState2, (byte) 4);
                    gapComposer.updateRememberedValue(tooltipKt$$ExternalSyntheticLambda5);
                    obj7 = tooltipKt$$ExternalSyntheticLambda5;
                }
                gapComposer.end(false);
                function13 = (Function1) obj7;
            } else {
                gapComposer.startReplaceGroup(146571260);
                gapComposer.end(false);
                function13 = null;
            }
            int i10 = (i8 >> 3) & 14;
            MutableState mutableState3 = mutableState2;
            TextLinkScope textLinkScope4 = textLinkScope2;
            BasicText_androidKt.BackgroundTextMeasurement(annotatedString, textStyle, resolver, list2, z2, gapComposer);
            annotatedString2 = annotatedString;
            AnnotatedString annotatedString3 = (AnnotatedString) function0.invoke();
            boolean zChangedInstance = gapComposer.changedInstance(textLinkScope4) | ((i8 & 896) == 256);
            Object objRememberedValue6 = gapComposer.rememberedValue();
            Object obj8 = objRememberedValue6;
            if (zChangedInstance || objRememberedValue6 == obj2) {
                Object basicTextKt$$ExternalSyntheticLambda5 = new BasicTextKt$$ExternalSyntheticLambda5(textLinkScope4, function1, (byte) 0);
                gapComposer.updateRememberedValue(basicTextKt$$ExternalSyntheticLambda5);
                obj8 = basicTextKt$$ExternalSyntheticLambda5;
            }
            Modifier modifierM193textModifierCL7eQgs = m193textModifierCL7eQgs(modifier, annotatedString3, textStyle, (Function1) obj8, i, z2, i2, i3, resolver, list2, function13, function12);
            if (z) {
                gapComposer.startReplaceGroup(147956465);
                boolean zChangedInstance2 = gapComposer.changedInstance(textLinkScope4);
                Object objRememberedValue7 = gapComposer.rememberedValue();
                Object obj9 = objRememberedValue7;
                if (zChangedInstance2 || objRememberedValue7 == obj2) {
                    Object basicTextKt$$ExternalSyntheticLambda6 = new BasicTextKt$$ExternalSyntheticLambda6(textLinkScope4, (byte) 1);
                    gapComposer.updateRememberedValue(basicTextKt$$ExternalSyntheticLambda6);
                    obj9 = basicTextKt$$ExternalSyntheticLambda6;
                }
                Function0 function02 = (Function0) obj9;
                boolean zChanged3 = gapComposer.changed(mutableState3);
                Object objRememberedValue8 = gapComposer.rememberedValue();
                Object obj10 = objRememberedValue8;
                if (zChanged3 || objRememberedValue8 == obj2) {
                    Object mainActivity$$ExternalSyntheticLambda29 = new MainActivity$$ExternalSyntheticLambda29(mutableState3, (byte) 4);
                    gapComposer.updateRememberedValue(mainActivity$$ExternalSyntheticLambda29);
                    obj10 = mainActivity$$ExternalSyntheticLambda29;
                }
                textMeasurePolicy = new TextMeasurePolicy(function02, (Function0) obj10, (byte) 0);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(147779703);
                boolean zChangedInstance3 = gapComposer.changedInstance(textLinkScope4);
                Object objRememberedValue9 = gapComposer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue9 == obj2) {
                    z4 = false;
                    Object basicTextKt$$ExternalSyntheticLambda62 = new BasicTextKt$$ExternalSyntheticLambda6(textLinkScope4, false ? 1 : 0);
                    gapComposer.updateRememberedValue(basicTextKt$$ExternalSyntheticLambda62);
                    obj = basicTextKt$$ExternalSyntheticLambda62;
                } else {
                    z4 = false;
                    obj = objRememberedValue9;
                }
                textMeasurePolicy = new SliderKt$SliderImpl$3$1((Function0) obj);
                gapComposer.end(z4);
            }
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM193textModifierCL7eQgs);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(LayoutNode.Constructor);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, textMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            if (textLinkScope4 == null) {
                gapComposer.startReplaceGroup(-433557001);
                z3 = false;
            } else {
                z3 = false;
                gapComposer.startReplaceGroup(-291080374);
                textLinkScope4.LinksComposables(0, gapComposer);
            }
            gapComposer.end(z3);
            if (list3 == null) {
                gapComposer.startReplaceGroup(-433506223);
            } else {
                gapComposer.startReplaceGroup(-433506222);
                AnnotatedStringResolveInlineContentKt.InlineChildren(annotatedString2, list3, gapComposer, i10);
            }
            gapComposer.end(z3);
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.text.BasicTextKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj11, Object obj12) {
                    ((Integer) obj12).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(i4 | 1);
                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(i5);
                    BasicTextKt.m190LayoutWithLinksAndInlineContent11Od_4g(modifier, annotatedString2, function1, z, map, textStyle, i, z2, i2, i3, resolver, function12, (Composer) obj11, iUpdateChangedFlags, iUpdateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void SelectionToolbarAndHandles(TextFieldSelectionManager textFieldSelectionManager, boolean z, Composer composer, int i) {
        TextLayoutResultProxy layoutResult;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(626339208);
        int i2 = (gapComposer.changedInstance(textFieldSelectionManager) ? 4 : 2) | i | (gapComposer.changed(z) ? 32 : 16);
        if (!gapComposer.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            gapComposer.skipToGroupEnd();
        } else if (z) {
            gapComposer.startReplaceGroup(1530097388);
            LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
            TextLayoutResult textLayoutResult = null;
            if (legacyTextFieldState != null && (layoutResult = legacyTextFieldState.getLayoutResult()) != null) {
                TextLayoutResult textLayoutResult2 = layoutResult.value;
                LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
                if (!(legacyTextFieldState2 != null ? legacyTextFieldState2.isLayoutResultStale : true)) {
                    textLayoutResult = textLayoutResult2;
                }
            }
            if (textLayoutResult == null) {
                gapComposer.startReplaceGroup(1530097387);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(1530097388);
                if (TextRange.m741getCollapsedimpl(textFieldSelectionManager.getValue$foundation().selection)) {
                    gapComposer.startReplaceGroup(2110860558);
                    gapComposer.end(false);
                } else {
                    gapComposer.startReplaceGroup(2109807302);
                    int iOriginalToTransformed = textFieldSelectionManager.offsetMapping.originalToTransformed((int) (textFieldSelectionManager.getValue$foundation().selection >> 32));
                    int iOriginalToTransformed2 = textFieldSelectionManager.offsetMapping.originalToTransformed((int) (textFieldSelectionManager.getValue$foundation().selection & 4294967295L));
                    ResolvedTextDirection bidiRunDirection = textLayoutResult.getBidiRunDirection(iOriginalToTransformed);
                    ResolvedTextDirection bidiRunDirection2 = textLayoutResult.getBidiRunDirection(Math.max(iOriginalToTransformed2 - 1, 0));
                    LegacyTextFieldState legacyTextFieldState3 = textFieldSelectionManager.state;
                    if (legacyTextFieldState3 == null || !((Boolean) legacyTextFieldState3.showSelectionHandleStart$delegate.getValue()).booleanValue()) {
                        gapComposer.startReplaceGroup(2110490542);
                        gapComposer.end(false);
                    } else {
                        gapComposer.startReplaceGroup(2110225306);
                        MathKt.TextFieldSelectionHandle(true, bidiRunDirection, textFieldSelectionManager, gapComposer, ((i2 << 6) & 896) | 6);
                        gapComposer.end(false);
                    }
                    LegacyTextFieldState legacyTextFieldState4 = textFieldSelectionManager.state;
                    if (legacyTextFieldState4 == null || !((Boolean) legacyTextFieldState4.showSelectionHandleEnd$delegate.getValue()).booleanValue()) {
                        gapComposer.startReplaceGroup(2110838734);
                        gapComposer.end(false);
                    } else {
                        gapComposer.startReplaceGroup(2110574459);
                        MathKt.TextFieldSelectionHandle(false, bidiRunDirection2, textFieldSelectionManager, gapComposer, ((i2 << 6) & 896) | 6);
                        gapComposer.end(false);
                    }
                    gapComposer.end(false);
                }
                LegacyTextFieldState legacyTextFieldState5 = textFieldSelectionManager.state;
                if (legacyTextFieldState5 != null) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = legacyTextFieldState5.showFloatingToolbar$delegate;
                    if (!Intrinsics.areEqual(textFieldSelectionManager.oldValue.annotatedString.text, textFieldSelectionManager.getValue$foundation().annotatedString.text)) {
                        parcelableSnapshotMutableState.setValue(Boolean.FALSE);
                    }
                    if (legacyTextFieldState5.getHasFocus()) {
                        if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
                            textFieldSelectionManager.showSelectionToolbar$foundation();
                        } else {
                            textFieldSelectionManager.hideSelectionToolbar$foundation();
                        }
                    }
                }
                gapComposer.end(false);
            }
            gapComposer.end(false);
        } else {
            gapComposer.startReplaceGroup(1989076778);
            gapComposer.end(false);
            textFieldSelectionManager.hideSelectionToolbar$foundation();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new StringsKt__StringsKt$$ExternalSyntheticLambda1(textFieldSelectionManager, z, i);
        }
    }

    public static final void TextFieldCursorHandle(final TextFieldSelectionManager textFieldSelectionManager, Composer composer, int i) {
        AnnotatedString transformedText$foundation;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1436003720);
        byte b = 2;
        int i2 = (gapComposer.changedInstance(textFieldSelectionManager) ? 4 : 2) | i;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 3) != 2)) {
            LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
            if (legacyTextFieldState == null || !((Boolean) legacyTextFieldState.showCursorHandle$delegate.getValue()).booleanValue() || (transformedText$foundation = textFieldSelectionManager.getTransformedText$foundation()) == null || transformedText$foundation.text.length() <= 0) {
                gapComposer.startReplaceGroup(-2111042550);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(-2112351432);
                boolean zChanged = gapComposer.changed(textFieldSelectionManager);
                Object objRememberedValue = gapComposer.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                if (zChanged || objRememberedValue == neverEqualPolicy) {
                    objRememberedValue = new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$cursorDragObserver$1
                        @Override // androidx.compose.foundation.text.TextDragObserver
                        /* renamed from: onDrag-k-4lQ0M */
                        public final void mo201onDragk4lQ0M(long j) {
                            TextLayoutResultProxy layoutResult;
                            HapticFeedback hapticFeedback;
                            TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                            textFieldSelectionManager2.dragTotalDistance = Offset.m439plusMKHz9U(textFieldSelectionManager2.dragTotalDistance, j);
                            LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager2.state;
                            if (legacyTextFieldState2 == null || (layoutResult = legacyTextFieldState2.getLayoutResult()) == null) {
                                return;
                            }
                            textFieldSelectionManager2.m235setCurrentDragPosition_kEHs6E(new Offset(Offset.m439plusMKHz9U(textFieldSelectionManager2.dragBeginPosition, textFieldSelectionManager2.dragTotalDistance)));
                            OffsetMapping offsetMapping = textFieldSelectionManager2.offsetMapping;
                            Offset offsetM232getCurrentDragPosition_m7T9E = textFieldSelectionManager2.m232getCurrentDragPosition_m7T9E();
                            offsetM232getCurrentDragPosition_m7T9E.getClass();
                            int iTransformedToOriginal = offsetMapping.transformedToOriginal(layoutResult.m204getOffsetForPosition3MmeM6k(offsetM232getCurrentDragPosition_m7T9E.packedValue, true));
                            long jTextRange = TextRangeKt.TextRange(iTransformedToOriginal, iTransformedToOriginal);
                            if (TextRange.m740equalsimpl0(jTextRange, textFieldSelectionManager2.getValue$foundation().selection)) {
                                return;
                            }
                            LegacyTextFieldState legacyTextFieldState3 = textFieldSelectionManager2.state;
                            if ((legacyTextFieldState3 == null || ((Boolean) legacyTextFieldState3.isInTouchMode$delegate.getValue()).booleanValue()) && (hapticFeedback = textFieldSelectionManager2.hapticFeedBack) != null) {
                                ((PlatformHapticFeedback) hapticFeedback).m578performHapticFeedbackCdsT49E(9);
                            }
                            textFieldSelectionManager2.onValueChange.invoke(TextFieldSelectionManager.m230createTextFieldValueFDrldGo(textFieldSelectionManager2.getValue$foundation().annotatedString, jTextRange));
                            textFieldSelectionManager2.latestSelection = new TextRange(jTextRange);
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        /* renamed from: onStart-3MmeM6k */
                        public final void mo202onStart3MmeM6k(long j, MarqueeSpacing$Companion$$ExternalSyntheticLambda0 marqueeSpacing$Companion$$ExternalSyntheticLambda0) {
                            TextLayoutResultProxy layoutResult;
                            TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                            long jM229getAdjustedCoordinatesk4lQ0M = SelectionHandlesKt.m229getAdjustedCoordinatesk4lQ0M(textFieldSelectionManager2.m233getHandlePositiontuRUvjQ$foundation(true));
                            LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager2.state;
                            if (legacyTextFieldState2 == null || (layoutResult = legacyTextFieldState2.getLayoutResult()) == null) {
                                return;
                            }
                            long jM207translateInnerToDecorationCoordinatesMKHz9U$foundation = layoutResult.m207translateInnerToDecorationCoordinatesMKHz9U$foundation(jM229getAdjustedCoordinatesk4lQ0M);
                            textFieldSelectionManager2.dragBeginPosition = jM207translateInnerToDecorationCoordinatesMKHz9U$foundation;
                            textFieldSelectionManager2.m235setCurrentDragPosition_kEHs6E(new Offset(jM207translateInnerToDecorationCoordinatesMKHz9U$foundation));
                            textFieldSelectionManager2.dragTotalDistance = 0L;
                            textFieldSelectionManager2.setDraggingHandle(Handle.Cursor);
                            textFieldSelectionManager2.updateFloatingToolbar(false);
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void onStop() {
                            TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                            textFieldSelectionManager2.setDraggingHandle(null);
                            textFieldSelectionManager2.m235setCurrentDragPosition_kEHs6E(null);
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void onUp() {
                            TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                            textFieldSelectionManager2.setDraggingHandle(null);
                            textFieldSelectionManager2.m235setCurrentDragPosition_kEHs6E(null);
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void onCancel() {
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        /* renamed from: onDown-k-4lQ0M */
                        public final void mo200onDownk4lQ0M() {
                        }
                    };
                    gapComposer.updateRememberedValue(objRememberedValue);
                }
                TextDragObserver textDragObserver = (TextDragObserver) objRememberedValue;
                Density density = (Density) gapComposer.consume(CompositionLocalsKt.LocalDensity);
                OffsetMapping offsetMapping = textFieldSelectionManager.offsetMapping;
                long j = textFieldSelectionManager.getValue$foundation().selection;
                int i3 = TextRange.$r8$clinit;
                int iOriginalToTransformed = offsetMapping.originalToTransformed((int) (j >> 32));
                LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
                TextLayoutResultProxy layoutResult = legacyTextFieldState2 != null ? legacyTextFieldState2.getLayoutResult() : null;
                layoutResult.getClass();
                TextLayoutResult textLayoutResult = layoutResult.value;
                Rect cursorRect = textLayoutResult.getCursorRect(UuidKt.coerceIn(iOriginalToTransformed, 0, textLayoutResult.layoutInput.text.text.length()));
                final long jFloatToRawIntBits = (Float.floatToRawIntBits((density.mo81toPx0680j_4(2.0f) / 2.0f) + cursorRect.left) << 32) | (Float.floatToRawIntBits(cursorRect.bottom) & 4294967295L);
                boolean zChanged2 = gapComposer.changed(jFloatToRawIntBits);
                Object objRememberedValue2 = gapComposer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                    objRememberedValue2 = new OffsetProvider() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$1$1
                        @Override // androidx.compose.foundation.text.selection.OffsetProvider
                        /* renamed from: provide-F1C5BW0, reason: not valid java name */
                        public final long mo194provideF1C5BW0() {
                            return jFloatToRawIntBits;
                        }
                    };
                    gapComposer.updateRememberedValue(objRememberedValue2);
                }
                OffsetProvider offsetProvider = (OffsetProvider) objRememberedValue2;
                boolean zChangedInstance = gapComposer.changedInstance(textDragObserver) | gapComposer.changedInstance(textFieldSelectionManager);
                Object objRememberedValue3 = gapComposer.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == neverEqualPolicy) {
                    objRememberedValue3 = new BottomSheetKt$BottomSheet$3$1(textDragObserver, textFieldSelectionManager, b);
                    gapComposer.updateRememberedValue(objRememberedValue3);
                }
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(Modifier.Companion.$$INSTANCE, textDragObserver, (PointerInputEventHandler) objRememberedValue3);
                boolean zChanged3 = gapComposer.changed(jFloatToRawIntBits);
                Object objRememberedValue4 = gapComposer.rememberedValue();
                if (zChanged3 || objRememberedValue4 == neverEqualPolicy) {
                    objRememberedValue4 = new InnerTube$$ExternalSyntheticLambda2(jFloatToRawIntBits, b);
                    gapComposer.updateRememberedValue(objRememberedValue4);
                }
                m189CursorHandleUSBMPiE(offsetProvider, SemanticsModifierKt.semantics(modifierPointerInput, false, (Function1) objRememberedValue4), 0L, gapComposer, 0);
                gapComposer.end(false);
            }
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ComposerKt$$ExternalSyntheticLambda0(textFieldSelectionManager, i, (byte) 7);
        }
    }

    public static final int ceilToIntPx(float f) {
        return Math.round((float) Math.ceil(f));
    }

    public static final int computeHeightFromThreeLines(float f, float f2, float f3, int i, int i2) {
        if (i == i2) {
            return -1;
        }
        int i3 = i - 2;
        if (i3 < 0) {
            i3 = 0;
        }
        return MathKt.roundToInt((f3 * (i - 1 <= 1 ? r3 : 1)) + (f2 * i3) + f);
    }

    public static final void endInputSession(LegacyTextFieldState legacyTextFieldState) {
        TextInputSession textInputSession = legacyTextFieldState.inputSession;
        if (textInputSession != null) {
            legacyTextFieldState.onValueChange.invoke(TextFieldValue.m762copy3r_uNRQ$default((TextFieldValue) legacyTextFieldState.processor.mCallback, null, 0L, 3));
            TextInputService textInputService = textInputSession.textInputService;
            AtomicReference atomicReference = textInputService._currentInputSession;
            while (true) {
                if (atomicReference.compareAndSet(textInputSession, null)) {
                    textInputService.platformTextInputService.stopInput();
                    break;
                } else if (atomicReference.get() != textInputSession) {
                    break;
                }
            }
        }
        legacyTextFieldState.inputSession = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int findFollowingBreak(int i, String str) {
        String str2;
        int spanEnd;
        EmojiCompat emojiCompatIfLoaded = getEmojiCompatIfLoaded();
        Integer num = null;
        if (emojiCompatIfLoaded != null) {
            DatabaseDao_Impl.AnonymousClass17.checkState("Not initialized yet", emojiCompatIfLoaded.getLoadState() == 1);
            DatabaseDao_Impl.AnonymousClass17.checkNotNull(str, "charSequence cannot be null");
            EmojiProcessor emojiProcessor = emojiCompatIfLoaded.mHelper.mProcessor;
            emojiProcessor.getClass();
            if (i < 0 || i >= str.length()) {
                str2 = str;
                spanEnd = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                TypefaceEmojiSpan[] typefaceEmojiSpanArr = (TypefaceEmojiSpan[]) spanned.getSpans(i, i + 1, TypefaceEmojiSpan.class);
                if (typefaceEmojiSpanArr.length > 0) {
                    spanEnd = spanned.getSpanEnd(typefaceEmojiSpanArr[0]);
                    str2 = str;
                } else {
                    str2 = str;
                    spanEnd = ((EmojiProcessor.EmojiProcessLookupCallback) emojiProcessor.process(str2, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new EmojiProcessor.EmojiProcessLookupCallback(i))).end;
                }
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            if (spanEnd != -1) {
                num = numValueOf;
            }
        } else {
            str2 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str2);
        return characterInstance.following(i);
    }

    public static final int findParagraphEnd(CharSequence charSequence, int i) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    public static final int findParagraphStart(CharSequence charSequence, int i) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }

    public static final int findPrecedingBreak(int i, String str) {
        EmojiCompat emojiCompatIfLoaded = getEmojiCompatIfLoaded();
        Integer num = null;
        if (emojiCompatIfLoaded != null) {
            Integer numValueOf = Integer.valueOf(emojiCompatIfLoaded.getEmojiStart(str, Math.max(0, i - 1)));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    public static final Rect getCursorRectInScroller(Placeable.PlacementScope placementScope, int i, TransformedText transformedText, TextLayoutResult textLayoutResult, boolean z, int i2) {
        Rect cursorRect = textLayoutResult != null ? textLayoutResult.getCursorRect(transformedText.offsetMapping.originalToTransformed(i)) : Rect.Zero;
        int iMo75roundToPx0680j_4 = placementScope.mo75roundToPx0680j_4(2.0f);
        float f = cursorRect.left;
        return Rect.copy$default(cursorRect, z ? (i2 - f) - iMo75roundToPx0680j_4 : f, z ? i2 - f : iMo75roundToPx0680j_4 + f, 10);
    }

    public static final EmojiCompat getEmojiCompatIfLoaded() {
        if (!EmojiCompat.isConfigured()) {
            return null;
        }
        EmojiCompat emojiCompat = EmojiCompat.get();
        if (emojiCompat.getLoadState() == 1) {
            return emojiCompat;
        }
        return null;
    }

    /* renamed from: getModifiers-ZmokQxo, reason: not valid java name */
    public static final int m191getModifiersZmokQxo(KeyEvent keyEvent) {
        return (keyEvent.isAltPressed() ? 1 : 0) | (keyEvent.isCtrlPressed() ? 2 : 0) | (keyEvent.isMetaPressed() ? 4 : 0) | (keyEvent.isShiftPressed() ? 8 : 0);
    }

    /* renamed from: isKeyCode-YhN2O0w, reason: not valid java name */
    public static final boolean m192isKeyCodeYhN2O0w(int i, KeyEvent keyEvent) {
        return ((int) (Key.m580getKeyZmokQxo(keyEvent) >> 32)) == i;
    }

    public static final ArrayList measureWithTextRangeMeasureConstraints(Function0 function0, List list) {
        Huffman.Node node;
        if (!((Boolean) function0.invoke()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Measurable measurable = (Measurable) list.get(i2);
            Object parentData = measurable.getParentData();
            parentData.getClass();
            TextLinkScope$$ExternalSyntheticLambda10 textLinkScope$$ExternalSyntheticLambda10 = ((TextRangeLayoutModifier) parentData).measurePolicy;
            TextLinkScope textLinkScope = (TextLinkScope) textLinkScope$$ExternalSyntheticLambda10.f$0;
            AnnotatedString.Range range = (AnnotatedString.Range) textLinkScope$$ExternalSyntheticLambda10.f$1;
            TextLayoutResult textLayoutResult = (TextLayoutResult) textLinkScope.textLayoutResult$delegate.getValue();
            if (textLayoutResult == null) {
                node = new Huffman.Node(i, i, new ScrollKt$$ExternalSyntheticLambda0((byte) 23));
            } else {
                AnnotatedString.Range rangeCalculateVisibleLinkRange = TextLinkScope.calculateVisibleLinkRange(range, textLayoutResult);
                if (rangeCalculateVisibleLinkRange == null) {
                    node = new Huffman.Node(i, i, new ScrollKt$$ExternalSyntheticLambda0((byte) 24));
                } else {
                    IntRect intRectRoundToIntRect = DatabaseDao_Impl.AnonymousClass17.roundToIntRect(textLayoutResult.getPathForRange(rangeCalculateVisibleLinkRange.start, rangeCalculateVisibleLinkRange.end).getBounds());
                    node = new Huffman.Node(intRectRoundToIntRect.getWidth(), intRectRoundToIntRect.getHeight(), new SliderState$$ExternalSyntheticLambda0((byte) 15, intRectRoundToIntRect));
                }
            }
            int i3 = node.symbol;
            int i4 = node.terminalBitCount;
            arrayList.add(new Pair(measurable.mo598measureBRTryo0(FileSystemsKt.m880fitPrioritizingWidthZbe2FdA(i3, i3, i4, i4)), (Function0) node.children));
        }
        return arrayList;
    }

    public static final void notifyFocusedRect(LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, OffsetMapping offsetMapping) {
        Snapshot currentThreadSnapshot = Lock.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = Lock.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
            if (layoutResult == null) {
                return;
            }
            TextInputSession textInputSession = legacyTextFieldState.inputSession;
            if (textInputSession == null) {
                return;
            }
            LayoutCoordinates layoutCoordinates = legacyTextFieldState.getLayoutCoordinates();
            if (layoutCoordinates == null) {
                return;
            }
            notifyFocusedRect$foundation(textFieldValue, legacyTextFieldState.textDelegate, layoutResult.value, layoutCoordinates, textInputSession, legacyTextFieldState.getHasFocus(), offsetMapping);
        } finally {
            Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        }
    }

    public static void notifyFocusedRect$foundation(TextFieldValue textFieldValue, TextDelegate textDelegate, TextLayoutResult textLayoutResult, LayoutCoordinates layoutCoordinates, TextInputSession textInputSession, boolean z, OffsetMapping offsetMapping) {
        if (z) {
            int iOriginalToTransformed = offsetMapping.originalToTransformed(TextRange.m743getMaximpl(textFieldValue.selection));
            String str = TextFieldDelegateKt.EmptyTextReplacement;
            Rect boundingBox = iOriginalToTransformed < textLayoutResult.layoutInput.text.text.length() ? textLayoutResult.getBoundingBox(iOriginalToTransformed) : iOriginalToTransformed != 0 ? textLayoutResult.getBoundingBox(iOriginalToTransformed - 1) : new Rect(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, (int) (TextFieldDelegateKt.computeSizeForDefaultText$default((TextStyle) textDelegate.style, (Density) textDelegate.density, (FontFamily.Resolver) textDelegate.fontFamilyResolver) & 4294967295L));
            float f = boundingBox.top;
            float f2 = boundingBox.left;
            long jMo606localToRootMKHz9U = layoutCoordinates.mo606localToRootMKHz9U((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
            Rect rectM896Recttz77jQw = IntMath.m896Recttz77jQw((Float.floatToRawIntBits(Float.intBitsToFloat((int) (jMo606localToRootMKHz9U & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jMo606localToRootMKHz9U >> 32))) << 32), (Float.floatToRawIntBits(boundingBox.right - f2) << 32) | (Float.floatToRawIntBits(boundingBox.bottom - f) & 4294967295L));
            if (Intrinsics.areEqual((TextInputSession) textInputSession.textInputService._currentInputSession.get(), textInputSession)) {
                textInputSession.platformTextInputService.notifyFocusedRect(rectM896Recttz77jQw);
            }
        }
    }

    public static final void startInputSession(TextInputService textInputService, LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, ImeOptions imeOptions, OffsetMapping offsetMapping) {
        CallbackWrapper callbackWrapper = legacyTextFieldState.processor;
        CoreTextFieldKt$$ExternalSyntheticLambda1 coreTextFieldKt$$ExternalSyntheticLambda1 = legacyTextFieldState.onValueChange;
        CoreTextFieldKt$$ExternalSyntheticLambda1 coreTextFieldKt$$ExternalSyntheticLambda12 = legacyTextFieldState.onImeActionPerformed;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        UtilsKt$$ExternalSyntheticLambda0 utilsKt$$ExternalSyntheticLambda0 = new UtilsKt$$ExternalSyntheticLambda0((Object) callbackWrapper, (Object) coreTextFieldKt$$ExternalSyntheticLambda1, (Object) ref$ObjectRef, (byte) 9);
        PlatformTextInputService platformTextInputService = textInputService.platformTextInputService;
        platformTextInputService.startInput(textFieldValue, imeOptions, utilsKt$$ExternalSyntheticLambda0, coreTextFieldKt$$ExternalSyntheticLambda12);
        TextInputSession textInputSession = new TextInputSession(textInputService, platformTextInputService);
        textInputService._currentInputSession.set(textInputSession);
        ref$ObjectRef.element = textInputSession;
        legacyTextFieldState.inputSession = textInputSession;
        notifyFocusedRect(legacyTextFieldState, textFieldValue, offsetMapping);
    }

    /* renamed from: textModifier-CL7eQgs, reason: not valid java name */
    public static final Modifier m193textModifierCL7eQgs(Modifier modifier, AnnotatedString annotatedString, TextStyle textStyle, Function1 function1, int i, boolean z, int i2, int i3, FontFamily.Resolver resolver, List list, Function1 function12, Function1 function13) {
        return modifier.then(Modifier.Companion.$$INSTANCE).then(new TextAnnotatedStringElement(annotatedString, textStyle, resolver, function1, i, z, i2, i3, list, function12, function13));
    }

    public static final void validateMinMaxLines(int i, int i2) {
        if (!(i > 0 && i2 > 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("both minLines " + i + " and maxLines " + i2 + " must be greater than zero");
        }
        if (i <= i2) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("minLines " + i + " must be less than or equal to maxLines " + i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BasicTextField(final String str, final Function1 function1, final Modifier modifier, final boolean z, final boolean z2, final TextStyle textStyle, final KeyboardOptions keyboardOptions, final KeyboardActions keyboardActions, final boolean z3, final int i, final int i2, final VisualTransformation visualTransformation, Function1 function12, final MutableInteractionSourceImpl mutableInteractionSourceImpl, final SolidColor solidColor, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i3) {
        GapComposer gapComposer;
        final Function1 function13;
        Function1 function14;
        NeverEqualPolicy neverEqualPolicy;
        boolean z4;
        Object objRememberedValue;
        MutableState mutableState;
        byte b;
        boolean zChanged;
        Object objRememberedValue2;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(2026950908);
        int i4 = i3 | (gapComposer2.changed(str) ? 4 : 2) | (gapComposer2.changedInstance(function1) ? 32 : 16) | (gapComposer2.changed(modifier) ? 256 : 128) | (gapComposer2.changed(z) ? 2048 : 1024) | (gapComposer2.changed(z2) ? 16384 : 8192) | (gapComposer2.changed(textStyle) ? 131072 : 65536) | (gapComposer2.changed(keyboardOptions) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (gapComposer2.changed(keyboardActions) ? 8388608 : 4194304) | (gapComposer2.changed(z3) ? 67108864 : 33554432) | (gapComposer2.changed(i) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE);
        int i5 = 196608 | (gapComposer2.changed(i2) ? 4 : 2) | (gapComposer2.changed(visualTransformation) ? 32 : 16) | 384 | (gapComposer2.changed(mutableInteractionSourceImpl) ? 2048 : 1024) | (gapComposer2.changed(solidColor) ? 16384 : 8192);
        if (gapComposer2.shouldExecute(i4 & 1, ((i4 & 306783379) == 306783378 && (74899 & i5) == 74898) ? false : true)) {
            gapComposer2.startDefaults();
            int i6 = i3 & 1;
            NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
            if (i6 != 0 && !gapComposer2.getDefaultsInvalid()) {
                gapComposer2.skipToGroupEnd();
                function14 = function12;
            } else {
                Object objRememberedValue3 = gapComposer2.rememberedValue();
                if (objRememberedValue3 == neverEqualPolicy2) {
                    objRememberedValue3 = new OffsetKt$$ExternalSyntheticLambda0((byte) 24);
                    gapComposer2.updateRememberedValue(objRememberedValue3);
                }
                function14 = (Function1) objRememberedValue3;
            }
            gapComposer2.endDefaults();
            Object objRememberedValue4 = gapComposer2.rememberedValue();
            Function1 function15 = function14;
            if (objRememberedValue4 == neverEqualPolicy2) {
                objRememberedValue4 = Stack.mutableStateOf$default(new TextFieldValue(6, 0L, str));
                gapComposer2.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue4;
            TextFieldValue textFieldValue = (TextFieldValue) mutableState2.getValue();
            TextFieldValue textFieldValue2 = new TextFieldValue(new AnnotatedString(str), textFieldValue.selection, textFieldValue.composition);
            boolean zChanged2 = gapComposer2.changed(textFieldValue2);
            Object objRememberedValue5 = gapComposer2.rememberedValue();
            byte b2 = 9;
            if (zChanged2) {
                neverEqualPolicy = neverEqualPolicy2;
            } else {
                neverEqualPolicy = neverEqualPolicy2;
                if (objRememberedValue5 == neverEqualPolicy) {
                }
                Stack.SideEffect((Function0) objRememberedValue5, gapComposer2);
                z4 = (i4 & 14) != 4;
                objRememberedValue = gapComposer2.rememberedValue();
                if (!z4 || objRememberedValue == neverEqualPolicy) {
                    objRememberedValue = Stack.mutableStateOf$default(str);
                    gapComposer2.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                ImeOptions imeOptions$foundation = keyboardOptions.toImeOptions$foundation(z3);
                boolean z5 = !z3;
                int i7 = !z3 ? 1 : i2;
                b = 6;
                int i8 = !z3 ? 1 : i;
                zChanged = gapComposer2.changed(mutableState) | ((i4 & 112) == 32);
                objRememberedValue2 = gapComposer2.rememberedValue();
                if (!zChanged || objRememberedValue2 == neverEqualPolicy) {
                    objRememberedValue2 = new UtilsKt$$ExternalSyntheticLambda0(function1, mutableState2, mutableState, b);
                    gapComposer2.updateRememberedValue(objRememberedValue2);
                }
                int i9 = i5 << 9;
                gapComposer = gapComposer2;
                CoreTextField(textFieldValue2, (Function1) objRememberedValue2, modifier, textStyle, visualTransformation, function15, mutableInteractionSourceImpl, solidColor, z5, i8, i7, imeOptions$foundation, keyboardActions, z, z2, composableLambdaImpl, gapComposer, (i4 & 896) | ((i4 >> 6) & 7168) | (i9 & 57344) | 196608 | (3670016 & i9) | (i9 & 29360128), (i4 & 57344) | ((i4 >> 15) & 896) | (i4 & 7168) | 196608);
                function13 = function15;
            }
            objRememberedValue5 = new Recomposer$$ExternalSyntheticLambda6(textFieldValue2, mutableState2, b2);
            gapComposer2.updateRememberedValue(objRememberedValue5);
            Stack.SideEffect((Function0) objRememberedValue5, gapComposer2);
            if ((i4 & 14) != 4) {
            }
            objRememberedValue = gapComposer2.rememberedValue();
            if (!z4) {
                objRememberedValue = Stack.mutableStateOf$default(str);
                gapComposer2.updateRememberedValue(objRememberedValue);
                mutableState = (MutableState) objRememberedValue;
                ImeOptions imeOptions$foundation2 = keyboardOptions.toImeOptions$foundation(z3);
                boolean z52 = !z3;
                if (!z3) {
                }
                b = 6;
                if (!z3) {
                }
                zChanged = gapComposer2.changed(mutableState) | ((i4 & 112) == 32);
                objRememberedValue2 = gapComposer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new UtilsKt$$ExternalSyntheticLambda0(function1, mutableState2, mutableState, b);
                    gapComposer2.updateRememberedValue(objRememberedValue2);
                    int i92 = i5 << 9;
                    gapComposer = gapComposer2;
                    CoreTextField(textFieldValue2, (Function1) objRememberedValue2, modifier, textStyle, visualTransformation, function15, mutableInteractionSourceImpl, solidColor, z52, i8, i7, imeOptions$foundation2, keyboardActions, z, z2, composableLambdaImpl, gapComposer, (i4 & 896) | ((i4 >> 6) & 7168) | (i92 & 57344) | 196608 | (3670016 & i92) | (i92 & 29360128), (i4 & 57344) | ((i4 >> 15) & 896) | (i4 & 7168) | 196608);
                    function13 = function15;
                }
            }
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
            function13 = function12;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(str, function1, modifier, z, z2, textStyle, keyboardOptions, keyboardActions, z3, i, i2, visualTransformation, function13, mutableInteractionSourceImpl, solidColor, composableLambdaImpl, i3) { // from class: androidx.compose.foundation.text.BasicTextFieldKt$$ExternalSyntheticLambda6
                public final /* synthetic */ String f$0;
                public final /* synthetic */ Function1 f$1;
                public final /* synthetic */ boolean f$10;
                public final /* synthetic */ VisualTransformation f$11;
                public final /* synthetic */ Function1 f$12;
                public final /* synthetic */ MutableInteractionSourceImpl f$13;
                public final /* synthetic */ SolidColor f$14;
                public final /* synthetic */ ComposableLambdaImpl f$15;
                public final /* synthetic */ Modifier f$2;
                public final /* synthetic */ boolean f$3;
                public final /* synthetic */ boolean f$4;
                public final /* synthetic */ TextStyle f$5;
                public final /* synthetic */ KeyboardOptions f$6;
                public final /* synthetic */ KeyboardActions f$7;
                public final /* synthetic */ boolean f$8;
                public final /* synthetic */ int f$9;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                    String str2 = this.f$0;
                    Function1 function16 = this.f$1;
                    Modifier modifier2 = this.f$2;
                    boolean z6 = this.f$3;
                    boolean z7 = this.f$4;
                    TextStyle textStyle2 = this.f$5;
                    KeyboardOptions keyboardOptions2 = this.f$6;
                    KeyboardActions keyboardActions2 = this.f$7;
                    boolean z8 = this.f$8;
                    int i10 = this.f$9;
                    boolean z9 = this.f$10;
                    VisualTransformation visualTransformation2 = this.f$11;
                    Function1 function17 = this.f$12;
                    MutableInteractionSourceImpl mutableInteractionSourceImpl2 = this.f$13;
                    SolidColor solidColor2 = this.f$14;
                    ComposableLambdaImpl composableLambdaImpl2 = this.f$15;
                    BasicTextKt.BasicTextField(str2, function16, modifier2, z6, z7, textStyle2, keyboardOptions2, keyboardActions2, z8, i10, z9 ? 1 : 0, visualTransformation2, function17, mutableInteractionSourceImpl2, solidColor2, composableLambdaImpl2, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
