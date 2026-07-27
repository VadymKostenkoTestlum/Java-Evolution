package newDemo.java22_25.scopedvalues;

/**
 * Scoped-value holder for request id and user id. It centralizes binding and access to request context.
 *
 * Key methods:
 * - where(): creates a ScopedValue carrier with request and user ids.
 * - isRequestIdBound(): checks whether the request id is bound in the current scope.
 * - requestId(): reads the current scoped request id.
 * - userId(): reads the current scoped user id.
 */
class RequestContext {
    private static final ScopedValue<String> REQUEST_ID = ScopedValue.newInstance();
    private static final ScopedValue<String> USER_ID = ScopedValue.newInstance();

    private RequestContext() {
    }

    static ScopedValue.Carrier where(String requestId, String userId) {
        return ScopedValue.where(REQUEST_ID, requestId)
                .where(USER_ID, userId);
    }

    static boolean isRequestIdBound() {
        return REQUEST_ID.isBound();
    }

    static String requestId() {
        return REQUEST_ID.get();
    }

    static String userId() {
        return USER_ID.get();
    }
}
