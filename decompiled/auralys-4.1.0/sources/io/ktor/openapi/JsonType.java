package io.ktor.openapi;

import io.ktor.openapi.JsonSchema;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u0000 \u00052\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lio/ktor/openapi/JsonType;", "Lio/ktor/openapi/JsonSchema$SchemaType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "ARRAY", "OBJECT", "NUMBER", "BOOLEAN", "INTEGER", "NULL", "STRING", "ktor-openapi-schema"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable(with = JsonSchema.SchemaType.JsonTypeSerializer.class)
/* loaded from: classes.dex */
public final class JsonType implements JsonSchema.SchemaType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ JsonType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final JsonType ARRAY = new JsonType("ARRAY", 0);
    public static final JsonType OBJECT = new JsonType("OBJECT", 1);
    public static final JsonType NUMBER = new JsonType("NUMBER", 2);
    public static final JsonType BOOLEAN = new JsonType("BOOLEAN", 3);
    public static final JsonType INTEGER = new JsonType("INTEGER", 4);
    public static final JsonType NULL = new JsonType("NULL", 5);
    public static final JsonType STRING = new JsonType("STRING", 6);

    private static final /* synthetic */ JsonType[] $values() {
        return new JsonType[]{ARRAY, OBJECT, NUMBER, BOOLEAN, INTEGER, NULL, STRING};
    }

    static {
        JsonType[] jsonTypeArr$values = $values();
        $VALUES = jsonTypeArr$values;
        $ENTRIES = CollectionsKt__IterablesKt.enumEntries(jsonTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private JsonType(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static JsonType valueOf(String str) {
        return (JsonType) Enum.valueOf(JsonType.class, str);
    }

    public static JsonType[] values() {
        return (JsonType[]) $VALUES.clone();
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/ktor/openapi/JsonType$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lio/ktor/openapi/JsonType;", "serializer", "()Lkotlinx/serialization/KSerializer;", "ktor-openapi-schema"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer serializer() {
            return JsonSchema.SchemaType.JsonTypeSerializer.INSTANCE;
        }

        private Companion() {
        }
    }
}
