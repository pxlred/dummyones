package ai.onnxruntime;

import ai.onnxruntime.OrtSession;
import defpackage.df5;
import defpackage.qi0;
import defpackage.u06;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.logging.Logger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class OrtTrainingSession implements AutoCloseable {
    private final OrtAllocator allocator;
    private final OrtCheckpointState checkpoint;
    private boolean closed;
    private final Set<String> evalInputNames;
    private final Set<String> evalOutputNames;
    private final String evalPath;
    private final long nativeHandle;
    private final String optimizerPath;
    private final Set<String> trainInputNames;
    private final Set<String> trainOutputNames;
    private final String trainPath;

    static {
        try {
            OnnxRuntime.init();
        } catch (IOException e) {
            df5.p("Failed to load onnx-runtime library", e);
        }
    }

    private OrtTrainingSession(long j, OrtAllocator ortAllocator, OrtCheckpointState ortCheckpointState, String str, String str2, String str3) {
        this.closed = false;
        this.nativeHandle = j;
        this.allocator = ortAllocator;
        this.checkpoint = ortCheckpointState;
        this.trainPath = str;
        this.evalPath = str2;
        this.optimizerPath = str3;
        this.trainInputNames = Collections.unmodifiableSet(new LinkedHashSet(Arrays.asList(getTrainInputNames(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, j, ortAllocator.handle))));
        this.trainOutputNames = Collections.unmodifiableSet(new LinkedHashSet(Arrays.asList(getTrainOutputNames(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, j, ortAllocator.handle))));
        this.evalInputNames = Collections.unmodifiableSet(new LinkedHashSet(Arrays.asList(getEvalInputNames(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, j, ortAllocator.handle))));
        this.evalOutputNames = Collections.unmodifiableSet(new LinkedHashSet(Arrays.asList(getEvalOutputNames(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, j, ortAllocator.handle))));
    }

    private void checkClosed() {
        if (this.closed) {
            qi0.p("Trying to use a closed OrtTrainingSession");
        }
    }

    private native void closeSession(long j, long j2);

    private static native long createTrainingSession(long j, long j2, long j3, long j4, long j5, String str, String str2, String str3);

    private native boolean[] evalStep(long j, long j2, long j3, long j4, String[] strArr, long[] jArr, long j5, String[] strArr2, long j6, OnnxValue[] onnxValueArr, long[] jArr2, long j7);

    private native void exportModelForInference(long j, long j2, long j3, String str, long j4, String[] strArr);

    private native String[] getEvalInputNames(long j, long j2, long j3, long j4);

    private native String[] getEvalOutputNames(long j, long j2, long j3, long j4);

    private native float getLearningRate(long j, long j2, long j3);

    private native String[] getTrainInputNames(long j, long j2, long j3, long j4);

    private native String[] getTrainOutputNames(long j, long j2, long j3, long j4);

    private native void lazyResetGrad(long j, long j2, long j3);

    private native void optimizerStep(long j, long j2, long j3, long j4);

    private native void registerLinearLRScheduler(long j, long j2, long j3, long j4, long j5, float f);

    private native void schedulerStep(long j, long j2, long j3);

    private native void setLearningRate(long j, long j2, long j3, float f);

    public static void setSeed(long j) {
        setSeed(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, j);
    }

    private static native void setSeed(long j, long j2, long j3);

    private native boolean[] trainStep(long j, long j2, long j3, long j4, String[] strArr, long[] jArr, long j5, String[] strArr2, long j6, OnnxValue[] onnxValueArr, long[] jArr2, long j7);

    public void addProperty(String str, float f) {
        this.checkpoint.addProperty(str, f);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            qi0.p("Trying to close an already closed OrtSession.");
            return;
        }
        closeSession(OnnxRuntime.ortTrainingApiHandle, this.nativeHandle);
        this.checkpoint.close();
        this.closed = true;
    }

    public OrtSession.Result evalStep(Map<String, ? extends OnnxTensorLike> map, Set<String> set, Map<String, ? extends OnnxValue> map2, OrtSession.RunOptions runOptions) throws OrtException {
        checkClosed();
        if ((map.isEmpty() && this.evalInputNames.size() != 0) || map.size() > this.evalInputNames.size()) {
            throw new OrtException("Unexpected number of inputs, expected [1," + this.evalInputNames.size() + ") found " + map.size());
        }
        int size = this.evalOutputNames.size();
        int size2 = map2.size() + set.size();
        if (size2 == 0 || size2 > size) {
            throw new OrtException(u06.j(size, size2, "Unexpected number of requestedOutputs & pinnedOutputs, expected [1,", ") found "));
        }
        int size3 = map.size();
        String[] strArr = new String[size3];
        long[] jArr = new long[map.size()];
        int i = 0;
        int i2 = 0;
        for (Map.Entry<String, ? extends OnnxTensorLike> entry : map.entrySet()) {
            if (!this.evalInputNames.contains(entry.getKey())) {
                throw new OrtException("Unknown input name " + entry.getKey() + ", expected one of " + this.evalInputNames.toString());
            }
            strArr[i2] = entry.getKey();
            jArr[i2] = entry.getValue().getNativeHandle();
            i2++;
        }
        int size4 = map2.size() + set.size();
        String[] strArr2 = new String[size4];
        OnnxValue[] onnxValueArr = new OnnxValue[size4];
        long[] jArr2 = new long[size4];
        for (Map.Entry<String, ? extends OnnxValue> entry2 : map2.entrySet()) {
            if (!this.evalOutputNames.contains(entry2.getKey())) {
                throw new OrtException("Unknown output name " + entry2.getKey() + ", expected one of " + this.evalOutputNames.toString());
            }
            strArr2[i] = entry2.getKey();
            onnxValueArr[i] = entry2.getValue();
            jArr2[i] = OrtSession.getHandle(entry2.getValue());
            i++;
        }
        for (String str : set) {
            if (!this.evalOutputNames.contains(str)) {
                throw new OrtException("Unknown output name " + str + ", expected one of " + this.evalOutputNames.toString());
            }
            if (map2.containsKey(str)) {
                throw new OrtException(u06.n("Output '", str, "' was found in both the requested outputs and the pinned outputs"));
            }
            strArr2[i] = str;
            i++;
        }
        return new OrtSession.Result(strArr2, onnxValueArr, evalStep(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle, this.allocator.handle, strArr, jArr, size3, strArr2, size4, onnxValueArr, jArr2, runOptions == null ? 0L : runOptions.getNativeHandle()));
    }

    public void exportModelForInference(Path path, String[] strArr) {
        checkClosed();
        if (strArr.length == 0) {
            qi0.n("Requires at least one output name");
        } else {
            exportModelForInference(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle, path.toString(), strArr.length, strArr);
        }
    }

    public Set<String> getEvalInputNames() {
        return this.evalInputNames;
    }

    public Set<String> getEvalOutputNames() {
        return this.evalOutputNames;
    }

    public float getFloatProperty(String str) {
        return this.checkpoint.getFloatProperty(this.allocator, str);
    }

    public int getIntProperty(String str) {
        return this.checkpoint.getIntProperty(this.allocator, str);
    }

    public float getLearningRate() {
        checkClosed();
        return getLearningRate(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle);
    }

    public String getStringProperty(String str) {
        return this.checkpoint.getStringProperty(this.allocator, str);
    }

    public Set<String> getTrainInputNames() {
        return this.trainInputNames;
    }

    public Set<String> getTrainOutputNames() {
        return this.trainOutputNames;
    }

    public void lazyResetGrad() {
        checkClosed();
        lazyResetGrad(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle);
    }

    public void optimizerStep(OrtSession.RunOptions runOptions) {
        checkClosed();
        optimizerStep(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle, runOptions == null ? 0L : runOptions.getNativeHandle());
    }

    public void registerLinearLRScheduler(long j, long j2, float f) {
        registerLinearLRScheduler(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle, j, j2, f);
    }

    public void saveCheckpoint(Path path, boolean z) {
        checkClosed();
        this.checkpoint.saveCheckpoint(path, z);
    }

    public void schedulerStep() {
        checkClosed();
        schedulerStep(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle);
    }

    public void setLearningRate(float f) {
        checkClosed();
        setLearningRate(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle, f);
    }

    public OrtSession.Result trainStep(Map<String, ? extends OnnxTensorLike> map, Set<String> set, Map<String, ? extends OnnxValue> map2, OrtSession.RunOptions runOptions) throws OrtException {
        checkClosed();
        if ((map.isEmpty() && this.trainInputNames.size() != 0) || map.size() > this.trainInputNames.size()) {
            throw new OrtException("Unexpected number of inputs, expected [1," + this.trainInputNames.size() + ") found " + map.size());
        }
        int size = this.trainOutputNames.size();
        int size2 = map2.size() + set.size();
        if (size2 == 0 || size2 > size) {
            throw new OrtException(u06.j(size, size2, "Unexpected number of requestedOutputs & pinnedOutputs, expected [1,", ") found "));
        }
        int size3 = map.size();
        String[] strArr = new String[size3];
        long[] jArr = new long[map.size()];
        int i = 0;
        int i2 = 0;
        for (Map.Entry<String, ? extends OnnxTensorLike> entry : map.entrySet()) {
            if (!this.trainInputNames.contains(entry.getKey())) {
                throw new OrtException("Unknown input name " + entry.getKey() + ", expected one of " + this.trainInputNames);
            }
            strArr[i2] = entry.getKey();
            jArr[i2] = entry.getValue().getNativeHandle();
            i2++;
        }
        int size4 = map2.size() + set.size();
        String[] strArr2 = new String[size4];
        OnnxValue[] onnxValueArr = new OnnxValue[size4];
        long[] jArr2 = new long[size4];
        for (Map.Entry<String, ? extends OnnxValue> entry2 : map2.entrySet()) {
            if (!this.trainOutputNames.contains(entry2.getKey())) {
                throw new OrtException("Unknown output name " + entry2.getKey() + ", expected one of " + this.trainOutputNames.toString());
            }
            strArr2[i] = entry2.getKey();
            onnxValueArr[i] = entry2.getValue();
            jArr2[i] = OrtSession.getHandle(entry2.getValue());
            i++;
        }
        for (String str : set) {
            if (!this.trainOutputNames.contains(str)) {
                throw new OrtException("Unknown output name " + str + ", expected one of " + this.trainOutputNames.toString());
            }
            if (map2.containsKey(str)) {
                throw new OrtException(u06.n("Output '", str, "' was found in both the requested outputs and the pinned outputs"));
            }
            strArr2[i] = str;
            i++;
        }
        return new OrtSession.Result(strArr2, onnxValueArr, trainStep(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle, this.allocator.handle, strArr, jArr, size3, strArr2, size4, onnxValueArr, jArr2, runOptions == null ? 0L : runOptions.getNativeHandle()));
    }

    public void addProperty(String str, int i) {
        this.checkpoint.addProperty(str, i);
    }

    public void addProperty(String str, String str2) {
        this.checkpoint.addProperty(str, str2);
    }

    /* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
    public static final class OrtCheckpointState implements AutoCloseable {
        private static final Logger logger = Logger.getLogger(OrtCheckpointState.class.getName());
        private boolean closed = false;
        final long nativeHandle;

        public OrtCheckpointState(long j) {
            this.nativeHandle = j;
        }

        private native void addProperty(long j, long j2, long j3, String str, float f);

        private native void addProperty(long j, long j2, long j3, String str, int i);

        private native void addProperty(long j, long j2, long j3, String str, String str2);

        private void checkClosed() {
            if (this.closed) {
                qi0.p("Trying to use a closed OrtCheckpointState");
            }
        }

        private native void close(long j, long j2);

        private native float getFloatProperty(long j, long j2, long j3, long j4, String str);

        private native int getIntProperty(long j, long j2, long j3, long j4, String str);

        private native String getStringProperty(long j, long j2, long j3, long j4, String str);

        private static native long loadCheckpoint(long j, long j2, String str);

        public static OrtCheckpointState loadCheckpoint(String str) {
            if (OnnxRuntime.trainingEnabled) {
                Objects.requireNonNull(str, "checkpoint path must not be null");
                return new OrtCheckpointState(loadCheckpoint(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, str));
            }
            qi0.p("Training is not enabled in this build of ONNX Runtime.");
            return null;
        }

        private native void saveCheckpoint(long j, long j2, long j3, String str, boolean z);

        public void addProperty(String str, float f) {
            checkClosed();
            addProperty(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle, str, f);
        }

        @Override // java.lang.AutoCloseable
        public synchronized void close() {
            try {
                if (this.closed) {
                    logger.warning("Closing a checkpoint twice");
                } else {
                    close(OnnxRuntime.ortTrainingApiHandle, this.nativeHandle);
                    this.closed = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public float getFloatProperty(OrtAllocator ortAllocator, String str) {
            checkClosed();
            return getFloatProperty(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle, ortAllocator.handle, str);
        }

        public int getIntProperty(OrtAllocator ortAllocator, String str) {
            checkClosed();
            return getIntProperty(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle, ortAllocator.handle, str);
        }

        public String getStringProperty(OrtAllocator ortAllocator, String str) {
            checkClosed();
            return getStringProperty(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle, ortAllocator.handle, str);
        }

        public synchronized boolean isClosed() {
            return this.closed;
        }

        public void saveCheckpoint(Path path, boolean z) {
            checkClosed();
            Objects.requireNonNull(path, "checkpoint path must not be null");
            saveCheckpoint(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle, path.toString(), z);
        }

        public void addProperty(String str, int i) {
            checkClosed();
            addProperty(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle, str, i);
        }

        public void addProperty(String str, String str2) {
            checkClosed();
            addProperty(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, this.nativeHandle, str, str2);
        }

        public static OrtCheckpointState loadCheckpoint(Path path) {
            return loadCheckpoint(path.toString());
        }
    }

    public void optimizerStep() {
        optimizerStep(null);
    }

    public OrtTrainingSession(OrtEnvironment ortEnvironment, OrtAllocator ortAllocator, OrtSession.SessionOptions sessionOptions, OrtCheckpointState ortCheckpointState, String str, String str2, String str3) {
        this(createTrainingSession(OnnxRuntime.ortApiHandle, OnnxRuntime.ortTrainingApiHandle, ortEnvironment.getNativeHandle(), sessionOptions.getNativeHandle(), ortCheckpointState.nativeHandle, str, str2, str3), ortAllocator, ortCheckpointState, str, str2, str3);
    }

    public OrtSession.Result trainStep(Map<String, ? extends OnnxTensorLike> map) {
        return trainStep(map, this.trainOutputNames, Collections.EMPTY_MAP, null);
    }

    public OrtSession.Result trainStep(Map<String, ? extends OnnxTensorLike> map, OrtSession.RunOptions runOptions) {
        return trainStep(map, this.trainOutputNames, Collections.EMPTY_MAP, runOptions);
    }

    public OrtSession.Result trainStep(Map<String, ? extends OnnxTensorLike> map, Set<String> set) {
        return trainStep(map, set, Collections.EMPTY_MAP, null);
    }

    public OrtSession.Result trainStep(Map<String, ? extends OnnxTensorLike> map, Map<String, ? extends OnnxValue> map2) {
        return trainStep(map, Collections.EMPTY_SET, map2, null);
    }

    public OrtSession.Result evalStep(Map<String, ? extends OnnxTensorLike> map) {
        return evalStep(map, this.evalOutputNames, Collections.EMPTY_MAP, null);
    }

    public OrtSession.Result evalStep(Map<String, ? extends OnnxTensorLike> map, OrtSession.RunOptions runOptions) {
        return evalStep(map, this.evalOutputNames, Collections.EMPTY_MAP, runOptions);
    }

    public OrtSession.Result evalStep(Map<String, ? extends OnnxTensorLike> map, Set<String> set) {
        return evalStep(map, set, Collections.EMPTY_MAP, null);
    }

    public OrtSession.Result evalStep(Map<String, ? extends OnnxTensorLike> map, Map<String, ? extends OnnxValue> map2) {
        return evalStep(map, Collections.EMPTY_SET, map2, null);
    }
}
