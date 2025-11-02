package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiOpvWorkflowDataOTO}
 * </p>
 * <p>
 * Description: OPV workflow data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 17. 3. 2014 8:43:37
 */
@PlTO
public interface BCiOpvWorkflowDataOTO extends BCiOutputDataObject {

	/**
	 * @return type of the OPV workflow
	 */
	@NotNull
	BCnOpvWorkflowType getWorkflowType();

	/**
	 * @return the identifier of the OPV external system
	 */
	BCcDataId getOpvExternalSystemId();

	/**
	 * @return the identification of the customer in the OPV
	 */
	@NotNull
	String getOpvCustomerIdent();

	/**
	 * @return the business customer number from the OPV
	 */
	String getOpvBusinessCustomerNumber();

	/**
	 * @return the customer name from the OPV
	 */
	String getOpvCustomerName();

	/**
	 * @return the street from the OPV
	 */
	String getOpvStreet();

	/**
	 * @return the street number from the OPV
	 */
	String getOpvStreetNumber();

	/**
	 * @return the city from the OPV
	 */
	String getOpvCity();

	/**
	 * @return the zip from the OPV
	 */
	String getOpvZip();

	/**
	 * @return the date of the sales contract of the car
	 */
	Date getOpvSalesContractDate();

	/**
	 * @return the order number of the car
	 */
	String getOpvCarOrderNumber();

	/**
	 * @return lcdv code
	 */
	String getOpvLcdvCode();

	/**
	 * @return customer contract usage type
	 */
	String getOpvCustomerContractUsageType();

	/**
	 * @return the identifier of the customer
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the name of the customer
	 */
	String getCustomerName();

	/**
	 * @return the business customer number from the associated customer
	 */
	String getBusinessCustomerNumber();

	/**
	 * @return Identifier of the customer contract
	 */
	BCcDataId getCustomerContractId();

	/**
	 * @return the identifier of the car bonus application
	 */
	BCcDataId getCarBonusApplicationId();

	/* Action securities */

	/**
	 * Indicates whether a new "customer" can be created or not
	 *
	 * @return permission level for the "customer" creation
	 */
	BCnPermissionLevel getCustomerCreationPermissionLevel();

}
