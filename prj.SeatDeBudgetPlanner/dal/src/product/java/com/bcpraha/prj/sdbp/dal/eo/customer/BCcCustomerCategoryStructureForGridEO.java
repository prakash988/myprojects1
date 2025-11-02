package com.bcpraha.prj.sdbp.dal.eo.customer;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.customer.BCcCustomerCategoryStructureStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryStructureForGridEO}
 * </p>
 * <p>
 * Description: Customer category structure for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 8/1/2023 4:35 PM
 */
@Entity
@Table(name = BCcgMetadata.V_CC_STRUCTURE_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerCategoryStructureForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_FOR_GRID_ENTITY.CC_STRUCTURE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryStructureId;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_FOR_GRID_ENTITY.CC_STRUCTURE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryStructureCode;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_FOR_GRID_ENTITY.CC_STRUCTURE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryStructureName;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_FOR_GRID_ENTITY.CC_STRUCTURE_VERSION_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryStructureVersion;

	@Type(type = BCcCustomerCategoryStructureStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerCategoryStructureState customerCategoryStructureState;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcCustomerCategoryStructureForGridEO}
	 */
	public BCcCustomerCategoryStructureForGridEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCategoryStructureId();
	}

	/**
	 * @return the customerCategoryStructureId
	 */
	public BCcDataId getCustomerCategoryStructureId() {
		return customerCategoryStructureId;
	}

	/**
	 * @return the customerCategoryStructureCode
	 */
	public String getCustomerCategoryStructureCode() {
		return customerCategoryStructureCode;
	}

	/**
	 * @return the customerCategoryStructureName
	 */
	public String getCustomerCategoryStructureName() {
		return customerCategoryStructureName;
	}

	/**
	 * @return the customerCategoryStructureVersion
	 */
	public String getCustomerCategoryStructureVersion() {
		return customerCategoryStructureVersion;
	}

	/**
	 * @return the customerCategoryStructureState
	 */
	public BCnCustomerCategoryStructureState getCustomerCategoryStructureState() {
		return customerCategoryStructureState;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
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
