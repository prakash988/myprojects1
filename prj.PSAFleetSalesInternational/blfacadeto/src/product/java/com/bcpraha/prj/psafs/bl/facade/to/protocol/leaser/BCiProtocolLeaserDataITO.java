package com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolLeaserDataITO}
 * </p>
 * <p>
 * Description: Protocol leaser data ITO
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
 * @date 13. 10. 2020 20:40:37
 */
@BlTO
public interface BCiProtocolLeaserDataITO extends BCiInputDataObject {

	/**
	 * @return the "leaser mandatory" flag
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.IS_LEASER_MANDATORY_NULLABLE)
	boolean isLeaserMandatory();

	/**
	 * @return the list of selected leasers.
	 */
	@Nullable(false)
	List<BCiProtocolLeaserItemITO> getLeaserList();

}
