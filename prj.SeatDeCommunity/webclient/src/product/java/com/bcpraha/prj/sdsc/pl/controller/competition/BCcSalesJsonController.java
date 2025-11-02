package com.bcpraha.prj.sdsc.pl.controller.competition;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdsc.bl.facade.competition.BCiSalesFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsOTO;

/**
 * <p>
 * Title: {@link BCcSalesRegistrationJsonController}
 * </p>
 * <p>
 * Description: BCcSalesRegistrationJsonController
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Sreeraj Rajappan
 * @date 21-01-2019 15:10
 */
@Controller
@RequestMapping(value = "/sales")
public class BCcSalesJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiSalesFacade salesFacade;

	/**
	 * Reads sales registration statistics
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 * @param aSaleRegistrationId aSaleRegistrationId
	 */
	@RequestMapping(value = "/readSaleRegistrationStatistics" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSaleRegistrationStatistics(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@RequestParam(value = "saleRegistrationId") BCcDataId aSaleRegistrationId) {

		BCiSaleRegistrationStatisticsOTO saleRegistrationStatistics = salesFacade.getSaleRegistrationStatistics(
				aSaleRegistrationId, aCompetitionId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, saleRegistrationStatistics);
	}
}