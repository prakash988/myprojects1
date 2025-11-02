package com.bcpraha.prj.hdsm.dal.eo.common;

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

import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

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

// The following properties that are commented out are used only in the case when you generate DB according to the EOs.
// We do not do it that way at this project. That's why they are commented out.
//
//	public static final String SEQUENCE_STRATEGY = "com.bcpraha.common.hibernate.id.BCcExtendedTableGenerator";
//
//	public static final String SEQUENCE_TABLE_NAME_PARAM = TableGenerator.TABLE_PARAM;
//	public static final String SEQUENCE_TABLE_NAME = "dsy_table_sequence";
//	public static final String SEQUENCE_COLUMN_NAME_PARAM = TableGenerator.SEGMENT_COLUMN_PARAM;
//	public static final String SEQUENCE_COLUMN_NAME = "sequence_name";
//	public static final String SEQUENCE_COLUMN_VALUE_PARAM = TableGenerator.VALUE_COLUMN_PARAM;
//	public static final String SEQUENCE_COLUMN_VALUE_NAME = "sequence_value";
//	public static final String SEQUENCE_NAME_PARAM = TableGenerator.SEGMENT_VALUE_PARAM;
//	public static final String SEQUENCE_INITIAL_VALUE_PARAM = TableGenerator.INITIAL_PARAM;
//	public static final String SEQUENCE_INITIAL_VALUE = "1000000";

	@Generated(GenerationTime.INSERT)
	@Column(name = "CREATE_DATE", insertable = false, updatable = false)
	private Date createDate;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "CREATE_USER", referencedColumnName = BCcgDbMetadata.BENUTZER_ENTITY.ID_BENUTZER__NAME)
	@NotFound(action = NotFoundAction.IGNORE)
	private BCcBenutzerEO createUser;

	@Generated(GenerationTime.ALWAYS)
	@Column(name = "CHANGE_DATE", insertable = false, updatable = false)
	private Date changeDate;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "CHANGE_USER", referencedColumnName = BCcgDbMetadata.BENUTZER_ENTITY.ID_BENUTZER__NAME)
	@NotFound(action = NotFoundAction.IGNORE)
	private BCcBenutzerEO changeUser;

	@Version
	@Generated(GenerationTime.ALWAYS)
	@Column(name = "ROW_VERSION", insertable = false, updatable = false)
	private byte[] rowVersion;

	@Transient
	private boolean forceDirty;

	/**
	 * Constructs {@link BCcCommonPersistentEO}
	 */
	public BCcCommonPersistentEO() {}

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
	public Long getCreateUserId() {
		if (createUser == null) {
			return null;
		}
		else {
			return createUser.getIdBenutzer();
		}
	}

	/**
	 * @return the createUser
	 */
	public BCcBenutzerEO getCreateUser() {
		return createUser;
	}

	/**
	 * @param aCreateUser the createUser to set
	 */
	public void setCreateUser(BCcBenutzerEO aCreateUser) {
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
	public Long getChangeUserId() {
		if (changeUser == null) {
			return null;
		}
		else {
			return changeUser.getIdBenutzer();
		}
	}

	/**
	 * @return the createUser
	 */
	public BCcBenutzerEO getChangeUser() {
		return changeUser;
	}

	/**
	 * @param aChangeUser the changeUser to set
	 */
	public void setChangeUser(BCcBenutzerEO aChangeUser) {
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
		changeDate = new Date(aChangedTimestamp);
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

	/**
	 * @return the rowVersion
	 */
	public byte[] getRowVersion() {
		return rowVersion;
	}

	/**
	 * @param aRowVersion the rowVersion
	 */
	public void setRowVersion(byte[] aRowVersion) {
		rowVersion = aRowVersion;
	}
}
