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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionTocTextBlockEO}
 * </p>
 * <p>
 * Description: Promote Action Toc Text Block EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.09.2022 7:36
 */
@Entity
@Table(name = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionTocTextBlockEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.PA_TOC_TEXT_BLOCK_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.PA_TOC_TEXT_BLOCK_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.PA_TOC_TEXT_BLOCK_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionTocTextBlockId;

	@Nullable(BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.PROMOTE_ACTION_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	private BCcPromoteActionVersionEO promoteActionVersion;

	@Nullable(BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_ID_NULLABLE)
	private BCcTocTextBlockEO tocTextBlock;

	@Nullable(BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionTocTextBlockId();
	}

	/**
	 * Gets promote action toc text block id
	 *
	 * @return promote action toc text block id
	 */
	public BCcDataId getPromoteActionTocTextBlockId() {
		return promoteActionTocTextBlockId;
	}

	/**
	 * Gets promote action version
	 *
	 * @return promote action version
	 */
	public BCcPromoteActionVersionEO getPromoteActionVersion() {
		return promoteActionVersion;
	}

	/**
	 * Sets promote action version
	 *
	 * @param aPromoteActionVersion promote action version
	 */
	public void setPromoteActionVersion(BCcPromoteActionVersionEO aPromoteActionVersion) {
		promoteActionVersion = aPromoteActionVersion;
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
	 * Gets sort order
	 *
	 * @return sort order
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sort order
	 *
	 * @param aSortOrder sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}
}
