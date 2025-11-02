package com.bcpraha.prj.psafs.bl.facade.to.customer.report;

import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;

/**
 * <p>
 * Title: {@link BCiCustomerReportITO}
 * </p>
 * <p>
 * Description: The customer report ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 27.05.2021 11:51
 */
@PlTO
public interface BCiCustomerReportITO extends BCiInputDataObject {

	/**
	 * @return the customer identifier
	 */
	@NotNull
	BCcDataId getCustomerId();

	/**
	 * @return customer report type
	 */
	@NotNull
	BCnCustomerReportType getCustomerReportType();

	/**
	 * @return customer leaser id
	 */
	BCcDataId getCustomerLeaserId();

	/**
	 * @return language identifier
	 */
	@NotNull
	BCcDataId getLanguageId();

	/**
	 * @return report part list
	 */
	@NotNull
	List<BCnCustomerReportPart> getCustomerReportPartList();

	// Protocol section

	/**
	 * Gets protocol valid since.
	 *
	 * @return the protocol valid since
	 */
	Date getProtocolValidSince();

	/**
	 * Gets protocol valid until.
	 *
	 * @return the protocol valid until
	 */
	Date getProtocolValidUntil();

	/**
	 * @return only protocol car models in given valid period
	 */
	boolean isProtocolValidityPeriodFilterUsedForCarModels();

	/**
	 * @return protocol list
	 */
	@NotNull
	List<BCcDataId> getProtocolList();

	// Bonus section

	/**
	 * Gets bonus valid since.
	 *
	 * @return the bonus valid since
	 */
	Date getBonusValidSince();

	/**
	 * Gets bonus valid until.
	 *
	 * @return the bonus valid until
	 */
	Date getBonusValidUntil();

	/**
	 * @return bonus list
	 */
	@NotNull
	List<BCcDataId> getBonusList();

	/**
	 * @return comment
	 */
	String getComment();

}
