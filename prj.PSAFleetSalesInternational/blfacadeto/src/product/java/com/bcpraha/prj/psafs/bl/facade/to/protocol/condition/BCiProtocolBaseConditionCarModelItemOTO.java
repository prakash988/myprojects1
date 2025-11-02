package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionCarModelItemOTO}
 * </p>
 * <p>
 * Description: Protocol Base Condition Car Model Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 26.03.2022 14:47
 */
@BlTO
@PlTO(idProperty = "protocolBaseConditionCarModelId")
public interface BCiProtocolBaseConditionCarModelItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol base condition car model ID
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return car model ID
	 */
	BCcDataId getCarModelId();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return default discount
	 */
	BCiBigDecimalCellValueOTO getDefaultDiscount();

	/**
	 * @return default dealer rest margin
	 */
	BCiBigDecimalCellValueOTO getDefaultDealerRestMargin();

	/**
	 * @return default dealer rest margin amount
	 */
	BCiBigDecimalCellValueOTO getDefaultDealerRestMarginAmount();

	/**
	 * @return default car model version ID
	 */
	BCcDataId getDefaultCarModelVersionId();

	/**
	 * @return default LCDV code
	 */
	String getDefaultCarModelVersionCode();

	/**
	 * @return default car model version name
	 */
	String getDefaultCarModelVersionName();

	/**
	 * @return currency symbol
	 */
	String getCurrencySymbol();

	/**
	 * @return the change timestamp for the whole record (cell values might contains their specific timestamps...)
	 */
	Long getChangeTimestamp();

	/**
	 * @return sort order
	 */
	Integer getSortOrder();

	/* Permissions */

	/**
	 * @return the permission level for the car model removing
	 */
	BCnPermissionLevel getProtocolBaseConditionCarModelRemovingPermissionLevel();

	/**
	 * @return permission level for accessing car model version list detail
	 */
	BCnPermissionLevel getProtocolBaseConditionCarModelVersionListViewingPermissionLevel();

	/**
	 * @return default car model version modification permission level
	 */
	BCnPermissionLevel getProtocolBaseConditionCarModelDefaultCarModelVersionModificationPermissionLevel();
}
