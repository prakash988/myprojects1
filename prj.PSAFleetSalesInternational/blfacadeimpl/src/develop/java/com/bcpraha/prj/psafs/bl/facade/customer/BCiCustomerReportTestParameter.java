package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;

/**
 * <p>
 * Title: {@link BCiCustomerReportTestParameter}
 * </p>
 * <p>
 * Description: Customer protocol report test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2021 10:22
 */
public interface BCiCustomerReportTestParameter {

	/**
	 * Gets customer report part list.
	 *
	 * @return the customer report part list
	 */
	List<BCnCustomerReportPart> getCustomerReportPartList();

	/**
	 * @return customer report type
	 */
	BCnCustomerReportType getCustomerReportType();

	/**
	 * @return leaser customer id
	 */
	BCcDataId getLeaserCustomerId();

	/**
	 * @return language id
	 */
	BCcDataId getLanguageId();

	/**
	 * Gets protocol id list.
	 *
	 * @return the protocol id list
	 */
	List<BCcDataId> getProtocolIdList();

	/**
	 * Gets bonus id list.
	 *
	 * @return the bonus id list
	 */
	List<BCcDataId> getBonusIdList();

	/**
	 * @return expected exceptions
	 */
	BCiCustomerReportExpectedExceptions getExpectedExceptions();

}
