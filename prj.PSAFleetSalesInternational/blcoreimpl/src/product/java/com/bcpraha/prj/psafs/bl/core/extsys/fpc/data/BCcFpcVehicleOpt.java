package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import java.time.LocalDate;

/**
 * <p>
 * Title: {@link BCcFpcVehicleOpt}
 * </p>
 * <p>
 * Description: FPC car model option
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.01.2023 11:48
 */
public class BCcFpcVehicleOpt extends BCcCommonFpcData implements BCiFpcVehicleOpt {

	private String availabilityType;
	private String modelCode;
	private String optionalCategoriesCode;
	private String optionalCode;
	private String optionalDescription;
	private String flagVisibilityOnlyDealer;
	private String famAlternativity;
	private Boolean fgSs;
	private LocalDate startDateVisibility;
	private LocalDate endDateVisibility;
	private Boolean fgSpecificOpt;
	private String longDescr;
	private Boolean fgOptRelevantCo2Ndec2;
	private Boolean fgLocalMandatory;
	private Boolean fgGrids;
	private Boolean flagMandatory;
	private String languageCode;
	private String mandantCode;
	private LocalDate endDateOrder;
	private LocalDate startDateOrder;
	private LocalDate endDateSales;
	private LocalDate startDateSales;
	private String serieCode;
	private String specialSerieCode;
	private String versionCode;

	@Override
	public String getAvailabilityType() {
		return availabilityType;
	}

	/**
	 * Sets availability type.
	 *
	 * @param aAvailabilityType the a availability type
	 */
	public void setAvailabilityType(String aAvailabilityType) {
		availabilityType = aAvailabilityType;
	}

	@Override
	public String getModelCode() {
		return modelCode;
	}

	/**
	 * Sets model code.
	 *
	 * @param aModelCode the a model code
	 */
	public void setModelCode(String aModelCode) {
		modelCode = aModelCode;
	}

	@Override
	public String getOptionalCategoriesCode() {
		return optionalCategoriesCode;
	}

	/**
	 * Sets optional categories code.
	 *
	 * @param aOptionalCategoriesCode the a optional categories code
	 */
	public void setOptionalCategoriesCode(String aOptionalCategoriesCode) {
		optionalCategoriesCode = aOptionalCategoriesCode;
	}

	@Override
	public String getOptionalCode() {
		return optionalCode;
	}

	/**
	 * Sets optional code.
	 *
	 * @param aOptionalCode the a optional code
	 */
	public void setOptionalCode(String aOptionalCode) {
		optionalCode = aOptionalCode;
	}

	@Override
	public String getOptionalDescription() {
		return optionalDescription;
	}

	/**
	 * Sets optional description.
	 *
	 * @param aOptionalDescription the a optional description
	 */
	public void setOptionalDescription(String aOptionalDescription) {
		optionalDescription = aOptionalDescription;
	}

	@Override
	public String getFlagVisibilityOnlyDealer() {
		return flagVisibilityOnlyDealer;
	}

	/**
	 * Sets flag visibility only dealer.
	 *
	 * @param aFlagVisibilityOnlyDealer the a flag visibility only dealer
	 */
	public void setFlagVisibilityOnlyDealer(String aFlagVisibilityOnlyDealer) {
		flagVisibilityOnlyDealer = aFlagVisibilityOnlyDealer;
	}

	@Override
	public String getFamAlternativity() {
		return famAlternativity;
	}

	/**
	 * Sets fam alternativity.
	 *
	 * @param aFamAlternativity the a fam alternativity
	 */
	public void setFamAlternativity(String aFamAlternativity) {
		famAlternativity = aFamAlternativity;
	}

	@Override
	public Boolean getFgSs() {
		return fgSs;
	}

	/**
	 * Sets fg ss.
	 *
	 * @param aFgSs the a fg ss
	 */
	public void setFgSs(Boolean aFgSs) {
		fgSs = aFgSs;
	}

	@Override
	public LocalDate getStartDateVisibility() {
		return startDateVisibility;
	}

	/**
	 * Sets start date visibility.
	 *
	 * @param aStartDateVisibility the a start date visibility
	 */
	public void setStartDateVisibility(LocalDate aStartDateVisibility) {
		startDateVisibility = aStartDateVisibility;
	}

	@Override
	public LocalDate getEndDateVisibility() {
		return endDateVisibility;
	}

	/**
	 * Sets end date visibility.
	 *
	 * @param aEndDateVisibility the a end date visibility
	 */
	public void setEndDateVisibility(LocalDate aEndDateVisibility) {
		endDateVisibility = aEndDateVisibility;
	}

	@Override
	public Boolean getFgSpecificOpt() {
		return fgSpecificOpt;
	}

	/**
	 * Sets fg specific opt.
	 *
	 * @param aFgSpecificOpt the a fg specific opt
	 */
	public void setFgSpecificOpt(Boolean aFgSpecificOpt) {
		fgSpecificOpt = aFgSpecificOpt;
	}

	@Override
	public String getLongDescr() {
		return longDescr;
	}

	/**
	 * Sets long descr.
	 *
	 * @param aLongDescr the a long descr
	 */
	public void setLongDescr(String aLongDescr) {
		longDescr = aLongDescr;
	}

	@Override
	public Boolean getFgOptRelevantCo2Ndec2() {
		return fgOptRelevantCo2Ndec2;
	}

	/**
	 * Sets fg opt relevant co 2 ndec 2.
	 *
	 * @param aFgOptRelevantCo2Ndec2 the a fg opt relevant co 2 ndec 2
	 */
	public void setFgOptRelevantCo2Ndec2(Boolean aFgOptRelevantCo2Ndec2) {
		fgOptRelevantCo2Ndec2 = aFgOptRelevantCo2Ndec2;
	}

	@Override
	public Boolean getFgLocalMandatory() {
		return fgLocalMandatory;
	}

	/**
	 * Sets fg local mandatory.
	 *
	 * @param aFgLocalMandatory the a fg local mandatory
	 */
	public void setFgLocalMandatory(Boolean aFgLocalMandatory) {
		fgLocalMandatory = aFgLocalMandatory;
	}

	@Override
	public Boolean getFgGrids() {
		return fgGrids;
	}

	/**
	 * Sets fg grids.
	 *
	 * @param aFgGrids the a fg grids
	 */
	public void setFgGrids(Boolean aFgGrids) {
		fgGrids = aFgGrids;
	}

	@Override
	public Boolean getFlagMandatory() {
		return flagMandatory;
	}

	/**
	 * Sets flag mandatory.
	 *
	 * @param aFlagMandatory the a flag mandatory
	 */
	public void setFlagMandatory(Boolean aFlagMandatory) {
		flagMandatory = aFlagMandatory;
	}

	@Override
	public String getLanguageCode() {
		return languageCode;
	}

	/**
	 * Sets language code.
	 *
	 * @param aLanguageCode the a language code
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
	 * @param aMandantCode the a mandant code
	 */
	public void setMandantCode(String aMandantCode) {
		mandantCode = aMandantCode;
	}

	@Override
	public LocalDate getEndDateOrder() {
		return endDateOrder;
	}

	/**
	 * Sets end date order.
	 *
	 * @param aEndDateOrder the a end date order
	 */
	public void setEndDateOrder(LocalDate aEndDateOrder) {
		endDateOrder = aEndDateOrder;
	}

	@Override
	public LocalDate getStartDateOrder() {
		return startDateOrder;
	}

	/**
	 * Sets start date order.
	 *
	 * @param aStartDateOrder the a start date order
	 */
	public void setStartDateOrder(LocalDate aStartDateOrder) {
		startDateOrder = aStartDateOrder;
	}

	@Override
	public LocalDate getEndDateSales() {
		return endDateSales;
	}

	/**
	 * Sets end date sales.
	 *
	 * @param aEndDateSales the a end date sales
	 */
	public void setEndDateSales(LocalDate aEndDateSales) {
		endDateSales = aEndDateSales;
	}

	@Override
	public LocalDate getStartDateSales() {
		return startDateSales;
	}

	/**
	 * Sets start date sales.
	 *
	 * @param aStartDateSales the a start date sales
	 */
	public void setStartDateSales(LocalDate aStartDateSales) {
		startDateSales = aStartDateSales;
	}

	@Override
	public String getSerieCode() {
		return serieCode;
	}

	/**
	 * Sets serie code.
	 *
	 * @param aSerieCode the a serie code
	 */
	public void setSerieCode(String aSerieCode) {
		serieCode = aSerieCode;
	}

	@Override
	public String getSpecialSerieCode() {
		return specialSerieCode;
	}

	/**
	 * Sets special serie code.
	 *
	 * @param aSpecialSerieCode the a special serie code
	 */
	public void setSpecialSerieCode(String aSpecialSerieCode) {
		specialSerieCode = aSpecialSerieCode;
	}

	@Override
	public String getVersionCode() {
		return versionCode;
	}

	/**
	 * Sets version code.
	 *
	 * @param aVersionCode the a version code
	 */
	public void setVersionCode(String aVersionCode) {
		versionCode = aVersionCode;
	}
}
