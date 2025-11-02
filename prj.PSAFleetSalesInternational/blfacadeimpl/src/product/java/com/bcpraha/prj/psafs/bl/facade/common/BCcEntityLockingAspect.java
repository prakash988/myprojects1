package com.bcpraha.prj.psafs.bl.facade.common;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.StringUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.aop.framework.AopProxyUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterNameDiscoverer;
import org.springframework.core.annotation.Order;
import org.springframework.security.core.parameters.DefaultSecurityParameterNameDiscoverer;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.psafs.dal.dao.common.BCiEntityLocker;

/**
 * <p>
 * Title: {@link BCcEntityLockingAspect}
 * </p>
 * <p>
 * Description: Entity locking aspect
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.09.2023 14:31
 */
@Aspect
@Order(10)
public class BCcEntityLockingAspect extends BCcAbstractFacadeAspect {

	private final ParameterNameDiscoverer parameterNameDiscoverer = new DefaultSecurityParameterNameDiscoverer();

	@Autowired
	private BCiEntityLocker entityLocker;

	/**
	 * Locks entity
	 *
	 * @param aJoinPoint join point
	 * @param aEntityLock entity lock
	 */
	@Before("allFacadeMethodsPointcut() && @annotation(aEntityLock)")
	public void lockEntity(JoinPoint aJoinPoint, EntityLock aEntityLock) {

		if (!TransactionSynchronizationManager.isActualTransactionActive()) {
			throw new IllegalStateException("No active transaction. Entity cannot be locked!");
		}

		if (TransactionSynchronizationManager.isCurrentTransactionReadOnly()) {
			throw new IllegalStateException("Transaction is read only. Entity cannot be locked!");
		}

		MethodSignature signature = (MethodSignature) aJoinPoint.getSignature();

		BCcDataId dataId;
		try {
			dataId = resolveIdParameterValue(aJoinPoint.getTarget(), signature.getMethod(), aJoinPoint.getArgs(),
					aEntityLock.useAuthorizationParameter(), aEntityLock.idParamName());
		}
		catch (Throwable aException) {
			throw new IllegalStateException("Id parameter could not be extracted!", aException);
		}

		if (dataId == null) {
			throw new IllegalStateException("Data id cannot be null!");
		}

		entityLocker.lockEntity(aEntityLock.entityClass(), dataId);

	}

	private BCcDataId resolveIdParameterValue(
			Object aTarget,
			Method aMethod,
			Object[] aArguments,
			boolean aUseAuthorizationParameter,
			String aIdParameterName)
			throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {

		if (aArguments == null || aArguments.length < 1) {
			throw new IllegalArgumentException("Method has no arguments");
		}

		Class<?> targetClass = AopProxyUtils.ultimateTargetClass(aTarget);
		Method effectiveMethod = targetClass.getMethod(aMethod.getName(), aMethod.getParameterTypes());

		String idParameterName;
		if (aUseAuthorizationParameter) {
			Authorize authorize = effectiveMethod.getAnnotation(Authorize.class);
			if (authorize == null) {
				throw new IllegalStateException("Authorize annotation is required!");
			}
			String paramName = authorize.paramName();

			if (StringUtils.isNotEmpty(aIdParameterName) && !StringUtils.equals(aIdParameterName, paramName)) {
				throw new IllegalStateException("Defined id parameter and authorization parameter must be same!");
			}

			idParameterName = paramName;
		}
		else {
			idParameterName = aIdParameterName;
		}

		if (StringUtils.isEmpty(idParameterName)) {
			throw new IllegalStateException("Id parameter name is not defined!");
		}

		String parameterName;
		String pathDescriptor = null;
		int separatorIndex = idParameterName.indexOf(".");
		if (separatorIndex > 0) {
			parameterName = StringUtils.substring(idParameterName, 0, separatorIndex);
			if (separatorIndex < idParameterName.length()) {
				pathDescriptor = StringUtils.substring(idParameterName, separatorIndex + 1, idParameterName.length());
			}
		}
		else {
			parameterName = idParameterName;
		}

		String[] parameterNamesTest = parameterNameDiscoverer.getParameterNames(effectiveMethod);
		if (parameterNamesTest == null) {
			throw new IllegalArgumentException("Parameters not founds");
		}

		int index = Arrays.asList(parameterNamesTest).indexOf(parameterName);
		Object parameterValue = null;
		if (aArguments.length > index) {
			parameterValue = aArguments[index];
		}
		if (parameterValue == null) {
			throw new IllegalArgumentException("Required parameter [" + aIdParameterName + "] is not present!");
		}

		parameterValue = pathDescriptor != null ? PropertyUtils.getProperty(parameterValue, pathDescriptor) : parameterValue;
		return (BCcDataId) parameterValue;
	}

}
