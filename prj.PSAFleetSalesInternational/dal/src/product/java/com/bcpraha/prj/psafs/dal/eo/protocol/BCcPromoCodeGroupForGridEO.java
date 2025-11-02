package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcDataLifecycleStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoCodeGroupForGridEO}
 * </p>
 * <p>
 * Description: protocol base condition for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/20/2019 1:24 PM
 */
@Entity
@Table(name = BCcgMetadata.V_PROMO_CODE_GROUP_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcPromoCodeGroupForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROMO_CODE_GROUP_FOR_GRID_ENTITY.PROMO_CODE_GROUP_ID_FIELD_NAME, unique = true)
	private BCcDataId promoCodeGroupId;

	@Column(name = BCcgMetadata.V_PROMO_CODE_GROUP_FOR_GRID_ENTITY.PROMO_CODE_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String promoCodeGroupName;

	@Type(type = BCcDataLifecycleStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMO_CODE_GROUP_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDataLifecycleState state;

	@Column(name = BCcgMetadata.V_PROMO_CODE_GROUP_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMO_CODE_GROUP_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_PROMO_CODE_GROUP_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMO_CODE_GROUP_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcPromoCodeGroupForGridEO}
	 */
	public BCcPromoCodeGroupForGridEO() {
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
	 * @return the state
	 */
	public BCnDataLifecycleState getState() {
		return state;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
