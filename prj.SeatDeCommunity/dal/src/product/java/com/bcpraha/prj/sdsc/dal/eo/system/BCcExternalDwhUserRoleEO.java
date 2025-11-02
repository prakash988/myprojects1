package com.bcpraha.prj.sdsc.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.dal.common.system.BCcUserRoleEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalDwhUserRoleEO}
 * </p>
 * <p>
 * Description: External DWH user role EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 22.6.2015 14:41:58
 */

@Entity
@Table(name = BCcgMetadata.V_ESR_DWH_USER_ROLE_ENTITY.ENTITY_NAME)
public class BCcExternalDwhUserRoleEO extends BCcCommonEO {

	@Id
	private BCcExternalDwhUserRolePrimaryKeyEO primaryKey;

	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ROLE_ENTITY.PORTAL_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private Integer portalUserIdent;

	@Type(type = BCcUserRoleEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ROLE_ENTITY.USER_ROLE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnUserRole userRole;

	/**
	 * Constructs {@link BCcExternalDwhUserRoleEO}
	 */
	public BCcExternalDwhUserRoleEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return primaryKey;
	}

	/**
	 * @return the portalUserId
	 */
	public Integer getPortalUserIdent() {
		return portalUserIdent;
	}

	/**
	 * @return the userRole
	 */
	public BCnUserRole getUserRole() {
		return userRole;
	}

}
