package com.bcpraha.prj.sdbp.bl.facade.common;

import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * <p>
 * Title: {@link BCcAbstractFacadeAspect}
 * </p>
 * <p>
 * Description: Common aspect configuration for facade methods.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.krcmar
 * @version $Rev: 278 $
 * @date 25.7.2011 12:09:32
 */
public abstract class BCcAbstractFacadeAspect {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	protected Logger getLog() {
		return log;
	}

	/* POINTCUTS */

	/**
	 * Checks if RequestProperties annotation is in the method, also, method must have a
	 */
	@Pointcut("execution(public * com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade+.*(..))")
	public void allFacadeMethodsPointcut() {
	}

}
