package com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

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
 * Title: {@link BCiProtocolLeaserDataOTO}
 * </p>
 * <p>
 * Description: Protocol leaser data OTO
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
public interface BCiProtocolLeaserDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the protocol
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE)
	BCcDataId getProtocolId();

	/**
	 * @return the "leaser mandatory" flag
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.IS_LEASER_MANDATORY_NULLABLE)
	boolean isLeaserMandatory();

	/**
	 * @return the list of selected leasers
	 */
	@Valid
	@Nullable(value = false)
	List<BCiProtocolLeaserItemOTO> getLeaserList();

	/**
	 * @return the maximal value for the protocol leaser "valid until" attribute
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.VALID_UNTIL_NULLABLE)
	Date getMaximalValidUntil();

	/* Field permission */

	/**
	 * @return protocol leaser TCO code field permission level
	 */
	BCnPermissionLevel getProtocolLeaserTcoCodeFieldPermissionLevel();

	/* Action securities */

	/**
	 * Indicates whether "protocol leaser data" can be modified or not
	 *
	 * @return permission level for the "protocol leaser data" modification
	 */
	BCnPermissionLevel getProtocolLeaserDataModificationPermissionLevel();

	/**
	 * Indicates whether "protocol leaser" can be added or not
	 *
	 * @return permission level for the "protocol leaser" adding
	 */
	BCnPermissionLevel getProtocolLeaserAddingPermissionLevel();

}
