package com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount;

import java.util.List;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiCentralAccountDetailOTO}
 * </p>
 * <p>
 * Description: Central account detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 10.07.2024 12:35
 */
@PlTO
public interface BCiCentralAccountDetailOTO extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiVersionable {

	/**
	 * Retrieves the central account ID.
	 *
	 * @return central account id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.CENTRAL_ACCOUNT_ID_NULLABLE)
	BCcDataId getCentralAccountId();

	/**
	 * Retrieves the RRDI number.
	 *
	 * @return RRDI number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.RRDI_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.RRDI_NUMBER_LENGTH)
	String getRrdiNumber();

	/**
	 * Retrieves the WebDAC number.
	 *
	 * @return WebDAC number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.WEBDAC_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.WEBDAC_NUMBER_LENGTH)
	String getWebdacNumber();

	/**
	 * Retrieves the name of the account.
	 *
	 * @return account name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ACCOUNT_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ACCOUNT_NAME_LENGTH)
	String getAccountName();

	/**
	 * Retrieves selected sales type list
	 *
	 * @return selected sales type list
	 */
	@NotNull
	List<BCnProtocolSalesType> getProtocolSalesTypeList();

	/**
	 * Retrieves list of available sales types
	 *
	 * @return list of available sales types
	 */
	@NotNull
	List<BCnProtocolSalesType> getAvailableProtocolSalesTypeList();

	/* Security actions */

	/**
	 * Retrieves permission level for central account modification
	 *
	 * @return permission level for central account modification
	 */
	BCnPermissionLevel getCentralAccountModificationPermissionLevel();

	/**
	 * Retrieves permission level for central account deletion
	 *
	 * @return permission level for central account deletion
	 */
	BCnPermissionLevel getCentralAccountDeletionPermissionLevel();

}
