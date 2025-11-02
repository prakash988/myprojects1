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
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserSystemMessageEO}
 * </p>
 * <p>
 * Description: User system message
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/22/2018 3:26 PM
 */
@Entity
@Table(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME)
})
public class BCcUserSystemMessageEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_SYSTEM_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_SYSTEM_MESSAGE_ID_NULLABLE, unique = true)
	private BCcDataId userSystemMessageId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE)
	private BCcSystemMessageEO systemMessage;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.CONFIRM_DATE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.CONFIRM_DATE_NULLABLE)
	private Date confirmDate;

	/**
	 * Constructs {@link BCcUserSystemMessageEO}
	 */
	public BCcUserSystemMessageEO() {
		super();
	}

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
	 * @return the confirmDate
	 */
	public Date getConfirmDate() {
		return confirmDate;
	}

	/**
	 * @param aConfirmDate the confirmDate to set
	 */
	public void setConfirmDate(Date aConfirmDate) {
		confirmDate = aConfirmDate;
	}
}
