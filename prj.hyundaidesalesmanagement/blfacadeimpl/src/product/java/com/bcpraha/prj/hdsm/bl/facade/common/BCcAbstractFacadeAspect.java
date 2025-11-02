package com.bcpraha.prj.hdsm.bl.facade.common;

import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;

import com.bcpraha.common.spring.common.AutowiredLogger;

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
 * @date 25.7.2011 12:09:32
 * @version $Rev: 278 $
 */
public abstract class BCcAbstractFacadeAspect {

	@AutowiredLogger
	private final Logger log = null;

	protected Logger getLog() {
		return log;
	}

	/* POINTCUTS */

	/**
	 * Checks if RequestProperties annotation is in the method, also, method must have a
	 */
	@Pointcut("execution(public * com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade+.*(..))")
	public void allFacadeMethodsPointcut() {}


}
