package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;


/**
 * <p>
 * Title: {@link BCcGeosCarTax}
 * </p>
 * <p>
 * Description: Geos car tax
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 8:43
 */
public class BCcGeosCarTax extends BCcCommonGeosData implements BCiGeosCarTax {

	private String carTaxCode;
	private String carTaxName;
	private String value;
	private String productBrandCode;
	private String distributionBrandCode;

	@Override
	public String getCarTaxCode() {
		return carTaxCode;
	}

	/**
	 * Sets carTaxCode
	 *
	 * @param aCarTaxCode carTaxCode
	 */
	public void setCarTaxCode(String aCarTaxCode) {
		carTaxCode = aCarTaxCode;
	}

	@Override
	public String getIdentifier() {
		return getCarTaxCode();
	}

	@Override
	public String getCarTaxName() {
		return carTaxName;
	}

	/**
	 * Sets carTaxName
	 *
	 * @param aCarTaxName carTaxName
	 */
	public void setCarTaxName(String aCarTaxName) {
		carTaxName = aCarTaxName;
	}

	/**
	 * @return the value
	 */
	@Override
	public String getValue() {
		return value;
	}

	/**
	 * @param aValue the value
	 */
	public void setValue(String aValue) {
		value = aValue;
	}

	/**
	 * @return the productBrandCode
	 */
	@Override
	public String getProductBrandCode() {
		return productBrandCode;
	}

	/**
	 * @param aProductBrandCode the productBrandCode
	 */
	public void setProductBrandCode(String aProductBrandCode) {
		productBrandCode = aProductBrandCode;
	}

	/**
	 * @return the distributionBrandCode
	 */
	@Override
	public String getDistributionBrandCode() {
		return distributionBrandCode;
	}

	/**
	 * @param aDistributionBrandCode the distributionBrandCode
	 */
	public void setDistributionBrandCode(String aDistributionBrandCode) {
		distributionBrandCode = aDistributionBrandCode;
	}
}
