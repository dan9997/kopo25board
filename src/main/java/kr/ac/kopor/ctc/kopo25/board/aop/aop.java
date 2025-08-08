package kr.ac.kopor.ctc.kopo25.board.aop;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class aop {
    @Before("execution(* kr.ac.kopor.ctc.kopo25.board.service.*.*(..))")
    public void onbefore(JoinPoint joinPoint) {
        System.out.println("LoggingAspect.onBefore() 메소드 호출: " + joinPoint.getSignature());
    }

    @After("execution(* kr.ac.kopor.ctc.kopo25.board.service.*.*(..))")
    public void onAfter(JoinPoint joinPoint) {
        System.out.println("LoggingAspect.onAfter() 메소드 호출: " + joinPoint.getSignature());
    }

    @AfterReturning(pointcut = "execution(* kr.ac.kopor.ctc.kopo25.board.service.*.*(..))", returning = "exception")
    public void onAfterReturning(JoinPoint joinPoint, Object result) {
        System.out.println("LoggingAscept.onAfterThrowing() 메소드 호출: "  + joinPoint.getSignature());
        System.out.println("성공 리턴값: " + result);
    }

    @AfterThrowing(pointcut = "execution(* kr.ac.kopor.ctc.kopo25.board.service.*.*(..))", throwing = "exception")
    public void onAfterThrowing(JoinPoint joinPoint, Exception exception) {
        System.out.println("LoggingAscept.onAfterThrowing() 메소드 호출: "  + joinPoint.getSignature());
        System.out.println("예외: " + exception.getMessage());
    }

    @Around("execution(* kr.ac.kopor.ctc.kopo25.board.service.*.*(..))")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("LonggingAspect.onAround() Before 실행: " + joinPoint.getSignature());
        Long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        Long end = System.currentTimeMillis();
        System.out.println("LoggingAspect.onAround() After 실행: " + joinPoint.getSignature());
        System.out.println("실행 시간: " + (end - start) + "ms");

        return result;
    }


}

