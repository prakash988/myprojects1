package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

/**
 * <p>
 * Title: {@link BCcFpcCommercialModel}
 * </p>
 * <p>
 * Description: Fpc commercial car model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 16:05
 */
public class BCcFpcCommercialModel extends BCcCommonFpcData implements BCiFpcCommercialModel {

	private String languageCode;
	private String mandantCode;
	private String commercialModelCode;
	private String commercialModelsCodeDescription;
	private String vehicleTypeCode;
	private Integer sortOrder;
	private Boolean flagLimitedSeries;

	@Override
	public String getLanguageCode() {
		return languageCode;
	}

	/**
	 * Sets language code.
	 *
	 * @param aLanguageCode the language code
	 */
	public void setLanguageCode(String aLanguageCode) {
		languageCode = aLanguageCode;
	}

	@Override
	public String getMandantCode() {
		return mandantCode;
	}

	/**
	 * Sets mandant code.
	 *
	 * @param aMandantCode the mandant code
	 */
	public void setMandantCode(String aMandantCode) {
		mandantCode = aMandantCode;
	}

	@Override
	public String getCommercialModelCode() {
		return commercialModelCode;
	}

	/**
	 * Sets commercial car model code.
	 *
	 * @param aCommercialModelCode the commercial car model code
	 */
	public void setCommercialModelCode(String aCommercialModelCode) {
		commercialModelCode = aCommercialModelCode;
	}

	@Override
	public String getCommercialModelsCodeDescription() {
		return commercialModelsCodeDescription;
	}

	/**
	 * Sets commercial car model name.
	 *
	 * @param aCommercialModelsCodeDescription the commercial car model name
	 */
	public void setCommercialModelsCodeDescription(String aCommercialModelsCodeDescription) {
		commercialModelsCodeDescription = aCommercialModelsCodeDescription;
	}

	@Override
	public String getVehicleTypeCode() {
		return vehicleTypeCode;
	}

	/**
	 * Sets car utilization code.
	 *
	 * @param aVehicleTypeCode the car utilization code
	 */
	public void setVehicleTypeCode(String aVehicleTypeCode) {
		vehicleTypeCode = aVehicleTypeCode;
	}

	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sort order.
	 *
	 * @param aSortOrder the sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	public Boolean getFlagLimitedSeries() {
		return flagLimitedSeries;
	}

	/**
	 * Sets is limited series.
	 *
	 * @param aLimitedSeries the limited series
	 */
	public void setFlagLimitedSeries(Boolean aLimitedSeries) {
		flagLimitedSeries = aLimitedSeries;
	}
}
