package com.bcpraha.prj.sdsc.dal.eo.system;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.dal.common.system.BCcUserRoleEnumUserType;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalDwhUserRolePrimaryKeyEO}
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
 * @version $Rev: 2490 $
 * @date 22.6.2015 14:47:58
 */

@Embeddable
public class BCcExternalDwhUserRolePrimaryKeyEO implements Serializable {

	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ROLE_ENTITY.PORTAL_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private Integer portalUserIdent;

	@Type(type = BCcUserRoleEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ROLE_ENTITY.USER_ROLE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnUserRole userRole;

	/**
	 * Constructs {@link BCcExternalDwhUserRolePrimaryKeyEO}
	 */
	public BCcExternalDwhUserRolePrimaryKeyEO() {
		super();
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

	@Override
	public boolean equals(Object aObject) {
		if (this == aObject) {
			return true;
		}
		if (aObject == null) {
			return false;
		}
		if (!(this.getClass().equals(aObject.getClass()))) {
			return false;
		}
		BCcExternalDwhUserRolePrimaryKeyEO other = (BCcExternalDwhUserRolePrimaryKeyEO) aObject;
		if (!BCsObjectUtils.objectsEqual(portalUserIdent, other.getPortalUserIdent())) {
			return false;
		}
		if (!BCsObjectUtils.objectsEqual(userRole, other.getUserRole())) {
			return false;
		}
		return true;
	}

	@Override
	public int hashCode() {
		BCcHashCodeBuilder builder = new BCcHashCodeBuilder();
		builder.append(portalUserIdent);
		builder.append(userRole);

		return builder.toHashCode();
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
