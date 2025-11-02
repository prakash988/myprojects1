package com.bcpraha.prj.psafs.pl.controller.process;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.i18n.BCrBCBundle;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.cache.process.BCiProcessCache;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.enums.BCnProcessState;
import com.bcpraha.common.util.exception.BCxLocalizableException;

/**
 * <p>
 * Title: {@link BCcPsafsProcessJsonController}
 * </p>
 * <p>
 * Description: Controller for monitoring of the process state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 9.9.2013 13:24:34
 */

@Controller
@RequestMapping("process")
public class BCcPsafsProcessJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiProcessCache<BCcProcessTask<?>> processCache;

	/**
	 * Check process status by a given process identifier from the cache map.
	 *
	 * @param aModelMap map to fill
	 * @param aProcessId process ID
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readProcess" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProcessStatus(ModelMap aModelMap, @RequestParam("processId") String aProcessId) throws Exception {
		BCcProcessTask<?> processTask = processCache.getProcess(aProcessId);
		BCnProcessState processState = processTask.getProcessState();
		if (BCnProcessState.FAILED.equals(processState)) {
			if (processTask.getException() instanceof BCxLocalizableException) {
				throw processTask.getException();
			}
			throw BCsExceptionFactory.illegalStateException(
					"Process [id=" + aProcessId + "] was interrupted by the system!",
					processTask.getException());
		}
		else if (BCnProcessState.CANCELED.equals(processState)) {
			throw BCsExceptionFactory.localizableException(
					BCsLocalizator.getText(BCrBCBundle.COMMON_EXC_PROCESSINTERRUPTEDBYUSER_TEXT),
					processTask.getException(),
					BCnMessageType.INFO);
		}

		/*
		 * Synchronized serialization on the task object is part of the build current state.
		 */
		Map<String, Object> currentState = processTask.buildCurrentState();
		getLog().info(currentState.toString());
		getJsonSerializer().fillConvertedObject(aModelMap, currentState);
	}

	/**
	 * Cancel process by a user.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCanceledProcesses list of process IDs to cancel
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/cancelProcesses" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void cancelProcess(ModelMap aModelMap, @RequestParam("data") List<String> aCanceledProcesses) throws Exception {
		for (String pId : aCanceledProcesses) {
			BCcProcessTask<?> processTask = processCache.getProcess(pId);
			processTask.setIsCanceled(true);
		}
	}

	/**
	 * Remove a process from the global cache.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCanceledProcesses list of process IDs to remove
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/removeProcesses" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void removeProcess(ModelMap aModelMap, @RequestParam("data") List<String> aCanceledProcesses) throws Exception {
		for (String pId : aCanceledProcesses) {
			processCache.removeProcess(pId);
		}
	}

}