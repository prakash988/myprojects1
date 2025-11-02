package com.bcpraha.prj.psafs.bl.facade.to.protocol.discount;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyDataOTO;

/**
 * <p>
 * Title: {@link BCiProtocolDiscountDataOTO}
 * </p>
 * <p>
 * Description: Protocol discount data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 5. 10. 2020 23:42:37
 */
@PlTO
@BlTO
public interface BCiProtocolDiscountDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the protocol
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE)
	BCcDataId getProtocolId();

	/**
	 * @return the default reference date
	 */
	Date getDefaultReferenceDate();

	/**
	 * @return the minimal reference date
	 */
	@NotNull
	Date getMinimalReferenceDate();

	/**
	 * @return the maximal reference date
	 */
	@NotNull
	Date getMaximalReferenceDate();

	/**
	 * @return the list of available protocol periods
	 */
	@NotNull
	@Valid
	List<BCiKeyValueOTO<Date, String>> getAvailableProtocolPeriodList();

	/**
	 * @return profitability study
	 */
	@Valid
	BCiProfitabilityStudyDataOTO getProfitabilityStudyData();

	/* Action securities */

	/**
	 * Indicates whether "protocol discount data" can be modified or not
	 *
	 * @return permission level for the "protocol discount data" modification
	 */
	BCnPermissionLevel getProtocolDiscountDataModificationPermissionLevel();

	/**
	 * Indicates whether "protocol request" can be created or not
	 *
	 * @return permission level for the "protocol request" creation
	 */
	BCnPermissionLevel getProtocolRequestCreationPermissionLevel();

	/* Fields securities */

	/**
	 * Indicates whether "protocol car model validity filter" is available or not
	 *
	 * @return permission level for the "protocol car model validity filter"
	 */
	BCnPermissionLevel getProtocolCarModelValidityFieldPermissionLevel();

}
