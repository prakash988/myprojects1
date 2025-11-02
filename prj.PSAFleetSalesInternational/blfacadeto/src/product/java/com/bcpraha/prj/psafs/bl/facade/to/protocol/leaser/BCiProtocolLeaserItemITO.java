package com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolLeaserItemITO}
 * </p>
 * <p>
 * Description: Protocol leaser item ITO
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
@PlTO
public interface BCiProtocolLeaserItemITO extends BCiInputDataObject {

	/**
	 * @return the leaser (customer) identifier
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_LEASER_ENTITY.CUSTOMER_LEASER_ID_NULLABLE)
	BCcDataId getLeaserId();

	/**
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	Date getValidUntil();

}
