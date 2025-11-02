package com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityAwareOTO;

/**
 * <p>
 * Title: {@link BCiProtocolDealerAccessDataOTO}
 * </p>
 * <p>
 * Description: Protocol dealer access data OTO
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
public interface BCiProtocolDealerAccessDataOTO extends BCiOutputDataObject, BCiVersionable, BCiOpportunityAwareOTO {

	/**
	 * @return the identifier of the protocol
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE)
	BCcDataId getProtocolId();

	/**
	 * @return the protocol dealer access type
	 */
	@Nullable(value = false)
	BCnProtocolDealerAccessType getProtocolDealerAccessType();

	/**
	 * @return the list of selected dealers. It make sense only if the protocol dealer access type is
	 *    {@link BCnProtocolDealerAccessType#ACCESSIBLE_FOR_PARTICULAR_DEALERS}
	 */
	@Valid
	@Nullable(value = false)
	List<BCiProtocolDealerAccessItemOTO> getDealerList();

	/* Available data */

	/**
	 * @return the list of available protocol dealer access types
	 */
	@Nullable(value = false)
	@Size(min = 1)
	List<BCnProtocolDealerAccessType> getAvailableProtocolDealerAccessType();

	/* Action securities */

	/**
	 * Indicates whether "protocol dealer access data" can be modified or not
	 *
	 * @return permission level for the "protocol dealer access data" modification
	 */
	BCnPermissionLevel getProtocolDealerAccessDataModificationPermissionLevel();

}
