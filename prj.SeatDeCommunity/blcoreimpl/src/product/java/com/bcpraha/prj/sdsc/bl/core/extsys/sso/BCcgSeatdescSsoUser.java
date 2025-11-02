package com.bcpraha.prj.sdsc.bl.core.extsys.sso;

import java.util.Arrays;
import java.util.Objects;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.common.datamng.BCxUnassignedSmartDataObjectFieldException;
import com.bcpraha.lib.customer.seatde.sso.user.BCcgSeatdeSsoUser;
import com.bcpraha.prj.sdsc.bl.common.system.BCnSalutationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcgSeatdescSsoUser}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2009 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.1$
 */

public class BCcgSeatdescSsoUser extends BCcgSeatdeSsoUser<BCnUserRole> implements BCiSeatdescSsoUser {

	private static BCiSeatdescSsoUser defaultSsoUser;

	private BCnSalutationType salutationType;
	private boolean salutationTypeFlag = false;

	private String[] regionCodes;
	private boolean regionCodesFlag = false;

	private String[] districtCodes;
	private boolean districtCodesFlag = false;

	/**
	 * Gets default user
	 *
	 * @return default user
	 */
	public static BCiSeatdescSsoUser getDefaultSsoUser() {
		if (defaultSsoUser != null) {
			return defaultSsoUser;
		}

		synchronized (BCcgSeatdescSsoUser.class) {
			if (defaultSsoUser != null) {
				return defaultSsoUser;
			}

			BCcgSeatdescSsoUser ssoUser = new BCcgSeatdescSsoUser();
			ssoUser.setDealerCode(null);
			ssoUser.setFirstName(null);
			ssoUser.setLastName(null);
			ssoUser.setLoginName(null);
			ssoUser.setPortalUserId(null);
			ssoUser.setSeatUser(false);
			ssoUser.setUserRoles(new BCnUserRole[0]);
			ssoUser.setSalutationType(null);
			ssoUser.setRegionCodes(null);
			ssoUser.setDistrictCodes(null);

			defaultSsoUser = ssoUser;
			return defaultSsoUser;
		}
	}

	@Override
	public BCnSalutationType getSalutationType() {
		if (salutationTypeFlag) {
			throw new BCxUnassignedSmartDataObjectFieldException("The field salutationType in the class BCcgSeatdescSsoUser has not been set.");
		}
		return salutationType;
	}

	/**
	 * Sets the salutation type
	 *
	 * @param aSalutationType the salutation type
	 */
	public void setSalutationType(BCnSalutationType aSalutationType) {
		salutationTypeFlag = true;
		salutationType = aSalutationType;
	}

	@Override
	public String[] getRegionCodes() {
		if (!regionCodesFlag) {
			throw new BCxUnassignedSmartDataObjectFieldException("The field regionCodes in the class BCcgSeatdescSsoUser has not been set.");
		}
		return regionCodes;
	}

	/**
	 * Sets the region codes
	 *
	 * @param aRegionCodes the region codes
	 */
	public void setRegionCodes(String[] aRegionCodes) {
		regionCodesFlag = true;
		regionCodes = aRegionCodes;
	}

	@Override
	public String[] getDistrictCodes() {
		if (!districtCodesFlag) {
			throw new BCxUnassignedSmartDataObjectFieldException("The field districtCodes in the class BCcgSeatdescSsoUser has not been set.");
		}
		return districtCodes;
	}

	/**
	 * Setter method for property districtCodes.
	 *
	 * @param aDistrictCodes districts to be set
	 */
	public void setDistrictCodes(String[] aDistrictCodes) {
		districtCodesFlag = true;
		districtCodes = aDistrictCodes;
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
		if (!super.equals(aObject)) {
			return false;
		}

		BCcgSeatdescSsoUser obj = (BCcgSeatdescSsoUser) aObject;

		if (salutationTypeFlag != obj.salutationTypeFlag) {
			return false;
		}
		if (salutationTypeFlag) {
			if (!(Objects.equals(salutationType, obj.salutationType))) {
				return false;
			}
		}
		if (regionCodesFlag != obj.regionCodesFlag) {
			return false;
		}
		if (regionCodesFlag) {
			if (!(Arrays.equals(regionCodes, obj.regionCodes))) {
				return false;
			}
		}
		if (districtCodesFlag != obj.districtCodesFlag) {
			return false;
		}
		if (districtCodesFlag) {
			if (!(Arrays.equals(districtCodes, obj.districtCodes))) {
				return false;
			}
		}

		return true;
	}

	@Override
	public int hashCode() {
		BCcHashCodeBuilder builder = new BCcHashCodeBuilder(super.hashCode(), 37);
		if (salutationTypeFlag) {
			builder.append(salutationType);
		}
		if (regionCodesFlag) {
			builder.append(regionCodes);
		}
		if (districtCodesFlag) {
			builder.append(districtCodes);
		}
		return builder.toHashCode();
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("<class type=\"");
		sb.append(this.getClass().getName());
		sb.append("\">\n");
		sb.append(super.toString());
		sb.append("<field name=\"salutationType\" type=\"BCnSalutationType\">\n");

		if (salutationTypeFlag) {
			sb.append(salutationType);
		}
		sb.append("</field>\n");

		sb.append("<field name=\"regionCodes\" type=\"String[]\">\n");
		if (regionCodesFlag) {
			sb.append(Arrays.toString(regionCodes));
		}
		sb.append("</field>\n");

		sb.append("<field name=\"districtCodes\" type=\"String[]\">\n");
		if (districtCodesFlag) {
			sb.append(Arrays.toString(districtCodes));
		}
		sb.append("</field>\n");

		sb.append("</class>\n");
		return sb.toString();
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
