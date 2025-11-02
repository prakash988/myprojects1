package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.math.BigDecimal;
import java.util.Date;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerProfileDataITO}
 * </p>
 * <p>
 * Description: Customer profile data ITO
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
public interface BCiCustomerProfileDataITO extends BCiInputDataObject {

	/* Customer profile */

	/**
	 * Gets employee count.
	 *
	 * @return the number of employees
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.EMPLOYEE_COUNT_NULLABLE)
	Integer getEmployeeCount();

	/**
	 * Is psa supplier boolean.
	 *
	 * @return is psa supplier
	 */
	boolean isPsaSupplier();

	/**
	 * Gets national turnover.
	 *
	 * @return the national turnover
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.NATIONAL_TURNOVER_NULLABLE)
	BigDecimal getNationalTurnover();

	/**
	 * Gets supplier turnover.
	 *
	 * @return the supplier turnover
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.SUPPLIER_TURNOVER_NULLABLE)
	BigDecimal getSupplierTurnover();

	/**
	 * Gets first contact date.
	 *
	 * @return the first contact date
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.FIRST_CONTACT_DATE_NULLABLE)
	Date getFirstContactDate();

	/**
	 * Gets currency id.
	 *
	 * @return the currency id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_CURRENCY_ID_NULLABLE)
	BCcDataId getCurrencyId();

	/* Car pool profile */

	/**
	 * Gets customer car pool profile.
	 *
	 * @return the customer car pool profile
	 */
	@Valid
	@Nullable(false)
	BCiCustomerCarPoolProfileITO getCustomerCarPoolProfile();

}
