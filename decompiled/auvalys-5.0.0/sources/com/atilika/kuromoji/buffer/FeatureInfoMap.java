package com.atilika.kuromoji.buffer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class FeatureInfoMap {
    private Map<String, Integer> featureMap = new HashMap();
    private int maxValue = 0;

    public int getEntryCount() {
        return this.maxValue;
    }

    public TreeMap<Integer, String> invert() {
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        for (String str : this.featureMap.keySet()) {
            treeMap.put(this.featureMap.get(str), str);
        }
        return treeMap;
    }

    public List<Integer> mapFeatures(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            boolean zContainsKey = this.featureMap.containsKey(str);
            Map<String, Integer> map = this.featureMap;
            if (zContainsKey) {
                arrayList.add(map.get(str));
            } else {
                map.put(str, Integer.valueOf(this.maxValue));
                arrayList.add(Integer.valueOf(this.maxValue));
                this.maxValue++;
            }
        }
        return arrayList;
    }

    public String toString() {
        return "FeatureInfoMap{featureMap=" + this.featureMap + ", maxValue=" + this.maxValue + '}';
    }
}
