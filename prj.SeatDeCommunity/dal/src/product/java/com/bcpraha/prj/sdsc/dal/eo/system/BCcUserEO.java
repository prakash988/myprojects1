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
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.bl.common.system.BCnSalutationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.system.BCcSalutationTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.system.BCcUserStateEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserEO}
 * </p>
 * <p>
 * Description: User EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 705 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DSY_USER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_USER_ENTITY.SEQUENCE_NAME)
})
public class BCcUserEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_USER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.USER_ID_NULLABLE, unique = true)
	private BCcDataId userId;

	@Column(name = BCcgMetadata.DSY_USER_ENTITY.PORTAL_USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.PORTAL_USER_ID_NULLABLE)
	private Integer portalUserId;

	@Column(name = BCcgMetadata.DSY_USER_ENTITY.LOGIN_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.LOGIN_NAME_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.LOGIN_NAME_LENGTH)
	private String loginName;

	@Column(name = BCcgMetadata.DSY_USER_ENTITY.FIRST_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.FIRST_NAME_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.FIRST_NAME_LENGTH)
	private String firstName;

	@Column(name = BCcgMetadata.DSY_USER_ENTITY.LAST_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.LAST_NAME_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.LAST_NAME_LENGTH)
	private String lastName;

	@Column(name = BCcgMetadata.DSY_USER_ENTITY.DEALER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.DEALER_NUMBER_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.DEALER_NUMBER_LENGTH)
	private String dealerNumber;

	@Type(type = BCcSalutationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.SALUTATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.SALUTATION_TYPE_NULLABLE)
	private BCnSalutationType salutationType;

	@Type(type = BCcUserStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.STATE_NULLABLE)
	private BCnUserState state;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.STATE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.STATE_CHANGED_AT_NULLABLE)
	private Date stateChangedAt;

	@Column(name = BCcgMetadata.DSY_USER_ENTITY.SC_EMAIL_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.SC_EMAIL_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.SC_EMAIL_LENGTH)
	private String salesCompetitionEmail;

	@Column(name = BCcgMetadata.DSY_USER_ENTITY.DA_EMAIL_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.DA_EMAIL_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.DA_EMAIL_LENGTH)
	private String dealerAwardEmail;

	@OneToMany(mappedBy = BCcgEntityMetadata.USER_ROLE_EO.USER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcUserRoleEO> userRoleCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.USER_DISTRICT_EO.USER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcUserDistrictEO> userDistrictCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.USER_REGION_EO.USER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcUserRegionEO> userRegionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcUserEO}
	 */
	public BCcUserEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUserId();
	}

	/**
	 * @return the userId
	 */
	public BCcDataId getUserId() {
		return userId;
	}

	/**
	 * @return the portalUserId
	 */
	public Integer getPortalUserId() {
		return portalUserId;
	}

	/**
	 * @param aPortalUserId the portalUserId to set
	 */
	public void setPortalUserId(Integer aPortalUserId) {
		portalUserId = aPortalUserId;
	}

	/**
	 * @return the loginName
	 */
	public String getLoginName() {
		return loginName;
	}

	/**
	 * @param aLoginName the loginName to set
	 */
	public void setLoginName(String aLoginName) {
		loginName = aLoginName;
	}

	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param aFirstName the firstName to set
	 */
	public void setFirstName(String aFirstName) {
		firstName = aFirstName;
	}

	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param aLastName the lastName to set
	 */
	public void setLastName(String aLastName) {
		lastName = aLastName;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @param aDealerNumber the dealerNumber to set
	 */
	public void setDealerNumber(String aDealerNumber) {
		dealerNumber = aDealerNumber;
	}

	/**
	 * @return the salutationType
	 */
	public BCnSalutationType getSalutationType() {
		return salutationType;
	}

	/**
	 * @param aSalutationType the salutationType to set
	 */
	public void setSalutationType(BCnSalutationType aSalutationType) {
		salutationType = aSalutationType;
	}

	/**
	 * @return the user state
	 */
	public BCnUserState getState() {
		return state;
	}

	/**
	 * @param aState the user state
	 */
	public void setState(BCnUserState aState) {
		state = aState;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return BCsObjectUtils.objectsEqual(BCnUserState.ACTIVE, state);
	}

	/**
	 * @return the stateChangedAt
	 */
	public Date getStateChangedAt() {
		return stateChangedAt;
	}

	/**
	 * @param aStateChangedAt the stateChangedAt
	 */
	public void setStateChangedAt(Date aStateChangedAt) {
		stateChangedAt = aStateChangedAt;
	}

	/**
	 * @return the salesCompetitionEmail
	 */
	public String getSalesCompetitionEmail() {
		return salesCompetitionEmail;
	}

	/**
	 * @param aSalesCompetitionEmail the salesCompetitionEmail to set
	 */
	public void setSalesCompetitionEmail(String aSalesCompetitionEmail) {
		salesCompetitionEmail = aSalesCompetitionEmail;
	}

	/**
	 * @return the dealerAwardEmail
	 */
	public String getDealerAwardEmail() {
		return dealerAwardEmail;
	}

	/**
	 * @param aDealerAwardEmail the dealerAwardEmail to set
	 */
	public void setDealerAwardEmail(String aDealerAwardEmail) {
		dealerAwardEmail = aDealerAwardEmail;
	}

	/**
	 * @return the userRoleCollection
	 */
	public Collection<BCcUserRoleEO> getUserRoleCollection() {
		return userRoleCollection;
	}

	/**
	 * @return the userDistrictCollection
	 */
	public Collection<BCcUserDistrictEO> getUserDistrictCollection() {
		return userDistrictCollection;
	}

	/**
	 * @return the userRegionCollection
	 */
	public Collection<BCcUserRegionEO> getUserRegionCollection() {
		return userRegionCollection;
	}
}
