package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class BufferIterator extends AbstractListIterator {
    public final /* synthetic */ byte $r8$classId = 1;
    public final Object buffer;

    public BufferIterator(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.buffer = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.$r8$classId;
        Object obj = this.buffer;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$1();
                    break;
                } else {
                    int i = this.index;
                    this.index = i + 1;
                    break;
                }
            default:
                if (!hasNext()) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$1();
                    break;
                } else {
                    this.index++;
                    break;
                }
        }
        return null;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.$r8$classId;
        Object obj = this.buffer;
        switch (b) {
            case 0:
                if (!hasPrevious()) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$1();
                    break;
                } else {
                    int i = this.index - 1;
                    this.index = i;
                    break;
                }
            default:
                if (!hasPrevious()) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$1();
                    break;
                } else {
                    this.index--;
                    break;
                }
        }
        return null;
    }

    public BufferIterator(int i, Object obj) {
        super(i, 1);
        this.buffer = obj;
    }
}
