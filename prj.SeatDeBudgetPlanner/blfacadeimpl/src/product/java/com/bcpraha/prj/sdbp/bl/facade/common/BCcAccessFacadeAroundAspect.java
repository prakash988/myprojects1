package com.bcpraha.prj.sdbp.bl.facade.common;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.bcpraha.common.spring.common.aop.BCiCommonAdvisedCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiConcurrencyAdvisor;
import com.bcpraha.common.util.exception.BCxUserNotLoggedInException;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionCoreService;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcAccessFacadeAroundAspect}
 * </p>
 * <p>
 * Description: Facade around aspect checking every access.
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 13.12.2010 14:58:29
 */
@Aspect
@Order(-100)
@Component
public class BCcAccessFacadeAroundAspect extends BCcAbstractFacadeAspect {

	@Autowired
	private BCiConcurrencyAdvisor concurrencyAdvisor;

	@Autowired
	private BCiSessionCoreService sessionCoreService;

	/**
	 * Constructs {@link BCcAccessFacadeAroundAspect}
	 */
	public BCcAccessFacadeAroundAspect() {
		super();
	}

	/* ADVICES */

	/**
	 * Executes facade methods
	 *
	 * @param aJoinPoint a join point
	 * @return result of the join point processing
	 * @throws Throwable if it appears during processing of a facade method
	 */
	@Around("allFacadeMethodsPointcut()")
	public Object executeFacadeMethod(final ProceedingJoinPoint aJoinPoint) throws Throwable {

		boolean locExcluded = excludeSessionChecking(aJoinPoint);
		if (!locExcluded) {
			BCiSessionUser sessionUser = sessionCoreService.getSessionUser();
			if (sessionUser == null) {
				throw new BCxUserNotLoggedInException();
			}
		}

		Object result = concurrencyAdvisor.executeAdvised(new BCiCommonAdvisedCommand<>() {

			@Override
			public Object execute() throws Throwable {
				return aJoinPoint.proceed();
			}

			@Override
			public String getDescription() {
				return aJoinPoint.getSignature().toShortString();
			}
		});

		return result;
	}

	/**
	 * Indicates whether facade method can be excluded from the com.bcpraha.prj.sdbp.bl.facade.session checking
	 *
	 * @param aJoinPoint Aspect join point
	 * @return <code>true</code> if the facade method has been excluded from the com.bcpraha.prj.sdbp.bl.facade.session checking
	 */
	private boolean excludeSessionChecking(ProceedingJoinPoint aJoinPoint) {
		String methodName = aJoinPoint.getSignature().getName();
		return methodName.equals("authenticateUser")
				|| methodName.equals("getUserLoginPossibilities")
				|| methodName.equals("getUserLoginData")
				|| methodName.equals("login")
				|| methodName.equals("logout")
				|| methodName.equals("changeUserContext")
				|| methodName.equals("getLoginPageUrl")
				|| methodName.equals("getCurrentUserDisplayName")
				|| methodName.equals("getSystemCheckItemList");

	}
}
