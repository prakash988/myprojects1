package com.bcpraha.prj.hdsm.dal.eo.system;

import java.util.Date;

import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;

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
 * @version $Rev: 59 $
 * @date 3.2.2013 19:12:58
 */

//@Entity
//@Table(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.ENTITY_NAME)
//@GenericGenerator(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
//		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
//		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
//		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
//		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
//		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME)
//})
public class BCcUserSystemMessageEO extends BCcCommonPersistentEO {

	//	@Id
//	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME)
//	@Type(type = BCcCommonDataIdBenutzerType.PATH, parameters = @Parameter(name = BCcCommonDataIdBenutzerType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY))
//	@Column(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_SYSTEM_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_SYSTEM_MESSAGE_ID_NULLABLE, unique = true)
	private Long userSystemMessageId;

	//	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_ID_NULLABLE)
//	@JoinColumn(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.USER_ID_NULLABLE)
	private BCcBenutzerEO user;

	//	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE)
//	@JoinColumn(name = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE)
	private BCcSystemMessageEO systemMessage;

	//	@Type(type = BCcDateTimeUserType.PATH)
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
	public Long getUserSystemMessageId() {
		return userSystemMessageId;
	}

	/**
	 * @return the user
	 */
	public BCcBenutzerEO getUser() {
		return user;
	}

	/**
	 * @param aUser the user to set
	 */
	public void setUser(BCcBenutzerEO aUser) {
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
