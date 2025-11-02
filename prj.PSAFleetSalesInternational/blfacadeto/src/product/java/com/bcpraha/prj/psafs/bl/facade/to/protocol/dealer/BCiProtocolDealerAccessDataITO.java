package com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityITO;

/**
 * <p>
 * Title: {@link BCiProtocolDealerAccessDataITO}
 * </p>
 * <p>
 * Description: Protocol dealer access data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 27. 11. 2013 8:40:37
 */
@BlTO
public interface BCiProtocolDealerAccessDataITO extends BCiInputDataObject, BCiOpportunityITO {

	/**
	 * @return the protocol dealer access type
	 */
	@Nullable(false)
	BCnProtocolDealerAccessType getProtocolDealerAccessType();

	/**
	 * @return the list of selected dealers. It make sense only if the protocol dealer access type is {@link BCnProtocolDealerAccessType#ACCESSIBLE_FOR_PARTICULAR_DEALERS}
	 */
	@Nullable(false)
	@Valid
	List<BCiProtocolDealerAccessItemITO> getDealerList();

}
