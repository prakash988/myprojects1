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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoCodeGroupEO}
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
@Table(name = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoCodeGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId promoCodeGroupId;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_NAME_NULLABLE, length = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_NAME_LENGTH)
	private String promoCodeGroupName;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * Constructs {@link BCcPromoCodeGroupEO}
	 */
	public BCcPromoCodeGroupEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoCodeGroupId();
	}

	/**
	 * @return the promoCodeGroupId
	 */
	public BCcDataId getPromoCodeGroupId() {
		return promoCodeGroupId;
	}

	/**
	 * @return the promoCodeGroupName
	 */
	public String getPromoCodeGroupName() {
		return promoCodeGroupName;
	}

	/**
	 * @param aPromoCodeGroupName the promoCodeGroupName
	 */
	public void setPromoCodeGroupName(String aPromoCodeGroupName) {
		promoCodeGroupName = aPromoCodeGroupName;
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
