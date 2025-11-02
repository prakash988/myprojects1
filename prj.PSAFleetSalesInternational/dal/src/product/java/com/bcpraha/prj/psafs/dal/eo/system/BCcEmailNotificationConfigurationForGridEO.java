package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcEmailNotificationConfigurationForGridEO}
 * </p>
 * <p>
 * Description: Email notification configuration for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 6/9/2023 10:06 AM
 */
@Entity
@Table(name = BCcgMetadata.V_EMAIL_NOTIFICATION_CONFIGURATION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcEmailNotificationConfigurationForGridEO extends BCcCommonEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.EMAIL_NOTIFICATION_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EMAIL_NOTIFICATION_CONFIGURATION_FOR_GRID_ENTITY.EMAIL_NOTIFICATION_CONFIGURATION_ID_FIELD_NAME, unique = true)
	private BCcDataId emailNotificationConfigurationId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EMAIL_NOTIFICATION_CONFIGURATION_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME)
	private BCcDataId marketId;

	@Column(name = BCcgMetadata.V_EMAIL_NOTIFICATION_CONFIGURATION_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME)
	private String marketName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EMAIL_NOTIFICATION_CONFIGURATION_FOR_GRID_ENTITY.USER_ID_FIELD_NAME)
	private BCcDataId userId;

	@Column(name = BCcgMetadata.V_EMAIL_NOTIFICATION_CONFIGURATION_FOR_GRID_ENTITY.USER_NAME_FIELD_NAME)
	private String userName;

	@Column(name = BCcgMetadata.V_EMAIL_NOTIFICATION_CONFIGURATION_FOR_GRID_ENTITY.EMAIL_FIELD_NAME)
	private String email;

	@Column(name = BCcgMetadata.V_EMAIL_NOTIFICATION_CONFIGURATION_FOR_GRID_ENTITY.IS_CUSTOMER_PAYMENT_TERM_CANCELLATION_FIELD_NAME)
	private boolean isCustomerPaymentTermExpiration;

	@Column(name = BCcgMetadata.V_EMAIL_NOTIFICATION_CONFIGURATION_FOR_GRID_ENTITY.IS_CUSTOMER_PAYMENT_TERM_INVALID_VAT_FIELD_NAME)
	private boolean isCustomerPaymentTermInvalidVat;

	@Column(name = BCcgMetadata.V_EMAIL_NOTIFICATION_CONFIGURATION_FOR_GRID_ENTITY.IS_CUSTOMER_PAYMENT_TERM_APPROVAL_CREATION_FIELD_NAME)
	private boolean isCustomerPaymentTermApprovalCreation;

	@Column(name = BCcgMetadata.V_EMAIL_NOTIFICATION_CONFIGURATION_FOR_GRID_ENTITY.IS_CUSTOMER_PAYMENT_TERM_APPROVAL_EXPIRATION_FIELD_NAME)
	private boolean isCustomerPaymentTermApprovalCancellation;

	@Override
	protected Object getBusinessKey() {
		return emailNotificationConfigurationId;
	}

	/**
	 * @return the emailNotificationConfigurationId
	 */
	public BCcDataId getEmailNotificationConfigurationId() {
		return emailNotificationConfigurationId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the userId
	 */
	public BCcDataId getUserId() {
		return userId;
	}

	/**
	 * @return the userName
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @return the customerPaymentTermExpiration
	 */
	public boolean isCustomerPaymentTermExpiration() {
		return isCustomerPaymentTermExpiration;
	}

	/**
	 * @return the customerPaymentTermInvalidVat
	 */
	public boolean isCustomerPaymentTermInvalidVat() {
		return isCustomerPaymentTermInvalidVat;
	}

	/**
	 * @return the customerPaymentTermApprovalCreation
	 */
	public boolean isCustomerPaymentTermApprovalCreation() {
		return isCustomerPaymentTermApprovalCreation;
	}

	/**
	 * @return the customerPaymentTermApprovalCancellation
	 */
	public boolean isCustomerPaymentTermApprovalCancellation() {
		return isCustomerPaymentTermApprovalCancellation;
	}
}
