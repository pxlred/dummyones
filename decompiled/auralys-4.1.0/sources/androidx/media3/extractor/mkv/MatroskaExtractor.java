package androidx.media3.extractor.mkv;

import android.util.Pair;
import android.util.SparseArray;
import androidx.compose.runtime.Latch;
import androidx.media3.common.C;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DataReader;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.OpusUtil;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.HevcConfig;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.TrueHdSampleRechunker;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.metadata.ThumbnailMetadata;
import androidx.media3.extractor.mkv.DefaultEbmlReader;
import androidx.media3.extractor.text.CueDecoder;
import androidx.navigation.NavOptions;
import coil3.util.UtilsKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.client.utils.CIOKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import okhttp3.ConnectionPool;
import okio.Path$$ExternalSyntheticBUOutline0;
import okio.PriorityQueue;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MatroskaExtractor implements Extractor {
    public static final byte[] SSA_DIALOGUE_FORMAT;
    public static final byte[] SSA_PREFIX;
    public static final byte[] SUBRIP_PREFIX = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final Map TRACK_NAME_TO_ROTATION_DEGREES;
    public static final byte[] VTT_PREFIX;
    public static final UUID WAVE_SUBFORMAT_PCM;
    public int blockAdditionalId;
    public long blockDurationUs;
    public int blockFlags;
    public long blockGroupDiscardPaddingNs;
    public boolean blockHasReferenceBlock;
    public int blockSampleCount;
    public int blockSampleIndex;
    public int[] blockSampleSizes;
    public byte blockState;
    public long blockTimeUs;
    public int blockTrackNumber;
    public int blockTrackNumberLength;
    public Track currentTrack;
    public final ParsableByteArray encryptionInitializationVector;
    public final ParsableByteArray encryptionSubsampleData;
    public ByteBuffer encryptionSubsampleDataBuffer;
    public ExtractorOutput extractorOutput;
    public boolean haveOutputSample;
    public boolean inCuesElement;
    public boolean isWebm;
    public final ParsableByteArray nalLength;
    public final ParsableByteArray nalStartCode;
    public final boolean parseSubtitlesDuringExtraction;
    public boolean pendingEndTracks;
    public final SparseArray perTrackCues;
    public final DefaultEbmlReader reader;
    public int sampleBytesRead;
    public int sampleBytesWritten;
    public int sampleCurrentNalBytesRemaining;
    public boolean sampleEncodingHandled;
    public boolean sampleInitializationVectorRead;
    public short samplePartitionCount;
    public boolean samplePartitionCountRead;
    public byte sampleSignalByte;
    public boolean sampleSignalByteRead;
    public final ParsableByteArray sampleStrippedBytes;
    public final ParsableByteArray scratch;
    public int seekEntryId;
    public final ParsableByteArray seekEntryIdBytes;
    public long seekEntryPosition;
    public boolean seekForCues;
    public final boolean seekForCuesEnabled;
    public long segmentContentSize;
    public boolean sentSeekMap;
    public final CueDecoder subtitleParserFactory;
    public final ParsableByteArray subtitleSample;
    public final ParsableByteArray supplementalData;
    public final SparseArray tracks;
    public final VarintReader varintReader;
    public final ParsableByteArray vorbisNumPageSamples;
    public long segmentContentPosition = -1;
    public long timecodeScale = -9223372036854775807L;
    public long durationTimecode = -9223372036854775807L;
    public long durationUs = -9223372036854775807L;
    public long currentCueTimeUs = -9223372036854775807L;
    public int currentCueTrackNumber = -1;
    public long currentCueClusterPosition = -1;
    public long currentCueRelativePosition = -1;
    public int primarySeekTrackNumber = -1;
    public long cuesContentPosition = -1;
    public long seekPositionAfterBuildingCues = -1;
    public long clusterTimecodeUs = -9223372036854775807L;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class MatroskaSeekMap implements SeekMap {
        public final ChunkIndex chunkIndex;
        public final long durationUs;
        public final SparseArray perTrackCues;
        public final int primarySeekTrackNumber;

        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
        public final class CuePointData implements Comparable {
            public final long clusterPosition;
            public final long relativePosition;
            public final long timeUs;

            public CuePointData(long j, long j2, long j3) {
                this.timeUs = j;
                this.clusterPosition = j2;
                this.relativePosition = j3;
            }

            @Override // java.lang.Comparable
            public final int compareTo(Object obj) {
                return Long.compare(this.timeUs, ((CuePointData) obj).timeUs);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CuePointData)) {
                    return false;
                }
                CuePointData cuePointData = (CuePointData) obj;
                return this.timeUs == cuePointData.timeUs && this.clusterPosition == cuePointData.clusterPosition && this.relativePosition == cuePointData.relativePosition;
            }

            public final int hashCode() {
                return Objects.hash(Long.valueOf(this.timeUs), Long.valueOf(this.clusterPosition), Long.valueOf(this.relativePosition));
            }
        }

        public MatroskaSeekMap(SparseArray sparseArray, long j, int i, long j2, long j3) {
            ChunkIndex chunkIndex;
            int i2;
            this.perTrackCues = sparseArray;
            this.durationUs = j;
            this.primarySeekTrackNumber = i;
            List list = (List) sparseArray.get(i);
            if (list == null || list.isEmpty()) {
                chunkIndex = null;
            } else {
                int size = list.size();
                int[] iArrCopyOf = new int[size];
                long[] jArrCopyOf = new long[size];
                long[] jArrCopyOf2 = new long[size];
                long[] jArrCopyOf3 = new long[size];
                int i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    CuePointData cuePointData = (CuePointData) list.get(i4);
                    jArrCopyOf3[i4] = cuePointData.timeUs;
                    jArrCopyOf[i4] = cuePointData.clusterPosition;
                }
                while (true) {
                    i2 = size - 1;
                    if (i3 >= i2) {
                        break;
                    }
                    int i5 = i3 + 1;
                    iArrCopyOf[i3] = (int) (jArrCopyOf[i5] - jArrCopyOf[i3]);
                    jArrCopyOf2[i3] = jArrCopyOf3[i5] - jArrCopyOf3[i3];
                    i3 = i5;
                }
                int i6 = i2;
                while (i6 > 0 && jArrCopyOf3[i6] >= j) {
                    i6--;
                }
                iArrCopyOf[i6] = (int) ((j2 + j3) - jArrCopyOf[i6]);
                jArrCopyOf2[i6] = j - jArrCopyOf3[i6];
                if (i6 < i2) {
                    Log.w("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                    int i7 = i6 + 1;
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i7);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i7);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i7);
                    jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i7);
                }
                chunkIndex = new ChunkIndex(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
            }
            this.chunkIndex = chunkIndex;
        }

        @Override // androidx.media3.extractor.SeekMap
        public final long getDurationUs() {
            return this.durationUs;
        }

        @Override // androidx.media3.extractor.SeekMap
        public final SeekMap.SeekPoints getSeekPoints(long j) {
            ChunkIndex chunkIndex = this.chunkIndex;
            if (chunkIndex != null) {
                return chunkIndex.getSeekPoints(j);
            }
            SeekPoint seekPoint = SeekPoint.START;
            return new SeekMap.SeekPoints(seekPoint, seekPoint);
        }

        @Override // androidx.media3.extractor.SeekMap
        public final boolean isSeekable() {
            List list = (List) this.perTrackCues.get(this.primarySeekTrackNumber);
            return (list == null || list.isEmpty()) ? false : true;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Track {
        public int audioBitDepth;
        public int bitsPerChannel;
        public int blockAddIdType;
        public int channelCount;
        public long codecDelayNs;
        public String codecId;
        public byte[] codecPrivate;
        public int colorRange;
        public int colorSpace;
        public int colorTransfer;
        public TrackOutput.CryptoData cryptoData;
        public int defaultSampleDurationNs;
        public int displayHeight;
        public int displayUnit;
        public int displayWidth;
        public byte[] dolbyVisionConfigBytes;
        public DrmInitData drmInitData;
        public boolean flagDefault;
        public boolean flagForced;
        public Format format;
        public boolean hasColorInfo;
        public boolean hasContentEncryption;
        public int height;
        public boolean isWebm;
        public String language;
        public int maxBlockAdditionId;
        public int maxContentLuminance;
        public int maxFrameAverageLuminance;
        public float maxMasteringLuminance;
        public float minMasteringLuminance;
        public int nalUnitLengthFieldLength;
        public String name;
        public int number;
        public TrackOutput output;
        public float primaryBChromaticityX;
        public float primaryBChromaticityY;
        public float primaryGChromaticityX;
        public float primaryGChromaticityY;
        public float primaryRChromaticityX;
        public float primaryRChromaticityY;
        public byte[] projectionData;
        public float projectionPosePitch;
        public float projectionPoseRoll;
        public float projectionPoseYaw;
        public int projectionType;
        public int sampleRate;
        public byte[] sampleStrippedBytes;
        public long seekPreRollNs;
        public int stereoMode;
        public TrueHdSampleRechunker trueHdSampleRechunker;
        public int type;
        public boolean waitingForDtsAnalysis;
        public float whitePointChromaticityX;
        public float whitePointChromaticityY;
        public int width;

        public final byte[] getCodecPrivate(String str) throws ParserException {
            byte[] bArr = this.codecPrivate;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.createForMalformedContainer(null, "Missing CodecPrivate for codec " + str);
        }
    }

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        SSA_DIALOGUE_FORMAT = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        SSA_PREFIX = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        VTT_PREFIX = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        WAVE_SUBFORMAT_PCM = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        Format$$ExternalSyntheticOutline0.m(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        Format$$ExternalSyntheticOutline0.m(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        TRACK_NAME_TO_ROTATION_DEGREES = Collections.unmodifiableMap(map);
    }

    public MatroskaExtractor(DefaultEbmlReader defaultEbmlReader, int i, CueDecoder cueDecoder) {
        this.reader = defaultEbmlReader;
        defaultEbmlReader.processor = new ConnectionPool(this);
        this.subtitleParserFactory = cueDecoder;
        this.perTrackCues = new SparseArray();
        this.seekForCuesEnabled = (i & 1) == 0;
        this.parseSubtitlesDuringExtraction = (i & 2) == 0;
        this.varintReader = new VarintReader();
        this.tracks = new SparseArray();
        this.scratch = new ParsableByteArray(4);
        this.vorbisNumPageSamples = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.seekEntryIdBytes = new ParsableByteArray(4);
        this.nalStartCode = new ParsableByteArray(OpusUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.sampleStrippedBytes = new ParsableByteArray();
        this.subtitleSample = new ParsableByteArray();
        this.encryptionInitializationVector = new ParsableByteArray(8);
        this.encryptionSubsampleData = new ParsableByteArray();
        this.supplementalData = new ParsableByteArray();
        this.blockSampleSizes = new int[1];
        this.pendingEndTracks = true;
    }

    public static byte[] formatSubtitleTimecode(long j, long j2, String str) {
        UtilsKt.checkArgument(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str3 = Util.DEVICE_DEBUG_INFO;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    public final void assertInCues(int i) {
        if (this.inCuesElement) {
            return;
        }
        throw ParserException.createForMalformedContainer(null, "Element " + i + " must be in a Cues");
    }

    public final void assertInTrackEntry(int i) {
        if (this.currentTrack != null) {
            return;
        }
        throw ParserException.createForMalformedContainer(null, "Element " + i + " must be in a TrackEntry");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void commitSampleToOutput(Track track, long j, int i, int i2, int i3) {
        byte[] subtitleTimecode;
        int i4;
        int i5;
        TrueHdSampleRechunker trueHdSampleRechunker = track.trueHdSampleRechunker;
        if (trueHdSampleRechunker != null) {
            trueHdSampleRechunker.sampleMetadata(track.output, j, i, i2, i3, track.cryptoData);
        } else if ("S_TEXT/UTF8".equals(track.codecId) || "S_TEXT/ASS".equals(track.codecId) || "S_TEXT/SSA".equals(track.codecId) || "S_TEXT/WEBVTT".equals(track.codecId)) {
            if (this.blockSampleCount > 1) {
                Log.w("MatroskaExtractor", "Skipping subtitle sample in laced block.");
            } else {
                long j2 = this.blockDurationUs;
                if (j2 == -9223372036854775807L) {
                    Log.w("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                } else {
                    String str = track.codecId;
                    ParsableByteArray parsableByteArray = this.subtitleSample;
                    byte[] bArr = parsableByteArray.data;
                    str.getClass();
                    switch (str) {
                        case "S_TEXT/ASS":
                        case "S_TEXT/SSA":
                            subtitleTimecode = formatSubtitleTimecode(j2, 10000L, "%01d:%02d:%02d:%02d");
                            i4 = 21;
                            break;
                        case "S_TEXT/WEBVTT":
                            subtitleTimecode = formatSubtitleTimecode(j2, 1000L, "%02d:%02d:%02d.%03d");
                            i4 = 25;
                            break;
                        case "S_TEXT/UTF8":
                            subtitleTimecode = formatSubtitleTimecode(j2, 1000L, "%02d:%02d:%02d,%03d");
                            i4 = 19;
                            break;
                        default:
                            Path$$ExternalSyntheticBUOutline0.m();
                            return;
                    }
                    System.arraycopy(subtitleTimecode, 0, bArr, i4, subtitleTimecode.length);
                    int i6 = parsableByteArray.position;
                    while (true) {
                        if (i6 < parsableByteArray.limit) {
                            if (parsableByteArray.data[i6] == 0) {
                                parsableByteArray.setLimit(i6);
                            } else {
                                i6++;
                            }
                        }
                    }
                    track.output.sampleData(parsableByteArray.limit, parsableByteArray);
                    i5 = i2 + parsableByteArray.limit;
                    if ((i & WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE) != 0) {
                        int i7 = this.blockSampleCount;
                        ParsableByteArray parsableByteArray2 = this.supplementalData;
                        if (i7 > 1) {
                            parsableByteArray2.reset(0);
                        } else {
                            int i8 = parsableByteArray2.limit;
                            track.output.sampleData(parsableByteArray2, i8, 2);
                            i5 += i8;
                        }
                    }
                    track.output.sampleMetadata(j, i, i5, i3, track.cryptoData);
                }
            }
            i5 = i2;
            if ((i & WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE) != 0) {
            }
            track.output.sampleMetadata(j, i, i5, i3, track.cryptoData);
        } else {
            i5 = i2;
            if ((i & WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE) != 0) {
            }
            track.output.sampleMetadata(j, i, i5, i3, track.cryptoData);
        }
        this.haveOutputSample = true;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        if (this.parseSubtitlesDuringExtraction) {
            extractorOutput = new Latch(extractorOutput, this.subtitleParserFactory);
        }
        this.extractorOutput = extractorOutput;
    }

    public final void maybeEndTracks() {
        if (!this.pendingEndTracks) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.tracks;
            if (i >= sparseArray.size()) {
                ExtractorOutput extractorOutput = this.extractorOutput;
                extractorOutput.getClass();
                extractorOutput.endTracks();
                this.pendingEndTracks = false;
                return;
            }
            if (((Track) sparseArray.valueAt(i)).waitingForDtsAnalysis) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:756:0x0d3e, code lost:
    
        r5 = true;
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:868:0x0f65, code lost:
    
        if (r5 == false) goto L879;
     */
    /* JADX WARN: Code restructure failed: missing block: B:869:0x0f67, code lost:
    
        r2 = r1.getPosition();
        r0 = r43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:870:0x0f6f, code lost:
    
        if (r0.seekForCues == false) goto L873;
     */
    /* JADX WARN: Code restructure failed: missing block: B:871:0x0f71, code lost:
    
        r0.seekPositionAfterBuildingCues = r2;
        r45.position = r0.cuesContentPosition;
        r0.seekForCues = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:872:0x0f7d, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:873:0x0f7e, code lost:
    
        r35 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:874:0x0f84, code lost:
    
        if (r0.sentSeekMap == false) goto L929;
     */
    /* JADX WARN: Code restructure failed: missing block: B:875:0x0f86, code lost:
    
        r6 = r0.seekPositionAfterBuildingCues;
     */
    /* JADX WARN: Code restructure failed: missing block: B:876:0x0f8a, code lost:
    
        if (r6 == (-1)) goto L930;
     */
    /* JADX WARN: Code restructure failed: missing block: B:877:0x0f8c, code lost:
    
        r45.position = r6;
        r0.seekPositionAfterBuildingCues = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:878:0x0f92, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:879:0x0f93, code lost:
    
        r35 = true;
        r0 = r43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:880:0x0f99, code lost:
    
        r4 = r35;
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:929:0x0f99, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0a65  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0a7d  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0a93  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0a9f  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x0c5e  */
    /* JADX WARN: Removed duplicated region for block: B:727:0x0c72  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x0c75  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019e  */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [byte] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r4v112 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v100, types: [int] */
    /* JADX WARN: Type inference failed for: r6v102 */
    /* JADX WARN: Type inference failed for: r6v103, types: [int] */
    /* JADX WARN: Type inference failed for: r6v116 */
    /* JADX WARN: Type inference failed for: r6v117, types: [int] */
    /* JADX WARN: Type inference failed for: r6v122 */
    /* JADX WARN: Type inference failed for: r6v123 */
    /* JADX WARN: Type inference failed for: r6v124 */
    /* JADX WARN: Type inference failed for: r6v99 */
    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.media3.extractor.mkv.VarintReader] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.util.SparseArray] */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.util.SparseArray] */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        boolean z;
        int i;
        boolean z2;
        ?? r15;
        String str;
        int i2;
        int iAssembleVarint;
        ExtractorInput extractorInput2;
        char c;
        List listSingletonList;
        int pcmEncoding;
        ?? r2;
        int i3;
        ArrayList arrayList;
        RuntimeException runtimeException;
        Pair pair;
        String str2;
        String str3;
        List list;
        List listOf;
        String str4;
        List list2;
        List list3;
        Format.Builder builder;
        boolean zIsAudio;
        int i4;
        ColorInfo colorInfo;
        byte[] bArr;
        int i5;
        String str5;
        Joiner joiner;
        List list4;
        int i6;
        List list5;
        int i7;
        long j;
        int i8;
        long j2;
        long j3;
        Metadata metadataCopyWithAppendedEntries;
        MatroskaExtractor matroskaExtractor = this;
        boolean z3 = false;
        matroskaExtractor.haveOutputSample = false;
        boolean z4 = true;
        boolean z5 = true;
        while (z5 && !matroskaExtractor.haveOutputSample) {
            DefaultEbmlReader defaultEbmlReader = matroskaExtractor.reader;
            ?? r8 = defaultEbmlReader.varintReader;
            ArrayDeque arrayDeque = defaultEbmlReader.masterElementsStack;
            defaultEbmlReader.processor.getClass();
            ?? r4 = z4;
            while (true) {
                DefaultEbmlReader.MasterElement masterElement = (DefaultEbmlReader.MasterElement) arrayDeque.peek();
                if (masterElement == null || extractorInput.getPosition() < masterElement.elementEndPosition) {
                    ?? r42 = z3;
                    byte b = defaultEbmlReader.elementState;
                    ExtractorInput extractorInput3 = extractorInput;
                    if (b == 0) {
                        int i9 = 4;
                        long unsignedVarint = r8.readUnsignedVarint(extractorInput3, true, r42, 4);
                        if (unsignedVarint == -2) {
                            byte[] bArr2 = defaultEbmlReader.scratch;
                            extractorInput3.resetPeekPosition();
                            int i10 = r42;
                            while (true) {
                                extractorInput3.peekFully(bArr2, i10, i9);
                                byte b2 = bArr2[i10];
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= 8) {
                                        i2 = -1;
                                    } else if ((VarintReader.VARINT_LENGTH_MASKS[i11] & b2) != 0) {
                                        i2 = i11 + 1;
                                    } else {
                                        i11++;
                                    }
                                }
                                if (i2 != -1 && i2 <= 4) {
                                    iAssembleVarint = (int) VarintReader.assembleVarint(i2, false, bArr2);
                                    Object obj = defaultEbmlReader.processor.delegate;
                                    if (iAssembleVarint == 357149030 || iAssembleVarint == 524531317 || iAssembleVarint == 475249515 || iAssembleVarint == 374648427) {
                                    }
                                }
                                extractorInput3.skipFully(1);
                                i9 = 4;
                                i10 = 0;
                            }
                            extractorInput3.skipFully(i2);
                            unsignedVarint = iAssembleVarint;
                        }
                        z = true;
                        if (unsignedVarint == -1) {
                            z2 = false;
                            z5 = false;
                            ExtractorInput extractorInput4 = extractorInput3;
                        } else {
                            defaultEbmlReader.elementId = (int) unsignedVarint;
                            defaultEbmlReader.elementState = (byte) 1;
                            b = 1;
                        }
                    } else {
                        z = true;
                    }
                    if (b == z) {
                        defaultEbmlReader.elementContentSize = r8.readUnsignedVarint(extractorInput3, false, z, 8);
                        defaultEbmlReader.elementState = (byte) 2;
                    }
                    ConnectionPool connectionPool = defaultEbmlReader.processor;
                    int i12 = defaultEbmlReader.elementId;
                    Object obj2 = connectionPool.delegate;
                    switch (i12) {
                        case 131:
                        case 136:
                        case 155:
                        case 159:
                        case 176:
                        case 179:
                        case 186:
                        case 215:
                        case 231:
                        case 238:
                        case 240:
                        case 241:
                        case 247:
                        case 251:
                        case 16871:
                        case 16980:
                        case 17029:
                        case 17143:
                        case 18401:
                        case 18408:
                        case 20529:
                        case 20530:
                        case 21420:
                        case 21432:
                        case 21680:
                        case 21682:
                        case 21690:
                        case 21930:
                        case 21938:
                        case 21945:
                        case 21946:
                        case 21947:
                        case 21948:
                        case 21949:
                        case 21998:
                        case 22186:
                        case 22203:
                        case 25188:
                        case 30114:
                        case 30321:
                        case 2352003:
                        case 2807729:
                            i = 2;
                            break;
                        case 134:
                        case 17026:
                        case 21358:
                        case 2274716:
                            i = 3;
                            break;
                        case 160:
                        case 166:
                        case 174:
                        case 183:
                        case 187:
                        case 224:
                        case 225:
                        case 16868:
                        case 18407:
                        case 19899:
                        case 20532:
                        case 20533:
                        case 21936:
                        case 21968:
                        case 25152:
                        case 28032:
                        case 30113:
                        case 30320:
                        case 290298740:
                        case 357149030:
                        case 374648427:
                        case 408125543:
                        case 440786851:
                        case 475249515:
                        case 524531317:
                            i = 1;
                            break;
                        case 161:
                        case 163:
                        case 165:
                        case 16877:
                        case 16981:
                        case 18402:
                        case 21419:
                        case 25506:
                        case 30322:
                            i = 4;
                            break;
                        case 181:
                        case 17545:
                        case 21969:
                        case 21970:
                        case 21971:
                        case 21972:
                        case 21973:
                        case 21974:
                        case 21975:
                        case 21976:
                        case 21977:
                        case 21978:
                        case 30323:
                        case 30324:
                        case 30325:
                            i = 5;
                            break;
                        default:
                            i = 0;
                            break;
                    }
                    if (i == 0) {
                        extractorInput3.skipFully((int) defaultEbmlReader.elementContentSize);
                        defaultEbmlReader.elementState = (byte) 0;
                        z3 = false;
                        r4 = 1;
                    } else if (i == 1) {
                        long position = extractorInput3.getPosition();
                        arrayDeque.push(new DefaultEbmlReader.MasterElement(defaultEbmlReader.elementId, defaultEbmlReader.elementContentSize + position));
                        defaultEbmlReader.processor.startMasterElement(defaultEbmlReader.elementId, position, defaultEbmlReader.elementContentSize);
                        z2 = false;
                        defaultEbmlReader.elementState = (byte) 0;
                        extractorInput2 = extractorInput3;
                    } else if (i == 2) {
                        long j4 = defaultEbmlReader.elementContentSize;
                        if (j4 > 8) {
                            throw ParserException.createForMalformedContainer(null, "Invalid integer size: " + defaultEbmlReader.elementContentSize);
                        }
                        connectionPool.integerElement(i12, defaultEbmlReader.readInteger(extractorInput3, (int) j4));
                        z2 = false;
                        defaultEbmlReader.elementState = (byte) 0;
                        extractorInput2 = extractorInput3;
                    } else if (i == 3) {
                        long j5 = defaultEbmlReader.elementContentSize;
                        if (j5 > 2147483647L) {
                            throw ParserException.createForMalformedContainer(null, "String element size: " + defaultEbmlReader.elementContentSize);
                        }
                        int i13 = (int) j5;
                        if (i13 == 0) {
                            str = "";
                            r15 = 0;
                        } else {
                            byte[] bArr3 = new byte[i13];
                            extractorInput3.readFully(bArr3, 0, i13);
                            while (i13 > 0 && bArr3[i13 - 1] == 0) {
                                i13--;
                            }
                            r15 = 0;
                            str = new String(bArr3, 0, i13);
                        }
                        connectionPool.stringElement(i12, str);
                        defaultEbmlReader.elementState = r15;
                        z2 = r15;
                        extractorInput2 = extractorInput3;
                    } else if (i == 4) {
                        connectionPool.binaryElement(i12, (int) defaultEbmlReader.elementContentSize, extractorInput3);
                        z2 = false;
                        defaultEbmlReader.elementState = (byte) 0;
                        extractorInput2 = extractorInput3;
                    } else {
                        if (i != 5) {
                            throw ParserException.createForMalformedContainer(null, "Invalid element type " + i);
                        }
                        long j6 = defaultEbmlReader.elementContentSize;
                        if (j6 != 4 && j6 != 8) {
                            throw ParserException.createForMalformedContainer(null, "Invalid float size: " + defaultEbmlReader.elementContentSize);
                        }
                        int i14 = (int) j6;
                        double dIntBitsToFloat = i14 == 4 ? Float.intBitsToFloat((int) r4) : Double.longBitsToDouble(defaultEbmlReader.readInteger(extractorInput3, i14));
                        MatroskaExtractor matroskaExtractor2 = (MatroskaExtractor) connectionPool.delegate;
                        if (i12 == 181) {
                            matroskaExtractor2.assertInTrackEntry(i12);
                            matroskaExtractor2.currentTrack.sampleRate = (int) dIntBitsToFloat;
                        } else if (i12 != 17545) {
                            switch (i12) {
                                case 21969:
                                    matroskaExtractor2.assertInTrackEntry(i12);
                                    matroskaExtractor2.currentTrack.primaryRChromaticityX = (float) dIntBitsToFloat;
                                    break;
                                case 21970:
                                    matroskaExtractor2.assertInTrackEntry(i12);
                                    matroskaExtractor2.currentTrack.primaryRChromaticityY = (float) dIntBitsToFloat;
                                    break;
                                case 21971:
                                    matroskaExtractor2.assertInTrackEntry(i12);
                                    matroskaExtractor2.currentTrack.primaryGChromaticityX = (float) dIntBitsToFloat;
                                    break;
                                case 21972:
                                    matroskaExtractor2.assertInTrackEntry(i12);
                                    matroskaExtractor2.currentTrack.primaryGChromaticityY = (float) dIntBitsToFloat;
                                    break;
                                case 21973:
                                    matroskaExtractor2.assertInTrackEntry(i12);
                                    matroskaExtractor2.currentTrack.primaryBChromaticityX = (float) dIntBitsToFloat;
                                    break;
                                case 21974:
                                    matroskaExtractor2.assertInTrackEntry(i12);
                                    matroskaExtractor2.currentTrack.primaryBChromaticityY = (float) dIntBitsToFloat;
                                    break;
                                case 21975:
                                    matroskaExtractor2.assertInTrackEntry(i12);
                                    matroskaExtractor2.currentTrack.whitePointChromaticityX = (float) dIntBitsToFloat;
                                    break;
                                case 21976:
                                    matroskaExtractor2.assertInTrackEntry(i12);
                                    matroskaExtractor2.currentTrack.whitePointChromaticityY = (float) dIntBitsToFloat;
                                    break;
                                case 21977:
                                    matroskaExtractor2.assertInTrackEntry(i12);
                                    matroskaExtractor2.currentTrack.maxMasteringLuminance = (float) dIntBitsToFloat;
                                    break;
                                case 21978:
                                    matroskaExtractor2.assertInTrackEntry(i12);
                                    matroskaExtractor2.currentTrack.minMasteringLuminance = (float) dIntBitsToFloat;
                                    break;
                                default:
                                    switch (i12) {
                                        case 30323:
                                            matroskaExtractor2.assertInTrackEntry(i12);
                                            matroskaExtractor2.currentTrack.projectionPoseYaw = (float) dIntBitsToFloat;
                                            break;
                                        case 30324:
                                            matroskaExtractor2.assertInTrackEntry(i12);
                                            matroskaExtractor2.currentTrack.projectionPosePitch = (float) dIntBitsToFloat;
                                            break;
                                        case 30325:
                                            matroskaExtractor2.assertInTrackEntry(i12);
                                            matroskaExtractor2.currentTrack.projectionPoseRoll = (float) dIntBitsToFloat;
                                            break;
                                    }
                            }
                        } else {
                            matroskaExtractor2.durationTimecode = (long) dIntBitsToFloat;
                        }
                        z2 = false;
                        defaultEbmlReader.elementState = (byte) 0;
                        extractorInput2 = extractorInput3;
                    }
                } else {
                    ConnectionPool connectionPool2 = defaultEbmlReader.processor;
                    int i15 = ((DefaultEbmlReader.MasterElement) arrayDeque.pop()).elementId;
                    MatroskaExtractor matroskaExtractor3 = (MatroskaExtractor) connectionPool2.delegate;
                    ?? r82 = matroskaExtractor3.perTrackCues;
                    ?? r9 = matroskaExtractor3.tracks;
                    matroskaExtractor3.extractorOutput.getClass();
                    if (i15 != 160) {
                        if (i15 == 174) {
                            Track track = matroskaExtractor3.currentTrack;
                            track.getClass();
                            String str6 = track.codecId;
                            if (str6 == null) {
                                throw ParserException.createForMalformedContainer(null, "CodecId is missing in TrackEntry element");
                            }
                            switch (str6) {
                                case "V_MPEG4/ISO/AP":
                                case "V_MPEG4/ISO/SP":
                                case "A_MS/ACM":
                                case "A_TRUEHD":
                                case "A_VORBIS":
                                case "A_MPEG/L2":
                                case "A_MPEG/L3":
                                case "V_MS/VFW/FOURCC":
                                case "S_DVBSUB":
                                case "V_MPEG4/ISO/ASP":
                                case "V_MPEG4/ISO/AVC":
                                case "S_VOBSUB":
                                case "A_DTS/LOSSLESS":
                                case "A_AAC":
                                case "A_AC3":
                                case "A_DTS":
                                case "V_AV1":
                                case "V_VP8":
                                case "V_VP9":
                                case "S_HDMV/PGS":
                                case "V_THEORA":
                                case "A_DTS/EXPRESS":
                                case "A_PCM/FLOAT/IEEE":
                                case "A_PCM/INT/BIG":
                                case "A_PCM/INT/LIT":
                                case "S_TEXT/ASS":
                                case "S_TEXT/SSA":
                                case "V_MPEGH/ISO/HEVC":
                                case "S_TEXT/WEBVTT":
                                case "S_TEXT/UTF8":
                                case "V_MPEG2":
                                case "A_EAC3":
                                case "A_FLAC":
                                case "A_OPUS":
                                    int i16 = track.number;
                                    switch (str6.hashCode()) {
                                        case -2095576542:
                                            if (str6.equals("V_MPEG4/ISO/AP")) {
                                                c = 0;
                                                break;
                                            } else {
                                                c = 65535;
                                                break;
                                            }
                                        case -2095575984:
                                            if (str6.equals("V_MPEG4/ISO/SP")) {
                                                c = 1;
                                                break;
                                            }
                                            break;
                                        case -1985379776:
                                            if (str6.equals("A_MS/ACM")) {
                                                c = 2;
                                                break;
                                            }
                                            break;
                                        case -1784763192:
                                            if (str6.equals("A_TRUEHD")) {
                                                c = 3;
                                                break;
                                            }
                                            break;
                                        case -1730367663:
                                            if (str6.equals("A_VORBIS")) {
                                                c = 4;
                                                break;
                                            }
                                            break;
                                        case -1482641358:
                                            if (str6.equals("A_MPEG/L2")) {
                                                c = 5;
                                                break;
                                            }
                                            break;
                                        case -1482641357:
                                            if (str6.equals("A_MPEG/L3")) {
                                                c = 6;
                                                break;
                                            }
                                            break;
                                        case -1373388978:
                                            if (str6.equals("V_MS/VFW/FOURCC")) {
                                                c = 7;
                                                break;
                                            }
                                            break;
                                        case -933872740:
                                            if (str6.equals("S_DVBSUB")) {
                                                c = '\b';
                                                break;
                                            }
                                            break;
                                        case -538363189:
                                            if (str6.equals("V_MPEG4/ISO/ASP")) {
                                                c = '\t';
                                                break;
                                            }
                                            break;
                                        case -538363109:
                                            if (str6.equals("V_MPEG4/ISO/AVC")) {
                                                c = '\n';
                                                break;
                                            }
                                            break;
                                        case -425012669:
                                            if (str6.equals("S_VOBSUB")) {
                                                c = 11;
                                                break;
                                            }
                                            break;
                                        case -356037306:
                                            if (str6.equals("A_DTS/LOSSLESS")) {
                                                c = '\f';
                                                break;
                                            }
                                            break;
                                        case 62923557:
                                            if (str6.equals("A_AAC")) {
                                                c = '\r';
                                                break;
                                            }
                                            break;
                                        case 62923603:
                                            if (str6.equals("A_AC3")) {
                                                c = 14;
                                                break;
                                            }
                                            break;
                                        case 62927045:
                                            if (str6.equals("A_DTS")) {
                                                c = 15;
                                                break;
                                            }
                                            break;
                                        case 82318131:
                                            if (str6.equals("V_AV1")) {
                                                c = 16;
                                                break;
                                            }
                                            break;
                                        case 82338133:
                                            if (str6.equals("V_VP8")) {
                                                c = 17;
                                                break;
                                            }
                                            break;
                                        case 82338134:
                                            if (str6.equals("V_VP9")) {
                                                c = 18;
                                                break;
                                            }
                                            break;
                                        case 99146302:
                                            if (str6.equals("S_HDMV/PGS")) {
                                                c = 19;
                                                break;
                                            }
                                            break;
                                        case 444813526:
                                            if (str6.equals("V_THEORA")) {
                                                c = 20;
                                                break;
                                            }
                                            break;
                                        case 542569478:
                                            if (str6.equals("A_DTS/EXPRESS")) {
                                                c = 21;
                                                break;
                                            }
                                            break;
                                        case 635596514:
                                            if (str6.equals("A_PCM/FLOAT/IEEE")) {
                                                c = 22;
                                                break;
                                            }
                                            break;
                                        case 725948237:
                                            if (str6.equals("A_PCM/INT/BIG")) {
                                                c = 23;
                                                break;
                                            }
                                            break;
                                        case 725957860:
                                            if (str6.equals("A_PCM/INT/LIT")) {
                                                c = 24;
                                                break;
                                            }
                                            break;
                                        case 738597099:
                                            if (str6.equals("S_TEXT/ASS")) {
                                                c = 25;
                                                break;
                                            }
                                            break;
                                        case 738614379:
                                            if (str6.equals("S_TEXT/SSA")) {
                                                c = 26;
                                                break;
                                            }
                                            break;
                                        case 855502857:
                                            if (str6.equals("V_MPEGH/ISO/HEVC")) {
                                                c = 27;
                                                break;
                                            }
                                            break;
                                        case 1045209816:
                                            if (str6.equals("S_TEXT/WEBVTT")) {
                                                c = 28;
                                                break;
                                            }
                                            break;
                                        case 1422270023:
                                            if (str6.equals("S_TEXT/UTF8")) {
                                                c = 29;
                                                break;
                                            }
                                            break;
                                        case 1809237540:
                                            if (str6.equals("V_MPEG2")) {
                                                c = 30;
                                                break;
                                            }
                                            break;
                                        case 1950749482:
                                            if (str6.equals("A_EAC3")) {
                                                c = 31;
                                                break;
                                            }
                                            break;
                                        case 1950789798:
                                            if (str6.equals("A_FLAC")) {
                                                c = ' ';
                                                break;
                                            }
                                            break;
                                        case 1951062397:
                                            if (str6.equals("A_OPUS")) {
                                                c = '!';
                                                break;
                                            }
                                            break;
                                    }
                                    String str7 = "video/x-unknown";
                                    switch (c) {
                                        case 0:
                                        case 1:
                                        case '\t':
                                            byte[] bArr4 = track.codecPrivate;
                                            listSingletonList = bArr4 == null ? null : Collections.singletonList(bArr4);
                                            str7 = "video/mp4v-es";
                                            listOf = listSingletonList;
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            list4 = listOf;
                                            str3 = null;
                                            list3 = list4;
                                            if (track.dolbyVisionConfigBytes != null && (joiner = Joiner.parse(new ParsableByteArray(track.dolbyVisionConfigBytes))) != null) {
                                                str3 = joiner.separator;
                                                str7 = "video/dolby-vision";
                                            }
                                            int i17 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                                builder.channelCount = track.channelCount;
                                                builder.sampleRate = track.sampleRate;
                                                builder.pcmEncoding = pcmEncoding;
                                            } else if (MimeTypes.isVideo(str7)) {
                                                if (track.displayUnit == 0) {
                                                    int i18 = track.displayWidth;
                                                    i4 = -1;
                                                    if (i18 == -1) {
                                                        i18 = track.width;
                                                    }
                                                    track.displayWidth = i18;
                                                    int i19 = track.displayHeight;
                                                    if (i19 == -1) {
                                                        i19 = track.height;
                                                    }
                                                    track.displayHeight = i19;
                                                } else {
                                                    i4 = -1;
                                                }
                                                float f = (track.displayWidth == i4 || (i5 = track.displayHeight) == i4) ? -1.0f : (track.height * r0) / (track.width * i5);
                                                if (track.hasColorInfo) {
                                                    if (track.primaryRChromaticityX == -1.0f || track.primaryRChromaticityY == -1.0f || track.primaryGChromaticityX == -1.0f || track.primaryGChromaticityY == -1.0f || track.primaryBChromaticityX == -1.0f || track.primaryBChromaticityY == -1.0f || track.whitePointChromaticityX == -1.0f || track.whitePointChromaticityY == -1.0f || track.maxMasteringLuminance == -1.0f || track.minMasteringLuminance == -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        byte[] bArr5 = new byte[25];
                                                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr5).order(ByteOrder.LITTLE_ENDIAN);
                                                        byteBufferOrder.put((byte) 0);
                                                        byteBufferOrder.putShort((short) ((track.primaryRChromaticityX * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((track.primaryRChromaticityY * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((track.primaryGChromaticityX * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((track.primaryGChromaticityY * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((track.primaryBChromaticityX * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((track.primaryBChromaticityY * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((track.whitePointChromaticityX * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((track.whitePointChromaticityY * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) (track.maxMasteringLuminance + 0.5f));
                                                        byteBufferOrder.putShort((short) (track.minMasteringLuminance + 0.5f));
                                                        byteBufferOrder.putShort((short) track.maxContentLuminance);
                                                        byteBufferOrder.putShort((short) track.maxFrameAverageLuminance);
                                                        bArr = bArr5;
                                                    }
                                                    int i20 = track.colorSpace;
                                                    int i21 = track.colorRange;
                                                    int i22 = track.colorTransfer;
                                                    int i23 = track.bitsPerChannel;
                                                    colorInfo = new ColorInfo(i20, i21, i22, bArr, i23, i23);
                                                } else {
                                                    colorInfo = null;
                                                }
                                                String str8 = track.name;
                                                int iIntValue = (str8 == null || !map.containsKey(str8)) ? -1 : ((Integer) map.get(track.name)).intValue();
                                                if (track.projectionType == 0 && Float.compare(track.projectionPoseYaw, CropImageView.DEFAULT_ASPECT_RATIO) == 0 && Float.compare(track.projectionPosePitch, CropImageView.DEFAULT_ASPECT_RATIO) == 0) {
                                                    if (Float.compare(track.projectionPoseRoll, CropImageView.DEFAULT_ASPECT_RATIO) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(track.projectionPoseRoll, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(track.projectionPoseRoll, -180.0f) == 0 || Float.compare(track.projectionPoseRoll, 180.0f) == 0) {
                                                        iIntValue = 180;
                                                    } else if (Float.compare(track.projectionPoseRoll, -90.0f) == 0) {
                                                        iIntValue = 270;
                                                    }
                                                }
                                                builder.width = track.width;
                                                builder.height = track.height;
                                                builder.pixelWidthHeightRatio = f;
                                                builder.rotationDegrees = iIntValue;
                                                builder.projectionData = track.projectionData;
                                                builder.stereoMode = track.stereoMode;
                                                builder.colorInfo = colorInfo;
                                            } else if (!"application/x-subrip".equals(str7) && !"text/x-ssa".equals(str7) && !"text/vtt".equals(str7) && !"application/vobsub".equals(str7) && !"application/pgs".equals(str7) && !"application/dvbsubs".equals(str7)) {
                                                throw ParserException.createForMalformedContainer(null, "Unexpected MIME type.");
                                            }
                                            str5 = track.name;
                                            if (str5 != null && !map.containsKey(str5)) {
                                                builder.label = track.name;
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i17;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 2:
                                            ParsableByteArray parsableByteArray = new ParsableByteArray(track.getCodecPrivate(track.codecId));
                                            try {
                                                int littleEndianUnsignedShort = parsableByteArray.readLittleEndianUnsignedShort();
                                                if (littleEndianUnsignedShort != 1) {
                                                    if (littleEndianUnsignedShort == 65534) {
                                                        parsableByteArray.setPosition(24);
                                                        long j7 = parsableByteArray.readLong();
                                                        UUID uuid = WAVE_SUBFORMAT_PCM;
                                                        if (j7 != uuid.getMostSignificantBits() || parsableByteArray.readLong() != uuid.getLeastSignificantBits()) {
                                                        }
                                                        str7 = "audio/x-unknown";
                                                        pcmEncoding = -1;
                                                        i3 = -1;
                                                        str3 = null;
                                                        list3 = null;
                                                        if (track.dolbyVisionConfigBytes != null) {
                                                            str3 = joiner.separator;
                                                            str7 = "video/dolby-vision";
                                                            break;
                                                        }
                                                        int i172 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                                        builder = new Format.Builder();
                                                        zIsAudio = MimeTypes.isAudio(str7);
                                                        Map map2 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                        if (zIsAudio) {
                                                        }
                                                        str5 = track.name;
                                                        if (str5 != null) {
                                                            builder.label = track.name;
                                                            break;
                                                        }
                                                        builder.id = Integer.toString(i16);
                                                        builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                                        builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                                        builder.maxInputSize = i3;
                                                        builder.language = track.language;
                                                        builder.selectionFlags = i172;
                                                        builder.initializationData = list3;
                                                        builder.codecs = str3;
                                                        builder.drmInitData = track.drmInitData;
                                                        track.format = new Format(builder);
                                                        track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                                        r9.put(track.number, track);
                                                    }
                                                    Log.w("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                    str7 = "audio/x-unknown";
                                                    pcmEncoding = -1;
                                                    i3 = -1;
                                                    str3 = null;
                                                    list3 = null;
                                                    if (track.dolbyVisionConfigBytes != null) {
                                                    }
                                                    int i1722 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                                    builder = new Format.Builder();
                                                    zIsAudio = MimeTypes.isAudio(str7);
                                                    Map map22 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                    if (zIsAudio) {
                                                    }
                                                    str5 = track.name;
                                                    if (str5 != null) {
                                                    }
                                                    builder.id = Integer.toString(i16);
                                                    builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                                    builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                                    builder.maxInputSize = i3;
                                                    builder.language = track.language;
                                                    builder.selectionFlags = i1722;
                                                    builder.initializationData = list3;
                                                    builder.codecs = str3;
                                                    builder.drmInitData = track.drmInitData;
                                                    track.format = new Format(builder);
                                                    track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                                    r9.put(track.number, track);
                                                }
                                                int i24 = track.audioBitDepth;
                                                String str9 = Util.DEVICE_DEBUG_INFO;
                                                pcmEncoding = Util.getPcmEncoding(i24, ByteOrder.LITTLE_ENDIAN);
                                                if (pcmEncoding == 0) {
                                                    Log.w("MatroskaExtractor", "Unsupported PCM bit depth: " + track.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                                                    str7 = "audio/x-unknown";
                                                    pcmEncoding = -1;
                                                    i3 = -1;
                                                    str3 = null;
                                                    list3 = null;
                                                    if (track.dolbyVisionConfigBytes != null) {
                                                    }
                                                    int i17222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                                    builder = new Format.Builder();
                                                    zIsAudio = MimeTypes.isAudio(str7);
                                                    Map map222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                    if (zIsAudio) {
                                                    }
                                                    str5 = track.name;
                                                    if (str5 != null) {
                                                    }
                                                    builder.id = Integer.toString(i16);
                                                    builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                                    builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                                    builder.maxInputSize = i3;
                                                    builder.language = track.language;
                                                    builder.selectionFlags = i17222;
                                                    builder.initializationData = list3;
                                                    builder.codecs = str3;
                                                    builder.drmInitData = track.drmInitData;
                                                    track.format = new Format(builder);
                                                    track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                                    r9.put(track.number, track);
                                                }
                                                str7 = "audio/raw";
                                                i3 = -1;
                                                str3 = null;
                                                list3 = null;
                                                if (track.dolbyVisionConfigBytes != null) {
                                                }
                                                int i172222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                                builder = new Format.Builder();
                                                zIsAudio = MimeTypes.isAudio(str7);
                                                Map map2222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                if (zIsAudio) {
                                                }
                                                str5 = track.name;
                                                if (str5 != null) {
                                                }
                                                builder.id = Integer.toString(i16);
                                                builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                                builder.maxInputSize = i3;
                                                builder.language = track.language;
                                                builder.selectionFlags = i172222;
                                                builder.initializationData = list3;
                                                builder.codecs = str3;
                                                builder.drmInitData = track.drmInitData;
                                                track.format = new Format(builder);
                                                track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                                r9.put(track.number, track);
                                            } catch (ArrayIndexOutOfBoundsException unused) {
                                                throw ParserException.createForMalformedContainer(null, "Error parsing MS/ACM codec private");
                                            }
                                            break;
                                        case 3:
                                            track.trueHdSampleRechunker = new TrueHdSampleRechunker();
                                            str7 = "audio/true-hd";
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i1722222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map22222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i1722222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 4:
                                            byte[] codecPrivate = track.getCodecPrivate(str6);
                                            try {
                                                r2 = codecPrivate[0];
                                                try {
                                                    if (r2 != 2) {
                                                        throw ParserException.createForMalformedContainer(null, "Error parsing vorbis codec private");
                                                    }
                                                    int i25 = 0;
                                                    int i26 = 1;
                                                    while (true) {
                                                        int i27 = codecPrivate[i26] & 255;
                                                        if (i27 == 255) {
                                                            i25 += 255;
                                                            i26++;
                                                        } else {
                                                            int i28 = i26 + 1;
                                                            int i29 = i25 + i27;
                                                            int i30 = 0;
                                                            while (true) {
                                                                int i31 = codecPrivate[i28] & 255;
                                                                if (i31 == 255) {
                                                                    i30 += 255;
                                                                    i28++;
                                                                } else {
                                                                    int i32 = i28 + 1;
                                                                    int i33 = i30 + i31;
                                                                    if (codecPrivate[i32] != 1) {
                                                                        throw ParserException.createForMalformedContainer(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    byte[] bArr6 = new byte[i29];
                                                                    System.arraycopy(codecPrivate, i32, bArr6, 0, i29);
                                                                    int i34 = i32 + i29;
                                                                    if (codecPrivate[i34] != 3) {
                                                                        throw ParserException.createForMalformedContainer(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    int i35 = i34 + i33;
                                                                    if (codecPrivate[i35] != 5) {
                                                                        throw ParserException.createForMalformedContainer(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    byte[] bArr7 = new byte[codecPrivate.length - i35];
                                                                    System.arraycopy(codecPrivate, i35, bArr7, 0, codecPrivate.length - i35);
                                                                    ArrayList arrayList2 = new ArrayList(2);
                                                                    arrayList2.add(bArr6);
                                                                    arrayList2.add(bArr7);
                                                                    str7 = "audio/vorbis";
                                                                    i3 = 8192;
                                                                    arrayList = arrayList2;
                                                                    pcmEncoding = -1;
                                                                    list4 = arrayList;
                                                                    str3 = null;
                                                                    list3 = list4;
                                                                    if (track.dolbyVisionConfigBytes != null) {
                                                                    }
                                                                    int i17222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                                                    builder = new Format.Builder();
                                                                    zIsAudio = MimeTypes.isAudio(str7);
                                                                    Map map222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                                    if (zIsAudio) {
                                                                    }
                                                                    str5 = track.name;
                                                                    if (str5 != null) {
                                                                    }
                                                                    builder.id = Integer.toString(i16);
                                                                    builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                                                    builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                                                    builder.maxInputSize = i3;
                                                                    builder.language = track.language;
                                                                    builder.selectionFlags = i17222222;
                                                                    builder.initializationData = list3;
                                                                    builder.codecs = str3;
                                                                    builder.drmInitData = track.drmInitData;
                                                                    track.format = new Format(builder);
                                                                    track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                                                    r9.put(track.number, track);
                                                                }
                                                            }
                                                        }
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused2) {
                                                    throw ParserException.createForMalformedContainer(r2, "Error parsing vorbis codec private");
                                                }
                                            } catch (ArrayIndexOutOfBoundsException unused3) {
                                                r2 = 0;
                                            }
                                            break;
                                        case 5:
                                            str7 = "audio/mpeg-L2";
                                            pcmEncoding = -1;
                                            i3 = 4096;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i172222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map2222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i172222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 6:
                                            str7 = "audio/mpeg";
                                            pcmEncoding = -1;
                                            i3 = 4096;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i1722222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map22222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i1722222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 7:
                                            ParsableByteArray parsableByteArray2 = new ParsableByteArray(track.getCodecPrivate(track.codecId));
                                            try {
                                                parsableByteArray2.skipBytes(16);
                                                long littleEndianUnsignedInt = parsableByteArray2.readLittleEndianUnsignedInt();
                                                if (littleEndianUnsignedInt == 1482049860) {
                                                    try {
                                                        pair = new Pair("video/divx", null);
                                                        str2 = null;
                                                    } catch (ArrayIndexOutOfBoundsException unused4) {
                                                        runtimeException = null;
                                                        throw ParserException.createForMalformedContainer(runtimeException, "Error parsing FourCC private data");
                                                    }
                                                } else {
                                                    if (littleEndianUnsignedInt == 859189832) {
                                                        pair = new Pair("video/3gpp", null);
                                                    } else {
                                                        if (littleEndianUnsignedInt == 826496599) {
                                                            byte[] bArr8 = parsableByteArray2.data;
                                                            for (int i36 = parsableByteArray2.position + 20; i36 < bArr8.length - 4; i36++) {
                                                                if (bArr8[i36] == 0 && bArr8[i36 + 1] == 0 && bArr8[i36 + 2] == 1) {
                                                                    if (bArr8[i36 + 3] == 15) {
                                                                        pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr8, i36, bArr8.length)));
                                                                    }
                                                                }
                                                            }
                                                            runtimeException = null;
                                                            try {
                                                                throw ParserException.createForMalformedContainer(null, "Failed to find FourCC VC1 initialization data");
                                                            } catch (ArrayIndexOutOfBoundsException unused5) {
                                                                throw ParserException.createForMalformedContainer(runtimeException, "Error parsing FourCC private data");
                                                            }
                                                        }
                                                        Log.w("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                                        str2 = null;
                                                        pair = new Pair("video/x-unknown", null);
                                                    }
                                                    str2 = null;
                                                }
                                                str7 = (String) pair.first;
                                                str3 = str2;
                                                list = (List) pair.second;
                                                pcmEncoding = -1;
                                                i3 = -1;
                                                list3 = list;
                                                if (track.dolbyVisionConfigBytes != null) {
                                                }
                                                int i17222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                                builder = new Format.Builder();
                                                zIsAudio = MimeTypes.isAudio(str7);
                                                Map map222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                if (zIsAudio) {
                                                }
                                                str5 = track.name;
                                                if (str5 != null) {
                                                }
                                                builder.id = Integer.toString(i16);
                                                builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                                builder.maxInputSize = i3;
                                                builder.language = track.language;
                                                builder.selectionFlags = i17222222222;
                                                builder.initializationData = list3;
                                                builder.codecs = str3;
                                                builder.drmInitData = track.drmInitData;
                                                track.format = new Format(builder);
                                                track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                                r9.put(track.number, track);
                                            } catch (ArrayIndexOutOfBoundsException unused6) {
                                                runtimeException = null;
                                            }
                                            break;
                                        case '\b':
                                            byte[] bArr9 = new byte[4];
                                            System.arraycopy(track.getCodecPrivate(str6), 0, bArr9, 0, 4);
                                            listOf = ImmutableList.of((Object) bArr9);
                                            str7 = "application/dvbsubs";
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            list4 = listOf;
                                            str3 = null;
                                            list3 = list4;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i172222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map2222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i172222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case '\n':
                                            AvcConfig avcConfig = AvcConfig.parse(new ParsableByteArray(track.getCodecPrivate(track.codecId)));
                                            ArrayList arrayList3 = avcConfig.initializationData;
                                            track.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                                            str4 = avcConfig.codecs;
                                            str7 = "video/avc";
                                            list2 = arrayList3;
                                            str3 = str4;
                                            list = list2;
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            list3 = list;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i1722222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map22222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i1722222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 11:
                                            listOf = ImmutableList.of((Object) track.getCodecPrivate(str6));
                                            str7 = "application/vobsub";
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            list4 = listOf;
                                            str3 = null;
                                            list3 = list4;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i17222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i17222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                                            str7 = "audio/vnd.dts.hd";
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i172222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map2222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i172222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case '\r':
                                            List listSingletonList2 = Collections.singletonList(track.getCodecPrivate(str6));
                                            byte[] bArr10 = track.codecPrivate;
                                            NavOptions.Builder audioSpecificConfig = AacUtil.parseAudioSpecificConfig(new VorbisBitArray(bArr10, bArr10.length), false);
                                            track.sampleRate = audioSpecificConfig.enterAnim;
                                            track.channelCount = audioSpecificConfig.exitAnim;
                                            str7 = "audio/mp4a-latm";
                                            list = listSingletonList2;
                                            str3 = audioSpecificConfig.popUpToRoute;
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            list3 = list;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i1722222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map22222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i1722222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 14:
                                            str7 = "audio/ac3";
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i17222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i17222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 15:
                                        case 21:
                                            track.waitingForDtsAnalysis = true;
                                            str7 = "audio/vnd.dts";
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i172222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map2222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i172222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 16:
                                            byte[] bArr11 = track.codecPrivate;
                                            listSingletonList = bArr11 == null ? null : ImmutableList.of((Object) bArr11);
                                            str7 = "video/av01";
                                            listOf = listSingletonList;
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            list4 = listOf;
                                            str3 = null;
                                            list3 = list4;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i1722222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map22222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i1722222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 17:
                                            str7 = "video/x-vnd.on2.vp8";
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i17222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i17222222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 18:
                                            byte[] bArr12 = track.codecPrivate;
                                            listSingletonList = bArr12 == null ? null : ImmutableList.of((Object) bArr12);
                                            str7 = "video/x-vnd.on2.vp9";
                                            listOf = listSingletonList;
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            list4 = listOf;
                                            str3 = null;
                                            list3 = list4;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i172222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map2222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i172222222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 19:
                                            str7 = "application/pgs";
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i1722222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map22222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i1722222222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 20:
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i17222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i17222222222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 22:
                                            if (track.audioBitDepth == 32) {
                                                str7 = "audio/raw";
                                                pcmEncoding = 4;
                                                i3 = -1;
                                                str3 = null;
                                                list3 = null;
                                                if (track.dolbyVisionConfigBytes != null) {
                                                }
                                                int i172222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                                builder = new Format.Builder();
                                                zIsAudio = MimeTypes.isAudio(str7);
                                                Map map2222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                if (zIsAudio) {
                                                }
                                                str5 = track.name;
                                                if (str5 != null) {
                                                }
                                                builder.id = Integer.toString(i16);
                                                builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                                builder.maxInputSize = i3;
                                                builder.language = track.language;
                                                builder.selectionFlags = i172222222222222222222222;
                                                builder.initializationData = list3;
                                                builder.codecs = str3;
                                                builder.drmInitData = track.drmInitData;
                                                track.format = new Format(builder);
                                                track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                                r9.put(track.number, track);
                                            } else {
                                                Log.w("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + track.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                                                str7 = "audio/x-unknown";
                                                pcmEncoding = -1;
                                                i3 = -1;
                                                str3 = null;
                                                list3 = null;
                                                if (track.dolbyVisionConfigBytes != null) {
                                                }
                                                int i1722222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                                builder = new Format.Builder();
                                                zIsAudio = MimeTypes.isAudio(str7);
                                                Map map22222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                if (zIsAudio) {
                                                }
                                                str5 = track.name;
                                                if (str5 != null) {
                                                }
                                                builder.id = Integer.toString(i16);
                                                builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                                builder.maxInputSize = i3;
                                                builder.language = track.language;
                                                builder.selectionFlags = i1722222222222222222222222;
                                                builder.initializationData = list3;
                                                builder.codecs = str3;
                                                builder.drmInitData = track.drmInitData;
                                                track.format = new Format(builder);
                                                track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                                r9.put(track.number, track);
                                            }
                                            break;
                                        case 23:
                                            int i37 = track.audioBitDepth;
                                            if (i37 == 8) {
                                                str7 = "audio/raw";
                                                pcmEncoding = 3;
                                                i3 = -1;
                                                str3 = null;
                                                list3 = null;
                                                if (track.dolbyVisionConfigBytes != null) {
                                                }
                                                int i17222222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                                builder = new Format.Builder();
                                                zIsAudio = MimeTypes.isAudio(str7);
                                                Map map222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                if (zIsAudio) {
                                                }
                                                str5 = track.name;
                                                if (str5 != null) {
                                                }
                                                builder.id = Integer.toString(i16);
                                                builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                                builder.maxInputSize = i3;
                                                builder.language = track.language;
                                                builder.selectionFlags = i17222222222222222222222222;
                                                builder.initializationData = list3;
                                                builder.codecs = str3;
                                                builder.drmInitData = track.drmInitData;
                                                track.format = new Format(builder);
                                                track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                                r9.put(track.number, track);
                                            } else {
                                                if (i37 == 16) {
                                                    pcmEncoding = WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                                                } else if (i37 == 24) {
                                                    pcmEncoding = 1342177280;
                                                } else if (i37 == 32) {
                                                    pcmEncoding = 1610612736;
                                                } else {
                                                    Log.w("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + track.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                                                    str7 = "audio/x-unknown";
                                                    pcmEncoding = -1;
                                                    i3 = -1;
                                                    str3 = null;
                                                    list3 = null;
                                                    if (track.dolbyVisionConfigBytes != null) {
                                                    }
                                                    int i172222222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                                    builder = new Format.Builder();
                                                    zIsAudio = MimeTypes.isAudio(str7);
                                                    Map map2222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                    if (zIsAudio) {
                                                    }
                                                    str5 = track.name;
                                                    if (str5 != null) {
                                                    }
                                                    builder.id = Integer.toString(i16);
                                                    builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                                    builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                                    builder.maxInputSize = i3;
                                                    builder.language = track.language;
                                                    builder.selectionFlags = i172222222222222222222222222;
                                                    builder.initializationData = list3;
                                                    builder.codecs = str3;
                                                    builder.drmInitData = track.drmInitData;
                                                    track.format = new Format(builder);
                                                    track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                                    r9.put(track.number, track);
                                                }
                                                str7 = "audio/raw";
                                                i3 = -1;
                                                str3 = null;
                                                list3 = null;
                                                if (track.dolbyVisionConfigBytes != null) {
                                                }
                                                int i1722222222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                                builder = new Format.Builder();
                                                zIsAudio = MimeTypes.isAudio(str7);
                                                Map map22222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                if (zIsAudio) {
                                                }
                                                str5 = track.name;
                                                if (str5 != null) {
                                                }
                                                builder.id = Integer.toString(i16);
                                                builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                                builder.maxInputSize = i3;
                                                builder.language = track.language;
                                                builder.selectionFlags = i1722222222222222222222222222;
                                                builder.initializationData = list3;
                                                builder.codecs = str3;
                                                builder.drmInitData = track.drmInitData;
                                                track.format = new Format(builder);
                                                track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                                r9.put(track.number, track);
                                            }
                                            break;
                                        case 24:
                                            int i38 = track.audioBitDepth;
                                            String str10 = Util.DEVICE_DEBUG_INFO;
                                            pcmEncoding = Util.getPcmEncoding(i38, ByteOrder.LITTLE_ENDIAN);
                                            if (pcmEncoding == 0) {
                                                Log.w("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + track.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                                                str7 = "audio/x-unknown";
                                                pcmEncoding = -1;
                                                i3 = -1;
                                                str3 = null;
                                                list3 = null;
                                                if (track.dolbyVisionConfigBytes != null) {
                                                }
                                                int i17222222222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                                builder = new Format.Builder();
                                                zIsAudio = MimeTypes.isAudio(str7);
                                                Map map222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                if (zIsAudio) {
                                                }
                                                str5 = track.name;
                                                if (str5 != null) {
                                                }
                                                builder.id = Integer.toString(i16);
                                                builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                                builder.maxInputSize = i3;
                                                builder.language = track.language;
                                                builder.selectionFlags = i17222222222222222222222222222;
                                                builder.initializationData = list3;
                                                builder.codecs = str3;
                                                builder.drmInitData = track.drmInitData;
                                                track.format = new Format(builder);
                                                track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                                r9.put(track.number, track);
                                            }
                                            str7 = "audio/raw";
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i172222222222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map2222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i172222222222222222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 25:
                                        case 26:
                                            listOf = ImmutableList.of((Object) SSA_DIALOGUE_FORMAT, (Object) track.getCodecPrivate(str6));
                                            str7 = "text/x-ssa";
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            list4 = listOf;
                                            str3 = null;
                                            list3 = list4;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i1722222222222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map22222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i1722222222222222222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 27:
                                            HevcConfig impl = HevcConfig.parseImpl(new ParsableByteArray(track.getCodecPrivate(track.codecId)), false, null);
                                            List list6 = impl.initializationData;
                                            track.nalUnitLengthFieldLength = impl.nalUnitLengthFieldLength;
                                            str4 = impl.codecs;
                                            str7 = "video/hevc";
                                            list2 = list6;
                                            str3 = str4;
                                            list = list2;
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            list3 = list;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i17222222222222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i17222222222222222222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 28:
                                            str7 = "text/vtt";
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i172222222222222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map2222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i172222222222222222222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 29:
                                            str7 = "application/x-subrip";
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i1722222222222222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map22222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i1722222222222222222222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 30:
                                            str7 = "video/mpeg2";
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i17222222222222222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map222222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i17222222222222222222222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case 31:
                                            str7 = "audio/eac3";
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i172222222222222222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map2222222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i172222222222222222222222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case ' ':
                                            listSingletonList = Collections.singletonList(track.getCodecPrivate(str6));
                                            str7 = "audio/flac";
                                            listOf = listSingletonList;
                                            pcmEncoding = -1;
                                            i3 = -1;
                                            list4 = listOf;
                                            str3 = null;
                                            list3 = list4;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i1722222222222222222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map22222222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i1722222222222222222222222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        case '!':
                                            ArrayList arrayList4 = new ArrayList(3);
                                            arrayList4.add(track.getCodecPrivate(track.codecId));
                                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                            arrayList4.add(byteBufferAllocate.order(byteOrder).putLong(track.codecDelayNs).array());
                                            arrayList4.add(ByteBuffer.allocate(8).order(byteOrder).putLong(track.seekPreRollNs).array());
                                            str7 = "audio/opus";
                                            i3 = 5760;
                                            arrayList = arrayList4;
                                            pcmEncoding = -1;
                                            list4 = arrayList;
                                            str3 = null;
                                            list3 = list4;
                                            if (track.dolbyVisionConfigBytes != null) {
                                            }
                                            int i17222222222222222222222222222222222222 = (track.flagDefault ? 1 : 0) | (track.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            zIsAudio = MimeTypes.isAudio(str7);
                                            Map map222222222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (zIsAudio) {
                                            }
                                            str5 = track.name;
                                            if (str5 != null) {
                                            }
                                            builder.id = Integer.toString(i16);
                                            builder.containerMimeType = MimeTypes.normalizeMimeType(track.isWebm ? "video/webm" : "video/x-matroska");
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str7);
                                            builder.maxInputSize = i3;
                                            builder.language = track.language;
                                            builder.selectionFlags = i17222222222222222222222222222222222222;
                                            builder.initializationData = list3;
                                            builder.codecs = str3;
                                            builder.drmInitData = track.drmInitData;
                                            track.format = new Format(builder);
                                            track.output = matroskaExtractor3.extractorOutput.track(track.number, track.type);
                                            r9.put(track.number, track);
                                            break;
                                        default:
                                            throw ParserException.createForMalformedContainer(null, "Unrecognized codec identifier.");
                                    }
                                default:
                                    matroskaExtractor3.currentTrack = null;
                                    break;
                            }
                        } else if (i15 != 183) {
                            if (i15 == 19899) {
                                int i39 = matroskaExtractor3.seekEntryId;
                                if (i39 != -1) {
                                    long j8 = matroskaExtractor3.seekEntryPosition;
                                    if (j8 != -1) {
                                        if (i39 == 475249515) {
                                            matroskaExtractor3.cuesContentPosition = j8;
                                        }
                                    }
                                }
                                throw ParserException.createForMalformedContainer(null, "Mandatory element SeekID or SeekPosition not found");
                            }
                            if (i15 == 25152) {
                                matroskaExtractor3.assertInTrackEntry(i15);
                                Track track2 = matroskaExtractor3.currentTrack;
                                if (track2.hasContentEncryption) {
                                    TrackOutput.CryptoData cryptoData = track2.cryptoData;
                                    if (cryptoData == null) {
                                        throw ParserException.createForMalformedContainer(null, "Encrypted Track found but ContentEncKeyID was not found");
                                    }
                                    track2.drmInitData = new DrmInitData(null, true, new DrmInitData.SchemeData(C.UUID_NIL, null, "video/webm", cryptoData.encryptionKey));
                                }
                            } else if (i15 == 28032) {
                                matroskaExtractor3.assertInTrackEntry(i15);
                                Track track3 = matroskaExtractor3.currentTrack;
                                if (track3.hasContentEncryption && track3.sampleStrippedBytes != null) {
                                    throw ParserException.createForMalformedContainer(null, "Combining encryption and compression is not supported");
                                }
                            } else if (i15 == 357149030) {
                                if (matroskaExtractor3.timecodeScale == -9223372036854775807L) {
                                    matroskaExtractor3.timecodeScale = 1000000L;
                                }
                                long j9 = matroskaExtractor3.durationTimecode;
                                if (j9 != -9223372036854775807L) {
                                    matroskaExtractor3.durationUs = matroskaExtractor3.scaleTimecodeToUs(j9);
                                }
                            } else if (i15 != 374648427) {
                                if (i15 == 475249515 && !matroskaExtractor3.sentSeekMap) {
                                    ?? r6 = z3;
                                    while (true) {
                                        if (r6 < r82.size()) {
                                            if (((List) r82.valueAt(r6)).isEmpty()) {
                                                r6++;
                                            } else if (matroskaExtractor3.durationUs != -9223372036854775807L) {
                                                for (?? r62 = z3; r62 < r82.size(); r62++) {
                                                    Collections.sort((List) r82.valueAt(r62));
                                                }
                                                matroskaExtractor3.extractorOutput.seekMap(new MatroskaSeekMap(r82, matroskaExtractor3.durationUs, matroskaExtractor3.primarySeekTrackNumber, matroskaExtractor3.segmentContentPosition, matroskaExtractor3.segmentContentSize));
                                            }
                                        }
                                    }
                                    matroskaExtractor3.extractorOutput.seekMap(new SeekMap.Unseekable(matroskaExtractor3.durationUs));
                                    matroskaExtractor3.sentSeekMap = r4;
                                    matroskaExtractor3.inCuesElement = z3;
                                    int i40 = r4;
                                    for (?? r63 = z3; r63 < r9.size(); r63 = i7 + 1) {
                                        Track track4 = (Track) r9.valueAt(r63);
                                        long j10 = matroskaExtractor3.durationUs;
                                        long j11 = matroskaExtractor3.segmentContentPosition;
                                        long j12 = matroskaExtractor3.segmentContentSize;
                                        boolean z6 = z3;
                                        int i41 = i40;
                                        if (track4.type != 2 || (list5 = (List) r82.get(track4.number)) == null || list5.isEmpty()) {
                                            i7 = r63;
                                        } else {
                                            if (list5.isEmpty()) {
                                                i7 = r63;
                                            } else {
                                                i7 = r63;
                                                int iMin = Math.min(list5.size(), 20);
                                                double d = 0.0d;
                                                int i42 = z6 ? 1 : 0;
                                                int i43 = -1;
                                                while (i42 < iMin) {
                                                    MatroskaSeekMap.CuePointData cuePointData = (MatroskaSeekMap.CuePointData) list5.get(i42);
                                                    long j13 = j11;
                                                    long j14 = cuePointData.timeUs;
                                                    long j15 = cuePointData.relativePosition;
                                                    long j16 = cuePointData.clusterPosition;
                                                    if (j14 > 10000000) {
                                                        if (i43 == -1) {
                                                            j = ((MatroskaSeekMap.CuePointData) list5.get(i43)).timeUs;
                                                        }
                                                        if (j != -9223372036854775807L) {
                                                            Format format = track4.format;
                                                            format.getClass();
                                                            Metadata metadata = format.metadata;
                                                            ThumbnailMetadata thumbnailMetadata = new ThumbnailMetadata(j);
                                                            if (metadata == null) {
                                                                Metadata.Entry[] entryArr = new Metadata.Entry[i41];
                                                                entryArr[z6 ? 1 : 0] = thumbnailMetadata;
                                                                metadataCopyWithAppendedEntries = new Metadata(entryArr);
                                                            } else {
                                                                Metadata.Entry[] entryArr2 = new Metadata.Entry[i41];
                                                                entryArr2[z6 ? 1 : 0] = thumbnailMetadata;
                                                                metadataCopyWithAppendedEntries = metadata.copyWithAppendedEntries(entryArr2);
                                                            }
                                                            Format.Builder builderBuildUpon = track4.format.buildUpon();
                                                            builderBuildUpon.metadata = metadataCopyWithAppendedEntries;
                                                            track4.format = new Format(builderBuildUpon);
                                                        }
                                                    } else {
                                                        if (i42 < list5.size() - 1) {
                                                            MatroskaSeekMap.CuePointData cuePointData2 = (MatroskaSeekMap.CuePointData) list5.get(i42 + 1);
                                                            i8 = i42;
                                                            j2 = (cuePointData2.clusterPosition + cuePointData2.relativePosition) - (j16 + j15);
                                                            j3 = cuePointData2.timeUs - j14;
                                                        } else {
                                                            i8 = i42;
                                                            j2 = (j13 + j12) - (j16 + j15);
                                                            j3 = j10 - j14;
                                                        }
                                                        if (j3 > 0) {
                                                            double d2 = j2 / j3;
                                                            if (d2 > d) {
                                                                d = d2;
                                                                i43 = i8;
                                                            }
                                                        }
                                                        i42 = i8 + 1;
                                                        j11 = j13;
                                                    }
                                                }
                                                if (i43 == -1) {
                                                }
                                                if (j != -9223372036854775807L) {
                                                }
                                            }
                                            j = -9223372036854775807L;
                                            if (j != -9223372036854775807L) {
                                            }
                                        }
                                        if (!track4.waitingForDtsAnalysis) {
                                            track4.output.getClass();
                                            TrackOutput trackOutput = track4.output;
                                            Format format2 = track4.format;
                                            format2.getClass();
                                            trackOutput.format(format2);
                                        }
                                        z3 = z6 ? 1 : 0;
                                        i40 = 1;
                                    }
                                    matroskaExtractor3.maybeEndTracks();
                                    z2 = z3;
                                }
                                extractorInput2 = extractorInput;
                            } else {
                                boolean z7 = z3;
                                if (r9.size() == 0) {
                                    throw ParserException.createForMalformedContainer(null, "No valid tracks were found");
                                }
                                boolean z8 = (!matroskaExtractor3.seekForCuesEnabled || matroskaExtractor3.cuesContentPosition == -1) ? true : z7 ? 1 : 0;
                                int i44 = -1;
                                int i45 = -1;
                                int i46 = -1;
                                int i47 = -1;
                                for (int i48 = z7 ? 1 : 0; i48 < r9.size(); i48++) {
                                    Track track5 = (Track) r9.valueAt(i48);
                                    int i49 = track5.type;
                                    if (i49 == 2) {
                                        if (track5.flagDefault) {
                                            i44 = track5.number;
                                        }
                                        if (i45 == -1) {
                                            i45 = track5.number;
                                        }
                                    } else if (i49 == 1) {
                                        if (track5.flagDefault) {
                                            i46 = track5.number;
                                        }
                                        if (i47 == -1) {
                                            i47 = track5.number;
                                        }
                                    }
                                    if (z8) {
                                        track5.output.getClass();
                                        if (!track5.waitingForDtsAnalysis) {
                                            TrackOutput trackOutput2 = track5.output;
                                            Format format3 = track5.format;
                                            format3.getClass();
                                            trackOutput2.format(format3);
                                        }
                                    }
                                }
                                if (i44 != -1) {
                                    matroskaExtractor3.primarySeekTrackNumber = i44;
                                } else if (i45 != -1) {
                                    matroskaExtractor3.primarySeekTrackNumber = i45;
                                } else if (i46 != -1) {
                                    matroskaExtractor3.primarySeekTrackNumber = i46;
                                } else if (i47 != -1) {
                                    matroskaExtractor3.primarySeekTrackNumber = i47;
                                } else {
                                    matroskaExtractor3.primarySeekTrackNumber = r9.size() > 0 ? ((Track) r9.valueAt(z7 ? 1 : 0)).number : -1;
                                }
                                if (z8) {
                                    matroskaExtractor3.maybeEndTracks();
                                }
                            }
                        } else if (!matroskaExtractor3.sentSeekMap) {
                            matroskaExtractor3.assertInCues(i15);
                            if (matroskaExtractor3.currentCueTimeUs != -9223372036854775807L && (i6 = matroskaExtractor3.currentCueTrackNumber) != -1 && matroskaExtractor3.currentCueClusterPosition != -1) {
                                List arrayList5 = (List) r82.get(i6);
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                    r82.put(matroskaExtractor3.currentCueTrackNumber, arrayList5);
                                }
                                arrayList5.add(new MatroskaSeekMap.CuePointData(matroskaExtractor3.currentCueTimeUs, matroskaExtractor3.segmentContentPosition + matroskaExtractor3.currentCueClusterPosition, matroskaExtractor3.currentCueRelativePosition));
                            }
                        }
                        z2 = false;
                        extractorInput2 = extractorInput;
                    } else {
                        if (matroskaExtractor3.blockState != 2) {
                            z2 = false;
                        } else {
                            Track track6 = (Track) r9.get(matroskaExtractor3.blockTrackNumber);
                            track6.output.getClass();
                            if (matroskaExtractor3.blockGroupDiscardPaddingNs > 0 && "A_OPUS".equals(track6.codecId)) {
                                ParsableByteArray parsableByteArray3 = matroskaExtractor3.supplementalData;
                                byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(matroskaExtractor3.blockGroupDiscardPaddingNs).array();
                                parsableByteArray3.getClass();
                                parsableByteArray3.reset(bArrArray, bArrArray.length);
                            }
                            int i50 = 0;
                            for (int i51 = 0; i51 < matroskaExtractor3.blockSampleCount; i51++) {
                                i50 += matroskaExtractor3.blockSampleSizes[i51];
                            }
                            int i52 = 0;
                            while (i52 < matroskaExtractor3.blockSampleCount) {
                                long j17 = matroskaExtractor3.blockTimeUs + ((track6.defaultSampleDurationNs * i52) / CIOKt.DEFAULT_HTTP_POOL_SIZE);
                                int i53 = matroskaExtractor3.blockFlags;
                                if (i52 == 0 && !matroskaExtractor3.blockHasReferenceBlock) {
                                    i53 |= 1;
                                }
                                int i54 = matroskaExtractor3.blockSampleSizes[i52];
                                int i55 = i50 - i54;
                                matroskaExtractor3.commitSampleToOutput(track6, j17, i53, i54, i55);
                                i52++;
                                i50 = i55;
                            }
                            z2 = false;
                            matroskaExtractor3.blockState = (byte) 0;
                        }
                        extractorInput2 = extractorInput;
                    }
                }
            }
        }
        if (z5) {
            return 0;
        }
        int i56 = 0;
        while (true) {
            SparseArray sparseArray = matroskaExtractor.tracks;
            if (i56 >= sparseArray.size()) {
                return -1;
            }
            Track track7 = (Track) sparseArray.valueAt(i56);
            track7.output.getClass();
            TrueHdSampleRechunker trueHdSampleRechunker = track7.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.outputPendingSampleMetadata(track7.output, track7.cryptoData);
            }
            i56++;
        }
    }

    public final void readScratch(ExtractorInput extractorInput, int i) {
        ParsableByteArray parsableByteArray = this.scratch;
        if (parsableByteArray.limit >= i) {
            return;
        }
        byte[] bArr = parsableByteArray.data;
        if (bArr.length < i) {
            parsableByteArray.ensureCapacity(Math.max(bArr.length * 2, i));
        }
        byte[] bArr2 = parsableByteArray.data;
        int i2 = parsableByteArray.limit;
        extractorInput.readFully(bArr2, i2, i - i2);
        parsableByteArray.setLimit(i);
    }

    public final void resetWriteSampleData() {
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.sampleEncodingHandled = false;
        this.sampleSignalByteRead = false;
        this.samplePartitionCountRead = false;
        this.samplePartitionCount = (short) 0;
        this.sampleSignalByte = (byte) 0;
        this.sampleInitializationVectorRead = false;
        this.sampleStrippedBytes.reset(0);
    }

    public final long scaleTimecodeToUs(long j) throws ParserException {
        long j2 = this.timecodeScale;
        if (j2 == -9223372036854775807L) {
            throw ParserException.createForMalformedContainer(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        String str = Util.DEVICE_DEBUG_INFO;
        return Util.scaleLargeValue(j, j2, 1000L, RoundingMode.DOWN);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        this.clusterTimecodeUs = -9223372036854775807L;
        this.blockState = (byte) 0;
        DefaultEbmlReader defaultEbmlReader = this.reader;
        defaultEbmlReader.elementState = (byte) 0;
        defaultEbmlReader.masterElementsStack.clear();
        VarintReader varintReader = defaultEbmlReader.varintReader;
        varintReader.state = false;
        varintReader.length = 0;
        VarintReader varintReader2 = this.varintReader;
        varintReader2.state = false;
        varintReader2.length = 0;
        resetWriteSampleData();
        this.inCuesElement = false;
        this.currentCueTimeUs = -9223372036854775807L;
        this.currentCueTrackNumber = -1;
        this.currentCueClusterPosition = -1L;
        this.currentCueRelativePosition = -1L;
        if (!this.sentSeekMap) {
            this.perTrackCues.clear();
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.tracks;
            if (i >= sparseArray.size()) {
                return;
            }
            TrueHdSampleRechunker trueHdSampleRechunker = ((Track) sparseArray.valueAt(i)).trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.foundSyncframe = false;
                trueHdSampleRechunker.chunkSampleCount = 0;
            }
            i++;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        PriorityQueue priorityQueue = new PriorityQueue((byte) 6);
        ParsableByteArray parsableByteArray = (ParsableByteArray) priorityQueue.array;
        DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
        long j = defaultExtractorInput.streamLength;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        defaultExtractorInput.peekFully(parsableByteArray.data, 0, 4, false);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        priorityQueue.size = 4;
        while (true) {
            if (unsignedInt != 440786851) {
                int i2 = priorityQueue.size + 1;
                priorityQueue.size = i2;
                if (i2 == i) {
                    break;
                }
                defaultExtractorInput.peekFully(parsableByteArray.data, 0, 1, false);
                unsignedInt = ((unsignedInt << 8) & (-256)) | (parsableByteArray.data[0] & 255);
            } else {
                long uint = priorityQueue.readUint(defaultExtractorInput);
                long j3 = priorityQueue.size;
                if (uint != Long.MIN_VALUE && (j == -1 || j3 + uint < j)) {
                    while (true) {
                        long j4 = priorityQueue.size;
                        long j5 = j3 + uint;
                        if (j4 < j5) {
                            if (priorityQueue.readUint(defaultExtractorInput) == Long.MIN_VALUE) {
                                break;
                            }
                            long uint2 = priorityQueue.readUint(defaultExtractorInput);
                            if (uint2 < 0 || uint2 > 2147483647L) {
                                break;
                            }
                            if (uint2 != 0) {
                                int i3 = (int) uint2;
                                defaultExtractorInput.advancePeekPosition(i3, false);
                                priorityQueue.size += i3;
                            }
                        } else if (j4 == j5) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01df  */
    /* JADX WARN: Type inference failed for: r8v32, types: [int, short] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int writeSampleData(ExtractorInput extractorInput, Track track, int i, boolean z) throws ParserException {
        int iSampleData;
        int iSampleData2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SUBRIP_PREFIX, i);
            int i3 = this.sampleBytesWritten;
            resetWriteSampleData();
            return i3;
        }
        if ("S_TEXT/ASS".equals(track.codecId) || "S_TEXT/SSA".equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SSA_PREFIX, i);
            int i4 = this.sampleBytesWritten;
            resetWriteSampleData();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, VTT_PREFIX, i);
            int i5 = this.sampleBytesWritten;
            resetWriteSampleData();
            return i5;
        }
        int i6 = 2;
        if (track.waitingForDtsAnalysis) {
            track.format.getClass();
            ParsableByteArray parsableByteArray = new ParsableByteArray(i);
            if (extractorInput.peekFully(parsableByteArray.data, 0, i, true)) {
                extractorInput.resetPeekPosition();
                if (AacUtil.getFrameType(parsableByteArray.peekInt()) == 1 && parsableByteArray.bytesLeft() >= 10) {
                    byte[] bArr = new byte[10];
                    parsableByteArray.readBytes(bArr, 0, 10);
                    parsableByteArray.setPosition(0);
                    int dtsFrameSize = AacUtil.getDtsFrameSize(bArr);
                    if (dtsFrameSize > 0 && parsableByteArray.bytesLeft() >= dtsFrameSize + 4) {
                        parsableByteArray.skipBytes(dtsFrameSize);
                        if (AacUtil.getFrameType(parsableByteArray.readInt()) == 2) {
                            Format.Builder builderBuildUpon = track.format.buildUpon();
                            builderBuildUpon.sampleMimeType = MimeTypes.normalizeMimeType("audio/vnd.dts.hd");
                            track.format = new Format(builderBuildUpon);
                        }
                    }
                }
            }
            track.output.format(track.format);
            track.waitingForDtsAnalysis = false;
            maybeEndTracks();
        }
        TrackOutput trackOutput = track.output;
        boolean z2 = this.sampleEncodingHandled;
        ParsableByteArray parsableByteArray2 = this.sampleStrippedBytes;
        if (!z2) {
            boolean z3 = track.hasContentEncryption;
            ParsableByteArray parsableByteArray3 = this.scratch;
            if (z3) {
                this.blockFlags &= -1073741825;
                if (!this.sampleSignalByteRead) {
                    extractorInput.readFully(parsableByteArray3.data, 0, 1);
                    this.sampleBytesRead++;
                    byte b = parsableByteArray3.data[0];
                    if ((b & 128) == 128) {
                        throw ParserException.createForMalformedContainer(null, "Extension bit is set in signal byte");
                    }
                    this.sampleSignalByte = b;
                    this.sampleSignalByteRead = true;
                }
                byte b2 = this.sampleSignalByte;
                if ((b2 & 1) != 1) {
                    i2 = 2;
                } else {
                    boolean z4 = (b2 & 2) == 2;
                    this.blockFlags |= 1073741824;
                    if (!this.sampleInitializationVectorRead) {
                        ParsableByteArray parsableByteArray4 = this.encryptionInitializationVector;
                        extractorInput.readFully(parsableByteArray4.data, 0, 8);
                        this.sampleBytesRead += 8;
                        this.sampleInitializationVectorRead = true;
                        parsableByteArray3.data[0] = (byte) ((z4 ? 128 : 0) | 8);
                        parsableByteArray3.setPosition(0);
                        trackOutput.sampleData(parsableByteArray3, 1, 1);
                        this.sampleBytesWritten++;
                        parsableByteArray4.setPosition(0);
                        trackOutput.sampleData(parsableByteArray4, 8, 1);
                        this.sampleBytesWritten += 8;
                    }
                    if (z4) {
                        if (!this.samplePartitionCountRead) {
                            extractorInput.readFully(parsableByteArray3.data, 0, 1);
                            this.sampleBytesRead++;
                            parsableByteArray3.setPosition(0);
                            this.samplePartitionCount = parsableByteArray3.readUnsignedByte();
                            this.samplePartitionCountRead = true;
                        }
                        int i7 = this.samplePartitionCount * 4;
                        parsableByteArray3.reset(i7);
                        extractorInput.readFully(parsableByteArray3.data, 0, i7);
                        this.sampleBytesRead += i7;
                        short s2 = (short) ((this.samplePartitionCount / 2) + 1);
                        int i8 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.encryptionSubsampleDataBuffer;
                        if (byteBuffer == null || byteBuffer.capacity() < i8) {
                            this.encryptionSubsampleDataBuffer = ByteBuffer.allocate(i8);
                        }
                        this.encryptionSubsampleDataBuffer.position(0);
                        this.encryptionSubsampleDataBuffer.putShort(s2);
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            s = this.samplePartitionCount;
                            if (i9 >= s) {
                                break;
                            }
                            int unsignedIntToInt = parsableByteArray3.readUnsignedIntToInt();
                            int i11 = i9 % 2;
                            int i12 = i6;
                            ByteBuffer byteBuffer2 = this.encryptionSubsampleDataBuffer;
                            if (i11 == 0) {
                                byteBuffer2.putShort((short) (unsignedIntToInt - i10));
                            } else {
                                byteBuffer2.putInt(unsignedIntToInt - i10);
                            }
                            i9++;
                            i10 = unsignedIntToInt;
                            i6 = i12;
                        }
                        i2 = i6;
                        int i13 = (i - this.sampleBytesRead) - i10;
                        int i14 = s % 2;
                        ByteBuffer byteBuffer3 = this.encryptionSubsampleDataBuffer;
                        if (i14 == 1) {
                            byteBuffer3.putInt(i13);
                        } else {
                            byteBuffer3.putShort((short) i13);
                            this.encryptionSubsampleDataBuffer.putInt(0);
                        }
                        byte[] bArrArray = this.encryptionSubsampleDataBuffer.array();
                        ParsableByteArray parsableByteArray5 = this.encryptionSubsampleData;
                        parsableByteArray5.reset(bArrArray, i8);
                        trackOutput.sampleData(parsableByteArray5, i8, 1);
                        this.sampleBytesWritten += i8;
                    }
                }
            } else {
                i2 = 2;
                byte[] bArr2 = track.sampleStrippedBytes;
                if (bArr2 != null) {
                    parsableByteArray2.reset(bArr2, bArr2.length);
                }
            }
            if ("A_OPUS".equals(track.codecId) ? z : track.maxBlockAdditionId > 0) {
                this.blockFlags |= WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                this.supplementalData.reset(0);
                int i15 = (parsableByteArray2.limit + i) - this.sampleBytesRead;
                parsableByteArray3.reset(4);
                byte[] bArr3 = parsableByteArray3.data;
                bArr3[0] = (byte) ((i15 >> 24) & 255);
                bArr3[1] = (byte) ((i15 >> 16) & 255);
                bArr3[i2] = (byte) ((i15 >> 8) & 255);
                bArr3[3] = (byte) (i15 & 255);
                trackOutput.sampleData(parsableByteArray3, 4, i2);
                this.sampleBytesWritten += 4;
            }
            this.sampleEncodingHandled = true;
        }
        int i16 = i + parsableByteArray2.limit;
        if (!"V_MPEG4/ISO/AVC".equals(track.codecId) && !"V_MPEGH/ISO/HEVC".equals(track.codecId)) {
            if (track.trueHdSampleRechunker != null) {
                UtilsKt.checkState(parsableByteArray2.limit == 0);
                track.trueHdSampleRechunker.startSample(extractorInput);
            }
            while (true) {
                int i17 = this.sampleBytesRead;
                if (i17 >= i16) {
                    break;
                }
                int i18 = i16 - i17;
                int iBytesLeft = parsableByteArray2.bytesLeft();
                if (iBytesLeft > 0) {
                    iSampleData2 = Math.min(i18, iBytesLeft);
                    trackOutput.sampleData(iSampleData2, parsableByteArray2);
                } else {
                    iSampleData2 = trackOutput.sampleData((DataReader) extractorInput, i18, false);
                }
                this.sampleBytesRead += iSampleData2;
                this.sampleBytesWritten += iSampleData2;
            }
        } else {
            ParsableByteArray parsableByteArray6 = this.nalLength;
            byte[] bArr4 = parsableByteArray6.data;
            bArr4[0] = 0;
            bArr4[1] = 0;
            bArr4[2] = 0;
            int i19 = track.nalUnitLengthFieldLength;
            int i20 = 4 - i19;
            while (this.sampleBytesRead < i16) {
                int i21 = this.sampleCurrentNalBytesRemaining;
                if (i21 == 0) {
                    int iMin = Math.min(i19, parsableByteArray2.bytesLeft());
                    extractorInput.readFully(bArr4, i20 + iMin, i19 - iMin);
                    if (iMin > 0) {
                        parsableByteArray2.readBytes(bArr4, i20, iMin);
                    }
                    this.sampleBytesRead += i19;
                    parsableByteArray6.setPosition(0);
                    this.sampleCurrentNalBytesRemaining = parsableByteArray6.readUnsignedIntToInt();
                    ParsableByteArray parsableByteArray7 = this.nalStartCode;
                    parsableByteArray7.setPosition(0);
                    trackOutput.sampleData(4, parsableByteArray7);
                    this.sampleBytesWritten += 4;
                } else {
                    int iBytesLeft2 = parsableByteArray2.bytesLeft();
                    if (iBytesLeft2 > 0) {
                        iSampleData = Math.min(i21, iBytesLeft2);
                        trackOutput.sampleData(iSampleData, parsableByteArray2);
                    } else {
                        iSampleData = trackOutput.sampleData((DataReader) extractorInput, i21, false);
                    }
                    this.sampleBytesRead += iSampleData;
                    this.sampleBytesWritten += iSampleData;
                    this.sampleCurrentNalBytesRemaining -= iSampleData;
                }
            }
        }
        if ("A_VORBIS".equals(track.codecId)) {
            ParsableByteArray parsableByteArray8 = this.vorbisNumPageSamples;
            parsableByteArray8.setPosition(0);
            trackOutput.sampleData(4, parsableByteArray8);
            this.sampleBytesWritten += 4;
        }
        int i22 = this.sampleBytesWritten;
        resetWriteSampleData();
        return i22;
    }

    public final void writeSubtitleSampleData(ExtractorInput extractorInput, byte[] bArr, int i) {
        int length = bArr.length + i;
        ParsableByteArray parsableByteArray = this.subtitleSample;
        byte[] bArr2 = parsableByteArray.data;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i);
            parsableByteArray.getClass();
            parsableByteArray.reset(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        extractorInput.readFully(parsableByteArray.data, bArr.length, i);
        parsableByteArray.setPosition(0);
        parsableByteArray.setLimit(length);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }
}
