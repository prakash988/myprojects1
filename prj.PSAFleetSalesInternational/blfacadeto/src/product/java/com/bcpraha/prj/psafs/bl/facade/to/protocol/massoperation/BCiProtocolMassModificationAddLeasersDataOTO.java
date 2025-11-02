package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationAddLeasersDataOTO}
 * </p>
 * <p>
 * Description: The protocol mass modification "add leasers" data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 03.05.2024 10:50
 */
@PlTO
@BlTO
public interface BCiProtocolMassModificationAddLeasersDataOTO extends BCiOutputDataObject {

	/**
	 * @return the new valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ADD_LEASER_MASS_MODIFICATION_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the new valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ADD_LEASER_MASS_MODIFICATION_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return the list of leasers
	 */
	@NotNull
	@Valid
	List<BCiProtocolMassModificationLeaserKeyValueOTO> getLeaserList();

	/* Validation */

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/**
	 * @return the minimal valid until value; NULL represents no limitation
	 */
	Date getMinimalValidUntil();

	/**
	 * @return the maximal valid until value; NULL represents no limitation
	 */
	Date getMaximalValidUntil();

	/* Actions securities */

	/**
	 * Indicates whether "valid since" can be viewed/modified or not
	 *
	 * @return permission level for the "valid since" viewing/modification
	 */
	BCnPermissionLevel getValidSinceFieldPermissionLevel();

	/**
	 * Indicates whether "valid until" can be viewed/modified or not
	 *
	 * @return permission level for the "valid until" viewing/modification
	 */
	BCnPermissionLevel getValidUntilFieldPermissionLevel();

	/**
	 * Indicates whether "leaser list" can be viewed/modified or not
	 *
	 * @return permission level for the "leaser list" viewing/modification
	 */
	BCnPermissionLevel getLeaserListFieldPermissionLevel();
}
