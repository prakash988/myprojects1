package com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionHistoryItemOTO}
 * </p>
 * <p>
 * Description: protocol base condition history item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/7/2021 9:41 AM
 */
@PlTO(idProperty = "protocolBaseConditionHistoryId")
public interface BCiProtocolBaseConditionHistoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol base condition history id
	 */
	BCcDataId getProtocolBaseConditionHistoryId();

	/**
	 * @return protocol base condition name
	 */
	String getProtocolBaseConditionName();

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
	 * @return car model set name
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
	 * @return document id
	 */
	BCcDataId getDocumentId();

	/**
	 * @return document name
	 */
	String getDocumentName();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return state
	 */
	BCnProtocolBaseConditionState getState();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();
}
