package com.bcpraha.prj.sdsc.dal.eo.system;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.system.BCcUserStateEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserStateHistoryEO}
 * </p>
 * <p>
 * Description: The user state history
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/22/2018 3:13 PM
 */
@Entity
@Table(name = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcUserStateHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.USER_STATE_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.USER_STATE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.USER_STATE_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId userStateHistoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@Column(name = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.STATE_NULLABLE, length = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.STATE_LENGTH)
	@Type(type = BCcUserStateEnumUserType.PATH)
	private BCnUserState state;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_STATE_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * Constructs {@link BCcUserStateHistoryEO}
	 */
	public BCcUserStateHistoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUserStateHistoryId();
	}

	/**
	 * @return the userStateHistoryId
	 */
	public BCcDataId getUserStateHistoryId() {
		return userStateHistoryId;
	}

	/**
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @param aUser the user to set
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
	}

	/**
	 * @return the state
	 */
	public BCnUserState getState() {
		return state;
	}

	/**
	 * @param aState the state to set
	 */
	public void setState(BCnUserState aState) {
		state = aState;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy to set
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt to set
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}
}
