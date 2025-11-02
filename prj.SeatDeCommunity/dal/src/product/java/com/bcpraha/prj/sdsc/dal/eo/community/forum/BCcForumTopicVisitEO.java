package com.bcpraha.prj.sdsc.dal.eo.community.forum;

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
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcForumTopicVisitEO}
 * </p>
 * <p>
 * Description: Forum topic visit EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 1. 1. 2017 18:19:07
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.SEQUENCE_NAME)
})
public class BCcForumTopicVisitEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.FORUM_TOPIC_VISIT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.FORUM_TOPIC_VISIT_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.FORUM_TOPIC_VISIT_ID_NULLABLE, unique = true)
	private BCcDataId forumTopicVisitId;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.FORUM_TOPIC_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	private BCcForumTopicEO forumTopic;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.MEMBER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.MEMBER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.MEMBER_ID_NULLABLE)
	private BCcMemberEO member;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.VISITED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.VISITED_AT_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_VISIT_ENTITY.VISITED_AT_NULLABLE)
	private Date visitedAt;

	/**
	 * Constructs {@link BCcForumTopicVisitEO}
	 */
	public BCcForumTopicVisitEO() {}

	@Override
	protected Object getBusinessKey() {
		return getForumTopicVisitId();
	}

	/**
	 * @return the forumTopicVisitId
	 */
	public BCcDataId getForumTopicVisitId() {
		return forumTopicVisitId;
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
	 * @return the visitedAt
	 */
	public Date getVisitedAt() {
		return visitedAt;
	}

	/**
	 * @param aVisitedAt the visitedAt to set
	 */
	public void setVisitedAt(Date aVisitedAt) {
		visitedAt = aVisitedAt;
	}

}
