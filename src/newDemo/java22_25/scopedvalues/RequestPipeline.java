package newDemo.java22_25.scopedvalues;

/**
 * Small controller/service/repository flow used to show scoped values flowing through application layers.
 *
 * Key methods:
 * - handleRequest(): runs the sample controller/service/repository pipeline.
 * - controller(): simulates a controller layer reading request context.
 * - service(): simulates a service layer reading user context.
 * - repository(): simulates a repository layer reading both scoped values.
 */
class RequestPipeline {
    private RequestPipeline() {
    }

    static void handleRequest() {
        controller();
        service();
        repository();
    }

    private static void controller() {
        System.out.println("Controller request id: " + RequestContext.requestId());
    }

    private static void service() {
        System.out.println("Service user id:      " + RequestContext.userId());
    }

    private static void repository() {
        System.out.println("Repository audit tag: "
                + RequestContext.requestId()
                + "/"
                + RequestContext.userId());
    }
}
