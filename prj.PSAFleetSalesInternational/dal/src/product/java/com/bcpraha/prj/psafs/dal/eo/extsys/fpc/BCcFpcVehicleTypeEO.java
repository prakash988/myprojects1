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
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFpcVehicleTypeEO}
 * </p>
 * <p>
 * Description: Car utilization
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 16:45
 */
@Entity
@Table(name = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcFpcVehicleTypeEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.FPC_VEHICLE_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.FPC_VEHICLE_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.FPC_VEHICLE_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId fpcVehicleTypeId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.VEHICLE_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.VEHICLE_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.VEHICLE_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.VEHICLE_TYPE_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.VEHICLE_TYPE_CODE_LENGTH)
	private String vehicleTypeCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.VEHICLE_TYPE_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.VEHICLE_TYPE_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.VEHICLE_TYPE_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.VEHICLE_TYPE_DESCRIPTION_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.VEHICLE_TYPE_DESCRIPTION_LENGTH)
	private String vehicleTypeDescription;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_TYPE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	/**
	 * {@link BCcFpcVehicleTypeEO}
	 */
	public BCcFpcVehicleTypeEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getFpcVehicleTypeId();
	}

	/**
	 * Gets fpc vehicle type id.
	 *
	 * @return the fpc vehicle type id
	 */
	public BCcDataId getFpcVehicleTypeId() {
		return fpcVehicleTypeId;
	}

	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * Sets market.
	 *
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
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
	 * Gets vehicle type description.
	 *
	 * @return the vehicle type description
	 */
	public String getVehicleTypeDescription() {
		return vehicleTypeDescription;
	}

	/**
	 * Sets vehicle type description.
	 *
	 * @param aVehicleTypeDescription the vehicle type description
	 */
	public void setVehicleTypeDescription(String aVehicleTypeDescription) {
		vehicleTypeDescription = aVehicleTypeDescription;
	}

	/**
	 * Is deleted boolean.
	 *
	 * @return the boolean
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets deleted.
	 *
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * Gets external system log.
	 *
	 * @return the external system log
	 */
	public BCcExternalSystemLogEO getLastExternalSystemLog() {
		return lastExternalSystemLog;
	}

	/**
	 * Sets external system log.
	 *
	 * @param aExternalSystemLog the external system log
	 */
	public void setLastExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLog) {
		lastExternalSystemLog = aExternalSystemLog;
	}
}
