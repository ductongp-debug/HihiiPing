package androidx.arch.core.executor;

// Decompiled from: Landroidx/arch/core/executor/TaskExecutor;
public abstract class TaskExecutor {


    public void TaskExecutor() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public abstract float getArrowHeight();

    public float getArrowScale() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.arch.core.executor.TaskExecutor.isMainThread -> boolean
        result = androidx.arch.core.executor.TaskExecutor.isMainThread(v1);
        v0 = result;
        if (v0 == null) goto L_001c;
        java.lang.Runnable.run(v2);
        goto L_0022;
        androidx.arch.core.executor.TaskExecutor.postToMainThread(v1, v2);
        return;
    }

    public abstract float getArrowWidth();

    public abstract int getBackgroundColor();

}
