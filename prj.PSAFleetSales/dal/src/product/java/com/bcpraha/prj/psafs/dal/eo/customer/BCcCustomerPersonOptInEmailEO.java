package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcEmailSupportTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPersonOptInEmailEO}
 * </p>
 * <p>
 * Description: Customer person Opt-In email EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 26.3.2014 17:29:58
 * @version $Rev: 158 $
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerPersonOptInEmailEO extends BCcCommonPersistentEO implements BCiOptInEmailEO<BCcCustomerPersonEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.CUSTOMER_PERSON_OPT_IN_EMAIL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.CUSTOMER_PERSON_OPT_IN_EMAIL_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.CUSTOMER_PERSON_OPT_IN_EMAIL_ID_NULLABLE, unique = true)
	private BCcDataId customerPersonOptInEmailId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.CUSTOMER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	private BCcCustomerPersonEO customerPerson;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.EMAIL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.EMAIL_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.EMAIL_ID_NULLABLE)
	private BCcEmailEO sentEmail;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.SENT_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.SENT_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.SENT_BY_NULLABLE)
	private BCcUserEO sentBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.SENT_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.SENT_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.SENT_AT_NULLABLE)
	private Date sentAt;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.EMAIL_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.EMAIL_LENGTH)
	private String email;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.EMAIL_SUPPORT_TYPE_NULLABLE)
	@Type(type = BCcEmailSupportTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.EMAIL_SUPPORT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.EMAIL_SUPPORT_TYPE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.EMAIL_SUPPORT_TYPE_LENGTH)
	private BCnEmailSupportType emailSupportType;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.RESPONSE_RECEIVED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.RESPONSE_RECEIVED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.RESPONSE_RECEIVED_AT_NULLABLE)
	private Date responseReceivedAt;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.CANCELED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.CANCELED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY.CANCELED_AT_NULLABLE)
	private Date canceledAt;

	/**
	 * Constructs {@link BCcCustomerPersonOptInEmailEO}
	 */
	public BCcCustomerPersonOptInEmailEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerPersonOptInEmailId();
	}

	/**
	 * @return the customerPersonOptInEmailId
	 */
	public BCcDataId getCustomerPersonOptInEmailId() {
		return customerPersonOptInEmailId;
	}

	@Override
	public BCcDataId getOptInEmailId() {
		return customerPersonOptInEmailId;
	}

	/**
	 * @return the customerPerson
	 */
	public BCcCustomerPersonEO getCustomerPerson() {
		return customerPerson;
	}

	/**
	 * @param aCustomerPerson the customerPerson to set
	 */
	public void setCustomerPerson(BCcCustomerPersonEO aCustomerPerson) {
		customerPerson = aCustomerPerson;
	}

	@Override
	public BCcCustomerPersonEO getReferencedData() {
		return customerPerson;
	}

	@Override
	public void setReferencedData(BCcCustomerPersonEO aReferencedData) {
		customerPerson = aReferencedData;
	}

	@Override
	public BCcEmailEO getSentEmail() {
		return sentEmail;
	}

	/**
	 * @param aSentEmail the sentEmail to set
	 */
	@Override
	public void setSentEmail(BCcEmailEO aSentEmail) {
		sentEmail = aSentEmail;
	}

	@Override
	public BCcUserEO getSentBy() {
		return sentBy;
	}

	/**
	 * @param aSentBy the sentBy to set
	 */
	@Override
	public void setSentBy(BCcUserEO aSentBy) {
		sentBy = aSentBy;
	}

	@Override
	public Date getSentAt() {
		return sentAt;
	}

	/**
	 * @param aSentAt the sentAt to set
	 */
	@Override
	public void setSentAt(Date aSentAt) {
		sentAt = aSentAt;
	}

	@Override
	public String getEmail() {
		return email;
	}

	/**
	 * @param aEmail the email to set
	 */
	@Override
	public void setEmail(String aEmail) {
		email = aEmail;
	}

	@Override
	public BCnEmailSupportType getEmailSupportType() {
		return emailSupportType;
	}

	/**
	 * @param aEmailSupportType the emailSupportType to set
	 */
	@Override
	public void setEmailSupportType(BCnEmailSupportType aEmailSupportType) {
		emailSupportType = aEmailSupportType;
	}

	@Override
	public Date getResponseReceivedAt() {
		return responseReceivedAt;
	}

	/**
	 * @param aResponseReceivedAt the responseReceivedAt to set
	 */
	@Override
	public void setResponseReceivedAt(Date aResponseReceivedAt) {
		responseReceivedAt = aResponseReceivedAt;
	}

	@Override
	public Date getCanceledAt() {
		return canceledAt;
	}

	/**
	 * @param aCanceledAt the canceledAt to set
	 */
	@Override
	public void setCanceledAt(Date aCanceledAt) {
		canceledAt = aCanceledAt;
	}

}
