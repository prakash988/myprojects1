package com.bcpraha.prj.psafs.dal.eo.extsys.fpc;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFpcVehicleEO}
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
@Entity
@Table(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SEQUENCE_NAME)
})
public class BCcFpcVehicleEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FPC_VEHICLE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FPC_VEHICLE_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FPC_VEHICLE_ID_NULLABLE, unique = true)
	private BCcDataId fpcVehicleId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.BMVSS_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.BMVSS_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.BMVSS_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.BMVSS_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.BMVSS_CODE_LENGTH)
	private String bmvsCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.MODEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.MODEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.MODEL_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.MODEL_CODE_LENGTH)
	private String modelCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.VERSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.VERSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.VERSION_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.VERSION_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.VERSION_CODE_LENGTH)
	private String versionCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SERIE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SERIE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SERIE_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SERIE_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SERIE_CODE_LENGTH)
	private String serieCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SPECIAL_SERIE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SPECIAL_SERIE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SPECIAL_SERIE_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SPECIAL_SERIE_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SPECIAL_SERIE_CODE_LENGTH)
	private String specialSerieCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.DESCR_VEHICLE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.DESCR_VEHICLE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.DESCR_VEHICLE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.DESCR_VEHICLE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.DESCR_VEHICLE_LENGTH)
	private String descrVehicle;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.COMMERCIAL_MODEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.COMMERCIAL_MODEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.COMMERCIAL_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.COMMERCIAL_MODEL_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.COMMERCIAL_MODEL_CODE_LENGTH)
	private String commercialModelCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.COMMERCIAL_VERSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.COMMERCIAL_VERSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.COMMERCIAL_VERSION_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.COMMERCIAL_VERSION_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.COMMERCIAL_VERSION_CODE_LENGTH)
	private String commercialVersionCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.VEHICLE_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.VEHICLE_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.VEHICLE_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.VEHICLE_TYPE_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.VEHICLE_TYPE_CODE_LENGTH)
	private String vehicleTypeCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.HIDDEN_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.HIDDEN_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.HIDDEN_NULLABLE)
	private Boolean hidden;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.START_DATE_ORDER_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.START_DATE_ORDER_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.START_DATE_ORDER_NULLABLE)
	private Date startDateOrder;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.END_DATE_ORDER_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.END_DATE_ORDER_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.END_DATE_ORDER_NULLABLE)
	private Date endDateOrder;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.START_DATE_SALES_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.START_DATE_SALES_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.START_DATE_SALES_NULLABLE)
	private Date startDateSales;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.END_DATE_SALES_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.END_DATE_SALES_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.END_DATE_SALES_NULLABLE)
	private Date endDateSales;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FAM_PROG_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FAM_PROG_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FAM_PROG_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FAM_PROG_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FAM_PROG_LENGTH)
	private String famProg;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FAM_BUDGET_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FAM_BUDGET_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FAM_BUDGET_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FAM_BUDGET_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FAM_BUDGET_LENGTH)
	private String famBudget;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FOCUS_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FOCUS_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.FOCUS_NULLABLE)
	private Boolean focus;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.BODY_CAR_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.BODY_CAR_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.BODY_CAR_NULLABLE)
	private Boolean bodyCar;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.END_DATE_VALSTK_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.END_DATE_VALSTK_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.END_DATE_VALSTK_NULLABLE)
	private Date endDateValstk;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.START_DATE_VISIBILITY_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.START_DATE_VISIBILITY_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.START_DATE_VISIBILITY_NULLABLE)
	private Date startDateVisibility;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.END_DATE_VISIBILITY_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.END_DATE_VISIBILITY_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.END_DATE_VISIBILITY_NULLABLE)
	private Date endDateVisibility;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.STOCK_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.STOCK_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.STOCK_NULLABLE)
	private Boolean stock;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.TABLET_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.TABLET_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.TABLET_NULLABLE)
	private Boolean tablet;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.IS_DELETED_NULLABLE)
	private boolean deleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getFpcVehicleId();
	}

	/**
	 * Gets fpc vehicle id.
	 *
	 * @return the fpc vehicle id
	 */
	public BCcDataId getFpcVehicleId() {
		return fpcVehicleId;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets bmvs code.
	 *
	 * @return the bmvs code
	 */
	public String getBmvsCode() {
		return bmvsCode;
	}

	/**
	 * Sets bmvs code.
	 *
	 * @param aBmvsCode the bmvs code
	 */
	public void setBmvsCode(String aBmvsCode) {
		bmvsCode = aBmvsCode;
	}

	/**
	 * Gets model code.
	 *
	 * @return the model code
	 */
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

	/**
	 * Gets version code.
	 *
	 * @return the version code
	 */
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

	/**
	 * Gets serie code.
	 *
	 * @return the serie code
	 */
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

	/**
	 * Gets special serie code.
	 *
	 * @return the special serie code
	 */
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

	/**
	 * Gets descr vehicle.
	 *
	 * @return the descr vehicle
	 */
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

	/**
	 * Gets commercial model code.
	 *
	 * @return the commercial model code
	 */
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

	/**
	 * Gets commercial version code.
	 *
	 * @return the commercial version code
	 */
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

	/**
	 * Gets vehicle type code.
	 *
	 * @return the vehicle type code
	 */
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

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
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

	/**
	 * Gets hidden.
	 *
	 * @return the hidden
	 */
	public Boolean getHidden() {
		return hidden;
	}

	/**
	 * Sets hidden.
	 *
	 * @param aHidden the hidden
	 */
	public void setHidden(Boolean aHidden) {
		hidden = aHidden;
	}

	/**
	 * Gets start date order.
	 *
	 * @return the start date order
	 */
	public Date getStartDateOrder() {
		return startDateOrder;
	}

	/**
	 * Sets start date order.
	 *
	 * @param aStartDateOrder the start date order
	 */
	public void setStartDateOrder(Date aStartDateOrder) {
		startDateOrder = aStartDateOrder;
	}

	/**
	 * Gets end date order.
	 *
	 * @return the end date order
	 */
	public Date getEndDateOrder() {
		return endDateOrder;
	}

	/**
	 * Sets end date order.
	 *
	 * @param aEndDateOrder the end date order
	 */
	public void setEndDateOrder(Date aEndDateOrder) {
		endDateOrder = aEndDateOrder;
	}

	/**
	 * Gets start date sales.
	 *
	 * @return the start date sales
	 */
	public Date getStartDateSales() {
		return startDateSales;
	}

	/**
	 * Sets start date sales.
	 *
	 * @param aStartDateSales the start date sales
	 */
	public void setStartDateSales(Date aStartDateSales) {
		startDateSales = aStartDateSales;
	}

	/**
	 * Gets end date sales.
	 *
	 * @return the end date sales
	 */
	public Date getEndDateSales() {
		return endDateSales;
	}

	/**
	 * Sets end date sales.
	 *
	 * @param aEndDateSales the end date sales
	 */
	public void setEndDateSales(Date aEndDateSales) {
		endDateSales = aEndDateSales;
	}

	/**
	 * Gets fam prog.
	 *
	 * @return the fam prog
	 */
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

	/**
	 * Gets fam budget.
	 *
	 * @return the fam budget
	 */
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

	/**
	 * Gets focus.
	 *
	 * @return the focus
	 */
	public Boolean getFocus() {
		return focus;
	}

	/**
	 * Sets focus.
	 *
	 * @param aFocus the focus
	 */
	public void setFocus(Boolean aFocus) {
		focus = aFocus;
	}

	/**
	 * Gets body car.
	 *
	 * @return the body car
	 */
	public Boolean getBodyCar() {
		return bodyCar;
	}

	/**
	 * Sets body car.
	 *
	 * @param aBodyCar the body car
	 */
	public void setBodyCar(Boolean aBodyCar) {
		bodyCar = aBodyCar;
	}

	/**
	 * Gets end date valstk.
	 *
	 * @return the end date valstk
	 */
	public Date getEndDateValstk() {
		return endDateValstk;
	}

	/**
	 * Sets end date valstk.
	 *
	 * @param aEndDateValstk the end date valstk
	 */
	public void setEndDateValstk(Date aEndDateValstk) {
		endDateValstk = aEndDateValstk;
	}

	/**
	 * Gets start date visibility.
	 *
	 * @return the start date visibility
	 */
	public Date getStartDateVisibility() {
		return startDateVisibility;
	}

	/**
	 * Sets start date visibility.
	 *
	 * @param aStartDateVisibility the start date visibility
	 */
	public void setStartDateVisibility(Date aStartDateVisibility) {
		startDateVisibility = aStartDateVisibility;
	}

	/**
	 * Gets end date visibility.
	 *
	 * @return the end date visibility
	 */
	public Date getEndDateVisibility() {
		return endDateVisibility;
	}

	/**
	 * Sets end date visibility.
	 *
	 * @param aEndDateVisibility the end date visibility
	 */
	public void setEndDateVisibility(Date aEndDateVisibility) {
		endDateVisibility = aEndDateVisibility;
	}

	/**
	 * Gets stock.
	 *
	 * @return the stock
	 */
	public Boolean getStock() {
		return stock;
	}

	/**
	 * Sets stock.
	 *
	 * @param aStock the stock
	 */
	public void setStock(Boolean aStock) {
		stock = aStock;
	}

	/**
	 * Gets tablet.
	 *
	 * @return the tablet
	 */
	public Boolean getTablet() {
		return tablet;
	}

	/**
	 * Sets tablet.
	 *
	 * @param aTablet the tablet
	 */
	public void setTablet(Boolean aTablet) {
		tablet = aTablet;
	}

	/**
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return deleted;
	}

	/**
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		deleted = aDeleted;
	}

	/**
	 * @return external system log
	 */
	public BCcExternalSystemLogEO getLastExternalSystemLog() {
		return lastExternalSystemLog;
	}

	/**
	 * @param aLastExternalSystemLog last external system log
	 */
	public void setLastExternalSystemLog(BCcExternalSystemLogEO aLastExternalSystemLog) {
		lastExternalSystemLog = aLastExternalSystemLog;
	}
}
