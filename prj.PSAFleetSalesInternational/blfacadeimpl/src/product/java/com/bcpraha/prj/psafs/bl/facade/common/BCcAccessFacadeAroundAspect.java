package com.bcpraha.prj.psafs.bl.facade.common;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;

import com.bcpraha.common.spring.common.aop.BCiCommonAdvisedCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiConcurrencyAdvisor;
import com.bcpraha.common.util.exception.BCxUserNotLoggedInException;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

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
			/* HPTASK simon.kohout 31.07.2020 17:55 check access? maybe we can check that the user does not have the flag needsLogin... */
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
	 * Indicates whether facade method can be excluded from the session checking
	 *
	 * @param aJoinPoint Aspect join point
	 * @return <code>true</code> if the facade method has been excluded from the session checking
	 */
	private boolean excludeSessionChecking(ProceedingJoinPoint aJoinPoint) {
		String locMethodName = aJoinPoint.getSignature().getName();
		if (locMethodName.equals("authenticateUser")) {
			return true;
		}
		if (locMethodName.equals("authenticateCustomerUser")) {
			return true;
		}
		if (locMethodName.equals("login")) {
			return true;
		}
		if (locMethodName.equals("logout")) {
			return true;
		}
		if (locMethodName.equals("changeUserContext")) {
			return true;
		}
		if (locMethodName.equals("getCurrentUserDisplayName")) {
			return true;
		}
		if (locMethodName.equals("validateC1stRequest")) {
			return true;
		}
		if (locMethodName.equals("getC1stLoginData")) {
			return true;
		}

		return false;
	}
}
