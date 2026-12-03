package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.protobuf.WireFormat$FieldType;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MapEntryLite {
    public final Metadata metadata;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Metadata {
        public final Object defaultValue;
        public final WireFormat$FieldType keyType;
        public final WireFormat$FieldType valueType;

        public Metadata(WireFormat$FieldType wireFormat$FieldType, WireFormat$FieldType wireFormat$FieldType2, Object obj) {
            this.keyType = wireFormat$FieldType;
            this.valueType = wireFormat$FieldType2;
            this.defaultValue = obj;
        }
    }

    public MapEntryLite(WireFormat$FieldType wireFormat$FieldType, WireFormat$FieldType wireFormat$FieldType2, PreferencesProto$Value preferencesProto$Value) {
        this.metadata = new Metadata(wireFormat$FieldType, wireFormat$FieldType2, preferencesProto$Value);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int computeSerializedSize(Metadata metadata, Object obj, Object obj2) {
        int iComputeUInt64SizeNoTag;
        int size;
        int iComputeUInt32SizeNoTag;
        WireFormat$FieldType wireFormat$FieldType;
        int size2;
        int iComputeUInt32SizeNoTag2;
        WireFormat$FieldType wireFormat$FieldType2 = metadata.keyType;
        int i = FieldSet.$r8$clinit;
        int iComputeUInt64SizeNoTag2 = 1;
        int iComputeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(1);
        WireFormat$FieldType.AnonymousClass2 anonymousClass2 = WireFormat$FieldType.GROUP;
        if (wireFormat$FieldType2 == anonymousClass2) {
            iComputeTagSize *= 2;
        }
        switch (wireFormat$FieldType2.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iComputeUInt64SizeNoTag = 8;
                int i2 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                    iComputeTagSize2 *= 2;
                }
                switch (wireFormat$FieldType.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iComputeUInt64SizeNoTag2 = 8;
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iComputeUInt64SizeNoTag2 = 4;
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 2:
                        iComputeUInt64SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Long) obj2).longValue());
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 3:
                        iComputeUInt64SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Long) obj2).longValue());
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 4:
                        iComputeUInt64SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Integer) obj2).intValue());
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        iComputeUInt64SizeNoTag2 = 8;
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        iComputeUInt64SizeNoTag2 = 4;
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 8:
                        if (!(obj2 instanceof ByteString$LiteralByteString)) {
                            iComputeUInt64SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeStringSizeNoTag((String) obj2);
                            return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                        }
                        size2 = ((ByteString$LiteralByteString) obj2).size();
                        iComputeUInt32SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size2);
                        iComputeUInt64SizeNoTag2 = iComputeUInt32SizeNoTag2 + size2;
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 9:
                        iComputeUInt64SizeNoTag2 = ((GeneratedMessageLite) ((AbstractMessageLite) obj2)).getSerializedSize(null);
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 10:
                        size2 = ((GeneratedMessageLite) ((AbstractMessageLite) obj2)).getSerializedSize(null);
                        iComputeUInt32SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size2);
                        iComputeUInt64SizeNoTag2 = iComputeUInt32SizeNoTag2 + size2;
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 11:
                        if (obj2 instanceof ByteString$LiteralByteString) {
                            size2 = ((ByteString$LiteralByteString) obj2).size();
                            iComputeUInt32SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iComputeUInt32SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size2);
                        }
                        iComputeUInt64SizeNoTag2 = iComputeUInt32SizeNoTag2 + size2;
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                        iComputeUInt64SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(((Integer) obj2).intValue());
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 13:
                        iComputeUInt64SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Integer) obj2).intValue());
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iComputeUInt64SizeNoTag2 = 4;
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iComputeUInt64SizeNoTag2 = 8;
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iComputeUInt64SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag((iIntValue >> 31) ^ (iIntValue << 1));
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        iComputeUInt64SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag((jLongValue >> 63) ^ (jLongValue << 1));
                        return iComputeUInt64SizeNoTag2 + iComputeTagSize2 + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 1:
                ((Float) obj).getClass();
                iComputeUInt64SizeNoTag = 4;
                int i22 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize22 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 2:
                iComputeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Long) obj).longValue());
                int i222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 3:
                iComputeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Long) obj).longValue());
                int i2222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize2222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 4:
                iComputeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Integer) obj).intValue());
                int i22222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize22222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 5:
                ((Long) obj).getClass();
                iComputeUInt64SizeNoTag = 8;
                int i222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 6:
                ((Integer) obj).getClass();
                iComputeUInt64SizeNoTag = 4;
                int i2222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize2222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 7:
                ((Boolean) obj).getClass();
                iComputeUInt64SizeNoTag = 1;
                int i22222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize22222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 8:
                if (obj instanceof ByteString$LiteralByteString) {
                    size = ((ByteString$LiteralByteString) obj).size();
                    iComputeUInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size);
                    iComputeUInt64SizeNoTag = size + iComputeUInt32SizeNoTag;
                    int i222222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                    wireFormat$FieldType = metadata.valueType;
                    int iComputeTagSize222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                } else {
                    iComputeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeStringSizeNoTag((String) obj);
                    int i2222222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                    wireFormat$FieldType = metadata.valueType;
                    int iComputeTagSize2222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                }
            case 9:
                iComputeUInt64SizeNoTag = ((GeneratedMessageLite) ((AbstractMessageLite) obj)).getSerializedSize(null);
                int i22222222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize22222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 10:
                size = ((GeneratedMessageLite) ((AbstractMessageLite) obj)).getSerializedSize(null);
                iComputeUInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size);
                iComputeUInt64SizeNoTag = size + iComputeUInt32SizeNoTag;
                int i222222222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 11:
                if (obj instanceof ByteString$LiteralByteString) {
                    size = ((ByteString$LiteralByteString) obj).size();
                    iComputeUInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size);
                } else {
                    size = ((byte[]) obj).length;
                    iComputeUInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size);
                }
                iComputeUInt64SizeNoTag = size + iComputeUInt32SizeNoTag;
                int i2222222222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize2222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                iComputeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(((Integer) obj).intValue());
                int i22222222222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize22222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 13:
                iComputeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Integer) obj).intValue());
                int i222222222222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 14:
                ((Integer) obj).getClass();
                iComputeUInt64SizeNoTag = 4;
                int i2222222222222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize2222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 15:
                ((Long) obj).getClass();
                iComputeUInt64SizeNoTag = 8;
                int i22222222222222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize22222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 16:
                int iIntValue2 = ((Integer) obj).intValue();
                iComputeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                int i222222222222222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize222222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            case 17:
                long jLongValue2 = ((Long) obj).longValue();
                iComputeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                int i2222222222222222222 = iComputeUInt64SizeNoTag + iComputeTagSize;
                wireFormat$FieldType = metadata.valueType;
                int iComputeTagSize2222222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                if (wireFormat$FieldType == anonymousClass2) {
                }
                switch (wireFormat$FieldType.ordinal()) {
                }
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
