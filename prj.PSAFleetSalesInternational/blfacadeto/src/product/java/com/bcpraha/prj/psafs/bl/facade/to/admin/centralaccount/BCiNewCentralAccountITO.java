package com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewCentralAccountITO}
 * </p>
 * <p>
 * Description: new central account ito
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 10.07.2024 14:41
 */
@BlTO
@PlTO
public interface BCiNewCentralAccountITO extends BCiCentralAccountITO {

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMandantId();

	/**
	 * Retrieves the RRDI number.
	 *
	 * @return RRDI number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.RRDI_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.RRDI_NUMBER_LENGTH)
	String getRrdiNumber();

}
