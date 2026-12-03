package com.google.protobuf;

import androidx.datastore.preferences.PreferencesProto$Value$ValueCase$EnumUnboxingSharedUtility;
import com.google.protobuf.Utf8;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class Protobuf {
    public static final Protobuf INSTANCE = new Protobuf();
    public final ConcurrentHashMap schemaCache = new ConcurrentHashMap();

    public Protobuf() {
        byte[] bArr = Internal.EMPTY_BYTE_ARRAY;
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0454  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Schema schemaFor(Class cls) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        char cCharAt;
        int i14;
        int i15;
        char cCharAt2;
        int i16;
        char cCharAt3;
        int i17;
        char cCharAt4;
        int i18;
        char cCharAt5;
        int i19;
        char cCharAt6;
        int i20;
        char cCharAt7;
        Schema messageSchema;
        int i21;
        int i22;
        int[] iArr2;
        int i23;
        int iObjectFieldOffset;
        String str;
        Class<?> cls2;
        int iObjectFieldOffset2;
        int i24;
        int i25;
        int i26;
        Field fieldReflectField;
        int i27;
        char cCharAt8;
        int i28;
        int i29;
        Field fieldReflectField2;
        Field fieldReflectField3;
        int i30;
        char cCharAt9;
        int i31;
        char cCharAt10;
        int i32;
        int i33;
        char cCharAt11;
        int i34;
        int i35;
        char cCharAt12;
        ConcurrentHashMap concurrentHashMap = this.schemaCache;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (Schema) obj;
        }
        Class cls3 = SchemaUtil.GENERATED_MESSAGE_CLASS;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            Class cls4 = Android.MEMORY_CLASS;
            Class cls5 = SchemaUtil.GENERATED_MESSAGE_CLASS;
            if (cls5 != null && !cls5.isAssignableFrom(cls)) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
        }
        Class cls6 = Android.MEMORY_CLASS;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Full runtime messages are not supported by this schema factory: ".concat(cls.getName()));
            return null;
        }
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            RawMessageInfo rawMessageInfo = (RawMessageInfo) GeneratedMessageLite.getDefaultInstance(cls.asSubclass(GeneratedMessageLite.class)).buildMessageInfo();
            int iCharAt2 = 0;
            if ((rawMessageInfo.flags & 2) == 2) {
                messageSchema = new MessageSetSchema(SchemaUtil.UNKNOWN_FIELD_SET_LITE_SCHEMA, rawMessageInfo.defaultInstance);
            } else {
                ExtensionSchemaLite extensionSchemaLite = SchemaUtil.UNKNOWN_FIELD_SET_LITE_SCHEMA;
                ExtensionSchemaLite extensionSchemaLite2 = PreferencesProto$Value$ValueCase$EnumUnboxingSharedUtility.ordinal(rawMessageInfo.getSyntax()) != 1 ? Utf8.MobileProcessor.LITE_SCHEMA : null;
                Unsafe unsafe = MessageSchema.UNSAFE;
                if (unsafe == null) {
                    throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
                }
                if (!(rawMessageInfo instanceof RawMessageInfo)) {
                    PathKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                String str2 = rawMessageInfo.info;
                int length = str2.length();
                if (str2.charAt(0) >= 55296) {
                    int i36 = 1;
                    while (true) {
                        i = i36 + 1;
                        if (str2.charAt(i36) < 55296) {
                            break;
                        }
                        i36 = i;
                    }
                } else {
                    i = 1;
                }
                int i37 = i + 1;
                int iCharAt3 = str2.charAt(i);
                if (iCharAt3 >= 55296) {
                    int i38 = iCharAt3 & 8191;
                    int i39 = 13;
                    while (true) {
                        i35 = i37 + 1;
                        cCharAt12 = str2.charAt(i37);
                        if (cCharAt12 < 55296) {
                            break;
                        }
                        i38 |= (cCharAt12 & 8191) << i39;
                        i39 += 13;
                        i37 = i35;
                    }
                    iCharAt3 = i38 | (cCharAt12 << i39);
                    i37 = i35;
                }
                if (iCharAt3 == 0) {
                    iArr = MessageSchema.EMPTY_INT_ARRAY;
                    i10 = 0;
                    i8 = 0;
                    i9 = 0;
                    iCharAt = 0;
                    i11 = 0;
                    i6 = i37;
                    i12 = 0;
                } else {
                    int i40 = i37 + 1;
                    int iCharAt4 = str2.charAt(i37);
                    if (iCharAt4 >= 55296) {
                        int i41 = iCharAt4 & 8191;
                        int i42 = 13;
                        while (true) {
                            i20 = i40 + 1;
                            cCharAt7 = str2.charAt(i40);
                            if (cCharAt7 < 55296) {
                                break;
                            }
                            i41 |= (cCharAt7 & 8191) << i42;
                            i42 += 13;
                            i40 = i20;
                        }
                        iCharAt4 = i41 | (cCharAt7 << i42);
                        i40 = i20;
                    }
                    int i43 = i40 + 1;
                    int iCharAt5 = str2.charAt(i40);
                    if (iCharAt5 >= 55296) {
                        int i44 = iCharAt5 & 8191;
                        int i45 = 13;
                        while (true) {
                            i19 = i43 + 1;
                            cCharAt6 = str2.charAt(i43);
                            if (cCharAt6 < 55296) {
                                break;
                            }
                            i44 |= (cCharAt6 & 8191) << i45;
                            i45 += 13;
                            i43 = i19;
                        }
                        iCharAt5 = i44 | (cCharAt6 << i45);
                        i43 = i19;
                    }
                    int i46 = i43 + 1;
                    iCharAt = str2.charAt(i43);
                    if (iCharAt >= 55296) {
                        int i47 = iCharAt & 8191;
                        int i48 = i46;
                        int i49 = 13;
                        while (true) {
                            i18 = i48 + 1;
                            cCharAt5 = str2.charAt(i48);
                            if (cCharAt5 < 55296) {
                                break;
                            }
                            i47 |= (cCharAt5 & 8191) << i49;
                            i49 += 13;
                            i48 = i18;
                        }
                        iCharAt = i47 | (cCharAt5 << i49);
                        i2 = i18;
                    } else {
                        i2 = i46;
                    }
                    int i50 = i2 + 1;
                    int iCharAt6 = str2.charAt(i2);
                    if (iCharAt6 >= 55296) {
                        int i51 = iCharAt6 & 8191;
                        int i52 = i50;
                        int i53 = 13;
                        while (true) {
                            i17 = i52 + 1;
                            cCharAt4 = str2.charAt(i52);
                            if (cCharAt4 < 55296) {
                                break;
                            }
                            i51 |= (cCharAt4 & 8191) << i53;
                            i53 += 13;
                            i52 = i17;
                        }
                        iCharAt6 = i51 | (cCharAt4 << i53);
                        i3 = i17;
                    } else {
                        i3 = i50;
                    }
                    int i54 = i3 + 1;
                    iCharAt2 = str2.charAt(i3);
                    if (iCharAt2 >= 55296) {
                        int i55 = iCharAt2 & 8191;
                        int i56 = i54;
                        int i57 = 13;
                        while (true) {
                            i16 = i56 + 1;
                            cCharAt3 = str2.charAt(i56);
                            if (cCharAt3 < 55296) {
                                break;
                            }
                            i55 |= (cCharAt3 & 8191) << i57;
                            i57 += 13;
                            i56 = i16;
                        }
                        iCharAt2 = i55 | (cCharAt3 << i57);
                        i4 = i16;
                    } else {
                        i4 = i54;
                    }
                    int i58 = i4 + 1;
                    int iCharAt7 = str2.charAt(i4);
                    if (iCharAt7 >= 55296) {
                        int i59 = iCharAt7 & 8191;
                        int i60 = i58;
                        int i61 = 13;
                        while (true) {
                            i15 = i60 + 1;
                            cCharAt2 = str2.charAt(i60);
                            if (cCharAt2 < 55296) {
                                break;
                            }
                            i59 |= (cCharAt2 & 8191) << i61;
                            i61 += 13;
                            i60 = i15;
                        }
                        iCharAt7 = i59 | (cCharAt2 << i61);
                        i5 = i15;
                    } else {
                        i5 = i58;
                    }
                    int i62 = i5 + 1;
                    if (str2.charAt(i5) >= 55296) {
                        do {
                            i14 = i62;
                            i62 = i14 + 1;
                        } while (str2.charAt(i14) >= 55296);
                    }
                    int i63 = i62;
                    i6 = i63 + 1;
                    int iCharAt8 = str2.charAt(i63);
                    if (iCharAt8 >= 55296) {
                        int i64 = iCharAt8 & 8191;
                        int i65 = i6;
                        int i66 = 13;
                        while (true) {
                            i13 = i65 + 1;
                            cCharAt = str2.charAt(i65);
                            i7 = iCharAt6;
                            if (cCharAt < 55296) {
                                break;
                            }
                            i64 |= (cCharAt & 8191) << i66;
                            i66 += 13;
                            i65 = i13;
                            iCharAt6 = i7;
                        }
                        iCharAt8 = i64 | (cCharAt << i66);
                        i6 = i13;
                    } else {
                        i7 = iCharAt6;
                    }
                    int[] iArr3 = new int[iCharAt8 + iCharAt7 + iCharAt4];
                    i8 = (iCharAt4 * 2) + iCharAt5;
                    int i67 = iCharAt7;
                    i9 = iCharAt8;
                    i10 = i67;
                    iArr = iArr3;
                    i11 = iCharAt4;
                    i12 = i7;
                }
                Object[] objArr = rawMessageInfo.objects;
                Class<?> cls7 = rawMessageInfo.defaultInstance.getClass();
                int i68 = i10;
                int[] iArr4 = new int[iCharAt2 * 3];
                Object[] objArr2 = new Object[iCharAt2 * 2];
                int i69 = i9 + i68;
                int i70 = i6;
                int i71 = i9;
                int i72 = i69;
                int i73 = 0;
                int i74 = 0;
                while (i70 < length) {
                    int i75 = i70 + 1;
                    int iCharAt9 = str2.charAt(i70);
                    Object[] objArr3 = objArr2;
                    if (iCharAt9 >= 55296) {
                        int i76 = iCharAt9 & 8191;
                        int i77 = i75;
                        int i78 = 13;
                        while (true) {
                            i33 = i77 + 1;
                            cCharAt11 = str2.charAt(i77);
                            i34 = i76;
                            if (cCharAt11 < 55296) {
                                break;
                            }
                            i76 = i34 | ((cCharAt11 & 8191) << i78);
                            i78 += 13;
                            i77 = i33;
                        }
                        iCharAt9 = i34 | (cCharAt11 << i78);
                        i21 = i33;
                    } else {
                        i21 = i75;
                    }
                    int i79 = i21 + 1;
                    int iCharAt10 = str2.charAt(i21);
                    int i80 = iCharAt9;
                    if (iCharAt10 >= 55296) {
                        int i81 = iCharAt10 & 8191;
                        int i82 = i79;
                        int i83 = 13;
                        while (true) {
                            i31 = i82 + 1;
                            cCharAt10 = str2.charAt(i82);
                            i32 = i81;
                            if (cCharAt10 < 55296) {
                                break;
                            }
                            i81 = i32 | ((cCharAt10 & 8191) << i83);
                            i83 += 13;
                            i82 = i31;
                        }
                        iCharAt10 = i32 | (cCharAt10 << i83);
                        i22 = i31;
                    } else {
                        i22 = i79;
                    }
                    int i84 = length;
                    int i85 = iCharAt10 & 255;
                    int i86 = i12;
                    if ((iCharAt10 & 1024) != 0) {
                        iArr[i73] = i74;
                        i73++;
                    }
                    int i87 = i8;
                    if (i85 >= 51) {
                        int i88 = i22 + 1;
                        int iCharAt11 = str2.charAt(i22);
                        char c = 55296;
                        if (iCharAt11 >= 55296) {
                            int i89 = iCharAt11 & 8191;
                            int i90 = 13;
                            while (true) {
                                i30 = i88 + 1;
                                cCharAt9 = str2.charAt(i88);
                                if (cCharAt9 < c) {
                                    break;
                                }
                                i89 |= (cCharAt9 & 8191) << i90;
                                i90 += 13;
                                i88 = i30;
                                c = 55296;
                            }
                            iCharAt11 = i89 | (cCharAt9 << i90);
                            i88 = i30;
                        }
                        int i91 = i85 - 51;
                        int i92 = iCharAt11;
                        if (i91 == 9 || i91 == 17) {
                            i29 = i87 + 1;
                            objArr3[((i74 / 3) * 2) + 1] = objArr[i87];
                        } else if (i91 != 12 || (!PreferencesProto$Value$ValueCase$EnumUnboxingSharedUtility.equals(rawMessageInfo.getSyntax(), 1) && (iCharAt10 & 2048) == 0)) {
                            i29 = i87;
                        } else {
                            i29 = i87 + 1;
                            objArr3[((i74 / 3) * 2) + 1] = objArr[i87];
                        }
                        int i93 = i92 * 2;
                        Object obj2 = objArr[i93];
                        int i94 = i88;
                        if (obj2 instanceof Field) {
                            fieldReflectField2 = (Field) obj2;
                        } else {
                            fieldReflectField2 = MessageSchema.reflectField(cls7, (String) obj2);
                            objArr[i93] = fieldReflectField2;
                            iArr[i72] = i74;
                            i72++;
                        }
                        int i95 = i29;
                        int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                        int i96 = i93 + 1;
                        Object obj3 = objArr[i96];
                        if (obj3 instanceof Field) {
                            fieldReflectField3 = (Field) obj3;
                        } else {
                            fieldReflectField3 = MessageSchema.reflectField(cls7, (String) obj3);
                            objArr[i96] = fieldReflectField3;
                        }
                        int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldReflectField3);
                        str = str2;
                        i23 = i9;
                        i8 = i95;
                        i26 = 0;
                        cls2 = cls7;
                        iObjectFieldOffset2 = iObjectFieldOffset4;
                        i25 = iObjectFieldOffset3;
                        iArr2 = iArr;
                        i24 = i94;
                    } else {
                        int i97 = i87 + 1;
                        Field fieldReflectField4 = MessageSchema.reflectField(cls7, (String) objArr[i87]);
                        if (i85 == 9 || i85 == 17) {
                            iArr2 = iArr;
                            objArr3[((i74 / 3) * 2) + 1] = fieldReflectField4.getType();
                        } else {
                            if (i85 == 27 || i85 == 49) {
                                iArr2 = iArr;
                                i28 = i87 + 2;
                                objArr3[((i74 / 3) * 2) + 1] = objArr[i97];
                            } else if (i85 == 12 || i85 == 30 || i85 == 44) {
                                iArr2 = iArr;
                                if (rawMessageInfo.getSyntax() == 1 || (iCharAt10 & 2048) != 0) {
                                    i28 = i87 + 2;
                                    objArr3[((i74 / 3) * 2) + 1] = objArr[i97];
                                }
                            } else if (i85 == 50) {
                                int i98 = i71 + 1;
                                iArr[i71] = i74;
                                int i99 = (i74 / 3) * 2;
                                int i100 = i87 + 2;
                                objArr3[i99] = objArr[i97];
                                if ((iCharAt10 & 2048) != 0) {
                                    i8 = i87 + 3;
                                    objArr3[i99 + 1] = objArr[i100];
                                    iArr2 = iArr;
                                    i23 = i9;
                                    i71 = i98;
                                } else {
                                    i23 = i9;
                                    i8 = i100;
                                    i71 = i98;
                                    iArr2 = iArr;
                                }
                                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                                if ((iCharAt10 & 4096) == 0 || i85 > 17) {
                                    str = str2;
                                    cls2 = cls7;
                                    iObjectFieldOffset2 = 1048575;
                                    i24 = i22;
                                    i25 = iObjectFieldOffset;
                                    i26 = 0;
                                } else {
                                    i24 = i22 + 1;
                                    int iCharAt12 = str2.charAt(i22);
                                    if (iCharAt12 >= 55296) {
                                        int i101 = iCharAt12 & 8191;
                                        int i102 = 13;
                                        while (true) {
                                            i27 = i24 + 1;
                                            cCharAt8 = str2.charAt(i24);
                                            if (cCharAt8 < 55296) {
                                                break;
                                            }
                                            i101 |= (cCharAt8 & 8191) << i102;
                                            i102 += 13;
                                            i24 = i27;
                                        }
                                        iCharAt12 = i101 | (cCharAt8 << i102);
                                        i24 = i27;
                                    }
                                    int i103 = (iCharAt12 / 32) + (i11 * 2);
                                    Object obj4 = objArr[i103];
                                    str = str2;
                                    if (obj4 instanceof Field) {
                                        fieldReflectField = (Field) obj4;
                                    } else {
                                        fieldReflectField = MessageSchema.reflectField(cls7, (String) obj4);
                                        objArr[i103] = fieldReflectField;
                                    }
                                    cls2 = cls7;
                                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField);
                                    i26 = iCharAt12 % 32;
                                    i25 = iObjectFieldOffset;
                                }
                            } else {
                                iArr2 = iArr;
                            }
                            i8 = i28;
                            i23 = i9;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                            if ((iCharAt10 & 4096) == 0) {
                                str = str2;
                                cls2 = cls7;
                                iObjectFieldOffset2 = 1048575;
                                i24 = i22;
                                i25 = iObjectFieldOffset;
                                i26 = 0;
                            }
                        }
                        i23 = i9;
                        i8 = i97;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                        if ((iCharAt10 & 4096) == 0) {
                        }
                    }
                    int i104 = i74 + 1;
                    iArr4[i74] = i80;
                    int i105 = i74 + 2;
                    Unsafe unsafe2 = unsafe;
                    iArr4[i104] = ((iCharAt10 & 512) != 0 ? 536870912 : 0) | ((iCharAt10 & 256) != 0 ? WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE : 0) | ((iCharAt10 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i85 << 20) | i25;
                    i74 += 3;
                    iArr4[i105] = (i26 << 20) | iObjectFieldOffset2;
                    i70 = i24;
                    i9 = i23;
                    length = i84;
                    objArr2 = objArr3;
                    unsafe = unsafe2;
                    i12 = i86;
                    iArr = iArr2;
                    cls7 = cls2;
                    str2 = str;
                }
                messageSchema = new MessageSchema(iArr4, objArr2, iCharAt, i12, rawMessageInfo.defaultInstance, iArr, i9, i69, extensionSchemaLite, extensionSchemaLite2);
            }
            byte[] bArr = Internal.EMPTY_BYTE_ARRAY;
            Schema schema = (Schema) concurrentHashMap.putIfAbsent(cls, messageSchema);
            return schema != null ? schema : messageSchema;
        } catch (Exception e) {
            PathKt$$ExternalSyntheticBUOutline0.m("Unable to get message info for ".concat(cls.getName()), (Throwable) e);
            return null;
        }
    }
}
