package com.bcpraha.prj.psafs.bl.facade.to.customer.report;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerReportDocumentItemOTO}
 * </p>
 * <p>
 * Description: Customer report document item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.05.2021 16:11
 */
@PlTO
public interface BCiCustomerReportDocumentItemOTO extends BCiOutputDataObject {

	/**
	 * Gets customer report document id.
	 *
	 * @return the customer report document id
	 */
	BCcDataId getCustomerReportDocumentId();

	/**
	 * Gets document id.
	 *
	 * @return the document id
	 */
	BCcDataId getDocumentId();

	/**
	 * Gets customer report part codes.
	 *
	 * @return the customer report part codes
	 */
	String getCustomerReportPartCodes();

	/**
	 * Gets description.
	 *
	 * @return the description
	 */
	String getDescription();

	/**
	 * Gets comment.
	 *
	 * @return the comment
	 */
	String getComment();

	/**
	 * Gets created at.
	 *
	 * @return the created at
	 */
	Date getCreatedAt();

	/**
	 * Gets created by user name.
	 *
	 * @return the created by user name
	 */
	String getCreatedByUserName();

}
