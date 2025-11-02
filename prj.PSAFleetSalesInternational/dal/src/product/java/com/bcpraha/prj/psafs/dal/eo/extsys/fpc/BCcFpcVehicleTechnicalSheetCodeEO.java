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
 * Title: {@link BCcFpcVehicleTechnicalSheetCodeEO}
 * </p>
 * <p>
 * Description: Car model attribute assignment
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 16:40
 */
@Entity
@Table(name = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.SEQUENCE_NAME)
})
public class BCcFpcVehicleTechnicalSheetCodeEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.FPC_VEHICLE_TECHNICAL_SHEET_CODE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.FPC_VEHICLE_TECHNICAL_SHEET_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.FPC_VEHICLE_TECHNICAL_SHEET_CODE_ID_NULLABLE, unique = true)
	private BCcDataId fpcVehicleTechnicalSheetCodeId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.BMVSS_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.BMVSS_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.BMVSS_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.BMVSS_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.BMVSS_CODE_LENGTH)
	private String bmvsCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.TECHNICAL_DATA_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.TECHNICAL_DATA_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.TECHNICAL_DATA_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.TECHNICAL_DATA_TYPE_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.TECHNICAL_DATA_TYPE_CODE_LENGTH)
	private String technicalDataTypeCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.TECHNICAL_DATA_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.TECHNICAL_DATA_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.TECHNICAL_DATA_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.TECHNICAL_DATA_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.TECHNICAL_DATA_CODE_LENGTH)
	private String technicalDataCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.IS_DELETED_NULLABLE)
	private boolean deleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	/**
	 * New instance
	 */
	public BCcFpcVehicleTechnicalSheetCodeEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getFpcVehicleTechnicalSheetCodeId();
	}

	/**
	 * Gets fpc vehicle technical sheet code id.
	 *
	 * @return the fpc vehicle technical sheet code id
	 */
	public BCcDataId getFpcVehicleTechnicalSheetCodeId() {
		return fpcVehicleTechnicalSheetCodeId;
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
	 * Gets technical data type code.
	 *
	 * @return the technical data type code
	 */
	public String getTechnicalDataTypeCode() {
		return technicalDataTypeCode;
	}

	/**
	 * Sets technical data type code.
	 *
	 * @param aTechnicalDataTypeCode the technical data type code
	 */
	public void setTechnicalDataTypeCode(String aTechnicalDataTypeCode) {
		technicalDataTypeCode = aTechnicalDataTypeCode;
	}

	/**
	 * Gets technical data code.
	 *
	 * @return the technical data code
	 */
	public String getTechnicalDataCode() {
		return technicalDataCode;
	}

	/**
	 * Sets technical data code.
	 *
	 * @param aTechnicalDataCode the technical data code
	 */
	public void setTechnicalDataCode(String aTechnicalDataCode) {
		technicalDataCode = aTechnicalDataCode;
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
