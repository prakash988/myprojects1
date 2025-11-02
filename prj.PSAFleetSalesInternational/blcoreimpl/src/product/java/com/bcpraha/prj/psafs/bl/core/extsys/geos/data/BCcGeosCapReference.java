package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCcGeosCapReference}
 * </p>
 * <p>
 * Description: geos cap reference
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/31/2022 2:04 PM
 */
public class BCcGeosCapReference extends BCcCommonGeosData implements BCiGeosCapReference {

	private String lcdvCode;
	private Date capEffectiveDate;
	private String capId;
	private String capCode;
	private String capManufacturer;
	private String capModelDescription;
	private String capDerivativeDescription;
	private String capLatestModelYear;
	private String productBrandCode;
	private String distributionBrandCode;

	@Override
	public String getIdentifier() {
		return getLcdvCode();
	}

	@Override
	public String getLcdvCode() {
		return lcdvCode;
	}

	/**
	 * Sets lcdv code
	 *
	 * @param aLcdvCode lcdv code
	 */
	public void setLcdvCode(String aLcdvCode) {
		updateProductAndDistributionBrandCode(aLcdvCode);
		lcdvCode = aLcdvCode;
	}

	@Override
	public Date getCapEffectiveDate() {
		return capEffectiveDate;
	}

	/**
	 * Sets cap effective date
	 *
	 * @param aCapEffectiveDate cap effective date
	 */
	public void setCapEffectiveDate(Date aCapEffectiveDate) {
		capEffectiveDate = aCapEffectiveDate;
	}

	@Override
	public String getCapId() {
		return capId;
	}

	/**
	 * Sets cap id
	 *
	 * @param aCapId cap id
	 */
	public void setCapId(String aCapId) {
		capId = aCapId;
	}

	@Override
	public String getCapCode() {
		return capCode;
	}

	/**
	 * Sets cap code
	 *
	 * @param aCapCode cap code
	 */
	public void setCapCode(String aCapCode) {
		capCode = aCapCode;
	}

	@Override
	public String getCapManufacturer() {
		return capManufacturer;
	}

	/**
	 * Sets cap manufacturer
	 *
	 * @param aCapManufacturer cap manufacturer
	 */
	public void setCapManufacturer(String aCapManufacturer) {
		capManufacturer = aCapManufacturer;
	}

	@Override
	public String getCapModelDescription() {
		return capModelDescription;
	}

	/**
	 * Sets cap model description
	 *
	 * @param aCapModelDescription cap model description
	 */
	public void setCapModelDescription(String aCapModelDescription) {
		capModelDescription = aCapModelDescription;
	}

	@Override
	public String getCapDerivativeDescription() {
		return capDerivativeDescription;
	}

	/**
	 * Sets cap derivative description
	 *
	 * @param aCapDerivativeDescription cap derivative description
	 */
	public void setCapDerivativeDescription(String aCapDerivativeDescription) {
		capDerivativeDescription = aCapDerivativeDescription;
	}

	@Override
	public String getCapLatestModelYear() {
		return capLatestModelYear;
	}

	/**
	 * Sets cap latest model year
	 *
	 * @param aCapLatestModelYear cap latest model year
	 */
	public void setCapLatestModelYear(String aCapLatestModelYear) {
		capLatestModelYear = aCapLatestModelYear;
	}

	@Override
	public String getProductBrandCode() {
		return productBrandCode;
	}

	/**
	 * Sets product brand code
	 *
	 * @param aProductBrandCode product brand code
	 */
	public void setProductBrandCode(String aProductBrandCode) {
		productBrandCode = aProductBrandCode;
	}

	@Override
	public String getDistributionBrandCode() {
		return distributionBrandCode;
	}

	@Override
	public void setDistributionBrandCode(String aDistributionBrandCode) {
		distributionBrandCode = aDistributionBrandCode;
	}

	private void updateProductAndDistributionBrandCode(String aLcdvCode) {

		String brandCode;

		if (aLcdvCode == null) {
			brandCode = null;
		}
		else {
			if (aLcdvCode.startsWith("1P") || aLcdvCode.startsWith("2P")) {
				brandCode = "P";
			}
			else if (aLcdvCode.startsWith("1G") || aLcdvCode.startsWith("2G")) {
				brandCode = "G";
			}
			else if (aLcdvCode.startsWith("1S") || aLcdvCode.startsWith("2S") || aLcdvCode.startsWith("1CYA")
					|| aLcdvCode.startsWith("1CB7D5")) {
				brandCode = "S";
			}
			else {
				brandCode = "C";
			}
		}

		productBrandCode = brandCode;
		distributionBrandCode = brandCode;
	}

}
