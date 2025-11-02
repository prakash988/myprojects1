package com.bcpraha.prj.psafs.dal.eo.news;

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
 * <p>Title: {@link BCcNewsDocumentEO}</p>
 * <p>Description: News document EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:05:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.DSY_NEWS_DOCUMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_NEWS_DOCUMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_NEWS_DOCUMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcNewsDocumentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_NEWS_DOCUMENT_ENTITY.SEQUENCE_NAME)
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_NEWS_DOCUMENT_ENTITY.NEWS_DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_NEWS_DOCUMENT_ENTITY.NEWS_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_NEWS_DOCUMENT_ENTITY.NEWS_DOCUMENT_ID_NULLABLE, unique = true)
	private BCcDataId newsDocumentId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_NEWS_DOCUMENT_ENTITY.NEWS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_NEWS_DOCUMENT_ENTITY.NEWS_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_NEWS_DOCUMENT_ENTITY.NEWS_ID_NULLABLE)
	private BCcNewsEO news;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_NEWS_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_NEWS_DOCUMENT_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_NEWS_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;
	
	
	/**
	 * Constructs {@link BCcNewsDocumentEO}
	 */
	public BCcNewsDocumentEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getNewsDocumentId();
	}

	
	/**
	 * @return the newsDocumentId
	 */
	public BCcDataId getNewsDocumentId() {
		return newsDocumentId;
	}
	
	
	/**
	 * @return the news
	 */
	public BCcNewsEO getNews() {
		return news;
	}
	
	/**
	 * @param aNews the news to set
	 */
	public void setNews(BCcNewsEO aNews) {
		news = aNews;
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
