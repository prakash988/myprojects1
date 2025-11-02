package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionDocumentForGridEO}
 * </p>
 * <p>
 * Description: promote action document for grid
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/2/2019 10:14 AM
 */
@Entity
@Table(name = BCcgMetadata.V_PA_DOCUMENT_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcPromoteActionDocumentForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.PROMOTE_ACTION_DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PA_DOCUMENT_FOR_GRID_ENTITY.PROMOTE_ACTION_DOCUMENT_ID_FIELD_NAME, unique = true)
	private BCcDataId promoteActionDocumentId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PA_DOCUMENT_FOR_GRID_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME)
	private BCcDataId promoteActionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_DOCUMENT_ENTITY.DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PA_DOCUMENT_FOR_GRID_ENTITY.DOCUMENT_ID_FIELD_NAME)
	private BCcDataId documentId;

	@Column(name = BCcgMetadata.V_PA_DOCUMENT_FOR_GRID_ENTITY.VERSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private Integer versionNumber;

	@Column(name = BCcgMetadata.V_PA_DOCUMENT_FOR_GRID_ENTITY.DOCUMENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String documentName;

	@Column(name = BCcgMetadata.V_PA_DOCUMENT_FOR_GRID_ENTITY.DESCRIPTION_FIELD_NAME, insertable = false, updatable = false)
	private String description;

	@Column(name = BCcgMetadata.V_PA_DOCUMENT_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PA_DOCUMENT_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	/**
	 * Constructs {@link BCcPromoteActionDocumentForGridEO}
	 */
	public BCcPromoteActionDocumentForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionDocumentId();
	}

	/**
	 * @return the promoteActionDocumentId
	 */
	public BCcDataId getPromoteActionDocumentId() {
		return promoteActionDocumentId;
	}

	/**
	 * @return the promoteActionId
	 */
	public BCcDataId getPromoteActionId() {
		return promoteActionId;
	}

	/**
	 * @return the documentId
	 */
	public BCcDataId getDocumentId() {
		return documentId;
	}

	/**
	 * @return version number
	 */
	public Integer getVersionNumber() {
		return versionNumber;
	}

	/**
	 * @return the documentName
	 */
	public String getDocumentName() {
		return documentName;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}
}
