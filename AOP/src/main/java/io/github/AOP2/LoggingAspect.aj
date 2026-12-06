package io.github.AOP2;

public aspect LoggingAspect {

    pointcut helloWorldMethods():
        execution(* HelloWorld.*(..));

    before(): helloWorldMethods() {
        String method = thisJoinPoint.getSignature().getName();

        DatabaseManager.log(
            method,
            "BEFORE",
            thisJoinPoint.toShortString()
        );

        System.out.println("[LOG] Entering method: " + method);
    }

    after(): helloWorldMethods() {
        String method = thisJoinPoint.getSignature().getName();

        DatabaseManager.log(
            method,
            "AFTER",
            thisJoinPoint.toShortString()
        );

        System.out.println("[LOG] Leaving method: " + method);
    }

    after() throwing(Exception e): helloWorldMethods() {
        String method = thisJoinPoint.getSignature().getName();

        DatabaseManager.log(
            method,
            "ERROR",
            e.getMessage()
        );
    }
}