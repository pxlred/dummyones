package androidx.media3.extractor.mp3;

import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.Id3Peeker;
import androidx.media3.extractor.MpegAudioUtil$Header;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import androidx.media3.extractor.mp3.Mp3InfoReplayGain;
import androidx.media3.extractor.mp3.Seeker;
import com.google.common.base.Predicates$ObjectPredicate;
import com.yalantis.ucrop.view.CropImageView;
import java.io.EOFException;
import java.math.RoundingMode;
import kotlin.math.MathKt;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class Mp3Extractor implements Extractor {
    public TrackOutput currentTrackOutput;
    public boolean disableSeeking;
    public long endPositionOfLastSampleRead;
    public ExtractorOutput extractorOutput;
    public long firstSamplePosition;
    public Metadata id3Metadata;
    public boolean isSeekInProgress;
    public TrackOutput realTrackOutput;
    public int sampleBytesRemaining;
    public long samplesRead;
    public long seekTimeUs;
    public Seeker seeker;
    public final DiscardingTrackOutput skippingTrackOutput;
    public int synchronizedHeaderData;
    public Metadata xingMetadata;
    public final ParsableByteArray scratch = new ParsableByteArray(10);
    public final MpegAudioUtil$Header synchronizedHeader = new MpegAudioUtil$Header();
    public final GaplessInfoHolder gaplessInfoHolder = new GaplessInfoHolder();
    public long basisTimeUs = -9223372036854775807L;
    public final Id3Peeker id3Peeker = new Id3Peeker((byte) 0);

    public Mp3Extractor() {
        DiscardingTrackOutput discardingTrackOutput = new DiscardingTrackOutput();
        this.skippingTrackOutput = discardingTrackOutput;
        this.currentTrackOutput = discardingTrackOutput;
        this.endPositionOfLastSampleRead = -1L;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
        TrackOutput trackOutputTrack = extractorOutput.track(0, 1);
        this.realTrackOutput = trackOutputTrack;
        this.currentTrackOutput = trackOutputTrack;
        this.extractorOutput.endTracks();
    }

    public final void maybeUpdateCbrDurationToLastSample() {
        Seeker seeker = this.seeker;
        if ((seeker instanceof ConstantBitrateSeeker) && ((ConstantBitrateSeeker) seeker).isSeekable()) {
            long j = this.endPositionOfLastSampleRead;
            if (j == -1 || j == this.seeker.getDataEndPosition()) {
                return;
            }
            ConstantBitrateSeeker constantBitrateSeeker = (ConstantBitrateSeeker) this.seeker;
            this.seeker = new ConstantBitrateSeeker(this.endPositionOfLastSampleRead, constantBitrateSeeker.firstFramePosition, constantBitrateSeeker.bitrate, constantBitrateSeeker.frameSize, constantBitrateSeeker.allowSeeksIfLengthUnknown, false);
            ExtractorOutput extractorOutput = this.extractorOutput;
            extractorOutput.getClass();
            extractorOutput.seekMap(this.seeker);
            TrackOutput trackOutput = this.realTrackOutput;
            trackOutput.getClass();
            trackOutput.durationUs(this.seeker.getDurationUs());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean peekEndOfStreamOrHeader(ExtractorInput extractorInput) {
        Seeker seeker = this.seeker;
        if (seeker != null) {
            long dataEndPosition = seeker.getDataEndPosition();
            if (dataEndPosition == -1 || extractorInput.getPeekPosition() <= dataEndPosition - 4) {
                try {
                    return !extractorInput.peekFully(this.scratch.data, 0, 4, true);
                } catch (EOFException unused) {
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean, int] */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws Throwable {
        MpegAudioUtil$Header mpegAudioUtil$Header;
        Throwable th;
        int i;
        long j;
        Seeker seeker;
        ParsableByteArray parsableByteArray;
        long j2;
        ?? r4;
        int iSampleData;
        int i2;
        MpegAudioUtil$Header mpegAudioUtil$Header2;
        int i3;
        long[] jArr;
        Mp3InfoReplayGain mp3InfoReplayGain;
        int i4;
        int i5;
        long j3;
        long jSampleCountToDurationUs;
        long j4;
        long j5;
        Seeker constantBitrateSeeker;
        Metadata metadata;
        Metadata.Entry entry;
        Metadata.Entry entry2;
        char c;
        long jMsToUs;
        MlltSeeker mlltSeeker;
        GaplessInfoHolder gaplessInfoHolder;
        boolean z;
        Seeker unseekableSeeker;
        boolean z2;
        Metadata metadataCopyWithAppendedEntriesFrom;
        long j6;
        long jMax;
        int unsignedByte;
        this.realTrackOutput.getClass();
        String str = Util.DEVICE_DEBUG_INFO;
        int i6 = this.synchronizedHeaderData;
        int i7 = 0;
        MpegAudioUtil$Header mpegAudioUtil$Header3 = this.synchronizedHeader;
        if (i6 == 0) {
            try {
                synchronize(extractorInput, false);
                seeker = this.seeker;
                ParsableByteArray parsableByteArray2 = this.scratch;
                if (seeker != null) {
                    ParsableByteArray parsableByteArray3 = new ParsableByteArray(mpegAudioUtil$Header3.frameSize);
                    th = null;
                    extractorInput.peekFully(parsableByteArray3.data, 0, mpegAudioUtil$Header3.frameSize);
                    int i8 = mpegAudioUtil$Header3.version & 1;
                    int i9 = mpegAudioUtil$Header3.channels;
                    int i10 = 21;
                    j = 1000000;
                    if (i8 != 0) {
                        if (i9 != 1) {
                            i2 = 36;
                        }
                        long j7 = 0;
                        j2 = -9223372036854775807L;
                        if (parsableByteArray3.limit < i2 + 4) {
                            parsableByteArray3.setPosition(i2);
                            int i11 = parsableByteArray3.readInt();
                            if (i11 != 1483304551 && i11 != 1231971951) {
                                if (parsableByteArray3.limit >= 40) {
                                    parsableByteArray3.setPosition(36);
                                    i11 = parsableByteArray3.readInt() == 1447187017 ? 1447187017 : 0;
                                }
                            }
                            GaplessInfoHolder gaplessInfoHolder2 = this.gaplessInfoHolder;
                            if (i11 == 1231971951) {
                                mpegAudioUtil$Header2 = mpegAudioUtil$Header3;
                                i3 = 0;
                                int i12 = parsableByteArray3.readInt();
                                int unsignedIntToInt = (i12 & 1) != 0 ? parsableByteArray3.readUnsignedIntToInt() : -1;
                                long unsignedInt = (i12 & 2) != 0 ? parsableByteArray3.readUnsignedInt() : -1L;
                                if ((i12 & 4) == 4) {
                                    long[] jArr2 = new long[100];
                                    int i13 = 0;
                                    for (int i14 = 100; i13 < i14; i14 = 100) {
                                        jArr2[i13] = parsableByteArray3.readUnsignedByte();
                                        i13++;
                                    }
                                    jArr = jArr2;
                                } else {
                                    jArr = null;
                                }
                                if ((i12 & 8) != 0) {
                                    parsableByteArray3.skipBytes(4);
                                }
                                if (parsableByteArray3.bytesLeft() >= 24) {
                                    parsableByteArray3.skipBytes(11);
                                    float fIntBitsToFloat = Float.intBitsToFloat(parsableByteArray3.readInt());
                                    int unsignedShort = parsableByteArray3.readUnsignedShort();
                                    int unsignedShort2 = parsableByteArray3.readUnsignedShort();
                                    Mp3InfoReplayGain.GainField gainField = Mp3InfoReplayGain.GainField.parse(unsignedShort);
                                    Mp3InfoReplayGain.GainField gainField2 = Mp3InfoReplayGain.GainField.parse(unsignedShort2);
                                    mp3InfoReplayGain = (fIntBitsToFloat <= CropImageView.DEFAULT_ASPECT_RATIO && gainField == null && gainField2 == null) ? null : new Mp3InfoReplayGain(fIntBitsToFloat, gainField, gainField2);
                                    parsableByteArray3.skipBytes(2);
                                    int unsignedInt24 = parsableByteArray3.readUnsignedInt24();
                                    i5 = (16773120 & unsignedInt24) >> 12;
                                    i4 = unsignedInt24 & 4095;
                                } else {
                                    mp3InfoReplayGain = null;
                                    i4 = -1;
                                    i5 = -1;
                                }
                                long j8 = unsignedIntToInt;
                                int i15 = mpegAudioUtil$Header2.frameSize;
                                int i16 = mpegAudioUtil$Header2.sampleRate;
                                int i17 = mpegAudioUtil$Header2.bitrate;
                                int i18 = mpegAudioUtil$Header2.samplesPerFrame;
                                Mp3InfoReplayGain mp3InfoReplayGain2 = mp3InfoReplayGain;
                                if ((gaplessInfoHolder2.encoderDelay == -1 || gaplessInfoHolder2.encoderPadding == -1) && i5 != -1 && i4 != -1) {
                                    gaplessInfoHolder2.encoderDelay = i5;
                                    gaplessInfoHolder2.encoderPadding = i4;
                                }
                                this.xingMetadata = mp3InfoReplayGain2 != null ? new Metadata(mp3InfoReplayGain2) : null;
                                long position = extractorInput.getPosition();
                                extractorInput.skipFully(mpegAudioUtil$Header2.frameSize);
                                if (i11 == 1483304551) {
                                    long length = extractorInput.getLength();
                                    long jSampleCountToDurationUs2 = (j8 == -1 || j8 == 0) ? -9223372036854775807L : Util.sampleCountToDurationUs(i16, (j8 * i18) - 1);
                                    if (jSampleCountToDurationUs2 == -9223372036854775807L) {
                                        constantBitrateSeeker = null;
                                    } else {
                                        if (unsignedInt != -1 && length != -1 && position + unsignedInt != length) {
                                            long j9 = length - position;
                                            StringBuilder sbM = Fragment$5$$ExternalSyntheticOutline0.m(j9, "Data size mismatch between stream (", ") and Xing frame (");
                                            sbM.append(unsignedInt);
                                            sbM.append("), using smaller value.");
                                            Log.i("XingSeeker", sbM.toString());
                                            unsignedInt = Math.min(unsignedInt, j9);
                                        }
                                        constantBitrateSeeker = new XingSeeker(position, i15, jSampleCountToDurationUs2, i17, unsignedInt, jArr);
                                    }
                                    metadata = this.id3Metadata;
                                    long position2 = extractorInput.getPosition();
                                    if (metadata != null) {
                                        mlltSeeker = null;
                                        if (this.disableSeeking) {
                                            if (mlltSeeker != null) {
                                                constantBitrateSeeker = mlltSeeker;
                                            } else if (constantBitrateSeeker == null) {
                                                constantBitrateSeeker = null;
                                            }
                                            if (constantBitrateSeeker == null) {
                                                int i19 = i3;
                                                extractorInput.peekFully(parsableByteArray2.data, i19, 4);
                                                parsableByteArray2.setPosition(i19);
                                                mpegAudioUtil$Header2.setForHeaderData(parsableByteArray2.readInt());
                                                parsableByteArray = parsableByteArray2;
                                                gaplessInfoHolder = gaplessInfoHolder2;
                                                j2 = -9223372036854775807L;
                                                mpegAudioUtil$Header = mpegAudioUtil$Header2;
                                                z = true;
                                                i7 = 0;
                                                constantBitrateSeeker = new ConstantBitrateSeeker(extractorInput.getLength(), extractorInput.getPosition(), mpegAudioUtil$Header2.bitrate, mpegAudioUtil$Header2.frameSize, false, true);
                                            } else {
                                                j2 = -9223372036854775807L;
                                                parsableByteArray = parsableByteArray2;
                                                gaplessInfoHolder = gaplessInfoHolder2;
                                                mpegAudioUtil$Header = mpegAudioUtil$Header2;
                                                z = true;
                                                i7 = 0;
                                            }
                                            constantBitrateSeeker.isSeekable();
                                            constantBitrateSeeker.isSeekable();
                                            this.realTrackOutput.durationUs(constantBitrateSeeker.getDurationUs());
                                            unseekableSeeker = constantBitrateSeeker;
                                            z2 = z;
                                        } else {
                                            unseekableSeeker = new Seeker.UnseekableSeeker(-9223372036854775807L);
                                            parsableByteArray = parsableByteArray2;
                                            gaplessInfoHolder = gaplessInfoHolder2;
                                            mpegAudioUtil$Header = mpegAudioUtil$Header2;
                                            z2 = true;
                                            i7 = 0;
                                        }
                                        this.seeker = unseekableSeeker;
                                        this.extractorOutput.seekMap(unseekableSeeker);
                                        metadataCopyWithAppendedEntriesFrom = this.id3Metadata;
                                        Metadata metadata2 = this.xingMetadata;
                                        if (metadataCopyWithAppendedEntriesFrom != null) {
                                            if (metadata2 != null) {
                                                metadataCopyWithAppendedEntriesFrom = metadataCopyWithAppendedEntriesFrom.copyWithAppendedEntriesFrom(metadata2);
                                            }
                                            metadata2 = metadataCopyWithAppendedEntriesFrom;
                                        }
                                        Format.Builder builder = new Format.Builder();
                                        builder.containerMimeType = MimeTypes.normalizeMimeType("audio/mpeg");
                                        builder.sampleMimeType = MimeTypes.normalizeMimeType(mpegAudioUtil$Header.mimeType);
                                        builder.maxInputSize = 4096;
                                        builder.channelCount = mpegAudioUtil$Header.channels;
                                        builder.sampleRate = mpegAudioUtil$Header.sampleRate;
                                        builder.encoderDelay = gaplessInfoHolder.encoderDelay;
                                        builder.encoderPadding = gaplessInfoHolder.encoderPadding;
                                        builder.metadata = metadata2;
                                        if (this.seeker.getAverageBitrate() != -2147483647) {
                                            builder.averageBitrate = this.seeker.getAverageBitrate();
                                        }
                                        this.currentTrackOutput.format(new Format(builder));
                                        this.firstSamplePosition = extractorInput.getPosition();
                                        r4 = z2;
                                    } else {
                                        Metadata.Entry[] entryArr = metadata.entries;
                                        int length2 = entryArr.length;
                                        int i20 = i3;
                                        while (true) {
                                            if (i20 >= length2) {
                                                entry = null;
                                                break;
                                            }
                                            Metadata.Entry entry3 = entryArr[i20];
                                            if (MlltFrame.class.isAssignableFrom(entry3.getClass())) {
                                                entry = (Metadata.Entry) MlltFrame.class.cast(entry3);
                                                if (!Predicates$ObjectPredicate.ALWAYS_TRUE.apply(entry)) {
                                                    entry = null;
                                                }
                                                if (entry != null) {
                                                    break;
                                                }
                                                i20++;
                                            }
                                        }
                                        MlltFrame mlltFrame = (MlltFrame) entry;
                                        if (mlltFrame != null) {
                                            int[] iArr = mlltFrame.bytesDeviations;
                                            Metadata.Entry[] entryArr2 = metadata.entries;
                                            int length3 = entryArr2.length;
                                            int i21 = 0;
                                            while (true) {
                                                if (i21 >= length3) {
                                                    entry2 = null;
                                                    break;
                                                }
                                                Metadata.Entry entry4 = entryArr2[i21];
                                                if (TextInformationFrame.class.isAssignableFrom(entry4.getClass())) {
                                                    entry2 = (Metadata.Entry) TextInformationFrame.class.cast(entry4);
                                                    if (!((TextInformationFrame) entry2).id.equals("TLEN")) {
                                                        entry2 = null;
                                                    }
                                                    if (entry2 != null) {
                                                        break;
                                                    }
                                                    i21++;
                                                }
                                            }
                                            TextInformationFrame textInformationFrame = (TextInformationFrame) entry2;
                                            if (textInformationFrame == null) {
                                                jMsToUs = -9223372036854775807L;
                                                c = 0;
                                            } else {
                                                c = 0;
                                                jMsToUs = Util.msToUs(Long.parseLong((String) textInformationFrame.values.get(0)));
                                            }
                                            int length4 = iArr.length;
                                            int i22 = length4 + 1;
                                            long[] jArr3 = new long[i22];
                                            long[] jArr4 = new long[i22];
                                            jArr3[c] = position2;
                                            jArr4[c] = 0;
                                            int i23 = 1;
                                            while (i23 <= length4) {
                                                int i24 = i23 - 1;
                                                long j10 = position2 + mlltFrame.bytesBetweenReference + iArr[i24];
                                                j7 += mlltFrame.millisecondsBetweenReference + mlltFrame.millisecondsDeviations[i24];
                                                jArr3[i23] = j10;
                                                jArr4[i23] = j7;
                                                i23++;
                                                length4 = length4;
                                                position2 = j10;
                                            }
                                            mlltSeeker = new MlltSeeker(jMsToUs, jArr3, jArr4);
                                        }
                                        if (this.disableSeeking) {
                                        }
                                        this.seeker = unseekableSeeker;
                                        this.extractorOutput.seekMap(unseekableSeeker);
                                        metadataCopyWithAppendedEntriesFrom = this.id3Metadata;
                                        Metadata metadata22 = this.xingMetadata;
                                        if (metadataCopyWithAppendedEntriesFrom != null) {
                                        }
                                        Format.Builder builder2 = new Format.Builder();
                                        builder2.containerMimeType = MimeTypes.normalizeMimeType("audio/mpeg");
                                        builder2.sampleMimeType = MimeTypes.normalizeMimeType(mpegAudioUtil$Header.mimeType);
                                        builder2.maxInputSize = 4096;
                                        builder2.channelCount = mpegAudioUtil$Header.channels;
                                        builder2.sampleRate = mpegAudioUtil$Header.sampleRate;
                                        builder2.encoderDelay = gaplessInfoHolder.encoderDelay;
                                        builder2.encoderPadding = gaplessInfoHolder.encoderPadding;
                                        builder2.metadata = metadata22;
                                        if (this.seeker.getAverageBitrate() != -2147483647) {
                                        }
                                        this.currentTrackOutput.format(new Format(builder2));
                                        this.firstSamplePosition = extractorInput.getPosition();
                                        r4 = z2;
                                    }
                                } else {
                                    long length5 = extractorInput.getLength();
                                    if (j8 == -1 || j8 == 0) {
                                        j3 = length5;
                                        jSampleCountToDurationUs = -9223372036854775807L;
                                    } else {
                                        j3 = length5;
                                        jSampleCountToDurationUs = Util.sampleCountToDurationUs(i16, (i18 * j8) - 1);
                                    }
                                    if (jSampleCountToDurationUs != -9223372036854775807L) {
                                        if (unsignedInt != -1) {
                                            long j11 = position + unsignedInt;
                                            j4 = unsignedInt - i15;
                                            j5 = j11;
                                        } else {
                                            if (j3 != -1) {
                                                j4 = (j3 - position) - i15;
                                                j5 = j3;
                                            }
                                            constantBitrateSeeker = null;
                                            metadata = this.id3Metadata;
                                            long position22 = extractorInput.getPosition();
                                            if (metadata != null) {
                                            }
                                        }
                                        long j12 = j4;
                                        RoundingMode roundingMode = RoundingMode.HALF_UP;
                                        constantBitrateSeeker = new ConstantBitrateSeeker(j5, position + i15, StringsKt__IndentKt.checkedCast(Util.scaleLargeValue(j12, 8000000L, jSampleCountToDurationUs, roundingMode)), StringsKt__IndentKt.checkedCast(MathKt.divide(j12, j8, roundingMode)), false, true);
                                        metadata = this.id3Metadata;
                                        long position222 = extractorInput.getPosition();
                                        if (metadata != null) {
                                        }
                                    }
                                }
                            } else {
                                if (i11 == 1447187017) {
                                    long length6 = extractorInput.getLength();
                                    long position3 = extractorInput.getPosition();
                                    parsableByteArray3.skipBytes(6);
                                    i3 = 0;
                                    long j13 = position3 + mpegAudioUtil$Header3.frameSize;
                                    long j14 = j13 + parsableByteArray3.readInt();
                                    int i25 = parsableByteArray3.readInt();
                                    if (i25 <= 0) {
                                        constantBitrateSeeker = null;
                                        mpegAudioUtil$Header2 = mpegAudioUtil$Header3;
                                    } else {
                                        long jSampleCountToDurationUs3 = Util.sampleCountToDurationUs(mpegAudioUtil$Header3.sampleRate, (i25 * mpegAudioUtil$Header3.samplesPerFrame) - 1);
                                        int unsignedShort3 = parsableByteArray3.readUnsignedShort();
                                        int unsignedShort4 = parsableByteArray3.readUnsignedShort();
                                        int unsignedShort5 = parsableByteArray3.readUnsignedShort();
                                        parsableByteArray3.skipBytes(2);
                                        long[] jArr5 = new long[unsignedShort3];
                                        long[] jArr6 = new long[unsignedShort3];
                                        MpegAudioUtil$Header mpegAudioUtil$Header4 = mpegAudioUtil$Header3;
                                        long j15 = position3 + mpegAudioUtil$Header3.frameSize;
                                        int i26 = 0;
                                        while (true) {
                                            if (i26 < unsignedShort3) {
                                                long[] jArr7 = jArr6;
                                                MpegAudioUtil$Header mpegAudioUtil$Header5 = mpegAudioUtil$Header4;
                                                int i27 = i26;
                                                long[] jArr8 = jArr5;
                                                jArr8[i27] = (i26 * jSampleCountToDurationUs3) / unsignedShort3;
                                                jArr7[i27] = j15;
                                                if (unsignedShort5 == 1) {
                                                    unsignedByte = parsableByteArray3.readUnsignedByte();
                                                } else if (unsignedShort5 == 2) {
                                                    unsignedByte = parsableByteArray3.readUnsignedShort();
                                                } else if (unsignedShort5 == 3) {
                                                    unsignedByte = parsableByteArray3.readUnsignedInt24();
                                                } else {
                                                    if (unsignedShort5 != 4) {
                                                        constantBitrateSeeker = null;
                                                        mpegAudioUtil$Header2 = mpegAudioUtil$Header5;
                                                        break;
                                                    }
                                                    unsignedByte = parsableByteArray3.readUnsignedIntToInt();
                                                }
                                                j15 += unsignedByte * unsignedShort4;
                                                i26 = i27 + 1;
                                                jArr6 = jArr7;
                                                mpegAudioUtil$Header4 = mpegAudioUtil$Header5;
                                                jArr5 = jArr8;
                                            } else {
                                                long[] jArr9 = jArr5;
                                                long[] jArr10 = jArr6;
                                                MpegAudioUtil$Header mpegAudioUtil$Header6 = mpegAudioUtil$Header4;
                                                if (length6 == -1 || length6 == j14) {
                                                    j6 = j14;
                                                } else {
                                                    StringBuilder sbM2 = Fragment$5$$ExternalSyntheticOutline0.m(length6, "VBRI data size mismatch: ", ", ");
                                                    j6 = j14;
                                                    sbM2.append(j6);
                                                    Log.w("VbriSeeker", sbM2.toString());
                                                }
                                                if (j6 != j15) {
                                                    StringBuilder sbM3 = Fragment$5$$ExternalSyntheticOutline0.m(j6, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                                    sbM3.append(j15);
                                                    sbM3.append("\nSeeking will be inaccurate.");
                                                    Log.w("VbriSeeker", sbM3.toString());
                                                    jMax = Math.max(j6, j15);
                                                } else {
                                                    jMax = j6;
                                                }
                                                mpegAudioUtil$Header2 = mpegAudioUtil$Header6;
                                                constantBitrateSeeker = new VbriSeeker(jArr9, jArr10, jSampleCountToDurationUs3, j13, jMax, mpegAudioUtil$Header2.bitrate);
                                            }
                                        }
                                    }
                                    extractorInput.skipFully(mpegAudioUtil$Header2.frameSize);
                                } else if (i11 != 1483304551) {
                                    extractorInput.resetPeekPosition();
                                    constantBitrateSeeker = null;
                                    mpegAudioUtil$Header2 = mpegAudioUtil$Header3;
                                    i3 = 0;
                                }
                                metadata = this.id3Metadata;
                                long position2222 = extractorInput.getPosition();
                                if (metadata != null) {
                                }
                            }
                        }
                    } else if (i9 == 1) {
                        i10 = 13;
                    }
                    i2 = i10;
                    long j72 = 0;
                    j2 = -9223372036854775807L;
                    if (parsableByteArray3.limit < i2 + 4) {
                    }
                } else {
                    mpegAudioUtil$Header = mpegAudioUtil$Header3;
                    parsableByteArray = parsableByteArray2;
                    boolean z3 = true;
                    th = null;
                    j = 1000000;
                    j2 = -9223372036854775807L;
                    r4 = z3;
                    if (this.firstSamplePosition != 0) {
                        long position4 = extractorInput.getPosition();
                        long j16 = this.firstSamplePosition;
                        r4 = z3;
                        if (position4 < j16) {
                            extractorInput.skipFully((int) (j16 - position4));
                            r4 = z3;
                        }
                    }
                }
                if (this.sampleBytesRemaining != 0) {
                    extractorInput.resetPeekPosition();
                    if (!peekEndOfStreamOrHeader(extractorInput)) {
                        parsableByteArray.setPosition(i7);
                        int i28 = parsableByteArray.readInt();
                        if (((-128000) & i28) != (this.synchronizedHeaderData & (-128000)) || AacUtil.getFrameSize(i28) == -1) {
                            extractorInput.skipFully(r4);
                            this.synchronizedHeaderData = i7;
                            i = -1;
                        } else {
                            mpegAudioUtil$Header.setForHeaderData(i28);
                            if (this.basisTimeUs == j2) {
                                this.basisTimeUs = this.seeker.getTimeUs(extractorInput.getPosition());
                            }
                            this.sampleBytesRemaining = mpegAudioUtil$Header.frameSize;
                            this.endPositionOfLastSampleRead = extractorInput.getPosition() + mpegAudioUtil$Header.frameSize;
                            if (this.seeker instanceof IndexSeeker) {
                                long j17 = ((this.samplesRead + mpegAudioUtil$Header.samplesPerFrame) * j) / mpegAudioUtil$Header.sampleRate;
                                throw th;
                            }
                            iSampleData = this.currentTrackOutput.sampleData(extractorInput, this.sampleBytesRemaining, (boolean) r4);
                            if (iSampleData != -1) {
                                int i29 = this.sampleBytesRemaining - iSampleData;
                                this.sampleBytesRemaining = i29;
                                if (i29 <= 0) {
                                    this.currentTrackOutput.sampleMetadata(this.basisTimeUs + ((this.samplesRead * j) / mpegAudioUtil$Header.sampleRate), 1, mpegAudioUtil$Header.frameSize, 0, null);
                                    this.samplesRead += mpegAudioUtil$Header.samplesPerFrame;
                                    this.sampleBytesRemaining = i7;
                                }
                                i = -1;
                            }
                        }
                    }
                    i = -1;
                    i7 = -1;
                } else {
                    iSampleData = this.currentTrackOutput.sampleData(extractorInput, this.sampleBytesRemaining, (boolean) r4);
                    if (iSampleData != -1) {
                    }
                    i = -1;
                    i7 = -1;
                }
            } catch (EOFException unused) {
                mpegAudioUtil$Header = mpegAudioUtil$Header3;
                th = null;
                i = -1;
                i7 = -1;
                j = 1000000;
            }
        } else {
            seeker = this.seeker;
            ParsableByteArray parsableByteArray22 = this.scratch;
            if (seeker != null) {
            }
            if (this.sampleBytesRemaining != 0) {
            }
        }
        if (i7 == i) {
            Seeker seeker2 = this.seeker;
            if (seeker2 instanceof IndexSeeker) {
                if (seeker2.getDurationUs() != ((this.samplesRead * j) / mpegAudioUtil$Header.sampleRate) + this.basisTimeUs) {
                    ((IndexSeeker) this.seeker).getClass();
                    throw th;
                }
            }
        }
        return i7;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        this.synchronizedHeaderData = 0;
        this.basisTimeUs = -9223372036854775807L;
        this.samplesRead = 0L;
        this.sampleBytesRemaining = 0;
        this.endPositionOfLastSampleRead = -1L;
        this.seekTimeUs = j2;
        if (this.seeker instanceof IndexSeeker) {
            throw null;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        return synchronize(extractorInput, true);
    }

    public final boolean synchronize(ExtractorInput extractorInput, boolean z) throws EOFException {
        int peekPosition;
        int i;
        int frameSize;
        extractorInput.resetPeekPosition();
        if (extractorInput.getPosition() == 0) {
            Metadata metadataPeekId3Data = this.id3Peeker.peekId3Data(extractorInput, null, 131072);
            this.id3Metadata = metadataPeekId3Data;
            if (metadataPeekId3Data != null) {
                this.gaplessInfoHolder.setFromMetadata(metadataPeekId3Data);
            }
            peekPosition = (int) extractorInput.getPeekPosition();
            if (!z) {
                extractorInput.skipFully(peekPosition);
            }
            i = 0;
        } else {
            peekPosition = 0;
            i = 0;
        }
        int i2 = i;
        int i3 = i2;
        while (true) {
            if (!peekEndOfStreamOrHeader(extractorInput)) {
                ParsableByteArray parsableByteArray = this.scratch;
                parsableByteArray.setPosition(0);
                int i4 = parsableByteArray.readInt();
                if ((i == 0 || ((-128000) & i4) == (i & (-128000))) && (frameSize = AacUtil.getFrameSize(i4)) != -1) {
                    i2++;
                    if (i2 != 1) {
                        if (i2 == 4) {
                            break;
                        }
                    } else {
                        this.synchronizedHeader.setForHeaderData(i4);
                        i = i4;
                    }
                    extractorInput.advancePeekPosition(frameSize - 4);
                } else {
                    int i5 = i3 + 1;
                    if (i3 == 131072) {
                        if (z) {
                            return false;
                        }
                        maybeUpdateCbrDurationToLastSample();
                        throw new EOFException();
                    }
                    if (z) {
                        extractorInput.resetPeekPosition();
                        extractorInput.advancePeekPosition(peekPosition + i5);
                    } else {
                        extractorInput.skipFully(1);
                    }
                    i2 = 0;
                    i3 = i5;
                    i = 0;
                }
            } else if (i2 <= 0) {
                maybeUpdateCbrDurationToLastSample();
                throw new EOFException();
            }
        }
        if (z) {
            extractorInput.skipFully(peekPosition + i3);
        } else {
            extractorInput.resetPeekPosition();
        }
        this.synchronizedHeaderData = i;
        return true;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }
}
