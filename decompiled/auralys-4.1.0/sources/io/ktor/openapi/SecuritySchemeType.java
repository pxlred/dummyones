package io.ktor.openapi;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lio/ktor/openapi/SecuritySchemeType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "API_KEY", "HTTP", "OAUTH2", "OPEN_ID_CONNECT", "ktor-openapi-schema"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
/* loaded from: classes.dex */
public final class SecuritySchemeType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SecuritySchemeType[] $VALUES;
    private static final Lazy $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final SecuritySchemeType API_KEY = new SecuritySchemeType("API_KEY", 0);
    public static final SecuritySchemeType HTTP = new SecuritySchemeType("HTTP", 1);
    public static final SecuritySchemeType OAUTH2 = new SecuritySchemeType("OAUTH2", 2);
    public static final SecuritySchemeType OPEN_ID_CONNECT = new SecuritySchemeType("OPEN_ID_CONNECT", 3);

    private static final /* synthetic */ SecuritySchemeType[] $values() {
        return new SecuritySchemeType[]{API_KEY, HTTP, OAUTH2, OPEN_ID_CONNECT};
    }

    static {
        SecuritySchemeType[] securitySchemeTypeArr$values = $values();
        $VALUES = securitySchemeTypeArr$values;
        $ENTRIES = CollectionsKt__IterablesKt.enumEntries(securitySchemeTypeArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = ResultKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Xml$$ExternalSyntheticLambda0((byte) 25));
    }

    private SecuritySchemeType(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("io.ktor.openapi.SecuritySchemeType", values(), new String[]{"apiKey", "http", "oauth2", "openIdConnect"}, new Annotation[][]{null, null, null, null});
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SecuritySchemeType valueOf(String str) {
        return (SecuritySchemeType) Enum.valueOf(SecuritySchemeType.class, str);
    }

    public static SecuritySchemeType[] values() {
        return (SecuritySchemeType[]) $VALUES.clone();
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/ktor/openapi/SecuritySchemeType$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lio/ktor/openapi/SecuritySchemeType;", "serializer", "()Lkotlinx/serialization/KSerializer;", "ktor-openapi-schema"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) SecuritySchemeType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        private Companion() {
        }
    }
}
