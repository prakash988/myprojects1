package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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
import javax.persistence.OrderBy;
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
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcDataLifecycleStateEnumUserType;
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
 * Title: {@link BCcPromoCodeEO}
 * </p>
 * <p>
 * Description: promo code EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/1/2020 3:42 PM
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROMO_CODE_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoCodeEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiMarketMandantDependentEO,
		BCiDataOriginDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROMO_CODE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_ID_NULLABLE, unique = true)
	private BCcDataId promoCodeId;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROMO_CODE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_GROUP_ID_NULLABLE)
	private BCcPromoCodeGroupEO promoCodeGroup;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NULLABLE, length = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_LENGTH)
	private String promoCode;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NAME_NULLABLE, length = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NAME_LENGTH)
	private String promoCodeName;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Type(type = BCcDataLifecycleStateEnumUserType.PATH)
	@Formula("(select resolveDataLifeCycleState(" + BCcgMetadata.DPR_PROMO_CODE_ENTITY.VALID_SINCE_FIELD_NAME + ", "
			+ BCcgMetadata.DPR_PROMO_CODE_ENTITY.VALID_UNTIL_FIELD_NAME + ", true))")
	private BCnDataLifecycleState state;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_ENTITY.ORIGIN_TYPE_NULLABLE)
	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.ORIGIN_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_ENTITY.ORIGIN_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROMO_CODE_ENTITY.ORIGIN_TYPE_LENGTH)
	private BCnDataOriginType originType;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROMO_CODE_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROMO_CODE_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMO_CODE_SUB_SUB_CHANNEL_EO.PROMO_CODE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPromoCodeSubSubChannelEO> promoCodeSubSubChannelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMO_CODE_HISTORY_EO.PROMO_CODE_EO, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PROMO_CODE_HISTORY_EO.CHANGED_AT + " DESC")
	private final Collection<BCcPromoCodeHistoryEO> promoCodeHistoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPromoCodeEO}
	 */
	public BCcPromoCodeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoCodeId();
	}

	@Override
	public BCcDataId getItemId() {
		return getPromoCodeId();
	}

	@Override
	public String getItemCode() {
		return getPromoCode();
	}

	@Override
	public String getItemName() {
		return getPromoCodeName();
	}

	/**
	 * @return promo code id
	 */
	public BCcDataId getPromoCodeId() {
		return promoCodeId;
	}

	/**
	 * @return market mandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return promo code group
	 */
	public BCcPromoCodeGroupEO getPromoCodeGroup() {
		return promoCodeGroup;
	}

	/**
	 * @return promo code group id
	 */
	public BCcDataId getPromoCodeGroupId() {
		return promoCodeGroup == null ? null : promoCodeGroup.getPromoCodeGroupId();
	}

	/**
	 * @param aPromoCodeGroup promo code group
	 */
	public void setPromoCodeGroup(BCcPromoCodeGroupEO aPromoCodeGroup) {
		promoCodeGroup = aPromoCodeGroup;
	}

	/**
	 * @return promo code
	 */
	public String getPromoCode() {
		return promoCode;
	}

	/**
	 * @param aPromoCode promo code
	 */
	public void setPromoCode(String aPromoCode) {
		promoCode = aPromoCode;
	}

	/**
	 * @return promo code name
	 */
	public String getPromoCodeName() {
		return promoCodeName;
	}

	/**
	 * @param aPromoCodeName promo code name
	 */
	public void setPromoCodeName(String aPromoCodeName) {
		promoCodeName = aPromoCodeName;
	}

	/**
	 * @return valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the state
	 */
	public BCnDataLifecycleState getState() {
		return state;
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
	 * @return created by
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the promoCodeSubSubChannelCollection
	 */
	public Collection<BCcPromoCodeSubSubChannelEO> getPromoCodeSubSubChannelCollection() {
		return promoCodeSubSubChannelCollection;
	}

	/**
	 * @return promo code history collection
	 */
	public Collection<BCcPromoCodeHistoryEO> getPromoCodeHistoryCollection() {
		return promoCodeHistoryCollection;
	}
}
