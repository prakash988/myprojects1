package com.bcpraha.prj.psafs.bl.facade.extsys;

import java.util.Date;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCigdOpvWorkflowDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCnOpvWorkflowType;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;

/**
 * <p>
 * Title: {@link BCcExternalSystemTOHelper}
 * </p>
 * <p>
 * Description: External system TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 939 $
 * @date 17.3.2014 13:44:50
 */
@Service
public class BCcExternalSystemTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiDealerPersonDetailOTO}
	 *
	 * @param aOpvWorkflowDataOTO TO to fill
	 * @param aWorkflowType Type of the OPV work flow
	 * @param aOpvExternalSystemId Identifier of the external system
	 * @param aOpvCustomerIdent Identification of the OPV customer
	 * @param aOpvBusinessCustomerNumber Business customer number from the OPV
	 * @param aOpvCustomerName Name of the customer in the OPV
	 * @param aOpvStreet Street in the OPV
	 * @param aOpvStreetNumber Street number in the OPV
	 * @param aOpvCity City in the OPV
	 * @param aOpvZip Zip in the OPV
	 * @param aOpvSalesContractDate the date of the sales contract of the car
	 * @param aOpvCarOrderNumber the order number of the car
	 * @param aOpvLcdvCode the lcdv code
	 * @param aOpvCustomerContractUsageType usage type
	 * @param aCustomerEO internal customer data
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @param aCustomerCreationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdOpvWorkflowDataOTO fillOpvWorkflowDataOTO(
			BCigdOpvWorkflowDataOTO aOpvWorkflowDataOTO,
			BCnOpvWorkflowType aWorkflowType,
			BCcDataId aOpvExternalSystemId,
			String aOpvCustomerIdent,
			String aOpvBusinessCustomerNumber,
			String aOpvCustomerName,
			String aOpvStreet,
			String aOpvStreetNumber,
			String aOpvCity,
			String aOpvZip,
			Date aOpvSalesContractDate,
			String aOpvCarOrderNumber,
			String aOpvLcdvCode,
			String aOpvCustomerContractUsageType,
			BCcCustomerEO aCustomerEO,
			BCcDataId aCustomerContractId,
			BCcDataId aCarBonusApplicationId,
			BCnPermissionLevel aCustomerCreationPermissionLevel) {

		aOpvWorkflowDataOTO.setWorkflowType(aWorkflowType);
		aOpvWorkflowDataOTO.setOpvExternalSystemId(aOpvExternalSystemId);
		aOpvWorkflowDataOTO.setOpvCustomerIdent(aOpvCustomerIdent);
		aOpvWorkflowDataOTO.setOpvBusinessCustomerNumber(aOpvBusinessCustomerNumber);
		aOpvWorkflowDataOTO.setOpvCustomerName(aOpvCustomerName);
		aOpvWorkflowDataOTO.setOpvStreet(aOpvStreet);
		aOpvWorkflowDataOTO.setOpvStreetNumber(aOpvStreetNumber);
		aOpvWorkflowDataOTO.setOpvCity(aOpvCity);
		aOpvWorkflowDataOTO.setOpvZip(aOpvZip);
		aOpvWorkflowDataOTO.setOpvSalesContractDate(aOpvSalesContractDate);
		aOpvWorkflowDataOTO.setOpvCarOrderNumber(aOpvCarOrderNumber);

		aOpvWorkflowDataOTO.setOpvLcdvCode(aOpvLcdvCode);
		aOpvWorkflowDataOTO.setOpvCustomerContractUsageType(aOpvCustomerContractUsageType);

		aOpvWorkflowDataOTO.setCustomerId(aCustomerEO == null ? null : aCustomerEO.getCustomerId());
		aOpvWorkflowDataOTO.setCustomerName(aCustomerEO == null ? null : aCustomerEO.getCustomerName());
		aOpvWorkflowDataOTO.setBusinessCustomerNumber(aCustomerEO == null ? null : aCustomerEO.getBusinessCustomerNumber());
		aOpvWorkflowDataOTO.setCustomerContractId(aCustomerContractId);
		aOpvWorkflowDataOTO.setCarBonusApplicationId(aCarBonusApplicationId);

		aOpvWorkflowDataOTO.setCustomerCreationPermissionLevel(aCustomerCreationPermissionLevel);

		return aOpvWorkflowDataOTO;
	}

}
