package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

/**
 * <p>
 * Title: {@link BCcAOCarTax}
 * </p>
 * <p>
 * Description: AO car tax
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
public class BCcAOCarTax implements BCiAOCarTax {

	private String carTaxCode;
	private String carTaxName;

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
}
