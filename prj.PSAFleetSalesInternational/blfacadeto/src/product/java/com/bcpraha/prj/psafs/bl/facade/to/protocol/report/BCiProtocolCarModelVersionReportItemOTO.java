package com.bcpraha.prj.psafs.bl.facade.to.protocol.report;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelVersionReportItemOTO}
 * </p>
 * <p>
 * Description: Protocol car model version report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.02.2022 14:47
 */
public interface BCiProtocolCarModelVersionReportItemOTO extends BCiOutputDataObject {

	/* Protocol data */

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	String getCustomerCode();

	/**
	 * Gets customer legal name.
	 *
	 * @return the customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * Gets protocol code.
	 *
	 * @return the protocol code
	 */
	String getProtocolCode();

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	BCnMandant getMandant();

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
	 * Gets protocol level.
	 *
	 * @return the protocol level
	 */
	BCnProtocolLevel getProtocolLevel();

	/**
	 * Gets sales type.
	 *
	 * @return the sales type
	 */
	BCnProtocolSalesType getSalesType();

	/* Protocol car model */

	/**
	 * Gets car model code.
	 *
	 * @return the car model code
	 */
	String getCarModelCode();

	/**
	 * Gets car model name.
	 *
	 * @return the car model name
	 */
	String getCarModelName();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * Gets discount amount.
	 *
	 * @return the discount amount
	 */
	BigDecimal getDiscountAmount();

	/**
	 * Gets discount.
	 *
	 * @return the discount
	 */
	BigDecimal getDiscount();

	/* Car model version */

	/**
	 * Gets car model version name.
	 *
	 * @return the car model version name
	 */
	String getCarModelVersionName();

	/**
	 * Gets lcdv code.
	 *
	 * @return the lcdv code
	 */
	String getCarModelVersionCode();

	/**
	 * Gets metallic paint discount.
	 *
	 * @return the metallic paint discount
	 */
	BigDecimal getMetallicPaintDiscount();

	/**
	 * Gets metallic paint discount amount.
	 *
	 * @return the metallic paint discount amount
	 */
	BigDecimal getMetallicPaintDiscountAmount();

	/* HPTASK simon.kohout 15.02.2022 15:10 record for each option??? max discount? */

	/**
	 * Gets car model option discount.
	 *
	 * @return the car model option discount
	 */
	BigDecimal getCarModelOptionDiscount();

	/**
	 * Gets manual car model option discount exist.
	 *
	 * @return the manual car model option discount exist
	 */
	boolean getManualCarModelOptionDiscountExist();

	/* Cap reference */

	/**
	 * Gets cap ident.
	 *
	 * @return the cap ident
	 */
	String getCapIdent();

	/**
	 * Gets cap code.
	 *
	 * @return the cap code
	 */
	String getCapCode();

	/**
	 * Gets cap reference effective date.
	 *
	 * @return the cap reference effective date
	 */
	Date getCapReferenceEffectiveDate();

	/**
	 * Gets cap model description.
	 *
	 * @return the cap model description
	 */
	String getCapModelDescription();

	/**
	 * Gets derivative description.
	 *
	 * @return the derivative description
	 */
	String getDerivativeDescription();

	/**
	 * Gets latest car model year.
	 *
	 * @return the latest car model year
	 */
	String getLatestCarModelYear();

}
