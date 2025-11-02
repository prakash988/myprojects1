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
 * Title: {@link BCcFpcTechnicalDataEO}
 * </p>
 * <p>
 * Description: Fpc car model attribute
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 13:58
 */
@Entity
@Table(name = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.SEQUENCE_NAME)
})
public class BCcFpcTechnicalDataEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.FPC_TECHNICAL_DATA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.FPC_TECHNICAL_DATA_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.FPC_TECHNICAL_DATA_ID_NULLABLE, unique = true)
	private BCcDataId fpcTechnicalDataId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_TYPE_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_TYPE_CODE_LENGTH)
	private String technicalDataTypeCode;

	@Nullable(BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_CODE_LENGTH)
	private String technicalDataCode;

	@Nullable(BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_DESCRIPTION_NULLABLE, length = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.TECHNICAL_DATA_DESCRIPTION_LENGTH)
	private String technicalDataDescription;

	@Nullable(BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.IS_DELETED_NULLABLE)
	private boolean deleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_TECHNICAL_DATA_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	/**
	 * {@link BCcFpcTechnicalDataEO}
	 */
	public BCcFpcTechnicalDataEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getFpcTechnicalDataId();
	}

	/**
	 * Gets fpc technical data id.
	 *
	 * @return the fpc technical data id
	 */
	public BCcDataId getFpcTechnicalDataId() {
		return fpcTechnicalDataId;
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
	 * Gets technical data description.
	 *
	 * @return the technical data description
	 */
	public String getTechnicalDataDescription() {
		return technicalDataDescription;
	}

	/**
	 * Sets technical data description.
	 *
	 * @param aTechnicalDataDescription the technical data description
	 */
	public void setTechnicalDataDescription(String aTechnicalDataDescription) {
		technicalDataDescription = aTechnicalDataDescription;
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
