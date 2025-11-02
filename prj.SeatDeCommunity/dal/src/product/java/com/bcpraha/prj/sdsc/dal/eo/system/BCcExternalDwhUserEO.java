package com.bcpraha.prj.sdsc.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.prj.sdsc.bl.common.system.BCnSalutationType;
import com.bcpraha.prj.sdsc.dal.common.system.BCcSalutationTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalDwhUserEO}
 * </p>
 * <p>
 * Description: External DWH user EO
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
@Table(name = BCcgMetadata.V_ESR_DWH_USER_ENTITY.ENTITY_NAME)
public class BCcExternalDwhUserEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ENTITY.PORTAL_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private Integer portalUserIdent;

	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ENTITY.USER_SESSION_ID_FIELD_NAME, insertable = false, updatable = false)
	private Integer userSessionId;

	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ENTITY.LOGIN_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String loginName;

	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ENTITY.FIRST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String firstName;

	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ENTITY.LAST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String lastName;

	@Type(type = BCcSalutationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ENTITY.SALUTATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnSalutationType salutationType;

	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ENTITY.SALESMAN_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String salesmanNumber;

	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ENTITY.REGION_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String regionCodes;

	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ENTITY.DISTRICT_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String districtCodes;

	@Column(name = BCcgMetadata.V_ESR_DWH_USER_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	/**
	 * Constructs {@link BCcExternalDwhUserEO}
	 */
	public BCcExternalDwhUserEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPortalUserIdent();
	}

	/**
	 * @return the portalUserId
	 */
	public Integer getPortalUserIdent() {
		return portalUserIdent;
	}

	/**
	 * @return the userSessionId
	 */
	public Integer getUserSessionId() {
		return userSessionId;
	}

	/**
	 * @return the loginName
	 */
	public String getLoginName() {
		return loginName;
	}

	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @return the salutationType
	 */
	public BCnSalutationType getSalutationType() {
		return salutationType;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @return the salesmanNumber
	 */
	public String getSalesmanNumber() {
		return salesmanNumber;
	}

	/**
	 * @return the regionCodes
	 */
	public String getRegionCodes() {
		return regionCodes;
	}

	/**
	 * @return the districtCodes
	 */
	public String getDistrictCodes() {
		return districtCodes;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

}
