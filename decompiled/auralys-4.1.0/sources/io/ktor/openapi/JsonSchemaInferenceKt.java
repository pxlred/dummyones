package io.ktor.openapi;

import io.ktor.http.LinkHeader;
import io.ktor.http.URLUtilsKt$$ExternalSyntheticLambda0;
import io.ktor.openapi.AdditionalProperties;
import io.ktor.openapi.JsonSchema;
import io.ktor.openapi.JsonType;
import io.ktor.openapi.ReferenceOr;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.ReflectionFactory;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u001a9\u0010\n\u001a\u00020\t*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\f*\b\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u000e\u001a\u00020\t*\u00020\t2\u0006\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\u0010\u001a\u001b\u0010\u000e\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\u0013\u001aí\u0001\u0010'\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001c\u0010\u0017\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f0\u00152\u0006\u0010\u0018\u001a\u00020\u00122\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00032\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\f2\u001c\b\u0002\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0012\b\u0002\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\u0016\b\u0002\u0010&\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0018\u00010\u0003H\u0007¢\u0006\u0004\b'\u0010(\u001a(\u0010*\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010)\u0018\u0001*\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0082\b¢\u0006\u0004\b*\u0010+\u001a \u0010.\u001a\u00020\t\"\n\b\u0000\u0010)\u0018\u0001*\u00020,*\u00020-H\u0086\b¢\u0006\u0004\b.\u0010/\"%\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00158\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0011\u00106\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b4\u00105\"\u0018\u00109\u001a\u00020\u0007*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "includeTitle", "", "", "includeAnnotations", "", "", "visiting", "Lio/ktor/openapi/JsonSchema;", "buildJsonSchema", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ZLjava/util/List;Ljava/util/Set;)Lio/ktor/openapi/JsonSchema;", "Lio/ktor/openapi/ReferenceOr;", "isNullable", "wrapIfNullable", "(Lio/ktor/openapi/ReferenceOr;Z)Lio/ktor/openapi/ReferenceOr;", "(Lio/ktor/openapi/JsonSchema;Z)Lio/ktor/openapi/JsonSchema;", "Lio/ktor/openapi/JsonType;", "Lio/ktor/openapi/JsonSchema$SchemaType;", "(Lio/ktor/openapi/JsonType;Z)Lio/ktor/openapi/JsonSchema$SchemaType;", "annotations", "Lkotlin/Function1;", "Lkotlin/reflect/KClass;", "reflectSchema", LinkHeader.Parameters.Type, LinkHeader.Parameters.Title, "required", "items", "", "properties", "Lio/ktor/openapi/AdditionalProperties;", "additionalProperties", "Lio/ktor/openapi/GenericElement;", "enum", "const", "format", "Lio/ktor/openapi/JsonSchemaDiscriminator;", "discriminator", "oneOf", "jsonSchemaFromAnnotations", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lio/ktor/openapi/JsonSchema$SchemaType;Ljava/lang/String;Ljava/util/List;Lio/ktor/openapi/ReferenceOr;Ljava/util/Map;Lio/ktor/openapi/AdditionalProperties;Ljava/util/List;Lio/ktor/openapi/GenericElement;Ljava/lang/String;Lio/ktor/openapi/JsonSchemaDiscriminator;Ljava/util/List;)Lio/ktor/openapi/JsonSchema;", "T", "firstInstanceOf", "(Ljava/util/List;)Ljava/lang/annotation/Annotation;", "", "Lio/ktor/openapi/JsonSchemaInference;", "jsonSchema", "(Lio/ktor/openapi/JsonSchemaInference;)Lio/ktor/openapi/JsonSchema;", "KotlinxSerializerDefaultFormats", "Lkotlin/jvm/functions/Function1;", "getKotlinxSerializerDefaultFormats", "()Lkotlin/jvm/functions/Function1;", "getKotlinxJsonSchemaInference", "()Lio/ktor/openapi/JsonSchemaInference;", "KotlinxJsonSchemaInference", "getNonNullSerialName", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/lang/String;", "nonNullSerialName", "ktor-openapi-schema"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes.dex */
public final class JsonSchemaInferenceKt {
    private static final Function1 KotlinxSerializerDefaultFormats = new URLUtilsKt$$ExternalSyntheticLambda0(21);

    /* JADX INFO: Access modifiers changed from: private */
    public static final String KotlinxSerializerDefaultFormats$lambda$0(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        String nonNullSerialName = getNonNullSerialName(serialDescriptor);
        switch (nonNullSerialName.hashCode()) {
            case -634869375:
                if (nonNullSerialName.equals("kotlin.uuid.Uuid")) {
                    return "uuid";
                }
                return null;
            case -150733883:
                if (nonNullSerialName.equals("kotlinx.datetime.Instant")) {
                    return "date-time";
                }
                return null;
            case -61177187:
                if (nonNullSerialName.equals("kotlinx.datetime.LocalDate")) {
                    return "date";
                }
                return null;
            case -60693060:
                if (nonNullSerialName.equals("kotlinx.datetime.LocalTime")) {
                    return "time";
                }
                return null;
            case 20915592:
                if (nonNullSerialName.equals("kotlin.time.Duration")) {
                    return "duration";
                }
                return null;
            case 455882811:
                if (nonNullSerialName.equals("kotlinx.datetime.UtcOffset")) {
                    return "utc-offset";
                }
                return null;
            case 1052671853:
                if (nonNullSerialName.equals("kotlin.time.Instant")) {
                    return "date-time";
                }
                return null;
            case 1284874933:
                if (nonNullSerialName.equals("kotlinx.datetime.TimeZone")) {
                    return "time-zone";
                }
                return null;
            case 1552549547:
                if (nonNullSerialName.equals("kotlinx.datetime.DatePeriod")) {
                    return "duration";
                }
                return null;
            case 1880470282:
                if (nonNullSerialName.equals("kotlinx.datetime.LocalDateTime")) {
                    return "date-time";
                }
                return null;
            case 2014753496:
                if (nonNullSerialName.equals("kotlinx.datetime.DateTimePeriod")) {
                    return "duration";
                }
                return null;
            default:
                return null;
        }
    }

    public static final JsonSchema buildJsonSchema(SerialDescriptor serialDescriptor, boolean z, List<? extends Annotation> list, Set<String> set) {
        serialDescriptor.getClass();
        list.getClass();
        set.getClass();
        return KotlinxSerializerJsonSchemaInference.buildSchemaFromDescriptor$ktor_openapi_schema$default(KotlinxSerializerJsonSchemaInference.INSTANCE.getDefault(), serialDescriptor, z, list, set, null, null, null, 112, null);
    }

    public static /* synthetic */ JsonSchema buildJsonSchema$default(SerialDescriptor serialDescriptor, boolean z, List list, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            list = EmptyList.INSTANCE;
        }
        return buildJsonSchema(serialDescriptor, z, list, set);
    }

    private static final <T extends Annotation> T firstInstanceOf(List<? extends Annotation> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            return (T) CollectionsKt.firstOrNull((List) arrayList);
        }
        it.next();
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    public static final JsonSchemaInference getKotlinxJsonSchemaInference() {
        return KotlinxSerializerJsonSchemaInference.INSTANCE.getDefault();
    }

    public static final Function1 getKotlinxSerializerDefaultFormats() {
        return KotlinxSerializerDefaultFormats;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getNonNullSerialName(SerialDescriptor serialDescriptor) {
        CharSequence charSequenceSubSequence;
        String serialName = serialDescriptor.getSerialName();
        char[] cArr = {'?'};
        serialName.getClass();
        int length = serialName.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (!ArraysKt.contains(cArr, serialName.charAt(length))) {
                    charSequenceSubSequence = serialName.subSequence(0, length + 1);
                    break;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
            charSequenceSubSequence = "";
        } else {
            charSequenceSubSequence = "";
        }
        return charSequenceSubSequence.toString();
    }

    public static final <T> JsonSchema jsonSchema(JsonSchemaInference jsonSchemaInference) {
        jsonSchemaInference.getClass();
        try {
            Intrinsics.throwUndefinedForReified();
            throw null;
        } catch (SerializationException unused) {
            JsonType.Companion companion = JsonType.INSTANCE;
            Intrinsics.throwUndefinedForReified();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0845  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final JsonSchema jsonSchemaFromAnnotations(List<? extends Annotation> list, Function1 function1, JsonSchema.SchemaType schemaType, String str, List<String> list2, ReferenceOr<JsonSchema> referenceOr, Map<String, ? extends ReferenceOr<JsonSchema>> map, AdditionalProperties additionalProperties, List<? extends GenericElement> list3, GenericElement genericElement, String str2, JsonSchemaDiscriminator jsonSchemaDiscriminator, List<? extends ReferenceOr<JsonSchema>> list4) {
        List<String> list5;
        ArrayList arrayList;
        List<? extends ReferenceOr<JsonSchema>> list6;
        AdditionalProperties additionalProperties2;
        AdditionalProperties additionalPropertiesM1733boximpl;
        JsonSchema.Discriminator discriminator;
        JsonSchemaDiscriminator jsonSchemaDiscriminator2;
        JsonSchema.PrefixItemsRef prefixItemsRef;
        ArrayList arrayList2;
        JsonSchema.Maximum maximum;
        Double dValueOf;
        JsonSchema.Maximum maximum2;
        Double dValueOf2;
        JsonSchema.Minimum minimum;
        Double dValueOf3;
        JsonSchema.Minimum minimum2;
        Double dValueOf4;
        JsonSchema.Enum r0;
        List<? extends GenericElement> list7;
        JsonSchema.Anchor anchor;
        Boolean boolValueOf;
        JsonSchema.Example example;
        GenericElement genericElement2;
        JsonSchema.Example example2;
        ArrayList arrayList3;
        String[] strArrValue;
        String[] strArrValue2;
        String strValue;
        GenericElement genericElementJsonSchemaFromAnnotations$parseJsonLiteralToGenericElement;
        String[] strArrValue3;
        KClass[] kClassArr;
        ReferenceOr<JsonSchema> referenceOr2;
        String strValue2;
        String strValue3;
        KClass[] kClassArr2;
        String[] strArrValue4;
        String[] strArrValue5;
        String strValue4;
        JsonType jsonTypeValue;
        list.getClass();
        function1.getClass();
        schemaType.getClass();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof JsonSchema.Type) {
                arrayList4.add(obj);
            }
        }
        JsonSchema.Type type = (JsonSchema.Type) ((Annotation) CollectionsKt.firstOrNull((List) arrayList4));
        JsonSchema.SchemaType schemaType2 = (type == null || (jsonTypeValue = type.value()) == null) ? schemaType : jsonTypeValue;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof JsonSchema.Title) {
                arrayList5.add(obj2);
            }
        }
        JsonSchema.Title title = (JsonSchema.Title) ((Annotation) CollectionsKt.firstOrNull((List) arrayList5));
        String str3 = (title == null || (strValue4 = title.value()) == null) ? str : strValue4;
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : list) {
            if (obj3 instanceof JsonSchema.Description) {
                arrayList6.add(obj3);
            }
        }
        JsonSchema.Description description = (JsonSchema.Description) ((Annotation) CollectionsKt.firstOrNull((List) arrayList6));
        String strValue5 = description != null ? description.value() : null;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj4 : list) {
            if (obj4 instanceof JsonSchema.Required) {
                arrayList7.add(obj4);
            }
        }
        JsonSchema.Required required = (JsonSchema.Required) ((Annotation) CollectionsKt.firstOrNull((List) arrayList7));
        if (required == null || (strArrValue5 = required.value()) == null) {
            list5 = list2;
        } else {
            List<String> list8 = ArraysKt.toList(strArrValue5);
            if (list8.isEmpty()) {
                list8 = null;
            }
            if (list8 != null) {
                list5 = list8;
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj5 : list) {
            if (obj5 instanceof JsonSchema.AnyOfRefs) {
                arrayList8.add(obj5);
            }
        }
        JsonSchema.AnyOfRefs anyOfRefs = (JsonSchema.AnyOfRefs) ((Annotation) CollectionsKt.firstOrNull((List) arrayList8));
        if (anyOfRefs == null || (strArrValue4 = anyOfRefs.value()) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList9 = new ArrayList(strArrValue4.length);
            for (String str4 : strArrValue4) {
                arrayList9.add(jsonSchemaFromAnnotations$refFromString(str4));
            }
            if (!arrayList9.isEmpty()) {
                arrayList = arrayList9;
            }
        }
        ArrayList arrayList10 = new ArrayList();
        for (Object obj6 : list) {
            if (obj6 instanceof JsonSchema.OneOf) {
                arrayList10.add(obj6);
            }
        }
        JsonSchema.OneOf oneOf = (JsonSchema.OneOf) ((Annotation) CollectionsKt.firstOrNull((List) arrayList10));
        if (oneOf != null) {
            Class<?>[] clsArrValue = oneOf.value();
            ReflectionFactory reflectionFactory = Reflection.factory;
            int length = clsArrValue.length;
            if (length == 0) {
                kClassArr2 = Reflection.EMPTY_K_CLASS_ARRAY;
            } else {
                KClass[] kClassArr3 = new KClass[length];
                for (int i = 0; i < length; i++) {
                    kClassArr3[i] = Reflection.getOrCreateKotlinClass(clsArrValue[i]);
                }
                kClassArr2 = kClassArr3;
            }
            if (kClassArr2 != null) {
                ArrayList arrayList11 = new ArrayList(kClassArr2.length);
                for (KClass kClass : kClassArr2) {
                    arrayList11.add((ReferenceOr) function1.invoke(kClass));
                }
                boolean zIsEmpty = arrayList11.isEmpty();
                list6 = arrayList11;
                if (zIsEmpty) {
                    list6 = null;
                }
                if (list6 == null) {
                    list6 = list4;
                }
            }
        }
        ArrayList arrayList12 = new ArrayList();
        for (Object obj7 : list) {
            if (obj7 instanceof JsonSchema.Not) {
                arrayList12.add(obj7);
            }
        }
        JsonSchema.Not not = (JsonSchema.Not) ((Annotation) CollectionsKt.firstOrNull((List) arrayList12));
        ReferenceOr referenceOr3 = not != null ? (ReferenceOr) function1.invoke(Reflection.getOrCreateKotlinClass(not.value())) : null;
        ArrayList arrayList13 = new ArrayList();
        for (Object obj8 : list) {
            if (obj8 instanceof JsonSchema.AdditionalPropertiesRef) {
                arrayList13.add(obj8);
            }
        }
        JsonSchema.AdditionalPropertiesRef additionalPropertiesRef = (JsonSchema.AdditionalPropertiesRef) ((Annotation) CollectionsKt.firstOrNull((List) arrayList13));
        if (additionalPropertiesRef != null) {
            additionalPropertiesM1733boximpl = AdditionalProperties.PSchema.m1740boximpl(AdditionalProperties.PSchema.m1741constructorimpl((ReferenceOr) function1.invoke(Reflection.getOrCreateKotlinClass(additionalPropertiesRef.value()))));
        } else {
            ArrayList arrayList14 = new ArrayList();
            for (Object obj9 : list) {
                if (obj9 instanceof JsonSchema.AdditionalPropertiesAllowed) {
                    arrayList14.add(obj9);
                }
            }
            if (((JsonSchema.AdditionalPropertiesAllowed) ((Annotation) CollectionsKt.firstOrNull((List) arrayList14))) == null) {
                additionalProperties2 = additionalProperties;
                ArrayList arrayList15 = new ArrayList();
                for (Object obj10 : list) {
                    if (obj10 instanceof JsonSchema.Discriminator) {
                        arrayList15.add(obj10);
                    }
                }
                discriminator = (JsonSchema.Discriminator) ((Annotation) CollectionsKt.firstOrNull((List) arrayList15));
                if (discriminator == null) {
                    String strProperty = discriminator.property();
                    JsonSchema.Discriminator.Mapping[] mappingArrMapping = discriminator.mapping();
                    int iMapCapacity = MapsKt__MapsKt.mapCapacity(mappingArrMapping.length);
                    if (iMapCapacity < 16) {
                        iMapCapacity = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
                    int length2 = mappingArrMapping.length;
                    int i2 = 0;
                    while (i2 < length2) {
                        JsonSchema.Discriminator.Mapping mapping = mappingArrMapping[i2];
                        linkedHashMap.put(mapping.key(), "#/components/schemas/" + JsonSchemaInference_jvmKt.typeName(mapping));
                        i2++;
                        mappingArrMapping = mappingArrMapping;
                    }
                    jsonSchemaDiscriminator2 = new JsonSchemaDiscriminator(strProperty, linkedHashMap);
                } else {
                    jsonSchemaDiscriminator2 = jsonSchemaDiscriminator;
                }
                ArrayList arrayList16 = new ArrayList();
                for (Object obj11 : list) {
                    if (obj11 instanceof JsonSchema.ReadOnly) {
                        arrayList16.add(obj11);
                    }
                }
                Boolean bool = ((JsonSchema.ReadOnly) ((Annotation) CollectionsKt.firstOrNull((List) arrayList16))) == null ? Boolean.TRUE : null;
                ArrayList arrayList17 = new ArrayList();
                for (Object obj12 : list) {
                    if (obj12 instanceof JsonSchema.WriteOnly) {
                        arrayList17.add(obj12);
                    }
                }
                Boolean bool2 = ((JsonSchema.WriteOnly) ((Annotation) CollectionsKt.firstOrNull((List) arrayList17))) == null ? Boolean.TRUE : null;
                ArrayList arrayList18 = new ArrayList();
                for (Object obj13 : list) {
                    if (obj13 instanceof JsonSchema.DeprecatedSchema) {
                        arrayList18.add(obj13);
                    }
                }
                Boolean bool3 = ((JsonSchema.DeprecatedSchema) ((Annotation) CollectionsKt.firstOrNull((List) arrayList18))) == null ? Boolean.TRUE : null;
                ArrayList arrayList19 = new ArrayList();
                for (Object obj14 : list) {
                    if (obj14 instanceof JsonSchema.MaxProperties) {
                        arrayList19.add(obj14);
                    }
                }
                JsonSchema.MaxProperties maxProperties = (JsonSchema.MaxProperties) ((Annotation) CollectionsKt.firstOrNull((List) arrayList19));
                Integer numValueOf = maxProperties == null ? Integer.valueOf(maxProperties.value()) : null;
                ArrayList arrayList20 = new ArrayList();
                for (Object obj15 : list) {
                    if (obj15 instanceof JsonSchema.MinProperties) {
                        arrayList20.add(obj15);
                    }
                }
                JsonSchema.MinProperties minProperties = (JsonSchema.MinProperties) ((Annotation) CollectionsKt.firstOrNull((List) arrayList20));
                Integer numValueOf2 = minProperties == null ? Integer.valueOf(minProperties.value()) : null;
                ArrayList arrayList21 = new ArrayList();
                for (Object obj16 : list) {
                    if (obj16 instanceof JsonSchema.Default) {
                        arrayList21.add(obj16);
                    }
                }
                JsonSchema.Default r1 = (JsonSchema.Default) ((Annotation) CollectionsKt.firstOrNull((List) arrayList21));
                GenericElement genericElementJsonSchemaFromAnnotations$parseJsonLiteralToGenericElement2 = (r1 != null || (strValue3 = r1.value()) == null) ? null : jsonSchemaFromAnnotations$parseJsonLiteralToGenericElement(strValue3);
                ArrayList arrayList22 = new ArrayList();
                for (Object obj17 : list) {
                    if (obj17 instanceof JsonSchema.Format) {
                        arrayList22.add(obj17);
                    }
                }
                JsonSchema.Format format = (JsonSchema.Format) ((Annotation) CollectionsKt.firstOrNull((List) arrayList22));
                String str5 = (format != null || (strValue2 = format.value()) == null) ? str2 : strValue2;
                ArrayList arrayList23 = new ArrayList();
                for (Object obj18 : list) {
                    if (obj18 instanceof JsonSchema.ItemsRef) {
                        arrayList23.add(obj18);
                    }
                }
                JsonSchema.ItemsRef itemsRef = (JsonSchema.ItemsRef) ((Annotation) CollectionsKt.firstOrNull((List) arrayList23));
                ReferenceOr<JsonSchema> referenceOr4 = (itemsRef != null || (referenceOr2 = (ReferenceOr) function1.invoke(Reflection.getOrCreateKotlinClass(itemsRef.value()))) == null) ? referenceOr : referenceOr2;
                ArrayList arrayList24 = new ArrayList();
                for (Object obj19 : list) {
                    if (obj19 instanceof JsonSchema.PrefixItemsRef) {
                        arrayList24.add(obj19);
                    }
                }
                prefixItemsRef = (JsonSchema.PrefixItemsRef) ((Annotation) CollectionsKt.firstOrNull((List) arrayList24));
                if (prefixItemsRef == null) {
                    Class<?>[] clsArrValue2 = prefixItemsRef.value();
                    ReflectionFactory reflectionFactory2 = Reflection.factory;
                    int length3 = clsArrValue2.length;
                    if (length3 == 0) {
                        kClassArr = Reflection.EMPTY_K_CLASS_ARRAY;
                    } else {
                        KClass[] kClassArr4 = new KClass[length3];
                        for (int i3 = 0; i3 < length3; i3++) {
                            kClassArr4[i3] = Reflection.getOrCreateKotlinClass(clsArrValue2[i3]);
                        }
                        kClassArr = kClassArr4;
                    }
                    if (kClassArr != null) {
                        ArrayList arrayList25 = new ArrayList(kClassArr.length);
                        int length4 = kClassArr.length;
                        int i4 = 0;
                        while (i4 < length4) {
                            KClass[] kClassArr5 = kClassArr;
                            arrayList25.add((ReferenceOr) function1.invoke(kClassArr5[i4]));
                            i4++;
                            kClassArr = kClassArr5;
                        }
                        arrayList2 = !arrayList25.isEmpty() ? arrayList25 : null;
                    }
                }
                ArrayList arrayList26 = new ArrayList();
                for (Object obj20 : list) {
                    if (obj20 instanceof JsonSchema.Maximum) {
                        arrayList26.add(obj20);
                    }
                }
                maximum = (JsonSchema.Maximum) ((Annotation) CollectionsKt.firstOrNull((List) arrayList26));
                if (maximum == null) {
                    dValueOf = null;
                } else {
                    if (maximum.exclusive()) {
                        maximum = null;
                    }
                    if (maximum != null) {
                        dValueOf = Double.valueOf(maximum.value());
                    }
                }
                ArrayList arrayList27 = new ArrayList();
                for (Object obj21 : list) {
                    if (obj21 instanceof JsonSchema.Maximum) {
                        arrayList27.add(obj21);
                    }
                }
                maximum2 = (JsonSchema.Maximum) ((Annotation) CollectionsKt.firstOrNull((List) arrayList27));
                if (maximum2 == null) {
                    dValueOf2 = null;
                } else {
                    if (!maximum2.exclusive()) {
                        maximum2 = null;
                    }
                    if (maximum2 != null) {
                        dValueOf2 = Double.valueOf(maximum2.value());
                    }
                }
                ArrayList arrayList28 = new ArrayList();
                for (Object obj22 : list) {
                    if (obj22 instanceof JsonSchema.Minimum) {
                        arrayList28.add(obj22);
                    }
                }
                minimum = (JsonSchema.Minimum) ((Annotation) CollectionsKt.firstOrNull((List) arrayList28));
                if (minimum == null) {
                    dValueOf3 = null;
                } else {
                    if (minimum.exclusive()) {
                        minimum = null;
                    }
                    if (minimum != null) {
                        dValueOf3 = Double.valueOf(minimum.value());
                    }
                }
                ArrayList arrayList29 = new ArrayList();
                for (Object obj23 : list) {
                    if (obj23 instanceof JsonSchema.Minimum) {
                        arrayList29.add(obj23);
                    }
                }
                minimum2 = (JsonSchema.Minimum) ((Annotation) CollectionsKt.firstOrNull((List) arrayList29));
                if (minimum2 == null) {
                    dValueOf4 = null;
                } else {
                    if (!minimum2.exclusive()) {
                        minimum2 = null;
                    }
                    if (minimum2 != null) {
                        dValueOf4 = Double.valueOf(minimum2.value());
                    }
                }
                ArrayList arrayList30 = new ArrayList();
                for (Object obj24 : list) {
                    if (obj24 instanceof JsonSchema.MaxLength) {
                        arrayList30.add(obj24);
                    }
                }
                JsonSchema.MaxLength maxLength = (JsonSchema.MaxLength) ((Annotation) CollectionsKt.firstOrNull((List) arrayList30));
                Integer numValueOf3 = maxLength == null ? Integer.valueOf(maxLength.value()) : null;
                ArrayList arrayList31 = new ArrayList();
                for (Object obj25 : list) {
                    if (obj25 instanceof JsonSchema.MinLength) {
                        arrayList31.add(obj25);
                    }
                }
                JsonSchema.MinLength minLength = (JsonSchema.MinLength) ((Annotation) CollectionsKt.firstOrNull((List) arrayList31));
                Integer numValueOf4 = minLength == null ? Integer.valueOf(minLength.value()) : null;
                ArrayList arrayList32 = new ArrayList();
                for (Object obj26 : list) {
                    if (obj26 instanceof JsonSchema.Pattern) {
                        arrayList32.add(obj26);
                    }
                }
                JsonSchema.Pattern pattern = (JsonSchema.Pattern) ((Annotation) CollectionsKt.firstOrNull((List) arrayList32));
                String strValue6 = pattern == null ? pattern.value() : null;
                ArrayList arrayList33 = new ArrayList();
                for (Object obj27 : list) {
                    if (obj27 instanceof JsonSchema.MaxItems) {
                        arrayList33.add(obj27);
                    }
                }
                JsonSchema.MaxItems maxItems = (JsonSchema.MaxItems) ((Annotation) CollectionsKt.firstOrNull((List) arrayList33));
                Integer numValueOf5 = maxItems == null ? Integer.valueOf(maxItems.value()) : null;
                ArrayList arrayList34 = new ArrayList();
                for (Object obj28 : list) {
                    if (obj28 instanceof JsonSchema.MinItems) {
                        arrayList34.add(obj28);
                    }
                }
                JsonSchema.MinItems minItems = (JsonSchema.MinItems) ((Annotation) CollectionsKt.firstOrNull((List) arrayList34));
                Integer numValueOf6 = minItems == null ? Integer.valueOf(minItems.value()) : null;
                ArrayList arrayList35 = new ArrayList();
                for (Object obj29 : list) {
                    if (obj29 instanceof JsonSchema.UniqueItems) {
                        arrayList35.add(obj29);
                    }
                }
                Boolean bool4 = ((JsonSchema.UniqueItems) ((Annotation) CollectionsKt.firstOrNull((List) arrayList35))) == null ? Boolean.TRUE : null;
                ArrayList arrayList36 = new ArrayList();
                for (Object obj30 : list) {
                    if (obj30 instanceof JsonSchema.Enum) {
                        arrayList36.add(obj30);
                    }
                }
                r0 = (JsonSchema.Enum) ((Annotation) CollectionsKt.firstOrNull((List) arrayList36));
                if (r0 != null || (strArrValue3 = r0.value()) == null) {
                    list7 = list3;
                } else {
                    ArrayList arrayList37 = new ArrayList(strArrValue3.length);
                    for (String str6 : strArrValue3) {
                        arrayList37.add(jsonSchemaFromAnnotations$parseJsonLiteralOrUseString(str6));
                    }
                    if (arrayList37.isEmpty()) {
                        arrayList37 = null;
                    }
                    if (arrayList37 != null) {
                        list7 = arrayList37;
                    }
                }
                ArrayList arrayList38 = new ArrayList();
                for (Object obj31 : list) {
                    if (obj31 instanceof JsonSchema.Const) {
                        arrayList38.add(obj31);
                    }
                }
                JsonSchema.Const r02 = (JsonSchema.Const) ((Annotation) CollectionsKt.firstOrNull((List) arrayList38));
                GenericElement genericElement3 = (r02 != null || (strValue = r02.value()) == null || (genericElementJsonSchemaFromAnnotations$parseJsonLiteralToGenericElement = jsonSchemaFromAnnotations$parseJsonLiteralToGenericElement(strValue)) == null) ? genericElement : genericElementJsonSchemaFromAnnotations$parseJsonLiteralToGenericElement;
                ArrayList arrayList39 = new ArrayList();
                for (Object obj32 : list) {
                    if (obj32 instanceof JsonSchema.MultipleOf) {
                        arrayList39.add(obj32);
                    }
                }
                JsonSchema.MultipleOf multipleOf = (JsonSchema.MultipleOf) ((Annotation) CollectionsKt.firstOrNull((List) arrayList39));
                Double dValueOf5 = multipleOf == null ? Double.valueOf(multipleOf.value()) : null;
                ArrayList arrayList40 = new ArrayList();
                for (Object obj33 : list) {
                    if (obj33 instanceof JsonSchema.Id) {
                        arrayList40.add(obj33);
                    }
                }
                JsonSchema.Id id = (JsonSchema.Id) ((Annotation) CollectionsKt.firstOrNull((List) arrayList40));
                String strValue7 = id == null ? id.value() : null;
                ArrayList arrayList41 = new ArrayList();
                for (Object obj34 : list) {
                    if (obj34 instanceof JsonSchema.Anchor) {
                        arrayList41.add(obj34);
                    }
                }
                JsonSchema.Anchor anchor2 = (JsonSchema.Anchor) ((Annotation) CollectionsKt.firstOrNull((List) arrayList41));
                String strValue8 = anchor2 == null ? anchor2.value() : null;
                ArrayList arrayList42 = new ArrayList();
                for (Object obj35 : list) {
                    if (obj35 instanceof JsonSchema.Anchor) {
                        arrayList42.add(obj35);
                    }
                }
                anchor = (JsonSchema.Anchor) ((Annotation) CollectionsKt.firstOrNull((List) arrayList42));
                if (anchor == null) {
                    boolean zDynamic = anchor.dynamic();
                    boolValueOf = zDynamic ? Boolean.valueOf(zDynamic) : null;
                }
                ArrayList arrayList43 = new ArrayList();
                for (Object obj36 : list) {
                    if (obj36 instanceof JsonSchema.Example) {
                        arrayList43.add(obj36);
                    }
                }
                example = (JsonSchema.Example) ((Annotation) CollectionsKt.firstOrNull((List) arrayList43));
                if (example != null || (strArrValue2 = example.value()) == null) {
                    genericElement2 = null;
                } else {
                    ArrayList arrayList44 = new ArrayList(strArrValue2.length);
                    for (String str7 : strArrValue2) {
                        arrayList44.add(jsonSchemaFromAnnotations$parseJsonLiteralToGenericElement(str7));
                    }
                    if (arrayList44.isEmpty()) {
                        arrayList44 = null;
                    }
                    if (arrayList44 != null) {
                        genericElement2 = (GenericElement) CollectionsKt.singleOrNull(arrayList44);
                    }
                }
                ArrayList arrayList45 = new ArrayList();
                for (Object obj37 : list) {
                    if (obj37 instanceof JsonSchema.Example) {
                        arrayList45.add(obj37);
                    }
                }
                example2 = (JsonSchema.Example) ((Annotation) CollectionsKt.firstOrNull((List) arrayList45));
                if (example2 != null || (strArrValue = example2.value()) == null) {
                    arrayList3 = null;
                } else {
                    ArrayList arrayList46 = new ArrayList(strArrValue.length);
                    for (String str8 : strArrValue) {
                        arrayList46.add(jsonSchemaFromAnnotations$parseJsonLiteralToGenericElement(str8));
                    }
                    if (arrayList46.isEmpty()) {
                        arrayList46 = null;
                    }
                    if (arrayList46 != null && arrayList46.size() > 1) {
                        arrayList3 = arrayList46;
                    }
                }
                return new JsonSchema(schemaType2, str3, strValue5, list5, (List) null, list6, referenceOr3, arrayList, map, additionalProperties2, jsonSchemaDiscriminator2, bool, bool2, (Xml) null, (ExternalDocs) null, genericElement2, arrayList3, bool3, numValueOf, numValueOf2, genericElementJsonSchemaFromAnnotations$parseJsonLiteralToGenericElement2, str5, referenceOr4, arrayList2, dValueOf, dValueOf2, dValueOf3, dValueOf4, numValueOf3, numValueOf4, strValue6, numValueOf5, numValueOf6, bool4, list7, genericElement3, dValueOf5, strValue7, strValue8, boolValueOf, 24592, 0, (DefaultConstructorMarker) null);
            }
            additionalPropertiesM1733boximpl = AdditionalProperties.Allowed.m1733boximpl(AdditionalProperties.Allowed.m1734constructorimpl(true));
        }
        additionalProperties2 = additionalPropertiesM1733boximpl;
        ArrayList arrayList152 = new ArrayList();
        while (r13.hasNext()) {
        }
        discriminator = (JsonSchema.Discriminator) ((Annotation) CollectionsKt.firstOrNull((List) arrayList152));
        if (discriminator == null) {
        }
        ArrayList arrayList162 = new ArrayList();
        while (r2.hasNext()) {
        }
        if (((JsonSchema.ReadOnly) ((Annotation) CollectionsKt.firstOrNull((List) arrayList162))) == null) {
        }
        ArrayList arrayList172 = new ArrayList();
        while (r2.hasNext()) {
        }
        if (((JsonSchema.WriteOnly) ((Annotation) CollectionsKt.firstOrNull((List) arrayList172))) == null) {
        }
        ArrayList arrayList182 = new ArrayList();
        while (r2.hasNext()) {
        }
        if (((JsonSchema.DeprecatedSchema) ((Annotation) CollectionsKt.firstOrNull((List) arrayList182))) == null) {
        }
        ArrayList arrayList192 = new ArrayList();
        while (r2.hasNext()) {
        }
        JsonSchema.MaxProperties maxProperties2 = (JsonSchema.MaxProperties) ((Annotation) CollectionsKt.firstOrNull((List) arrayList192));
        if (maxProperties2 == null) {
        }
        ArrayList arrayList202 = new ArrayList();
        while (r2.hasNext()) {
        }
        JsonSchema.MinProperties minProperties2 = (JsonSchema.MinProperties) ((Annotation) CollectionsKt.firstOrNull((List) arrayList202));
        if (minProperties2 == null) {
        }
        ArrayList arrayList212 = new ArrayList();
        while (r2.hasNext()) {
        }
        JsonSchema.Default r12 = (JsonSchema.Default) ((Annotation) CollectionsKt.firstOrNull((List) arrayList212));
        if (r12 != null) {
        }
        ArrayList arrayList222 = new ArrayList();
        while (r2.hasNext()) {
        }
        JsonSchema.Format format2 = (JsonSchema.Format) ((Annotation) CollectionsKt.firstOrNull((List) arrayList222));
        if (format2 != null) {
        }
        ArrayList arrayList232 = new ArrayList();
        while (r2.hasNext()) {
        }
        JsonSchema.ItemsRef itemsRef2 = (JsonSchema.ItemsRef) ((Annotation) CollectionsKt.firstOrNull((List) arrayList232));
        if (itemsRef2 != null) {
        }
        ArrayList arrayList242 = new ArrayList();
        while (r2.hasNext()) {
        }
        prefixItemsRef = (JsonSchema.PrefixItemsRef) ((Annotation) CollectionsKt.firstOrNull((List) arrayList242));
        if (prefixItemsRef == null) {
        }
        ArrayList arrayList262 = new ArrayList();
        while (r1.hasNext()) {
        }
        maximum = (JsonSchema.Maximum) ((Annotation) CollectionsKt.firstOrNull((List) arrayList262));
        if (maximum == null) {
        }
        ArrayList arrayList272 = new ArrayList();
        while (r1.hasNext()) {
        }
        maximum2 = (JsonSchema.Maximum) ((Annotation) CollectionsKt.firstOrNull((List) arrayList272));
        if (maximum2 == null) {
        }
        ArrayList arrayList282 = new ArrayList();
        while (r1.hasNext()) {
        }
        minimum = (JsonSchema.Minimum) ((Annotation) CollectionsKt.firstOrNull((List) arrayList282));
        if (minimum == null) {
        }
        ArrayList arrayList292 = new ArrayList();
        while (r1.hasNext()) {
        }
        minimum2 = (JsonSchema.Minimum) ((Annotation) CollectionsKt.firstOrNull((List) arrayList292));
        if (minimum2 == null) {
        }
        ArrayList arrayList302 = new ArrayList();
        while (r1.hasNext()) {
        }
        JsonSchema.MaxLength maxLength2 = (JsonSchema.MaxLength) ((Annotation) CollectionsKt.firstOrNull((List) arrayList302));
        if (maxLength2 == null) {
        }
        ArrayList arrayList312 = new ArrayList();
        while (r1.hasNext()) {
        }
        JsonSchema.MinLength minLength2 = (JsonSchema.MinLength) ((Annotation) CollectionsKt.firstOrNull((List) arrayList312));
        if (minLength2 == null) {
        }
        ArrayList arrayList322 = new ArrayList();
        while (r1.hasNext()) {
        }
        JsonSchema.Pattern pattern2 = (JsonSchema.Pattern) ((Annotation) CollectionsKt.firstOrNull((List) arrayList322));
        if (pattern2 == null) {
        }
        ArrayList arrayList332 = new ArrayList();
        while (r1.hasNext()) {
        }
        JsonSchema.MaxItems maxItems2 = (JsonSchema.MaxItems) ((Annotation) CollectionsKt.firstOrNull((List) arrayList332));
        if (maxItems2 == null) {
        }
        ArrayList arrayList342 = new ArrayList();
        while (r1.hasNext()) {
        }
        JsonSchema.MinItems minItems2 = (JsonSchema.MinItems) ((Annotation) CollectionsKt.firstOrNull((List) arrayList342));
        if (minItems2 == null) {
        }
        ArrayList arrayList352 = new ArrayList();
        while (r1.hasNext()) {
        }
        if (((JsonSchema.UniqueItems) ((Annotation) CollectionsKt.firstOrNull((List) arrayList352))) == null) {
        }
        ArrayList arrayList362 = new ArrayList();
        while (r1.hasNext()) {
        }
        r0 = (JsonSchema.Enum) ((Annotation) CollectionsKt.firstOrNull((List) arrayList362));
        if (r0 != null) {
            list7 = list3;
        }
        ArrayList arrayList382 = new ArrayList();
        while (r1.hasNext()) {
        }
        JsonSchema.Const r022 = (JsonSchema.Const) ((Annotation) CollectionsKt.firstOrNull((List) arrayList382));
        if (r022 != null) {
        }
        ArrayList arrayList392 = new ArrayList();
        while (r1.hasNext()) {
        }
        JsonSchema.MultipleOf multipleOf2 = (JsonSchema.MultipleOf) ((Annotation) CollectionsKt.firstOrNull((List) arrayList392));
        if (multipleOf2 == null) {
        }
        ArrayList arrayList402 = new ArrayList();
        while (r1.hasNext()) {
        }
        JsonSchema.Id id2 = (JsonSchema.Id) ((Annotation) CollectionsKt.firstOrNull((List) arrayList402));
        if (id2 == null) {
        }
        ArrayList arrayList412 = new ArrayList();
        while (r1.hasNext()) {
        }
        JsonSchema.Anchor anchor22 = (JsonSchema.Anchor) ((Annotation) CollectionsKt.firstOrNull((List) arrayList412));
        if (anchor22 == null) {
        }
        ArrayList arrayList422 = new ArrayList();
        while (r1.hasNext()) {
        }
        anchor = (JsonSchema.Anchor) ((Annotation) CollectionsKt.firstOrNull((List) arrayList422));
        if (anchor == null) {
        }
        ArrayList arrayList432 = new ArrayList();
        while (r1.hasNext()) {
        }
        example = (JsonSchema.Example) ((Annotation) CollectionsKt.firstOrNull((List) arrayList432));
        if (example != null) {
            genericElement2 = null;
        }
        ArrayList arrayList452 = new ArrayList();
        while (r1.hasNext()) {
        }
        example2 = (JsonSchema.Example) ((Annotation) CollectionsKt.firstOrNull((List) arrayList452));
        if (example2 != null) {
            arrayList3 = null;
        }
        return new JsonSchema(schemaType2, str3, strValue5, list5, (List) null, list6, referenceOr3, arrayList, map, additionalProperties2, jsonSchemaDiscriminator2, bool, bool2, (Xml) null, (ExternalDocs) null, genericElement2, arrayList3, bool3, numValueOf, numValueOf2, genericElementJsonSchemaFromAnnotations$parseJsonLiteralToGenericElement2, str5, referenceOr4, arrayList2, dValueOf, dValueOf2, dValueOf3, dValueOf4, numValueOf3, numValueOf4, strValue6, numValueOf5, numValueOf6, bool4, list7, genericElement3, dValueOf5, strValue7, strValue8, boolValueOf, 24592, 0, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ JsonSchema jsonSchemaFromAnnotations$default(List list, Function1 function1, JsonSchema.SchemaType schemaType, String str, List list2, ReferenceOr referenceOr, Map map, AdditionalProperties additionalProperties, List list3, GenericElement genericElement, String str2, JsonSchemaDiscriminator jsonSchemaDiscriminator, List list4, int i, Object obj) {
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            list2 = null;
        }
        if ((i & 32) != 0) {
            referenceOr = null;
        }
        if ((i & 64) != 0) {
            map = null;
        }
        if ((i & 128) != 0) {
            additionalProperties = null;
        }
        if ((i & 256) != 0) {
            list3 = null;
        }
        if ((i & 512) != 0) {
            genericElement = null;
        }
        if ((i & 1024) != 0) {
            str2 = null;
        }
        if ((i & 2048) != 0) {
            jsonSchemaDiscriminator = null;
        }
        if ((i & 4096) != 0) {
            list4 = null;
        }
        return jsonSchemaFromAnnotations(list, function1, schemaType, str, list2, referenceOr, map, additionalProperties, list3, genericElement, str2, jsonSchemaDiscriminator, list4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final GenericElement jsonSchemaFromAnnotations$parseJsonLiteralOrUseString(String str) {
        try {
            Json.Default r0 = Json.Default;
            return new JsonGenericElement(r0.parseToJsonElement(str), r0, JsonElement.INSTANCE.serializer());
        } catch (Exception unused) {
            if (str instanceof GenericElement) {
                return (GenericElement) str;
            }
            return str != 0 ? new GenericElementString(str, null, 2, null) : new GenericElementWrapper(str, StringSerializer.INSTANCE);
        }
    }

    private static final GenericElement jsonSchemaFromAnnotations$parseJsonLiteralToGenericElement(String str) {
        Json.Default r0 = Json.Default;
        return new JsonGenericElement(r0.parseToJsonElement(str), r0, JsonElement.INSTANCE.serializer());
    }

    private static final ReferenceOr<JsonSchema> jsonSchemaFromAnnotations$refFromString(String str) {
        String string = StringsKt.trim(str).toString();
        return (StringsKt__StringsJVMKt.startsWith(string, "#/", false) || StringsKt__StringsJVMKt.startsWith(string, "http://", false) || StringsKt__StringsJVMKt.startsWith(string, "https://", false)) ? new ReferenceOr.Reference(string, false, 2, null) : ReferenceOr.Companion.schema$default(ReferenceOr.INSTANCE, string, false, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final JsonSchema wrapIfNullable(JsonSchema jsonSchema, boolean z) {
        jsonSchema.getClass();
        if (z) {
            JsonSchema.SchemaType type = jsonSchema.getType();
            if (type instanceof JsonType) {
                return jsonSchema.copy(((-265) & 1) != 0 ? jsonSchema.type : wrapIfNullable((JsonType) type, true), ((-265) & 2) != 0 ? jsonSchema.title : null, ((-265) & 4) != 0 ? jsonSchema.description : null, ((-265) & 8) != 0 ? jsonSchema.required : null, ((-265) & 16) != 0 ? jsonSchema.allOf : null, ((-265) & 32) != 0 ? jsonSchema.oneOf : null, ((-265) & 64) != 0 ? jsonSchema.not : null, ((-265) & 128) != 0 ? jsonSchema.anyOf : null, ((-265) & 256) != 0 ? jsonSchema.properties : null, ((-265) & 512) != 0 ? jsonSchema.additionalProperties : null, ((-265) & 1024) != 0 ? jsonSchema.discriminator : null, ((-265) & 2048) != 0 ? jsonSchema.readOnly : null, ((-265) & 4096) != 0 ? jsonSchema.writeOnly : null, ((-265) & 8192) != 0 ? jsonSchema.xml : null, ((-265) & 16384) != 0 ? jsonSchema.externalDocs : null, ((-265) & 32768) != 0 ? jsonSchema.example : null, ((-265) & 65536) != 0 ? jsonSchema.examples : null, ((-265) & 131072) != 0 ? jsonSchema.deprecated : null, ((-265) & 262144) != 0 ? jsonSchema.maxProperties : null, ((-265) & 524288) != 0 ? jsonSchema.minProperties : null, ((-265) & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 ? jsonSchema.default : null, ((-265) & 2097152) != 0 ? jsonSchema.format : null, ((-265) & 4194304) != 0 ? jsonSchema.items : null, ((-265) & 8388608) != 0 ? jsonSchema.prefixItems : null, ((-265) & 16777216) != 0 ? jsonSchema.maximum : null, ((-265) & 33554432) != 0 ? jsonSchema.exclusiveMaximum : null, ((-265) & 67108864) != 0 ? jsonSchema.minimum : null, ((-265) & 134217728) != 0 ? jsonSchema.exclusiveMinimum : null, ((-265) & WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE) != 0 ? jsonSchema.maxLength : null, ((-265) & 536870912) != 0 ? jsonSchema.minLength : null, ((-265) & 1073741824) != 0 ? jsonSchema.pattern : null, ((-265) & Integer.MIN_VALUE) != 0 ? jsonSchema.maxItems : null, (255 & 1) != 0 ? jsonSchema.minItems : null, (255 & 2) != 0 ? jsonSchema.uniqueItems : null, (255 & 4) != 0 ? jsonSchema.enum : null, (255 & 8) != 0 ? jsonSchema.const : null, (255 & 16) != 0 ? jsonSchema.multipleOf : null, (255 & 32) != 0 ? jsonSchema.id : null, (255 & 64) != 0 ? jsonSchema.anchor : null, (255 & 128) != 0 ? jsonSchema.dynamicAnchor : null);
            }
            if (!(type instanceof JsonSchema.SchemaType.AnyOf)) {
                if (type != null) {
                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
                String str = null;
                String str2 = null;
                List list = null;
                List list2 = null;
                List list3 = null;
                ReferenceOr referenceOr = null;
                List list4 = null;
                Map map = null;
                AdditionalProperties additionalProperties = null;
                JsonSchemaDiscriminator jsonSchemaDiscriminator = null;
                Boolean bool = null;
                Boolean bool2 = null;
                Xml xml = null;
                ExternalDocs externalDocs = null;
                GenericElement genericElement = null;
                List list5 = null;
                Boolean bool3 = null;
                Integer num = null;
                Integer num2 = null;
                GenericElement genericElement2 = null;
                String str3 = null;
                ReferenceOr referenceOr2 = null;
                List list6 = null;
                Double d = null;
                Double d2 = null;
                Double d3 = null;
                Double d4 = null;
                Integer num3 = null;
                Integer num4 = null;
                String str4 = null;
                Integer num5 = null;
                Integer num6 = null;
                Boolean bool4 = null;
                List list7 = null;
                GenericElement genericElement3 = null;
                Double d5 = null;
                String str5 = null;
                String str6 = null;
                Boolean bool5 = null;
                int i = -2;
                int i2 = -33;
                return new JsonSchema((JsonSchema.SchemaType) null, (String) null, str, (List) (0 == true ? 1 : 0), list, CollectionsKt__IterablesKt.listOf((Object[]) new ReferenceOr.Value[]{ReferenceOr.Value.m1792boximpl(ReferenceOr.Value.m1793constructorimpl(jsonSchema)), ReferenceOr.Value.m1792boximpl(ReferenceOr.Value.m1793constructorimpl(new JsonSchema(JsonType.NULL, str, str2, list, list2, list3, referenceOr, list4, map, additionalProperties, jsonSchemaDiscriminator, bool, bool2, xml, externalDocs, genericElement, list5, bool3, num, num2, genericElement2, str3, referenceOr2, list6, d, d2, d3, d4, num3, num4, str4, num5, num6, bool4, list7, genericElement3, d5, str5, str6, bool5, i, 255, (DefaultConstructorMarker) null)))}), (ReferenceOr) (0 == true ? 1 : 0), (List) (0 == true ? 1 : 0), (Map) (0 == true ? 1 : 0), (AdditionalProperties) (0 == true ? 1 : 0), (JsonSchemaDiscriminator) (0 == true ? 1 : 0), (Boolean) (0 == true ? 1 : 0), bool, (Xml) (0 == true ? 1 : 0), (ExternalDocs) (0 == true ? 1 : 0), (GenericElement) (0 == true ? 1 : 0), (List) (0 == true ? 1 : 0), (Boolean) (0 == true ? 1 : 0), (Integer) (0 == true ? 1 : 0), num, (GenericElement) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (ReferenceOr) (0 == true ? 1 : 0), (List) (0 == true ? 1 : 0), (Double) (0 == true ? 1 : 0), d, d2, d3, (Integer) (0 == true ? 1 : 0), num3, (String) (0 == true ? 1 : 0), (Integer) (0 == true ? 1 : 0), num5, (Boolean) (0 == true ? 1 : 0), (List) (0 == true ? 1 : 0), (GenericElement) (0 == true ? 1 : 0), (Double) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), str5, (Boolean) (0 == true ? 1 : 0), i2, 255, (DefaultConstructorMarker) null);
            }
            JsonSchema.SchemaType.AnyOf anyOf = (JsonSchema.SchemaType.AnyOf) type;
            List<JsonType> types = anyOf.getTypes();
            JsonType jsonType = JsonType.NULL;
            if (!types.contains(jsonType)) {
                return jsonSchema.copy(((-265) & 1) != 0 ? jsonSchema.type : new JsonSchema.SchemaType.AnyOf(CollectionsKt.plus(jsonType, anyOf.getTypes())), ((-265) & 2) != 0 ? jsonSchema.title : null, ((-265) & 4) != 0 ? jsonSchema.description : null, ((-265) & 8) != 0 ? jsonSchema.required : null, ((-265) & 16) != 0 ? jsonSchema.allOf : null, ((-265) & 32) != 0 ? jsonSchema.oneOf : null, ((-265) & 64) != 0 ? jsonSchema.not : null, ((-265) & 128) != 0 ? jsonSchema.anyOf : null, ((-265) & 256) != 0 ? jsonSchema.properties : null, ((-265) & 512) != 0 ? jsonSchema.additionalProperties : null, ((-265) & 1024) != 0 ? jsonSchema.discriminator : null, ((-265) & 2048) != 0 ? jsonSchema.readOnly : null, ((-265) & 4096) != 0 ? jsonSchema.writeOnly : null, ((-265) & 8192) != 0 ? jsonSchema.xml : null, ((-265) & 16384) != 0 ? jsonSchema.externalDocs : null, ((-265) & 32768) != 0 ? jsonSchema.example : null, ((-265) & 65536) != 0 ? jsonSchema.examples : null, ((-265) & 131072) != 0 ? jsonSchema.deprecated : null, ((-265) & 262144) != 0 ? jsonSchema.maxProperties : null, ((-265) & 524288) != 0 ? jsonSchema.minProperties : null, ((-265) & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 ? jsonSchema.default : null, ((-265) & 2097152) != 0 ? jsonSchema.format : null, ((-265) & 4194304) != 0 ? jsonSchema.items : null, ((-265) & 8388608) != 0 ? jsonSchema.prefixItems : null, ((-265) & 16777216) != 0 ? jsonSchema.maximum : null, ((-265) & 33554432) != 0 ? jsonSchema.exclusiveMaximum : null, ((-265) & 67108864) != 0 ? jsonSchema.minimum : null, ((-265) & 134217728) != 0 ? jsonSchema.exclusiveMinimum : null, ((-265) & WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE) != 0 ? jsonSchema.maxLength : null, ((-265) & 536870912) != 0 ? jsonSchema.minLength : null, ((-265) & 1073741824) != 0 ? jsonSchema.pattern : null, ((-265) & Integer.MIN_VALUE) != 0 ? jsonSchema.maxItems : null, (255 & 1) != 0 ? jsonSchema.minItems : null, (255 & 2) != 0 ? jsonSchema.uniqueItems : null, (255 & 4) != 0 ? jsonSchema.enum : null, (255 & 8) != 0 ? jsonSchema.const : null, (255 & 16) != 0 ? jsonSchema.multipleOf : null, (255 & 32) != 0 ? jsonSchema.id : null, (255 & 64) != 0 ? jsonSchema.anchor : null, (255 & 128) != 0 ? jsonSchema.dynamicAnchor : null);
            }
        }
        return jsonSchema;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ReferenceOr<JsonSchema> wrapIfNullable(ReferenceOr<JsonSchema> referenceOr, boolean z) {
        referenceOr.getClass();
        if (!z) {
            return referenceOr;
        }
        List list = null;
        Boolean bool = null;
        Integer num = null;
        Double d = null;
        Double d2 = null;
        Double d3 = null;
        Integer num2 = null;
        Integer num3 = null;
        String str = null;
        return ReferenceOr.Value.m1792boximpl(ReferenceOr.Value.m1793constructorimpl(new JsonSchema((JsonSchema.SchemaType) null, (String) null, (String) null, (List) (0 == true ? 1 : 0), list, CollectionsKt__IterablesKt.listOf((Object[]) new ReferenceOr[]{referenceOr, ReferenceOr.Value.m1792boximpl(ReferenceOr.Value.m1793constructorimpl(new JsonSchema(JsonType.NULL, (String) null, (String) null, list, (List) null, (List) null, (ReferenceOr) null, (List) null, (Map) null, (AdditionalProperties) null, (JsonSchemaDiscriminator) null, bool, (Boolean) null, (Xml) null, (ExternalDocs) null, (GenericElement) null, (List) null, (Boolean) null, num, (Integer) null, (GenericElement) null, (String) null, (ReferenceOr) null, (List) null, d, d2, d3, (Double) null, num2, (Integer) null, (String) null, num3, (Integer) null, (Boolean) null, (List) null, (GenericElement) null, (Double) null, str, (String) null, (Boolean) null, -2, 255, (DefaultConstructorMarker) null)))}), (ReferenceOr) (0 == true ? 1 : 0), (List) (0 == true ? 1 : 0), (Map) (0 == true ? 1 : 0), (AdditionalProperties) (0 == true ? 1 : 0), (JsonSchemaDiscriminator) (0 == true ? 1 : 0), (Boolean) (0 == true ? 1 : 0), bool, (Xml) (0 == true ? 1 : 0), (ExternalDocs) (0 == true ? 1 : 0), (GenericElement) (0 == true ? 1 : 0), (List) (0 == true ? 1 : 0), (Boolean) (0 == true ? 1 : 0), (Integer) (0 == true ? 1 : 0), num, (GenericElement) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (ReferenceOr) (0 == true ? 1 : 0), (List) (0 == true ? 1 : 0), (Double) (0 == true ? 1 : 0), d, d2, d3, (Integer) (0 == true ? 1 : 0), num2, (String) (0 == true ? 1 : 0), (Integer) (0 == true ? 1 : 0), num3, (Boolean) (0 == true ? 1 : 0), (List) (0 == true ? 1 : 0), (GenericElement) (0 == true ? 1 : 0), (Double) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), str, (Boolean) (0 == true ? 1 : 0), -33, 255, (DefaultConstructorMarker) null)));
    }

    public static final JsonSchema.SchemaType wrapIfNullable(JsonType jsonType, boolean z) {
        jsonType.getClass();
        return z ? new JsonSchema.SchemaType.AnyOf(CollectionsKt__IterablesKt.listOf((Object[]) new JsonType[]{jsonType, JsonType.NULL})) : jsonType;
    }
}
