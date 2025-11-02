package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiDataDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerDocumentEO}
 * </p>
 * <p>
 * Description: Customer document EO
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
@Table(name = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerDocumentEO extends BCcCommonPersistentEO implements BCiDataDocumentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.CUSTOMER_DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.CUSTOMER_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.CUSTOMER_DOCUMENT_ID_NULLABLE, unique = true)
	private BCcDataId customerDocumentId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.KEYWORD_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.KEYWORD_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.KEYWORD_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.KEYWORD_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.KEYWORD_LENGTH)
	private String keyword;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.DESCRIPTION_NULLABLE)
	private String description;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.IS_INTERNAL_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.IS_INTERNAL_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.IS_INTERNAL_NULLABLE)
	private boolean isInternal;
	
	@Nullable(BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;
	
	/**
	 * Constructs {@link BCcCustomerDocumentEO}
	 */
	public BCcCustomerDocumentEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerDocumentId();
	}

	@Override
	public BCcDataId getDataDocumentId() {
		return getCustomerDocumentId();
	}

	/**
	 * @return the customerDocumentId
	 */
	public BCcDataId getCustomerDocumentId() {
		return customerDocumentId;
	}

	
	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}
	
	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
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
	
	/**
	 * @return the isInternal
	 */
	public boolean isInternal() {
		return isInternal;
	}

	/**
	 * @param aIsInternal the isInternal to set
	 */
	public void setInternal(boolean aIsInternal) {
		isInternal = aIsInternal;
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
