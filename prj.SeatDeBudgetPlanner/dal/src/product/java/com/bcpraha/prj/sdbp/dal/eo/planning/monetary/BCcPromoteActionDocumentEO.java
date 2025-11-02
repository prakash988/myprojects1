package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCiDataDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionDocumentEO}
 * </p>
 * <p>
 * Description: Promote action document
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/1/2019 2:47 PM
 */
@Entity
@Table(name = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionDocumentEO extends BCcCommonPersistentEO implements BCiDataDocumentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.PROMOTE_ACTION_DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.PROMOTE_ACTION_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.PROMOTE_ACTION_DOCUMENT_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionDocumentId;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.PROMOTE_ACTION_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	private BCcPromoteActionVersionEO promoteActionVersion;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.DESCRIPTION_NULLABLE, length = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.DESCRIPTION_LENGTH)
	private String description;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	/**
	 * Constructs {@link BCcPromoteActionDocumentEO}
	 */
	public BCcPromoteActionDocumentEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionDocumentId();
	}

	/**
	 * Gets promoteActionDocumentId
	 *
	 * @return promoteActionDocumentId
	 */
	public BCcDataId getPromoteActionDocumentId() {
		return promoteActionDocumentId;
	}

	@Override
	public BCcDataId getDataDocumentId() {
		return getPromoteActionDocumentId();
	}

	/**
	 * @return the promoteActionVersion
	 */
	public BCcPromoteActionVersionEO getPromoteActionVersion() {
		return promoteActionVersion;
	}

	/**
	 * @param aPromoteActionVersion the promoteActionVersion
	 */
	public void setPromoteActionVersion(BCcPromoteActionVersionEO aPromoteActionVersion) {
		promoteActionVersion = aPromoteActionVersion;
	}

	/**
	 * Gets document
	 *
	 * @return document
	 */
	public BCcDocumentEO getDocument() {
		return document;
	}

	/**
	 * Sets document
	 *
	 * @param aDocument document
	 */
	public void setDocument(BCcDocumentEO aDocument) {
		document = aDocument;
	}

	/**
	 * Gets description
	 *
	 * @return description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Sets description
	 *
	 * @param aDescription description
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}
}
