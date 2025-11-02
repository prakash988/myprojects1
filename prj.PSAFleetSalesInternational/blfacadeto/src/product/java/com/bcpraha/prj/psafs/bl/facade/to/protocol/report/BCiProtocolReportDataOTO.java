package com.bcpraha.prj.psafs.bl.facade.to.protocol.report;

import java.util.List;

import com.bcpraha.prj.psafs.bl.facade.to.common.BCiCommonLocalizedReportDataOTO;

/**
 * <p>
 * Title: {@link BCiProtocolReportDataOTO}
 * </p>
 * <p>
 * Description: The protocol report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.05.2021 9:48
 */
public interface BCiProtocolReportDataOTO extends BCiCommonLocalizedReportDataOTO {

	/**
	 * @return the current date
	 */
	String getCurrentDate();

	/**
	 * @return the current user name
	 */
	String getCurrentUserName();

	/**
	 * @return the ordered nsc section text
	 */
	String getOrderedNscSectionText();

	/**
	 * @return the mandant name
	 */
	String getMandantName();

	/**
	 * @return the customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return the customer national identification
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the street number
	 */
	String getStreetNumber();

	/**
	 * @return the street
	 */
	String getStreet();

	/**
	 * @return the city
	 */
	String getCity();

	/**
	 * @return the zip
	 */
	String getZip();

	/**
	 * @return the customer national ident type
	 */
	String getCustomerNationalIdentType();

	/**
	 * @return the leaser name
	 */
	String getLeaserName();

	/**
	 * @return the protocol code
	 */
	String getProtocolCode();

	/**
	 * @return the formatted valid since date
	 */
	String getValidSinceValue();

	/**
	 * @return the formatted valid until date
	 */
	String getValidUntilValue();

	/**
	 * @return the name of the protocol owner
	 */
	String getProtocolOwnerName();

	/**
	 * @return the email of the protocol owner
	 */
	String getProtocolOwnerEmail();

	/**
	 * @return the phone of the protocol owner
	 */
	String getProtocolOwnerPhone();

	/**
	 * @return the protocol comment
	 */
	String getProtocolComment();

	/**
	 * @return is color set
	 */
	Boolean getIsColorSet();

	/**
	 * @return fore color
	 */
	String getForeColor();

	/**
	 * @return back color
	 */
	String getBackColor();

	/**
	 * @return sales type
	 */
	String getSalesType();

	/**
	 * @return promo codes
	 */
	String getPromoCodes();

	/**
	 * @return is discount with options
	 */
	Boolean getIsDiscountWithOptions();

	/**
	 * @return excluded ar model exists
	 */
	Boolean getExcludedCarModelExists();

	/**
	 * @return the valid since date used in filter for protocols
	 */
	String getFilterValidSinceValue();

	/**
	 * @return the valid until date used in filter for protocols
	 */
	String getFilterValidUntilValue();

	/**
	 * @return the list of protocol report sections
	 */
	List<String> getProtocolReportSectionList();

	/**
	 * @return the list of protocol car models
	 */
	List<BCiProtocolCarModelReportItemOTO> getProtocolCarModelList();

	/**
	 * @return the list of protocol dealers
	 */
	List<BCiProtocolDealerReportItemOTO> getProtocolDealerList();

	/**
	 * @return the list of protocol buyback
	 */
	List<BCiProtocolBuybackReportItemOTO> getProtocolBuybackList();

	/**
	 * @return the list of protocol leasers
	 */
	List<BCiProtocolLeaserReportItemOTO> getProtocolLeaserList();

	/**
	 * @return the list of protocol benefits
	 */
	List<BCiProtocolBenefitReportItemOTO> getProtocolBenefitList();

	/**
	 * @return the list of protocol car model discount
	 */
	List<BCiProtocolCarModelDiscountReportItemOTO> getProtocolCarModelDiscountList();
}
