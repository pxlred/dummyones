package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vn extends LinkedHashMap {
    public final /* synthetic */ byte X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vn(int i, float f, boolean z, byte b) {
        super(i, f, z);
        this.X = b;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        switch (this.X) {
            case 0:
                if (obj instanceof String) {
                    break;
                }
                break;
            case 1:
                if (obj instanceof String) {
                    break;
                }
                break;
            case 2:
                if (obj instanceof String) {
                    break;
                }
                break;
            case 3:
                if (obj instanceof String) {
                    break;
                }
                break;
            case 4:
                if (obj instanceof String) {
                    break;
                }
                break;
            case 5:
                if (obj instanceof String) {
                    break;
                }
                break;
            case 6:
                if (obj instanceof String) {
                    break;
                }
                break;
            case 7:
                if (obj instanceof String) {
                    break;
                }
                break;
            case 8:
                if (obj instanceof String) {
                    break;
                }
                break;
            case 9:
                if (obj instanceof String) {
                    break;
                }
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                if (obj instanceof String) {
                    break;
                }
                break;
            default:
                if (obj instanceof String) {
                    break;
                }
                break;
        }
        return super.containsKey((String) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.X) {
            case 0:
                if (obj instanceof rn) {
                    return super.containsValue((rn) obj);
                }
                return false;
            case 1:
                if (obj instanceof File) {
                    return super.containsValue((File) obj);
                }
                return false;
            case 2:
                if (obj instanceof rb8) {
                    return super.containsValue((rb8) obj);
                }
                return false;
            case 3:
                if (!(obj instanceof Map)) {
                    return false;
                }
                if (!(obj instanceof o44) || (obj instanceof r44)) {
                    return super.containsValue((Map) obj);
                }
                return false;
            case 4:
                if (obj instanceof k67) {
                    return super.containsValue((k67) obj);
                }
                return false;
            case 5:
                if (obj instanceof List) {
                    return super.containsValue((List) obj);
                }
                return false;
            case 6:
                if (obj instanceof mr5) {
                    return super.containsValue((mr5) obj);
                }
                return false;
            case 7:
                if (obj instanceof sj8) {
                    return super.containsValue((sj8) obj);
                }
                return false;
            case 8:
                if (obj instanceof mw6) {
                    return super.containsValue((mw6) obj);
                }
                return false;
            case 9:
                if (obj instanceof oc9) {
                    return super.containsValue((oc9) obj);
                }
                return false;
            case DictionaryEntry.BASE_FORM /* 10 */:
                if (obj instanceof mo8) {
                    return super.containsValue((mo8) obj);
                }
                return false;
            default:
                if (obj instanceof rt9) {
                    return super.containsValue((rt9) obj);
                }
                return false;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        switch (this.X) {
            case 0:
                if (obj instanceof String) {
                    return (rn) super.get((String) obj);
                }
                return null;
            case 1:
                if (obj instanceof String) {
                    return (File) super.get((String) obj);
                }
                return null;
            case 2:
                if (obj instanceof String) {
                    return (rb8) super.get((String) obj);
                }
                return null;
            case 3:
                if (obj instanceof String) {
                    return (Map) super.get((String) obj);
                }
                return null;
            case 4:
                if (obj instanceof String) {
                    return (k67) super.get((String) obj);
                }
                return null;
            case 5:
                if (obj instanceof String) {
                    return (List) super.get((String) obj);
                }
                return null;
            case 6:
                if (obj instanceof String) {
                    return (mr5) super.get((String) obj);
                }
                return null;
            case 7:
                if (obj instanceof String) {
                    return (sj8) super.get((String) obj);
                }
                return null;
            case 8:
                if (obj instanceof String) {
                    return (mw6) super.get((String) obj);
                }
                return null;
            case 9:
                if (obj instanceof String) {
                    return (oc9) super.get((String) obj);
                }
                return null;
            case DictionaryEntry.BASE_FORM /* 10 */:
                if (obj instanceof String) {
                    return (mo8) super.get((String) obj);
                }
                return null;
            default:
                if (obj instanceof String) {
                    return (rt9) super.get((String) obj);
                }
                return null;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        switch (this.X) {
            case 0:
                return !(obj instanceof String) ? obj2 : (rn) super.getOrDefault((String) obj, (rn) obj2);
            case 1:
                return !(obj instanceof String) ? obj2 : (File) super.getOrDefault((String) obj, (File) obj2);
            case 2:
                return !(obj instanceof String) ? obj2 : (rb8) super.getOrDefault((String) obj, (rb8) obj2);
            case 3:
                return !(obj instanceof String) ? obj2 : (Map) super.getOrDefault((String) obj, (Map) obj2);
            case 4:
                return !(obj instanceof String) ? obj2 : (k67) super.getOrDefault((String) obj, (k67) obj2);
            case 5:
                return !(obj instanceof String) ? obj2 : (List) super.getOrDefault((String) obj, (List) obj2);
            case 6:
                return !(obj instanceof String) ? obj2 : (mr5) super.getOrDefault((String) obj, (mr5) obj2);
            case 7:
                return !(obj instanceof String) ? obj2 : (sj8) super.getOrDefault((String) obj, (sj8) obj2);
            case 8:
                return !(obj instanceof String) ? obj2 : (mw6) super.getOrDefault((String) obj, (mw6) obj2);
            case 9:
                return !(obj instanceof String) ? obj2 : (oc9) super.getOrDefault((String) obj, (oc9) obj2);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return !(obj instanceof String) ? obj2 : (mo8) super.getOrDefault((String) obj, (mo8) obj2);
            default:
                return !(obj instanceof String) ? obj2 : (rt9) super.getOrDefault((String) obj, (rt9) obj2);
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        switch (this.X) {
            case 0:
                if ((obj instanceof String) && (obj2 instanceof rn)) {
                    return super.remove((String) obj, (rn) obj2);
                }
                return false;
            case 1:
                if ((obj instanceof String) && (obj2 instanceof File)) {
                    return super.remove((String) obj, (File) obj2);
                }
                return false;
            case 2:
                if ((obj instanceof String) && (obj2 instanceof rb8)) {
                    return super.remove((String) obj, (rb8) obj2);
                }
                return false;
            case 3:
                if (!(obj instanceof String) || !(obj2 instanceof Map)) {
                    return false;
                }
                if (!(obj2 instanceof o44) || (obj2 instanceof r44)) {
                    return super.remove((String) obj, (Map) obj2);
                }
                return false;
            case 4:
                if ((obj instanceof String) && (obj2 instanceof k67)) {
                    return super.remove((String) obj, (k67) obj2);
                }
                return false;
            case 5:
                if ((obj instanceof String) && (obj2 instanceof List)) {
                    return super.remove((String) obj, (List) obj2);
                }
                return false;
            case 6:
                if ((obj instanceof String) && (obj2 instanceof mr5)) {
                    return super.remove((String) obj, (mr5) obj2);
                }
                return false;
            case 7:
                if ((obj instanceof String) && (obj2 instanceof sj8)) {
                    return super.remove((String) obj, (sj8) obj2);
                }
                return false;
            case 8:
                if ((obj instanceof String) && (obj2 instanceof mw6)) {
                    return super.remove((String) obj, (mw6) obj2);
                }
                return false;
            case 9:
                if ((obj instanceof String) && (obj2 instanceof oc9)) {
                    return super.remove((String) obj, (oc9) obj2);
                }
                return false;
            case DictionaryEntry.BASE_FORM /* 10 */:
                if ((obj instanceof String) && (obj2 instanceof mo8)) {
                    return super.remove((String) obj, (mo8) obj2);
                }
                return false;
            default:
                if ((obj instanceof String) && (obj2 instanceof rt9)) {
                    return super.remove((String) obj, (rt9) obj2);
                }
                return false;
        }
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        switch (this.X) {
            case 0:
                if (super.size() > 600) {
                }
                break;
            case 1:
                if (super.size() > 8) {
                }
                break;
            case 2:
                if (super.size() > 12) {
                }
                break;
            case 3:
                if (super.size() > 20) {
                }
                break;
            case 4:
                if (super.size() > 20) {
                }
                break;
            case 5:
                if (super.size() > 20) {
                }
                break;
            case 6:
                if (super.size() > 24) {
                }
                break;
            case 7:
                if (super.size() > 24) {
                }
                break;
            case 8:
                if (super.size() > 40) {
                }
                break;
            case 9:
                if (super.size() > 4000) {
                }
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                if (super.size() > 500) {
                }
                break;
            default:
                if (super.size() > 300) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        switch (this.X) {
            case 0:
                if (obj instanceof String) {
                    return (rn) super.remove((String) obj);
                }
                return null;
            case 1:
                if (obj instanceof String) {
                    return (File) super.remove((String) obj);
                }
                return null;
            case 2:
                if (obj instanceof String) {
                    return (rb8) super.remove((String) obj);
                }
                return null;
            case 3:
                if (obj instanceof String) {
                    return (Map) super.remove((String) obj);
                }
                return null;
            case 4:
                if (obj instanceof String) {
                    return (k67) super.remove((String) obj);
                }
                return null;
            case 5:
                if (obj instanceof String) {
                    return (List) super.remove((String) obj);
                }
                return null;
            case 6:
                if (obj instanceof String) {
                    return (mr5) super.remove((String) obj);
                }
                return null;
            case 7:
                if (obj instanceof String) {
                    return (sj8) super.remove((String) obj);
                }
                return null;
            case 8:
                if (obj instanceof String) {
                    return (mw6) super.remove((String) obj);
                }
                return null;
            case 9:
                if (obj instanceof String) {
                    return (oc9) super.remove((String) obj);
                }
                return null;
            case DictionaryEntry.BASE_FORM /* 10 */:
                if (obj instanceof String) {
                    return (mo8) super.remove((String) obj);
                }
                return null;
            default:
                if (obj instanceof String) {
                    return (rt9) super.remove((String) obj);
                }
                return null;
        }
    }
}
