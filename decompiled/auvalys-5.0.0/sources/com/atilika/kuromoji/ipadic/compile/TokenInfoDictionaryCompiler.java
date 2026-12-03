package com.atilika.kuromoji.ipadic.compile;

import com.atilika.kuromoji.compile.TokenInfoDictionaryCompilerBase;
import com.atilika.kuromoji.dict.GenericDictionaryEntry;
import com.atilika.kuromoji.util.DictionaryEntryLineParser;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class TokenInfoDictionaryCompiler extends TokenInfoDictionaryCompilerBase<DictionaryEntry> {
    public TokenInfoDictionaryCompiler(String str) {
        super(str);
    }

    public List<String> extractOtherFeatures(DictionaryEntry dictionaryEntry) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(dictionaryEntry.getBaseForm());
        arrayList.add(dictionaryEntry.getReading());
        arrayList.add(dictionaryEntry.getPronunciation());
        return arrayList;
    }

    public List<String> extractPosFeatures(DictionaryEntry dictionaryEntry) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(dictionaryEntry.getPartOfSpeechLevel1());
        arrayList.add(dictionaryEntry.getPartOfSpeechLevel2());
        arrayList.add(dictionaryEntry.getPartOfSpeechLevel3());
        arrayList.add(dictionaryEntry.getPartOfSpeechLevel4());
        arrayList.add(dictionaryEntry.getConjugationType());
        arrayList.add(dictionaryEntry.getConjugatedForm());
        return arrayList;
    }

    @Override // com.atilika.kuromoji.compile.TokenInfoDictionaryCompilerBase
    public GenericDictionaryEntry generateGenericDictionaryEntry(DictionaryEntry dictionaryEntry) {
        List<String> listExtractPosFeatures = extractPosFeatures(dictionaryEntry);
        return new GenericDictionaryEntry.Builder().surface(dictionaryEntry.getSurface()).leftId(dictionaryEntry.getLeftId()).rightId(dictionaryEntry.getRightId()).wordCost(dictionaryEntry.getWordCost()).pos(listExtractPosFeatures).features(extractOtherFeatures(dictionaryEntry)).build();
    }

    @Override // com.atilika.kuromoji.compile.TokenInfoDictionaryCompilerBase
    public DictionaryEntry parse(String str) {
        return new DictionaryEntry(DictionaryEntryLineParser.parseLine(str));
    }
}
