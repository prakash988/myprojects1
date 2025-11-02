package com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPaymentTermLeadTimeTypeRestrictionOTO}
 * </p>
 * <p>
 * Description: Payment term lead time type restriction OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.03.2023 10:49
 */
@PlTO
public interface BCiPaymentTermLeadTimeTypeRestrictionOTO extends BCiOutputDataObject {

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.MARKET_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * @return market name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.MARKET_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.MARKET_NAME_LENGTH)
	String getMarketName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return market restriction field permission level
	 */
	BCnPermissionLevel getMarketRestrictionFieldPermissionLevel();

}
