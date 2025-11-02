package com.bcpraha.prj.psafs.dal.eo.dealer;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDealerPersonForGridEO}
 * </p>
 * <p>
 * Description: Dealer person for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.V_DEALER_PERSON_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcDealerPersonForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_DEALER_PERSON_FOR_GRID_ENTITY.DEALER_PERSON_ID_FIELD_NAME, unique = true)
	private BCcDataId dealerPersonId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_DEALER_PERSON_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDealerEO dealer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_DEALER_PERSON_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId dealerId;

	@Column(name = BCcgMetadata.V_DEALER_PERSON_FOR_GRID_ENTITY.SSO_USER_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String ssoUserIdent;

	@Column(name = BCcgMetadata.V_DEALER_PERSON_FOR_GRID_ENTITY.JOB_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String jobName;

	@Column(name = BCcgMetadata.V_DEALER_PERSON_FOR_GRID_ENTITY.SALUTATION_FIELD_NAME, insertable = false, updatable = false)
	private String salutation;

	@Column(name = BCcgMetadata.V_DEALER_PERSON_FOR_GRID_ENTITY.FIRST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String firstName;

	@Column(name = BCcgMetadata.V_DEALER_PERSON_FOR_GRID_ENTITY.LAST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String lastName;

	@Column(name = BCcgMetadata.V_DEALER_PERSON_FOR_GRID_ENTITY.EMAIL_FIELD_NAME, insertable = false, updatable = false)
	private String email;

	@Column(name = BCcgMetadata.V_DEALER_PERSON_FOR_GRID_ENTITY.PHONE_FIELD_NAME, insertable = false, updatable = false)
	private String phone;

	@Column(name = BCcgMetadata.V_DEALER_PERSON_FOR_GRID_ENTITY.MOBILE_FIELD_NAME, insertable = false, updatable = false)
	private String mobile;

	@Column(name = BCcgMetadata.V_DEALER_PERSON_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isActive;

	/**
	 * Constructs {@link BCcDealerPersonForGridEO}
	 */
	public BCcDealerPersonForGridEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getDealerPersonId();
	}

	/**
	 * @return the dealerPersonId
	 */
	public BCcDataId getDealerPersonId() {
		return dealerPersonId;
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @return the dealerId
	 */
	public BCcDataId getDealerId() {
		return dealerId;
	}

	/**
	 * @return the ssoUserIdent
	 */
	public String getSsoUserIdent() {
		return ssoUserIdent;
	}

	/**
	 * @return the jobName
	 */
	public String getJobName() {
		return jobName;
	}

	/**
	 * @return the salutation
	 */
	public String getSalutation() {
		return salutation;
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
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @return the phone
	 */
	public String getPhone() {
		return phone;
	}

	/**
	 * @return the mobile
	 */
	public String getMobile() {
		return mobile;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return isActive;
	}

}
