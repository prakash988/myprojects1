package com.bcpraha.prj.psafs.bl.facade.to.protocol.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelVersionReportDataOTO}
 * </p>
 * <p>
 * Description: Protocol car model version report data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.02.2022 14:46
 */
public interface BCiProtocolCarModelVersionReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return customer code
	 */
	String getCustomerCode();

	/**
	 * @return currency symbol
	 */
	String getCurrencySymbol();

	/**
	 * @return protocol car model version list
	 */
	List<BCiProtocolCarModelVersionReportItemOTO> getProtocolCarModelVersionList();

}
