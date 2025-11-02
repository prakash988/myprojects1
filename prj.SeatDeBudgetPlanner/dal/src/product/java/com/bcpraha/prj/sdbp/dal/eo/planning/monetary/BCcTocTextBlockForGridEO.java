package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTocTextBlockForGridEO}
 * </p>
 * <p>
 * Description: Toc Text Block For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.09.2022 7:38
 */
@Entity
@Table(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcTocTextBlockForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.TOC_TEXT_BLOCK_ID_FIELD_NAME, unique = true)
	private BCcDataId tocTextBlockId;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.TOC_TEXT_BLOCK_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String tocTextBlockCode;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String categoryName;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.KEYWORD_FIELD_NAME, insertable = false, updatable = false)
	private String keyword;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.IS_USED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isUsed;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.IS_FOR_INTERNAL_FIELD_NAME, insertable = false, updatable = false)
	private boolean isForInternal;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.IS_FOR_DEALER_FIELD_NAME, insertable = false, updatable = false)
	private boolean isForDealer;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.IS_FOR_CUSTOMER_FIELD_NAME, insertable = false, updatable = false)
	private boolean isForCustomer;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.FORMATTED_TEXT_FIELD_NAME, insertable = false, updatable = false)
	private String formattedText;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.PLAIN_TEXT_FIELD_NAME, insertable = false, updatable = false)
	private String plainText;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.IS_IMPORTANT_FIELD_NAME, insertable = false, updatable = false)
	private boolean isImportant;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcTocTextBlockForGridEO}
	 */
	public BCcTocTextBlockForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getTocTextBlockId();
	}

	/**
	 * Gets toc text block id
	 *
	 * @return toc text block id
	 */
	public BCcDataId getTocTextBlockId() {
		return tocTextBlockId;
	}

	/**
	 * Gets toc text block code
	 *
	 * @return toc text block code
	 */
	public String getTocTextBlockCode() {
		return tocTextBlockCode;
	}

	/**
	 * Gets category name
	 *
	 * @return category name
	 */
	public String getCategoryName() {
		return categoryName;
	}

	/**
	 * Gets keyword
	 *
	 * @return keyword
	 */
	public String getKeyword() {
		return keyword;
	}

	/**
	 * @return boolean
	 */
	public boolean isUsed() {
		return isUsed;
	}

	/**
	 * @return boolean
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @return boolean
	 */
	public boolean isForInternal() {
		return isForInternal;
	}

	/**
	 * @return boolean
	 */
	public boolean isForDealer() {
		return isForDealer;
	}

	/**
	 * @return boolean
	 */
	public boolean isForCustomer() {
		return isForCustomer;
	}

	/**
	 * Gets formatted text
	 *
	 * @return formatted text
	 */
	public String getFormattedText() {
		return formattedText;
	}

	/**
	 * Gets plain text
	 *
	 * @return plain text
	 */
	public String getPlainText() {
		return plainText;
	}

	/**
	 * @return the important
	 */
	public boolean isImportant() {
		return isImportant;
	}

	/**
	 * Gets created by user name
	 *
	 * @return created by user name
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * Gets created at
	 *
	 * @return created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Gets changed by user name
	 *
	 * @return changed by user name
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * Gets changed at
	 *
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
