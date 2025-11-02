package com.bcpraha.prj.psafs.bl.core.protocol;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestResponsibleUserCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;

/**
 * <p>
 * Title: {@link BCiProtocolRequestSecurityCondition}
 * </p>
 * <p>
 * Description: protocol request security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/18/2020 4:42 PM
 */
public interface BCiProtocolRequestSecurityCondition extends BCiGeneralMarketMandantSecurityCondition {

	/**
	 * @return the "confidential" flag
	 */
	Boolean getIsConfidential();

	/**
	 * @return protocol level
	 */
	BCnProtocolLevel getProtocolLevel();

	/**
	 * @return dealer id list
	 */
	List<BCcDataId> getDealerIdList();

	/**
	 * @return protocol request type list
	 */
	List<BCnProtocolRequestType> getProtocolRequestTypeList();

	/**
	 * @return responsuble user condition
	 */
	BCiProtocolRequestResponsibleUserCondition getResponsibleUserCondition();

}
