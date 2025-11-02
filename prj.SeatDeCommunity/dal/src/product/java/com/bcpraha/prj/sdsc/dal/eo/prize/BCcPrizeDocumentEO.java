package com.bcpraha.prj.sdsc.dal.eo.prize;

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
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPrizeDocumentEO}
 * </p>
 * <p>
 * Description: prize document
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/17/2019 1:41 PM
 */

@Entity
@Table(name = BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcPrizeDocumentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.PRIZE_DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.PRIZE_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.PRIZE_DOCUMENT_ID_NULLABLE, unique = true)
	private BCcDataId prizeDocumentId;

	@Nullable(BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.PRIZE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.PRIZE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.PRIZE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.PRIZE_ID_NULLABLE)
	private BCcPrizeEO prize;

	@Nullable(BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;

	/**
	 * Constructs {@link BCcPrizeDocumentEO}
	 */
	public BCcPrizeDocumentEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPrizeDocumentId();
	}

	/**
	 * @return the prizeDocumentId
	 */
	public BCcDataId getPrizeDocumentId() {
		return prizeDocumentId;
	}

	/**
	 * @return teh prize
	 */
	public BCcPrizeEO getPrize() {
		return prize;
	}

	/**
	 * @param aPrize the prize
	 */
	public void setPrize(BCcPrizeEO aPrize) {
		prize = aPrize;
	}

	/**
	 * @return teh document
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
}
