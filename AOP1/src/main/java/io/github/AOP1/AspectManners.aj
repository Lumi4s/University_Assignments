package io.github.AOP1;

public aspect AspectManners {
    pointcut sayMethod():execution(* HelloWorld.Say*(..));
    pointcut methodsWithoutSay():execution(* HelloWorld.*(..))
        && !sayMethod() && !getMethod() && !setMethod();

    pointcut callSayMessageToPerson(HelloWorld hw, String person):
        call(* HelloWorld.SayToPerson(String, String))
        && target(hw)
        && args(*, person);

    pointcut getMethod():execution(* HelloWorld.get*(..));
    pointcut setMethod():execution(* HelloWorld.set*(..));

    before():methodsWithoutSay(){
        System.out.println("Entering method without say " + thisJoinPoint + " Timestamp: " + System.currentTimeMillis());
    }
    after():methodsWithoutSay(){
        System.out.println("Leaving method without say " + thisJoinPoint + " Timestamp: " + System.currentTimeMillis());
        System.out.println("Without say method is called");
    }

    void around(HelloWorld hw, String person): callSayMessageToPerson(hw, person) {
            String fullName = person + " " + hw.getFamilyName() + "-san";
            proceed(hw, fullName);
    }

    before():sayMethod(){
        System.out.println("Good day!");
    }

    after():sayMethod(){
        System.out.println("Nice to meet you!");
    }

    before():getMethod(){
        System.out.println("Something was getted. " + thisJoinPoint + " Timestamp: " + System.currentTimeMillis());
    }
    before():setMethod(){
        System.out.println("Something was setted. " + thisJoinPoint + " Timestamp: " + System.currentTimeMillis());
    }
}
