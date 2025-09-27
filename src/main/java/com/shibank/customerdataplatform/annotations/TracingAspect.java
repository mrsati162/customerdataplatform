package com.shibank.customerdataplatform.annotations;

import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.Tracer;
import io.opentelemetry.context.Context;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class TracingAspect {

    @Autowired
    io.opentelemetry.api.trace.Tracer tracer;

    @Around("@annotation(com.shibank.customerdataplatform.annotations.Tracing)")
    public Object tracing(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        log.info("starting");
        Span childSpan = null;
        Object proceed = null;
        try {
            Span currentSpan = Span.current();
            if (currentSpan != null && currentSpan.getSpanContext().isValid()) {
                childSpan = tracer.spanBuilder(proceedingJoinPoint.getSignature().getName()).setParent(Context.current().with(currentSpan)).startSpan();
                childSpan.setAttribute("methodName", proceedingJoinPoint.getSignature().getName());
            } else {
                System.out.println("No active span found.");
            }
            proceed = proceedingJoinPoint.proceed();
            log.info("ending");
        } finally {
            if(childSpan != null) {
                childSpan.end();
            }
        }
        return proceed;
    }
}
