package com.bcpraha.prj.psafs.pl.controller.admin;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.grid.BCnPaymentTermLeadTimeTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiPaymentTermFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdChangedPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdNewPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdPaymentTermApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcPaymentTermApprovalTypeJsonController}
 * </p>
 * <p>
 * Description: Controller for Payment Term Lead Time
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 06.05.2021 13:09
 */
@Controller
@RequestMapping(value = "/paymentTermApproval")
public class BCcPaymentTermApprovalTypeJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiPaymentTermFacade paymentTermFacade;

	/**
	 * Read detail.
	 *
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readPaymentTermApprovalTypeDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPaymentTermApprovalTypeDetail(
			ModelMap aModelMap) {

		BCiPaymentTermApprovalTypeDetailOTO detailOTO = paymentTermFacade.getPaymentTermApprovalTypeDetail();
		getJsonSerializer().fillConvertedBasicData(aModelMap, detailOTO);
	}

	/**
	 * Update
	 *
	 * @param aModelMap map with output data
	 * @param aPaymentTermApprovalTypeITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updatePaymentTermApprovalType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updatePaymentTermApprovalType(
			ModelMap aModelMap,
			@Valid BCcgdPaymentTermApprovalTypeITO aPaymentTermApprovalTypeITO,
			BindingResult aBindingResult) {

		paymentTermFacade.modifyPaymentTermApprovalType(aPaymentTermApprovalTypeITO);
	}

	/**
	 * Gets list
	 *
	 * @param aModelMap map with output data
	 * @param aExcludedPaymentTermApprovalAuthorizationGroupIdList id list ot exclude
	 */
	@RequestMapping(value = "/readAvailablePaymentTermApprovalAuthorizationGroupList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailablePaymentTermApprovalAuthorizationGroupList(
			ModelMap aModelMap,
			@RequestParam(value = "excludedPaymentTermApprovalAuthorizationGroupIdList") List<BCcDataId> aExcludedPaymentTermApprovalAuthorizationGroupIdList) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = paymentTermFacade.getAvailablePaymentTermApprovalAuthorizationGroupList(aExcludedPaymentTermApprovalAuthorizationGroupIdList);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}
}
