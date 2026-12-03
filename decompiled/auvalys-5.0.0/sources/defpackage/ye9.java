package defpackage;

import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ye9 {
    public static final jm8 j0;
    public static final ye9 k0;
    public static final ye9 l0;
    public static final ye9 m0;
    public static final ye9 n0;
    public static final /* synthetic */ ye9[] o0;
    public static final /* synthetic */ dg2 p0;
    public final String X;
    public final String Y;
    public final String Z;
    public final List h0;
    public final xe9 i0;

    static {
        xe9 xe9Var = xe9.X;
        ge2 ge2Var = ge2.X;
        ye9 ye9Var = new ye9("GOOGLE", 0, "google", "Google Translate", "https://translate.googleapis.com/translate_a/single", ge2Var, xe9Var);
        k0 = ye9Var;
        List listZ = r55.Z("google/gemini-2.5-flash-lite", "google/gemini-2.5-flash", "openai/gpt-5-mini", "anthropic/claude-haiku-5-5");
        xe9 xe9Var2 = xe9.Y;
        ye9 ye9Var2 = new ye9("OPENROUTER", 1, "openrouter", "OpenRouter", "https://openrouter.ai/api/v1/chat/completions", listZ, xe9Var2);
        ye9 ye9Var3 = new ye9("OPENAI", 2, "openai", "OpenAI", "https://api.openai.com/v1/chat/completions", r55.Z("gpt-5-mini", "gpt-5", "gpt-5-nano"), xe9Var2);
        ye9 ye9Var4 = new ye9("PERPLEXITY", 3, "perplexity", "Perplexity", "https://api.perplexity.ai/chat/completions", r55.Z("sonar", "sonar-pro"), xe9Var2);
        ye9 ye9Var5 = new ye9("CLAUDE", 4, "claude", "Claude", "https://api.anthropic.com/v1/messages", r55.Z("claude-opus-5-5", "claude-sonnet-5-5", "claude-haiku-5-5"), xe9.Z);
        l0 = ye9Var5;
        ye9 ye9Var6 = new ye9("GEMINI", 5, "gemini", "Gemini", "https://generativelanguage.googleapis.com/v1beta/openai/chat/completions", r55.Z("gemini-flash-latest", "gemini-pro-latest"), xe9Var2);
        ye9 ye9Var7 = new ye9("XAI", 6, "xai", "xAI", "https://api.x.ai/v1/chat/completions", r55.Z("grok-4", "grok-3-mini"), xe9Var2);
        ye9 ye9Var8 = new ye9("MISTRAL", 7, "mistral", "Mistral", "https://api.mistral.ai/v1/chat/completions", r55.Z("mistral-large-latest", "mistral-medium-latest", "mistral-small-latest", "mistral-tiny-latest"), xe9Var2);
        ye9 ye9Var9 = new ye9("INCEPTION", 8, "inception", "Inception", "https://api.inceptionlabs.ai/v1/chat/completions", r55.Y("mercury-2"), xe9Var2);
        ye9 ye9Var10 = new ye9("DEEPL", 9, "deepl", "DeepL", "https://api.deepl.com/v2/translate", ge2Var, xe9.h0);
        m0 = ye9Var10;
        ye9 ye9Var11 = new ye9("CUSTOM", 10, "custom", "Custom", "", ge2Var, xe9Var2);
        n0 = ye9Var11;
        ye9[] ye9VarArr = {ye9Var, ye9Var2, ye9Var3, ye9Var4, ye9Var5, ye9Var6, ye9Var7, ye9Var8, ye9Var9, ye9Var10, ye9Var11};
        o0 = ye9VarArr;
        p0 = new dg2(ye9VarArr);
        j0 = new jm8((byte) 14);
    }

    public ye9(String str, int i, String str2, String str3, String str4, List list, xe9 xe9Var) {
        this.X = str2;
        this.Y = str3;
        this.Z = str4;
        this.h0 = list;
        this.i0 = xe9Var;
    }

    public static ye9 valueOf(String str) {
        return (ye9) Enum.valueOf(ye9.class, str);
    }

    public static ye9[] values() {
        return (ye9[]) o0.clone();
    }
}
