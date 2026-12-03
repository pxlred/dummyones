package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.ts.TsPayloadReader;
import androidx.navigation.NavOptions;
import coil3.util.UtilsKt;
import java.util.Arrays;
import java.util.Collections;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class AdtsReader implements ElementaryStreamReader {
    public static final byte[] ID3_IDENTIFIER = {73, 68, 51};
    public final String containerMimeType;
    public int currentFrameVersion;
    public TrackOutput currentOutput;
    public long currentSampleDuration;
    public final boolean exposeId3;
    public String formatId;
    public boolean foundFirstFrame;
    public boolean hasCrc;
    public boolean hasOutputFormat;
    public TrackOutput id3Output;
    public final String language;
    public TrackOutput output;
    public final int roleFlags;
    public int sampleSize;
    public final VorbisBitArray adtsScratch = new VorbisBitArray(new byte[7], 7);
    public final ParsableByteArray id3HeaderBuffer = new ParsableByteArray(Arrays.copyOf(ID3_IDENTIFIER, 10));
    public int firstFrameVersion = -1;
    public int firstFrameSampleRateIndex = -1;
    public long sampleDurationUs = -9223372036854775807L;
    public long timeUs = -9223372036854775807L;
    public byte state = 0;
    public int bytesRead = 0;
    public short matchState = 256;

    public AdtsReader(int i, String str, String str2, boolean z) {
        this.exposeId3 = z;
        this.language = str;
        this.roleFlags = i;
        this.containerMimeType = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0205  */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void consume(ParsableByteArray parsableByteArray) {
        int i;
        byte b;
        byte b2;
        char c;
        ?? r4;
        byte b3;
        char c2;
        int i2;
        char c3;
        int i3;
        int i4;
        int i5;
        this.output.getClass();
        String str = Util.DEVICE_DEBUG_INFO;
        while (parsableByteArray.bytesLeft() > 0) {
            byte b4 = this.state;
            char c4 = 65535;
            ParsableByteArray parsableByteArray2 = this.id3HeaderBuffer;
            byte b5 = 3;
            VorbisBitArray vorbisBitArray = this.adtsScratch;
            int i6 = 0;
            int i7 = 4;
            int i8 = 1;
            if (b4 == 0) {
                byte[] bArr = parsableByteArray.data;
                int i9 = parsableByteArray.position;
                int i10 = parsableByteArray.limit;
                while (true) {
                    if (i9 >= i10) {
                        parsableByteArray.setPosition(i9);
                        break;
                    }
                    i = i9 + 1;
                    b = b5;
                    b2 = bArr[i9];
                    int i11 = b2 & 255;
                    if (this.matchState != 512 || (((65280 | ((((byte) i11) & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) != 65520) {
                        c = c4;
                        r4 = i8;
                    } else {
                        if (this.foundFirstFrame) {
                            break;
                        }
                        int i12 = i9 - 1;
                        parsableByteArray.setPosition(i9);
                        byte[] bArr2 = vorbisBitArray.data;
                        if (parsableByteArray.bytesLeft() < i8) {
                            c = 65535;
                            r4 = true;
                        } else {
                            parsableByteArray.readBytes(bArr2, i6, i8);
                            vorbisBitArray.setPosition(i7);
                            int bits = vorbisBitArray.readBits(i8);
                            int i13 = this.firstFrameVersion;
                            if (i13 == -1 || bits == i13) {
                                if (this.firstFrameSampleRateIndex != -1) {
                                    byte[] bArr3 = vorbisBitArray.data;
                                    if (parsableByteArray.bytesLeft() < i8) {
                                        break;
                                    }
                                    parsableByteArray.readBytes(bArr3, i6, i8);
                                    vorbisBitArray.setPosition(2);
                                    i3 = 4;
                                    if (vorbisBitArray.readBits(4) == this.firstFrameSampleRateIndex) {
                                        parsableByteArray.setPosition(i);
                                    }
                                    c = 65535;
                                } else {
                                    i3 = 4;
                                }
                                byte[] bArr4 = vorbisBitArray.data;
                                if (parsableByteArray.bytesLeft() >= i3) {
                                    parsableByteArray.readBytes(bArr4, i6, i3);
                                    vorbisBitArray.setPosition(14);
                                    int bits2 = vorbisBitArray.readBits(13);
                                    if (bits2 >= 7) {
                                        byte[] bArr5 = parsableByteArray.data;
                                        int i14 = parsableByteArray.limit;
                                        int i15 = i12 + bits2;
                                        if (i15 < i14) {
                                            byte b6 = bArr5[i15];
                                            c = 65535;
                                            if (b6 != -1) {
                                                if (b6 == 73 && ((i4 = i15 + 1) == i14 || (bArr5[i4] == 68 && ((i5 = i15 + 2) == i14 || bArr5[i5] == 51)))) {
                                                    break;
                                                }
                                            } else {
                                                int i16 = i15 + 1;
                                                if (i16 != i14) {
                                                    byte b7 = bArr5[i16];
                                                    if ((((65280 | ((b7 & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) == 65520 && ((b7 & 8) >> 3) == bits) {
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                c = 65535;
                            }
                            r4 = true;
                        }
                    }
                    short s = this.matchState;
                    int i17 = i11 | s;
                    if (i17 == 329) {
                        b3 = 3;
                        c2 = 256;
                        i2 = 0;
                        c3 = 2;
                        this.matchState = (short) 768;
                    } else if (i17 == 511) {
                        b3 = 3;
                        c2 = 256;
                        i2 = 0;
                        c3 = 2;
                        this.matchState = (short) 512;
                    } else if (i17 == 836) {
                        b3 = 3;
                        c2 = 256;
                        i2 = 0;
                        c3 = 2;
                        this.matchState = (short) 1024;
                    } else {
                        if (i17 == 1075) {
                            this.state = (byte) 2;
                            this.bytesRead = 3;
                            this.sampleSize = 0;
                            parsableByteArray2.setPosition(0);
                            parsableByteArray.setPosition(i);
                            break;
                        }
                        c2 = 256;
                        if (s != 256) {
                            this.matchState = (short) 256;
                            b3 = 3;
                            i2 = 0;
                            c3 = 2;
                            i8 = r4;
                            c4 = c;
                            i7 = 4;
                            i6 = i2;
                            b5 = b3;
                        } else {
                            b3 = 3;
                            i2 = 0;
                            c3 = 2;
                        }
                    }
                    i9 = i;
                    i8 = r4;
                    c4 = c;
                    i7 = 4;
                    i6 = i2;
                    b5 = b3;
                }
                this.currentFrameVersion = (b2 & 8) >> 3;
                this.hasCrc = (b2 & 1) == 0;
                if (this.foundFirstFrame) {
                    this.state = b;
                    this.bytesRead = 0;
                } else {
                    this.state = (byte) 1;
                    this.bytesRead = 0;
                }
                parsableByteArray.setPosition(i);
            } else if (b4 != 1) {
                if (b4 == 2) {
                    byte[] bArr6 = parsableByteArray2.data;
                    int iMin = Math.min(parsableByteArray.bytesLeft(), 10 - this.bytesRead);
                    parsableByteArray.readBytes(bArr6, this.bytesRead, iMin);
                    int i18 = this.bytesRead + iMin;
                    this.bytesRead = i18;
                    if (i18 == 10) {
                        this.id3Output.sampleData(10, parsableByteArray2);
                        parsableByteArray2.setPosition(6);
                        TrackOutput trackOutput = this.id3Output;
                        int synchSafeInt = parsableByteArray2.readSynchSafeInt() + 10;
                        this.state = (byte) 4;
                        this.bytesRead = 10;
                        this.currentOutput = trackOutput;
                        this.currentSampleDuration = 0L;
                        this.sampleSize = synchSafeInt;
                    }
                } else if (b4 == 3) {
                    int i19 = this.hasCrc ? 7 : 5;
                    byte[] bArr7 = vorbisBitArray.data;
                    int iMin2 = Math.min(parsableByteArray.bytesLeft(), i19 - this.bytesRead);
                    parsableByteArray.readBytes(bArr7, this.bytesRead, iMin2);
                    int i20 = this.bytesRead + iMin2;
                    this.bytesRead = i20;
                    if (i20 == i19) {
                        vorbisBitArray.setPosition(0);
                        if (this.hasOutputFormat) {
                            vorbisBitArray.skipBits(10);
                        } else {
                            int bits3 = vorbisBitArray.readBits(2) + 1;
                            if (bits3 != 2) {
                                Log.w("AdtsReader", "Detected audio object type: " + bits3 + ", but assuming AAC LC.");
                                bits3 = 2;
                            }
                            vorbisBitArray.skipBits(5);
                            int bits4 = vorbisBitArray.readBits(3);
                            int i21 = this.firstFrameSampleRateIndex;
                            byte[] bArr8 = {(byte) (((bits3 << 3) & 248) | ((i21 >> 1) & 7)), (byte) (((bits4 << 3) & 120) | ((i21 << 7) & 128))};
                            NavOptions.Builder audioSpecificConfig = AacUtil.parseAudioSpecificConfig(new VorbisBitArray(bArr8, 2), false);
                            Format.Builder builder = new Format.Builder();
                            builder.id = this.formatId;
                            builder.containerMimeType = MimeTypes.normalizeMimeType(this.containerMimeType);
                            builder.sampleMimeType = MimeTypes.normalizeMimeType("audio/mp4a-latm");
                            builder.codecs = audioSpecificConfig.popUpToRoute;
                            builder.channelCount = audioSpecificConfig.exitAnim;
                            builder.sampleRate = audioSpecificConfig.enterAnim;
                            builder.initializationData = Collections.singletonList(bArr8);
                            builder.language = this.language;
                            builder.roleFlags = this.roleFlags;
                            Format format = new Format(builder);
                            this.sampleDurationUs = 1024000000 / format.sampleRate;
                            this.output.format(format);
                            this.hasOutputFormat = true;
                        }
                        vorbisBitArray.skipBits(4);
                        int bits5 = vorbisBitArray.readBits(13);
                        int i22 = bits5 - 7;
                        if (this.hasCrc) {
                            i22 = bits5 - 9;
                        }
                        TrackOutput trackOutput2 = this.output;
                        long j = this.sampleDurationUs;
                        this.state = (byte) 4;
                        this.bytesRead = 0;
                        this.currentOutput = trackOutput2;
                        this.currentSampleDuration = j;
                        this.sampleSize = i22;
                    }
                } else {
                    if (b4 != 4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m();
                        return;
                    }
                    int iMin3 = Math.min(parsableByteArray.bytesLeft(), this.sampleSize - this.bytesRead);
                    this.currentOutput.sampleData(iMin3, parsableByteArray);
                    int i23 = this.bytesRead + iMin3;
                    this.bytesRead = i23;
                    if (i23 == this.sampleSize) {
                        UtilsKt.checkState(this.timeUs != -9223372036854775807L);
                        this.currentOutput.sampleMetadata(this.timeUs, 1, this.sampleSize, 0, null);
                        this.timeUs += this.currentSampleDuration;
                        this.state = (byte) 0;
                        this.bytesRead = 0;
                        this.matchState = (short) 256;
                    }
                }
            } else if (parsableByteArray.bytesLeft() != 0) {
                vorbisBitArray.data[0] = parsableByteArray.data[parsableByteArray.position];
                vorbisBitArray.setPosition(2);
                int bits6 = vorbisBitArray.readBits(4);
                int i24 = this.firstFrameSampleRateIndex;
                if (i24 == -1 || bits6 == i24) {
                    if (!this.foundFirstFrame) {
                        this.foundFirstFrame = true;
                        this.firstFrameVersion = this.currentFrameVersion;
                        this.firstFrameSampleRateIndex = bits6;
                    }
                    this.state = (byte) 3;
                    this.bytesRead = 0;
                } else {
                    this.foundFirstFrame = false;
                    this.state = (byte) 0;
                    this.bytesRead = 0;
                    this.matchState = (short) 256;
                }
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.generateNewId();
        trackIdGenerator.maybeThrowUninitializedError();
        this.formatId = trackIdGenerator.formatId;
        trackIdGenerator.maybeThrowUninitializedError();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.trackId, 1);
        this.output = trackOutputTrack;
        this.currentOutput = trackOutputTrack;
        if (!this.exposeId3) {
            this.id3Output = new DiscardingTrackOutput();
            return;
        }
        trackIdGenerator.generateNewId();
        trackIdGenerator.maybeThrowUninitializedError();
        TrackOutput trackOutputTrack2 = extractorOutput.track(trackIdGenerator.trackId, 5);
        this.id3Output = trackOutputTrack2;
        Format.Builder builder = new Format.Builder();
        trackIdGenerator.maybeThrowUninitializedError();
        builder.id = trackIdGenerator.formatId;
        builder.containerMimeType = MimeTypes.normalizeMimeType(this.containerMimeType);
        builder.sampleMimeType = MimeTypes.normalizeMimeType("application/id3");
        Format$$ExternalSyntheticOutline0.m(builder, trackOutputTrack2);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetStarted(int i, long j) {
        this.timeUs = j;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void seek() {
        this.timeUs = -9223372036854775807L;
        this.foundFirstFrame = false;
        this.state = (byte) 0;
        this.bytesRead = 0;
        this.matchState = (short) 256;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetFinished(boolean z) {
    }
}
