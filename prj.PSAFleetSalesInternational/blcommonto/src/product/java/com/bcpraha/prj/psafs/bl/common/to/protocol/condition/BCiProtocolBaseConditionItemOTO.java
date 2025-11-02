package com.bcpraha.prj.psafs.bl.common.to.protocol.condition;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionItemOTO}
 * </p>
 * <p>
 * Description: Protocol base condition item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/20/2020 10:54 AM
 */
@BlTO
@PlTO(idProperty = "protocolBaseConditionId")
public interface BCiProtocolBaseConditionItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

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
	 * @return protocol base condition code
	 */
	String getProtocolBaseConditionCode();

	/**
	 * @return protocol base condition name
	 */
	String getProtocolBaseConditionName();

	/**
	 * @return the state
	 */
	BCnProtocolBaseConditionState getState();

	/**
	 * @return the name of the protocol type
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
	 * @return protocol behavior
	 */
	BCnProtocolBehavior getProtocolBehavior();

	/**
	 * @return the car model set code
	 */
	String getCarModelSetCode();

	/**
	 * @return the name of the car model set
	 */
	String getCarModelSetName();

	/**
	 * @return the defaultPromoCodes
	 */
	String getDefaultPromoCodes();

	/**
	 * @return the availablePromoCodes
	 */
	String getAvailablePromoCodes();

	/**
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * @return the created at
	 */
	Date getCreatedAt();

	/**
	 * @return the created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

	/**
	 * @return scoring group name
	 */
	String getScoringGroupName();

	/**
	 * @return scoring level
	 */
	Integer getScoringLevel();
}
