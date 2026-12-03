package com.atilika.kuromoji.ipadic.compile;

import com.atilika.kuromoji.compile.DictionaryCompilerBase;
import com.atilika.kuromoji.compile.TokenInfoDictionaryCompilerBase;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class DictionaryCompiler extends DictionaryCompilerBase {
    public static void main(String[] strArr) throws IOException, NumberFormatException {
        new DictionaryCompiler().build(strArr);
    }

    @Override // com.atilika.kuromoji.compile.DictionaryCompilerBase
    public TokenInfoDictionaryCompilerBase getTokenInfoDictionaryCompiler(String str) {
        return new TokenInfoDictionaryCompiler(str);
    }
}
