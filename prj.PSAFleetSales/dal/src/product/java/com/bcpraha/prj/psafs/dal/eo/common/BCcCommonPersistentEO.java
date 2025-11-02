package com.bcpraha.prj.psafs.dal.eo.common;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;
import javax.persistence.Version;

import org.hibernate.annotations.Generated;
import org.hibernate.annotations.GenerationTime;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;
import org.hibernate.id.enhanced.TableGenerator;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserVersionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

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
 * @version $Rev: 139 $
 * @date 1.2.2013 19:26:03
 */
@MappedSuperclass
public abstract class BCcCommonPersistentEO extends BCcCommonEO {

	public static final String SEQUENCE_STRATEGY = "com.bcpraha.common.hibernate.id.BCcExtendedTableGenerator";

	public static final String SEQUENCE_TABLE_NAME_PARAM = TableGenerator.TABLE_PARAM;
	public static final String SEQUENCE_TABLE_NAME = "dsy_table_sequence";
	public static final String SEQUENCE_COLUMN_NAME_PARAM = TableGenerator.SEGMENT_COLUMN_PARAM;
	public static final String SEQUENCE_COLUMN_NAME = "sequence_name";
	public static final String SEQUENCE_COLUMN_VALUE_PARAM = TableGenerator.VALUE_COLUMN_PARAM;
	public static final String SEQUENCE_COLUMN_VALUE_NAME = "sequence_value";
	public static final String SEQUENCE_NAME_PARAM = TableGenerator.SEGMENT_VALUE_PARAM;
	public static final String SEQUENCE_INITIAL_VALUE_PARAM = TableGenerator.INITIAL_PARAM;
	public static final String SEQUENCE_INITIAL_VALUE = "1000000";

	@Generated(GenerationTime.INSERT)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = "CREATE_DATE", insertable = false, updatable = false)
	private Date createDate;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = "CREATE_USER_ID")
	private BCcDataId createUserId;

	@Version
	@Type(type = BCcDateTimeUserVersionType.PATH)
	@Generated(GenerationTime.ALWAYS)
	@Column(name = "CHANGE_DATE", insertable = false, updatable = false)
	private Date changeDate;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = "CHANGE_USER_ID")
	private BCcDataId changeUserId;

	@Transient
	private boolean forceDirty;

	/**
	 * Constructs {@link BCcCommonPersistentEO}
	 */
	public BCcCommonPersistentEO() {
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
	public BCcDataId getCreateUserId() {
		return createUserId;
	}

	/**
	 * @param aCreateUserId the createUserId to set
	 */
	void setCreateUserId(BCcDataId aCreateUserId) {
		createUserId = aCreateUserId;
	}

	/**
	 * @return the changeDate
	 */
	public Date getChangeDate() {
		return changeDate;
	}

	/**
	 * @return the createUserId
	 */
	public BCcDataId getChangeUserId() {
		return changeUserId;
	}

	/**
	 * @param aChangeUserId the changeUserId to set
	 */
	void setChangeUserId(BCcDataId aChangeUserId) {
		changeUserId = aChangeUserId;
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

}
