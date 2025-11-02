package com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolAccountingDefinitionImportReportDataOTO}
 * </p>
 * <p>
 * Description: Protocol accounting definition template report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.05.2023 17:27
 */
public interface BCiProtocolAccountingDefinitionImportReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return user id
	 */
	BCcDataId getUserId();

	/**
	 * @return user ident
	 */
	String getUserIdent();

	/**
	 * @return user name
	 */
	String getUserName();

	/**
	 * @return current date
	 */
	Date getCurrentDate();

	/**
	 * @return report item list
	 */
	List<BCiProtocolAccountingDefinitionImportReportItemOTO> getReportItemList();

}
