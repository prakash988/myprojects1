package com.bcpraha.prj.sdbp.pl.controller.system;

import java.util.List;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdbp.pl.system.BCcPerformanceMonitorLogManager;
import com.bcpraha.prj.sdbp.pl.system.BCsPerformanceMonitorUtils;
import com.bcpraha.prj.sdbp.pl.to.system.BCiPerformanceMonitorLogResultItemITO;

/**
 * <p>
 * Title: {@link BCcPerformanceMonitorJsonController}
 * </p>
 * <p>
 * Description: Performance monitor json controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 10. 1. 2017 9:41:31
 */
@Controller
@RequestMapping("performanceMonitor")
public class BCcPerformanceMonitorJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCcPerformanceMonitorLogManager performanceMonitorLogManager;

	/**
	 * Logs stress test result
	 *
	 * @param aModelMap model map
	 * @param aStressTestLogResultList result list
	 */
	@RequestMapping(value = "/logPerformanceMonitorResult" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void logPerformanceMonitorResult(
			ModelMap aModelMap,
			@RequestParam("performanceMonitorLogResultList") List<BCiPerformanceMonitorLogResultItemITO> aStressTestLogResultList) {

		Logger log = performanceMonitorLogManager.getPlLog();

		if (log.isDebugEnabled()) {
			for (BCiPerformanceMonitorLogResultItemITO stressTestLogResultItemITO : aStressTestLogResultList) {
				String logMsg = BCsPerformanceMonitorUtils.resolvePerformanceMonitorLogMsg(stressTestLogResultItemITO);
				log.debug(logMsg);
			}
		}
	}
}
