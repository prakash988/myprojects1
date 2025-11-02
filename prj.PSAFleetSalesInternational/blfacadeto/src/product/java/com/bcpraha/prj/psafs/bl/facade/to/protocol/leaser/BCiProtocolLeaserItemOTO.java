package com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolLeaserItemOTO}
 * </p>
 * <p>
 * Description: The protocol leaser item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.10.2020 20:39
 */
@PlTO(idProperty = "leaserId")
@BlTO
public interface BCiProtocolLeaserItemOTO extends BCiOutputDataObject {

	/**
	 * @return the leaser (customer) identifier
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_LEASER_ENTITY.CUSTOMER_LEASER_ID_NULLABLE)
	BCcDataId getLeaserId();

	/**
	 * @return the national identification
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE)
	String getLeaserNationalIdent();

	/**
	 * @return the legal name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_NULLABLE)
	String getLeaserLegalName();

	/**
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid until value; NULL represents no limitation
	 */
	Date getMaximalValidUntil();

	/**
	 * @return is default validity period
	 */
	boolean isDefaultValidityPeriod();

	/**
	 * @return the state
	 */
	BCnDataLifecycleState getState();

	/**
	 * @return tco code
	 */
	String getTcoCode();

	/**
	 * @return the permission level for deactivation of the leaser
	 */
	BCnPermissionLevel getLeaserDeactivationPermissionLevel();

	/**
	 * @return the permission level for removing the leaser from the list
	 */
	BCnPermissionLevel getLeaserRemovalPermissionLevel();

}
