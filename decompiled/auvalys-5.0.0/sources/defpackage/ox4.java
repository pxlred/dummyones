package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ox4 {
    public static final /* synthetic */ ox4[] X = {new ox4("Verbose", 0), new ox4("Debug", 1), new ox4("Info", 2), new ox4("Warn", 3), new ox4("Error", 4)};

    /* JADX INFO: Fake field, exist only in values array */
    ox4 EF5;

    public static ox4 valueOf(String str) {
        return (ox4) Enum.valueOf(ox4.class, str);
    }

    public static ox4[] values() {
        return (ox4[]) X.clone();
    }
}
