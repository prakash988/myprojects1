package com.bcpraha.prj.psafs.bl.common.to.extsys.c1st;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;

/**
 * <p>
 * Title: {@link BCiC1stProtocolUpdateRequestITO}
 * </p>
 * <p>
 * Description: C1st Protocol Update Request ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.10.2022 11:08
 */
public interface BCiC1stProtocolUpdateRequestITO extends BCiC1stCommonUpdateRequestITO, BCiInputDataObject {

	/**
	 * Gets mandant code.
	 *
	 * @return the mandant code
	 */
	String getMandantCode();

	/**
	 * Gets market code.
	 *
	 * @return the market code
	 */
	String getMarketCode();

	/**
	 * Gets c 1 st opportunity code.
	 *
	 * @return the c 1 st opportunity code
	 */
	String getC1stOpportunityCode();

	/**
	 * Gets c 1 st protocol code.
	 *
	 * @return the c 1 st protocol code
	 */
	String getC1stProtocolCode();

	/**
	 * Gets c 1 st customer code.
	 *
	 * @return the c 1 st customer code
	 */
	String getC1stCustomerCode();

	/**
	 * Gets protocol portfolio data.
	 *
	 * @return the protocol portfolio data
	 */
	String getProtocolPortfolioData();

	/**
	 * Gets protocol portfolio owner.
	 *
	 * @return the protocol portfolio owner
	 */
	String getProtocolPortfolioOwner();

	/**
	 * Gets protocol code.
	 *
	 * @return the protocol code
	 */
	String getProtocolCode();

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
	 * Gets protocol state.
	 *
	 * @return the protocol state
	 */
	BCnProtocolState getProtocolState();

	/**
	 * Gets protocol state changed at.
	 *
	 * @return the protocol state changed at
	 */
	Date getProtocolStateChangedAt();

	/**
	 * Gets protocol comment.
	 *
	 * @return the protocol comment
	 */
	String getProtocolComment();

	/**
	 * Gets protocol created by.
	 *
	 * @return the protocol created by
	 */
	String getProtocolCreatedBy();

	/**
	 * Gets protocol changed by.
	 *
	 * @return the protocol changed by
	 */
	String getProtocolChangedBy();

	/**
	 * Gets protocol request code.
	 *
	 * @return the protocol request code
	 */
	String getProtocolRequestCode();

	/**
	 * Gets protocol request type.
	 *
	 * @return the protocol request type
	 */
	BCnProtocolRequestType getProtocolRequestType();

	/**
	 * Gets opportunity dealer rrdi code.
	 *
	 * @return the opportunity dealer rrdi code
	 */
	String getOpportunityDealerRrdiCode();

	/**
	 * Gets protocol request dealer rrdi code.
	 *
	 * @return the protocol request dealer rrdi code
	 */
	String getProtocolRequestDealerRrdiCode();

	/**
	 * Gets protocol all active discount line car count.
	 *
	 * @return the protocol all active discount line car count
	 */
	int getProtocolAllActiveDiscountLineCarCount();

	/**
	 * Gets protocol level.
	 *
	 * @return the protocol level
	 */
	BCnProtocolLevel getProtocolLevel();

	/**
	 * Gets protocol type name.
	 *
	 * @return the protocol type name
	 */
	String getProtocolTypeName();

	/**
	 * Gets protocol promo code list.
	 *
	 * @return the protocol promo code list
	 */
	List<String> getProtocolPromoCodeList();

	/**
	 * Gets protocol sales type.
	 *
	 * @return the protocol sales type
	 */
	BCnProtocolSalesType getProtocolSalesType();

	/**
	 * Gets protocol behavior.
	 *
	 * @return the protocol behavior
	 */
	BCnProtocolBehavior getProtocolBehavior();

	/**
	 * Gets protocol accessible by dealer rrdi code list.
	 *
	 * @return the protocol accessible by dealer rrdi code list
	 */
	List<String> getProtocolAccessibleByDealerRrdiCodeList();

}
