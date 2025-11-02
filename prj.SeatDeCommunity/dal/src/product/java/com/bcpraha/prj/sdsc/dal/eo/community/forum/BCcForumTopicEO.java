package com.bcpraha.prj.sdsc.dal.eo.community.forum;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcForumTopicEO}
 * </p>
 * <p>
 * Description: Forum theme EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 14. 10. 2016 15:29:07
 */
@Entity
@Table(name = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.SEQUENCE_NAME)
})
public class BCcForumTopicEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_ID_NULLABLE, unique = true)
	private BCcDataId forumTopicId;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_CATEGORY_ID_NULLABLE)
	private BCcForumCategoryEO forumCategory;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_NAME_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_NAME_NULLABLE, length = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_NAME_LENGTH)
	private String forumTopicName;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.VISIBLE_NULLABLE)
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.VISIBLE_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.VISIBLE_NULLABLE)
	private boolean visible;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.VISIBLE_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.VISIBLE_SINCE_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.VISIBLE_SINCE_NULLABLE)
	private Date visibleSince;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.IS_RESPONSE_ALLOWED_NULLABLE)
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.IS_RESPONSE_ALLOWED_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.IS_RESPONSE_ALLOWED_NULLABLE)
	private boolean isResponseAllowed;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.IS_PINNED_NULLABLE)
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.IS_PINNED_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.IS_PINNED_NULLABLE)
	private boolean isPinned;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.PIN_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.PIN_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.PIN_CHANGED_AT_NULLABLE)
	private Date pinChangedAt;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.LAST_ARTICLE_CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.LAST_ARTICLE_CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.LAST_ARTICLE_CREATED_AT_NULLABLE)
	private Date lastArticleCreatedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.FORUM_TOPIC_ARTICLE_EO.FORUM_TOPIC, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcForumTopicArticleEO> forumTopicArticleCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.FORUM_TOPIC_SETTING_EO.FORUM_TOPIC, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcForumTopicSettingEO> forumTopicSettingCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.FORUM_TOPIC_VISIT_EO.FORUM_TOPIC, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcForumTopicVisitEO> forumTopicVisitCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcForumTopicEO}
	 */
	public BCcForumTopicEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getForumTopicId();
	}

	/**
	 * @return the forumTopicId
	 */
	public BCcDataId getForumTopicId() {
		return forumTopicId;
	}

	/**
	 * @return the forumCategory
	 */
	public BCcForumCategoryEO getForumCategory() {
		return forumCategory;
	}

	/**
	 * @param aForumCategory the forumCategory to set
	 */
	public void setForumCategory(BCcForumCategoryEO aForumCategory) {
		forumCategory = aForumCategory;
	}

	/**
	 * @return the forumTopicName
	 */
	public String getForumTopicName() {
		return forumTopicName;
	}

	/**
	 * @param aForumTopicName the forumTopicName to set
	 */
	public void setForumTopicName(String aForumTopicName) {
		forumTopicName = aForumTopicName;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active to set
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the visible
	 */
	public boolean isVisible() {
		return visible;
	}

	/**
	 * @param aVisible the visible to set
	 */
	public void setVisible(boolean aVisible) {
		visible = aVisible;
	}

	/**
	 * @return the visibleSince
	 */
	public Date getVisibleSince() {
		return visibleSince;
	}

	/**
	 * @param aVisibleSince the visibleSince to set
	 */
	public void setVisibleSince(Date aVisibleSince) {
		visibleSince = aVisibleSince;
	}

	/**
	 * @return the isResponseAllowed
	 */
	public boolean isResponseAllowed() {
		return isResponseAllowed;
	}

	/**
	 * @param aIsResponseAllowed the isResponseAllowed to set
	 */
	public void setResponseAllowed(boolean aIsResponseAllowed) {
		isResponseAllowed = aIsResponseAllowed;
	}

	/**
	 * @return the isPinned
	 */
	public boolean isPinned() {
		return isPinned;
	}

	/**
	 * @param aIsPinned the isPinned to set
	 */
	public void setPinned(boolean aIsPinned) {
		isPinned = aIsPinned;
	}

	/**
	 * @return the pinChangedAt
	 */
	public Date getPinChangedAt() {
		return pinChangedAt;
	}

	/**
	 * @param aPinChangedAt the pinChangedAt to set
	 */
	public void setPinChangedAt(Date aPinChangedAt) {
		pinChangedAt = aPinChangedAt;
	}

	/**
	 * @return the lastArticleCreatedAt
	 */
	public Date getLastArticleCreatedAt() {
		return lastArticleCreatedAt;
	}

	/**
	 * @param aLastArticleCreatedAt the lastArticleCreatedAt
	 */
	public void setLastArticleCreatedAt(Date aLastArticleCreatedAt) {
		lastArticleCreatedAt = aLastArticleCreatedAt;
	}

	/**
	 * @return the forumTopicArticleCollection
	 */
	public Collection<BCcForumTopicArticleEO> getForumTopicArticleCollection() {
		return forumTopicArticleCollection;
	}

	/**
	 * @return the forumTopicSettingCollection
	 */
	public Collection<BCcForumTopicSettingEO> getForumTopicSettingCollection() {
		return forumTopicSettingCollection;
	}

	/**
	 * @return the forumTopicVisitCollection
	 */
	public Collection<BCcForumTopicVisitEO> getForumTopicVisitCollection() {
		return forumTopicVisitCollection;
	}

}
