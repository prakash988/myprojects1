package com.bcpraha.prj.psafs.bl.facade.to.protocol.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolBuybackReportItemOTO}
 * </p>
 * <p>
 * Description: The protocol buyback report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 30.05.2022 10:00
 */
public interface BCiProtocolBuybackReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the car model description
	 */
	String getCarModelDescription();

	/**
	 * @return the minimal retentions
	 */
	Integer getMinimalRetentionInMonths();

	/**
	 * @return the maximal mileage
	 */
	Integer getMaximalMileage();
}
