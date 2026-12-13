package com.aetherteam.aether;

/** Common-safe flags for client compatibility contexts that must suppress gameplay mutation. */
public final class AetherRuntimeState {
    private static volatile boolean mainMenuPreview;

    private AetherRuntimeState() { }

    public static boolean isMainMenuPreview() {
        return mainMenuPreview;
    }

    public static void setMainMenuPreview(boolean active) {
        mainMenuPreview = active;
    }
}
