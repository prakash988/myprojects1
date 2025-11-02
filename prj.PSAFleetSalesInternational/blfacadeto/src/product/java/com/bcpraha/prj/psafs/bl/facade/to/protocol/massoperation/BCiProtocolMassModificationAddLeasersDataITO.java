package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationAddLeasersDataITO}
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
public interface BCiProtocolMassModificationAddLeasersDataITO extends BCiInputDataObject {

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
	List<BCcDataId> getLeaserIdList();

}
