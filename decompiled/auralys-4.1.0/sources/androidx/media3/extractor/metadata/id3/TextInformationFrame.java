package androidx.media3.extractor.metadata.id3;

import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Util;
import coil3.util.UtilsKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class TextInformationFrame extends Id3Frame {
    public final String description;
    public final ImmutableList values;

    public TextInformationFrame(String str, String str2, RegularImmutableList regularImmutableList) {
        super(str);
        UtilsKt.checkArgument(!regularImmutableList.isEmpty());
        this.description = str2;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) regularImmutableList);
        this.values = immutableListCopyOf;
    }

    public static ArrayList parseId3v2point4TimestampFrameForDate(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextInformationFrame.class != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return this.id.equals(textInformationFrame.id) && Objects.equals(this.description, textInformationFrame.description) && this.values.equals(textInformationFrame.values);
    }

    public final int hashCode() {
        int iM = Fragment$5$$ExternalSyntheticOutline0.m(527, 31, this.id);
        String str = this.description;
        return this.values.hashCode() + ((iM + (str != null ? str.hashCode() : 0)) * 31);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000f  */
    @Override // androidx.media3.common.Metadata.Entry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void populateMediaMetadata(MediaMetadata.Builder builder) throws NumberFormatException {
        char c;
        String str = this.id;
        switch (str.hashCode()) {
            case 82815:
                if (!str.equals("TAL")) {
                    c = 65535;
                    break;
                } else {
                    c = 0;
                    break;
                }
            case 82878:
                if (str.equals("TCM")) {
                    c = 1;
                    break;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c = 2;
                    break;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c = 3;
                    break;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c = 4;
                    break;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c = 5;
                    break;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c = 6;
                    break;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c = 7;
                    break;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c = '\b';
                    break;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c = '\t';
                    break;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c = '\n';
                    break;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c = 11;
                    break;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c = '\f';
                    break;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c = '\r';
                    break;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c = 14;
                    break;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c = 15;
                    break;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c = 16;
                    break;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c = 17;
                    break;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c = 18;
                    break;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c = 19;
                    break;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c = 20;
                    break;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c = 21;
                    break;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c = 22;
                    break;
                }
                break;
        }
        ImmutableList immutableList = this.values;
        try {
            switch (c) {
                case 0:
                case '\n':
                    builder.albumTitle = (CharSequence) immutableList.get(0);
                    break;
                case 1:
                case 11:
                    builder.composer = (CharSequence) immutableList.get(0);
                    break;
                case 2:
                case '\r':
                    String str2 = (String) immutableList.get(0);
                    int i = Integer.parseInt(str2.substring(2, 4));
                    int i2 = Integer.parseInt(str2.substring(0, 2));
                    builder.recordingMonth = Integer.valueOf(i);
                    builder.recordingDay = Integer.valueOf(i2);
                    break;
                case 3:
                case 18:
                    builder.artist = (CharSequence) immutableList.get(0);
                    break;
                case 4:
                case 19:
                    builder.albumArtist = (CharSequence) immutableList.get(0);
                    break;
                case 5:
                case 20:
                    builder.conductor = (CharSequence) immutableList.get(0);
                    break;
                case 6:
                case 21:
                    String str3 = (String) immutableList.get(0);
                    String str4 = Util.DEVICE_DEBUG_INFO;
                    String[] strArrSplit = str3.split("/", -1);
                    int i3 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    builder.trackNumber = Integer.valueOf(i3);
                    builder.totalTrackCount = numValueOf;
                    break;
                case 7:
                case 17:
                    builder.title = (CharSequence) immutableList.get(0);
                    break;
                case '\b':
                case 16:
                    builder.writer = (CharSequence) immutableList.get(0);
                    break;
                case '\t':
                case 22:
                    builder.recordingYear = Integer.valueOf(Integer.parseInt((String) immutableList.get(0)));
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    Integer numTryParse = StringsKt__IndentKt.tryParse((String) immutableList.get(0));
                    if (numTryParse != null) {
                        String strResolveV1Genre = Id3Util.resolveV1Genre(numTryParse.intValue());
                        if (strResolveV1Genre != null) {
                            builder.genre = strResolveV1Genre;
                            break;
                        }
                    } else {
                        builder.genre = (CharSequence) immutableList.get(0);
                        break;
                    }
                    break;
                case 14:
                    ArrayList id3v2point4TimestampFrameForDate = parseId3v2point4TimestampFrameForDate((String) immutableList.get(0));
                    int size = id3v2point4TimestampFrameForDate.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                builder.recordingDay = (Integer) id3v2point4TimestampFrameForDate.get(2);
                            }
                        }
                        builder.recordingMonth = (Integer) id3v2point4TimestampFrameForDate.get(1);
                    }
                    builder.recordingYear = (Integer) id3v2point4TimestampFrameForDate.get(0);
                    break;
                case 15:
                    ArrayList id3v2point4TimestampFrameForDate2 = parseId3v2point4TimestampFrameForDate((String) immutableList.get(0));
                    int size2 = id3v2point4TimestampFrameForDate2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                builder.releaseDay = (Integer) id3v2point4TimestampFrameForDate2.get(2);
                            }
                        }
                        builder.releaseMonth = (Integer) id3v2point4TimestampFrameForDate2.get(1);
                    }
                    builder.releaseYear = (Integer) id3v2point4TimestampFrameForDate2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public final String toString() {
        return this.id + ": description=" + this.description + ": values=" + this.values;
    }
}
