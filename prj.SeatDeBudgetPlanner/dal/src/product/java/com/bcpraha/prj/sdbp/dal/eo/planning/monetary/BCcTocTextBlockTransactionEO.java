package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTocTextBlockTransactionEO}
 * </p>
 * <p>
 * Description: Toc Text Block Transaction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.09.2022 7:39
 */
@Entity
@Table(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcTocTextBlockTransactionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.TOC_TEXT_BLOCK_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.TOC_TEXT_BLOCK_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.TOC_TEXT_BLOCK_TRN_ID_NULLABLE, unique = true)
	private BCcDataId tocTextBlockTransactionId;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.TOC_TEXT_BLOCK_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.TOC_TEXT_BLOCK_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.TOC_TEXT_BLOCK_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.TOC_TEXT_BLOCK_ID_NULLABLE)
	private BCcTocTextBlockEO tocTextBlock;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.IS_SELECTED_NULLABLE)
	private boolean isSelected;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.IS_EXCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.IS_EXCLUDED_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_TRN_ENTITY.IS_EXCLUDED_NULLABLE)
	private boolean isExcluded;

	@Override
	protected Object getBusinessKey() {
		return getTocTextBlockTransactionId();
	}

	/**
	 * Gets toc text block transaction id
	 *
	 * @return toc text block transaction id
	 */
	public BCcDataId getTocTextBlockTransactionId() {
		return tocTextBlockTransactionId;
	}

	/**
	 * Gets toc text block
	 *
	 * @return toc text block
	 */
	public BCcTocTextBlockEO getTocTextBlock() {
		return tocTextBlock;
	}

	/**
	 * Sets toc text block
	 *
	 * @param aTocTextBlock toc text block
	 */
	public void setTocTextBlock(BCcTocTextBlockEO aTocTextBlock) {
		tocTextBlock = aTocTextBlock;
	}

	/**
	 * Gets transaction
	 *
	 * @return transaction
	 */
	public BCcTransactionEO getTransaction() {
		return transaction;
	}

	/**
	 * Sets transaction
	 *
	 * @param aTransaction transaction
	 */
	public void setTransaction(BCcTransactionEO aTransaction) {
		transaction = aTransaction;
	}

	/**
	 * @return boolean
	 */
	public boolean isSelected() {
		return isSelected;
	}

	/**
	 * Sets selected
	 *
	 * @param aSelected selected
	 */
	public void setSelected(boolean aSelected) {
		isSelected = aSelected;
	}

	/**
	 * @return is excluded
	 */
	public boolean isExcluded() {
		return isExcluded;
	}

	/**
	 * @param aExcluded excluded
	 */
	public void setExcluded(boolean aExcluded) {
		isExcluded = aExcluded;
	}
}
