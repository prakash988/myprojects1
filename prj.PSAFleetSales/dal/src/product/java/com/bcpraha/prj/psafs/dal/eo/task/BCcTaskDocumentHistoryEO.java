package com.bcpraha.prj.psafs.dal.eo.task;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcTaskDocumentHistoryEO}</p>
 * <p>Description: Task document history EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:05:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.DTA_TASK_DOCUMENT_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DTA_TASK_DOCUMENT_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DTA_TASK_DOCUMENT_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcTaskDocumentHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DTA_TASK_DOCUMENT_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DTA_TASK_DOCUMENT_HISTORY_ENTITY.TASK_DOCUMENT_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DTA_TASK_DOCUMENT_HISTORY_ENTITY.TASK_DOCUMENT_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_DOCUMENT_HISTORY_ENTITY.TASK_DOCUMENT_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId taskDocumentHistoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DTA_TASK_DOCUMENT_HISTORY_ENTITY.TASK_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DTA_TASK_DOCUMENT_HISTORY_ENTITY.TASK_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_DOCUMENT_HISTORY_ENTITY.TASK_HISTORY_ID_NULLABLE)
	private BCcTaskHistoryEO taskHistory;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DTA_TASK_DOCUMENT_HISTORY_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DTA_TASK_DOCUMENT_HISTORY_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_DOCUMENT_HISTORY_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;
	
	
	/**
	 * Constructs {@link BCcTaskDocumentHistoryEO}
	 */
	public BCcTaskDocumentHistoryEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getTaskDocumentHistoryId();
	}

	
	/**
	 * @return the taskDocumentHistoryId
	 */
	public BCcDataId getTaskDocumentHistoryId() {
		return taskDocumentHistoryId;
	}
	
	
	/**
	 * @return the taskHistory
	 */
	public BCcTaskHistoryEO getTaskHistory() {
		return taskHistory;
	}
	
	/**
	 * @param aTaskHistory the taskHistory to set
	 */
	public void setTaskHistory(BCcTaskHistoryEO aTaskHistory) {
		taskHistory = aTaskHistory;
	}

	
	/**
	 * @return the document
	 */
	public BCcDocumentEO getDocument() {
		return document;
	}
	
	/**
	 * @param aDocument the document to set
	 */
	public void setDocument(BCcDocumentEO aDocument) {
		document = aDocument;
	}

	
}
