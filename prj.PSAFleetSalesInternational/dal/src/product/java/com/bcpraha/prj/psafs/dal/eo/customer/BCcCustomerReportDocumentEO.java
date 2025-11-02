package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerReportTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerReportDocumentEO}
 * </p>
 * <p>
 * Description: Customer report document EO
 * </p>	
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.6.2021 18:12:58
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerReportDocumentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CUSTOMER_REPORT_DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CUSTOMER_REPORT_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CUSTOMER_REPORT_DOCUMENT_ID_NULLABLE, unique = true)
	private BCcDataId customerReportDocumentId;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CUSTOMER_REPORT_TYPE_NULLABLE)
	@Type(type = BCcCustomerReportTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CUSTOMER_REPORT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CUSTOMER_REPORT_TYPE_NULLABLE)
	private BCnCustomerReportType customerReportType;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.LEASER_CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.LEASER_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.LEASER_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.LEASER_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO leaserCustomer;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.COMMENT_NULLABLE)
	private String comment;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_REPORT_DOCUMENT_ITEM_EO.CUSTOMER_REPORT_DOCUMENT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerReportDocumentItemEO> customerReportDocumentItemCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerReportDocumentEO}
	 */
	public BCcCustomerReportDocumentEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerReportDocumentId();
	}

	/**
	 * @return the customerDocumentId
	 */
	public BCcDataId getCustomerReportDocumentId() {
		return customerReportDocumentId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the document
	 */
	public BCcDocumentEO getDocument() {
		return document;
	}

	/**
	 * @param aDocument the document
	 */
	public void setDocument(BCcDocumentEO aDocument) {
		document = aDocument;
	}

	/**
	 * @return the customerReportType
	 */
	public BCnCustomerReportType getCustomerReportType() {
		return customerReportType;
	}

	/**
	 * @param aCustomerReportType the customerReportType
	 */
	public void setCustomerReportType(BCnCustomerReportType aCustomerReportType) {
		customerReportType = aCustomerReportType;
	}

	/**
	 * @return the leaserCustomer
	 */
	public BCcCustomerEO getLeaserCustomer() {
		return leaserCustomer;
	}

	/**
	 * @param aLeaserCustomer the leaserCustomer
	 */
	public void setLeaserCustomer(BCcCustomerEO aLeaserCustomer) {
		leaserCustomer = aLeaserCustomer;
	}

	/**
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @param aComment the comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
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

	/**
	 * @return the customerReportDocumentItemCollection
	 */
	public Collection<BCcCustomerReportDocumentItemEO> getCustomerReportDocumentItemCollection() {
		return customerReportDocumentItemCollection;
	}
}
