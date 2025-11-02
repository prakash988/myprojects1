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
 * Title: {@link BCcFpcVehicleOptEO}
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
@Entity
@Table(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.SEQUENCE_NAME)
})
public class BCcFpcVehicleOptEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.FPC_VEHICLE_OPT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.FPC_VEHICLE_OPT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.FPC_VEHICLE_OPT_ID_NULLABLE, unique = true)
	private BCcDataId fpcVehicleOptId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.BMVSS_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.BMVSS_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.BMVSS_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.BMVSS_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.BMVSS_CODE_LENGTH)
	private String bmvsCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_CODE_LENGTH)
	private String optionalCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.AVAILABILITY_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.AVAILABILITY_TYPE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.AVAILABILITY_TYPE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.AVAILABILITY_TYPE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.AVAILABILITY_TYPE_LENGTH)
	private String availabilityType;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.MANDATORY_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.MANDATORY_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.MANDATORY_NULLABLE)
	private Boolean mandatory;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_DESCRIPTION_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_DESCRIPTION_LENGTH)
	private String optionalDescription;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_CATEGORY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_CATEGORY_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_CATEGORY_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_CATEGORY_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPTIONAL_CATEGORY_CODE_LENGTH)
	private String optionalCategoriesCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.START_DATE_ORDER_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.START_DATE_ORDER_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.START_DATE_ORDER_NULLABLE)
	private Date startDateOrder;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.END_DATE_ORDER_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.END_DATE_ORDER_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.END_DATE_ORDER_NULLABLE)
	private Date endDateOrder;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.START_DATE_SALES_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.START_DATE_SALES_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.START_DATE_SALES_NULLABLE)
	private Date startDateSales;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.END_DATE_SALES_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.END_DATE_SALES_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.END_DATE_SALES_NULLABLE)
	private Date endDateSales;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.VISIBILITY_ONLY_DEALER_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.VISIBILITY_ONLY_DEALER_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.VISIBILITY_ONLY_DEALER_NULLABLE)
	private Boolean visibilityOnlyDealer;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.FAM_ALTERNATIVITY_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.FAM_ALTERNATIVITY_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.FAM_ALTERNATIVITY_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.FAM_ALTERNATIVITY_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.FAM_ALTERNATIVITY_LENGTH)
	private String famAlternativity;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.GRIDS_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.GRIDS_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.GRIDS_NULLABLE)
	private Boolean grids;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.SS_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.SS_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.SS_NULLABLE)
	private Boolean ss;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.START_DATE_VISIBILITY_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.START_DATE_VISIBILITY_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.START_DATE_VISIBILITY_NULLABLE)
	private Date startDateVisibility;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.END_DATE_VISIBILITY_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.END_DATE_VISIBILITY_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.END_DATE_VISIBILITY_NULLABLE)
	private Date endDateVisibility;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.SPECIFIC_OPT_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.SPECIFIC_OPT_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.SPECIFIC_OPT_NULLABLE)
	private Boolean specificOpt;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.LONG_DESCR_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.LONG_DESCR_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.LONG_DESCR_NULLABLE)
	private String longDescr;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPT_RELEVANT_CO2_NDEC2_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPT_RELEVANT_CO2_NDEC2_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.OPT_RELEVANT_CO2_NDEC2_NULLABLE)
	private Boolean optRelevantCo2Ndec2;

	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.LOCAL_MANDATORY_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.LOCAL_MANDATORY_NULLABLE)
	private Boolean localMandatory;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.IS_DELETED_NULLABLE)
	private boolean deleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	/**
	 * {@link BCcFpcVehicleOptEO}
	 */
	public BCcFpcVehicleOptEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getFpcVehicleOptId();
	}

	/**
	 * Gets fpc vehicle opt id.
	 *
	 * @return the fpc vehicle opt id
	 */
	public BCcDataId getFpcVehicleOptId() {
		return fpcVehicleOptId;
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
	 * Gets optional code.
	 *
	 * @return the optional code
	 */
	public String getOptionalCode() {
		return optionalCode;
	}

	/**
	 * Sets optional code.
	 *
	 * @param aOptionalCode the optional code
	 */
	public void setOptionalCode(String aOptionalCode) {
		optionalCode = aOptionalCode;
	}

	/**
	 * Gets availability type.
	 *
	 * @return thevailability type
	 */
	public String getAvailabilityType() {
		return availabilityType;
	}

	/**
	 * Sets availability type.
	 *
	 * @param aAvailabilityType the availability type
	 */
	public void setAvailabilityType(String aAvailabilityType) {
		availabilityType = aAvailabilityType;
	}

	/**
	 * Gets mandatory.
	 *
	 * @return the mandatory
	 */
	public Boolean getMandatory() {
		return mandatory;
	}

	/**
	 * Sets mandatory.
	 *
	 * @param aMandatory the mandatory
	 */
	public void setMandatory(Boolean aMandatory) {
		mandatory = aMandatory;
	}

	/**
	 * Gets optional description.
	 *
	 * @return the optional description
	 */
	public String getOptionalDescription() {
		return optionalDescription;
	}

	/**
	 * Sets optional description.
	 *
	 * @param aOptionalDescription the optional description
	 */
	public void setOptionalDescription(String aOptionalDescription) {
		optionalDescription = aOptionalDescription;
	}

	/**
	 * Gets optional categories code.
	 *
	 * @return the optional categories code
	 */
	public String getOptionalCategoriesCode() {
		return optionalCategoriesCode;
	}

	/**
	 * Sets optional categories code.
	 *
	 * @param aOptionalCategoriesCode the optional categories code
	 */
	public void setOptionalCategoriesCode(String aOptionalCategoriesCode) {
		optionalCategoriesCode = aOptionalCategoriesCode;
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
	 * Gets visibility only dealer.
	 *
	 * @return the visibility only dealer
	 */
	public Boolean getVisibilityOnlyDealer() {
		return visibilityOnlyDealer;
	}

	/**
	 * Sets visibility only dealer.
	 *
	 * @param aVisibilityOnlyDealer the visibility only dealer
	 */
	public void setVisibilityOnlyDealer(Boolean aVisibilityOnlyDealer) {
		visibilityOnlyDealer = aVisibilityOnlyDealer;
	}

	/**
	 * Gets fam alternativity.
	 *
	 * @return the fam alternativity
	 */
	public String getFamAlternativity() {
		return famAlternativity;
	}

	/**
	 * Sets fam alternativity.
	 *
	 * @param aFamAlternativity the fam alternativity
	 */
	public void setFamAlternativity(String aFamAlternativity) {
		famAlternativity = aFamAlternativity;
	}

	/**
	 * Gets grids.
	 *
	 * @return the grids
	 */
	public Boolean getGrids() {
		return grids;
	}

	/**
	 * Sets grids.
	 *
	 * @param aGrids the grids
	 */
	public void setGrids(Boolean aGrids) {
		grids = aGrids;
	}

	/**
	 * Gets ss.
	 *
	 * @return the ss
	 */
	public Boolean getSs() {
		return ss;
	}

	/**
	 * Sets ss.
	 *
	 * @param aSs the ss
	 */
	public void setSs(Boolean aSs) {
		ss = aSs;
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
	 * Gets specific opt.
	 *
	 * @return the specific opt
	 */
	public Boolean getSpecificOpt() {
		return specificOpt;
	}

	/**
	 * Sets specific opt.
	 *
	 * @param aSpecificOpt the specific opt
	 */
	public void setSpecificOpt(Boolean aSpecificOpt) {
		specificOpt = aSpecificOpt;
	}

	/**
	 * Gets long descr.
	 *
	 * @return the long descr
	 */
	public String getLongDescr() {
		return longDescr;
	}

	/**
	 * Sets long descr.
	 *
	 * @param aLongDescr the long descr
	 */
	public void setLongDescr(String aLongDescr) {
		longDescr = aLongDescr;
	}

	/**
	 * Gets opt relevant co 2 ndec 2.
	 *
	 * @return the opt relevant co 2 ndec 2
	 */
	public Boolean getOptRelevantCo2Ndec2() {
		return optRelevantCo2Ndec2;
	}

	/**
	 * Sets opt relevant co 2 ndec 2.
	 *
	 * @param aOptRelevantCo2Ndec2 the opt relevant co 2 ndec 2
	 */
	public void setOptRelevantCo2Ndec2(Boolean aOptRelevantCo2Ndec2) {
		optRelevantCo2Ndec2 = aOptRelevantCo2Ndec2;
	}

	/**
	 * Gets local mandatory.
	 *
	 * @return the local mandatory
	 */
	public Boolean getLocalMandatory() {
		return localMandatory;
	}

	/**
	 * Sets local mandatory.
	 *
	 * @param aLocalMandatory the local mandatory
	 */
	public void setLocalMandatory(Boolean aLocalMandatory) {
		localMandatory = aLocalMandatory;
	}

	/**
	 * Is deleted boolean.
	 *
	 * @return the boolean
	 */
	public boolean isDeleted() {
		return deleted;
	}

	/**
	 * Sets deleted.
	 *
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		deleted = aDeleted;
	}

	/**
	 * Gets last external system log.
	 *
	 * @return the last external system log
	 */
	public BCcExternalSystemLogEO getLastExternalSystemLog() {
		return lastExternalSystemLog;
	}

	/**
	 * Sets last external system log.
	 *
	 * @param aLastExternalSystemLog the last external system log
	 */
	public void setLastExternalSystemLog(BCcExternalSystemLogEO aLastExternalSystemLog) {
		lastExternalSystemLog = aLastExternalSystemLog;
	}
}
