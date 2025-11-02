package com.bcpraha.prj.psafs.bl.facade.to.bonus.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;

/**
 * <p>
 * Title: {@link BCiBonusProtocolItemOTO}
 * </p>
 * <p>
 * Description: Bonus protocol item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.07.2021 21:28
 */
@PlTO
public interface BCiBonusProtocolItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return the customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the protocolCode
	 */
	String getProtocolCode();

	/**
	 * @return the protocolTypeName
	 */
	String getProtocolTypeName();

	/**
	 * @return the protocolLevel
	 */
	BCnProtocolLevel getProtocolLevel();

	/**
	 * @return the protocolSalesType
	 */
	BCnProtocolSalesType getProtocolSalesType();

	/**
	 * @return the promoCodes
	 */
	String getPromoCodes();

	/**
	 * @return the currentCarCount
	 */
	Integer getCurrentCarCount();

	/**
	 * @return the targetCarCount
	 */
	Integer getTargetCarCount();

	/**
	 * @return the ownerUserName
	 */
	String getOwnerUserName();

	/**
	 * @return the validSince
	 */
	Date getValidSince();

	/**
	 * @return the validUntil
	 */
	Date getValidUntil();

	/**
	 * @return the protocolState
	 */
	BCnProtocolState getProtocolState();

	/**
	 * @return is exported
	 */
	boolean isExported();

	/**
	 * @return the permission level for removing the protocol from the list
	 */
	BCnPermissionLevel getBonusProtocolRemovalPermissionLevel();

}
