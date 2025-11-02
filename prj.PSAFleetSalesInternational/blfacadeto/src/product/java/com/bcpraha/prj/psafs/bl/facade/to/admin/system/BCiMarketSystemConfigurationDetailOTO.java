package com.bcpraha.prj.psafs.bl.facade.to.admin.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiMarketSystemConfigurationDetailOTO}
 * </p>
 * <p>
 * Description: Market system configuration detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 02.11.2022 13:31
 */
@PlTO
@BlTO
public interface BCiMarketSystemConfigurationDetailOTO extends BCiOutputDataObject, BCiMarketContextAwareOTO, BCiVersionable {

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.MARKET_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * Gets market code.
	 *
	 * @return market code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.MARKET_CODE_NULLABLE)
	String getMarketCode();

	/**
	 * Gets market name.
	 *
	 * @return market name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.MARKET_NAME_NULLABLE)
	String getMarketName();

	/**
	 * Gets currency name.
	 *
	 * @return currency name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.CURRENCY_ID_NULLABLE)
	String getCurrencyName();

	/**
	 * Gets preferred language name.
	 *
	 * @return preferred language name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE)
	String getPreferredLanguageName();

	/**
	 * Gets time zone.
	 *
	 * @return time zone
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.TIME_ZONE_NULLABLE)
	String getTimeZone();

	/**
	 * @return distance unit type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.DISTANCE_UNIT_TYPE_NULLABLE)
	BCnDistanceUnitType getDistanceUnitType();

	/**
	 * Gets is C1st customer management supported.
	 *
	 * @return is C1st customer management supported
	 */
	boolean isC1stCustomerManagementSupported();

	/**
	 * Gets is protocol management supported.
	 *
	 * @return is protocol management supported
	 */
	boolean isProtocolManagementSupported();

	/**
	 * Gets is financial approval supported.
	 *
	 * @return is financial approval supported
	 */
	boolean isFinancialApprovalSupported();

	/**
	 * Gets is login enabled.
	 *
	 * @return is login enabled
	 */
	boolean isLoginEnabled();

	/**
	 * Indicates whether market mandant system configuration can be modified or not
	 *
	 * @return permission level for the market mandant system configuration modification
	 */
	BCnPermissionLevel getMarketSystemConfigurationBaseDataViewingPermissionLevel();

	/**
	 * Indicates whether market mandant system configuration can be modified or not
	 *
	 * @return permission level for the market mandant system configuration modification
	 */
	BCnPermissionLevel getMarketMandantSystemConfigurationListViewingPermissionLevel();

	/**
	 * @return permission level for the market mandant system configuration viewing
	 */
	BCnPermissionLevel getExternalSystemConfigurationListViewingPermissionLevel();

}
