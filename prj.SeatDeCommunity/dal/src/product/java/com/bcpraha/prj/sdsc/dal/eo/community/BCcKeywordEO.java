package com.bcpraha.prj.sdsc.dal.eo.community;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcKeywordEO}
 * </p>
 * <p>
 * Description: Keyword EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.03.2019 10:28
 */
@Entity
@Table(name = BCcgMetadata.DCM_KEYWORD_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_KEYWORD_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_KEYWORD_ENTITY.SEQUENCE_NAME)
})
public class BCcKeywordEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_KEYWORD_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_KEYWORD_ENTITY.KEYWORD_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_KEYWORD_ENTITY.KEYWORD_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_KEYWORD_ENTITY.KEYWORD_ID_NULLABLE, unique = true)
	private BCcDataId keywordId;

	@Nullable(BCcgMetadata.DCM_KEYWORD_ENTITY.KEYWORD_NULLABLE)
	@Size(max = BCcgMetadata.DCM_KEYWORD_ENTITY.KEYWORD_LENGTH)
	@Column(name = BCcgMetadata.DCM_KEYWORD_ENTITY.KEYWORD_FIELD_NAME, nullable = BCcgMetadata.DCM_KEYWORD_ENTITY.KEYWORD_NULLABLE, length = BCcgMetadata.DCM_KEYWORD_ENTITY.KEYWORD_LENGTH)
	private String keyword;

	/**
	 * Constructs {@link BCcKeywordEO}
	 */
	public BCcKeywordEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getKeywordId();
	}

	/**
	 * @return keywordId
	 */
	public BCcDataId getKeywordId() {
		return keywordId;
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
}
