package com.bcpraha.prj.sdsc.dal.eo.system;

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
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserAccountGroupEO}
 * </p>
 * <p>
 * Description: User account group EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2019 13:48
 */
@Entity
@Table(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcUserAccountGroupEO extends BCcCommonPersistentEO implements BCiDepartmentDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.USER_ACCOUNT_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.USER_ACCOUNT_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.USER_ACCOUNT_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId userAccountGroupId;

	@Nullable(BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.DEPARTMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.DEPARTMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.DEPARTMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.DEPARTMENT_ID_NULLABLE)
	private BCcDepartmentEO department;

	@Nullable(BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.USER_ACCOUNT_GROUP_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.USER_ACCOUNT_GROUP_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.USER_ACCOUNT_GROUP_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.USER_ACCOUNT_GROUP_NUMBER_NULLABLE, length = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.USER_ACCOUNT_GROUP_NUMBER_LENGTH)
	private String userAccountGroupNumber;

	@Nullable(BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.PARENT_USER_ACCOUNT_GROUP_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.PARENT_USER_ACCOUNT_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.PARENT_USER_ACCOUNT_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.PARENT_USER_ACCOUNT_GROUP_ID_NULLABLE)
	private BCcUserAccountGroupEO parentUserAccountGroup;

	@Nullable(BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.MASTER_UA_GROUP_ITEM_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.MASTER_UA_GROUP_ITEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.MASTER_UA_GROUP_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.MASTER_UA_GROUP_ITEM_ID_NULLABLE)
	private BCcUserAccountGroupItemEO masterUserAccountGroupItem;

	@Nullable(BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.SLAVE_UA_GROUP_ITEM_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.SLAVE_UA_GROUP_ITEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.SLAVE_UA_GROUP_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.SLAVE_UA_GROUP_ITEM_ID_NULLABLE)
	private BCcUserAccountGroupItemEO slaveUserAccountGroupItem;

	@OneToMany(mappedBy = BCcgEntityMetadata.USER_ACCOUNT_GROUP_ITEM_EO.USER_ACCOUNT_GROUP, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcUserAccountGroupItemEO> userAccountGroupItemCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcUserAccountGroupEO}
	 */
	public BCcUserAccountGroupEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUserAccountGroupId();
	}

	/**
	 * @return the userAccountGroupId
	 */
	public BCcDataId getUserAccountGroupId() {
		return userAccountGroupId;
	}

	/**
	 * @return the department
	 */
	@Override
	public BCcDepartmentEO getDepartment() {
		return department;
	}

	/**
	 * @param aDepartment the department
	 */
	public void setDepartment(BCcDepartmentEO aDepartment) {
		department = aDepartment;
	}

	/**
	 * @return the userAccountGroupNumber
	 */
	public String getUserAccountGroupNumber() {
		return userAccountGroupNumber;
	}

	/**
	 * @param aUserAccountGroupNumber the userAccountGroupNumber
	 */
	public void setUserAccountGroupNumber(String aUserAccountGroupNumber) {
		userAccountGroupNumber = aUserAccountGroupNumber;
	}

	/**
	 * @return the parentUserAccountGroup
	 */
	public BCcUserAccountGroupEO getParentUserAccountGroup() {
		return parentUserAccountGroup;
	}

	/**
	 * @param aParentUserAccountGroup the parentUserAccountGroup
	 */
	public void setParentUserAccountGroup(BCcUserAccountGroupEO aParentUserAccountGroup) {
		parentUserAccountGroup = aParentUserAccountGroup;
	}

	/**
	 * @return the masterUserAccountGroupItem
	 */
	public BCcUserAccountGroupItemEO getMasterUserAccountGroupItem() {
		return masterUserAccountGroupItem;
	}

	/**
	 * @param aMasterUserAccountGroupItem the masterUserAccountGroupItem
	 */
	public void setMasterUserAccountGroupItem(BCcUserAccountGroupItemEO aMasterUserAccountGroupItem) {
		masterUserAccountGroupItem = aMasterUserAccountGroupItem;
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
	 * @return the slaveUserAccountGroupItem
	 */
	public BCcUserAccountGroupItemEO getSlaveUserAccountGroupItem() {
		return slaveUserAccountGroupItem;
	}

	/**
	 * @param aSlaveUserAccountGroupItem the slaveUserAccountGroupItem
	 */
	public void setSlaveUserAccountGroupItem(BCcUserAccountGroupItemEO aSlaveUserAccountGroupItem) {
		slaveUserAccountGroupItem = aSlaveUserAccountGroupItem;
	}

	/**
	 * @return the userAccountGroupCollection
	 */
	public Collection<BCcUserAccountGroupItemEO> getUserAccountGroupItemCollection() {
		return userAccountGroupItemCollection;
	}
}
