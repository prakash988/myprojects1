package com.bcpraha.prj.hdsm.bl.facade.common.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.enums.BCnProcessState;
import com.bcpraha.common.util.exception.BCxAsyncProcessCanceledException;
import com.bcpraha.prj.hdsm.bl.common.async.BCiHdsmProcessContext;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcAsyncFacadeAroundAspect}
 * </p>
 * <p>
 * Description: This aspect is bound to all executions of asynchronous facade methods having a
 * {@link BCcProcessTask} parameter at the first position. Aspect ordering is set to -1 to ensure
 * that in case of transactional methods the around advice is invoked before any transaction is
 * created. This is necessary to be sure that the process is properly marked as
 * {@link BCnProcessState#FINISHED} before the transaction was successfully committed.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 4.12.2012 18:32:30
 * @version $Rev: 9358 $
 */
@Aspect
@Order(-1)
public class BCcAsyncFacadeAroundAspect extends BCcAbstractFacadeAspect {

	@Autowired(required = false)
	private BCiSessionBenutzer sessionBenutzer;

	/**
	 * All asynchronous methods have process info object as a first parameter.
	 * 
	 * @param aProcessTask info object about process
	 */
	@Pointcut("facadeMethods() && args(aProcessTask, ..)")
	public void asyncFacadeMethods(BCcProcessTask<?> aProcessTask) {}

	/**
	 * Process status is automatically set before and after invocation.
	 * 
	 * @param aPjp proceeding joint point
	 * @param aProcessTask process monitor object
	 * @return result of asynchronous method
	 * @throws Throwable exception
	 */
	@Around(value = "asyncFacadeMethods(aProcessTask)")
	public Object setProcessState(ProceedingJoinPoint aPjp, BCcProcessTask<?> aProcessTask) throws Throwable {
		aProcessTask.setProcessState(BCnProcessState.RUNNING);
		try {
			Object result = aPjp.proceed();
			if (aProcessTask.getIsCanceled()) {
				throw new BCxAsyncProcessCanceledException("Process was canceled by user!");
			}
			aProcessTask.setProcessState(BCnProcessState.FINISHED);
			return result;
		}
		catch (BCxAsyncProcessCanceledException e) {
			aProcessTask.setException(e);
			aProcessTask.setProcessState(BCnProcessState.CANCELED);
			aProcessTask.setStateInRunningSubtasks(aProcessTask.getProcessState());

			BCiHdsmProcessContext context = aProcessTask.getContext();
			if (sessionBenutzer != null && context != null && context.getIdUserInterrupt() == null) {
				context.setIdUserInterrupt(sessionBenutzer.getIdBenutzer());
			}

			throw BCsExceptionFactory.illegalStateException("Asynchronous process canceled!", e);
		}
		catch (Exception e) {
			aProcessTask.setException(e);
			aProcessTask.setProcessState(BCnProcessState.FAILED);
			aProcessTask.setStateInRunningSubtasks(aProcessTask.getProcessState());
			throw BCsExceptionFactory.illegalStateException("Asynchronous process failed!", e);
		}
	}
}
