package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTocTextBlockEO}
 * </p>
 * <p>
 * Description: Toc Text Block EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.09.2022 7:31
 */
@Entity
@Table(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.SEQUENCE_NAME)
})
public class BCcTocTextBlockEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_ID_NULLABLE, unique = true)
	private BCcDataId tocTextBlockId;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_CODE_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_CODE_NULLABLE, length = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_CODE_LENGTH)
	private String tocTextBlockCode;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_CATEGORY_ID_NULLABLE)
	private BCcTocCategoryEO tocCategory;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.KEYWORD_NULLABLE)
	@Size(max = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.KEYWORD_LENGTH)
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.KEYWORD_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.KEYWORD_NULLABLE, length = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.KEYWORD_LENGTH)
	private String keyword;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_FOR_INTERNAL_NULLABLE)
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_FOR_INTERNAL_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_FOR_INTERNAL_NULLABLE)
	private boolean isForInternal;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_FOR_DEALER_NULLABLE)
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_FOR_DEALER_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_FOR_DEALER_NULLABLE)
	private boolean isForDealer;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_FOR_CUSTOMER_NULLABLE)
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_FOR_CUSTOMER_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_FOR_CUSTOMER_NULLABLE)
	private boolean isForCustomer;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.FORMATTED_TEXT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.FORMATTED_TEXT_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.FORMATTED_TEXT_NULLABLE)
	private String formattedText;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.PLAIN_TEXT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.PLAIN_TEXT_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.PLAIN_TEXT_NULLABLE)
	private String plainText;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_IMPORTANT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_IMPORTANT_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_IMPORTANT_NULLABLE)
	private boolean isImportant;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_TOC_TEXT_BLOCK_EO.TOC_TEXT_BLOCK, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPromoteActionTocTextBlockEO> promoteActionTocTextBlockCollection = new ArrayList<>();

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
	 * Sets toc text block code
	 *
	 * @param aTocTextBlockCode toc text block code
	 */
	public void setTocTextBlockCode(String aTocTextBlockCode) {
		tocTextBlockCode = aTocTextBlockCode;
	}

	/**
	 * Gets toc category
	 *
	 * @return toc category
	 */
	public BCcTocCategoryEO getTocCategory() {
		return tocCategory;
	}

	/**
	 * Sets toc category
	 *
	 * @param aTocCategory toc category
	 */
	public void setTocCategory(BCcTocCategoryEO aTocCategory) {
		tocCategory = aTocCategory;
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
	 * Sets keyword
	 *
	 * @param aKeyword keyword
	 */
	public void setKeyword(String aKeyword) {
		keyword = aKeyword;
	}

	/**
	 * @return boolean
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * Sets active
	 *
	 * @param aActive active
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return boolean
	 */
	public boolean isForInternal() {
		return isForInternal;
	}

	/**
	 * Sets for internal
	 *
	 * @param aForInternal for internal
	 */
	public void setForInternal(boolean aForInternal) {
		isForInternal = aForInternal;
	}

	/**
	 * @return boolean
	 */
	public boolean isForDealer() {
		return isForDealer;
	}

	/**
	 * Sets for dealer
	 *
	 * @param aForDealer for dealer
	 */
	public void setForDealer(boolean aForDealer) {
		isForDealer = aForDealer;
	}

	/**
	 * @return boolean
	 */
	public boolean isForCustomer() {
		return isForCustomer;
	}

	/**
	 * Sets for customer
	 *
	 * @param aForCustomer for customer
	 */
	public void setForCustomer(boolean aForCustomer) {
		isForCustomer = aForCustomer;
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
	 * Sets formatted text
	 *
	 * @param aFormattedText formatted text
	 */
	public void setFormattedText(String aFormattedText) {
		formattedText = aFormattedText;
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
	 * Sets plain text
	 *
	 * @param aPlainText plain text
	 */
	public void setPlainText(String aPlainText) {
		plainText = aPlainText;
	}

	/**
	 * @return the important
	 */
	public boolean isImportant() {
		return isImportant;
	}

	/**
	 * @param aImportant the important
	 */
	public void setImportant(boolean aImportant) {
		isImportant = aImportant;
	}

	/**
	 * Gets created by
	 *
	 * @return created by
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * Sets created by
	 *
	 * @param aCreatedBy created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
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
	 * Sets created at
	 *
	 * @param aCreatedAt created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * Gets changed by
	 *
	 * @return changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * Sets changed by
	 *
	 * @param aChangedBy changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * Gets changed at
	 *
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * Sets changed at
	 *
	 * @param aChangedAt changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * Gets promote action toc text block collection
	 *
	 * @return promote action toc text block collection
	 */
	public Collection<BCcPromoteActionTocTextBlockEO> getPromoteActionTocTextBlockCollection() {
		return promoteActionTocTextBlockCollection;
	}
}
