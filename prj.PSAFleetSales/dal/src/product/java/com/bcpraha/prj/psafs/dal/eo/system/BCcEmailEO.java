package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcEmailEO}
 * </p>
 * <p>
 * Description: User role EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.DSY_EMAIL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_EMAIL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_EMAIL_ENTITY.SEQUENCE_NAME)
})
public class BCcEmailEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_EMAIL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_ID_NULLABLE, unique = true)
	private BCcDataId emailId;

	@Nullable(BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_FROM_NULLABLE)
	@Size(max = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_FROM_LENGTH)
	@Column(name = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_FROM_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_FROM_NULLABLE, length = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_FROM_LENGTH)
	private String emailFrom;

	@Nullable(BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_TO_NULLABLE)
	@Size(max = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_TO_LENGTH)
	@Column(name = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_TO_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_TO_NULLABLE, length = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_TO_LENGTH)
	private String emailTo;

	@Nullable(BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_CC_NULLABLE)
	@Size(max = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_CC_LENGTH)
	@Column(name = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_CC_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_CC_NULLABLE, length = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_CC_LENGTH)
	private String emailCc;

	@Nullable(BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_BCC_NULLABLE)
	@Size(max = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_BCC_LENGTH)
	@Column(name = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_BCC_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_BCC_NULLABLE, length = BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_BCC_LENGTH)
	private String emailBcc;

	@Nullable(BCcgMetadata.DSY_EMAIL_ENTITY.SUBJECT_NULLABLE)
	@Size(max = BCcgMetadata.DSY_EMAIL_ENTITY.SUBJECT_LENGTH)
	@Column(name = BCcgMetadata.DSY_EMAIL_ENTITY.SUBJECT_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_ENTITY.SUBJECT_NULLABLE, length = BCcgMetadata.DSY_EMAIL_ENTITY.SUBJECT_LENGTH)
	private String subject;

	@Nullable(BCcgMetadata.DSY_EMAIL_ENTITY.BODY_NULLABLE)
	@Column(name = BCcgMetadata.DSY_EMAIL_ENTITY.BODY_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_ENTITY.BODY_NULLABLE)
	private String body;
	
	/**
	 * Constructs {@link BCcEmailEO}
	 */
	public BCcEmailEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getEmailId();
	}

	/**
	 * @return the emailId
	 */
	public BCcDataId getEmailId() {
		return emailId;
	}

	
	/**
	 * @return the emailFrom
	 */
	public String getEmailFrom() {
		return emailFrom;
	}
	
	/**
	 * @param aEmailFrom the emailFrom to set
	 */
	public void setEmailFrom(String aEmailFrom) {
		emailFrom = aEmailFrom;
	}

	
	/**
	 * @return the emailTo
	 */
	public String getEmailTo() {
		return emailTo;
	}
	
	/**
	 * @param aEmailTo the emailTo to set
	 */
	public void setEmailTo(String aEmailTo) {
		emailTo = aEmailTo;
	}

	
	/**
	 * @return the emailCc
	 */
	public String getEmailCc() {
		return emailCc;
	}
	
	/**
	 * @param aEmailCc the emailCc to set
	 */
	public void setEmailCc(String aEmailCc) {
		emailCc = aEmailCc;
	}

	
	/**
	 * @return the emailBcc
	 */
	public String getEmailBcc() {
		return emailBcc;
	}
	
	/**
	 * @param aEmailBcc the emailBcc to set
	 */
	public void setEmailBcc(String aEmailBcc) {
		emailBcc = aEmailBcc;
	}

	
	/**
	 * @return the subject
	 */
	public String getSubject() {
		return subject;
	}
	
	/**
	 * @param aSubject the subject to set
	 */
	public void setSubject(String aSubject) {
		subject = aSubject;
	}

	
	/**
	 * @return the body
	 */
	public String getBody() {
		return body;
	}
	
	/**
	 * @param aBody the body to set
	 */
	public void setBody(String aBody) {
		body = aBody;
	}


}
