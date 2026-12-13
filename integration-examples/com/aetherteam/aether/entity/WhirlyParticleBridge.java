package com.aetherteam.aether.entity;

/** Client particle adapter which keeps client-only particle classes out of common entity code. */
public final class WhirlyParticleBridge {
    private static Controller controller = Controller.NONE;

    private WhirlyParticleBridge() {
    }

    public static void install(Controller controller) {
        WhirlyParticleBridge.controller = controller;
    }

    static void spawn(
            WhirlyEntity whirly, boolean smoke, double x, double y, double z,
            double velocityX, double velocityY, double velocityZ
    ) {
        controller.spawn(whirly, smoke, x, y, z, velocityX, velocityY, velocityZ);
    }

    static void update(WhirlyEntity whirly) {
        controller.update(whirly);
    }

    static void detach(WhirlyEntity whirly) {
        controller.detach(whirly);
    }

    public interface Controller {
        Controller NONE = new Controller() {
            @Override
            public void spawn(WhirlyEntity whirly, boolean smoke, double x, double y, double z,
                              double velocityX, double velocityY, double velocityZ) {
            }

            @Override
            public void update(WhirlyEntity whirly) {
            }

            @Override
            public void detach(WhirlyEntity whirly) {
            }
        };

        void spawn(WhirlyEntity whirly, boolean smoke, double x, double y, double z,
                   double velocityX, double velocityY, double velocityZ);

        void update(WhirlyEntity whirly);

        void detach(WhirlyEntity whirly);
    }
}
