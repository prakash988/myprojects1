package com.bcpraha.prj.psafs.bl.facade.common;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;

/**
 * <p>
 * Title: {@link EntityLock}
 * </p>
 * <p>
 * Description: Entity lock
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.09.2023 14:32
 */
@Target({ ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface EntityLock {

	/**
	 * @return entity class
	 */
	Class<? extends BCcCommonPersistentEO> entityClass();

	/**
	 * @return name of the "ID" parameter
	 */
	String idParamName() default "";

	/**
	 * @return true "authorization parameter" can be used as idParamName - in such case is no longer needed to specify idParamName
	 */
	boolean useAuthorizationParameter() default false;

}
