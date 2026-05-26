package com.example.ex03.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    // Bắt mọi hàm chạy trong InventoryService
    @Around("execution(* com.example.ex03.service.InventoryService.*(..))")
    public Object measureExecutionTimeAndLog(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long start = System.currentTimeMillis();

        try {
            Object result = joinPoint.proceed();
            long timeTaken = System.currentTimeMillis() - start;
            if (timeTaken > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms).", methodName, timeTaken);
            } else {
                log.info("Hàm {} chạy mất {} ms.", methodName, timeTaken);
            }

            return result;
        } catch (IllegalArgumentException e) {
            log.warn("Lỗi nghiệp vụ tại hàm {}: {}", methodName, e.getMessage());
            throw e;
        } catch (DataAccessException e) {
            log.error("Lỗi hệ thống Database tại hàm {}: ", methodName, e);
            throw e;

        } catch (Exception e) {
            // Log ERROR cho các ngoại lệ không lường trước
            long timeTaken = System.currentTimeMillis() - start;
            log.error("Lỗi không xác định tại hàm {} (chạy hết {} ms): ", methodName, timeTaken, e);
            throw e;
        }
    }
}