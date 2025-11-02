package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBonusType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCreationStrategy;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBonusTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBuybackTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolCarModelSetTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolCreationStrategyEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSalesTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiDataOriginDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolTypeEO}
 * </p>
 * <p>
 * Description: Protocol type EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 131 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolTypeEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiMarketMandantDependentEO,
		BCiDataOriginDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId protocolTypeId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_CODE_LENGTH)
	private String protocolTypeCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_NAME_LENGTH)
	private String protocolTypeName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_BONUS_TYPE_NULLABLE)
	@Type(type = BCcProtocolBonusTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_BONUS_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_BONUS_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_BONUS_TYPE_LENGTH)
	private BCnProtocolBonusType protocolBonusType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_LEVEL_NULLABLE)
	@Type(type = BCcProtocolLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_LEVEL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_LEVEL_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_LEVEL_LENGTH)
	private BCnProtocolLevel protocolLevel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_SALES_TYPE_NULLABLE)
	@Type(type = BCcProtocolSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_SALES_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_SALES_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_SALES_TYPE_LENGTH)
	private BCnProtocolSalesType protocolSalesType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_BUYBACK_TYPE_NULLABLE)
	@Type(type = BCcProtocolBuybackTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_BUYBACK_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_BUYBACK_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_BUYBACK_TYPE_LENGTH)
	private BCnProtocolBuybackType protocolBuybackType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CAR_MODEL_SET_TYPE_NULLABLE)
	@Type(type = BCcProtocolCarModelSetTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CAR_MODEL_SET_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CAR_MODEL_SET_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CAR_MODEL_SET_TYPE_LENGTH)
	private BCnProtocolCarModelSetType carModelSetType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_CREATION_STRATEGY_NULLABLE)
	@Type(type = BCcProtocolCreationStrategyEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_CREATION_STRATEGY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_CREATION_STRATEGY_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_CREATION_STRATEGY_LENGTH)
	private BCnProtocolCreationStrategy protocolCreationStrategy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_IMPORTED_CAR_MODEL_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_IMPORTED_CAR_MODEL_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_IMPORTED_CAR_MODEL_SUPPORTED_NULLABLE)
	private boolean isImportedCarModelSupported;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_CUSTOM_CAR_MODEL_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_CUSTOM_CAR_MODEL_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_CUSTOM_CAR_MODEL_SUPPORTED_NULLABLE)
	private boolean isCustomCarModelSupported;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_CAR_COUNT_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_CAR_COUNT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_CAR_COUNT_REQUIRED_NULLABLE)
	private boolean isCarCountRequired;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.ORIGIN_TYPE_NULLABLE)
	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.ORIGIN_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.ORIGIN_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.ORIGIN_TYPE_LENGTH)
	private BCnDataOriginType originType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * Constructs {@link BCcProtocolTypeEO}
	 */
	public BCcProtocolTypeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolTypeId();
	}

	@Override
	public BCcDataId getItemId() {
		return getProtocolTypeId();
	}

	@Override
	public String getItemCode() {
		return getProtocolTypeCode();
	}

	@Override
	public String getItemName() {
		return getProtocolTypeName();
	}

	/**
	 * @return the protocolTypeId
	 */
	public BCcDataId getProtocolTypeId() {
		return protocolTypeId;
	}

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the protocolTypeCode
	 */
	public String getProtocolTypeCode() {
		return protocolTypeCode;
	}

	/**
	 * @param aProtocolTypeCode the protocolTypeCode to set
	 */
	public void setProtocolTypeCode(String aProtocolTypeCode) {
		protocolTypeCode = aProtocolTypeCode;
	}

	/**
	 * @return the protocolTypeName
	 */
	public String getProtocolTypeName() {
		return protocolTypeName;
	}

	/**
	 * @param aProtocolTypeName the protocolTypeName to set
	 */
	public void setProtocolTypeName(String aProtocolTypeName) {
		protocolTypeName = aProtocolTypeName;
	}

	/**
	 * @return the customerContractBonusType
	 */
	public BCnProtocolBonusType getProtocolBonusType() {
		return protocolBonusType;
	}

	/**
	 * @param aCustomerContractBonusType the customerContractBonusType to set
	 */
	public void setProtocolBonusType(BCnProtocolBonusType aCustomerContractBonusType) {
		protocolBonusType = aCustomerContractBonusType;
	}

	/**
	 * @return the protocolLevel
	 */
	public BCnProtocolLevel getProtocolLevel() {
		return protocolLevel;
	}

	/**
	 * @param aProtocolLevel the protocolLevel
	 */
	public void setProtocolLevel(BCnProtocolLevel aProtocolLevel) {
		protocolLevel = aProtocolLevel;
	}

	/**
	 * @return the protocolSalesType
	 */
	public BCnProtocolSalesType getProtocolSalesType() {
		return protocolSalesType;
	}

	/**
	 * @param aProtocolSalesType the protocolSalesType
	 */
	public void setProtocolSalesType(BCnProtocolSalesType aProtocolSalesType) {
		protocolSalesType = aProtocolSalesType;
	}

	/**
	 * @return the protocolBuybackType
	 */
	public BCnProtocolBuybackType getProtocolBuybackType() {
		return protocolBuybackType;
	}

	/**
	 * @param aProtocolBuybackType the protocolBuybackType
	 */
	public void setProtocolBuybackType(BCnProtocolBuybackType aProtocolBuybackType) {
		protocolBuybackType = aProtocolBuybackType;
	}

	/**
	 * @return the carModelSetType
	 */
	public BCnProtocolCarModelSetType getCarModelSetType() {
		return carModelSetType;
	}

	/**
	 * @param aCarModelSetType the carModelSetType
	 */
	public void setCarModelSetType(BCnProtocolCarModelSetType aCarModelSetType) {
		carModelSetType = aCarModelSetType;
	}

	/**
	 * @return the protocolCreationStrategy
	 */
	public BCnProtocolCreationStrategy getProtocolCreationStrategy() {
		return protocolCreationStrategy;
	}

	/**
	 * @param aProtocolCreationStrategy the protocolCreationStrategy
	 */
	public void setProtocolCreationStrategy(BCnProtocolCreationStrategy aProtocolCreationStrategy) {
		protocolCreationStrategy = aProtocolCreationStrategy;
	}

	/**
	 * @return the importedCarModelSupported
	 */
	public boolean isImportedCarModelSupported() {
		return isImportedCarModelSupported;
	}

	/**
	 * @param aImportedCarModelSupported the importedCarModelSupported
	 */
	public void setImportedCarModelSupported(boolean aImportedCarModelSupported) {
		isImportedCarModelSupported = aImportedCarModelSupported;
	}

	/**
	 * @return the customCarModelSupported
	 */
	public boolean isCustomCarModelSupported() {
		return isCustomCarModelSupported;
	}

	/**
	 * @param aCustomCarModelSupported the customCarModelSupported
	 */
	public void setCustomCarModelSupported(boolean aCustomCarModelSupported) {
		isCustomCarModelSupported = aCustomCarModelSupported;
	}

	/**
	 * @return the carCountRequired
	 */
	public boolean isCarCountRequired() {
		return isCarCountRequired;
	}

	/**
	 * @param aCarCountRequired the carCountRequired
	 */
	public void setCarCountRequired(boolean aCarCountRequired) {
		isCarCountRequired = aCarCountRequired;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the origin type
	 */
	@Override
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * @param aOriginType the origin type
	 */
	public void setOriginType(BCnDataOriginType aOriginType) {
		originType = aOriginType;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

}
