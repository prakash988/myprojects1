package com.bcpraha.prj.psafs.pl.controller.finance;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.psafs.bl.facade.finance.BCiFinancialApprovalAuthorizationRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestSummaryListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCnFinancialApprovalAuthorizationRequestFilterType;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCcgdNewFinancialApprovalRequestMessageITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiNewFinancialApprovalRequestMessageITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRequestJsonController}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Request Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 17.08.2022 13:51
 */
@Controller
@RequestMapping(value = "/financialApprovalAuthorizationRequest")
public class BCcFinancialApprovalAuthorizationRequestJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiFinancialApprovalAuthorizationRequestFacade approvalAuthorizationRuleFacade;

	/**
	 * Read Financial Approval Authorization Request Summary List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readFinancialApprovalAuthorizationRequestSummaryList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalAuthorizationRequestSummaryList(ModelMap aModelMap) {

		BCiFinancialApprovalAuthorizationRequestSummaryListOTO listOTO = approvalAuthorizationRuleFacade.getFinancialApprovalAuthorizationRequestSummaryList();
		getJsonSerializer().fillConvertedBasicData(aModelMap, listOTO);
	}

	/**
	 * Read list
	 *
	 * @param aModelMap map with output data
	 * @param aFilterType Filter Type
	 */
	@RequestMapping(value = "/readFinancialApprovalAuthorizationRequestList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalAuthorizationRequestList(
			ModelMap aModelMap,
			@RequestParam(value = "filterType") BCnFinancialApprovalAuthorizationRequestFilterType aFilterType) {

		BCiFinancialApprovalAuthorizationRequestListOTO listOTO = approvalAuthorizationRuleFacade.getFinancialApprovalAuthorizationRequestList(aFilterType);
		getJsonSerializer().fillConvertedBasicData(aModelMap, listOTO);
	}

	/**
	 * Read item
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalAuthorizationId id
	 */
	@RequestMapping(value = "/readFinancialApprovalAuthorizationRequest" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalAuthorizationRequest(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalAuthorizationId") BCcDataId aFinancialApprovalAuthorizationId) {

		BCiFinancialApprovalAuthorizationRequestOTO result = approvalAuthorizationRuleFacade.getFinancialApprovalAuthorizationRequest(aFinancialApprovalAuthorizationId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Reject request
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalAuthorizationId id
	 * @param aComment comment
	 */
	@RequestMapping(value = "/rejectFinancialApprovalAuthorizationRequest" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void rejectFinancialApprovalAuthorizationRequest(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalAuthorizationId") BCcDataId aFinancialApprovalAuthorizationId,
			@RequestParam(value = "comment", required = false) String aComment) {

		approvalAuthorizationRuleFacade.rejectFinancialApprovalAuthorizationRequest(aFinancialApprovalAuthorizationId, aComment);
	}

	/**
	 * Accept request
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalAuthorizationId id
	 * @param aComment comment
	 */
	@RequestMapping(value = "/acceptFinancialApprovalAuthorizationRequest" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void acceptFinancialApprovalAuthorizationRequest(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalAuthorizationId") BCcDataId aFinancialApprovalAuthorizationId,
			@RequestParam(value = "comment", required = false) String aComment) {

		approvalAuthorizationRuleFacade.acceptFinancialApprovalAuthorizationRequest(aFinancialApprovalAuthorizationId, aComment);
	}

	/**
	 * Read item
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalRequestId id
	 */
	@RequestMapping(value = "/readFinancialApprovalRequestDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalRequestDetail(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalRequestId") BCcDataId aFinancialApprovalRequestId) {

		BCiFinancialApprovalRequestDetailOTO result = approvalAuthorizationRuleFacade.getFinancialApprovalRequestDetail(aFinancialApprovalRequestId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Create message
	 *
	 * @param aModelMap map with output data
	 * @param aNewFinancialApprovalRequestMessageITO new msg object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createFinancialApprovalRequestMessage" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createFinancialApprovalRequestMessage(
			ModelMap aModelMap,
			@Valid BCcgdNewFinancialApprovalRequestMessageITO aNewFinancialApprovalRequestMessageITO,
			BindingResult aBindingResult) {

		BCcDataId id = approvalAuthorizationRuleFacade.createFinancialApprovalRequestMessage(aNewFinancialApprovalRequestMessageITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, id);
	}
}
