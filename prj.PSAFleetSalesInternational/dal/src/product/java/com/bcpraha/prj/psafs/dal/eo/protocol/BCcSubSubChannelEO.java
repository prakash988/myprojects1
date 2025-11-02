package com.bcpraha.prj.psafs.dal.eo.protocol;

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

import org.hibernate.annotations.Formula;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcDataLifecycleStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSubSubChannelEO}
 * </p>
 * <p>
 * Description: Sub sub channel EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.04.2023 10:49
 */
@Entity
@Table(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SEQUENCE_NAME)
})
public class BCcSubSubChannelEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_ID_NULLABLE, unique = true)
	private BCcDataId subSubChannelId;

	@Nullable(BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_CODE_NULLABLE, length = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_CODE_LENGTH)
	private String subSubChannelCode;

	@Nullable(BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_NAME_NULLABLE, length = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_NAME_LENGTH)
	private String subSubChannelName;

	@Nullable(BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Type(type = BCcDataLifecycleStateEnumUserType.PATH)
	@Formula("(select resolveDataLifeCycleState(" + BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_SINCE_FIELD_NAME + ", "
			+ BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_UNTIL_FIELD_NAME + ", true))")
	private BCnDataLifecycleState state;

	@Nullable(BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * Constructs {@link BCcSubSubChannelEO}
	 */
	public BCcSubSubChannelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSubSubChannelId();
	}

	@Override
	public BCcDataId getItemId() {
		return getSubSubChannelId();
	}

	@Override
	public String getItemCode() {
		return getSubSubChannelCode();
	}

	@Override
	public String getItemName() {
		return getSubSubChannelName();
	}

	/**
	 * @return the subSubChannelId
	 */
	public BCcDataId getSubSubChannelId() {
		return subSubChannelId;
	}

	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	@Override
	public BCcDataId getMarketId() {
		return getMarket().getMarketId();
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * @return the subSubChannelCode
	 */
	public String getSubSubChannelCode() {
		return subSubChannelCode;
	}

	/**
	 * @param aSubSubChannelCode the subSubChannelCode
	 */
	public void setSubSubChannelCode(String aSubSubChannelCode) {
		subSubChannelCode = aSubSubChannelCode;
	}

	/**
	 * @return the subSubChannelName
	 */
	public String getSubSubChannelName() {
		return subSubChannelName;
	}

	/**
	 * @param aSubSubChannelName the subSubChannelName
	 */
	public void setSubSubChannelName(String aSubSubChannelName) {
		subSubChannelName = aSubSubChannelName;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return gets active flag
	 */
	public boolean isActive() {
		return BCnDataLifecycleState.ACTIVE.equals(state);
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
