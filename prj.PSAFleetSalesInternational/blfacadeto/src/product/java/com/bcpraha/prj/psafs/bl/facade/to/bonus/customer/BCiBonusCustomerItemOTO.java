package com.bcpraha.prj.psafs.bl.facade.to.bonus.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCnCustomerMarketDependentCareType;

/**
 * <p>
 * Title: {@link BCiBonusCustomerItemOTO}
 * </p>
 * <p>
 * Description: Bonus customer item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.07.2021 21:27
 */
@PlTO
public interface BCiBonusCustomerItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customer identifier
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the customer code
	 */
	String getCustomerCode();

	/**
	 * @return the national identification
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return the customerType
	 */
	BCnCustomerType getCustomerType();

	/**
	 * @return is leaser
	 */
	Boolean getIsLeaser();

	/**
	 * @return care type
	 */
	BCnCustomerMarketDependentCareType getCareType();

	/**
	 * @return the ownerUserName
	 */
	String getOwnerUserName();

	/**
	 * @return the permission level for removing the customer from the list
	 */
	BCnPermissionLevel getBonusCustomerRemovalPermissionLevel();
}
