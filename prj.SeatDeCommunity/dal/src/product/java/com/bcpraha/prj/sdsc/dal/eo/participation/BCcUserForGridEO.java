package com.bcpraha.prj.sdsc.dal.eo.participation;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.system.BCcUserStateEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserForGridEO}
 * </p>
 * <p>
 * Description: User for Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/12/2019 10:44 AM
 */
@Entity
@Table(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcUserForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId userId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.DEPARTMENT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId departmentId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_MEMBER_ENTITY.MEMBER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.MEMBER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId memberId;

	@Type(type = BCcUserStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.USER_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnUserState userState;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.DISPLAY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String displayName;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.SALESMAN_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String salesmanNumber;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.DISTRICT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String districtName;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.REGION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String regionName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.REGISTATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date registrationDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.LAST_LOGIN_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date lastLoginDate;

	/**
	 * Constructs {@link BCcUserForGridEO}
	 */
	public BCcUserForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUserId();
	}

	/**
	 * @return the user ID
	 */
	public BCcDataId getUserId() {
		return userId;
	}

	/**
	 * @return the departmentId
	 */
	public BCcDataId getDepartmentId() {
		return departmentId;
	}

	/**
	 * @return the member ID
	 */
	public BCcDataId getMemberId() {
		return memberId;
	}

	/**
	 * @return the user state
	 */
	public BCnUserState getUserState() {
		return userState;
	}

	/**
	 * @return the display name
	 */
	public String getDisplayName() {
		return displayName;
	}

	/**
	 * @return the salesman number
	 */
	public String getSalesmanNumber() {
		return salesmanNumber;
	}

	/**
	 * @return the dealer number
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @return the district name
	 */
	public String getDistrictName() {
		return districtName;
	}

	/**
	 * @return the region name
	 */
	public String getRegionName() {
		return regionName;
	}

	/**
	 * @return the registration name
	 */
	public Date getRegistrationDate() {
		return registrationDate;
	}

	/**
	 * @return the last login date
	 */
	public Date getLastLoginDate() {
		return lastLoginDate;
	}
}
