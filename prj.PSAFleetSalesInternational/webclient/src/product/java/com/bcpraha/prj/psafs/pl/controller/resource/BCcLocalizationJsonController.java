package com.bcpraha.prj.psafs.pl.controller.resource;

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
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusPaymentExportSelectionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusPaymentGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.bonus.BCiBonusFacade;
import com.bcpraha.prj.psafs.bl.facade.resource.BCiLocalizationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCcgdChangedBonusBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCcgdNewBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCcgdChangedBonusConfigurationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiAvailableBonusCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusCarModelAdditionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusConfigurationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusLevelITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusLevelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCcgdChangedBonusCustomerRecipientDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusCustomerRecipientDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdChangedBonusExclusionsDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionsDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCarModelExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerSubsidiaryExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiLeaserExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCcgdChangedBonusPaymentDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentExportSelectionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCcgdLocalizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCiLocalizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcLocalizationJsonController}
 * </p>
 * <p>
 * Description: Bonus Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 28.07.2021 15:33
 */
@Controller
@RequestMapping(value = "/localization")
public class BCcLocalizationJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiLocalizationFacade localizationFacade;


	// DETAIL ---------------------------------------------------------------------------------------------------------------------

	/**
	 * Get detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aResourceKeyId data ID identifying
	 */
	@RequestMapping(value = "/readLocalizationDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readLocalizationDetail(
			ModelMap aModelMap,
			@RequestParam("resourceKeyId") BCcDataId aResourceKeyId
	) {
		BCiLocalizationDetailOTO detail = this.localizationFacade.getLocalizationDetail(aResourceKeyId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Update data.
	 *
	 * @param aModelMap map with output data
	 * @param aLocalizationITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyLocalization" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyLocalization(
			ModelMap aModelMap,
			@Valid BCcgdLocalizationITO aLocalizationITO,
			BindingResult aBindingResult) {
		this.localizationFacade.modifyLocalization(aLocalizationITO);
	}

}