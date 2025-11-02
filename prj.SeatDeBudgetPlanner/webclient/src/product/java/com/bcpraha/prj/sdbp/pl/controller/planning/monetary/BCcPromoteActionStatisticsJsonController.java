package com.bcpraha.prj.sdbp.pl.controller.planning.monetary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.BCiPromoteActionStatisticsFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsOverviewOTO;

/**
 * <p>
 * Title: {@link BCcPromoteActionStatisticsJsonController}
 * </p>
 * <p>
 * Description: Promote Action Statistics - JsonController
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 04.04.2023 14:43
 */
@Controller
@RequestMapping("promoteActionStatistics")
public class BCcPromoteActionStatisticsJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiPromoteActionStatisticsFacade promoteActionStatisticsFacade;

	/**
	 * Read promoteAction document detail.
	 *
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readPromoteActionStatisticsOverview" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionStatisticsOverview(ModelMap aModelMap) {

		BCiPromoteActionStatisticsOverviewOTO data = promoteActionStatisticsFacade.getPromoteActionStatisticsOverview();

		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

}
