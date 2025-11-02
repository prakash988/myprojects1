package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserSystemMessageEO}
 * </p>
 * <p>
 * Description: User system message EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.2.2013 19:12:58
 * @version $Rev: 59 $
 */

@Entity
@Table(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME)
})
public class BCcUserSystemMessageEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_SYSTEM_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_SYSTEM_MESSAGE_ID_NULLABLE, unique = true)
	private BCcDataId userSystemMessageId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE)
	private BCcSystemMessageEO systemMessage;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.CONFIRMED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.CONFIRMED_AT_NULLABLE)
	private Date confirmedAt;

	/**
	 * Constructs {@link BCcUserSystemMessageEO}
	 */
	public BCcUserSystemMessageEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getUserSystemMessageId();
	}

	/**
	 * @return the userSystemMessageId
	 */
	public BCcDataId getUserSystemMessageId() {
		return userSystemMessageId;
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
	 * @return the systemMessage
	 */
	public BCcSystemMessageEO getSystemMessage() {
		return systemMessage;
	}

	/**
	 * @param aSystemMessage the systemMessage to set
	 */
	public void setSystemMessage(BCcSystemMessageEO aSystemMessage) {
		systemMessage = aSystemMessage;
	}

	/**
	 * @return the confirmedAt
	 */
	public Date getConfirmedAt() {
		return confirmedAt;
	}

	/**
	 * @param aConfirmedAt the confirmedAt to set
	 */
	public void setConfirmedAt(Date aConfirmedAt) {
		confirmedAt = aConfirmedAt;
	}

}
