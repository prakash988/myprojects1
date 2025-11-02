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
 * Title: {@link BCcFpcCommercialVersionEO}
 * </p>
 * <p>
 * Description: Fpc commercial car model version
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 16:00
 */
@Entity
@Table(name = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcFpcCommercialVersionEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.FPC_COMMERCIAL_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.FPC_COMMERCIAL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.FPC_COMMERCIAL_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId fpcCommercialModelVersionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_MODEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_MODEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_MODEL_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_MODEL_CODE_LENGTH)
	private String commercialModelCode;

	@Nullable(BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_VERSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_VERSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_VERSION_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_VERSION_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_VERSION_CODE_LENGTH)
	private String commercialVersionCode;

	@Nullable(BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_VERSION_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_VERSION_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_VERSION_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_VERSION_DESCRIPTION_NULLABLE, length = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.COMMERCIAL_VERSION_DESCRIPTION_LENGTH)
	private String commercialVersionDescription;

	@Nullable(BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.IS_DELETED_NULLABLE)
	private boolean deleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_COMMERCIAL_VERSION_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	/**
	 * {@link BCcFpcCommercialVersionEO}
	 */
	public BCcFpcCommercialVersionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getFpcCommercialModelVersionId();
	}

	/**
	 * Gets fpc commercial model version id.
	 *
	 * @return the fpc commercial model version id
	 */
	public BCcDataId getFpcCommercialModelVersionId() {
		return fpcCommercialModelVersionId;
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
	 * Gets commercial version description.
	 *
	 * @return the commercial version description
	 */
	public String getCommercialVersionDescription() {
		return commercialVersionDescription;
	}

	/**
	 * Sets commercial version description.
	 *
	 * @param aCommercialVersionDescription the commercial version description
	 */
	public void setCommercialVersionDescription(String aCommercialVersionDescription) {
		commercialVersionDescription = aCommercialVersionDescription;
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
