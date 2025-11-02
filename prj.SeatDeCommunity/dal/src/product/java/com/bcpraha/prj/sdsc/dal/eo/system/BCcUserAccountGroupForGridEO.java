package com.bcpraha.prj.sdsc.dal.eo.system;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserAccountGroupForGridEO}
 * </p>
 * <p>
 * Description: User account group for grid EO
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/3/2019 9:40 AM
 */

@Entity
@Table(name = BCcgMetadata.V_USER_ACCOUNT_GROUP_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcUserAccountGroupForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.USER_ACCOUNT_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_USER_ACCOUNT_GROUP_FOR_GRID_ENTITY.USER_ACCOUNT_GROUP_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId userAccountGroupId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.PARENT_USER_ACCOUNT_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_USER_ACCOUNT_GROUP_FOR_GRID_ENTITY.PARENT_USER_ACCOUNT_GROUP_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId parentUserAccountGroupId;

	@Column(name = BCcgMetadata.V_USER_ACCOUNT_GROUP_FOR_GRID_ENTITY.USER_ACCOUNT_GROUP_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private Integer userAccountGroupNumber;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.MASTER_UA_GROUP_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_USER_ACCOUNT_GROUP_FOR_GRID_ENTITY.MASTER_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId masterUserId;

	@Column(name = BCcgMetadata.V_USER_ACCOUNT_GROUP_FOR_GRID_ENTITY.MASTER_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String masterUserName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.SLAVE_UA_GROUP_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_USER_ACCOUNT_GROUP_FOR_GRID_ENTITY.SLAVE_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId slaveUserId;

	@Column(name = BCcgMetadata.V_USER_ACCOUNT_GROUP_FOR_GRID_ENTITY.SLAVE_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String slaveUserName;

	@Column(name = BCcgMetadata.V_USER_ACCOUNT_GROUP_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUser;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_USER_ACCOUNT_GROUP_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	/**
	 * @return the userAccountGroupId
	 */
	public BCcDataId getUserAccountGroupId() {
		return userAccountGroupId;
	}

	/**
	 * @return the parentUserAccountGroupId
	 */
	public BCcDataId getParentUserAccountGroupId() {
		return parentUserAccountGroupId;
	}

	/**
	 * @return the userAccountGroupNumber
	 */
	public Integer getUserAccountGroupNumber() {
		return userAccountGroupNumber;
	}

	/**
	 * @return the masterUserId
	 */
	public BCcDataId getMasterUserId() {
		return masterUserId;
	}

	/**
	 * @return the masterUserName
	 */
	public String getMasterUserName() {
		return masterUserName;
	}

	/**
	 * @return the slaveUserId
	 */
	public BCcDataId getSlaveUserId() {
		return slaveUserId;
	}

	/**
	 * @return the slaveUserName
	 */
	public String getSlaveUserName() {
		return slaveUserName;
	}

	/**
	 * @return the createdByUser
	 */
	public String getCreatedByUser() {
		return createdByUser;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	@Override
	protected Object getBusinessKey() {
		return userAccountGroupId;
	}
}
