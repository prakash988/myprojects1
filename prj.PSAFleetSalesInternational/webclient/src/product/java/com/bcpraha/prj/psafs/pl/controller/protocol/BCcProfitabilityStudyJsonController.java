package com.bcpraha.prj.psafs.pl.controller.protocol;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProfitabilityStudyFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyAutomaticCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyManualCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyMessageItemOTO;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyJsonController}
 * </p>
 * <p>
 * Description: JSON controller for the profitability study
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 20.07.2021 14:17
 */
@Controller
@RequestMapping(value = "/profitabilityStudy")
public class BCcProfitabilityStudyJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiProfitabilityStudyFacade profitabilityStudyFacade;

	/**
	 * Creates profitability study
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId the protocol identifier
	 * @param aProtocolRequestId the protocol request identifier
	 */
	@RequestMapping(value = "/createProfitabilityStudy" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createProfitabilityStudy(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId) {

		String url = profitabilityStudyFacade.createProfitabilityStudy(aProtocolId, aProtocolRequestId);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "url", url);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aProfitabilityStudyId the profitability study identifier
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/scheduleProfitabilityStudyDataUpdate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void scheduleProfitabilityStudyDataUpdate(
			ModelMap aModelMap,
			@RequestParam(value = "profitabilityStudyId", required = true) BCcDataId aProfitabilityStudyId,
			@RequestParam(value = "changeTimestamp", required = true) Long aChangeTimestamp) {

		profitabilityStudyFacade.scheduleProfitabilityStudyDataUpdate(aProfitabilityStudyId, aChangeTimestamp);
	}

	/**
	 * Creates profitability study
	 *
	 * @param aModelMap map with output data
	 * @param aProfitabilityStudyId the profitability study identifier
	 */
	@RequestMapping(value = "/readProfitabilityStudyMessageList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProfitabilityStudyMessageList(
			ModelMap aModelMap,
			@RequestParam(value = "profitabilityStudyId", required = true) BCcDataId aProfitabilityStudyId) {

		List<BCiProfitabilityStudyMessageItemOTO> result = profitabilityStudyFacade.getProfitabilityStudyMessageList(aProfitabilityStudyId);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Create Automatic Profitability Study
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId the protocol identifier
	 * @param aProtocolRequestId the protocol request identifier
	 * @param aForceCreation Force Creation
	 */
	@RequestMapping(value = "/createAutomaticProfitabilityStudy" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createAutomaticProfitabilityStudy(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "forceCreation", required = false) boolean aForceCreation) {

		BCiProfitabilityStudyAutomaticCreationResultOTO study = profitabilityStudyFacade.createAutomaticProfitabilityStudy(aProtocolId, aProtocolRequestId, aForceCreation);
		getJsonSerializer().fillConvertedObject(aModelMap, study);
	}

	/**
	 * Create Manual Profitability Study
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId the protocol identifier
	 * @param aProtocolRequestId the protocol request identifier
	 * @param aForceCreation Force Creation
	 */
	@RequestMapping(value = "/createManualProfitabilityStudy" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createManualProfitabilityStudy(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "forceCreation", required = false) boolean aForceCreation) {

		BCiProfitabilityStudyManualCreationResultOTO study = profitabilityStudyFacade.createManualProfitabilityStudy(aProtocolId, aProtocolRequestId, aForceCreation);
		getJsonSerializer().fillConvertedObject(aModelMap, study);
	}
}
