package com.bcpraha.prj.psafs.dal.eo.contact;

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
import com.bcpraha.prj.psafs.dal.eo.common.BCiDataDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcContactDocumentEO}</p>
 * <p>Description: Contact document EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:56:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcContactDocumentEO extends BCcCommonPersistentEO implements BCiDataDocumentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.SEQUENCE_NAME)
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.CONTACT_DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.CONTACT_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.CONTACT_DOCUMENT_ID_NULLABLE, unique = true)
	private BCcDataId contactDocumentId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.CONTACT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.CONTACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.CONTACT_ID_NULLABLE)
	private BCcContactEO contact;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;
	
	@Column(name = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.KEYWORD_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.KEYWORD_NULLABLE, length = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.KEYWORD_LENGTH)
	private String keyword;
	
	@Column(name = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.DESCRIPTION_NULLABLE)
	private String description;

	@Column(name = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_DOCUMENT_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;
	
	/**
	 * Constructs {@link BCcContactDocumentEO}
	 */
	public BCcContactDocumentEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getContactDocumentId();
	}
	
	@Override
	public BCcDataId getDataDocumentId() {
		return getContactDocumentId();
	}

	/**
	 * @return the contactDocumentId
	 */
	public BCcDataId getContactDocumentId() {
		return contactDocumentId;
	}

	
	/**
	 * @return the contact
	 */
	public BCcContactEO getContact() {
		return contact;
	}
	
	/**
	 * @param aContact the contact to set
	 */
	public void setContact(BCcContactEO aContact) {
		contact = aContact;
	}
	

	@Override
	public BCcDocumentEO getDocument() {
		return document;
	}
	
	/**
	 * @param aDocument the document to set
	 */
	public void setDocument(BCcDocumentEO aDocument) {
		document = aDocument;
	}

	
	@Override
	public String getKeyword() {
		return keyword;
	}
	
	/**
	 * @param aKeyword the keyword to set
	 */
	public void setKeyword(String aKeyword) {
		keyword = aKeyword;
	}

	
	@Override
	public String getDescription() {
		return description;
	}
	
	/**
	 * @param aDescription the description to set
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

	
	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}
	
	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}
	
}
