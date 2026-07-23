package uce.edu.ec.pa2.application.interceptor;


import io.vertx.mutiny.core.Context;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditar
@Interceptor
public class AuditarInterceptor {
    @AroundInvoke

    public Object AuditarOperaciones(InvocationContext context) throws Exception{
        String nombreMetodo = context.getMethod().getName();
        System.out.println("Se esta auditando "+nombreMetodo);

        Object result = context.proceed();
        return result;
    }


}
