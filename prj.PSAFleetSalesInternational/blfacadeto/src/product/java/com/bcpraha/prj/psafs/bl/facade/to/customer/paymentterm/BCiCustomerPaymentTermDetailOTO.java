package com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm;

import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermDetailOTO}
 * </p>
 * <p>
 * Description: Customer payment term detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.03.2023 12:32
 */
@PlTO
@BlTO
public interface BCiCustomerPaymentTermDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return customer id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_PAYMENT_TERM_ID_NULLABLE)
	BCcDataId getCustomerPaymentTermId();

	/**
	 * @return customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return customer vat ident
	 */
	String getCustomerVatIdent();

	/**
	 * @return payment term lead time type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getPaymentTermLeadTimeType();

	/**
	 * @return payment term lead time
	 */
	@Nullable(value = false/*BCcgTOConstraintMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_NULLABLE*/)
	BCiKeyValueOTO<BCcDataId, Integer> getPaymentTermLeadTime();

	/**
	 * @return the valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/* Validation */

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/* Permissions */

	/**
	 * @return modification permission level
	 */
	BCnPermissionLevel getCustomerPaymentTermModificationPermissionLevel();

}
