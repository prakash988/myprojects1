package com.bcpraha.prj.sdsc.dal.eo.prize;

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
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineNotificationType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcPrizeRefusalDeadlineNotificationTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcEmailEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPrizeNotificationEO}
 * </p>
 * <p>
 * Description: Prize Notification EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 24.05.2019 15:05
 */
@Entity
@Table(name = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.SEQUENCE_NAME)
})
public class BCcPrizeNotificationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.PRIZE_NOTIFICATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.PRIZE_NOTIFICATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.PRIZE_NOTIFICATION_ID_NULLABLE, unique = true)
	private BCcDataId prizeNotificationId;

	@Nullable(BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.PRIZE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.PRIZE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.PRIZE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.PRIZE_ID_NULLABLE)
	private BCcPrizeEO prize;

	@Nullable(BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.EMAIL_NOTIFICATION_TYPE_NULLABLE)
	@Type(type = BCcPrizeRefusalDeadlineNotificationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.EMAIL_NOTIFICATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.EMAIL_NOTIFICATION_TYPE_NULLABLE)
	private BCnPrizeRefusalDeadlineNotificationType prizeRefusalDeadlineNotificationType;

	@Nullable(BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.EMAIL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.EMAIL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.EMAIL_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.EMAIL_ID_NULLABLE)
	private BCcEmailEO email;

	@Nullable(BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.SENT_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.SENT_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.SENT_BY_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.SENT_BY_NULLABLE)
	private BCcUserEO sentBy;

	@Nullable(BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.SENT_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.SENT_AT_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_NOTIFICATION_ENTITY.SENT_AT_NULLABLE)
	private Date sentAt;

	/**
	 * Constructs {@link BCcPrizeNotificationEO}
	 */
	public BCcPrizeNotificationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPrizeNotificationId();
	}

	/**
	 * @return the prizeNotificationId
	 */
	public BCcDataId getPrizeNotificationId() {
		return prizeNotificationId;
	}

	/**
	 * @param aPrizeNotificationId the prizeNotificationId
	 */
	public void setPrizeNotificationId(BCcDataId aPrizeNotificationId) {
		prizeNotificationId = aPrizeNotificationId;
	}

	/**
	 * @return the prize
	 */
	public BCcPrizeEO getPrize() {
		return prize;
	}

	/**
	 * @param aPrize the prize
	 */
	public void setPrize(BCcPrizeEO aPrize) {
		prize = aPrize;
	}

	/**
	 * @return the prizeRefusalDeadlineNotificationType
	 */
	public BCnPrizeRefusalDeadlineNotificationType getPrizeRefusalDeadlineNotificationType() {
		return prizeRefusalDeadlineNotificationType;
	}

	/**
	 * @param aPrizeRefusalDeadlineNotificationType the prizeRefusalDeadlineNotificationType
	 */
	public void setPrizeRefusalDeadlineNotificationType(BCnPrizeRefusalDeadlineNotificationType aPrizeRefusalDeadlineNotificationType) {
		prizeRefusalDeadlineNotificationType = aPrizeRefusalDeadlineNotificationType;
	}

	/**
	 * @return the email
	 */
	public BCcEmailEO getEmail() {
		return email;
	}

	/**
	 * @param aEmail the email
	 */
	public void setEmail(BCcEmailEO aEmail) {
		email = aEmail;
	}

	/**
	 * @return the sentBy
	 */
	public BCcUserEO getSentBy() {
		return sentBy;
	}

	/**
	 * @param aSentBy the sentBy
	 */
	public void setSentBy(BCcUserEO aSentBy) {
		sentBy = aSentBy;
	}

	/**
	 * @return the sentAt
	 */
	public Date getSentAt() {
		return sentAt;
	}

	/**
	 * @param aSentAt the sentAt
	 */
	public void setSentAt(Date aSentAt) {
		sentAt = aSentAt;
	}
}
