package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolMassCreationImportReportDataOTO}
 * </p>
 * <p>
 * Description: Protocol mass creation import report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.06.2023 17:03
 */
public interface BCiProtocolMassCreationImportReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the protocol base condition
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return protocol base condition code
	 */
	String getProtocolBaseConditionCode();

	/**
	 * @return protocol base condition name
	 */
	String getProtocolBaseConditionName();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return protocol type key value OTO
	 */
	String getProtocolTypeName();

	/**
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * @return the protocol level
	 */
	BCnProtocolLevel getProtocolLevel();

	/**
	 * @return the protocol sales type
	 */
	BCnProtocolSalesType getProtocolSalesType();

	/**
	 * @return promo code list
	 */
	List<String> getPromoCodeList();

	/**
	 * @return available protocol dealer access type list
	 */
	List<BCnProtocolDealerAccessType> getAvailableProtocolDealerAccessTypeList();

	/**
	 * @return is protocol account fields supported
	 */
	boolean isProtocolAccountingFieldsSupported();

	/**
	 * @return the valid since
	 */
	Date getDefaultProtocolValidSince();

	/**
	 * @return the valid until
	 */
	Date getDefaultProtocolValidUntil();
}
