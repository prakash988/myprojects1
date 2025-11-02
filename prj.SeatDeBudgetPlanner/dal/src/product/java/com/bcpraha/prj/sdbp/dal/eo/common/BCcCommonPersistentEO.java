package com.bcpraha.prj.sdbp.dal.eo.common;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;
import javax.persistence.Version;

import org.hibernate.annotations.Generated;
import org.hibernate.annotations.GenerationTime;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserVersionType;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCommonPersistentEO}
 * </p>
 * <p>
 * Description: Common persistent EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 1.2.2013 19:26:03
 * @version $Rev: 139 $
 */
@MappedSuperclass
public abstract class BCcCommonPersistentEO extends BCcCommonEO {

	public static final String SEQUENCE_STRATEGY = "com.bcpraha.common.hibernate.id.BCcExtendedSequenceGenerator";
	public static final String SEQUENCE_NAME = "sequence_name";

	@Generated(GenerationTime.INSERT)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = "CREATE_DATE")
	private Date createDate;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "CREATE_USER_ID", referencedColumnName = BCcgMetadata.DSY_USER_ENTITY.USER_ID_FIELD_NAME)
	@NotFound(action = NotFoundAction.IGNORE)
	private BCcUserEO createUser;

	@Version
	@Type(type = BCcDateTimeUserVersionType.PATH)
	@Generated(GenerationTime.ALWAYS)
	@Column(name = "CHANGE_DATE")
	private Date changeDate;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "CHANGE_USER_ID", referencedColumnName = BCcgMetadata.DSY_USER_ENTITY.USER_ID_FIELD_NAME)
	@NotFound(action = NotFoundAction.IGNORE)
	private BCcUserEO changeUser;

	@Transient
	private boolean forceDirty;

	/**
	 * Constructs {@link BCcCommonPersistentEO}
	 */
	public BCcCommonPersistentEO() {
	}

	/**
	 * @return the entity identifier
	 */
	public BCcDataId getDataId() {

		Object key = getBusinessKey();
		if (key instanceof BCcDataId) {
			return (BCcDataId) key;
		}

		return null;
	}

	/**
	 * @return the createDate
	 */
	public Date getCreateDate() {
		return createDate;
	}

	/**
	 * @return the createUserId
	 */
	@Transient
	public BCcDataId getCreateUserId() {
		if (createUser == null) {
			return null;
		}
		else {
			return createUser.getUserId();
		}
	}

	/**
	 * @return the createUser
	 */
	public BCcUserEO getCreateUser() {
		return createUser;
	}

	/**
	 * @param aCreateUser the createUser to set
	 */
	void setCreateUser(BCcUserEO aCreateUser) {
		createUser = aCreateUser;
	}

	/**
	 * @return the changeDate
	 */
	public Date getChangeDate() {
		return changeDate;
	}

	/**
	 * @return the changeUserLogin
	 */
	@Transient
	public BCcDataId getChangeUserId() {
		if (changeUser == null) {
			return null;
		}
		else {
			return changeUser.getUserId();
		}
	}

	/**
	 * @return the createUser
	 */
	public BCcUserEO getChangeUser() {
		return changeUser;
	}

	/**
	 * @param aChangeUser the changeUser to set
	 */
	void setChangeUser(BCcUserEO aChangeUser) {
		changeUser = aChangeUser;
	}

	/**
	 * @return change timestamp
	 */
	public Long getChangeTimestamp() {
		if (changeDate == null) {
			return null;
		}
		else {
			return changeDate.getTime();
		}
	}

	/**
	 * @param aChangedTimestamp change timestamp to set
	 */
	public void setChangeTimestamp(Long aChangedTimestamp) {
		changeDate = aChangedTimestamp == null ? null : new Date(aChangedTimestamp);
	}

	/**
	 * @return the forceDirty
	 */
	public boolean isForceDirty() {
		return forceDirty;
	}

	/**
	 * @param aForceDirty the forceDirty to set
	 */
	public void setForceDirty(boolean aForceDirty) {
		forceDirty = aForceDirty;
	}

}
