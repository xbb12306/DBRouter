package cn.itedus.middleware.db.router.annotation;


import java.lang.annotation.*;

/**
 * @author: Zhihao Jin
 * @date: 2025-12-4 13:40
 * @description: 路由策略，分表标记
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface DBRouterStrategy {

    boolean splitTable() default false;
}
