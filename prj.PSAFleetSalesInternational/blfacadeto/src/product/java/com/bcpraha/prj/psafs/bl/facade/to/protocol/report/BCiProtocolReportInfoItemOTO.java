package com.bcpraha.prj.psafs.bl.facade.to.protocol.report;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolReportInfoItemOTO}
 * </p>
 * <p>
 * Description: Protocol report info item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.05.2021 15:39
 */
@PlTO
public interface BCiProtocolReportInfoItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return is selected
	 */
	boolean isSelected();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return protocol code
	 */
	String getProtocolCode();

	/**
	 * @return protocol type name
	 */
	String getProtocolTypeName();

	/**
	 * @return protocol state
	 */
	BCnProtocolState getProtocolState();

	/**
	 * @return state color
	 */
	BCnProtocolReportProtocolStateColor getProtocolStateColor();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return protocol report state
	 */
	BCnProtocolReportState getProtocolReportState();

}
