package com.atilika.kuromoji.buffer;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class BufferEntry {
    public int[] featureInfos;
    public byte[] posInfos;
    public short[] tokenInfos;
    public List<Short> tokenInfo = new ArrayList();
    public List<Integer> features = new ArrayList();
    public List<Byte> posInfo = new ArrayList();
}
