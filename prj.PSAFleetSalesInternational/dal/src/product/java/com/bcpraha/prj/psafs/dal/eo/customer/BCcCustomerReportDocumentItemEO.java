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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerReportPartEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerReportDocumentItemEO}
 * </p>
 * <p>
 * Description: Customer report document item EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 269 $
 * @date 1.6.2021 18:18:58
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerReportDocumentItemEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.CUSTOMER_REPORT_DOCUMENT_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.CUSTOMER_REPORT_DOCUMENT_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.CUSTOMER_REPORT_DOCUMENT_ITEM_ID_NULLABLE, unique = true)
	private BCcDataId customerReportDocumentItemId;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.CUSTOMER_REPORT_DOCUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.CUSTOMER_REPORT_DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.CUSTOMER_REPORT_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.CUSTOMER_REPORT_DOCUMENT_ID_NULLABLE)
	private BCcCustomerReportDocumentEO customerReportDocument;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.CUSTOMER_REPORT_PART_NULLABLE)
	@Type(type = BCcCustomerReportPartEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.CUSTOMER_REPORT_PART_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.CUSTOMER_REPORT_PART_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.CUSTOMER_REPORT_PART_LENGTH)
	private BCnCustomerReportPart customerReportPart;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.BONUS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.BONUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY.BONUS_ID_NULLABLE)
	private BCcBonusEO bonus;

	/**
	 * Constructs {@link BCcCustomerReportDocumentItemEO}
	 */
	public BCcCustomerReportDocumentItemEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerReportDocumentItemId();
	}

	/**
	 * @return the customerReportDocumentItemId
	 */
	public BCcDataId getCustomerReportDocumentItemId() {
		return customerReportDocumentItemId;
	}

	/**
	 * @return the customerReportDocument
	 */
	public BCcCustomerReportDocumentEO getCustomerReportDocument() {
		return customerReportDocument;
	}

	/**
	 * @param aCustomerReportDocument the customerReportDocument
	 */
	public void setCustomerReportDocument(BCcCustomerReportDocumentEO aCustomerReportDocument) {
		customerReportDocument = aCustomerReportDocument;
	}

	/**
	 * @return the customerReportPart
	 */
	public BCnCustomerReportPart getCustomerReportPart() {
		return customerReportPart;
	}

	/**
	 * @param aCustomerReportPart the customerReportPart
	 */
	public void setCustomerReportPart(BCnCustomerReportPart aCustomerReportPart) {
		customerReportPart = aCustomerReportPart;
	}

	/**
	 * @return the protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * @param aProtocol the protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * @return the bonus
	 */
	public BCcBonusEO getBonus() {
		return bonus;
	}

	/**
	 * @param aBonus the bonus
	 */
	public void setBonus(BCcBonusEO aBonus) {
		bonus = aBonus;
	}

}
