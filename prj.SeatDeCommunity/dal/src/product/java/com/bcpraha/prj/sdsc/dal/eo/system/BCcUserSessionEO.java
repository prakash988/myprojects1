package com.bcpraha.prj.sdsc.dal.eo.system;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.system.BCcApplicationModuleEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserSessionEO}
 * </p>
 * <p>
 * Description: User session EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 22 $
 * @date 29.5.2014 11:39:58
 */

@Entity
@Table(name = BCcgMetadata.DSY_USER_SESSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_SESSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_USER_SESSION_ENTITY.SEQUENCE_NAME)
})
public class BCcUserSessionEO extends BCcCommonPersistentEO implements BCiDepartmentDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_USER_SESSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_SESSION_ENTITY.USER_SESSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_SESSION_ENTITY.USER_SESSION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SESSION_ENTITY.USER_SESSION_ID_NULLABLE, unique = true)
	private BCcDataId userSessionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_SESSION_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_SESSION_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SESSION_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_SESSION_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_SESSION_ENTITY.USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SESSION_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	private BCcUserRoleDefinitionEO userRoleDefinition;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_SESSION_ENTITY.DEPARTMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_SESSION_ENTITY.DEPARTMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SESSION_ENTITY.DEPARTMENT_ID_NULLABLE)
	private BCcDepartmentEO department;

	@Type(type = BCcApplicationModuleEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_USER_SESSION_ENTITY.APPLICATION_MODULE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SESSION_ENTITY.APPLICATION_MODULE_NULLABLE)
	private BCnApplicationModule applicationModule;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_USER_SESSION_ENTITY.LOGIN_DATE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SESSION_ENTITY.LOGIN_DATE_NULLABLE)
	private Date loginDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_USER_SESSION_ENTITY.LAST_ACTIVITY_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SESSION_ENTITY.LAST_ACTIVITY_AT_NULLABLE)
	private Date lastActivityAt;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_USER_SESSION_ENTITY.LOGOUT_DATE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SESSION_ENTITY.LOGOUT_DATE_NULLABLE)
	private Date logoutDate;

	/**
	 * Constructs {@link BCcUserSessionEO}
	 */
	public BCcUserSessionEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getUserSessionId();
	}

	/**
	 * @return the userSessionId
	 */
	public BCcDataId getUserSessionId() {
		return userSessionId;
	}

	/**
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @param aUser the user to set
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
	}

	/**
	 * @return the userRoleDefinition
	 */
	public BCcUserRoleDefinitionEO getUserRoleDefinition() {
		return userRoleDefinition;
	}

	/**
	 * @param aUserRoleDefinition the userRoleDefinition to set
	 */
	public void setUserRoleDefinition(BCcUserRoleDefinitionEO aUserRoleDefinition) {
		userRoleDefinition = aUserRoleDefinition;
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
	 * @return the applicationModule
	 */
	public BCnApplicationModule getApplicationModule() {
		return applicationModule;
	}

	/**
	 * @param aApplicationModule the applicationModule to set
	 */
	public void setApplicationModule(BCnApplicationModule aApplicationModule) {
		applicationModule = aApplicationModule;
	}

	/**
	 * @return the loginDate
	 */
	public Date getLoginDate() {
		return loginDate;
	}

	/**
	 * @param aLoginDate the loginDate to set
	 */
	public void setLoginDate(Date aLoginDate) {
		loginDate = aLoginDate;
	}

	/**
	 * @return the lastActivityAt
	 */
	public Date getLastActivityAt() {
		return lastActivityAt;
	}

	/**
	 * @param aLastActivityAt the lastActivityAt to set
	 */
	public void setLastActivityAt(Date aLastActivityAt) {
		lastActivityAt = aLastActivityAt;
	}

	/**
	 * @return the logoutDate
	 */
	public Date getLogoutDate() {
		return logoutDate;
	}

	/**
	 * @param aLogoutDate the logoutDate to set
	 */
	public void setLogoutDate(Date aLogoutDate) {
		logoutDate = aLogoutDate;
	}

}
