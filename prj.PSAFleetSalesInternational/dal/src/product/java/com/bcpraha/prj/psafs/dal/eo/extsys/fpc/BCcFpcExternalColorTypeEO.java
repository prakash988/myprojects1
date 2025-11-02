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
 * Title: {@link BCcFpcExternalColorTypeEO}
 * </p>
 * <p>
 * Description: Fpc external colour type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2023 13:47
 */
@Entity
@Table(name = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcFpcExternalColorTypeEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.FPC_EXTERNAL_COLOR_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.FPC_EXTERNAL_COLOR_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.FPC_EXTERNAL_COLOR_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId fpcExternalColorTypeId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.EXTERNAL_COLOR_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.EXTERNAL_COLOR_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.EXTERNAL_COLOR_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.EXTERNAL_COLOR_TYPE_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.EXTERNAL_COLOR_TYPE_CODE_LENGTH)
	private String codeTypeExtColor;

	@Nullable(BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.EXTERNAL_COLOR_TYPE_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.EXTERNAL_COLOR_TYPE_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.EXTERNAL_COLOR_TYPE_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.EXTERNAL_COLOR_TYPE_DESCRIPTION_NULLABLE, length = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.EXTERNAL_COLOR_TYPE_DESCRIPTION_LENGTH)
	private String descriptionTypeExtColor;

	@Nullable(BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.IS_DELETED_NULLABLE)
	private boolean deleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	/**
	 * {@link BCcFpcExternalColorTypeEO}
	 */
	public BCcFpcExternalColorTypeEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getFpcExternalColorTypeId();
	}

	/**
	 * Gets fpc external color type id.
	 *
	 * @return the fpc external color type id
	 */
	public BCcDataId getFpcExternalColorTypeId() {
		return fpcExternalColorTypeId;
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
	 * Gets code type ext color.
	 *
	 * @return the code type ext color
	 */
	public String getCodeTypeExtColor() {
		return codeTypeExtColor;
	}

	/**
	 * Sets code type ext color.
	 *
	 * @param aCodeTypeExtColor the code type ext color
	 */
	public void setCodeTypeExtColor(String aCodeTypeExtColor) {
		codeTypeExtColor = aCodeTypeExtColor;
	}

	/**
	 * Gets description type ext color.
	 *
	 * @return the description type ext color
	 */
	public String getDescriptionTypeExtColor() {
		return descriptionTypeExtColor;
	}

	/**
	 * Sets description type ext color.
	 *
	 * @param aDescriptionTypeExtColor the description type ext color
	 */
	public void setDescriptionTypeExtColor(String aDescriptionTypeExtColor) {
		descriptionTypeExtColor = aDescriptionTypeExtColor;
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
