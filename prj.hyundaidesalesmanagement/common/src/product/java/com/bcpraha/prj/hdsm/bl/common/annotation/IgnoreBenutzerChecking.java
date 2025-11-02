package com.bcpraha.prj.hdsm.bl.common.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * <p>
 * Title: {@link IgnoreBenutzerChecking}
 * </p>
 * <p>
 * Description: Marker annotation declaring that a type or method has to be ignored by the user
 * checking. process.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @date 8.10.2011 12:49:38
 * @version $Rev: 1338 $
 */
@Target({
		ElementType.TYPE, ElementType.METHOD
})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface IgnoreBenutzerChecking {
}
