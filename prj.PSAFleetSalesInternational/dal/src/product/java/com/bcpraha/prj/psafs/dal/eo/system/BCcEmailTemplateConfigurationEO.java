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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcEmailTemplateTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcEmailTemplateConfigurationEO}
 * </p>
 * <p>
 * Description: financial approval email configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.09.2022 12:33
 */
@Entity
@Table(name = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.SEQUENCE_NAME)
})
public class BCcEmailTemplateConfigurationEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_CONFIGURATION_ID_NULLABLE, unique = true)
	private BCcDataId emailTemplateConfigurationId;

	@Nullable(BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_TYPE_NULLABLE)
	@Type(type = BCcEmailTemplateTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_TYPE_NULLABLE)
	private BCnEmailTemplateType emailTemplateType;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.LANGUAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.LANGUAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.LANGUAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.LANGUAGE_ID_NULLABLE)
	private BCcLanguageEO language;

	@Nullable(BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.SUBJECT_NULLABLE)
	@Size(max = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.SUBJECT_LENGTH)
	@Column(name = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.SUBJECT_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.SUBJECT_NULLABLE, length = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.SUBJECT_LENGTH)
	private String subject;

	@Nullable(BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.BODY_NULLABLE)
	@Column(name = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.BODY_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.BODY_NULLABLE)
	private String body;

	@Nullable(BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.BODY_PLAIN_TEXT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.BODY_PLAIN_TEXT_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.BODY_PLAIN_TEXT_NULLABLE)
	private String bodyPlainText;

	@Nullable(BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * Constructs {@link BCcEmailTemplateConfigurationEO}
	 */
	public BCcEmailTemplateConfigurationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getEmailTemplateConfigurationId();
	}

	/**
	 * @return financial approval email configuration id
	 */
	public BCcDataId getEmailTemplateConfigurationId() {
		return emailTemplateConfigurationId;
	}

	/**
	 * @return financial approval email type
	 */
	public BCnEmailTemplateType getEmailTemplateType() {
		return emailTemplateType;
	}

	/**
	 * @param aEmailTemplateType financial approval email type
	 */
	public void setEmailTemplateType(BCnEmailTemplateType aEmailTemplateType) {
		emailTemplateType = aEmailTemplateType;
	}

	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * @return language
	 */
	public BCcLanguageEO getLanguage() {
		return language;
	}

	/**
	 * @param aLanguage language
	 */
	public void setLanguage(BCcLanguageEO aLanguage) {
		language = aLanguage;
	}

	/**
	 * @return subject
	 */
	public String getSubject() {
		return subject;
	}

	/**
	 * @param aSubject subject
	 */
	public void setSubject(String aSubject) {
		subject = aSubject;
	}

	/**
	 * @return body
	 */
	public String getBody() {
		return body;
	}

	/**
	 * @param aBody body
	 */
	public void setBody(String aBody) {
		body = aBody;
	}

	/**
	 * @return the bodyPlainText
	 */
	public String getBodyPlainText() {
		return bodyPlainText;
	}

	/**
	 * @param aBodyPlainText the bodyPlainText
	 */
	public void setBodyPlainText(String aBodyPlainText) {
		bodyPlainText = aBodyPlainText;
	}

	/**
	 * @return created by
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}
}
