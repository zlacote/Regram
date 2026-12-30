package org.telegram.utils.recorder.round;

import androidx.annotation.NonNull;

abstract class RoundVideoCamera {

    abstract void startSegment(
            @NonNull RoundVideoMp4Writer writer,
            long timelineOffsetUs,
            @NonNull RoundVideoSession.CameraFacing facing
    );

    abstract boolean setCameraFacing(@NonNull RoundVideoSession.CameraFacing facing);

    abstract boolean setZoom(float progress);

    abstract boolean setZoomRatio(float ratio);

    abstract boolean setFocusPoint(float x, float y);

    abstract boolean setTorchEnabled(boolean enabled);

    abstract boolean stopSegment();

    abstract void release();

    // Only the Camera2 controller has these (dual camera, shapes); the CameraX one keeps the defaults.
    void setDisplay(@NonNull RoundVideoDisplayState state, @NonNull RoundVideoDisplayLog log) {}

    boolean isDualActive() { return false; }

    boolean isDualRecordable() { return false; }

    boolean isDualRuledOut() { return true; }

    void setDualPip(boolean on, float cx, float cy, float radius, float alpha, float swap) {}

    boolean isPipCutShown() { return false; }

    void setDualSwapTimeline(float from, float to, long startUptimeMs) {}

    void armFlip() {}

    void setShapeRadii(float[] radii) {}

    void setWindowFrameCost(long costNs) {}

    boolean isShapeTurning() { return false; }

    void setPreviewShapeByView(boolean byView) {}

    boolean setStandbyTorchEnabled(boolean enabled) { return false; }
}
