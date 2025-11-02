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
 * Title: {@link BCcFpcOptionalCategoryEO}
 * </p>
 * <p>
 * Description: FPC optional category EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.01.2023 15:01
 */
@Entity
@Table(name = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.SEQUENCE_NAME)
})
public class BCcFpcOptionalCategoryEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.FPC_OPTIONAL_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.FPC_OPTIONAL_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.FPC_OPTIONAL_CATEGORY_ID_NULLABLE, unique = true)
	private BCcDataId fpcOptionalCategoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.OPTIONAL_CATEGORY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.OPTIONAL_CATEGORY_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.OPTIONAL_CATEGORY_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.OPTIONAL_CATEGORY_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.OPTIONAL_CATEGORY_CODE_LENGTH)
	private String optionalCategoryCode;

	@Nullable(BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.OPTIONAL_CATEGORY_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.OPTIONAL_CATEGORY_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.OPTIONAL_CATEGORY_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.OPTIONAL_CATEGORY_DESCRIPTION_NULLABLE, length = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.OPTIONAL_CATEGORY_DESCRIPTION_LENGTH)
	private String optionalCategoryDescription;

	@Nullable(BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.IS_DELETED_NULLABLE)
	private boolean deleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_OPTIONAL_CATEGORY_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	/**
	 * {@link BCcFpcOptionalCategoryEO}
	 */
	public BCcFpcOptionalCategoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getFpcOptionalCategoryId();
	}

	/**
	 * Gets fpc optional category id.
	 *
	 * @return the fpc optional category id
	 */
	public BCcDataId getFpcOptionalCategoryId() {
		return fpcOptionalCategoryId;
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
	 * Gets optional category code.
	 *
	 * @return the optional category code
	 */
	public String getOptionalCategoryCode() {
		return optionalCategoryCode;
	}

	/**
	 * Sets optional category code.
	 *
	 * @param aOptionalCategoryCode the optional category code
	 */
	public void setOptionalCategoryCode(String aOptionalCategoryCode) {
		optionalCategoryCode = aOptionalCategoryCode;
	}

	/**
	 * Gets optional category description.
	 *
	 * @return the optional category description
	 */
	public String getOptionalCategoryDescription() {
		return optionalCategoryDescription;
	}

	/**
	 * Sets optional category description.
	 *
	 * @param aOptionalCategoryDescription the optional category description
	 */
	public void setOptionalCategoryDescription(String aOptionalCategoryDescription) {
		optionalCategoryDescription = aOptionalCategoryDescription;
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
