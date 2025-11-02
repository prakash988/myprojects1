package com.bcpraha.prj.psafs.bl.common.to.protocol.type;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolTypeItemOTO}
 * </p>
 * <p>
 * Description: protocol type item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/18/2020 4:04 PM
 */
@BlTO
@PlTO(idProperty = "protocolTypeId")
public interface BCiProtocolTypeItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol type id
	 */
	BCcDataId getProtocolTypeId();

	/**
	 * @return protocol type code
	 */
	String getProtocolTypeCode();

	/**
	 * @return protocol type name
	 */
	String getProtocolTypeName();

	/**
	 * @return protocol level
	 */
	BCnProtocolLevel getProtocolLevel();

	/**
	 * @return sales type
	 */
	BCnProtocolSalesType getSalesType();

	/**
	 * @return buyback type
	 */
	BCnProtocolBuybackType getBuybackType();

	/**
	 * @return protocol behavior
	 */
	BCnProtocolBehavior getProtocolBehavior();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return origin type
	 */
	BCnDataOriginType getOriginType();

	/**
	 * @return protocol type state
	 */
	BCnDataLifecycleState getProtocolTypeState();

	/**
	 * @return created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();
}

