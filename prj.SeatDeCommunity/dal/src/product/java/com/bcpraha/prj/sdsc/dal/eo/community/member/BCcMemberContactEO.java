package com.bcpraha.prj.sdsc.dal.eo.community.member;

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
import com.bcpraha.prj.sdsc.bl.common.community.BCnMemberContactState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.community.BCcMemberContactStateEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcMemberContactEO}
 * </p>
 * <p>
 * Description: Member contact EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29. 11. 2016 15:03:07
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.SEQUENCE_NAME)
})
public class BCcMemberContactEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.MEMBER_CONTACT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.MEMBER_CONTACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.MEMBER_CONTACT_ID_NULLABLE, unique = true)
	private BCcDataId memberContactId;

	@Nullable(BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.MEMBER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.MEMBER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.MEMBER_ID_NULLABLE)
	private BCcMemberEO member;

	@Nullable(BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_ID_NULLABLE)
	private BCcMemberEO contact;

	@Nullable(BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_STATE_NULLABLE)
	@Type(type = BCcMemberContactStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_STATE_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_STATE_NULLABLE)
	private BCnMemberContactState contactState;

	@Nullable(BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_STATE_CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_STATE_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_STATE_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_STATE_CHANGED_BY_NULLABLE)
	private BCcMemberEO contactChangedBy;

	@Nullable(BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_STATE_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_STATE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_CONTACT_ENTITY.CONTACT_STATE_CHANGED_AT_NULLABLE)
	private Date contactChangedAt;

	/**
	 * Constructs {@link BCcMemberContactEO}
	 */
	public BCcMemberContactEO() {}

	@Override
	protected Object getBusinessKey() {
		return getMemberContactId();
	}

	/**
	 * @return the memberContactId
	 */
	public BCcDataId getMemberContactId() {
		return memberContactId;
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
	 * @return the contact
	 */
	public BCcMemberEO getContact() {
		return contact;
	}

	/**
	 * @param aContact the contact to set
	 */
	public void setContact(BCcMemberEO aContact) {
		contact = aContact;
	}

	/**
	 * @return the contactState
	 */
	public BCnMemberContactState getContactState() {
		return contactState;
	}

	/**
	 * @param aContactState the contactState to set
	 */
	public void setContactState(BCnMemberContactState aContactState) {
		contactState = aContactState;
	}

	/**
	 * @return the contactChangedBy
	 */
	public BCcMemberEO getContactChangedBy() {
		return contactChangedBy;
	}

	/**
	 * @param aContactChangedBy the contactChangedBy to set
	 */
	public void setContactChangedBy(BCcMemberEO aContactChangedBy) {
		contactChangedBy = aContactChangedBy;
	}

	/**
	 * @return the contactChangedAt
	 */
	public Date getContactChangedAt() {
		return contactChangedAt;
	}

	/**
	 * @param aContactChangedAt the contactChangedAt to set
	 */
	public void setContactChangedAt(Date aContactChangedAt) {
		contactChangedAt = aContactChangedAt;
	}

}
