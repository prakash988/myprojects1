package com.bcpraha.prj.psafs.bl.facade.admin.centralaccount;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;

/**
 * <p>
 * Title: {@link BCiCentralAccountTestParameter}
 * </p>
 * <p>
 * Description: Central account test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.07.2024 13:03
 */
public interface BCiCentralAccountTestParameter extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiCentralAccountExpectedExceptions> {

	/**
	 * Gets central account id
	 *
	 * @return central account id
	 */
	BCcDataId getCentralAccountId();

	/**
	 * Gets id
	 *
	 * @return id
	 */
	BCcDataId getMarketId();

	/**
	 * Gets id
	 *
	 * @return id
	 */
	BCcDataId getMandantId();

	/**
	 * Gets rrdi number
	 *
	 * @return rrdi number
	 */
	String getRrdiNumber();

	/**
	 * Gets search pattern
	 *
	 * @return search pattern
	 */
	String getSearchPattern();

	/**
	 * Gets Protocol sales type list
	 *
	 * @return Protocol sales type list
	 */
	List<BCnProtocolSalesType> getProtocolSalesTypeList();

	/**
	 * Gets expected count
	 *
	 * @return expected count
	 */
	Integer getExpectedAvailableMarketCount();

	/**
	 * Gets expected count
	 *
	 * @return expected count
	 */
	Integer getExpectedAvailableMandantCount();

	/**
	 * Gets expected count
	 *
	 * @return expected count
	 */
	Integer getExpectedAvailableFilterMarketNameCount();

	/**
	 * Gets expected count
	 *
	 * @return expected count
	 */
	Integer getExpectedAvailableFilterMandantCount();

	/**
	 * Gets expected count
	 *
	 * @return expected count
	 */
	Integer getExpectedAvailableFilterProtocolSalesTypeCount();

	/**
	 * Gets expected count
	 *
	 * @return expected count
	 */
	Integer getExpectedRrdiNumberCount();
	/**
	 * Gets expected central account browse view item count
	 *
	 * @return expected central account browse view item count
	 */
	Integer getExpectedCentralAccountBrowseViewItemCount();

}
