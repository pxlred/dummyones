package androidx.compose.ui.semantics;

import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.ui.node.LayoutNode;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.materialkolor.hct.Hct;
import com.materialkolor.temperature.TemperatureCache;
import com.metrolist.innertubex.extraction.ContentHints;
import com.metrolist.innertubex.extraction.FormatSelectorsKt$special$$inlined$compareBy$1;
import com.metrolist.innertubex.extraction.strategy.ClientSelectionRequest;
import com.metrolist.innertubex.extraction.strategy.PlaybackClientManifest;
import com.metrolist.innertubex.extraction.strategy.PlaybackTransportPreference;
import com.metrolist.innertubex.extraction.strategy.SelectedClient;
import com.metrolist.innertubex.models.YouTubeClient;
import com.metrolist.innertubex.models.response.PlayerResponse;
import com.metrolist.lrclib.LrcLib$getAllLyrics$$inlined$sortedByDescending$1;
import com.metrolist.music.ui.screens.HomeSection;
import com.metrolist.music.viewmodels.DateAgo;
import com.metrolist.music.viewmodels.HistoryViewModel;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.client.utils.CIOKt;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.XorWowRandom;
import kotlin.text.RegexKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.uuid.UuidKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SemanticsSortKt$special$$inlined$thenBy$1 implements Comparator {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object $this_thenBy;

    public /* synthetic */ SemanticsSortKt$special$$inlined$thenBy$1(byte b, Object obj) {
        this.$r8$classId = b;
        this.$this_thenBy = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ef  */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int i;
        Integer numValueOf;
        int i2;
        int i3;
        int iNextInt;
        int iIntValue;
        Long lValueOf;
        byte b = this.$r8$classId;
        int iIntValue2 = 0;
        Object obj3 = this.$this_thenBy;
        switch (b) {
            case 0:
                int iCompare = ((Comparator) obj3).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                LayoutNode layoutNode = ((SemanticsNode) obj).layoutNode;
                LayoutNode layoutNode2 = ((SemanticsNode) obj2).layoutNode;
                return layoutNode.getZIndex$1() == layoutNode2.getZIndex$1() ? Intrinsics.compare(layoutNode.getPlaceOrder$ui(), layoutNode2.getPlaceOrder$ui()) : Float.compare(layoutNode.getZIndex$1(), layoutNode2.getZIndex$1());
            case 1:
                int iCompare2 = ((SemanticsSortKt$special$$inlined$thenBy$1) obj3).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : Integer.valueOf(((SemanticsNode) obj).id).compareTo(Integer.valueOf(((SemanticsNode) obj2).id));
            case 2:
                TemperatureCache temperatureCache = (TemperatureCache) obj3;
                return RegexKt.compareValues((Comparable) ((HashMap) temperatureCache.getTempsByHct()).get((Hct) obj), (Comparable) ((HashMap) temperatureCache.getTempsByHct()).get((Hct) obj2));
            case 3:
                int iCompare3 = ((FormatSelectorsKt$special$$inlined$compareBy$1) obj3).compare(obj, obj2);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                Integer num = ((PlayerResponse.StreamingData.Format) obj).audioChannels;
                Integer numValueOf2 = Integer.valueOf((num != null && num.intValue() == 2) ? 2 : num == null ? 1 : 0);
                Integer num2 = ((PlayerResponse.StreamingData.Format) obj2).audioChannels;
                return numValueOf2.compareTo(Integer.valueOf((num2 == null || num2.intValue() != 2) ? num2 == null ? 1 : 0 : 2));
            case 4:
                int iCompare4 = ((SemanticsSortKt$special$$inlined$thenBy$1) obj3).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                Integer num3 = ((PlayerResponse.StreamingData.Format) obj).audioSampleRate;
                Integer numValueOf3 = Integer.valueOf(UuidKt.coerceIn(num3 != null ? num3.intValue() : 0, 0, 48000));
                Integer num4 = ((PlayerResponse.StreamingData.Format) obj2).audioSampleRate;
                return numValueOf3.compareTo(Integer.valueOf(UuidKt.coerceIn(num4 != null ? num4.intValue() : 0, 0, 48000)));
            case 5:
                int iCompare5 = ((SemanticsSortKt$special$$inlined$thenBy$1) obj3).compare(obj, obj2);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                PlayerResponse.StreamingData.Format format = (PlayerResponse.StreamingData.Format) obj;
                PlayerResponse.StreamingData.Format format2 = (PlayerResponse.StreamingData.Format) obj2;
                return Integer.valueOf(StringsKt.contains(format.mimeType, "audio/webm", false) ? 2 : StringsKt.contains(format.mimeType, "audio/mp4", false) ? 1 : 0).compareTo(Integer.valueOf(StringsKt.contains(format2.mimeType, "audio/webm", false) ? 2 : StringsKt.contains(format2.mimeType, "audio/mp4", false) ? 1 : 0));
            case 6:
                int iCompare6 = ((FormatSelectorsKt$special$$inlined$compareBy$1) obj3).compare(obj, obj2);
                if (iCompare6 != 0) {
                    return iCompare6;
                }
                String str = ((PlayerResponse.StreamingData.Format) obj).mimeType;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                Integer num5 = StringsKt.contains(lowerCase, "av01", false) ? num : (StringsKt.contains(lowerCase, "avc1", false) || StringsKt.contains(lowerCase, "vp09", false) || StringsKt.contains(lowerCase, "vp9", false) || StringsKt.contains(lowerCase, "video/mp4", false) || StringsKt.contains(lowerCase, "video/webm", false)) ? 2 : 0;
                String lowerCase2 = ((PlayerResponse.StreamingData.Format) obj2).mimeType.toLowerCase(locale);
                lowerCase2.getClass();
                return num5.compareTo(StringsKt.contains(lowerCase2, "av01", false) ? 1 : (StringsKt.contains(lowerCase2, "avc1", false) || StringsKt.contains(lowerCase2, "vp09", false) || StringsKt.contains(lowerCase2, "vp9", false) || StringsKt.contains(lowerCase2, "video/mp4", false) || StringsKt.contains(lowerCase2, "video/webm", false)) ? 2 : 0);
            case 7:
                int iCompare7 = ((SemanticsSortKt$special$$inlined$thenBy$1) obj3).compare(obj, obj2);
                if (iCompare7 != 0) {
                    return iCompare7;
                }
                int i4 = ((PlayerResponse.StreamingData.Format) obj2).bitrate;
                Integer numValueOf4 = Integer.valueOf(i4);
                if (i4 <= 0) {
                    numValueOf4 = null;
                }
                if (numValueOf4 == null) {
                    numValueOf4 = comparable;
                }
                int i5 = ((PlayerResponse.StreamingData.Format) obj).bitrate;
                Comparable comparableValueOf = i5 > 0 ? Integer.valueOf(i5) : null;
                return numValueOf4.compareTo((Integer) (comparableValueOf != null ? comparableValueOf : Integer.MAX_VALUE));
            case 8:
                int iValueOf = 0;
                SelectedClient selectedClient = (SelectedClient) obj;
                ClientSelectionRequest clientSelectionRequest = (ClientSelectionRequest) obj3;
                ContentHints contentHints = clientSelectionRequest.hints;
                PlaybackTransportPreference playbackTransportPreference = clientSelectionRequest.transportPreference;
                int iOrdinal = playbackTransportPreference.ordinal();
                if (iOrdinal != 0) {
                    numValueOf = iOrdinal != 2 ? 0 : Integer.valueOf(!selectedClient.client.useSabr ? 1 : 0);
                } else {
                    if (selectedClient.client.useSabr) {
                        i = 2;
                    } else if (Intrinsics.areEqual(contentHints.isKidsContent, Boolean.TRUE)) {
                        YouTubeClient youTubeClient = selectedClient.client;
                        YouTubeClient.INSTANCE.getClass();
                        i = Intrinsics.areEqual(youTubeClient, YouTubeClient.WEB_KIDS) ? 0 : 1;
                    }
                    numValueOf = Integer.valueOf(i);
                }
                SelectedClient selectedClient2 = (SelectedClient) obj2;
                int iOrdinal2 = playbackTransportPreference.ordinal();
                if (iOrdinal2 == 0) {
                    if (!selectedClient2.client.useSabr) {
                        if (Intrinsics.areEqual(contentHints.isKidsContent, Boolean.TRUE)) {
                            YouTubeClient youTubeClient2 = selectedClient2.client;
                            YouTubeClient.INSTANCE.getClass();
                            i = Intrinsics.areEqual(youTubeClient2, YouTubeClient.WEB_KIDS) ? 0 : 1;
                        }
                    }
                    iValueOf = Integer.valueOf(i);
                } else if (iOrdinal2 == 2) {
                    iValueOf = Integer.valueOf(!selectedClient2.client.useSabr ? 1 : 0);
                }
                return numValueOf.compareTo(iValueOf);
            case 9:
                int iCompare8 = ((SemanticsSortKt$special$$inlined$thenBy$1) obj3).compare(obj, obj2);
                if (iCompare8 != 0) {
                    return iCompare8;
                }
                PlaybackClientManifest playbackClientManifest = ((SelectedClient) obj).manifest;
                String str2 = playbackClientManifest != null ? playbackClientManifest.id : null;
                PlaybackClientManifest playbackClientManifest2 = ((SelectedClient) obj2).manifest;
                return RegexKt.compareValues(str2, playbackClientManifest2 != null ? playbackClientManifest2.id : null);
            case 10:
                int iCompare9 = ((LrcLib$getAllLyrics$$inlined$sortedByDescending$1) obj3).compare(obj, obj2);
                return iCompare9 != 0 ? iCompare9 : Integer.valueOf(((SelectedClient) obj2).score).compareTo(Integer.valueOf(((SelectedClient) obj).score));
            case 11:
                Integer num6 = 100;
                Integer numValueOf5 = Integer.valueOf(CIOKt.DEFAULT_HTTP_POOL_SIZE);
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = ((String) obj2).toLowerCase(locale2);
                lowerCase3.getClass();
                String str3 = (String) obj3;
                Integer num7 = str3.length() == 0 ? 0 : lowerCase3.equals(str3) ? 2000 : StringsKt__StringsJVMKt.startsWith(lowerCase3, str3, false) ? numValueOf5 : num6;
                String lowerCase4 = ((String) obj).toLowerCase(locale2);
                lowerCase4.getClass();
                if (str3.length() == 0) {
                    num6 = 0;
                } else if (lowerCase4.equals(str3)) {
                    num6 = 2000;
                } else if (StringsKt__StringsJVMKt.startsWith(lowerCase4, str3, false)) {
                    num6 = numValueOf5;
                }
                return num7.compareTo(num6);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                int iCompare10 = ((SemanticsSortKt$special$$inlined$thenBy$1) obj3).compare(obj, obj2);
                return iCompare10 != 0 ? iCompare10 : RegexKt.compareValues((String) obj, (String) obj2);
            case 13:
                HomeSection homeSection = (HomeSection) obj2;
                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = (ParcelableSnapshotMutableLongState) obj3;
                long longValue = parcelableSnapshotMutableLongState.getLongValue() + homeSection.id.hashCode();
                XorWowRandom xorWowRandom = new XorWowRandom((int) longValue, (int) (longValue >> 32));
                HomeSection.SpeedDial speedDial = HomeSection.SpeedDial.INSTANCE;
                boolean zEquals = homeSection.equals(speedDial);
                HomeSection.FromTheCommunity fromTheCommunity = HomeSection.FromTheCommunity.INSTANCE;
                HomeSection.ForgottenFavorites forgottenFavorites = HomeSection.ForgottenFavorites.INSTANCE;
                HomeSection.AccountPlaylists accountPlaylists = HomeSection.AccountPlaylists.INSTANCE;
                HomeSection.KeepListening keepListening = HomeSection.KeepListening.INSTANCE;
                HomeSection.DailyDiscover dailyDiscover = HomeSection.DailyDiscover.INSTANCE;
                HomeSection.QuickPicks quickPicks = HomeSection.QuickPicks.INSTANCE;
                Integer numValueOf6 = Integer.valueOf(((zEquals || homeSection.equals(quickPicks) || homeSection.equals(dailyDiscover)) ? CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION : (homeSection.equals(keepListening) || homeSection.equals(accountPlaylists) || homeSection.equals(forgottenFavorites) || homeSection.equals(fromTheCommunity)) ? 300 : 100) + ((homeSection.equals(speedDial) || homeSection.equals(quickPicks) || homeSection.equals(dailyDiscover)) ? xorWowRandom.nextInt(-200, 400) : (homeSection.equals(keepListening) || homeSection.equals(accountPlaylists) || homeSection.equals(forgottenFavorites) || homeSection.equals(fromTheCommunity)) ? xorWowRandom.nextInt(-100, 400) : xorWowRandom.nextInt(-50, 50)));
                HomeSection homeSection2 = (HomeSection) obj;
                long longValue2 = parcelableSnapshotMutableLongState.getLongValue() + homeSection2.id.hashCode();
                XorWowRandom xorWowRandom2 = new XorWowRandom((int) longValue2, (int) (longValue2 >> 32));
                int i6 = (homeSection2.equals(speedDial) || homeSection2.equals(quickPicks) || homeSection2.equals(dailyDiscover)) ? CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION : (homeSection2.equals(keepListening) || homeSection2.equals(accountPlaylists) || homeSection2.equals(forgottenFavorites) || homeSection2.equals(fromTheCommunity)) ? 300 : 100;
                if (homeSection2.equals(speedDial) || homeSection2.equals(quickPicks)) {
                    i2 = 400;
                    i3 = -200;
                } else {
                    if (!homeSection2.equals(dailyDiscover)) {
                        iNextInt = (homeSection2.equals(keepListening) || homeSection2.equals(accountPlaylists) || homeSection2.equals(forgottenFavorites) || homeSection2.equals(fromTheCommunity)) ? xorWowRandom2.nextInt(-100, 400) : xorWowRandom2.nextInt(-50, 50);
                        return numValueOf6.compareTo(Integer.valueOf(i6 + iNextInt));
                    }
                    i3 = -200;
                    i2 = 400;
                }
                iNextInt = xorWowRandom2.nextInt(i3, i2);
                return numValueOf6.compareTo(Integer.valueOf(i6 + iNextInt));
            case 14:
                Map map = (Map) obj3;
                HomeSection homeSection3 = (HomeSection) obj2;
                if (homeSection3 != null) {
                    if (homeSection3 instanceof HomeSection.SimilarRecommendation) {
                        iIntValue = 30 - ((HomeSection.SimilarRecommendation) homeSection3).index;
                    } else if (homeSection3 instanceof HomeSection.HomePageSection) {
                        iIntValue = 20 - ((HomeSection.HomePageSection) homeSection3).index;
                    } else {
                        Integer num8 = (Integer) map.get(homeSection3);
                        iIntValue = num8 != null ? num8.intValue() : 0;
                    }
                }
                Integer numValueOf7 = Integer.valueOf(iIntValue);
                HomeSection homeSection4 = (HomeSection) obj;
                if (homeSection4 != null) {
                    if (homeSection4 instanceof HomeSection.SimilarRecommendation) {
                        iIntValue2 = 30 - ((HomeSection.SimilarRecommendation) homeSection4).index;
                    } else if (homeSection4 instanceof HomeSection.HomePageSection) {
                        iIntValue2 = 20 - ((HomeSection.HomePageSection) homeSection4).index;
                    } else {
                        Integer num9 = (Integer) map.get(homeSection4);
                        if (num9 != null) {
                            iIntValue2 = num9.intValue();
                        }
                    }
                }
                return numValueOf7.compareTo(Integer.valueOf(iIntValue2));
            default:
                LocalDate localDate = ((HistoryViewModel) obj3).today;
                Long lValueOf2 = 3L;
                DateAgo dateAgo = (DateAgo) obj;
                DateAgo.Today today = DateAgo.Today.INSTANCE;
                boolean zAreEqual = Intrinsics.areEqual(dateAgo, today);
                DateAgo.LastWeek lastWeek = DateAgo.LastWeek.INSTANCE;
                DateAgo.ThisWeek thisWeek = DateAgo.ThisWeek.INSTANCE;
                DateAgo.Yesterday yesterday = DateAgo.Yesterday.INSTANCE;
                if (zAreEqual) {
                    lValueOf = 0L;
                } else if (Intrinsics.areEqual(dateAgo, yesterday)) {
                    lValueOf = 1L;
                } else if (Intrinsics.areEqual(dateAgo, thisWeek)) {
                    lValueOf = 2L;
                } else {
                    if (!Intrinsics.areEqual(dateAgo, lastWeek)) {
                        if (dateAgo instanceof DateAgo.Other) {
                            lValueOf = Long.valueOf(ChronoUnit.DAYS.between(((DateAgo.Other) dateAgo).date, localDate));
                        }
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return 0;
                    }
                    lValueOf = lValueOf2;
                }
                DateAgo dateAgo2 = (DateAgo) obj2;
                if (Intrinsics.areEqual(dateAgo2, today)) {
                    lValueOf2 = 0L;
                } else if (Intrinsics.areEqual(dateAgo2, yesterday)) {
                    lValueOf2 = 1L;
                } else if (Intrinsics.areEqual(dateAgo2, thisWeek)) {
                    lValueOf2 = 2L;
                } else if (!Intrinsics.areEqual(dateAgo2, lastWeek)) {
                    if (dateAgo2 instanceof DateAgo.Other) {
                        lValueOf2 = Long.valueOf(ChronoUnit.DAYS.between(((DateAgo.Other) dateAgo2).date, localDate));
                    }
                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                    return 0;
                }
                return lValueOf.compareTo(lValueOf2);
        }
    }
}
