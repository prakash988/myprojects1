package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiCurrencyKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiCustomerProfileDataOTO}
 * </p>
 * <p>
 * Description: Customer profile data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 27. 11. 2013 8:40:37
 */
@PlTO
@BlTO
public interface BCiCustomerProfileDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/* Customer profile */

	/**
	 * @return the number of employees
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.EMPLOYEE_COUNT_NULLABLE)
	Integer getEmployeeCount();

	/**
	 * @return is psa supplier
	 */
	boolean isPsaSupplier();

	/**
	 * @return the national turnover
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.NATIONAL_TURNOVER_NULLABLE)
	BigDecimal getNationalTurnover();

	/**
	 * @return the supplier turnover
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.SUPPLIER_TURNOVER_NULLABLE)
	BigDecimal getSupplierTurnover();

	/**
	 * @return the first contact date
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.FIRST_CONTACT_DATE_NULLABLE)
	Date getFirstContactDate();

	/**
	 * @return the currency
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_CURRENCY_ID_NULLABLE)
	BCiCurrencyKeyValueOTO getCurrency();

	/**
	 * @return name of the user who created the customer (profile)
	 */
	String getCustomerProfileCreatedByUserName();

	/**
	 * @return the date when the customer was created (profile)
	 */
	Date getCustomerProfileCreatedAt();

	/**
	 * @return name of the user who changed the customer profile data
	 */
	String getCustomerProfileChangedByUserName();

	/**
	 * @return the date when the customer profile data was changed
	 */
	Date getCustomerProfileChangedAt();

	/* Car pool profile */

	/**
	 * @return customer car pool profile
	 */
	@Valid
	@Nullable(false)
	BCiCustomerCarPoolProfileOTO getCustomerCarPoolProfile();

	/**
	 * @return customer scoring info
	 */
	@Valid
	@Nullable(false)
	BCiCustomerScoringInfoOTO getCustomerScoringInfo();

	/* Field permissions */

	/**
	 * Gets employee count field permission level
	 *
	 * @return employee count field permission level
	 */
	BCnPermissionLevel getEmployeeCountFieldPermissionLevel();

	/**
	 * @return BCnPermissionLevel
	 */
	BCnPermissionLevel getIsPsaSupplierFieldPermissionLevel();

	/**
	 * Gets national turnover field permission level
	 *
	 * @return national turnover field permission level
	 */
	BCnPermissionLevel getNationalTurnoverFieldPermissionLevel();

	/**
	 * Gets supplier turnover field permission level
	 *
	 * @return supplier turnover field permission level
	 */
	BCnPermissionLevel getSupplierTurnoverFieldPermissionLevel();

	/**
	 * Gets first contact date field permission level
	 *
	 * @return first contact date field permission level
	 */
	BCnPermissionLevel getFirstContactDateFieldPermissionLevel();

	/**
	 * Gets currency field permission level
	 *
	 * @return currency field permission level
	 */
	BCnPermissionLevel getCurrencyFieldPermissionLevel();

	/**
	 * Gets customer profile section permission level
	 *
	 * @return customer profile section permission level
	 */
	BCnPermissionLevel getCustomerProfileSectionPermissionLevel();

	/**
	 * Indicates whether "customer scoring info" can be viewed or not
	 *
	 * @return permission level for the "customer scoring info" viewing
	 */
	BCnPermissionLevel getCustomerScoringInfoViewingPermissionLevel();

	/* Action securities */

	/**
	 * Indicates whether "customer profile data" can be modified or not
	 *
	 * @return permission level for the "customer profile data" modification
	 */
	BCnPermissionLevel getCustomerProfileDataModificationPermissionLevel();

	/**
	 * @return list of field descriptors
	 */
	@Valid
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

}
