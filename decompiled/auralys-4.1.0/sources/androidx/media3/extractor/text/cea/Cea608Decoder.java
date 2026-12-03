package androidx.media3.extractor.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.text.SimpleSubtitleDecoder$1;
import androidx.media3.extractor.text.cea.CeaDecoder;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.websocket.ControlFramesKt;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.Dispatcher$promoteAndExecute$Effects;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class Cea608Decoder extends CeaDecoder {
    public byte captionMode;
    public byte captionRowCount;
    public List cues;
    public boolean isCaptionValid;
    public boolean isInCaptionService;
    public long lastCueUpdateUs;
    public List lastCues;
    public final int packetLength;
    public byte repeatableControlCc1;
    public byte repeatableControlCc2;
    public boolean repeatableControlSet;
    public final boolean selectedChannel;
    public final boolean selectedField;
    public static final int[] ROW_INDICES = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] COLUMN_INDICES = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] STYLE_COLORS = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] BASIC_CHARACTER_SET = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    public static final int[] SPECIAL_CHARACTER_SET = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    public static final int[] SPECIAL_ES_FR_CHARACTER_SET = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    public static final int[] SPECIAL_PT_DE_CHARACTER_SET = {195, 227, 205, 204, 236, 210, 242, 213, 245, ControlFramesKt.MAX_CLOSE_REASON_MESSAGE_SIZE, ControlFramesKt.MAX_CONTROL_FRAME_PAYLOAD_SIZE, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] ODD_PARITY_BYTE_TABLE = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    public final ParsableByteArray ccData = new ParsableByteArray();
    public final ArrayList cueBuilders = new ArrayList();
    public CueBuilder currentCueBuilder = new CueBuilder(0, 4);
    public int currentChannel = 0;
    public final long validDataChannelTimeoutUs = 16000000;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class CueBuilder {
        public byte captionMode;
        public byte captionRowCount;
        public final StringBuilder captionStringBuilder;
        public final ArrayList cueStyles;
        public int indent;
        public final ArrayList rolledUpCaptions;
        public int row;
        public int tabOffset;

        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
        public final class CueStyle {
            public int start;
            public final int style;
            public final boolean underline;

            public CueStyle(int i, boolean z, int i2) {
                this.style = i;
                this.underline = z;
                this.start = i2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CueBuilder(int i, int i2) {
            ArrayList arrayList = new ArrayList();
            this.cueStyles = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.rolledUpCaptions = arrayList2;
            StringBuilder sb = new StringBuilder();
            this.captionStringBuilder = sb;
            this.captionMode = i;
            arrayList.clear();
            arrayList2.clear();
            sb.setLength(0);
            this.row = 15;
            this.indent = 0;
            this.tabOffset = 0;
            this.captionRowCount = i2;
        }

        public final void append(char c) {
            StringBuilder sb = this.captionStringBuilder;
            if (sb.length() < 32) {
                sb.append(c);
            }
        }

        public final void backspace() {
            StringBuilder sb = this.captionStringBuilder;
            int length = sb.length();
            if (length > 0) {
                sb.delete(length - 1, length);
                ArrayList arrayList = this.cueStyles;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    CueStyle cueStyle = (CueStyle) arrayList.get(size);
                    int i = cueStyle.start;
                    if (i != length) {
                        return;
                    }
                    cueStyle.start = i - 1;
                }
            }
        }

        public final Cue build(int i) {
            float f;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.rolledUpCaptions;
                if (i2 >= arrayList.size()) {
                    break;
                }
                spannableStringBuilder.append((CharSequence) arrayList.get(i2));
                spannableStringBuilder.append('\n');
                i2++;
            }
            spannableStringBuilder.append((CharSequence) buildCurrentLine());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i3 = this.indent + this.tabOffset;
            int length = (32 - i3) - spannableStringBuilder.length();
            int i4 = i3 - length;
            int i5 = i;
            if (i5 == Integer.MIN_VALUE) {
                i5 = (this.captionMode != 2 || (Math.abs(i4) >= 3 && length >= 0)) ? (this.captionMode != 2 || i4 <= 0) ? 0 : 2 : 1;
            }
            if (i5 != 1) {
                if (i5 == 2) {
                    i3 = 32 - length;
                }
                f = ((i3 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            int i6 = this.row;
            if (i6 > 7) {
                i6 -= 17;
            } else if (this.captionMode == 1) {
                i6 -= this.captionRowCount - 1;
            }
            return new Cue(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i6, 1, Integer.MIN_VALUE, f, i5, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, CropImageView.DEFAULT_ASPECT_RATIO, 0);
        }

        public final SpannableString buildCurrentLine() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.captionStringBuilder);
            int length = spannableStringBuilder.length();
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = 0;
            int i6 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.cueStyles;
                if (i5 >= arrayList.size()) {
                    break;
                }
                CueStyle cueStyle = (CueStyle) arrayList.get(i5);
                boolean z2 = cueStyle.underline;
                int i7 = cueStyle.style;
                if (i7 != 8) {
                    boolean z3 = i7 == 7;
                    if (i7 != 7) {
                        i4 = Cea608Decoder.STYLE_COLORS[i7];
                    }
                    z = z3;
                }
                int i8 = cueStyle.start;
                i5++;
                if (i8 != (i5 < arrayList.size() ? ((CueStyle) arrayList.get(i5)).start : length)) {
                    if (i != -1 && !z2) {
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i, i8, 33);
                        i = -1;
                    } else if (i == -1 && z2) {
                        i = i8;
                    }
                    if (i2 != -1 && !z) {
                        spannableStringBuilder.setSpan(new StyleSpan(2), i2, i8, 33);
                        i2 = -1;
                    } else if (i2 == -1 && z) {
                        i2 = i8;
                    }
                    if (i4 != i3) {
                        if (i3 != -1) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i6, i8, 33);
                        }
                        i3 = i4;
                        i6 = i8;
                    }
                }
            }
            if (i != -1 && i != length) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
            }
            if (i2 != -1 && i2 != length) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i2, length, 33);
            }
            if (i6 != length && i3 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i6, length, 33);
            }
            return new SpannableString(spannableStringBuilder);
        }

        public final boolean isEmpty() {
            return this.cueStyles.isEmpty() && this.rolledUpCaptions.isEmpty() && this.captionStringBuilder.length() == 0;
        }
    }

    public Cea608Decoder(String str, int i) {
        this.packetLength = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i == 1) {
            this.selectedChannel = false;
            this.selectedField = false;
        } else if (i == 2) {
            this.selectedChannel = true;
            this.selectedField = false;
        } else if (i == 3) {
            this.selectedChannel = false;
            this.selectedField = true;
        } else if (i != 4) {
            Log.w("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.selectedChannel = false;
            this.selectedField = false;
        } else {
            this.selectedChannel = true;
            this.selectedField = true;
        }
        setCaptionMode(0);
        resetCueBuilders();
        this.isInCaptionService = true;
        this.lastCueUpdateUs = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    public final Dispatcher$promoteAndExecute$Effects createSubtitle() {
        List list = this.cues;
        this.lastCues = list;
        list.getClass();
        return new Dispatcher$promoteAndExecute$Effects(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6 A[FALL_THROUGH] */
    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void decode(CeaDecoder.CeaInputBuffer ceaInputBuffer) {
        ByteBuffer byteBuffer = ceaInputBuffer.data;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        ParsableByteArray parsableByteArray = this.ccData;
        parsableByteArray.reset(bArrArray, iLimit);
        boolean z = false;
        while (true) {
            int iBytesLeft = parsableByteArray.bytesLeft();
            int i = this.packetLength;
            if (iBytesLeft < i) {
                if (z) {
                    byte b = this.captionMode;
                    if (b == 1 || b == 3) {
                        this.cues = getDisplayCues();
                        this.lastCueUpdateUs = this.playbackPositionUs;
                        return;
                    }
                    return;
                }
                return;
            }
            int unsignedByte = i == 2 ? -4 : parsableByteArray.readUnsignedByte();
            int unsignedByte2 = parsableByteArray.readUnsignedByte();
            int unsignedByte3 = parsableByteArray.readUnsignedByte();
            if ((unsignedByte & 2) == 0 && (unsignedByte & 1) == this.selectedField) {
                byte b2 = (byte) (unsignedByte2 & 127);
                byte b3 = (byte) (unsignedByte3 & 127);
                if (b2 != 0 || b3 != 0) {
                    boolean z2 = this.isCaptionValid;
                    if ((unsignedByte & 4) == 4) {
                        boolean[] zArr = ODD_PARITY_BYTE_TABLE;
                        boolean z3 = zArr[unsignedByte2] && zArr[unsignedByte3];
                        this.isCaptionValid = z3;
                        if (!z3 || (b2 & 240) != 16) {
                            this.repeatableControlSet = false;
                            if (!z3) {
                                if (1 <= b2 && b2 <= 15) {
                                    this.isInCaptionService = false;
                                } else if ((b2 & 246) == 20) {
                                    if (b3 != 32 && b3 != 47) {
                                        switch (b3) {
                                            default:
                                                switch (b3) {
                                                    case 42:
                                                    case 43:
                                                        this.isInCaptionService = false;
                                                        break;
                                                }
                                            case 37:
                                            case 38:
                                            case 39:
                                                break;
                                        }
                                    } else {
                                        this.isInCaptionService = true;
                                    }
                                }
                                if (this.isInCaptionService) {
                                    int i2 = b2 & 224;
                                    if (i2 == 0) {
                                        this.currentChannel = (b2 >> 3) & 1;
                                    }
                                    if (this.currentChannel == this.selectedChannel) {
                                        if (i2 == 0) {
                                            int i3 = b2 & 247;
                                            if (i3 == 17 && (b3 & 240) == 48) {
                                                this.currentCueBuilder.append((char) SPECIAL_CHARACTER_SET[b3 & 15]);
                                            } else {
                                                int i4 = b2 & 246;
                                                if (i4 == 18 && (b3 & 224) == 32) {
                                                    this.currentCueBuilder.backspace();
                                                    this.currentCueBuilder.append((char) ((b2 & 1) == 0 ? SPECIAL_ES_FR_CHARACTER_SET[b3 & 31] : SPECIAL_PT_DE_CHARACTER_SET[b3 & 31]));
                                                } else if (i3 == 17 && (b3 & 240) == 32) {
                                                    this.currentCueBuilder.append(' ');
                                                    boolean z4 = (b3 & 1) == 1;
                                                    CueBuilder cueBuilder = this.currentCueBuilder;
                                                    cueBuilder.cueStyles.add(new CueBuilder.CueStyle((b3 >> 1) & 7, z4, cueBuilder.captionStringBuilder.length()));
                                                } else if ((b2 & 240) == 16 && (b3 & 192) == 64) {
                                                    int i5 = ROW_INDICES[b2 & 7];
                                                    if ((b3 & 32) != 0) {
                                                        i5++;
                                                    }
                                                    CueBuilder cueBuilder2 = this.currentCueBuilder;
                                                    if (i5 != cueBuilder2.row) {
                                                        if (this.captionMode != 1 && !cueBuilder2.isEmpty()) {
                                                            CueBuilder cueBuilder3 = new CueBuilder(this.captionMode, this.captionRowCount);
                                                            this.currentCueBuilder = cueBuilder3;
                                                            this.cueBuilders.add(cueBuilder3);
                                                        }
                                                        cueBuilder2 = this.currentCueBuilder;
                                                        cueBuilder2.row = i5;
                                                    }
                                                    boolean z5 = (b3 & 16) == 16;
                                                    int i6 = (b3 >> 1) & 7;
                                                    cueBuilder2.cueStyles.add(new CueBuilder.CueStyle(z5 ? 8 : i6, (b3 & 1) == 1, cueBuilder2.captionStringBuilder.length()));
                                                    if (z5) {
                                                        this.currentCueBuilder.indent = COLUMN_INDICES[i6];
                                                    }
                                                } else if (i3 == 23 && b3 >= 33 && b3 <= 35) {
                                                    this.currentCueBuilder.tabOffset = b3 - 32;
                                                } else if (i4 == 20 && (b3 & 240) == 32) {
                                                    if (b3 == 32) {
                                                        setCaptionMode(2);
                                                    } else if (b3 != 41) {
                                                        switch (b3) {
                                                            case 37:
                                                                setCaptionMode(1);
                                                                this.captionRowCount = (byte) 2;
                                                                this.currentCueBuilder.captionRowCount = (byte) 2;
                                                                break;
                                                            case 38:
                                                                setCaptionMode(1);
                                                                this.captionRowCount = (byte) 3;
                                                                this.currentCueBuilder.captionRowCount = (byte) 3;
                                                                break;
                                                            case 39:
                                                                setCaptionMode(1);
                                                                this.captionRowCount = (byte) 4;
                                                                this.currentCueBuilder.captionRowCount = (byte) 4;
                                                                break;
                                                            default:
                                                                byte b4 = this.captionMode;
                                                                if (b4 != 0) {
                                                                    if (b3 == 33) {
                                                                        this.currentCueBuilder.backspace();
                                                                        break;
                                                                    } else {
                                                                        switch (b3) {
                                                                            case 44:
                                                                                this.cues = Collections.EMPTY_LIST;
                                                                                if (b4 == 1 || b4 == 3) {
                                                                                    resetCueBuilders();
                                                                                    break;
                                                                                }
                                                                            case 45:
                                                                                if (b4 == 1 && !this.currentCueBuilder.isEmpty()) {
                                                                                    CueBuilder cueBuilder4 = this.currentCueBuilder;
                                                                                    ArrayList arrayList = cueBuilder4.rolledUpCaptions;
                                                                                    arrayList.add(cueBuilder4.buildCurrentLine());
                                                                                    cueBuilder4.captionStringBuilder.setLength(0);
                                                                                    cueBuilder4.cueStyles.clear();
                                                                                    int iMin = Math.min((int) cueBuilder4.captionRowCount, cueBuilder4.row);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                resetCueBuilders();
                                                                                break;
                                                                            case 47:
                                                                                this.cues = getDisplayCues();
                                                                                resetCueBuilders();
                                                                                break;
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        setCaptionMode(3);
                                                    }
                                                }
                                            }
                                        } else {
                                            CueBuilder cueBuilder5 = this.currentCueBuilder;
                                            int[] iArr = BASIC_CHARACTER_SET;
                                            cueBuilder5.append((char) iArr[(b2 & 127) - 32]);
                                            if ((b3 & 224) != 0) {
                                                this.currentCueBuilder.append((char) iArr[(b3 & 127) - 32]);
                                            }
                                        }
                                        z = true;
                                    }
                                }
                            } else if (z2) {
                                resetCueBuilders();
                                z = true;
                            }
                        } else if (this.repeatableControlSet && this.repeatableControlCc1 == b2 && this.repeatableControlCc2 == b3) {
                            this.repeatableControlSet = false;
                        } else {
                            this.repeatableControlSet = true;
                            this.repeatableControlCc1 = b2;
                            this.repeatableControlCc2 = b3;
                            if (!z3) {
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public final SimpleSubtitleDecoder$1 dequeueOutputBuffer() {
        SimpleSubtitleDecoder$1 simpleSubtitleDecoder$1;
        SimpleSubtitleDecoder$1 simpleSubtitleDecoder$1DequeueOutputBuffer = super.dequeueOutputBuffer();
        if (simpleSubtitleDecoder$1DequeueOutputBuffer != null) {
            return simpleSubtitleDecoder$1DequeueOutputBuffer;
        }
        long j = this.validDataChannelTimeoutUs;
        if (j == -9223372036854775807L) {
            return null;
        }
        long j2 = this.lastCueUpdateUs;
        if (j2 == -9223372036854775807L || this.playbackPositionUs - j2 < j || (simpleSubtitleDecoder$1 = (SimpleSubtitleDecoder$1) this.availableOutputBuffers.pollFirst()) == null) {
            return null;
        }
        this.cues = Collections.EMPTY_LIST;
        this.lastCueUpdateUs = -9223372036854775807L;
        Dispatcher$promoteAndExecute$Effects dispatcher$promoteAndExecute$EffectsCreateSubtitle = createSubtitle();
        long j3 = this.playbackPositionUs;
        simpleSubtitleDecoder$1.timeUs = j3;
        simpleSubtitleDecoder$1.subtitle = dispatcher$promoteAndExecute$EffectsCreateSubtitle;
        simpleSubtitleDecoder$1.subsampleOffsetUs = j3;
        return simpleSubtitleDecoder$1;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public final void flush() {
        super.flush();
        this.cues = null;
        this.lastCues = null;
        setCaptionMode(0);
        this.captionRowCount = (byte) 4;
        this.currentCueBuilder.captionRowCount = (byte) 4;
        resetCueBuilders();
        this.isCaptionValid = false;
        this.repeatableControlSet = false;
        this.repeatableControlCc1 = (byte) 0;
        this.repeatableControlCc2 = (byte) 0;
        this.currentChannel = 0;
        this.isInCaptionService = true;
        this.lastCueUpdateUs = -9223372036854775807L;
    }

    public final ArrayList getDisplayCues() {
        ArrayList arrayList = this.cueBuilders;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            Cue cueBuild = ((CueBuilder) arrayList.get(i)).build(Integer.MIN_VALUE);
            arrayList2.add(cueBuild);
            if (cueBuild != null) {
                iMin = Math.min(iMin, cueBuild.positionAnchor);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            Cue cueBuild2 = (Cue) arrayList2.get(i2);
            if (cueBuild2 != null) {
                if (cueBuild2.positionAnchor != iMin) {
                    cueBuild2 = ((CueBuilder) arrayList.get(i2)).build(iMin);
                    cueBuild2.getClass();
                }
                arrayList3.add(cueBuild2);
            }
        }
        return arrayList3;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    public final boolean isNewSubtitleDataAvailable() {
        return this.cues != this.lastCues;
    }

    public final void resetCueBuilders() {
        CueBuilder cueBuilder = this.currentCueBuilder;
        cueBuilder.captionMode = this.captionMode;
        cueBuilder.cueStyles.clear();
        cueBuilder.rolledUpCaptions.clear();
        cueBuilder.captionStringBuilder.setLength(0);
        cueBuilder.row = 15;
        cueBuilder.indent = 0;
        cueBuilder.tabOffset = 0;
        ArrayList arrayList = this.cueBuilders;
        arrayList.clear();
        arrayList.add(this.currentCueBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setCaptionMode(int i) {
        byte b = this.captionMode;
        if (b == i) {
            return;
        }
        this.captionMode = i;
        if (i != 3) {
            resetCueBuilders();
            if (b == 3 || i == 1 || i == 0) {
                this.cues = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.cueBuilders;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((CueBuilder) arrayList.get(i2)).captionMode = i;
            i2++;
        }
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public final void release() {
    }
}
