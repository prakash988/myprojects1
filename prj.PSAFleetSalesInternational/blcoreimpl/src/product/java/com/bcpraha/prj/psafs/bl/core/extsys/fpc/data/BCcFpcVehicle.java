package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import java.time.LocalDate;

/**
 * <p>
 * Title: {@link BCcFpcVehicle}
 * </p>
 * <p>
 * Description: Fpc car model version
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 17:41
 */
public class BCcFpcVehicle extends BCcCommonFpcData implements BCiFpcVehicle {

	private String modelCode;
	private String descrVehicle;
	private String vehicleTypeCode;
	private String commercialModelCode;
	private String commercialVersionCode;
	private String famProg;
	private String famBudget;
	private Boolean flagFocus;
	private Boolean flagBodyCar;
	private LocalDate endDateValstk;
	private LocalDate startDateVisibility;
	private LocalDate endDateVisibility;
	private Boolean flagHidden;
	private Boolean flagStock;
	private Boolean flagTablet;
	private String languageCode;
	private String mandantCode;
	private LocalDate endDateOrder;
	private LocalDate startDateOrder;
	private LocalDate endDateSales;
	private LocalDate startDateSales;
	private String serieCode;
	private Integer sortOrder;
	private String specialSerieCode;
	private String versionCode;

	@Override
	public String getModelCode() {
		return modelCode;
	}

	/**
	 * Sets model code.
	 *
	 * @param aModelCode the model code
	 */
	public void setModelCode(String aModelCode) {
		modelCode = aModelCode;
	}

	@Override
	public String getDescrVehicle() {
		return descrVehicle;
	}

	/**
	 * Sets descr vehicle.
	 *
	 * @param aDescrVehicle the descr vehicle
	 */
	public void setDescrVehicle(String aDescrVehicle) {
		descrVehicle = aDescrVehicle;
	}

	@Override
	public String getVehicleTypeCode() {
		return vehicleTypeCode;
	}

	/**
	 * Sets vehicle type code.
	 *
	 * @param aVehicleTypeCode the vehicle type code
	 */
	public void setVehicleTypeCode(String aVehicleTypeCode) {
		vehicleTypeCode = aVehicleTypeCode;
	}

	@Override
	public String getCommercialModelCode() {
		return commercialModelCode;
	}

	/**
	 * Sets commercial model code.
	 *
	 * @param aCommercialModelCode the commercial model code
	 */
	public void setCommercialModelCode(String aCommercialModelCode) {
		commercialModelCode = aCommercialModelCode;
	}

	@Override
	public String getCommercialVersionCode() {
		return commercialVersionCode;
	}

	/**
	 * Sets commercial version code.
	 *
	 * @param aCommercialVersionCode the commercial version code
	 */
	public void setCommercialVersionCode(String aCommercialVersionCode) {
		commercialVersionCode = aCommercialVersionCode;
	}

	@Override
	public String getFamProg() {
		return famProg;
	}

	/**
	 * Sets fam prog.
	 *
	 * @param aFamProg the fam prog
	 */
	public void setFamProg(String aFamProg) {
		famProg = aFamProg;
	}

	@Override
	public String getFamBudget() {
		return famBudget;
	}

	/**
	 * Sets fam budget.
	 *
	 * @param aFamBudget the fam budget
	 */
	public void setFamBudget(String aFamBudget) {
		famBudget = aFamBudget;
	}

	@Override
	public Boolean getFlagFocus() {
		return flagFocus;
	}

	/**
	 * Sets flag focus.
	 *
	 * @param aFlagFocus the flag focus
	 */
	public void setFlagFocus(Boolean aFlagFocus) {
		flagFocus = aFlagFocus;
	}

	@Override
	public Boolean getFlagBodyCar() {
		return flagBodyCar;
	}

	/**
	 * Sets flag body car.
	 *
	 * @param aFlagBodyCar the flag body car
	 */
	public void setFlagBodyCar(Boolean aFlagBodyCar) {
		flagBodyCar = aFlagBodyCar;
	}

	@Override
	public LocalDate getEndDateValstk() {
		return endDateValstk;
	}

	/**
	 * Sets end datevalstk.
	 *
	 * @param aEndDateValstk the end datevalstk
	 */
	public void setEndDateValstk(LocalDate aEndDateValstk) {
		endDateValstk = aEndDateValstk;
	}

	@Override
	public LocalDate getStartDateVisibility() {
		return startDateVisibility;
	}

	/**
	 * Sets start date visibility.
	 *
	 * @param aStartDateVisibility the start date visibility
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
	 * @param aEndDateVisibility the end date visibility
	 */
	public void setEndDateVisibility(LocalDate aEndDateVisibility) {
		endDateVisibility = aEndDateVisibility;
	}

	@Override
	public Boolean getFlagHidden() {
		return flagHidden;
	}

	/**
	 * Sets flag hidden.
	 *
	 * @param aFlagHidden the flag hidden
	 */
	public void setFlagHidden(Boolean aFlagHidden) {
		flagHidden = aFlagHidden;
	}

	@Override
	public Boolean getFlagStock() {
		return flagStock;
	}

	/**
	 * Sets flag stock.
	 *
	 * @param aFlagStock the flag stock
	 */
	public void setFlagStock(Boolean aFlagStock) {
		flagStock = aFlagStock;
	}

	@Override
	public Boolean getFlagTablet() {
		return flagTablet;
	}

	/**
	 * Sets flag tablet.
	 *
	 * @param aFlagTablet the flag tablet
	 */
	public void setFlagTablet(Boolean aFlagTablet) {
		flagTablet = aFlagTablet;
	}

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
	public LocalDate getEndDateOrder() {
		return endDateOrder;
	}

	/**
	 * Sets end date order.
	 *
	 * @param aEndDateOrder the end date order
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
	 * @param aStartDateOrder the start date order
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
	 * @param aEndDateSales the end date sales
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
	 * @param aStartDateSales the start date sales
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
	 * @param aSerieCode the serie code
	 */
	public void setSerieCode(String aSerieCode) {
		serieCode = aSerieCode;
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

	@Override
	public String getSpecialSerieCode() {
		return specialSerieCode;
	}

	/**
	 * Sets special serie code.
	 *
	 * @param aSpecialSerieCode the special serie code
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
	 * @param aVersionCode the version code
	 */
	public void setVersionCode(String aVersionCode) {
		versionCode = aVersionCode;
	}
}
