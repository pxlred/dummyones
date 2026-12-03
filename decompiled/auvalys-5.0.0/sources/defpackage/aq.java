package defpackage;

import ai.onnxruntime.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aq {
    public static final n69 j0;
    public static final aq k0;
    public static final aq l0;
    public static final /* synthetic */ aq[] m0;
    public static final /* synthetic */ dg2 n0;
    public final String X;
    public final String Y;
    public final Integer Z;
    public final String h0;
    public final String i0;

    static {
        aq aqVar = new aq("DEFAULT", 0, "default", "Plus Jakarta Sans", Integer.valueOf(R.font.plus_jakarta_sans), "Default", "Plus Jakarta Sans, the font of Auvalys");
        k0 = aqVar;
        aq aqVar2 = new aq("INTER", 1, "inter", "Inter", Integer.valueOf(R.font.inter), "iOS (SF Pro)", "Inter, the closest open font to San Francisco");
        aq aqVar3 = new aq("NUNITO", 2, "nunito", "Nunito", Integer.valueOf(R.font.nunito), "iOS Rounded", "Nunito, a rounded font like SF Pro Rounded");
        aq aqVar4 = new aq("ARIMO", 3, "arimo", "Arimo", Integer.valueOf(R.font.arimo), "Helvetica", "Arimo, metric-compatible with Helvetica");
        aq aqVar5 = new aq("ALBERT_SANS", 4, "albert_sans", "Albert Sans", Integer.valueOf(R.font.albert_sans), "Helvetica Neue", "Albert Sans, close to Helvetica Neue");
        aq aqVar6 = new aq("NUNITO_SANS", 5, "nunito_sans", "Nunito Sans", Integer.valueOf(R.font.nunito_sans), "Avenir Next", "Nunito Sans, close to Avenir Next");
        aq aqVar7 = new aq("JOST", 6, "jost", "Jost", Integer.valueOf(R.font.jost), "Futura", "Jost, a geometric font like Futura");
        aq aqVar8 = new aq("FIGTREE", 7, "figtree", "Figtree", Integer.valueOf(R.font.figtree), "SF Compact", "Figtree, close to SF Compact");
        aq aqVar9 = new aq("NEWSREADER", 8, "newsreader", "Newsreader", Integer.valueOf(R.font.newsreader), "New York", "Newsreader, a serif like New York");
        aq aqVar10 = new aq("GELASIO", 9, "gelasio", "Gelasio", Integer.valueOf(R.font.gelasio), "Georgia", "Gelasio, metric-compatible with Georgia");
        aq aqVar11 = new aq("PLAYFAIR", 10, "playfair", "Playfair Display", Integer.valueOf(R.font.playfair_display), "Playfair", "Playfair Display");
        aq aqVar12 = new aq("SPACE_GROTESK", 11, "space_grotesk", "Space Grotesk", Integer.valueOf(R.font.space_grotesk), "Space Grotesk", "Space Grotesk");
        aq aqVar13 = new aq("RUBIK", 12, "rubik", "Rubik", Integer.valueOf(R.font.rubik), "Rubik", "Rubik");
        aq aqVar14 = new aq("DM_SANS", 13, "dm_sans", "DM Sans", Integer.valueOf(R.font.dm_sans), "DM Sans", "DM Sans");
        aq aqVar15 = new aq("JETBRAINS_MONO", 14, "jetbrains_mono", "JetBrains Mono", Integer.valueOf(R.font.jetbrains_mono), "Menlo (SF Mono)", "JetBrains Mono, a monospaced font like SF Mono");
        aq aqVar16 = new aq("CAVEAT", 15, "caveat", "Caveat", Integer.valueOf(R.font.caveat), "Noteworthy", "Caveat, a handwritten font like Noteworthy");
        aq aqVar17 = new aq("SYSTEM", 16, "system", "", null, "System", "Your phone's own font");
        l0 = aqVar17;
        aq[] aqVarArr = {aqVar, aqVar2, aqVar3, aqVar4, aqVar5, aqVar6, aqVar7, aqVar8, aqVar9, aqVar10, aqVar11, aqVar12, aqVar13, aqVar14, aqVar15, aqVar16, aqVar17};
        m0 = aqVarArr;
        n0 = new dg2(aqVarArr);
        j0 = new n69((byte) 20);
    }

    public aq(String str, int i, String str2, String str3, Integer num, String str4, String str5) {
        this.X = str2;
        this.Y = str3;
        this.Z = num;
        this.h0 = str4;
        this.i0 = str5;
    }

    public static aq valueOf(String str) {
        return (aq) Enum.valueOf(aq.class, str);
    }

    public static aq[] values() {
        return (aq[]) m0.clone();
    }
}
