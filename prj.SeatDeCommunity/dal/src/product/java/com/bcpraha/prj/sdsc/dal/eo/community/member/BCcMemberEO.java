package com.bcpraha.prj.sdsc.dal.eo.community.member;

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
import org.hibernate.search.annotations.Analyzer;
import org.hibernate.search.annotations.Field;
import org.hibernate.search.annotations.FieldBridge;
import org.hibernate.search.annotations.Indexed;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.search.BCcCommonDataIdFieldBridge;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.system.BCcEmailNotificationTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcMemberActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCiDepartmentDependentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcMemberEO}
 * </p>
 * <p>
 * Description: Member EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 14. 10. 2016 14:38:07
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.DCM_MEMBER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_MEMBER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_MEMBER_ENTITY.SEQUENCE_NAME)
})
@Indexed
public class BCcMemberEO extends BCcCommonPersistentEO implements BCiDepartmentDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_MEMBER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_MEMBER_ENTITY.MEMBER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_MEMBER_ENTITY.MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_ENTITY.MEMBER_ID_NULLABLE, unique = true)
	@FieldBridge(impl = BCcCommonDataIdFieldBridge.class)
	private BCcDataId memberId;

	@Nullable(BCcgMetadata.DCM_MEMBER_ENTITY.DEPARTMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_MEMBER_ENTITY.DEPARTMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_MEMBER_ENTITY.DEPARTMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_ENTITY.DEPARTMENT_ID_NULLABLE)
	private BCcDepartmentEO department;
	
	@Nullable(BCcgMetadata.DCM_MEMBER_ENTITY.USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_MEMBER_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_MEMBER_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@Nullable(BCcgMetadata.DCM_MEMBER_ENTITY.IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_MEMBER_ENTITY.IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_MEMBER_ENTITY.IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_ENTITY.IMAGE_ID_NULLABLE)
	private BCcImageEO image;

	@Nullable(BCcgMetadata.DCM_MEMBER_ENTITY.MEMBER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCM_MEMBER_ENTITY.MEMBER_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCM_MEMBER_ENTITY.MEMBER_NAME_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_ENTITY.MEMBER_NAME_NULLABLE, length = BCcgMetadata.DCM_MEMBER_ENTITY.MEMBER_NAME_LENGTH)
	@Field
	@Analyzer(definition = BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME)
	private String memberName;

	@Nullable(BCcgMetadata.DCM_MEMBER_ENTITY.SIGNATURE_NULLABLE)
	@Size(max = BCcgMetadata.DCM_MEMBER_ENTITY.SIGNATURE_LENGTH)
	@Column(name = BCcgMetadata.DCM_MEMBER_ENTITY.SIGNATURE_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_ENTITY.SIGNATURE_NULLABLE, length = BCcgMetadata.DCM_MEMBER_ENTITY.SIGNATURE_LENGTH)
	@Field
	@Analyzer(definition = BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME)
	private String signature;

	@Nullable(BCcgMetadata.DCM_MEMBER_ENTITY.HOBBY_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DCM_MEMBER_ENTITY.HOBBY_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DCM_MEMBER_ENTITY.HOBBY_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_ENTITY.HOBBY_DESCRIPTION_NULLABLE, length = BCcgMetadata.DCM_MEMBER_ENTITY.HOBBY_DESCRIPTION_LENGTH)
	@Field
	@Analyzer(definition = BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME)
	private String hobbyDescription;

	@Nullable(BCcgMetadata.DCM_MEMBER_ENTITY.EMAIL_NOTIFICATION_TYPE_NULLABLE)
	@Type(type = BCcEmailNotificationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCM_MEMBER_ENTITY.EMAIL_NOTIFICATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_ENTITY.EMAIL_NOTIFICATION_TYPE_NULLABLE)
	private BCnEmailNotificationType emailNotificationType;

	@OneToMany(mappedBy = BCcgEntityMetadata.MEMBER_CONTACT_EO.MEMBER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcMemberContactEO> memberContactCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.MEMBER_ACTIVITY_EO.MEMBER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcMemberActivityEO> memberActivityCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.MEMBER_IMAGE_EO.MEMBER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcMemberImageEO> memberImageCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.MEMBER_SEARCH_QUERY_EO.MEMBER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcMemberSearchQueryEO> memberSearchQueryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcMemberEO}
	 */
	public BCcMemberEO() {}

	@Override
	protected Object getBusinessKey() {
		return getMemberId();
	}

	/**
	 * @return the memberId
	 */
	public BCcDataId getMemberId() {
		return memberId;
	}

	/**
	 * @return the department
	 */
	@Override
	public BCcDepartmentEO getDepartment() {
		return department;
	}

	/**
	 * @param aDepartment the department
	 */
	public void setDepartment(BCcDepartmentEO aDepartment) {
		department = aDepartment;
	}

	/**
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @return the user identifier
	 */
	public BCcDataId getUserId() {
		if (user != null) {
			return user.getUserId();
		}
		else {
			return null;
		}
	}

	/**
	 * @param aUser the user to set
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
	}

	/**
	 * @return the image
	 */
	public BCcImageEO getImage() {
		return image;
	}

	/**
	 * @param aImage the image to set
	 */
	public void setImage(BCcImageEO aImage) {
		image = aImage;
	}

	/**
	 * @return the memberName
	 */
	public String getMemberName() {
		return memberName;
	}

	/**
	 * @param aMemberName the memberName to set
	 */
	public void setMemberName(String aMemberName) {
		memberName = aMemberName;
	}

	/**
	 * @return the signature
	 */
	public String getSignature() {
		return signature;
	}

	/**
	 * @param aSignature the signature to set
	 */
	public void setSignature(String aSignature) {
		signature = aSignature;
	}

	/**
	 * @return the hobbyDescription
	 */
	public String getHobbyDescription() {
		return hobbyDescription;
	}

	/**
	 * @param aHobbyDescription the hobbyDescription to set
	 */
	public void setHobbyDescription(String aHobbyDescription) {
		hobbyDescription = aHobbyDescription;
	}

	/**
	 * @return the emailNotificationType
	 */
	public BCnEmailNotificationType getEmailNotificationType() {
		return emailNotificationType;
	}

	/**
	 * @param aEmailNotificationType the emailNotificationType to set
	 */
	public void setEmailNotificationType(BCnEmailNotificationType aEmailNotificationType) {
		emailNotificationType = aEmailNotificationType;
	}

	/**
	 * @return the memberContactCollection
	 */
	public Collection<BCcMemberContactEO> getMemberContactCollection() {
		return memberContactCollection;
	}

	/**
	 * @return the memberActivityCollection
	 */
	public Collection<BCcMemberActivityEO> getMemberActivityCollection() {
		return memberActivityCollection;
	}

	/**
	 * @return the memberImageCollection
	 */
	public Collection<BCcMemberImageEO> getMemberImageCollection() {
		return memberImageCollection;
	}

	/**
	 * @return the memberSearchQueryCollection
	 */
	public Collection<BCcMemberSearchQueryEO> getMemberSearchQueryCollection() {
		return memberSearchQueryCollection;
	}
	
	

}
