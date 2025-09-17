package com.bookstore.bookstore.aop;
import com.bookstore.bookstore.model.ServerResponse;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class AspectConfig {
    private Logger log = LoggerFactory.getLogger(AspectConfig.class);

    @Pointcut(value = "@annotation(com.bookstore.bookstore.aop.AspectConfiguration)")
    public void pointcut() {}

    @Before(value = "@annotation(com.bookstore.bookstore.aop.AspectConfiguration)")
    public void logStatementBefore(JoinPoint joinPoint) {
        log.info("executing {} ",joinPoint);
  }

    @AfterReturning(value = "@annotation(com.bookstore.bookstore.aop.AspectConfiguration)", returning = "response")
    public void logStatementAfter(JoinPoint joinPoint, ServerResponse response) {
        log.info("complete execution {} is {}",joinPoint,response);
    }

    @Around(value = "@annotation(com.bookstore.bookstore.aop.AspectConfiguration)")
    public Object taskHandler(ProceedingJoinPoint joinPoint)throws Throwable {
        try{
            Object obj = joinPoint.proceed();
            log.info("executing around {} is {}",joinPoint,obj);
            return obj;
        }
        catch (Exception e){
            log.error(e.getMessage());
        }
        return null;
    }
    @Around(value = "@annotation(com.bookstore.bookstore.aop.AspectConfiguration)")
    public Object timeTracker(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        try{
            Object obj = joinPoint.proceed();
            long timeTaken = System.currentTimeMillis() - startTime;
            log.info("time taken by {} is {}",joinPoint,timeTaken);
            return obj;
        }
        catch (Exception e){
            log.error(e.getMessage());
        }
        return null;
    }
}
