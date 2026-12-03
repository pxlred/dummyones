package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p90 {
    public static final /* synthetic */ p90[] X = {new p90("PRESENT", 0), new p90("ABSENT", 1), new p90("PRESENT_OPTIONAL", 2), new p90("ABSENT_OPTIONAL", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    p90 EF5;

    public static p90 valueOf(String str) {
        return (p90) Enum.valueOf(p90.class, str);
    }

    public static p90[] values() {
        return (p90[]) X.clone();
    }
}
