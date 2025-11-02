package com.bcpraha.prj.sdsc.bl.facade.common;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.bcpraha.common.spring.common.aop.BCiCommonAdvisedCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiConcurrencyAdvisor;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSession;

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

	private static final Set<String> EXCLUDED_METHOD_NAME_SET = new HashSet<>(Arrays.asList(
			"authenticateUser",
			"getUserLoginPossibilities",
			"login",
			"logout",
			"changeUserContext",
			"getUserContext",
			"getCurrentUserDisplayName"
	));

	@Autowired
	private BCiSession session;

	@Autowired
	private BCiConcurrencyAdvisor concurrencyAdvisor;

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

		boolean excluded = excludeSessionChecking(aJoinPoint);
		if (!excluded) {
			session.getSessionUser().checkAccess();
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
		String methodName = aJoinPoint.getSignature().getName();

		boolean excluded = EXCLUDED_METHOD_NAME_SET.contains(methodName);
		return excluded;
	}
}
