package androidx.media3.extractor.mp4;

import android.util.Pair;
import android.util.SparseArray;
import androidx.activity.OnBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Latch;
import androidx.compose.ui.node.RulerTrackingMap;
import androidx.compose.ui.platform.WeakCache;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Format$$ExternalSyntheticLambda1;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.Mp4Box$ContainerBox;
import androidx.media3.container.Mp4Box$LeafBox;
import androidx.media3.container.OpusUtil;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SniffFailure;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.CueDecoder;
import coil3.network.NetworkHeaders;
import coil3.util.UtilsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.metrolist.music.playback.StreamUrlCache;
import io.ktor.websocket.ControlFramesKt;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class FragmentedMp4Extractor implements Extractor {
    public static final Format EMSG_FORMAT;
    public static final byte[] PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public ParsableByteArray atomData;
    public int atomHeaderBytesRead;
    public long atomSize;
    public int atomType;
    public TrackOutput[] ceaTrackOutputs;
    public final NetworkHeaders.Builder chunkIndexMerger;
    public final List closedCaptionFormats;
    public TrackBundle currentTrackBundle;
    public long durationUs;
    public TrackOutput[] emsgTrackOutputs;
    public long endOfMdatPosition;
    public ExtractorOutput extractorOutput;
    public final int flags;
    public boolean haveOutputSeekMap;
    public boolean isSampleDependedOn;
    public RegularImmutableList lastSniffFailures;
    public byte parserState;
    public int pendingMetadataSampleBytes;
    public long pendingSeekTimeUs;
    public boolean processSeiNalUnitPayload;
    public final RulerTrackingMap reorderingBufferQueue;
    public int sampleBytesWritten;
    public int sampleCurrentNalBytesRemaining;
    public int sampleSize;
    public final ParsableByteArray scratch;
    public final byte[] scratchBytes;
    public long seekPositionBeforeSidxProcessing;
    public long segmentIndexEarliestPresentationTimeUs;
    public final CueDecoder subtitleParserFactory;
    public boolean upfrontSidxScanComplete;
    public final WeakCache eventMessageEncoder = new WeakCache((byte) 28);
    public final ParsableByteArray atomHeader = new ParsableByteArray(16);
    public final ParsableByteArray nalStartCode = new ParsableByteArray(OpusUtil.NAL_START_CODE);
    public final ParsableByteArray nalPrefix = new ParsableByteArray(6);
    public final ParsableByteArray nalUnitWithoutHeaderBuffer = new ParsableByteArray();
    public final ArrayDeque containerAtoms = new ArrayDeque();
    public final ArrayDeque pendingMetadataSampleInfos = new ArrayDeque();
    public final SparseArray trackBundles = new SparseArray();

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class MetadataSampleInfo {
        public final boolean sampleTimeIsRelative;
        public final long sampleTimeUs;
        public final int size;

        public MetadataSampleInfo(int i, long j, boolean z) {
            this.sampleTimeUs = j;
            this.sampleTimeIsRelative = z;
            this.size = i;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class TrackBundle {
        public final Format baseFormat;
        public int currentSampleInTrackRun;
        public int currentSampleIndex;
        public int currentTrackRunIndex;
        public boolean currentlyInFragment;
        public DefaultSampleValues defaultSampleValues;
        public int firstSampleToOutputIndex;
        public TrackSampleTable moovSampleTable;
        public final TrackOutput output;
        public final TrackFragment fragment = new TrackFragment();
        public final ParsableByteArray scratch = new ParsableByteArray();
        public final ParsableByteArray encryptionSignalByte = new ParsableByteArray(1);
        public final ParsableByteArray defaultInitializationVector = new ParsableByteArray();

        public TrackBundle(TrackOutput trackOutput, TrackSampleTable trackSampleTable, DefaultSampleValues defaultSampleValues, Format format) {
            this.output = trackOutput;
            this.moovSampleTable = trackSampleTable;
            this.defaultSampleValues = defaultSampleValues;
            this.baseFormat = format;
            this.moovSampleTable = trackSampleTable;
            this.defaultSampleValues = defaultSampleValues;
            trackOutput.format(format);
            resetFragmentInfo();
        }

        public final int getCurrentSampleFlags() {
            int i = !this.currentlyInFragment ? this.moovSampleTable.flags[this.currentSampleIndex] : this.fragment.sampleIsSyncFrameTable[this.currentSampleIndex] ? 1 : 0;
            return getEncryptionBoxIfEncrypted() != null ? 1073741824 | i : i;
        }

        public final TrackEncryptionBox getEncryptionBoxIfEncrypted() {
            if (!this.currentlyInFragment) {
                return null;
            }
            TrackFragment trackFragment = this.fragment;
            DefaultSampleValues defaultSampleValues = trackFragment.header;
            String str = Util.DEVICE_DEBUG_INFO;
            int i = defaultSampleValues.sampleDescriptionIndex;
            TrackEncryptionBox trackEncryptionBox = trackFragment.trackEncryptionBox;
            if (trackEncryptionBox == null) {
                trackEncryptionBox = this.moovSampleTable.track.sampleDescriptionEncryptionBoxes[i];
            }
            if (trackEncryptionBox == null || !trackEncryptionBox.isEncrypted) {
                return null;
            }
            return trackEncryptionBox;
        }

        public final boolean next() {
            this.currentSampleIndex++;
            if (!this.currentlyInFragment) {
                return false;
            }
            int i = this.currentSampleInTrackRun + 1;
            this.currentSampleInTrackRun = i;
            int[] iArr = this.fragment.trunLength;
            int i2 = this.currentTrackRunIndex;
            if (i != iArr[i2]) {
                return true;
            }
            this.currentTrackRunIndex = i2 + 1;
            this.currentSampleInTrackRun = 0;
            return false;
        }

        public final int outputSampleEncryptionData(int i, int i2) {
            ParsableByteArray parsableByteArray;
            TrackEncryptionBox encryptionBoxIfEncrypted = getEncryptionBoxIfEncrypted();
            if (encryptionBoxIfEncrypted == null) {
                return 0;
            }
            int length = encryptionBoxIfEncrypted.perSampleIvSize;
            TrackFragment trackFragment = this.fragment;
            if (length != 0) {
                parsableByteArray = trackFragment.sampleEncryptionData;
            } else {
                byte[] bArr = encryptionBoxIfEncrypted.defaultInitializationVector;
                String str = Util.DEVICE_DEBUG_INFO;
                int length2 = bArr.length;
                ParsableByteArray parsableByteArray2 = this.defaultInitializationVector;
                parsableByteArray2.reset(bArr, length2);
                length = bArr.length;
                parsableByteArray = parsableByteArray2;
            }
            boolean z = trackFragment.definesEncryptionData && trackFragment.sampleHasSubsampleEncryptionTable[this.currentSampleIndex];
            boolean z2 = z || i2 != 0;
            ParsableByteArray parsableByteArray3 = this.encryptionSignalByte;
            parsableByteArray3.data[0] = (byte) ((z2 ? 128 : 0) | length);
            parsableByteArray3.setPosition(0);
            TrackOutput trackOutput = this.output;
            trackOutput.sampleData(parsableByteArray3, 1, 1);
            trackOutput.sampleData(parsableByteArray, length, 1);
            if (!z2) {
                return length + 1;
            }
            ParsableByteArray parsableByteArray4 = this.scratch;
            if (!z) {
                parsableByteArray4.reset(8);
                byte[] bArr2 = parsableByteArray4.data;
                bArr2[0] = 0;
                bArr2[1] = 1;
                bArr2[2] = 0;
                bArr2[3] = (byte) (i2 & 255);
                bArr2[4] = (byte) ((i >> 24) & 255);
                bArr2[5] = (byte) ((i >> 16) & 255);
                bArr2[6] = (byte) ((i >> 8) & 255);
                bArr2[7] = (byte) (i & 255);
                trackOutput.sampleData(parsableByteArray4, 8, 1);
                return length + 9;
            }
            ParsableByteArray parsableByteArray5 = trackFragment.sampleEncryptionData;
            int unsignedShort = parsableByteArray5.readUnsignedShort();
            parsableByteArray5.skipBytes(-2);
            int i3 = (unsignedShort * 6) + 2;
            if (i2 != 0) {
                parsableByteArray4.reset(i3);
                byte[] bArr3 = parsableByteArray4.data;
                parsableByteArray5.readBytes(bArr3, 0, i3);
                int i4 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
                bArr3[2] = (byte) ((i4 >> 8) & 255);
                bArr3[3] = (byte) (i4 & 255);
            } else {
                parsableByteArray4 = parsableByteArray5;
            }
            trackOutput.sampleData(parsableByteArray4, i3, 1);
            return length + 1 + i3;
        }

        public final void resetFragmentInfo() {
            TrackFragment trackFragment = this.fragment;
            trackFragment.trunCount = 0;
            trackFragment.nextFragmentDecodeTime = 0L;
            trackFragment.nextFragmentDecodeTimeIncludesMoov = false;
            trackFragment.definesEncryptionData = false;
            trackFragment.sampleEncryptionDataNeedsFill = false;
            trackFragment.trackEncryptionBox = null;
            this.currentSampleIndex = 0;
            this.currentTrackRunIndex = 0;
            this.currentSampleInTrackRun = 0;
            this.firstSampleToOutputIndex = 0;
            this.currentlyInFragment = false;
        }
    }

    static {
        Format.Builder builder = new Format.Builder();
        builder.sampleMimeType = MimeTypes.normalizeMimeType("application/x-emsg");
        EMSG_FORMAT = new Format(builder);
    }

    public FragmentedMp4Extractor(CueDecoder cueDecoder, int i, RegularImmutableList regularImmutableList) {
        this.subtitleParserFactory = cueDecoder;
        this.flags = i;
        this.closedCaptionFormats = Collections.unmodifiableList(regularImmutableList);
        byte[] bArr = new byte[16];
        this.scratchBytes = bArr;
        this.scratch = new ParsableByteArray(bArr);
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        this.lastSniffFailures = RegularImmutableList.EMPTY;
        this.durationUs = -9223372036854775807L;
        this.pendingSeekTimeUs = -9223372036854775807L;
        this.segmentIndexEarliestPresentationTimeUs = -9223372036854775807L;
        this.extractorOutput = ExtractorOutput.PLACEHOLDER;
        this.emsgTrackOutputs = new TrackOutput[0];
        this.ceaTrackOutputs = new TrackOutput[0];
        this.reorderingBufferQueue = new RulerTrackingMap(new OnBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0((byte) 21, (Object) this));
        this.chunkIndexMerger = new NetworkHeaders.Builder((byte) 3);
        this.seekPositionBeforeSidxProcessing = -1L;
    }

    public static DrmInitData getDrmInitDataFromAtoms(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            Mp4Box$LeafBox mp4Box$LeafBox = (Mp4Box$LeafBox) arrayList.get(i);
            if (mp4Box$LeafBox.flags == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = mp4Box$LeafBox.data.data;
                StreamUrlCache psshAtom = Sniffer.parsePsshAtom(bArr);
                UUID uuid = psshAtom == null ? null : (UUID) psshAtom.currentTimeMillis;
                if (uuid == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new DrmInitData.SchemeData(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new DrmInitData(null, false, (DrmInitData.SchemeData[]) arrayList2.toArray(new DrmInitData.SchemeData[0]));
    }

    public static void parseSenc(ParsableByteArray parsableByteArray, int i, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.setPosition(i + 8);
        int i2 = parsableByteArray.readInt();
        byte[] bArr = BoxParser.opusMagic;
        if ((i2 & 1) != 0) {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (i2 & 2) != 0;
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        if (unsignedIntToInt == 0) {
            Arrays.fill(trackFragment.sampleHasSubsampleEncryptionTable, 0, trackFragment.sampleCount, false);
            return;
        }
        int i3 = trackFragment.sampleCount;
        ParsableByteArray parsableByteArray2 = trackFragment.sampleEncryptionData;
        if (unsignedIntToInt != i3) {
            StringBuilder sbM2m = IntIntPair$$ExternalSyntheticOutline0.m2m(unsignedIntToInt, "Senc sample count ", " is different from fragment sample count");
            sbM2m.append(trackFragment.sampleCount);
            throw ParserException.createForMalformedContainer(null, sbM2m.toString());
        }
        Arrays.fill(trackFragment.sampleHasSubsampleEncryptionTable, 0, unsignedIntToInt, z);
        parsableByteArray2.reset(parsableByteArray.bytesLeft());
        trackFragment.definesEncryptionData = true;
        trackFragment.sampleEncryptionDataNeedsFill = true;
        parsableByteArray.readBytes(parsableByteArray2.data, 0, parsableByteArray2.limit);
        parsableByteArray2.setPosition(0);
        trackFragment.sampleEncryptionDataNeedsFill = false;
    }

    public static Pair parseSidx(long j, ParsableByteArray parsableByteArray) throws ParserException {
        long unsignedLongToLong;
        long unsignedLongToLong2;
        ParsableByteArray parsableByteArray2 = parsableByteArray;
        parsableByteArray2.setPosition(8);
        int fullBoxVersion = BoxParser.parseFullBoxVersion(parsableByteArray2.readInt());
        parsableByteArray2.skipBytes(4);
        long unsignedInt = parsableByteArray2.readUnsignedInt();
        if (fullBoxVersion == 0) {
            unsignedLongToLong = parsableByteArray2.readUnsignedInt();
            unsignedLongToLong2 = parsableByteArray2.readUnsignedInt();
        } else {
            unsignedLongToLong = parsableByteArray2.readUnsignedLongToLong();
            unsignedLongToLong2 = parsableByteArray2.readUnsignedLongToLong();
        }
        long j2 = unsignedLongToLong2 + j;
        String str = Util.DEVICE_DEBUG_INFO;
        long jScaleLargeValue = Util.scaleLargeValue(unsignedLongToLong, 1000000L, unsignedInt, RoundingMode.DOWN);
        parsableByteArray2.skipBytes(2);
        int unsignedShort = parsableByteArray2.readUnsignedShort();
        int[] iArr = new int[unsignedShort];
        long[] jArr = new long[unsignedShort];
        long[] jArr2 = new long[unsignedShort];
        long[] jArr3 = new long[unsignedShort];
        long j3 = j2;
        long j4 = jScaleLargeValue;
        int i = 0;
        while (i < unsignedShort) {
            int i2 = parsableByteArray2.readInt();
            if ((Integer.MIN_VALUE & i2) != 0) {
                throw ParserException.createForMalformedContainer(null, "Unhandled indirect reference");
            }
            long unsignedInt2 = parsableByteArray2.readUnsignedInt();
            iArr[i] = i2 & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = j4;
            unsignedLongToLong += unsignedInt2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jScaleLargeValue2 = Util.scaleLargeValue(unsignedLongToLong, 1000000L, unsignedInt, RoundingMode.DOWN);
            jArr4[i] = jScaleLargeValue2 - jArr5[i];
            parsableByteArray2.skipBytes(4);
            j3 += iArr[i];
            i++;
            unsignedShort = unsignedShort;
            parsableByteArray2 = parsableByteArray;
            j4 = jScaleLargeValue2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jScaleLargeValue), new ChunkIndex(iArr, jArr, jArr2, jArr3));
    }

    public final void enterReadingAtomHeaderState() {
        this.parserState = (byte) 0;
        this.atomHeaderBytesRead = 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final List getSniffFailureDetails() {
        return this.lastSniffFailures;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        int i;
        int i2 = this.flags;
        if ((i2 & 32) == 0) {
            extractorOutput = new Latch(extractorOutput, this.subtitleParserFactory);
        }
        this.extractorOutput = extractorOutput;
        enterReadingAtomHeaderState();
        TrackOutput[] trackOutputArr = new TrackOutput[2];
        this.emsgTrackOutputs = trackOutputArr;
        int i3 = 100;
        int i4 = 0;
        if ((i2 & 4) != 0) {
            trackOutputArr[0] = this.extractorOutput.track(100, 5);
            i = 1;
            i3 = 101;
        } else {
            i = 0;
        }
        TrackOutput[] trackOutputArr2 = (TrackOutput[]) Util.nullSafeArrayCopy(i, this.emsgTrackOutputs);
        this.emsgTrackOutputs = trackOutputArr2;
        for (TrackOutput trackOutput : trackOutputArr2) {
            trackOutput.format(EMSG_FORMAT);
        }
        List list = this.closedCaptionFormats;
        this.ceaTrackOutputs = new TrackOutput[list.size()];
        while (i4 < this.ceaTrackOutputs.length) {
            TrackOutput trackOutputTrack = this.extractorOutput.track(i3, 3);
            trackOutputTrack.format((Format) list.get(i4));
            this.ceaTrackOutputs[i4] = trackOutputTrack;
            i4++;
            i3++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:345:0x0802, code lost:
    
        enterReadingAtomHeaderState();
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0805, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:272:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0718  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void processAtomEnded(long j) throws ParserException {
        Metadata metadata;
        int i;
        long j2;
        DefaultSampleValues defaultSampleValues;
        int i2;
        DefaultSampleValues defaultSampleValues2;
        ArrayList arrayList;
        int i3;
        int i4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i5;
        int i6;
        int i7;
        int size;
        int i8;
        byte[] bArr;
        int i9;
        boolean z;
        int i10;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int i11;
        int i12;
        boolean z2;
        boolean z3;
        int i13;
        int i14;
        int i15;
        while (true) {
            ArrayDeque arrayDeque = this.containerAtoms;
            if (arrayDeque.isEmpty() || ((Mp4Box$ContainerBox) arrayDeque.peek()).endPosition != j) {
                break;
            }
            Mp4Box$ContainerBox mp4Box$ContainerBox = (Mp4Box$ContainerBox) arrayDeque.pop();
            int i16 = mp4Box$ContainerBox.flags;
            ArrayList arrayList6 = mp4Box$ContainerBox.containerChildren;
            ArrayList arrayList7 = mp4Box$ContainerBox.leafChildren;
            int i17 = this.flags;
            int i18 = 12;
            SparseArray sparseArray = this.trackBundles;
            if (i16 == 1836019574) {
                DrmInitData drmInitDataFromAtoms = getDrmInitDataFromAtoms(arrayList7);
                Mp4Box$ContainerBox containerBoxOfType = mp4Box$ContainerBox.getContainerBoxOfType(1836475768);
                containerBoxOfType.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList8 = containerBoxOfType.leafChildren;
                int size2 = arrayList8.size();
                int i19 = 0;
                long unsignedInt = -9223372036854775807L;
                while (i19 < size2) {
                    Mp4Box$LeafBox mp4Box$LeafBox = (Mp4Box$LeafBox) arrayList8.get(i19);
                    int i20 = mp4Box$LeafBox.flags;
                    ParsableByteArray parsableByteArray = mp4Box$LeafBox.data;
                    if (i20 == 1953654136) {
                        parsableByteArray.setPosition(i18);
                        arrayList = arrayList8;
                        Pair pairCreate = Pair.create(Integer.valueOf(parsableByteArray.readInt()), new DefaultSampleValues(parsableByteArray.readInt() - 1, parsableByteArray.readInt(), parsableByteArray.readInt(), parsableByteArray.readInt()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (DefaultSampleValues) pairCreate.second);
                    } else {
                        arrayList = arrayList8;
                        if (i20 == 1835362404) {
                            parsableByteArray.setPosition(8);
                            unsignedInt = BoxParser.parseFullBoxVersion(parsableByteArray.readInt()) == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
                        }
                    }
                    i19++;
                    arrayList8 = arrayList;
                    i18 = 12;
                }
                int i21 = 0;
                Mp4Box$ContainerBox containerBoxOfType2 = mp4Box$ContainerBox.getContainerBoxOfType(1835365473);
                Metadata mdtaFromMeta = containerBoxOfType2 != null ? BoxParser.parseMdtaFromMeta(containerBoxOfType2) : null;
                GaplessInfoHolder gaplessInfoHolder = new GaplessInfoHolder();
                Mp4Box$LeafBox leafBoxOfType = mp4Box$ContainerBox.getLeafBoxOfType(1969517665);
                if (leafBoxOfType != null) {
                    Metadata udta = BoxParser.parseUdta(leafBoxOfType);
                    gaplessInfoHolder.setFromMetadata(udta);
                    metadata = udta;
                } else {
                    metadata = null;
                }
                Mp4Box$LeafBox leafBoxOfType2 = mp4Box$ContainerBox.getLeafBoxOfType(1836476516);
                leafBoxOfType2.getClass();
                Metadata metadata2 = new Metadata(BoxParser.parseMvhd(leafBoxOfType2.data));
                ArrayList traks = BoxParser.parseTraks(mp4Box$ContainerBox, gaplessInfoHolder, unsignedInt, drmInitDataFromAtoms, (i17 & 16) != 0, false, new Format$$ExternalSyntheticLambda1(this), false);
                int size3 = traks.size();
                if (sparseArray.size() == 0) {
                    String containerMimeType = Sniffer.getContainerMimeType(traks);
                    int i22 = 0;
                    while (i22 < size3) {
                        TrackSampleTable trackSampleTable = (TrackSampleTable) traks.get(i22);
                        Track track = trackSampleTable.track;
                        ExtractorOutput extractorOutput = this.extractorOutput;
                        int i23 = track.type;
                        int i24 = track.id;
                        String str = containerMimeType;
                        Format format = track.format;
                        long j3 = track.durationUs;
                        TrackOutput trackOutputTrack = extractorOutput.track(i22, i23);
                        trackOutputTrack.durationUs(j3);
                        int i25 = i22;
                        Format.Builder builderBuildUpon = format.buildUpon();
                        ArrayList arrayList9 = traks;
                        builderBuildUpon.containerMimeType = MimeTypes.normalizeMimeType(str);
                        if (i23 == 1) {
                            int i26 = gaplessInfoHolder.encoderDelay;
                            i = size3;
                            j2 = j3;
                            if (i26 != -1 && (i2 = gaplessInfoHolder.encoderPadding) != -1) {
                                builderBuildUpon.encoderDelay = i26;
                                builderBuildUpon.encoderPadding = i2;
                            }
                        } else {
                            i = size3;
                            j2 = j3;
                        }
                        Sniffer.setFormatMetadata(i23, mdtaFromMeta, builderBuildUpon, format.metadata, metadata, metadata2);
                        if (sparseArray2.size() == 1) {
                            defaultSampleValues = (DefaultSampleValues) sparseArray2.valueAt(i21);
                        } else {
                            defaultSampleValues = (DefaultSampleValues) sparseArray2.get(i24);
                            defaultSampleValues.getClass();
                        }
                        sparseArray.put(i24, new TrackBundle(trackOutputTrack, trackSampleTable, defaultSampleValues, new Format(builderBuildUpon)));
                        this.durationUs = Math.max(this.durationUs, j2);
                        i22 = i25 + 1;
                        containerMimeType = str;
                        traks = arrayList9;
                        size3 = i;
                        i21 = 0;
                    }
                    this.extractorOutput.endTracks();
                } else {
                    ArrayList arrayList10 = traks;
                    UtilsKt.checkState(sparseArray.size() == size3);
                    int i27 = 0;
                    while (i27 < size3) {
                        ArrayList arrayList11 = arrayList10;
                        TrackSampleTable trackSampleTable2 = (TrackSampleTable) arrayList11.get(i27);
                        int i28 = trackSampleTable2.track.id;
                        TrackBundle trackBundle = (TrackBundle) sparseArray.get(i28);
                        if (sparseArray2.size() == 1) {
                            defaultSampleValues2 = (DefaultSampleValues) sparseArray2.valueAt(0);
                        } else {
                            defaultSampleValues2 = (DefaultSampleValues) sparseArray2.get(i28);
                            defaultSampleValues2.getClass();
                        }
                        trackBundle.moovSampleTable = trackSampleTable2;
                        trackBundle.defaultSampleValues = defaultSampleValues2;
                        trackBundle.output.format(trackBundle.baseFormat);
                        trackBundle.resetFragmentInfo();
                        i27++;
                        arrayList10 = arrayList11;
                    }
                }
            } else if (i16 == 1836019558) {
                int size4 = arrayList6.size();
                int i29 = 0;
                while (i29 < size4) {
                    Mp4Box$ContainerBox mp4Box$ContainerBox2 = (Mp4Box$ContainerBox) arrayList6.get(i29);
                    if (mp4Box$ContainerBox2.flags == 1953653094) {
                        Mp4Box$LeafBox leafBoxOfType3 = mp4Box$ContainerBox2.getLeafBoxOfType(1952868452);
                        ArrayList arrayList12 = mp4Box$ContainerBox2.leafChildren;
                        leafBoxOfType3.getClass();
                        ParsableByteArray parsableByteArray2 = leafBoxOfType3.data;
                        parsableByteArray2.setPosition(8);
                        int i30 = parsableByteArray2.readInt();
                        byte[] bArr2 = BoxParser.opusMagic;
                        TrackBundle trackBundle2 = (TrackBundle) sparseArray.get(parsableByteArray2.readInt());
                        if (trackBundle2 == null) {
                            i3 = size4;
                            trackBundle2 = null;
                        } else {
                            TrackFragment trackFragment = trackBundle2.fragment;
                            if ((i30 & 1) != 0) {
                                long unsignedLongToLong = parsableByteArray2.readUnsignedLongToLong();
                                trackFragment.dataPosition = unsignedLongToLong;
                                trackFragment.auxiliaryDataPosition = unsignedLongToLong;
                            }
                            DefaultSampleValues defaultSampleValues3 = trackBundle2.defaultSampleValues;
                            int i31 = (i30 & 2) != 0 ? parsableByteArray2.readInt() - 1 : defaultSampleValues3.sampleDescriptionIndex;
                            int i32 = (i30 & 8) != 0 ? parsableByteArray2.readInt() : defaultSampleValues3.duration;
                            if ((i30 & 16) != 0) {
                                i3 = size4;
                                i6 = parsableByteArray2.readInt();
                            } else {
                                i3 = size4;
                                i6 = defaultSampleValues3.size;
                            }
                            trackFragment.header = new DefaultSampleValues(i31, i32, i6, (i30 & 32) != 0 ? parsableByteArray2.readInt() : defaultSampleValues3.flags);
                        }
                        if (trackBundle2 == null) {
                            i4 = i29;
                            arrayList2 = arrayList6;
                            arrayList3 = arrayList7;
                            i5 = i17;
                        } else {
                            TrackFragment trackFragment2 = trackBundle2.fragment;
                            long j4 = trackFragment2.nextFragmentDecodeTime;
                            boolean z4 = trackFragment2.nextFragmentDecodeTimeIncludesMoov;
                            trackBundle2.resetFragmentInfo();
                            trackBundle2.currentlyInFragment = true;
                            Mp4Box$LeafBox leafBoxOfType4 = mp4Box$ContainerBox2.getLeafBoxOfType(1952867444);
                            if (leafBoxOfType4 == null || (i17 & 2) != 0) {
                                trackFragment2.nextFragmentDecodeTime = j4;
                                trackFragment2.nextFragmentDecodeTimeIncludesMoov = z4;
                            } else {
                                ParsableByteArray parsableByteArray3 = leafBoxOfType4.data;
                                parsableByteArray3.setPosition(8);
                                trackFragment2.nextFragmentDecodeTime = BoxParser.parseFullBoxVersion(parsableByteArray3.readInt()) == 1 ? parsableByteArray3.readUnsignedLongToLong() : parsableByteArray3.readUnsignedInt();
                                trackFragment2.nextFragmentDecodeTimeIncludesMoov = true;
                            }
                            int size5 = arrayList12.size();
                            int i33 = 0;
                            int i34 = 0;
                            int i35 = 0;
                            while (true) {
                                i7 = 1953658222;
                                if (i33 >= size5) {
                                    break;
                                }
                                Mp4Box$LeafBox mp4Box$LeafBox2 = (Mp4Box$LeafBox) arrayList12.get(i33);
                                int i36 = i29;
                                if (mp4Box$LeafBox2.flags == 1953658222) {
                                    ParsableByteArray parsableByteArray4 = mp4Box$LeafBox2.data;
                                    parsableByteArray4.setPosition(12);
                                    int unsignedIntToInt = parsableByteArray4.readUnsignedIntToInt();
                                    if (unsignedIntToInt > 0) {
                                        i35 += unsignedIntToInt;
                                        i34++;
                                    }
                                }
                                i33++;
                                i29 = i36;
                            }
                            i4 = i29;
                            trackBundle2.currentTrackRunIndex = 0;
                            trackBundle2.currentSampleInTrackRun = 0;
                            trackBundle2.currentSampleIndex = 0;
                            trackFragment2.trunCount = i34;
                            trackFragment2.sampleCount = i35;
                            if (trackFragment2.trunLength.length < i34) {
                                trackFragment2.trunDataPosition = new long[i34];
                                trackFragment2.trunLength = new int[i34];
                            }
                            if (trackFragment2.sampleSizeTable.length < i35) {
                                int i37 = (i35 * ControlFramesKt.MAX_CONTROL_FRAME_PAYLOAD_SIZE) / 100;
                                trackFragment2.sampleSizeTable = new int[i37];
                                trackFragment2.samplePresentationTimesUs = new long[i37];
                                trackFragment2.sampleIsSyncFrameTable = new boolean[i37];
                                trackFragment2.sampleHasSubsampleEncryptionTable = new boolean[i37];
                            }
                            int i38 = 0;
                            int i39 = 0;
                            int i40 = 0;
                            while (true) {
                                long j5 = 0;
                                if (i38 < size5) {
                                    Mp4Box$LeafBox mp4Box$LeafBox3 = (Mp4Box$LeafBox) arrayList12.get(i38);
                                    if (mp4Box$LeafBox3.flags == i7) {
                                        int i41 = i39 + 1;
                                        ParsableByteArray parsableByteArray5 = mp4Box$LeafBox3.data;
                                        parsableByteArray5.setPosition(8);
                                        int i42 = parsableByteArray5.readInt();
                                        byte[] bArr3 = BoxParser.opusMagic;
                                        i10 = i38;
                                        Track track2 = trackBundle2.moovSampleTable.track;
                                        arrayList4 = arrayList6;
                                        DefaultSampleValues defaultSampleValues4 = trackFragment2.header;
                                        String str2 = Util.DEVICE_DEBUG_INFO;
                                        arrayList5 = arrayList7;
                                        trackFragment2.trunLength[i39] = parsableByteArray5.readUnsignedIntToInt();
                                        long[] jArr = trackFragment2.trunDataPosition;
                                        i11 = size5;
                                        i12 = i17;
                                        long j6 = trackFragment2.dataPosition;
                                        jArr[i39] = j6;
                                        if ((i42 & 1) != 0) {
                                            jArr[i39] = j6 + parsableByteArray5.readInt();
                                        }
                                        boolean z5 = (i42 & 4) != 0;
                                        int i43 = defaultSampleValues4.flags;
                                        if (z5) {
                                            i43 = parsableByteArray5.readInt();
                                        }
                                        boolean z6 = (i42 & 256) != 0;
                                        boolean z7 = z5;
                                        boolean z8 = (i42 & 512) != 0;
                                        boolean z9 = (i42 & 1024) != 0;
                                        boolean z10 = (i42 & 2048) != 0;
                                        boolean z11 = z9;
                                        long[] jArr2 = track2.editListDurations;
                                        int i44 = i43;
                                        long[] jArr3 = track2.editListMediaTimes;
                                        if (jArr2 == null || jArr2.length != 1 || jArr3 == null) {
                                            z2 = z6;
                                        } else {
                                            long j7 = jArr2[0];
                                            if (j7 == 0) {
                                                z2 = z6;
                                            } else {
                                                z2 = z6;
                                                long j8 = track2.movieTimescale;
                                                RoundingMode roundingMode = RoundingMode.DOWN;
                                                if (Util.scaleLargeValue(j7, 1000000L, j8, roundingMode) + Util.scaleLargeValue(jArr3[0], 1000000L, track2.timescale, roundingMode) >= track2.durationUs) {
                                                }
                                            }
                                            j5 = jArr3[0];
                                        }
                                        int[] iArr = trackFragment2.sampleSizeTable;
                                        long[] jArr4 = trackFragment2.samplePresentationTimesUs;
                                        boolean z12 = z2;
                                        boolean[] zArr = trackFragment2.sampleIsSyncFrameTable;
                                        boolean z13 = track2.type == 2 && (i12 & 1) != 0;
                                        int i45 = trackFragment2.trunLength[i39] + i40;
                                        int i46 = i40;
                                        long j9 = track2.timescale;
                                        boolean z14 = z10;
                                        long j10 = trackFragment2.nextFragmentDecodeTime;
                                        int i47 = i46;
                                        while (i47 < i45) {
                                            int i48 = z12 ? parsableByteArray5.readInt() : defaultSampleValues4.duration;
                                            boolean z15 = z14;
                                            if (i48 < 0) {
                                                throw ParserException.createForMalformedContainer(null, "Unexpected negative value: " + i48);
                                            }
                                            if (z8) {
                                                z3 = z13;
                                                i13 = parsableByteArray5.readInt();
                                            } else {
                                                z3 = z13;
                                                i13 = defaultSampleValues4.size;
                                            }
                                            if (i13 < 0) {
                                                throw ParserException.createForMalformedContainer(null, "Unexpected negative value: " + i13);
                                            }
                                            int i49 = z11 ? parsableByteArray5.readInt() : (i47 == 0 && z7) ? i44 : defaultSampleValues4.flags;
                                            if (z15) {
                                                i14 = i49;
                                                i15 = parsableByteArray5.readInt();
                                            } else {
                                                i14 = i49;
                                                i15 = 0;
                                            }
                                            int i50 = i45;
                                            long[] jArr5 = jArr4;
                                            long jScaleLargeValue = Util.scaleLargeValue((i15 + j10) - j5, 1000000L, j9, RoundingMode.DOWN);
                                            jArr5[i47] = jScaleLargeValue;
                                            if (!trackFragment2.nextFragmentDecodeTimeIncludesMoov) {
                                                jArr5[i47] = jScaleLargeValue + trackBundle2.moovSampleTable.durationUs;
                                            }
                                            iArr[i47] = i13;
                                            zArr[i47] = ((i14 >> 16) & 1) == 0 && (!z3 || i47 == 0);
                                            j10 += i48;
                                            i47++;
                                            z14 = z15;
                                            z13 = z3;
                                            jArr4 = jArr5;
                                            i45 = i50;
                                        }
                                        trackFragment2.nextFragmentDecodeTime = j10;
                                        i39 = i41;
                                        i40 = i45;
                                    } else {
                                        i10 = i38;
                                        arrayList4 = arrayList6;
                                        arrayList5 = arrayList7;
                                        i11 = size5;
                                        i12 = i17;
                                    }
                                    i38 = i10 + 1;
                                    arrayList6 = arrayList4;
                                    arrayList7 = arrayList5;
                                    i17 = i12;
                                    size5 = i11;
                                    i7 = 1953658222;
                                } else {
                                    arrayList2 = arrayList6;
                                    arrayList3 = arrayList7;
                                    i5 = i17;
                                    Track track3 = trackBundle2.moovSampleTable.track;
                                    DefaultSampleValues defaultSampleValues5 = trackFragment2.header;
                                    defaultSampleValues5.getClass();
                                    TrackEncryptionBox trackEncryptionBox = track3.sampleDescriptionEncryptionBoxes[defaultSampleValues5.sampleDescriptionIndex];
                                    Mp4Box$LeafBox leafBoxOfType5 = mp4Box$ContainerBox2.getLeafBoxOfType(1935763834);
                                    if (leafBoxOfType5 != null) {
                                        trackEncryptionBox.getClass();
                                        ParsableByteArray parsableByteArray6 = leafBoxOfType5.data;
                                        short s = trackEncryptionBox.perSampleIvSize;
                                        parsableByteArray6.setPosition(8);
                                        int i51 = parsableByteArray6.readInt();
                                        byte[] bArr4 = BoxParser.opusMagic;
                                        if ((i51 & 1) == 1) {
                                            parsableByteArray6.skipBytes(8);
                                        }
                                        int unsignedByte = parsableByteArray6.readUnsignedByte();
                                        int unsignedIntToInt2 = parsableByteArray6.readUnsignedIntToInt();
                                        if (unsignedIntToInt2 > trackFragment2.sampleCount) {
                                            StringBuilder sbM2m = IntIntPair$$ExternalSyntheticOutline0.m2m(unsignedIntToInt2, "Saiz sample count ", " is greater than fragment sample count");
                                            sbM2m.append(trackFragment2.sampleCount);
                                            throw ParserException.createForMalformedContainer(null, sbM2m.toString());
                                        }
                                        if (unsignedByte == 0) {
                                            boolean[] zArr2 = trackFragment2.sampleHasSubsampleEncryptionTable;
                                            i9 = 0;
                                            for (int i52 = 0; i52 < unsignedIntToInt2; i52++) {
                                                int unsignedByte2 = parsableByteArray6.readUnsignedByte();
                                                i9 += unsignedByte2;
                                                zArr2[i52] = unsignedByte2 > s;
                                            }
                                            z = false;
                                        } else {
                                            boolean z16 = unsignedByte > s;
                                            i9 = unsignedByte * unsignedIntToInt2;
                                            z = false;
                                            Arrays.fill(trackFragment2.sampleHasSubsampleEncryptionTable, 0, unsignedIntToInt2, z16);
                                        }
                                        Arrays.fill(trackFragment2.sampleHasSubsampleEncryptionTable, unsignedIntToInt2, trackFragment2.sampleCount, z);
                                        if (i9 > 0) {
                                            trackFragment2.sampleEncryptionData.reset(i9);
                                            trackFragment2.definesEncryptionData = true;
                                            trackFragment2.sampleEncryptionDataNeedsFill = true;
                                        }
                                    }
                                    Mp4Box$LeafBox leafBoxOfType6 = mp4Box$ContainerBox2.getLeafBoxOfType(1935763823);
                                    if (leafBoxOfType6 != null) {
                                        ParsableByteArray parsableByteArray7 = leafBoxOfType6.data;
                                        parsableByteArray7.setPosition(8);
                                        int i53 = parsableByteArray7.readInt();
                                        byte[] bArr5 = BoxParser.opusMagic;
                                        if ((i53 & 1) == 1) {
                                            parsableByteArray7.skipBytes(8);
                                        }
                                        int unsignedIntToInt3 = parsableByteArray7.readUnsignedIntToInt();
                                        if (unsignedIntToInt3 != 1) {
                                            throw ParserException.createForMalformedContainer(null, "Unexpected saio entry count: " + unsignedIntToInt3);
                                        }
                                        trackFragment2.auxiliaryDataPosition += BoxParser.parseFullBoxVersion(i53) == 0 ? parsableByteArray7.readUnsignedInt() : parsableByteArray7.readUnsignedLongToLong();
                                    }
                                    Mp4Box$LeafBox leafBoxOfType7 = mp4Box$ContainerBox2.getLeafBoxOfType(1936027235);
                                    if (leafBoxOfType7 != null) {
                                        parseSenc(leafBoxOfType7.data, 0, trackFragment2);
                                    }
                                    String str3 = trackEncryptionBox != null ? trackEncryptionBox.schemeType : null;
                                    ParsableByteArray parsableByteArray8 = null;
                                    ParsableByteArray parsableByteArray9 = null;
                                    for (int i54 = 0; i54 < arrayList12.size(); i54++) {
                                        Mp4Box$LeafBox mp4Box$LeafBox4 = (Mp4Box$LeafBox) arrayList12.get(i54);
                                        ParsableByteArray parsableByteArray10 = mp4Box$LeafBox4.data;
                                        int i55 = mp4Box$LeafBox4.flags;
                                        if (i55 == 1935828848) {
                                            parsableByteArray10.setPosition(12);
                                            if (parsableByteArray10.readInt() == 1936025959) {
                                                parsableByteArray8 = parsableByteArray10;
                                            }
                                        } else if (i55 == 1936158820) {
                                            parsableByteArray10.setPosition(12);
                                            if (parsableByteArray10.readInt() == 1936025959) {
                                                parsableByteArray9 = parsableByteArray10;
                                            }
                                        }
                                    }
                                    if (parsableByteArray8 == null || parsableByteArray9 == null) {
                                        size = arrayList12.size();
                                        for (i8 = 0; i8 < size; i8++) {
                                            Mp4Box$LeafBox mp4Box$LeafBox5 = (Mp4Box$LeafBox) arrayList12.get(i8);
                                            if (mp4Box$LeafBox5.flags == 1970628964) {
                                                ParsableByteArray parsableByteArray11 = mp4Box$LeafBox5.data;
                                                parsableByteArray11.setPosition(8);
                                                byte[] bArr6 = this.scratchBytes;
                                                parsableByteArray11.readBytes(bArr6, 0, 16);
                                                if (Arrays.equals(bArr6, PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE)) {
                                                    parseSenc(parsableByteArray11, 16, trackFragment2);
                                                }
                                            }
                                        }
                                    } else {
                                        parsableByteArray8.setPosition(8);
                                        int fullBoxVersion = BoxParser.parseFullBoxVersion(parsableByteArray8.readInt());
                                        parsableByteArray8.skipBytes(4);
                                        if (fullBoxVersion == 1) {
                                            parsableByteArray8.skipBytes(4);
                                        }
                                        if (parsableByteArray8.readInt() != 1) {
                                            throw ParserException.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        parsableByteArray9.setPosition(8);
                                        int fullBoxVersion2 = BoxParser.parseFullBoxVersion(parsableByteArray9.readInt());
                                        parsableByteArray9.skipBytes(4);
                                        if (fullBoxVersion2 == 1) {
                                            if (parsableByteArray9.readUnsignedInt() == 0) {
                                                throw ParserException.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
                                            }
                                        } else if (fullBoxVersion2 >= 2) {
                                            parsableByteArray9.skipBytes(4);
                                        }
                                        if (parsableByteArray9.readUnsignedInt() != 1) {
                                            throw ParserException.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
                                        }
                                        parsableByteArray9.skipBytes(1);
                                        int unsignedByte3 = parsableByteArray9.readUnsignedByte();
                                        int i56 = (unsignedByte3 & 240) >> 4;
                                        int i57 = unsignedByte3 & 15;
                                        boolean z17 = parsableByteArray9.readUnsignedByte() == 1;
                                        if (z17) {
                                            int unsignedByte4 = parsableByteArray9.readUnsignedByte();
                                            byte[] bArr7 = new byte[16];
                                            parsableByteArray9.readBytes(bArr7, 0, 16);
                                            if (unsignedByte4 == 0) {
                                                int unsignedByte5 = parsableByteArray9.readUnsignedByte();
                                                byte[] bArr8 = new byte[unsignedByte5];
                                                parsableByteArray9.readBytes(bArr8, 0, unsignedByte5);
                                                bArr = bArr8;
                                            } else {
                                                bArr = null;
                                            }
                                            trackFragment2.definesEncryptionData = true;
                                            trackFragment2.trackEncryptionBox = new TrackEncryptionBox(z17, str3, unsignedByte4, bArr7, i56, i57, bArr);
                                        }
                                        size = arrayList12.size();
                                        while (i8 < size) {
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        i3 = size4;
                        i4 = i29;
                        arrayList2 = arrayList6;
                        arrayList3 = arrayList7;
                        i5 = i17;
                    }
                    i29 = i4 + 1;
                    size4 = i3;
                    arrayList6 = arrayList2;
                    arrayList7 = arrayList3;
                    i17 = i5;
                }
                DrmInitData drmInitDataFromAtoms2 = getDrmInitDataFromAtoms(arrayList7);
                if (drmInitDataFromAtoms2 != null) {
                    int size6 = sparseArray.size();
                    for (int i58 = 0; i58 < size6; i58++) {
                        TrackBundle trackBundle3 = (TrackBundle) sparseArray.valueAt(i58);
                        Track track4 = trackBundle3.moovSampleTable.track;
                        DefaultSampleValues defaultSampleValues6 = trackBundle3.fragment.header;
                        String str4 = Util.DEVICE_DEBUG_INFO;
                        TrackEncryptionBox trackEncryptionBox2 = track4.sampleDescriptionEncryptionBoxes[defaultSampleValues6.sampleDescriptionIndex];
                        DrmInitData drmInitDataCopyWithSchemeType = drmInitDataFromAtoms2.copyWithSchemeType(trackEncryptionBox2 != null ? trackEncryptionBox2.schemeType : null);
                        Format.Builder builderBuildUpon2 = trackBundle3.baseFormat.buildUpon();
                        builderBuildUpon2.drmInitData = drmInitDataCopyWithSchemeType;
                        trackBundle3.output.format(new Format(builderBuildUpon2));
                    }
                }
                if (this.pendingSeekTimeUs != -9223372036854775807L) {
                    int size7 = sparseArray.size();
                    for (int i59 = 0; i59 < size7; i59++) {
                        TrackBundle trackBundle4 = (TrackBundle) sparseArray.valueAt(i59);
                        long j11 = this.pendingSeekTimeUs;
                        int i60 = trackBundle4.currentSampleIndex;
                        while (true) {
                            TrackFragment trackFragment3 = trackBundle4.fragment;
                            if (i60 >= trackFragment3.sampleCount || trackFragment3.samplePresentationTimesUs[i60] > j11) {
                                break;
                            }
                            if (trackFragment3.sampleIsSyncFrameTable[i60]) {
                                trackBundle4.firstSampleToOutputIndex = i60;
                            }
                            i60++;
                        }
                    }
                    this.pendingSeekTimeUs = -9223372036854775807L;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((Mp4Box$ContainerBox) arrayDeque.peek()).containerChildren.add(mp4Box$ContainerBox);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01e0, code lost:
    
        if (r31.isSampleDependedOn != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e2, code lost:
    
        r2 = androidx.media3.container.OpusUtil.numberOfBytesInNalUnitHeader(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f2, code lost:
    
        if ((r4 + r2) > (r31.sampleSize - r31.sampleBytesWritten)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01f4, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f7, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01f8, code lost:
    
        r1.readFully(r8, r12, r4 + r2);
        r6.setPosition(0);
        r20 = r6.readInt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0205, code lost:
    
        if (r20 < 0) goto L520;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0207, code lost:
    
        r31.sampleCurrentNalBytesRemaining = r20 - r2;
        r13 = r31.nalStartCode;
        r20 = r4;
        r13.setPosition(0);
        r9.sampleData(4, r13);
        r31.sampleBytesWritten += 4;
        r31.sampleSize += r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0224, code lost:
    
        if (r31.ceaTrackOutputs.length <= 0) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0226, code lost:
    
        if (r2 <= 0) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0228, code lost:
    
        r4 = androidx.media3.container.OpusUtil.getNalStructureMimeType(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x022c, code lost:
    
        if (r4 != null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0233, code lost:
    
        switch(r4.hashCode()) {
            case -1662541442: goto L125;
            case 1331836730: goto L121;
            case 1331856911: goto L117;
            default: goto L116;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0236, code lost:
    
        r4 = 65535;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x023f, code lost:
    
        if (r4.equals("video/vvc") != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0242, code lost:
    
        r4 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0249, code lost:
    
        if (r4.equals("video/avc") != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x024c, code lost:
    
        r4 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0252, code lost:
    
        if (r4.equals("video/hevc") != false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0255, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0256, code lost:
    
        switch(r4) {
            case 0: goto L137;
            case 1: goto L134;
            case 2: goto L131;
            default: goto L140;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0265, code lost:
    
        if (((r8[5] & 248) >> 3) != 23) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x026f, code lost:
    
        if ((r8[4] & 31) != 6) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x027f, code lost:
    
        if (((r8[4] & 126) >> 1) != 39) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0281, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0283, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0284, code lost:
    
        r31.processSeiNalUnitPayload = r4;
        r9.sampleData(r2, r6);
        r31.sampleBytesWritten += r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x028e, code lost:
    
        if (r2 <= 0) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0292, code lost:
    
        if (r31.isSampleDependedOn != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0298, code lost:
    
        if (androidx.media3.container.OpusUtil.isDependedOn(r8, r2, r5) == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x029a, code lost:
    
        r31.isSampleDependedOn = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x029d, code lost:
    
        r2 = r17;
        r4 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02aa, code lost:
    
        throw androidx.media3.common.ParserException.createForMalformedContainer(null, "Invalid NAL length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02ab, code lost:
    
        r20 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02af, code lost:
    
        if (r31.processSeiNalUnitPayload == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02b1, code lost:
    
        r4 = r31.nalUnitWithoutHeaderBuffer;
        r4.reset(r2);
        r24 = r6;
        r1.readFully(r4.data, 0, r31.sampleCurrentNalBytesRemaining);
        r9.sampleData(r31.sampleCurrentNalBytesRemaining, r4);
        r2 = r31.sampleCurrentNalBytesRemaining;
        r2 = androidx.media3.container.OpusUtil.unescapeStream(r4.data, r4.limit);
        r4.setPosition(0);
        r4.setLimit(r2);
        r2 = r5.maxNumReorderSamples;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02da, code lost:
    
        if (r2 != (-1)) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02de, code lost:
    
        if (r7.size == 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02e0, code lost:
    
        r7.setMaxSize(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02e6, code lost:
    
        if (r7.size == r2) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02e8, code lost:
    
        r7.setMaxSize(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02eb, code lost:
    
        r7.add(r14, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02f7, code lost:
    
        if ((r17.getCurrentSampleFlags() & 4) == 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02f9, code lost:
    
        r7.flushQueueDownToSize(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02fc, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02ff, code lost:
    
        r24 = r6;
        r2 = r9.sampleData((androidx.media3.common.DataReader) r1, r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0308, code lost:
    
        r31.sampleBytesWritten += r2;
        r31.sampleCurrentNalBytesRemaining -= r2;
        r2 = r17;
        r4 = r20;
        r6 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x031a, code lost:
    
        r17 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x031c, code lost:
    
        r2 = r31.sampleBytesWritten;
        r4 = r31.sampleSize;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0320, code lost:
    
        if (r2 >= r4) goto L529;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0322, code lost:
    
        r31.sampleBytesWritten += r9.sampleData((androidx.media3.common.DataReader) r1, r4 - r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x032e, code lost:
    
        r1 = r17.getCurrentSampleFlags();
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0334, code lost:
    
        if (r31.isSampleDependedOn != false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0336, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0339, code lost:
    
        r12 = r1;
        r1 = r17.getEncryptionBoxIfEncrypted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x033e, code lost:
    
        if (r1 == null) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0340, code lost:
    
        r10 = r14;
        r15 = r1.cryptoData;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0345, code lost:
    
        r10 = r14;
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0347, code lost:
    
        r9.sampleMetadata(r10, r12, r31.sampleSize, 0, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0351, code lost:
    
        if (r3.isEmpty() != false) goto L525;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0353, code lost:
    
        r1 = (androidx.media3.extractor.mp4.FragmentedMp4Extractor.MetadataSampleInfo) r3.removeFirst();
        r31.pendingMetadataSampleBytes -= r1.size;
        r4 = r1.sampleTimeUs;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0364, code lost:
    
        if (r1.sampleTimeIsRelative == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0366, code lost:
    
        r4 = r4 + r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0367, code lost:
    
        r25 = r4;
        r2 = r31.emsgTrackOutputs;
        r4 = r2.length;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x036d, code lost:
    
        if (r5 >= r4) goto L528;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x036f, code lost:
    
        r2[r5].sampleMetadata(r25, 1, r1.size, r31.pendingMetadataSampleBytes, null);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0387, code lost:
    
        if (r17.next() != false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0389, code lost:
    
        r31.currentTrackBundle = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x038c, code lost:
    
        r31.parserState = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0391, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x065a, code lost:
    
        throw androidx.media3.common.ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c8, code lost:
    
        r9 = r2.output;
        r5 = r2.fragment;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d7, code lost:
    
        if (r31.parserState != 3) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00db, code lost:
    
        if (r2.currentlyInFragment != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00dd, code lost:
    
        r6 = r2.moovSampleTable.sizes[r2.currentSampleIndex];
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e6, code lost:
    
        r6 = r5.sampleSizeTable[r2.currentSampleIndex];
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ec, code lost:
    
        r31.sampleSize = r6;
        r6 = r2.moovSampleTable.track.format;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fa, code lost:
    
        if (java.util.Objects.equals(r6.sampleMimeType, "video/avc") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fe, code lost:
    
        if ((r4 & 64) == 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0100, code lost:
    
        r4 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0103, code lost:
    
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x010c, code lost:
    
        if (java.util.Objects.equals(r6.sampleMimeType, "video/hevc") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0110, code lost:
    
        if ((r4 & 128) == 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0113, code lost:
    
        r31.isSampleDependedOn = r4 ^ 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x011b, code lost:
    
        if (r2.currentSampleIndex >= r2.firstSampleToOutputIndex) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011d, code lost:
    
        r1.skipFully(r31.sampleSize);
        r1 = r2.getEncryptionBoxIfEncrypted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0126, code lost:
    
        if (r1 != null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0129, code lost:
    
        r3 = r5.sampleEncryptionData;
        r1 = r1.perSampleIvSize;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012d, code lost:
    
        if (r1 == 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012f, code lost:
    
        r3.skipBytes(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0132, code lost:
    
        r1 = r2.currentSampleIndex;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0136, code lost:
    
        if (r5.definesEncryptionData == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x013c, code lost:
    
        if (r5.sampleHasSubsampleEncryptionTable[r1] == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013e, code lost:
    
        r3.skipBytes(r3.readUnsignedShort() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x014a, code lost:
    
        if (r2.next() != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x014c, code lost:
    
        r31.currentTrackBundle = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x014f, code lost:
    
        r31.parserState = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0152, code lost:
    
        return r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x015b, code lost:
    
        if (r2.moovSampleTable.track.sampleTransformation != r22) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x015d, code lost:
    
        r31.sampleSize -= 8;
        r1.skipFully(r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0168, code lost:
    
        r4 = "audio/ac4".equals(r2.moovSampleTable.track.format.sampleMimeType);
        r6 = r31.sampleSize;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0178, code lost:
    
        if (r4 == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x017a, code lost:
    
        r31.sampleBytesWritten = r2.outputSampleEncryptionData(r6, 7);
        androidx.media3.extractor.AacUtil.getAc4SampleHeader(r31.sampleSize, r8);
        r9.sampleData(7, r8);
        r6 = r31.sampleBytesWritten + 7;
        r31.sampleBytesWritten = r6;
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0191, code lost:
    
        r4 = r21;
        r6 = r2.outputSampleEncryptionData(r6, r4);
        r31.sampleBytesWritten = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0199, code lost:
    
        r31.sampleSize += r6;
        r31.parserState = 4;
        r31.sampleCurrentNalBytesRemaining = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a2, code lost:
    
        r4 = r2.moovSampleTable;
        r6 = r4.track;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a8, code lost:
    
        if (r2.currentlyInFragment != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01aa, code lost:
    
        r14 = r4.timestampsUs[r2.currentSampleIndex];
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01b1, code lost:
    
        r14 = r5.samplePresentationTimesUs[r2.currentSampleIndex];
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b7, code lost:
    
        r4 = r6.nalUnitLengthFieldLength;
        r5 = r6.format;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01bb, code lost:
    
        if (r4 == 0) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01bd, code lost:
    
        r6 = r31.nalPrefix;
        r8 = r6.data;
        r8[0] = 0;
        r8[1] = 0;
        r8[r19] = 0;
        r12 = 4 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01cd, code lost:
    
        r17 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d3, code lost:
    
        if (r31.sampleBytesWritten >= r31.sampleSize) goto L518;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01d5, code lost:
    
        r2 = r31.sampleCurrentNalBytesRemaining;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01d7, code lost:
    
        if (r2 != 0) goto L519;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01dc, code lost:
    
        if (r31.ceaTrackOutputs.length > 0) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        char c;
        int i;
        int i2;
        int i3;
        String nullTerminatedString;
        String nullTerminatedString2;
        long jScaleLargeValue;
        long unsignedInt;
        long j;
        long j2;
        int i4;
        ExtractorInput extractorInput2 = extractorInput;
        while (true) {
            byte b = this.parserState;
            ArrayDeque arrayDeque = this.containerAtoms;
            RulerTrackingMap rulerTrackingMap = this.reorderingBufferQueue;
            ParsableByteArray parsableByteArray = this.scratch;
            NetworkHeaders.Builder builder = this.chunkIndexMerger;
            SparseArray sparseArray = this.trackBundles;
            int i5 = 1;
            if (b != 0) {
                ArrayDeque arrayDeque2 = this.pendingMetadataSampleInfos;
                int i6 = this.flags;
                if (b != 1) {
                    long j3 = Long.MAX_VALUE;
                    if (b != 2) {
                        TrackBundle trackBundle = this.currentTrackBundle;
                        if (trackBundle != null) {
                            c = 2;
                            i = 1;
                            i2 = 8;
                            i3 = 0;
                            break;
                        }
                        int size = sparseArray.size();
                        c = 2;
                        TrackBundle trackBundle2 = null;
                        int i7 = 0;
                        while (i7 < size) {
                            TrackBundle trackBundle3 = (TrackBundle) sparseArray.valueAt(i7);
                            boolean z = trackBundle3.currentlyInFragment;
                            int i8 = i5;
                            TrackFragment trackFragment = trackBundle3.fragment;
                            if ((z || trackBundle3.currentSampleIndex != trackBundle3.moovSampleTable.sampleCount) && (!z || trackBundle3.currentTrackRunIndex != trackFragment.trunCount)) {
                                long j4 = !z ? trackBundle3.moovSampleTable.offsets[trackBundle3.currentSampleIndex] : trackFragment.trunDataPosition[trackBundle3.currentTrackRunIndex];
                                if (j4 < j3) {
                                    j3 = j4;
                                    trackBundle2 = trackBundle3;
                                }
                            }
                            i7++;
                            i5 = i8;
                        }
                        i = i5;
                        i2 = 8;
                        i3 = 0;
                        if (trackBundle2 == null) {
                            int position = (int) (this.endOfMdatPosition - extractorInput2.getPosition());
                            if (position < 0) {
                                throw ParserException.createForMalformedContainer(null, "Offset to end of mdat was negative.");
                            }
                            extractorInput2.skipFully(position);
                            enterReadingAtomHeaderState();
                        } else {
                            int position2 = (int) ((!trackBundle2.currentlyInFragment ? trackBundle2.moovSampleTable.offsets[trackBundle2.currentSampleIndex] : trackBundle2.fragment.trunDataPosition[trackBundle2.currentTrackRunIndex]) - extractorInput2.getPosition());
                            if (position2 < 0) {
                                Log.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                position2 = 0;
                            }
                            extractorInput2.skipFully(position2);
                            this.currentTrackBundle = trackBundle2;
                            trackBundle = trackBundle2;
                        }
                    } else {
                        int size2 = sparseArray.size();
                        TrackBundle trackBundle4 = null;
                        for (int i9 = 0; i9 < size2; i9++) {
                            TrackFragment trackFragment2 = ((TrackBundle) sparseArray.valueAt(i9)).fragment;
                            if (trackFragment2.sampleEncryptionDataNeedsFill) {
                                long j5 = trackFragment2.auxiliaryDataPosition;
                                if (j5 < j3) {
                                    trackBundle4 = (TrackBundle) sparseArray.valueAt(i9);
                                    j3 = j5;
                                }
                            }
                        }
                        if (trackBundle4 == null) {
                            this.parserState = (byte) 3;
                        } else {
                            int position3 = (int) (j3 - extractorInput2.getPosition());
                            if (position3 < 0) {
                                throw ParserException.createForMalformedContainer(null, "Offset to encryption data was negative.");
                            }
                            extractorInput2.skipFully(position3);
                            TrackFragment trackFragment3 = trackBundle4.fragment;
                            ParsableByteArray parsableByteArray2 = trackFragment3.sampleEncryptionData;
                            extractorInput2.readFully(parsableByteArray2.data, 0, parsableByteArray2.limit);
                            parsableByteArray2.setPosition(0);
                            trackFragment3.sampleEncryptionDataNeedsFill = false;
                        }
                    }
                } else {
                    int i10 = (int) (this.atomSize - this.atomHeaderBytesRead);
                    ParsableByteArray parsableByteArray3 = this.atomData;
                    if (parsableByteArray3 != null) {
                        extractorInput2.readFully(parsableByteArray3.data, 8, i10);
                        int i11 = this.atomType;
                        Mp4Box$LeafBox mp4Box$LeafBox = new Mp4Box$LeafBox(i11, parsableByteArray3);
                        if (!arrayDeque.isEmpty()) {
                            ((Mp4Box$ContainerBox) arrayDeque.peek()).leafChildren.add(mp4Box$LeafBox);
                        } else if (i11 == 1936286840) {
                            Pair sidx = parseSidx(extractorInput2.getPosition(), parsableByteArray3);
                            builder.add((ChunkIndex) sidx.second);
                            LinkedHashMap linkedHashMap = builder.data;
                            this.segmentIndexEarliestPresentationTimeUs = ((Long) sidx.first).longValue();
                            if (this.upfrontSidxScanComplete) {
                                i4 = 1;
                            } else {
                                i4 = 1;
                                this.extractorOutput.seekMap(linkedHashMap.size() == 1 ? (SeekMap) sidx.second : builder.merge());
                                this.haveOutputSeekMap = true;
                            }
                            if ((i6 & 256) != 0 && !this.upfrontSidxScanComplete && linkedHashMap.size() > i4) {
                                this.seekPositionBeforeSidxProcessing = extractorInput2.getPosition();
                            }
                        } else if (i11 == 1701671783 && this.emsgTrackOutputs.length != 0) {
                            parsableByteArray3.setPosition(8);
                            int fullBoxVersion = BoxParser.parseFullBoxVersion(parsableByteArray3.readInt());
                            long j6 = -9223372036854775807L;
                            if (fullBoxVersion == 0) {
                                nullTerminatedString = parsableByteArray3.readNullTerminatedString();
                                nullTerminatedString.getClass();
                                nullTerminatedString2 = parsableByteArray3.readNullTerminatedString();
                                nullTerminatedString2.getClass();
                                long unsignedInt2 = parsableByteArray3.readUnsignedInt();
                                long unsignedInt3 = parsableByteArray3.readUnsignedInt();
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long jScaleLargeValue2 = Util.scaleLargeValue(unsignedInt3, 1000000L, unsignedInt2, roundingMode);
                                long j7 = this.segmentIndexEarliestPresentationTimeUs;
                                long j8 = j7 != -9223372036854775807L ? j7 + jScaleLargeValue2 : -9223372036854775807L;
                                jScaleLargeValue = Util.scaleLargeValue(parsableByteArray3.readUnsignedInt(), 1000L, unsignedInt2, roundingMode);
                                unsignedInt = parsableByteArray3.readUnsignedInt();
                                j = -9223372036854775807L;
                                j6 = jScaleLargeValue2;
                                j2 = j8;
                            } else if (fullBoxVersion != 1) {
                                Format$$ExternalSyntheticOutline0.m(fullBoxVersion, "Skipping unsupported emsg version: ", "FragmentedMp4Extractor");
                            } else {
                                long unsignedInt4 = parsableByteArray3.readUnsignedInt();
                                long unsignedLongToLong = parsableByteArray3.readUnsignedLongToLong();
                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                long jScaleLargeValue3 = Util.scaleLargeValue(unsignedLongToLong, 1000000L, unsignedInt4, roundingMode2);
                                jScaleLargeValue = Util.scaleLargeValue(parsableByteArray3.readUnsignedInt(), 1000L, unsignedInt4, roundingMode2);
                                unsignedInt = parsableByteArray3.readUnsignedInt();
                                nullTerminatedString = parsableByteArray3.readNullTerminatedString();
                                nullTerminatedString.getClass();
                                nullTerminatedString2 = parsableByteArray3.readNullTerminatedString();
                                nullTerminatedString2.getClass();
                                j2 = jScaleLargeValue3;
                                j = -9223372036854775807L;
                            }
                            byte[] bArr = new byte[parsableByteArray3.bytesLeft()];
                            long j9 = j;
                            parsableByteArray3.readBytes(bArr, 0, parsableByteArray3.bytesLeft());
                            WeakCache weakCache = this.eventMessageEncoder;
                            DataOutputStream dataOutputStream = (DataOutputStream) weakCache.referenceQueue;
                            ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) weakCache.values;
                            byteArrayOutputStream.reset();
                            try {
                                dataOutputStream.writeBytes(nullTerminatedString);
                                dataOutputStream.writeByte(0);
                                dataOutputStream.writeBytes(nullTerminatedString2);
                                dataOutputStream.writeByte(0);
                                dataOutputStream.writeLong(jScaleLargeValue);
                                dataOutputStream.writeLong(unsignedInt);
                                dataOutputStream.write(bArr);
                                dataOutputStream.flush();
                                ParsableByteArray parsableByteArray4 = new ParsableByteArray(byteArrayOutputStream.toByteArray());
                                int iBytesLeft = parsableByteArray4.bytesLeft();
                                for (TrackOutput trackOutput : this.emsgTrackOutputs) {
                                    parsableByteArray4.setPosition(0);
                                    trackOutput.sampleData(iBytesLeft, parsableByteArray4);
                                }
                                if (j2 == j9) {
                                    arrayDeque2.addLast(new MetadataSampleInfo(iBytesLeft, j6, true));
                                    this.pendingMetadataSampleBytes += iBytesLeft;
                                } else if (arrayDeque2.isEmpty()) {
                                    for (TrackOutput trackOutput2 : this.emsgTrackOutputs) {
                                        trackOutput2.sampleMetadata(j2, 1, iBytesLeft, 0, null);
                                    }
                                } else {
                                    arrayDeque2.addLast(new MetadataSampleInfo(iBytesLeft, j2, false));
                                    this.pendingMetadataSampleBytes += iBytesLeft;
                                }
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        extractorInput2 = extractorInput;
                    } else {
                        extractorInput2.skipFully(i10);
                    }
                    processAtomEnded(extractorInput2.getPosition());
                }
            } else {
                int i12 = this.atomHeaderBytesRead;
                ParsableByteArray parsableByteArray5 = this.atomHeader;
                if (i12 == 0) {
                    if (!extractorInput2.readFully(parsableByteArray5.data, 0, 8, true)) {
                        long j10 = this.seekPositionBeforeSidxProcessing;
                        if (j10 == -1) {
                            rulerTrackingMap.flushQueueDownToSize(0);
                            return -1;
                        }
                        positionHolder.position = j10;
                        this.seekPositionBeforeSidxProcessing = -1L;
                        this.extractorOutput.seekMap(builder.merge());
                        this.upfrontSidxScanComplete = true;
                        return 1;
                    }
                    this.atomHeaderBytesRead = 8;
                    parsableByteArray5.setPosition(0);
                    this.atomSize = parsableByteArray5.readUnsignedInt();
                    this.atomType = parsableByteArray5.readInt();
                }
                long j11 = this.atomSize;
                if (j11 == 1) {
                    extractorInput2.readFully(parsableByteArray5.data, 8, 8);
                    this.atomHeaderBytesRead += 8;
                    this.atomSize = parsableByteArray5.readUnsignedLongToLong();
                } else if (j11 == 0) {
                    long length = extractorInput2.getLength();
                    if (length == -1 && !arrayDeque.isEmpty()) {
                        length = ((Mp4Box$ContainerBox) arrayDeque.peek()).endPosition;
                    }
                    if (length != -1) {
                        this.atomSize = (length - extractorInput2.getPosition()) + this.atomHeaderBytesRead;
                    }
                }
                long j12 = this.atomSize;
                int i13 = this.atomHeaderBytesRead;
                long j13 = i13;
                if (j12 < j13) {
                    if (this.atomType != 1718773093 || i13 != 8) {
                        break;
                    }
                    this.atomSize = j13;
                    j12 = j13;
                }
                if (this.seekPositionBeforeSidxProcessing != -1) {
                    if (this.atomType == 1936286840) {
                        parsableByteArray.reset((int) j12);
                        System.arraycopy(parsableByteArray5.data, 0, parsableByteArray.data, 0, 8);
                        extractorInput2.readFully(parsableByteArray.data, 8, (int) (this.atomSize - this.atomHeaderBytesRead));
                        builder.add((ChunkIndex) parseSidx(extractorInput2.getPeekPosition(), parsableByteArray).second);
                    } else {
                        extractorInput2.skipFully((int) (j12 - j13), true);
                    }
                    enterReadingAtomHeaderState();
                } else {
                    long position4 = extractorInput2.getPosition() - this.atomHeaderBytesRead;
                    int i14 = this.atomType;
                    if ((i14 == 1836019558 || i14 == 1835295092) && !this.haveOutputSeekMap) {
                        this.extractorOutput.seekMap(new SeekMap.Unseekable(this.durationUs, position4));
                        this.haveOutputSeekMap = true;
                    }
                    if (this.atomType == 1836019558) {
                        int size3 = sparseArray.size();
                        for (int i15 = 0; i15 < size3; i15++) {
                            TrackFragment trackFragment4 = ((TrackBundle) sparseArray.valueAt(i15)).fragment;
                            trackFragment4.getClass();
                            trackFragment4.auxiliaryDataPosition = position4;
                            trackFragment4.dataPosition = position4;
                        }
                    }
                    int i16 = this.atomType;
                    if (i16 == 1835295092) {
                        this.currentTrackBundle = null;
                        this.endOfMdatPosition = position4 + this.atomSize;
                        this.parserState = (byte) 2;
                    } else if (i16 == 1836019574 || i16 == 1953653099 || i16 == 1835297121 || i16 == 1835626086 || i16 == 1937007212 || i16 == 1836019558 || i16 == 1953653094 || i16 == 1836475768 || i16 == 1701082227 || i16 == 1835365473) {
                        long position5 = extractorInput2.getPosition();
                        long j14 = this.atomSize;
                        long j15 = (position5 + j14) - 8;
                        if (j14 != this.atomHeaderBytesRead && this.atomType == 1835365473) {
                            parsableByteArray.reset(8);
                            extractorInput2.peekFully(parsableByteArray.data, 0, 8);
                            BoxParser.maybeSkipRemainingMetaBoxHeaderBytes(parsableByteArray);
                            extractorInput2.skipFully(parsableByteArray.position);
                            extractorInput2.resetPeekPosition();
                        }
                        arrayDeque.push(new Mp4Box$ContainerBox(this.atomType, j15));
                        if (this.atomSize == this.atomHeaderBytesRead) {
                            processAtomEnded(j15);
                        } else {
                            enterReadingAtomHeaderState();
                        }
                    } else if (i16 == 1751411826 || i16 == 1835296868 || i16 == 1836476516 || i16 == 1936286840 || i16 == 1937011556 || i16 == 1937011827 || i16 == 1668576371 || i16 == 1937011555 || i16 == 1937011578 || i16 == 1937013298 || i16 == 1937007471 || i16 == 1668232756 || i16 == 1937011571 || i16 == 1952867444 || i16 == 1952868452 || i16 == 1953196132 || i16 == 1953654136 || i16 == 1953658222 || i16 == 1886614376 || i16 == 1935763834 || i16 == 1935763823 || i16 == 1936027235 || i16 == 1970628964 || i16 == 1935828848 || i16 == 1936158820 || i16 == 1701606260 || i16 == 1835362404 || i16 == 1701671783 || i16 == 1969517665 || i16 == 1801812339 || i16 == 1768715124) {
                        if (this.atomHeaderBytesRead != 8) {
                            throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
                        }
                        if (this.atomSize > 2147483647L) {
                            throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
                        }
                        ParsableByteArray parsableByteArray6 = new ParsableByteArray((int) this.atomSize);
                        System.arraycopy(parsableByteArray5.data, 0, parsableByteArray6.data, 0, 8);
                        this.atomData = parsableByteArray6;
                        this.parserState = (byte) 1;
                    } else {
                        if (this.atomSize > 2147483647L) {
                            throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
                        }
                        this.atomData = null;
                        this.parserState = (byte) 1;
                    }
                }
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        SparseArray sparseArray = this.trackBundles;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((TrackBundle) sparseArray.valueAt(i)).resetFragmentInfo();
        }
        this.pendingMetadataSampleInfos.clear();
        this.pendingMetadataSampleBytes = 0;
        ((PriorityQueue) this.reorderingBufferQueue.layoutNodes).clear();
        this.pendingSeekTimeUs = j2;
        this.containerAtoms.clear();
        enterReadingAtomHeaderState();
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        RegularImmutableList regularImmutableListOf;
        SniffFailure sniffFailureSniffInternal = Sniffer.sniffInternal(extractorInput, true, false);
        if (sniffFailureSniffInternal != null) {
            regularImmutableListOf = ImmutableList.of((Object) sniffFailureSniffInternal);
        } else {
            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
            regularImmutableListOf = RegularImmutableList.EMPTY;
        }
        this.lastSniffFailures = regularImmutableListOf;
        return sniffFailureSniffInternal == null;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }
}
