package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiSelectableItemOTO;

/**
 * <p>
 * Title: {@link BCiAvailableProtocolMassModificationProtocolItemOTO}
 * </p>
 * <p>
 * Description: Available protocol mass modification protocol item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.04.2024 12:50
 */
@BlTO
@PlTO(idProperty = "protocolId")
public interface BCiAvailableProtocolMassModificationProtocolItemOTO extends BCiSelectableItemOTO {

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return is confidential
	 */
	boolean isConfidential();

	/**
	 * @return customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the customerCode
	 */
	String getCustomerCode();

	/**
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the customer legal name
	 */
	String getCustomerLegalName();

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
	 * @return the username of the owner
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
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

	/**
	 * @return select able
	 */
	boolean isSelectable();

	/**
	 * @return invalid reason
	 */
	String getInvalidReasons();

}
