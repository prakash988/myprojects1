package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcEmailNotificationConfigurationEO}
 * </p>
 * <p>
 * Description: Email notification configuration EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 07.06.2023 9:28
 */
@Entity
@Table(name = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.SEQUENCE_NAME)
})
public class BCcEmailNotificationConfigurationEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.EMAIL_NOTIFICATION_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.EMAIL_NOTIFICATION_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.EMAIL_NOTIFICATION_CONFIGURATION_ID_NULLABLE, unique = true)
	private BCcDataId emailNotificationConfigurationId;

	@Nullable(BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@Nullable(BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.EMAIL_LENGTH)
	private String email;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.COMMENT_NULLABLE)
	private String comment;

	@OneToMany(mappedBy = BCcgEntityMetadata.EMAIL_NOTIFICATION_EVENT_TYPE_EO.EMAIL_NOTIFICATION_CONFIGURATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcEmailNotificationEventTypeEO> emailNotificationEventTypeCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcEmailNotificationConfigurationEO}
	 */
	public BCcEmailNotificationConfigurationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getEmailNotificationConfigurationId();
	}

	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @return the emailNotificationConfigurationId
	 */
	public BCcDataId getEmailNotificationConfigurationId() {
		return emailNotificationConfigurationId;
	}

	/**
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @param aUser the user
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param aEmail the email
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @param aComment the comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}

	/**
	 * @return the emailNotificationEventTypeCollection
	 */
	public Collection<BCcEmailNotificationEventTypeEO> getEmailNotificationEventTypeCollection() {
		return emailNotificationEventTypeCollection;
	}
}
