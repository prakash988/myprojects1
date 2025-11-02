package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiCustomerKeyValueOTO}</p>
 * <p>Description: Key value objects for customers.</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 22. 4. 2014 8:28:48
 */

@PlTO
public interface BCiCustomerKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return the customer code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_LENGTH)
	String getCustomerCode();

	/**
	 * @return the customer national ident
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	String getCustomerNationalIdent();

	/**
	 * @return the legal name of customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_LENGTH)
	String getCustomerLegalName();

	/**
	 * @return the leaser flag
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.IS_LEASER_NULLABLE)
	boolean isLeaser();

}
