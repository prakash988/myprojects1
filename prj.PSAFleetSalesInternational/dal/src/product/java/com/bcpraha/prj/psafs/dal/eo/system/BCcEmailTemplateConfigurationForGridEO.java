package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcEmailTemplateTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcEmailTemplateConfigurationForGridEO}
 * </p>
 * <p>
 * Description: financial approval email configuration for grid
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.09.2022 12:34
 */
@Entity
@Table(name = BCcgMetadata.V_EMAIL_TEMPLATE_CONFIGURATION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcEmailTemplateConfigurationForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EMAIL_TEMPLATE_CONFIGURATION_FOR_GRID_ENTITY.EMAIL_TEMPLATE_CONFIGURATION_ID_FIELD_NAME, unique = true)
	private BCcDataId emailTemplateConfigurationId;

	@Type(type = BCcEmailTemplateTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_EMAIL_TEMPLATE_CONFIGURATION_FOR_GRID_ENTITY.EMAIL_TEMPLATE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnEmailTemplateType emailTemplateType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EMAIL_TEMPLATE_CONFIGURATION_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Column(name = BCcgMetadata.V_EMAIL_TEMPLATE_CONFIGURATION_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EMAIL_TEMPLATE_CONFIGURATION_FOR_GRID_ENTITY.LANGUAGE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId languageId;

	@Column(name = BCcgMetadata.V_EMAIL_TEMPLATE_CONFIGURATION_FOR_GRID_ENTITY.LANGUAGE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String languageName;

	@Column(name = BCcgMetadata.V_EMAIL_TEMPLATE_CONFIGURATION_FOR_GRID_ENTITY.SUBJECT_FIELD_NAME, insertable = false, updatable = false)
	private String subject;

	@Column(name = BCcgMetadata.V_EMAIL_TEMPLATE_CONFIGURATION_FOR_GRID_ENTITY.BODY_FIELD_NAME, insertable = false, updatable = false)
	private String body;

	@Column(name = BCcgMetadata.V_EMAIL_TEMPLATE_CONFIGURATION_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EMAIL_TEMPLATE_CONFIGURATION_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_EMAIL_TEMPLATE_CONFIGURATION_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EMAIL_TEMPLATE_CONFIGURATION_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcEmailTemplateConfigurationForGridEO}
	 */
	public BCcEmailTemplateConfigurationForGridEO() {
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
	 * @return market id
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return market name
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return language id
	 */
	public BCcDataId getLanguageId() {
		return languageId;
	}

	/**
	 * @return language name
	 */
	public String getLanguageName() {
		return languageName;
	}

	/**
	 * @return subject
	 */
	public String getSubject() {
		return subject;
	}

	/**
	 * @return body
	 */
	public String getBody() {
		return body;
	}

	/**
	 * @return created by user name
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return changed by user name
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
