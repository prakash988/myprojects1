package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcEmailNotificationEventTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcEmailNotificationEventTypeEO}
 * </p>
 * <p>
 * Description: Email notification event type EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 07.06.2023 9:29
 */
@Entity
@Table(name = BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcEmailNotificationEventTypeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.EMAIL_NOTIFICATION_EVENT_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.EMAIL_NOTIFICATION_EVENT_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.EMAIL_NOTIFICATION_EVENT_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId emailNotificationEventTypeId;

	@Nullable(BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.EMAIL_NOTIFICATION_CONFIGURATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.EMAIL_NOTIFICATION_CONFIGURATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.EMAIL_NOTIFICATION_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.EMAIL_NOTIFICATION_CONFIGURATION_ID_NULLABLE)
	private BCcEmailNotificationConfigurationEO emailNotificationConfiguration;

	@Nullable(BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.EVENT_TYPE_NULLABLE)
	@Type(type = BCcEmailNotificationEventTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.EVENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY.EVENT_TYPE_NULLABLE)
	private BCnEmailNotificationEventType eventType;

	/**
	 * Constructs {@link BCcEmailNotificationEventTypeEO}
	 */
	public BCcEmailNotificationEventTypeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getEmailNotificationEventTypeId();
	}

	/**
	 * @return the emailNotificationEventTypeId
	 */
	public BCcDataId getEmailNotificationEventTypeId() {
		return emailNotificationEventTypeId;
	}

	/**
	 * @return the emailNotificationConfiguration
	 */
	public BCcEmailNotificationConfigurationEO getEmailNotificationConfiguration() {
		return emailNotificationConfiguration;
	}

	/**
	 * @param aEmailNotificationConfiguration the emailNotificationConfiguration
	 */
	public void setEmailNotificationConfiguration(BCcEmailNotificationConfigurationEO aEmailNotificationConfiguration) {
		emailNotificationConfiguration = aEmailNotificationConfiguration;
	}

	/**
	 * @return the eventType
	 */
	public BCnEmailNotificationEventType getEventType() {
		return eventType;
	}

	/**
	 * @param aEventType the eventType
	 */
	public void setEventType(BCnEmailNotificationEventType aEventType) {
		eventType = aEventType;
	}
}
