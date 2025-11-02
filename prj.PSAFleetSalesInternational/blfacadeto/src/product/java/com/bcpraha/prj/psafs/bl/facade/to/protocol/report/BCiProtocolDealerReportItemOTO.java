package com.bcpraha.prj.psafs.bl.facade.to.protocol.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolDealerReportItemOTO}
 * </p>
 * <p>
 * Description: The protocol dealer report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.05.2021 11:36
 */
public interface BCiProtocolDealerReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the dealer name
	 */
	String getDealerName();

	/**
	 * @return the dealer number
	 */
	String getDealerNumber();

	/**
	 * @return the city
	 */
	String getCity();

	/**
	 * @return the city
	 */
	String getZip();

	/**
	 * @return the formatted valid since date
	 */
	String getValidSinceValue();

	/**
	 * @return the formatted valid until date
	 */
	String getValidUntilValue();

}
