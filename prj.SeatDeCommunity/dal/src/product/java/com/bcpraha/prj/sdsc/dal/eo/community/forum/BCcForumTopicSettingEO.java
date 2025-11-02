package com.bcpraha.prj.sdsc.dal.eo.community.forum;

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
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcForumTopicSettingEO}
 * </p>
 * <p>
 * Description: Forum topic setting EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17. 10. 2016 9:19:07
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.SEQUENCE_NAME)
})
public class BCcForumTopicSettingEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.FORUM_TOPIC_SETTING_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.FORUM_TOPIC_SETTING_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.FORUM_TOPIC_SETTING_ID_NULLABLE, unique = true)
	private BCcDataId forumTopicSettingId;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.FORUM_TOPIC_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	private BCcForumTopicEO forumTopic;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.MEMBER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.MEMBER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.MEMBER_ID_NULLABLE)
	private BCcMemberEO member;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.IS_FAVOURITE_NULLABLE)
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.IS_FAVOURITE_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.IS_FAVOURITE_NULLABLE)
	private boolean isFavourite;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.IS_NOTIFIED_NULLABLE)
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.IS_NOTIFIED_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_SETTING_ENTITY.IS_NOTIFIED_NULLABLE)
	private boolean isNotified;

	/**
	 * Constructs {@link BCcForumTopicSettingEO}
	 */
	public BCcForumTopicSettingEO() {}

	@Override
	protected Object getBusinessKey() {
		return getForumTopicSettingId();
	}

	/**
	 * @return the forumTopicSettingId
	 */
	public BCcDataId getForumTopicSettingId() {
		return forumTopicSettingId;
	}

	/**
	 * @return the forumTopic
	 */
	public BCcForumTopicEO getForumTopic() {
		return forumTopic;
	}

	/**
	 * @param aForumTopic the forumTopic to set
	 */
	public void setForumTopic(BCcForumTopicEO aForumTopic) {
		forumTopic = aForumTopic;
	}

	/**
	 * @return the member
	 */
	public BCcMemberEO getMember() {
		return member;
	}

	/**
	 * @param aMember the member to set
	 */
	public void setMember(BCcMemberEO aMember) {
		member = aMember;
	}

	/**
	 * @return the isFavourite
	 */
	public boolean isFavourite() {
		return isFavourite;
	}

	/**
	 * @param aIsFavourite the isFavourite to set
	 */
	public void setFavourite(boolean aIsFavourite) {
		isFavourite = aIsFavourite;
	}

	/**
	 * @return the isNotified
	 */
	public boolean isNotified() {
		return isNotified;
	}

	/**
	 * @param aIsNotified the isNotified to set
	 */
	public void setNotified(boolean aIsNotified) {
		isNotified = aIsNotified;
	}

}
