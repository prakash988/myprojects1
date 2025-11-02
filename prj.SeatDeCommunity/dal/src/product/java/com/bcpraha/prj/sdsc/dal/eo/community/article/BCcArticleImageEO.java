package com.bcpraha.prj.sdsc.dal.eo.community.article;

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
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcArticleImageEO}
 * </p>
 * <p>
 * Description: Article image EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.04.2019 13:37
 */
@Entity
@Table(name = BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.SEQUENCE_NAME)
})
public class BCcArticleImageEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.ARTICLE_IMAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.ARTICLE_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.ARTICLE_IMAGE_ID_NULLABLE, unique = true)
	private BCcDataId articleImageId;

	@Nullable(BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.ARTICLE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.ARTICLE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.ARTICLE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.ARTICLE_ID_NULLABLE)
	private BCcArticleEO article;

	@Nullable(BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_ARTICLE_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	private BCcImageEO image;

	/**
	 * Constructs {@link BCcArticleImageEO}
	 */
	public BCcArticleImageEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getArticleImageId();
	}

	/**
	 * Gets articleImageId
	 *
	 * @return articleImageId
	 */
	public BCcDataId getArticleImageId() {
		return articleImageId;
	}

	/**
	 * Gets article
	 *
	 * @return article
	 */
	public BCcArticleEO getArticle() {
		return article;
	}

	/**
	 * Sets article
	 *
	 * @param aArticle article
	 */
	public void setArticle(BCcArticleEO aArticle) {
		article = aArticle;
	}

	/**
	 * Gets image
	 *
	 * @return image
	 */
	public BCcImageEO getImage() {
		return image;
	}

	/**
	 * Sets image
	 *
	 * @param aImage image
	 */
	public void setImage(BCcImageEO aImage) {
		image = aImage;
	}
}
