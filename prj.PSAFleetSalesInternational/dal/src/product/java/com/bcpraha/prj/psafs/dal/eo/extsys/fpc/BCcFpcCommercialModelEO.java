package com.bcpraha.prj.psafs.dal.eo.extsys.fpc;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFpcCommercialModelEO}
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
@Entity
@Table(name = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcFpcCommercialModelEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.FPC_COMMERCIAL_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.FPC_COMMERCIAL_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.FPC_COMMERCIAL_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId fpcCommercialModelId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.COMMERCIAL_MODEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.COMMERCIAL_MODEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.COMMERCIAL_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.COMMERCIAL_MODEL_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.COMMERCIAL_MODEL_CODE_LENGTH)
	private String commercialModelCode;

	@Nullable(BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.COMMERCIAL_MODEL_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.COMMERCIAL_MODEL_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.COMMERCIAL_MODEL_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.COMMERCIAL_MODEL_DESCRIPTION_NULLABLE, length = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.COMMERCIAL_MODEL_DESCRIPTION_LENGTH)
	private String commercialModelsCodeDescription;

	@Nullable(BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.VEHICLE_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.VEHICLE_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.VEHICLE_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.VEHICLE_TYPE_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.VEHICLE_TYPE_CODE_LENGTH)
	private String vehicleTypeCode;

	@Nullable(BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.LIMITED_SERIES_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.LIMITED_SERIES_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.LIMITED_SERIES_NULLABLE)
	private Boolean limitedSeries;

	@Nullable(BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.IS_DELETED_NULLABLE)
	private boolean deleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_MODEL_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	/**
	 * {@link BCcFpcCommercialModelEO}
	 */
	public BCcFpcCommercialModelEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getFpcCommercialModelId();
	}

	/**
	 * @return fpc commercial model id
	 */
	public BCcDataId getFpcCommercialModelId() {
		return fpcCommercialModelId;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the a market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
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
	 * @param aCommercialModelCode the a commercial model code
	 */
	public void setCommercialModelCode(String aCommercialModelCode) {
		commercialModelCode = aCommercialModelCode;
	}

	/**
	 * Gets commercial models code description.
	 *
	 * @return the commercial models code description
	 */
	public String getCommercialModelsCodeDescription() {
		return commercialModelsCodeDescription;
	}

	/**
	 * Sets commercial models code description.
	 *
	 * @param aCommercialModelsCodeDescription the a commercial models code description
	 */
	public void setCommercialModelsCodeDescription(String aCommercialModelsCodeDescription) {
		commercialModelsCodeDescription = aCommercialModelsCodeDescription;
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
	 * @param aVehicleTypeCode the a vehicle type code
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
	 * @param aSortOrder the a sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * Gets limited series.
	 *
	 * @return the limited series
	 */
	public Boolean getLimitedSeries() {
		return limitedSeries;
	}

	/**
	 * Sets limited series.
	 *
	 * @param aLimitedSeries the a limited series
	 */
	public void setLimitedSeries(Boolean aLimitedSeries) {
		limitedSeries = aLimitedSeries;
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
