package com.google.common.collect;

import coil3.util.UtilsKt;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ObjectCountHashMap;
import com.google.common.collect.ObjectCountHashMap.MapEntry;
import com.google.common.collect.RegularImmutableMultiset;
import com.google.common.collect.RegularImmutableMultiset.ElementSet;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class ImmutableMultiset extends ImmutableCollection implements Collection {
    public static final /* synthetic */ int $r8$clinit = 0;
    public transient RegularImmutableList asList;
    public transient ImmutableSet entrySet;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Builder extends ImmutableCollection.Builder {
        public boolean buildInvoked;
        public ObjectCountHashMap contents;

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public final ImmutableCollection.Builder add(Object obj) {
            addCopies(1, obj);
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003c -> B:9:0x001e). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void addCopies(int i, Object obj) {
            Objects.requireNonNull(this.contents);
            if (i == 0) {
                return;
            }
            if (this.buildInvoked) {
                ObjectCountHashMap objectCountHashMap = this.contents;
                ObjectCountHashMap objectCountHashMap2 = new ObjectCountHashMap();
                objectCountHashMap2.init(objectCountHashMap.size);
                int i2 = objectCountHashMap.size == 0 ? -1 : 0;
                while (i2 != -1) {
                    UtilsKt.checkElementIndex(i2, objectCountHashMap.size);
                    Object obj2 = objectCountHashMap.keys[i2];
                    UtilsKt.checkElementIndex(i2, objectCountHashMap.size);
                    objectCountHashMap2.put(objectCountHashMap.values[i2], obj2);
                    i2++;
                    if (i2 >= objectCountHashMap.size) {
                        while (i2 != -1) {
                        }
                    }
                }
                this.contents = objectCountHashMap2;
            }
            this.buildInvoked = false;
            obj.getClass();
            ObjectCountHashMap objectCountHashMap3 = this.contents;
            objectCountHashMap3.put(objectCountHashMap3.get(obj) + i, obj);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class EntrySet extends IndexedImmutableSet {
        public EntrySet() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            if (!(obj instanceof ObjectCountHashMap.MapEntry)) {
                return false;
            }
            ObjectCountHashMap.MapEntry mapEntry = (ObjectCountHashMap.MapEntry) obj;
            if (mapEntry.getCount() <= 0) {
                return false;
            }
            return ((RegularImmutableMultiset) ImmutableMultiset.this).contents.get(mapEntry.key) == mapEntry.getCount();
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public final Object get(int i) {
            ObjectCountHashMap objectCountHashMap = ((RegularImmutableMultiset) ImmutableMultiset.this).contents;
            UtilsKt.checkElementIndex(i, objectCountHashMap.size);
            return objectCountHashMap.new MapEntry(i);
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public final int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public final boolean isPartialView() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            RegularImmutableMultiset regularImmutableMultiset = (RegularImmutableMultiset) ImmutableMultiset.this;
            RegularImmutableMultiset.ElementSet elementSet = regularImmutableMultiset.elementSet;
            if (elementSet == null) {
                elementSet = regularImmutableMultiset.new ElementSet();
                regularImmutableMultiset.elementSet = elementSet;
            }
            return elementSet.size();
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final ImmutableList asList() {
        RegularImmutableList regularImmutableList = this.asList;
        if (regularImmutableList != null) {
            return regularImmutableList;
        }
        ImmutableList immutableListAsList = super.asList();
        this.asList = (RegularImmutableList) immutableListAsList;
        return immutableListAsList;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int copyIntoArray(int i, Object[] objArr) {
        UnmodifiableIterator it = entrySet().iterator();
        while (it.hasNext()) {
            ObjectCountHashMap.MapEntry mapEntry = (ObjectCountHashMap.MapEntry) it.next();
            Arrays.fill(objArr, i, mapEntry.getCount() + i, mapEntry.key);
            i += mapEntry.getCount();
        }
        return i;
    }

    public final ImmutableSet entrySet() {
        ImmutableSet entrySet = this.entrySet;
        if (entrySet == null) {
            entrySet = isEmpty() ? RegularImmutableSet.EMPTY : new EntrySet();
            this.entrySet = entrySet;
        }
        return entrySet;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableMultiset)) {
            return false;
        }
        ImmutableMultiset immutableMultiset = (ImmutableMultiset) obj;
        RegularImmutableMultiset regularImmutableMultiset = (RegularImmutableMultiset) this;
        if (regularImmutableMultiset.size() != immutableMultiset.size() || entrySet().size() != immutableMultiset.entrySet().size()) {
            return false;
        }
        for (ObjectCountHashMap.MapEntry mapEntry : immutableMultiset.entrySet()) {
            if (regularImmutableMultiset.contents.get(mapEntry.key) != mapEntry.getCount()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Maps.hashCodeImpl(entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final UnmodifiableIterator iterator() {
        final UnmodifiableIterator it = entrySet().iterator();
        return new UnmodifiableIterator() { // from class: com.google.common.collect.ImmutableMultiset.1
            public Object element;
            public int remaining;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.remaining > 0 || it.hasNext();
            }

            @Override // java.util.Iterator
            public final Object next() {
                int count = this.remaining;
                if (count <= 0) {
                    ObjectCountHashMap.MapEntry mapEntry = (ObjectCountHashMap.MapEntry) it.next();
                    this.element = mapEntry.key;
                    count = mapEntry.getCount();
                    this.remaining = count;
                }
                this.remaining = count - 1;
                Object obj = this.element;
                Objects.requireNonNull(obj);
                return obj;
            }
        };
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }
}
